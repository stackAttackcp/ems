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
import com.fportal.system.domain.EmsDatatoscada;
import com.fportal.system.service.IEmsDatatoscadaService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * SCADA数据转储配置Controller
 * 
 * @author chengp
 * @date 2025-08-20
 */
@RestController
@RequestMapping("/ems/datatoscada")
public class EmsDatatoscadaController extends BaseController
{
    @Autowired
    private IEmsDatatoscadaService emsDatatoscadaService;

    /**
     * 查询SCADA数据转储配置列表
     */
    @PreAuthorize("@ss.hasPermi('ems:datatoscada:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsDatatoscada emsDatatoscada)
    {
        startPage();
        List<EmsDatatoscada> list = emsDatatoscadaService.selectEmsDatatoscadaList(emsDatatoscada);
        return getDataTable(list);
    }

    /**
     * 导出SCADA数据转储配置列表
     */
    @PreAuthorize("@ss.hasPermi('ems:datatoscada:export')")
    @Log(title = "SCADA数据转储配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsDatatoscada emsDatatoscada)
    {
        List<EmsDatatoscada> list = emsDatatoscadaService.selectEmsDatatoscadaList(emsDatatoscada);
        ExcelUtil<EmsDatatoscada> util = new ExcelUtil<EmsDatatoscada>(EmsDatatoscada.class);
        util.exportExcel(response, list, "SCADA数据转储配置数据");
    }

    /**
     * 获取SCADA数据转储配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:datatoscada:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsDatatoscadaService.selectEmsDatatoscadaById(id));
    }
    @PreAuthorize("@ss.hasPermi('ems:datatoscada:query')")
    @GetMapping(value = "/{tagid}/byTag")
    public AjaxResult getIdByTagId(@PathVariable("tagid") Long tagid)
    {
        return success(emsDatatoscadaService.getIdByTagId(tagid));
    }
    /**
     * 新增SCADA数据转储配置
     */
    @PreAuthorize("@ss.hasPermi('ems:datatoscada:add')")
    @Log(title = "SCADA数据转储配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsDatatoscada emsDatatoscada)
    {
        return toAjax(emsDatatoscadaService.insertEmsDatatoscada(emsDatatoscada));
    }

    /**
     * 修改SCADA数据转储配置
     */
    @PreAuthorize("@ss.hasPermi('ems:datatoscada:edit')")
    @Log(title = "SCADA数据转储配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsDatatoscada emsDatatoscada)
    {
        return toAjax(emsDatatoscadaService.updateEmsDatatoscada(emsDatatoscada));
    }

    /**
     * 删除SCADA数据转储配置
     */
    @PreAuthorize("@ss.hasPermi('ems:datatoscada:remove')")
    @Log(title = "SCADA数据转储配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsDatatoscadaService.deleteEmsDatatoscadaByIds(ids));
    }
}
