package com.fportal.web.controller.system;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.*;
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
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 能耗指标月数据Controller
 * 
 * @author chengp
 * @date 2025-07-30
 */
@RestController
@RequestMapping("/ems/energymonthquotadata")
public class EmsEnergymonthquotadataController extends BaseController
{
    @Autowired
    private IEmsEnergymonthquotadataService emsEnergymonthquotadataService;
    /**
     * 查询能耗指标月数据列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymonthquotadata:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergymonthquotadata emsEnergymonthquotadata)
    {
        startPage();
        List<EmsEnergymonthquotadata> list = emsEnergymonthquotadataService.selectEmsEnergymonthquotadataList(emsEnergymonthquotadata);
        return getDataTable(list);
    }
    /**
     * 导出能耗指标月数据列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymonthquotadata:export')")
    @Log(title = "能耗指标月数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsEnergymonthquotadata emsEnergymonthquotadata)
    {
        List<EmsEnergymonthquotadata> list = emsEnergymonthquotadataService.selectEmsEnergymonthquotadataList(emsEnergymonthquotadata);
        ExcelUtil<EmsEnergymonthquotadata> util = new ExcelUtil<EmsEnergymonthquotadata>(EmsEnergymonthquotadata.class);
        util.exportExcel(response, list, "能耗指标月数据数据");
    }

    /**
     * 获取能耗指标月数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energymonthquotadata:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsEnergymonthquotadataService.selectEmsEnergymonthquotadataById(id));
    }

    /**
     * 新增能耗指标月数据
     */
    @PreAuthorize("@ss.hasPermi('ems:energymonthquotadata:add')")
    @Log(title = "能耗指标月数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsEnergymonthquotadata emsEnergymonthquotadata)
    {
        emsEnergymonthquotadata.setUpdatetime(new Date());
        return toAjax(emsEnergymonthquotadataService.insertEmsEnergymonthquotadata(emsEnergymonthquotadata));
    }

    /**
     * 修改能耗指标月数据
     */
    @PreAuthorize("@ss.hasPermi('ems:energymonthquotadata:edit')")
    @Log(title = "能耗指标月数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsEnergymonthquotadata emsEnergymonthquotadata)
    {
        emsEnergymonthquotadata.setUpdatetime(new Date());
        return toAjax(emsEnergymonthquotadataService.updateEmsEnergymonthquotadata(emsEnergymonthquotadata));
    }

    /**
     * 删除能耗指标月数据
     */
    @PreAuthorize("@ss.hasPermi('ems:energymonthquotadata:remove')")
    @Log(title = "能耗指标月数据", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsEnergymonthquotadataService.deleteEmsEnergymonthquotadataByIds(ids));
    }
}
