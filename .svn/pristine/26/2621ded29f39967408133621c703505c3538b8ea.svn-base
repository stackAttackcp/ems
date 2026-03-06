package com.fportal.web.controller.common;

import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.TreeMix;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.system.domain.SysTagInfo;
import com.fportal.system.service.ISysDeptService;
import com.fportal.system.service.ISysTagInfoService;
import com.fportal.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author zhouyh
 * @date 2025/8/8 13:27
 * @description: 通用树控制器
 */
@RestController
@RequestMapping("/commontree")
public class CommonTreeController extends BaseController {
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysTagInfoService sysTagInfoService;
    @Autowired
    private ISysUserService userService;
    /**
     * 获取【组织机构树列表】列表
     */
    @PreAuthorize("@ss.hasPermi('system:user:list')"+" or @ss.hasPermi('alarm:taginfo:deviceconfig')"+" or @ss.hasPermi('ems:energydunitusingalarm:list')"+
            " or @ss.hasPermi('ems:energyquotainfo:list')"+" or @ss.hasPermi('ems:calctorenergydaydata:list')"+
            " or @ss.hasPermi('ems:calctorenergymonthdata:list')"+" or @ss.hasPermi('ems:calctorenergyteamdata:list')"+
            " or @ss.hasPermi('ems:energydayquotadata:list')"+" or @ss.hasPermi('ems:energymonthquotadata:list')"+
            " or @ss.hasPermi('ems:calctorenergymonthtrend:list')"+" or @ss.hasPermi('ems:calctorenergydaytrend:list')"+
            " or @ss.hasPermi('ems:energyPerformanceAppraisal:list')"+" or @ss.hasPermi('ems:energyhistoryrecord:list')"+
            " or @ss.hasPermi('ems:proudctdaydata:list')"+" or @ss.hasPermi('ems:deptproducttypes:list')" )
    @GetMapping("/orgTree")
    public AjaxResult orgTree(SysDept dept) {
        dept.setStatus("0");
        return success(deptService.selectOrgTreeList(dept));
    }

    /**
     * 获取所有启用的【节点树】
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergymonthtrend:list')")
    @GetMapping(value = "/nodeTree")
    public AjaxResult nodeTree(SysDept dept) {
        //SysDept dept = new SysDept();
        dept.setStatus("0");
        return success(deptService.selectDeptTreeList(dept));
    }
    /**
     * 获取【仪表权限加载的仪表所属的节点树】列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:list')")
    @GetMapping("/meterOrgTree")
    public AjaxResult meterOrgTree(SysDept dept)
    {
        dept.setStatus("0");
        return success(deptService.selectMeterOrgTreeList(dept));
    }
    /**
     * 获取【机构-人员】混合树列表【页面权限和节点数据权限】
     */
    @PreAuthorize("@ss.hasPermi('system:notice:list') or @ss.hasPermi('alarm:systagpermissiongroup:userlist')")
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

    /**
     * 获取【点位树-常规】列表【点位权限组权限】【带点位实时历史数据曲线权限】
     */
    @PreAuthorize("@ss.hasPermi('alarm:taghistorytrend:list') or @ss.hasPermi('ems:energymeters:list') or @ss.hasPermi('system:dept:list')")
    @GetMapping("/tagPermissionTree")
    public AjaxResult tagPermissionTreeTree(SysTagInfo sysTagInfo) {
        sysTagInfo.setUseState(1L);
        sysTagInfo.setSourceTagState(1L);
        List<SysTagInfo> list =sysTagInfoService.selectSysTagInfoListPermissionTag(sysTagInfo);
        return success(sysTagInfoService.buildTagTreeSelect(list));
    }

    /**
     * 获取【点位树-实时报警】列表【点位权限组权限】【带点位实时报警权限】
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:list') or @ss.hasPermi('alarm:tagalarmreal:list')")
    @GetMapping("/tagAlarmTree")
    public AjaxResult tagAlarmTree(SysTagInfo sysTagInfo) {
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTagAlarm(sysTagInfo);
        return success(sysTagInfoService.buildTagTreeSelect(list));
    }

    /**
     * 获取【点位树-实时报警消息-微信小程序推送】列表【点位权限组权限】【带小程序报警消息推送权限】
     */
    //@PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:list')")
    @GetMapping("/tagWxMiniTree")
    public AjaxResult tagWxMiniTree(SysTagInfo sysTagInfo) {
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTagAlarmWeChat(sysTagInfo);
        return success(sysTagInfoService.buildTagTreeSelect(list));
    }
}
