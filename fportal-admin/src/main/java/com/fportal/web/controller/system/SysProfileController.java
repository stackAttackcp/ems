package com.fportal.web.controller.system;

import java.util.Date;
import java.util.Map;

import com.fportal.common.utils.sign.PasswordUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.fportal.common.annotation.Log;
import com.fportal.common.config.FPortalConfig;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.core.domain.model.LoginUser;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.SecurityUtils;
import com.fportal.common.utils.StringUtils;
import com.fportal.common.utils.file.FileUploadUtils;
import com.fportal.common.utils.file.MimeTypeUtils;
import com.fportal.framework.web.service.TokenService;
import com.fportal.system.service.ISysUserService;

/**
 * 个人信息 业务处理
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/user/profile")
public class SysProfileController extends BaseController
{
    @Autowired
    private ISysUserService userService;

    @Autowired
    private TokenService tokenService;

    /**
     * 个人信息
     */
    @GetMapping
    public AjaxResult profile()
    {
        LoginUser loginUser = getLoginUser();
        SysUser user = loginUser.getUser();
        AjaxResult ajax = AjaxResult.success(user);
        ajax.put("roleGroup", userService.selectUserRoleGroup(loginUser.getUsername()));
        ajax.put("postGroup", userService.selectUserPostGroup(loginUser.getUsername()));
        return ajax;
    }

    /**
     * 修改用户
     */
    @Log(title = "个人信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult updateProfile(@RequestBody SysUser user)
    {
        LoginUser loginUser = getLoginUser();
        SysUser currentUser = loginUser.getUser();
        currentUser.setNickName(user.getNickName());
        currentUser.setEmail(user.getEmail());
        currentUser.setPhonenumber(user.getPhonenumber());
        currentUser.setSex(user.getSex());
        if (StringUtils.isNotEmpty(user.getPhonenumber()) && !userService.checkPhoneUnique(currentUser))
        {
            return error("修改用户'" + loginUser.getUsername() + "'失败，手机号码已存在");
        }
        if (StringUtils.isNotEmpty(user.getEmail()) && !userService.checkEmailUnique(currentUser))
        {
            return error("修改用户'" + loginUser.getUsername() + "'失败，邮箱账号已存在");
        }
        //更新个人信息会导致密码失效【缓存密码和数据库密码规则不一样】【只更新部分信息】
        SysUser updateUser = new SysUser();
        updateUser.setUserId(currentUser.getUserId());
        updateUser.setNickName(currentUser.getNickName());
        updateUser.setEmail(currentUser.getEmail());
        updateUser.setPhonenumber(currentUser.getPhonenumber());
        updateUser.setSex(currentUser.getSex());
        //if (userService.updateUserProfile(updateUser) > 0)
        if (userService.updateUserPwdInfo(updateUser) > 0){
            // 更新缓存用户信息
            tokenService.setLoginUser(loginUser);
            return success();
        }
        return error("修改个人信息异常，请联系管理员");
    }
    /*
     * @Author  zhouyh
     * @Description //修改个人信息和重置密码【强制】
     * @Date 13:57 2026/1/21
     * @Param [params]
     * @return com.fportal.common.core.domain.AjaxResult
     **/
    @Log(title = "个人信息", businessType = BusinessType.UPDATE)
    @PutMapping("/updatePwdForce")
    public AjaxResult updatePwdForce(@RequestBody SysUser user) {
        String newPassword = user.getPassword();
        //zhouyh 更改密码传输逻辑
        newPassword = PasswordUtils.getMiddleString(newPassword);

        LoginUser loginUser = getLoginUser();
        SysUser currentUser = loginUser.getUser();
        String userName = loginUser.getUsername();
        String password = loginUser.getPassword();
        SysUser sysUser = userService.selectUserById(loginUser.getUserId());

//        if (SecurityUtils.matchesPassword(newPassword, password)) {
//            return error("新密码不能与旧密码相同");
//        }
        if (SecurityUtils.matchesPassword(newPassword, sysUser.getPassword()) || SecurityUtils.matchesPassword(SecurityUtils.encryptPassword(newPassword), password)) {
            return error("新密码不能与旧密码相同");
        }
        currentUser.setNickName(user.getNickName());
        currentUser.setEmail(user.getEmail());
        currentUser.setPhonenumber(user.getPhonenumber());
        currentUser.setSex(user.getSex());
        if (StringUtils.isNotEmpty(user.getPhonenumber()) && !userService.checkPhoneUnique(currentUser)) {
            return error("修改用户'" + loginUser.getUsername() + "'失败，手机号码已存在");
        }
        if (StringUtils.isNotEmpty(user.getEmail()) && !userService.checkEmailUnique(currentUser)) {
            return error("修改用户'" + loginUser.getUsername() + "'失败，邮箱账号已存在");
        }
        //更新对象
        sysUser.setNickName(user.getNickName());
        sysUser.setEmail(user.getEmail());
        sysUser.setPhonenumber(user.getPhonenumber());
        sysUser.setSex(user.getSex());
        newPassword = SecurityUtils.encryptPassword(newPassword);//生成加密后密码
        sysUser.setPassword(newPassword);
        // if (userService.resetUserPwd(userName, newPassword) > 0)
        if (userService.updateUserPwdInfo(sysUser) > 0) {
            // 更新缓存用户密码
            currentUser.setPassword(newPassword);
            tokenService.setLoginUser(loginUser);
            return success();
        }
        return error("修改密码异常，请联系管理员");
    }
    /**
     * 重置密码
     */
    @Log(title = "个人信息", businessType = BusinessType.UPDATE)
    @PutMapping("/updatePwd")
    public AjaxResult updatePwd(@RequestBody Map<String, String> params)
    {
        String oldPassword = params.get("oldPassword");
        String newPassword = params.get("newPassword");
        //zhouyh 更改密码传输逻辑
        oldPassword=  PasswordUtils.getMiddleString(oldPassword);
        newPassword=  PasswordUtils.getMiddleString(newPassword);

        LoginUser loginUser = getLoginUser();
        String userName = loginUser.getUsername();
        String password = loginUser.getPassword();
        SysUser sysUser=  userService.selectUserById(loginUser.getUserId());
        //if (!SecurityUtils.matchesPassword(oldPassword, password)
        if (!SecurityUtils.matchesPassword(oldPassword, sysUser.getPassword()))
        {
            return error("修改密码失败，旧密码错误");
        }
        if (SecurityUtils.matchesPassword(newPassword, password))
        {
            return error("新密码不能与旧密码相同");
        }
        newPassword = SecurityUtils.encryptPassword(newPassword);//生成加密后密码
        sysUser.setPassword(newPassword);
        // if (userService.resetUserPwd(userName, newPassword) > 0)
        if (userService.updateUserPwdInfo(sysUser) > 0) {
            // 更新缓存用户密码
            loginUser.getUser().setPassword(newPassword);
            tokenService.setLoginUser(loginUser);
            return success();
        }
        return error("修改密码异常，请联系管理员");
    }

    /**
     * 头像上传
     */
    @Log(title = "用户头像", businessType = BusinessType.UPDATE)
    @PostMapping("/avatar")
    public AjaxResult avatar(@RequestParam("avatarfile") MultipartFile file) throws Exception
    {
        if (!file.isEmpty())
        {
            LoginUser loginUser = getLoginUser();
            String avatar = FileUploadUtils.upload(FPortalConfig.getAvatarPath(), file, MimeTypeUtils.IMAGE_EXTENSION);
            if (userService.updateUserAvatar(loginUser.getUsername(), avatar))
            {
                AjaxResult ajax = AjaxResult.success();
                ajax.put("imgUrl", avatar);
                // 更新缓存用户头像
                loginUser.getUser().setAvatar(avatar);
                tokenService.setLoginUser(loginUser);
                return ajax;
            }
        }
        return error("上传图片异常，请联系管理员");
    }
}
