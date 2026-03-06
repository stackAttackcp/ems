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
import com.fportal.system.domain.SysNodeClass;
import com.fportal.system.service.ISysNodeClassService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 机构大类Controller
 * 
 * @author zhouyh
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/system/nodeclass")
public class SysNodeClassController extends BaseController
{
    @Autowired
    private ISysNodeClassService sysNodeClassService;

    /**
     * 查询机构大类列表
     */
    @PreAuthorize("@ss.hasPermi('system:nodeclass:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysNodeClass sysNodeClass)
    {
        startPage();
        List<SysNodeClass> list = sysNodeClassService.selectSysNodeClassList(sysNodeClass);
        return getDataTable(list);
    }

    /**
     * 导出机构大类列表
     */
    @PreAuthorize("@ss.hasPermi('system:nodeclass:export')")
    @Log(title = "机构大类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysNodeClass sysNodeClass)
    {
        List<SysNodeClass> list = sysNodeClassService.selectSysNodeClassList(sysNodeClass);
        ExcelUtil<SysNodeClass> util = new ExcelUtil<SysNodeClass>(SysNodeClass.class);
        util.exportExcel(response, list, "机构大类数据");
    }

    /**
     * 获取机构大类详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:nodeclass:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(sysNodeClassService.selectSysNodeClassById(id));
    }

    /**
     * 新增机构大类
     */
    @PreAuthorize("@ss.hasPermi('system:nodeclass:add')")
    @Log(title = "机构大类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysNodeClass sysNodeClass)
    {
        return toAjax(sysNodeClassService.insertSysNodeClass(sysNodeClass));
    }

    /**
     * 修改机构大类
     */
    @PreAuthorize("@ss.hasPermi('system:nodeclass:edit')")
    @Log(title = "机构大类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysNodeClass sysNodeClass)
    {
        return toAjax(sysNodeClassService.updateSysNodeClass(sysNodeClass));
    }

    /**
     * 删除机构大类
     */
    @PreAuthorize("@ss.hasPermi('system:nodeclass:remove')")
    @Log(title = "机构大类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sysNodeClassService.deleteSysNodeClassByIds(ids));
    }
}
