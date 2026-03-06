package com.fportal.web.controller.system;

import java.text.ParseException;
import java.util.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.TreeMix;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.utils.TimeUnits;
import com.fportal.system.domain.*;
import com.fportal.system.service.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fportal.common.annotation.Log;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 点位权限组Controller
 *
 * @author zhouyh
 * @date 2025-07-31
 */
@RestController
@RequestMapping("/alarm/systagpermissiongroup")
public class SysTagPermissionGroupController extends BaseController {
    @Autowired
    private ISysTagPermissionGroupService sysTagPermissionGroupService;
    @Autowired
    private ISysTagInfoService sysTagInfoService;
    @Autowired
    private ISysTagGroupMapService sysTagGroupMapService;
    @Autowired
    private ISysTagGroupUserService sysTagGroupUserService;
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysUserService userService;
    /**
     * 查询点位权限组列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysTagPermissionGroup sysTagPermissionGroup) {
        startPage();
        List<SysTagPermissionGroup> list = sysTagPermissionGroupService.selectSysTagPermissionGroupList(sysTagPermissionGroup);
        return getDataTable(list);
    }

    /**
     * 导出点位权限组列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:export')")
    @Log(title = "点位权限组", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysTagPermissionGroup sysTagPermissionGroup) {
        List<SysTagPermissionGroup> list = sysTagPermissionGroupService.selectSysTagPermissionGroupList(sysTagPermissionGroup);
        ExcelUtil<SysTagPermissionGroup> util = new ExcelUtil<SysTagPermissionGroup>(SysTagPermissionGroup.class);
        util.exportExcel(response, list, "点位权限组数据");
    }

    /**
     * 获取点位权限组详细信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(sysTagPermissionGroupService.selectSysTagPermissionGroupById(id));
    }

    /**
     * 新增点位权限组
     */
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:add')")
    @Log(title = "点位权限组", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysTagPermissionGroup sysTagPermissionGroup) {
        return toAjax(sysTagPermissionGroupService.insertSysTagPermissionGroup(sysTagPermissionGroup));
    }

    /**
     * 修改点位权限组
     */
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:edit')")
    @Log(title = "点位权限组", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysTagPermissionGroup sysTagPermissionGroup) {
        return toAjax(sysTagPermissionGroupService.updateSysTagPermissionGroup(sysTagPermissionGroup));
    }

    /**
     * 删除点位权限组
     */
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:remove')")
    @Log(title = "点位权限组", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(sysTagPermissionGroupService.deleteSysTagPermissionGroupByIds(ids));
    }
    //权限组-点位关联

    /**
     * 查询点位信息列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:maplist')")
    @GetMapping("/taglist")
    public TableDataInfo list(SysTagInfo sysTagInfo) {
        startPage();
        sysTagInfo.setUseState(1L);
        sysTagInfo.setSourceTagState(1L);
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoList(sysTagInfo);
        return getDataTable(list);
    }

    /*
     * @Author  zhouyh
     * @Description 获取点位树列表【需要根据启用类型做判断】
     * @Date 10:11 2025/7/18
     * @Param [sysTagInfo]
     * @return com.fportal.common.core.domain.AjaxResult
     **/
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:maplist')")
    @GetMapping("/tagTree")
    public AjaxResult tagTree(SysTagInfo sysTagInfo) {
        sysTagInfo.setUseState(1L);
        sysTagInfo.setSourceTagState(1L);
        return success(sysTagInfoService.selectTagTreeList(sysTagInfo));
    }

    /*
     * @Author  zhouyh
     * @Description //获取已有的点位【不包含节点】
     * @Date 17:02 2025/7/31
     * @Param [sysTagGroupMap]
     * @return java.util.List<java.lang.Long>
     **/
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:maplist')")
    @GetMapping("/maptagidlist")
    public List<Long> listMapTagId(SysTagGroupMap sysTagGroupMap) {
        List<Long> res = new ArrayList<>();
        List<SysTagGroupMap> list = sysTagGroupMapService.selectSysTagGroupMapList(sysTagGroupMap);
        if (list != null && list.size() > 0) {
            return list.stream()
                    .filter(p -> p.getIsNode() == 0L)
                    .map(SysTagGroupMap::getTagId)
                    .collect(Collectors.toList());
        } else {
            return res;
        }
    }

    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:mapedit')")
    @Log(title = "权限组点位关联", businessType = BusinessType.UPDATE)
    @PutMapping("/maptagedit")
    public AjaxResult editTagMap(@Validated @RequestBody SysTagGroupMap sysTagGroupMap) {
//        if (sysTagGroupMap.getTagInfoIds() == null || sysTagGroupMap.getTagInfoIds().length == 0) {
//            //全部删除，根据组Id删除
//
//        }
        //判断新增，删除
        SysTagGroupMap queryObj = new SysTagGroupMap();
        queryObj.setTagPermissionGroupId(sysTagGroupMap.getTagPermissionGroupId());
        List<SysTagGroupMap> listOld = sysTagGroupMapService.selectSysTagGroupMapList(queryObj);
        List<SysTagGroupMap> listAdd = new ArrayList<>();
        int num = 0;
        if (listOld != null && listOld.size() > 0) {
            Set<Long> newSet = new HashSet<>(Arrays.asList(sysTagGroupMap.getTagInfoIds()));
            //分别找出新增和删除的点位
            //找出需要删除的点位
            List<SysTagGroupMap> listDel = listOld.stream()
                    .filter(p -> !newSet.contains(p.getTagInfoId()))
                    .collect(Collectors.toList());
            if (listDel != null && listDel.size() > 0) {
                num = sysTagGroupMapService.deleteSysTagGroupMapByIds(listDel.stream()
                        .map(SysTagGroupMap::getId)  // 假设Person有getPersonId()方法
                        .toArray(Long[]::new));
            }
            //找出需要新增的点
            Set<Long> oldSet = new HashSet<>(listOld.stream().map(SysTagGroupMap::getTagInfoId).collect(Collectors.toSet()));
            List<Long> listNew = newSet.stream().filter(p -> !oldSet.contains(p))
                    .collect(Collectors.toList());
            if (listNew != null && listNew.size() > 0) {
                for (Long taginfoId : listNew) {
                    SysTagGroupMap obj = new SysTagGroupMap();
                    obj.setTagPermissionGroupId(sysTagGroupMap.getTagPermissionGroupId());
                    try {
                        obj.setCreateTime(TimeUnits.getDateNow());
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                    obj.setCreateBy(getUsername());
                    obj.setTagInfoId(taginfoId);
                    listAdd.add(obj);
                }
                //执行批量新增
                num = num + sysTagGroupMapService.insertSysTagGroupMapBatch(listAdd);
            }
            return toAjax(num);

        } else {
            //全部新增
            for (Long taginfoId : sysTagGroupMap.getTagInfoIds()) {
                SysTagGroupMap obj = new SysTagGroupMap();
                obj.setTagPermissionGroupId(sysTagGroupMap.getTagPermissionGroupId());
                try {
                    obj.setCreateTime(TimeUnits.getDateNow());
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                obj.setCreateBy(getUsername());
                obj.setTagInfoId(taginfoId);
                listAdd.add(obj);
            }
            //执行新增
            num = num + sysTagGroupMapService.insertSysTagGroupMapBatch(listAdd);
            return toAjax(num);
        }
    }

    //权限组人员信息
    /**
     * 获取部门-人员混合树列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:userlist')")
    @GetMapping("/deptPersonTree")
    public AjaxResult deptPersonTree(SysDept dept)
    {
        SysUser user=new SysUser();
        List<SysUser> userList= userService.selectUserList(user);
        List<TreeMix> deptList=deptService.selectOrgMixTreeList(dept);
        if(deptList!=null&&deptList.size()>0){
            for(TreeMix deptTree:deptList){
                deptTree.loadTreeUser(userList);
            }
        }
        return success(deptList);
    }
    /*
     * @Author  zhouyh
     * @Description //获取组已分配权限的用户
     * @Date 17:06 2025/7/31
     * @Param [sysTagGroupUser]
     * @return java.util.List<java.lang.Long>
     **/
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:userlist')")
    @GetMapping("/mapuseridlist")
    public List<String> listUserId(SysTagGroupUser sysTagGroupUser) {
        List<String> res = new ArrayList<>();
        List<SysTagGroupUser> list = sysTagGroupUserService.selectSysTagGroupUserList(sysTagGroupUser);
        if (list != null && list.size() > 0) {
            for (SysTagGroupUser user:list
                 ) {
                res.add("U"+user.getUserId());
            }

        }
        return res;
    }
    @PreAuthorize("@ss.hasPermi('alarm:systagpermissiongroup:useredit')")
    @Log(title = "权限组用户关联", businessType = BusinessType.UPDATE)
    @PutMapping("/mapuseredit")
    public AjaxResult editUserMap(@Validated @RequestBody SysTagGroupUser sysTagGroupUser) {
        List<Long> listInput=new ArrayList<>();
        if(sysTagGroupUser.getUserIds()!=null&&sysTagGroupUser.getUserIds().length>0){
            for (String ids:sysTagGroupUser.getUserIds()) {
                if(ids.indexOf("U")>-1){
                    listInput.add(Long.parseLong(ids.substring(1)));
                }
            }
        }
        //sysTagGroupUserService.insertSysTagGroupUserBatch
        //判断新增，删除
        SysTagGroupUser queryObj = new SysTagGroupUser();
        queryObj.setTagPermissionGroupId(sysTagGroupUser.getTagPermissionGroupId());
        List<SysTagGroupUser> listOld = sysTagGroupUserService.selectSysTagGroupUserList(queryObj);
        List<SysTagGroupUser> listAdd = new ArrayList<>();
        int num = 0;
        if (listOld != null && listOld.size() > 0) {
            Set<Long> newSet = new HashSet<>(listInput);
            //分别找出新增和删除的点位
            //找出需要删除的点位
            List<SysTagGroupUser> listDel = listOld.stream()
                    .filter(p -> !newSet.contains(p.getUserId()))
                    .collect(Collectors.toList());
            if (listDel != null && listDel.size() > 0) {
                num = sysTagGroupUserService.deleteSysTagGroupUserByIds(listDel.stream()
                        .map(SysTagGroupUser::getId)  // 假设Person有getPersonId()方法
                        .toArray(Long[]::new));
            }
            //找出需要新增的点
            Set<Long> oldSet = new HashSet<>(listOld.stream().map(SysTagGroupUser::getUserId).collect(Collectors.toSet()));
            List<Long> listNew = newSet.stream().filter(p -> !oldSet.contains(p))
                    .collect(Collectors.toList());
            if (listNew != null && listNew.size() > 0) {
                for (Long userid : listNew) {
                    SysTagGroupUser obj = new SysTagGroupUser();
                    obj.setTagPermissionGroupId(sysTagGroupUser.getTagPermissionGroupId());
                    try {
                        obj.setCreateTime(TimeUnits.getDateNow());
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                    obj.setCreateBy(getUsername());
                    obj.setUserId(userid);
                    listAdd.add(obj);
                }
                //执行批量新增
                num = num + sysTagGroupUserService.insertSysTagGroupUserBatch(listAdd);
            }
            return toAjax(num);

        } else {
            //全部新增
            for (Long userid : listInput) {
                SysTagGroupUser obj = new SysTagGroupUser();
                obj.setTagPermissionGroupId(sysTagGroupUser.getTagPermissionGroupId());
                try {
                    obj.setCreateTime(TimeUnits.getDateNow());
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                obj.setCreateBy(getUsername());
                obj.setUserId(userid);
                listAdd.add(obj);
            }
            //执行新增
            num = num +  sysTagGroupUserService.insertSysTagGroupUserBatch(listAdd);
            return toAjax(num);
        }
    }

}
