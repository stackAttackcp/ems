package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.system.service.ISysDeptService;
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
import com.fportal.system.domain.EmsDeptproducttypes;
import com.fportal.system.service.IEmsDeptproducttypesService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 机构产品类型Controller
 * 
 * @author wanjc
 * @date 2025-06-26
 */
@RestController
@RequestMapping("/ems/deptproducttypes")
public class EmsDeptproducttypesController extends BaseController
{
    @Autowired
    private IEmsDeptproducttypesService emsDeptproducttypesService;

    /**
     * 查询机构产品类型列表
     */
    @PreAuthorize("@ss.hasPermi('ems:deptproducttypes:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsDeptproducttypes emsDeptproducttypes)
    {
        startPage();
        List<EmsDeptproducttypes> list = emsDeptproducttypesService.selectEmsDeptproducttypesList(emsDeptproducttypes);
        return getDataTable(list);
    }

    /**
     * 导出机构产品类型列表
     */
    @PreAuthorize("@ss.hasPermi('ems:deptproducttypes:export')")
    @Log(title = "机构产品类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsDeptproducttypes emsDeptproducttypes)
    {
        List<EmsDeptproducttypes> list = emsDeptproducttypesService.selectEmsDeptproducttypesList(emsDeptproducttypes);
        ExcelUtil<EmsDeptproducttypes> util = new ExcelUtil<EmsDeptproducttypes>(EmsDeptproducttypes.class);
        util.exportExcel(response, list, "机构产品类型数据");
    }

    /**
     * 获取机构产品类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:deptproducttypes:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsDeptproducttypesService.selectEmsDeptproducttypesById(id));
    }

    /**
     * 新增机构产品类型
     */
    @PreAuthorize("@ss.hasPermi('ems:deptproducttypes:add')")
    @Log(title = "机构产品类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsDeptproducttypes emsDeptproducttypes)
    {
        return toAjax(emsDeptproducttypesService.insertEmsDeptproducttypes(emsDeptproducttypes));
    }

    /**
     * 修改机构产品类型
     */
    @PreAuthorize("@ss.hasPermi('ems:deptproducttypes:edit')")
    @Log(title = "机构产品类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsDeptproducttypes emsDeptproducttypes)
    {
        return toAjax(emsDeptproducttypesService.updateEmsDeptproducttypes(emsDeptproducttypes));
    }

    /**
     * 删除机构产品类型
     */
    @PreAuthorize("@ss.hasPermi('ems:deptproducttypes:remove')")
    @Log(title = "机构产品类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsDeptproducttypesService.deleteEmsDeptproducttypesByIds(ids));
    }
}
