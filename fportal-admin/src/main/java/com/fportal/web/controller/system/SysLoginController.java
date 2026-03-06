package com.fportal.web.controller.system;

import java.net.URLEncoder;
import java.util.*;

import com.alibaba.fastjson2.JSONObject;
import com.fportal.common.utils.MiniProgramUtils;
import com.fportal.common.utils.StringUtils;
import com.fportal.common.utils.http.HttpClientUtil;
import com.fportal.system.domain.VWxMiniLogin;
import com.fportal.system.domain.WxMiniProgram;
import com.fportal.system.domain.WxMiniProgramUser;
import com.fportal.system.service.ISysUserService;
import com.fportal.system.service.IWxMiniProgramService;
import com.fportal.system.service.IWxMiniProgramUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.fportal.common.constant.Constants;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysMenu;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.core.domain.model.LoginBody;
import com.fportal.common.core.domain.model.LoginUser;
import com.fportal.common.utils.SecurityUtils;
import com.fportal.framework.web.service.SysLoginService;
import com.fportal.framework.web.service.SysPermissionService;
import com.fportal.framework.web.service.TokenService;
import com.fportal.system.service.ISysMenuService;

/**
 * 登录验证
 * 
 * @author ruoyi
 */
@RestController
public class SysLoginController
{
    @Autowired
    private SysLoginService loginService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private TokenService tokenService;
    @Autowired
    private IWxMiniProgramUserService wxMiniProgramUserService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private MiniProgramUtils miniProgramUtils;
    @Autowired
    private IWxMiniProgramService wxMiniProgramService;
    /**
     * 登录方法
     * 
     * @param loginBody 登录信息
     * @return 结果
     */
    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody)
    {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        String token = loginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(),
                loginBody.getUuid());
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }
    @PostMapping("/loginWxMini")
    public AjaxResult loginWxMini(@RequestBody VWxMiniLogin loginBody)
    {


        AjaxResult ajax = AjaxResult.success();

        //p2.put("tagnames", "/demo");
        String res = null;
        JSONObject resJSON=null;
        try {

            if(miniProgramUtils.getMiniProgramId()<=0L){
                ajax.put(Constants.BUSI_CODE,"500");
                ajax.put(Constants.BUSI_ERR_MSG,"500当前系统未开启小程序");
                ajax.put(Constants.TOKEN, null);
                return ajax;
            }

            WxMiniProgram wxMiniProgram =wxMiniProgramService.selectWxMiniProgramById(miniProgramUtils.getMiniProgramId());
            if(wxMiniProgram==null){
                ajax.put(Constants.BUSI_CODE,"500");
                ajax.put(Constants.BUSI_ERR_MSG,"500未获取到小程序信息");
                ajax.put(Constants.TOKEN, null);
                return ajax;
            }

            Map<String, Object> p2 = new HashMap<>();
            p2.put("js_code", loginBody.getCode());
            p2.put("appid", wxMiniProgram.getAppId());
            p2.put("secret", wxMiniProgram.getAppSecret());

            res = HttpClientUtil.doGet(miniProgramUtils.getJscode2sessionUrl(), p2);
            resJSON = (JSONObject) JSONObject.parse(res);
            if (StringUtils.isNotEmpty(resJSON.getString("openid"))) {
//                ajax.put("busiCode","0");
//                ajax.put("errMsg",res);
                WxMiniProgramUser wxMiniProgramUser=new WxMiniProgramUser();
                wxMiniProgramUser.setMiniProgramId(miniProgramUtils.getMiniProgramId());
                wxMiniProgramUser.setUserOpenId(resJSON.getString("openid"));
                List<WxMiniProgramUser> userMapList= wxMiniProgramUserService.selectWxMiniProgramUserList(wxMiniProgramUser);
                if(userMapList!=null&&userMapList.size()>0){
                    SysUser user=   userService.selectUserById(userMapList.get(0).getUserId());
                    String token = loginService.loginWxMini(user.getUserName(), user.getPassword(), loginBody.getCode());
                    ajax.put(Constants.BUSI_CODE,Constants.BUSI_CODE_SUCCESS);
                    ajax.put(Constants.BUSI_ERR_MSG,"");
                    ajax.put(Constants.TOKEN, token);
                    return ajax;
                }else {
                    ajax.put(Constants.BUSI_CODE,Constants.BUSI_CODE_FAIL);
                    ajax.put(Constants.BUSI_ERR_MSG,"未绑定系统用户");
                    ajax.put(Constants.TOKEN, null);
                    return ajax;
                }

            }else if (resJSON.getString("errcode").equals("40029"))  {
                ajax.put(Constants.BUSI_CODE,"40029");
                ajax.put(Constants.BUSI_ERR_MSG,"code 无效");
                ajax.put(Constants.TOKEN, null);
                return ajax;
            }else if (resJSON.getString("errcode").equals("45011"))  {
                ajax.put(Constants.BUSI_CODE,"45011");
                ajax.put(Constants.BUSI_ERR_MSG,"API 调用太频繁，请稍候再试");
                ajax.put(Constants.TOKEN, null);
                return ajax;
            }else if (resJSON.getString("errcode").equals("40226"))  {
                ajax.put(Constants.BUSI_CODE,"40226");
                ajax.put(Constants.BUSI_ERR_MSG,"高风险等级用户，小程序登录拦截");
                ajax.put(Constants.TOKEN, null);
                return ajax;
            }else if (resJSON.getString("errcode").equals("-1"))  {
                ajax.put(Constants.BUSI_CODE,"-1");
                ajax.put(Constants.BUSI_ERR_MSG,"system error小程序系统繁忙，此时请开发者稍候再试");
                ajax.put(Constants.TOKEN, null);
                return ajax;
            }
        } catch (Exception e) {
            e.printStackTrace();
            ajax.put(Constants.BUSI_CODE,"500");
            ajax.put(Constants.BUSI_ERR_MSG,"500后台程序调用接口出错:"+e.getMessage());
            ajax.put(Constants.TOKEN, null);
        }
        return ajax;
    }
    /**
     * 获取用户信息
     * 
     * @return 用户信息
     */
    @GetMapping("getInfo")
    public AjaxResult getInfo()
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);
        if (!loginUser.getPermissions().equals(permissions))
        {
            loginUser.setPermissions(permissions);
            tokenService.refreshToken(loginUser);
        }
        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        return ajax;
    }

    /**
     * 获取路由信息
     * 
     * @return 路由信息
     */
    @GetMapping("getRouters")
    public AjaxResult getRouters()
    {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }
}
