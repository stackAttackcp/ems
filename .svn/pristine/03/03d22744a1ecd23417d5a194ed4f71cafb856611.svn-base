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
import com.fportal.system.domain.EmsEnergyType;
import com.fportal.system.service.IEmsEnergyTypeService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 能源类型Controller
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
@RestController
@RequestMapping("/ems/energytype")
public class EmsEnergyTypeController extends BaseController
{
    @Autowired
    private IEmsEnergyTypeService emsEnergyTypeService;

    /**
     * 查询能源类型列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energytype:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergyType emsEnergyType)
    {
        startPage();
        List<EmsEnergyType> list = emsEnergyTypeService.selectEmsEnergyTypeList(emsEnergyType);
        return getDataTable(list);
    }

    /**
     * 导出能源类型列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energytype:export')")
    @Log(title = "能源类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsEnergyType emsEnergyType)
    {
        List<EmsEnergyType> list = emsEnergyTypeService.selectEmsEnergyTypeList(emsEnergyType);
        ExcelUtil<EmsEnergyType> util = new ExcelUtil<EmsEnergyType>(EmsEnergyType.class);
        util.exportExcel(response, list, "能源类型数据");
    }

    /**
     * 获取能源类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energytype:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsEnergyTypeService.selectEmsEnergyTypeById(id));
    }

    /**
     * 新增能源类型
     */
    @PreAuthorize("@ss.hasPermi('ems:energytype:add')")
    @Log(title = "能源类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsEnergyType emsEnergyType)
    {
        return toAjax(emsEnergyTypeService.insertEmsEnergyType(emsEnergyType));
    }

    /**
     * 修改能源类型
     */
    @PreAuthorize("@ss.hasPermi('ems:energytype:edit')")
    @Log(title = "能源类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsEnergyType emsEnergyType)
    {
        return toAjax(emsEnergyTypeService.updateEmsEnergyType(emsEnergyType));
    }

    /**
     * 删除能源类型
     */
    @PreAuthorize("@ss.hasPermi('ems:energytype:remove')")
    @Log(title = "能源类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsEnergyTypeService.deleteEmsEnergyTypeByIds(ids));
    }
}
