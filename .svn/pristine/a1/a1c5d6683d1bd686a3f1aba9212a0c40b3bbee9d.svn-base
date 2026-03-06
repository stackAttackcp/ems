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
import com.fportal.system.domain.SysBillBusiClass;
import com.fportal.system.service.ISysBillBusiClassService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 工单业务大类Controller
 * 
 * @author zhouyh
 * @date 2025-05-06
 */
@RestController
@RequestMapping("/system/billbusiclass")
public class SysBillBusiClassController extends BaseController
{
    @Autowired
    private ISysBillBusiClassService sysBillBusiClassService;

    /**
     * 查询工单业务大类列表
     */
    @PreAuthorize("@ss.hasPermi('system:billbusiclass:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysBillBusiClass sysBillBusiClass)
    {
        startPage();
        List<SysBillBusiClass> list = sysBillBusiClassService.selectSysBillBusiClassList(sysBillBusiClass);
        return getDataTable(list);
    }

    /**
     * 导出工单业务大类列表
     */
    @PreAuthorize("@ss.hasPermi('system:billbusiclass:export')")
    @Log(title = "工单业务大类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysBillBusiClass sysBillBusiClass)
    {
        List<SysBillBusiClass> list = sysBillBusiClassService.selectSysBillBusiClassList(sysBillBusiClass);
        ExcelUtil<SysBillBusiClass> util = new ExcelUtil<SysBillBusiClass>(SysBillBusiClass.class);
        util.exportExcel(response, list, "工单业务大类数据");
    }

    /**
     * 获取工单业务大类详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:billbusiclass:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(sysBillBusiClassService.selectSysBillBusiClassById(id));
    }

    /**
     * 新增工单业务大类
     */
    @PreAuthorize("@ss.hasPermi('system:billbusiclass:add')")
    @Log(title = "工单业务大类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysBillBusiClass sysBillBusiClass)
    {
        return toAjax(sysBillBusiClassService.insertSysBillBusiClass(sysBillBusiClass));
    }

    /**
     * 修改工单业务大类
     */
    @PreAuthorize("@ss.hasPermi('system:billbusiclass:edit')")
    @Log(title = "工单业务大类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysBillBusiClass sysBillBusiClass)
    {
        return toAjax(sysBillBusiClassService.updateSysBillBusiClass(sysBillBusiClass));
    }

    /**
     * 删除工单业务大类
     */
    @PreAuthorize("@ss.hasPermi('system:billbusiclass:remove')")
    @Log(title = "工单业务大类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sysBillBusiClassService.deleteSysBillBusiClassByIds(ids));
    }
}
