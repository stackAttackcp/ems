package com.fportal.web.controller.system;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSONObject;
import com.fportal.common.constant.Constants;
import com.fportal.common.core.domain.model.LoginUser;
import com.fportal.common.utils.MiniProgramUtils;
import com.fportal.common.utils.http.HttpClientUtil;
import com.fportal.common.utils.sign.PasswordUtils;
import com.fportal.system.domain.VWxMiniLogin;
import com.fportal.system.domain.WxMiniProgram;
import com.fportal.system.domain.WxMiniProgramUser;
import com.fportal.system.service.*;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.fportal.common.annotation.Log;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.domain.entity.SysRole;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.SecurityUtils;
import com.fportal.common.utils.StringUtils;
import com.fportal.common.utils.poi.ExcelUtil;

/**
 * 用户信息
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/user")
public class SysUserController extends BaseController {
    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysDeptService deptService;

    @Autowired
    private ISysPostService postService;

    @Autowired
    private IWxMiniProgramUserService wxMiniProgramUserService;
    @Autowired
    private MiniProgramUtils miniProgramUtils;
    @Autowired
    private IWxMiniProgramService wxMiniProgramService;

    /**
     * 获取用户列表
     */
    @PreAuthorize("@ss.hasPermi('system:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysUser user) {
        startPage();
        List<SysUser> list;
        if (miniProgramUtils.getMiniProgramId() > 0L) {
            //小程序功能已开启
            user.setMiniProgramId(miniProgramUtils.getMiniProgramId());
            list = userService.selectUserListWxMini(user);
        } else {
            list = userService.selectUserList(user);
        }

        return getDataTable(list);
    }

    @Log(title = "用户管理", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('system:user:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysUser user) {
        List<SysUser> list = userService.selectUserList(user);
        ExcelUtil<SysUser> util = new ExcelUtil<SysUser>(SysUser.class);
        util.exportExcel(response, list, "用户数据");
    }

    @Log(title = "用户管理", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('system:user:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<SysUser> util = new ExcelUtil<SysUser>(SysUser.class);
        List<SysUser> userList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = userService.importUser(userList, updateSupport, operName);
        return success(message);
    }

    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<SysUser> util = new ExcelUtil<SysUser>(SysUser.class);
        util.importTemplateExcel(response, "用户数据");
    }

    /**
     * 根据用户编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    @GetMapping(value = {"/", "/{userId}"})
    public AjaxResult getInfo(@PathVariable(value = "userId", required = false) Long userId) {
        AjaxResult ajax = AjaxResult.success();
        if (StringUtils.isNotNull(userId)) {
            userService.checkUserDataScope(userId);
            SysUser sysUser = userService.selectUserById(userId);
            ajax.put(AjaxResult.DATA_TAG, sysUser);
            ajax.put("postIds", postService.selectPostListByUserId(userId));
            ajax.put("roleIds", sysUser.getRoles().stream().map(SysRole::getRoleId).collect(Collectors.toList()));
        }
        List<SysRole> roles = roleService.selectRoleAll();
        ajax.put("roles", SysUser.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        ajax.put("posts", postService.selectPostAll());
        return ajax;
    }

    /**
     * 新增用户
     */
    @PreAuthorize("@ss.hasPermi('system:user:add')")
    @Log(title = "用户管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysUser user) {
        deptService.checkDeptDataScope(user.getDeptId());
        roleService.checkRoleDataScope(user.getRoleIds());
        if (!userService.checkUserNameUnique(user)) {
            return error("新增用户'" + user.getUserName() + "'失败，登录账号已存在");
        } else if (StringUtils.isNotEmpty(user.getPhonenumber()) && !userService.checkPhoneUnique(user)) {
            return error("新增用户'" + user.getUserName() + "'失败，手机号码已存在");
        } else if (StringUtils.isNotEmpty(user.getEmail()) && !userService.checkEmailUnique(user)) {
            return error("新增用户'" + user.getUserName() + "'失败，邮箱账号已存在");
        }
        user.setCreateBy(getUsername());
        //【zhouyh调整密码校验格式】
        String newPwd = PasswordUtils.getMiddleString(user.getPassword());
        if (StringUtils.isEmpty(newPwd)) {
            return error("未能解析正确密码，密码格式有误");
        }
        user.setPassword(SecurityUtils.encryptPassword(newPwd));
        return toAjax(userService.insertUser(user));
    }

    /**
     * 修改用户
     */
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysUser user) {
        userService.checkUserAllowed(user);
        userService.checkUserDataScope(user.getUserId());
        deptService.checkDeptDataScope(user.getDeptId());
        roleService.checkRoleDataScope(user.getRoleIds());
        if (!userService.checkUserNameUnique(user)) {
            return error("修改用户'" + user.getUserName() + "'失败，登录账号已存在");
        } else if (StringUtils.isNotEmpty(user.getPhonenumber()) && !userService.checkPhoneUnique(user)) {
            return error("修改用户'" + user.getUserName() + "'失败，手机号码已存在");
        } else if (StringUtils.isNotEmpty(user.getEmail()) && !userService.checkEmailUnique(user)) {
            return error("修改用户'" + user.getUserName() + "'失败，邮箱账号已存在");
        }
        user.setUpdateBy(getUsername());
        return toAjax(userService.updateUser(user));
    }

    //@PreAuthorize("@ss.hasPermi('system:user:query')")
    @GetMapping(value = {"/getBindWxMini"})
    public AjaxResult getBindWxMini() {
        AjaxResult ajax = AjaxResult.success();
        LoginUser loginUser = getLoginUser();
        WxMiniProgramUser wxMiniProgramUser = new WxMiniProgramUser();
        wxMiniProgramUser.setMiniProgramId(miniProgramUtils.getMiniProgramId());
        wxMiniProgramUser.setUserId(loginUser.getUserId());
        List<WxMiniProgramUser> list = wxMiniProgramUserService.selectWxMiniProgramUserList(wxMiniProgramUser);
        if (list != null && list.size() > 0) {
            //已绑定
            ajax.put("isBindWxMini", 1);
        } else {
            //未绑定
            ajax.put("isBindWxMini", 0);
        }
        return ajax;
    }

   //@PreAuthorize("@ss.hasPermi('system:user:edit')")
    @Log(title = "小程序", businessType = BusinessType.UPDATE)
    @PostMapping("/cancelBindWxMini")
    public AjaxResult cancelBindWxMini(@RequestBody SysUser user) {
        AjaxResult ajax = AjaxResult.success();
        if (miniProgramUtils.getMiniProgramId() <= 0L) {
            return AjaxResult.error("当前未开启小程序开关");
        }
        WxMiniProgramUser wxMiniProgramUser = new WxMiniProgramUser();
        wxMiniProgramUser.setMiniProgramId(miniProgramUtils.getMiniProgramId());
        wxMiniProgramUser.setUserId(user.getUserId());
        List<WxMiniProgramUser> list = wxMiniProgramUserService.selectWxMiniProgramUserList(wxMiniProgramUser);
        if (list != null && list.size() > 0) {
            //执行解除绑定操作
            return toAjax(wxMiniProgramUserService.deleteWxMiniProgramUserById(list.get(0).getId()));
        } else {
            return AjaxResult.error("该用户尚未绑定，无需解绑");
        }
    }

    //@PreAuthorize("@ss.hasPermi('system:user:edit')")
    @Log(title = "小程序", businessType = BusinessType.UPDATE)
    @PostMapping("/bindWxMini")
    public AjaxResult bindWxMini(@RequestBody VWxMiniLogin wxMiniLogin) {
        AjaxResult ajax = AjaxResult.success();
        if (miniProgramUtils.getMiniProgramId() <= 0L) {
            return AjaxResult.error("当前未开启小程序开关");
        }
        //先判断是否已存在
        LoginUser loginUser = getLoginUser();
        WxMiniProgramUser wxMiniProgramUser = new WxMiniProgramUser();
        wxMiniProgramUser.setMiniProgramId(miniProgramUtils.getMiniProgramId());
        wxMiniProgramUser.setUserId(loginUser.getUserId());
        List<WxMiniProgramUser> list = wxMiniProgramUserService.selectWxMiniProgramUserList(wxMiniProgramUser);
        if (list != null && list.size() > 0) {
            //已有绑定数据
            if (wxMiniLogin.getType() == 1L) {
                //绑定
                return AjaxResult.error("当前用户已绑定,不能重复绑定");
            } else {
                //执行解除绑定操作
                return toAjax(wxMiniProgramUserService.deleteWxMiniProgramUserById(list.get(0).getId()));
            }

        } else {
            //没有绑定数据
            if (wxMiniLogin.getType() == 1L) {
                WxMiniProgram wxMiniProgram = wxMiniProgramService.selectWxMiniProgramById(miniProgramUtils.getMiniProgramId());
                if (wxMiniProgram == null) {
                    return AjaxResult.error("未获取到小程序信息");
                }
                Map<String, Object> p2 = new HashMap<>();
                p2.put("js_code", wxMiniLogin.getCode());
                p2.put("appid", wxMiniProgram.getAppId());
                p2.put("secret", wxMiniProgram.getAppSecret());
                String res = null;
                JSONObject resJSON = null;
                try {
                    res = HttpClientUtil.doGet(miniProgramUtils.getJscode2sessionUrl(), p2);
                    resJSON = (JSONObject) JSONObject.parse(res);
                    if (StringUtils.isNotEmpty(resJSON.getString("openid"))) {
//                ajax.put("busiCode","0");
//                ajax.put("errMsg",res);
                        wxMiniProgramUser = new WxMiniProgramUser();
                        wxMiniProgramUser.setUserId(loginUser.getUserId());
                        wxMiniProgramUser.setMiniProgramId(miniProgramUtils.getMiniProgramId());
                        wxMiniProgramUser.setUserOpenId(resJSON.getString("openid"));
                        //执行解除绑定操作
                        return toAjax(wxMiniProgramUserService.insertWxMiniProgramUser(wxMiniProgramUser));

                    } else if (resJSON.getString("errcode").equals("40029")) {
                        return AjaxResult.error("40029 code 无效");

                    } else if (resJSON.getString("errcode").equals("45011")) {
                        return AjaxResult.error("45011 API 调用太频繁，请稍候再试");
                    } else if (resJSON.getString("errcode").equals("40226")) {
                        return AjaxResult.error("40226 高风险等级用户，小程序登录拦截");
                    } else if (resJSON.getString("errcode").equals("-1")) {
                        return AjaxResult.error("-1 system error小程序系统繁忙，此时请开发者稍候再试");

                    } else {
                        return AjaxResult.error("-1 不能识别的返回值" + res);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return AjaxResult.error("500后台程序调用接口出错:" + e.getMessage());

                }
            } else {
                //执行解除绑定操作
                return AjaxResult.error("当前用户未绑定微信小程序,不需要解除绑定");
            }
        }
    }

    /**
     * 删除用户
     */
    @PreAuthorize("@ss.hasPermi('system:user:remove')")
    @Log(title = "用户管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{userIds}")
    public AjaxResult remove(@PathVariable Long[] userIds) {
        if (ArrayUtils.contains(userIds, getUserId())) {
            return error("当前用户不能删除");
        }
        return toAjax(userService.deleteUserByIds(userIds));
    }

    /**
     * 重置密码
     */
    @PreAuthorize("@ss.hasPermi('system:user:resetPwd')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/resetPwd")
    public AjaxResult resetPwd(@RequestBody SysUser user) {
        userService.checkUserAllowed(user);
        userService.checkUserDataScope(user.getUserId());
        //【zhouyh调整密码校验格式】
        String newPwd = PasswordUtils.getMiddleString(user.getPassword());
        if (StringUtils.isEmpty(newPwd)) {
            return error("未能解析正确密码，密码格式有误");
        }
        user.setPassword(SecurityUtils.encryptPassword(newPwd));
        user.setUpdateBy(getUsername());
        return toAjax(userService.resetPwd(user));
    }

    /**
     * 状态修改
     */
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody SysUser user) {
        userService.checkUserAllowed(user);
        userService.checkUserDataScope(user.getUserId());
        user.setUpdateBy(getUsername());
        return toAjax(userService.updateUserStatus(user));
    }

    /**
     * 根据用户编号获取授权角色
     */
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    @GetMapping("/authRole/{userId}")
    public AjaxResult authRole(@PathVariable("userId") Long userId) {
        AjaxResult ajax = AjaxResult.success();
        SysUser user = userService.selectUserById(userId);
        List<SysRole> roles = roleService.selectRolesByUserId(userId);
        ajax.put("user", user);
        ajax.put("roles", SysUser.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        return ajax;
    }

    /**
     * 用户授权角色
     */
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @Log(title = "用户管理", businessType = BusinessType.GRANT)
    @PutMapping("/authRole")
    public AjaxResult insertAuthRole(Long userId, Long[] roleIds) {
        userService.checkUserDataScope(userId);
        roleService.checkRoleDataScope(roleIds);
        userService.insertUserAuth(userId, roleIds);
        return success();
    }

    /**
     * 获取部门树列表
     */
    @PreAuthorize("@ss.hasPermi('system:user:list')")
    @GetMapping("/deptTree")
    public AjaxResult deptTree(SysDept dept) {
        return success(deptService.selectDeptTreeList(dept));
    }

    /**
     * 获取【组织机构树列表】列表
     */
    @PreAuthorize("@ss.hasPermi('system:user:list')")
    @GetMapping("/orgTree")
    public AjaxResult orgTree(SysDept dept) {
        return success(deptService.selectOrgTreeList(dept));
    }

}
