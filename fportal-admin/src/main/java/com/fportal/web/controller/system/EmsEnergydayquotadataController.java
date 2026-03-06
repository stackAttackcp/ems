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
 * 能耗指标日数据Controller
 * 
 * @author chengp
 * @date 2025-07-29
 */
@RestController
@RequestMapping("/ems/energydayquotadata")
public class EmsEnergydayquotadataController extends BaseController
{
    @Autowired
    private IEmsEnergydayquotadataService emsEnergydayquotadataService;
    /**
     * 查询能耗指标日数据列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energydayquotadata:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergydayquotadata emsEnergydayquotadata)
    {
        startPage();
        List<EmsEnergydayquotadata> list = emsEnergydayquotadataService.selectEmsEnergydayquotadataList(emsEnergydayquotadata);
        return getDataTable(list);
    }
    /**
     * 导出能耗指标日数据列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energydayquotadata:export')")
    @Log(title = "能耗指标日数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsEnergydayquotadata emsEnergydayquotadata)
    {
        List<EmsEnergydayquotadata> list = emsEnergydayquotadataService.selectEmsEnergydayquotadataList(emsEnergydayquotadata);
        ExcelUtil<EmsEnergydayquotadata> util = new ExcelUtil<EmsEnergydayquotadata>(EmsEnergydayquotadata.class);
        util.exportExcel(response, list, "能耗指标日数据数据");
    }

    /**
     * 获取能耗指标日数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energydayquotadata:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsEnergydayquotadataService.selectEmsEnergydayquotadataById(id));
    }

    /**
     * 新增能耗指标日数据
     */
    @PreAuthorize("@ss.hasPermi('ems:energydayquotadata:add')")
    @Log(title = "能耗指标日数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsEnergydayquotadata emsEnergydayquotadata)
    {
        emsEnergydayquotadata.setUpdatetime(new Date());
        return toAjax(emsEnergydayquotadataService.insertEmsEnergydayquotadata(emsEnergydayquotadata));
    }

    /**
     * 修改能耗指标日数据
     */
    @PreAuthorize("@ss.hasPermi('ems:energydayquotadata:edit')")
    @Log(title = "能耗指标日数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsEnergydayquotadata emsEnergydayquotadata)
    {
        emsEnergydayquotadata.setUpdatetime(new Date());
        return toAjax(emsEnergydayquotadataService.updateEmsEnergydayquotadata(emsEnergydayquotadata));
    }

    /**
     * 删除能耗指标日数据
     */
    @PreAuthorize("@ss.hasPermi('ems:energydayquotadata:remove')")
    @Log(title = "能耗指标日数据", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsEnergydayquotadataService.deleteEmsEnergydayquotadataByIds(ids));
    }

}
