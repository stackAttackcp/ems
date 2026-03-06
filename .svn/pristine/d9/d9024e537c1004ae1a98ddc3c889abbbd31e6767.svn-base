package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.system.domain.SysTagInfo;
import com.fportal.system.service.ISysTagInfoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.fportal.system.domain.EmsTagAlarmRule;
import com.fportal.system.service.IEmsTagAlarmRuleService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 点位报警规则Controller
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
@RestController
@RequestMapping("/alarm/tagalarmrule")
public class EmsTagAlarmRuleController extends BaseController
{
    @Autowired
    private IEmsTagAlarmRuleService emsTagAlarmRuleService;
    @Autowired
    private ISysTagInfoService sysTagInfoService;
    /**
     * 查询点位报警规则列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsTagAlarmRule emsTagAlarmRule)
    {
        startPage();
        List<EmsTagAlarmRule> list = emsTagAlarmRuleService.selectEmsTagAlarmRuleList(emsTagAlarmRule);
        return getDataTable(list);
    }

    /**
     * 查询点位信息列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:list')")
    @GetMapping("/taglist")
    public TableDataInfo list(SysTagInfo sysTagInfo) {
        startPage();
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTagAlarm(sysTagInfo);
        return getDataTable(list);
    }
    /*
     * @Author  zhouyh
     * @Description 获取点位树列表【需要根据启用类型做判断】
     * @Date 10:11 2025/7/18
     * @Param [sysTagInfo]
     * @return com.fportal.common.core.domain.AjaxResult
     **/
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:list')")
    @GetMapping("/tagTree")
    public AjaxResult tagTree(SysTagInfo sysTagInfo) {
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTagAlarm(sysTagInfo);
        return success(sysTagInfoService.buildTagTreeSelect(list));
    }
    /**
     * 导出点位报警规则列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:export')")
    @Log(title = "点位报警规则", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsTagAlarmRule emsTagAlarmRule)
    {
        List<EmsTagAlarmRule> list = emsTagAlarmRuleService.selectEmsTagAlarmRuleList(emsTagAlarmRule);
        ExcelUtil<EmsTagAlarmRule> util = new ExcelUtil<EmsTagAlarmRule>(EmsTagAlarmRule.class);
        util.exportExcel(response, list, "点位报警规则数据");
    }

    /**
     * 获取点位报警规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsTagAlarmRuleService.selectEmsTagAlarmRuleById(id));
    }

    /**
     * 通过taginfoid获取点位报警规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:query')")
    @GetMapping(value = "/getinfobytaginfoid/{taginfoid}")
    public AjaxResult getInfoByTagInfoId(@PathVariable("taginfoid") Long taginfoid)
    {
        EmsTagAlarmRule emsTagAlarmRule= emsTagAlarmRuleService.selectEmsTagAlarmRuleByTagInfoId(taginfoid);
        if(emsTagAlarmRule==null||emsTagAlarmRule.getId()<1L){
            //需要赋值
            SysTagInfo sysTagInfo  =sysTagInfoService.selectSysTagInfoById(taginfoid);
            emsTagAlarmRule=new EmsTagAlarmRule();
            emsTagAlarmRule.setTagInfoId(taginfoid);
            emsTagAlarmRule.setLongName(sysTagInfo.getLongName());
            emsTagAlarmRule.setRuleDesc(sysTagInfo.getTagDesc());
            emsTagAlarmRule.setDataType(sysTagInfo.getDataType());
            emsTagAlarmRule.setRuleState(1L);
        }
        return success(emsTagAlarmRule);

        //return success(emsTagAlarmRuleService.selectEmsTagAlarmRuleByTagInfoId(taginfoid));
    }

    /**
     * 新增点位报警规则
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:add')")
    @Log(title = "点位报警规则", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsTagAlarmRule emsTagAlarmRule)
    {
        return toAjax(emsTagAlarmRuleService.insertEmsTagAlarmRule(emsTagAlarmRule));
    }

    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:edit')")
    @Log(title = "点位报警规则状态切换", businessType = BusinessType.UPDATE)
    @PutMapping("/editstate")
    public AjaxResult editFileState(@RequestBody  EmsTagAlarmRule emsTagAlarmRule)
    {
        return toAjax(emsTagAlarmRuleService.updateUseStateByIds(emsTagAlarmRule));
    }

    /**
     * 修改点位报警规则
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:edit')")
    @Log(title = "点位报警规则", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsTagAlarmRule emsTagAlarmRule)
    {
        return toAjax(emsTagAlarmRuleService.updateEmsTagAlarmRule(emsTagAlarmRule));
    }

    /**
     * 删除点位报警规则
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmrule:remove')")
    @Log(title = "点位报警规则", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsTagAlarmRuleService.deleteEmsTagAlarmRuleByIds(ids));
    }
}
