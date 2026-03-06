package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.EmsEnergy;
import com.fportal.system.domain.EmsEnergyUsetype;
import com.fportal.system.domain.Producttypeinfo;
import com.fportal.system.service.*;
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
import com.fportal.system.domain.EmsEnergydunitusingalarm;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 能耗指标日报警记录Controller
 * 
 * @author chengp
 * @date 2025-07-30
 */
@RestController
@RequestMapping("/ems/energydunitusingalarm")
public class EmsEnergydunitusingalarmController extends BaseController
{
    @Autowired
    private IEmsEnergydunitusingalarmService emsEnergydunitusingalarmService;
    /**
     * 查询能耗指标日报警记录列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energydunitusingalarm:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergydunitusingalarm emsEnergydunitusingalarm)
    {
        startPage();
        List<EmsEnergydunitusingalarm> list = emsEnergydunitusingalarmService.selectEmsEnergydunitusingalarmList(emsEnergydunitusingalarm);
        return getDataTable(list);
    }
    /**
     * 导出能耗指标日报警记录列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energydunitusingalarm:export')")
    @Log(title = "能耗指标日报警记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsEnergydunitusingalarm emsEnergydunitusingalarm)
    {
        List<EmsEnergydunitusingalarm> list = emsEnergydunitusingalarmService.selectEmsEnergydunitusingalarmList(emsEnergydunitusingalarm);
        ExcelUtil<EmsEnergydunitusingalarm> util = new ExcelUtil<EmsEnergydunitusingalarm>(EmsEnergydunitusingalarm.class);
        util.exportExcel(response, list, "能耗指标日报警记录数据");
    }

    /**
     * 删除能耗指标日报警记录
     */
    @PreAuthorize("@ss.hasPermi('ems:energydunitusingalarm:remove')")
    @Log(title = "能耗指标日报警记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsEnergydunitusingalarmService.deleteEmsEnergydunitusingalarmByIds(ids));
    }
}
