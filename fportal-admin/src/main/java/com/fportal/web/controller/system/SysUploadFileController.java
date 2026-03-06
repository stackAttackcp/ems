package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.SysBillBusiClass;
import com.fportal.system.domain.SysBillBusiType;
import com.fportal.system.service.ISysBillBusiClassService;
import com.fportal.system.service.ISysBillBusiTypeService;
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
import com.fportal.system.domain.SysUploadFile;
import com.fportal.system.service.ISysUploadFileService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 上传文件信息Controller
 * 
 * @author zhouyh
 * @date 2025-06-05
 */
@RestController
@RequestMapping("/system/uploadfile")
public class SysUploadFileController extends BaseController
{
    @Autowired
    private ISysUploadFileService sysUploadFileService;
    @Autowired
    private ISysBillBusiTypeService sysBillBusiTypeService;
    @Autowired
    private ISysBillBusiClassService sysBillBusiClassService;
    /**
     * 查询上传文件信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:uploadfile:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysUploadFile sysUploadFile)
    {
        startPage();
        List<SysUploadFile> list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
        return getDataTable(list);
    }
    //获取业务大类下拉
    @PreAuthorize("@ss.hasPermi('system:uploadfile:list')")
    @GetMapping("/billbusiclassselect")
    public AjaxResult getSysBillBusiClassSelect(){
        AjaxResult ajax = AjaxResult.success();
        SysBillBusiClass sysBillBusiClass=new SysBillBusiClass();
        sysBillBusiClass.setInUse(1);
        List<SysBillBusiClass> list=sysBillBusiClassService.selectSysBillBusiClassList(sysBillBusiClass);
        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(list,"id","busiClass");
        ajax.put(AjaxResult.DATA_TAG,rl);
        return ajax;
    }
    ////获取业务小类下拉
    @PreAuthorize("@ss.hasPermi('system:uploadfile:list')")
    @GetMapping("/billbusitypeselect")
    public AjaxResult getSysBillBusiTypeSelect(Long busiClassId) {
        AjaxResult ajax = AjaxResult.success();
        SysBillBusiType sysBillBusiType = new SysBillBusiType();
        sysBillBusiType.setBusiClassId(busiClassId);
        sysBillBusiType.setInUse(1);
        List<SysBillBusiType> list = sysBillBusiTypeService.selectSysBillBusiTypeList(sysBillBusiType);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "busiType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    /**
     * 导出上传文件信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:uploadfile:export')")
    @Log(title = "上传文件信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysUploadFile sysUploadFile)
    {
        List<SysUploadFile> list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
        ExcelUtil<SysUploadFile> util = new ExcelUtil<SysUploadFile>(SysUploadFile.class);
        util.exportExcel(response, list, "上传文件信息数据");
    }

    /**
     * 获取上传文件信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:uploadfile:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(sysUploadFileService.selectSysUploadFileById(id));
    }

    /**
     * 新增上传文件信息
     */
    @PreAuthorize("@ss.hasPermi('system:uploadfile:add')")
    @Log(title = "上传文件信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysUploadFile sysUploadFile)
    {
        return toAjax(sysUploadFileService.insertSysUploadFile(sysUploadFile));
    }

    /**
     * 修改上传文件信息
     */
    @PreAuthorize("@ss.hasPermi('system:uploadfile:edit')")
    @Log(title = "上传文件信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysUploadFile sysUploadFile)
    {
        return toAjax(sysUploadFileService.updateSysUploadFile(sysUploadFile));
    }
    @PreAuthorize("@ss.hasPermi('system:uploadfile:edit')")
    @Log(title = "上传文件信息", businessType = BusinessType.UPDATE)
    @PutMapping("/editstate")
    public AjaxResult editFileState(@RequestBody  SysUploadFile sysUploadFile)
    {
        return toAjax(sysUploadFileService.updateSysUploadFileStateByIds(sysUploadFile));
    }
    /**
     * 删除上传文件信息
     */
    @PreAuthorize("@ss.hasPermi('system:uploadfile:remove')")
    @Log(title = "上传文件信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sysUploadFileService.deleteSysUploadFileByIds(ids));
    }
}
