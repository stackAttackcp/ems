package com.fportal.web.controller.common;

import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.system.domain.SysTagInfo;
import com.fportal.system.service.ISysTagInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author zhouyh
 * @date 2025/8/11 14:31
 * @description: 通用列表控制器
 */
@RestController
@RequestMapping("/commonlist")
public class CommonListController extends BaseController {
    @Autowired
    private ISysTagInfoService sysTagInfoService;

    /*
     * @Author  zhouyh
     * @Description 点位基础权限列表【点位的实时、历史趋势使用】
     * @Date 14:42 2025/8/11
     * @Param [sysTagInfo]
     * @return com.fportal.common.core.page.TableDataInfo
     **/
    @PreAuthorize("@ss.hasPermi('alarm:taghistorytrend:list')")
    @GetMapping("/tagPermissionList")
    public TableDataInfo listTagPermission(SysTagInfo sysTagInfo) {
        startPage();
        sysTagInfo.setSourceTagState(1L);
        sysTagInfo.setUseState(1L);
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTag(sysTagInfo);
        return getDataTable(list);
    }
    /*
     * @Author  zhouyh
     * @Description 点位实时报警列表【分页】【带点位实时报警权限】
     * @Date 14:34 2025/8/11
     * @Param [sysTagInfo]
     * @return com.fportal.common.core.page.TableDataInfo
     **/
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:list')")
    @GetMapping("/tagAlarmList")
    public TableDataInfo listTagAlarm(SysTagInfo sysTagInfo) {
        startPage();
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTagAlarm(sysTagInfo);
        return getDataTable(list);
    }
    /*
     * @Author  zhouyh
     * @Description 点位实时报警 微信小程序推送列表【分页】【带点位实时报警 微信小程序推送权限】
     * @Date 14:44 2025/8/11
     * @Param [sysTagInfo]
     * @return com.fportal.common.core.page.TableDataInfo
     **/
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:list')")
    @GetMapping("/tagWxMiniList")
    public TableDataInfo listTagWxMini(SysTagInfo sysTagInfo) {
        startPage();
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTagAlarm(sysTagInfo);
        return getDataTable(list);
    }

}
