package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.fportal.system.domain.EmsEnergyUnit;
import com.fportal.system.service.IEmsEnergyUnitService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 计量单位Controller
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
@RestController
@RequestMapping("/ems/energyunit")
public class EmsEnergyUnitController extends BaseController
{
    @Autowired
    private IEmsEnergyUnitService emsEnergyUnitService;

    /**
     * 查询计量单位列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energyunit:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergyUnit emsEnergyUnit)
    {
        startPage();
        List<EmsEnergyUnit> list = emsEnergyUnitService.selectEmsEnergyUnitList(emsEnergyUnit);
        return getDataTable(list);
    }

    /**
     * 导出计量单位列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energyunit:export')")
    @Log(title = "计量单位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsEnergyUnit emsEnergyUnit)
    {
        List<EmsEnergyUnit> list = emsEnergyUnitService.selectEmsEnergyUnitList(emsEnergyUnit);
        ExcelUtil<EmsEnergyUnit> util = new ExcelUtil<EmsEnergyUnit>(EmsEnergyUnit.class);
        util.exportExcel(response, list, "计量单位数据");
    }

    /**
     * 获取计量单位详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energyunit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsEnergyUnitService.selectEmsEnergyUnitById(id));
    }

    /**
     * 新增计量单位
     */
    @PreAuthorize("@ss.hasPermi('ems:energyunit:add')")
    @Log(title = "计量单位", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsEnergyUnit emsEnergyUnit)
    {
        return toAjax(emsEnergyUnitService.insertEmsEnergyUnit(emsEnergyUnit));
    }

    /**
     * 修改计量单位
     */
    @PreAuthorize("@ss.hasPermi('ems:energyunit:edit')")
    @Log(title = "计量单位", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsEnergyUnit emsEnergyUnit)
    {
        return toAjax(emsEnergyUnitService.updateEmsEnergyUnit(emsEnergyUnit));
    }

    /**
     * 删除计量单位
     */
    @PreAuthorize("@ss.hasPermi('ems:energyunit:remove')")
    @Log(title = "计量单位", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsEnergyUnitService.deleteEmsEnergyUnitByIds(ids));
    }
}
