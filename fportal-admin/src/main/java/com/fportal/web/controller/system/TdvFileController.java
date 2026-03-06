package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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
import com.fportal.system.domain.TdvFile;
import com.fportal.system.service.ITdvFileService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * tdv文件Controller
 * 
 * @author ruoyi
 * @date 2025-03-12
 */
@Api("文件基本信息API测试")
@RestController
@RequestMapping("/system/file")
public class TdvFileController extends BaseController
{
    @Autowired
    private ITdvFileService tdvFileService;

    /**
     * 查询tdv文件列表
     */
    @ApiOperation("获取用户列表")
    @PreAuthorize("@ss.hasPermi('system:file:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdvFile tdvFile)
    {
        startPage();
        List<TdvFile> list = tdvFileService.selectTdvFileList(tdvFile);
        return getDataTable(list);
    }

    /**
     * 导出tdv文件列表
     */
    @PreAuthorize("@ss.hasPermi('system:file:export')")
    @Log(title = "tdv文件", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdvFile tdvFile)
    {
        List<TdvFile> list = tdvFileService.selectTdvFileList(tdvFile);
        ExcelUtil<TdvFile> util = new ExcelUtil<TdvFile>(TdvFile.class);
        util.exportExcel(response, list, "tdv文件数据");
    }

    /**
     * 获取tdv文件详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:file:query')")
    @GetMapping(value = "/{tdvFileId}")
    public AjaxResult getInfo(@PathVariable("tdvFileId") Long tdvFileId)
    {
        return success(tdvFileService.selectTdvFileByTdvFileId(tdvFileId));
    }

    /**
     * 新增tdv文件
     */
    @PreAuthorize("@ss.hasPermi('system:file:add')")
    @Log(title = "tdv文件", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdvFile tdvFile)
    {
        return toAjax(tdvFileService.insertTdvFile(tdvFile));
    }

    /**
     * 修改tdv文件
     */
    @PreAuthorize("@ss.hasPermi('system:file:edit')")
    @Log(title = "tdv文件", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdvFile tdvFile)
    {
        return toAjax(tdvFileService.updateTdvFile(tdvFile));
    }

    /**
     * 删除tdv文件
     */
    @PreAuthorize("@ss.hasPermi('system:file:remove')")
    @Log(title = "tdv文件", businessType = BusinessType.DELETE)
	@DeleteMapping("/{tdvFileIds}")
    public AjaxResult remove(@PathVariable Long[] tdvFileIds)
    {
        return toAjax(tdvFileService.deleteTdvFileByTdvFileIds(tdvFileIds));
    }
}
