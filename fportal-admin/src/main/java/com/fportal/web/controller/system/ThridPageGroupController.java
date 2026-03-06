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
import com.fportal.system.domain.ThridPageGroup;
import com.fportal.system.service.IThridPageGroupService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 报表权限组Controller
 * 
 * @author zhouyh
 * @date 2025-04-11
 */
@RestController
@RequestMapping("/report/group")
public class ThridPageGroupController extends BaseController
{
    @Autowired
    private IThridPageGroupService thridPageGroupService;

    /**
     * 查询报表权限组列表
     */
    @PreAuthorize("@ss.hasPermi('report:group:list')")
    @GetMapping("/list")
    public TableDataInfo list(ThridPageGroup thridPageGroup)
    {
        startPage();
        List<ThridPageGroup> list = thridPageGroupService.selectThridPageGroupList(thridPageGroup);
        return getDataTable(list);
    }

    /**
     * 导出报表权限组列表
     */
    @PreAuthorize("@ss.hasPermi('report:group:export')")
    @Log(title = "报表权限组", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ThridPageGroup thridPageGroup)
    {
        List<ThridPageGroup> list = thridPageGroupService.selectThridPageGroupList(thridPageGroup);
        ExcelUtil<ThridPageGroup> util = new ExcelUtil<ThridPageGroup>(ThridPageGroup.class);
        util.exportExcel(response, list, "报表权限组数据");
    }

    /**
     * 获取报表权限组详细信息
     */
    @PreAuthorize("@ss.hasPermi('report:group:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(thridPageGroupService.selectThridPageGroupById(id));
    }

    /**
     * 新增报表权限组
     */
    @PreAuthorize("@ss.hasPermi('report:group:add')")
    @Log(title = "报表权限组", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ThridPageGroup thridPageGroup)
    {
        return toAjax(thridPageGroupService.insertThridPageGroup(thridPageGroup));
    }

    /**
     * 修改报表权限组
     */
    @PreAuthorize("@ss.hasPermi('report:group:edit')")
    @Log(title = "报表权限组", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ThridPageGroup thridPageGroup)
    {
        return toAjax(thridPageGroupService.updateThridPageGroup(thridPageGroup));
    }

    /**
     * 删除报表权限组
     */
    @PreAuthorize("@ss.hasPermi('report:group:remove')")
    @Log(title = "报表权限组", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(thridPageGroupService.deleteThridPageGroupByIds(ids));
    }
}
