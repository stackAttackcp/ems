package com.fportal.web.controller.system;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.fportal.common.core.page.TableDataInfo;
import com.fportal.system.domain.SysTagInfo;
import com.fportal.system.domain.ThridPageGroup;
import com.fportal.system.service.ITdvFileService;
import com.fportal.system.service.IThridPageGroupService;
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
import com.fportal.common.annotation.Log;
import com.fportal.common.constant.UserConstants;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysMenu;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.StringUtils;
import com.fportal.system.service.ISysMenuService;

/**
 * 菜单信息
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/menu")
public class SysMenuController extends BaseController {
    @Autowired
    private ISysMenuService menuService;
    @Autowired
    private IThridPageGroupService thridPageGroupService;

    /**
     * 获取菜单列表
     */
    @PreAuthorize("@ss.hasPermi('system:menu:list')")
    @GetMapping("/list")
    public AjaxResult list(SysMenu menu) {
        List<SysMenu> menus = menuService.selectMenuList(menu, getUserId());
        return success(menus);
    }

    @GetMapping("/listmobile")
    public TableDataInfo listMobile(SysMenu menu) {
        SysMenu query = new SysMenu();
        if (menu.getThridPageTypeId() > 0) {
            // query.setMenuType("R");
            query.setStatus("0");
            query.setVisible("0");
            query.setMenuName(menu.getMenuName());
            query.setThridPageTypeId(menu.getThridPageTypeId());
            startPage();
            List<SysMenu> menus = menuService.selectMenuList(query, getUserId());
            return getDataTable(menus);
        } else {
            return new TableDataInfo();
        }
    }

    /**
     * 根据菜单编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:menu:query')")
    @GetMapping(value = "/{menuId}")
    public AjaxResult getInfo(@PathVariable Long menuId) {
        return success(menuService.selectMenuById(menuId));
    }

    /**
     * 获取菜单下拉树列表
     */
    @GetMapping("/treeselect")
    public AjaxResult treeselect(SysMenu menu) {
        List<SysMenu> menus = menuService.selectMenuList(menu, getUserId());
        return success(menuService.buildMenuTreeSelect(menus));
    }

    /**
     * 加载对应角色菜单列表树
     */
    @GetMapping(value = "/roleMenuTreeselect/{roleId}")
    public AjaxResult roleMenuTreeselect(@PathVariable("roleId") Long roleId) {
        List<SysMenu> menus = menuService.selectMenuList(getUserId());
        AjaxResult ajax = AjaxResult.success();
        ajax.put("checkedKeys", menuService.selectMenuListByRoleId(roleId));
        ajax.put("menus", menuService.buildMenuTreeSelect(menus));
        return ajax;
    }

    /**
     * 新增菜单
     */
    @PreAuthorize("@ss.hasPermi('system:menu:add')")
    @Log(title = "菜单管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysMenu menu) {
        if (!menuService.checkMenuNameUnique(menu)) {
            return error("新增菜单'" + menu.getMenuName() + "'失败，菜单名称已存在");
        }
//        else if (UserConstants.YES_FRAME.equals(menu.getIsFrame()) && !StringUtils.ishttp(menu.getPath()))
//        {
//            return error("新增菜单'" + menu.getMenuName() + "'失败，地址必须以http(s)://开头");
//        }
        menu.setCreateBy(getUsername());
        if (menuService.insertMenu(menu) > 0) {
            if (menu.getMenuType().equals("R")) {
                if (menu.getThridPageTypeId() != null && menu.getThridPageTypeId() > 0 && menu.getThridPageTypeId() <= 3) {
                    try {
                        SysMenu pmenu = menuService.getMenu(menu.getMenuName(), menu.getParentId());
                        if (pmenu != null) {
                            List<ThridPageGroup> groupList = thridPageGroupService.selectThridPageGroupByThridPageTypeId(pmenu.getThridPageTypeId());
                            if (groupList != null) {
                                Integer num = 0;
                                for (ThridPageGroup thridPageGroup : groupList
                                ) {
                                    SysMenu sm = new SysMenu();
                                    sm.setParentId(pmenu.getMenuId());
                                    sm.setMenuName(thridPageGroup.getGroupName());
                                    sm.setOrderNum(num++);
                                    sm.setIsFrame("1");
                                    sm.setIsCache("0");
                                    sm.setIcon("#");
                                    sm.setMenuType("F");
                                    sm.setVisible("0");
                                    sm.setStatus("0");
                                    //单个报表访问需要拼接权限
                                    sm.setPerms(thridPageGroup.getGroupCode() + pmenu.getPath());
                                    sm.setCreateBy(getUsername());
                                    menuService.insertMenu(sm);
                                }
                            }
                        } else {
                            return error("获取新增菜单Id失败！");
                        }
                    } catch (Exception e) {
                        //return error("自动添加按钮出错！"+e.getMessage());
                    }
                    //不影响主菜单的添加
                    return success("新增成功！");
                } else {
                    return success("新增成功！");
                }
            } else {
                return success("新增成功！");
            }

        } else {
            return error("执行新增失败！");
        }
        //return success("新增成功！");
    }

    /**
     * 修改菜单
     */
    @PreAuthorize("@ss.hasPermi('system:menu:edit')")
    @Log(title = "菜单管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysMenu menu) {
        if (!menuService.checkMenuNameUnique(menu)) {
            return error("修改菜单'" + menu.getMenuName() + "'失败，菜单名称已存在");
        }
//        else if (UserConstants.YES_FRAME.equals(menu.getIsFrame()) && !StringUtils.ishttp(menu.getPath()))
//        {
//            return error("修改菜单'" + menu.getMenuName() + "'失败，地址必须以http(s)://开头");
//        }
        else if (menu.getMenuId().equals(menu.getParentId())) {
            return error("修改菜单'" + menu.getMenuName() + "'失败，上级菜单不能选择自己");
        }
        menu.setUpdateBy(getUsername());
        int res=0;
        //报表相关页面做额外判断
        if (menu.getMenuType().equals("R")) {
            if (menu.getThridPageTypeId() != null && menu.getThridPageTypeId() > 0 && menu.getThridPageTypeId() <= 3) {
                //需要判断调整类型
                //SysMenu temp=new SysMenu();
                SysMenu old = menuService.selectMenuById(menu.getMenuId());
                if (old.getThridPageTypeId() != menu.getThridPageTypeId() || !old.getMenuType().equalsIgnoreCase(menu.getMenuType()) ) {
                    return error("修改菜单'" + menu.getMenuName() + "'失败，不允许修改类型");
                }
                //优先主菜单的更新
                res=menuService.updateMenu(menu);
                if(res>0){
                    SysMenu query = new SysMenu();
                    query.setParentId(menu.getMenuId());
                    List<SysMenu> btnList = menuService.selectMenuListNoRight(query);
                    if (btnList != null && btnList.size() > 0) {
                        for (SysMenu btn : btnList
                        ) {
                            String perms=btn.getPerms();
                            perms=  replacePerms(perms,menu.getPath());
                            if(!perms.equalsIgnoreCase(btn.getPerms())){
                                //进行更新
                                btn.setPerms(perms);
                                btn.setUpdateBy(getUsername());
                                menuService.updateMenu(btn);
                            }
                        }
                    }
                }
            }else {
                res=menuService.updateMenu(menu);
            }
        }else {
            res=menuService.updateMenu(menu);
        }

        return toAjax(res);
    }

    private String replacePerms(String orgStr,String newStr){
        String res=orgStr;
        try{
            // 查找第一个下划线位置
            int firstUnderscore = orgStr.indexOf('_');
            // 查找第二个下划线位置
            int secondUnderscore = orgStr.indexOf('_', firstUnderscore + 1);
            if (secondUnderscore != -1) {
                // 截取第二个下划线前的部分并拼接newStr
                res= orgStr.substring(0, secondUnderscore + 1) + newStr;
            }
        }catch (Exception e){
           return  orgStr;
        }
        return res;
    }

    /**
     * 删除菜单
     */
    @PreAuthorize("@ss.hasPermi('system:menu:remove')")
    @Log(title = "菜单管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{menuId}")
    public AjaxResult remove(@PathVariable("menuId") Long menuId) {
        if (menuService.hasChildByMenuId(menuId)) {
            return warn("存在子菜单,不允许删除");
        }
        if (menuService.checkMenuExistRole(menuId)) {
            return warn("菜单已分配,不允许删除");
        }
        return toAjax(menuService.deleteMenuById(menuId));
    }
}