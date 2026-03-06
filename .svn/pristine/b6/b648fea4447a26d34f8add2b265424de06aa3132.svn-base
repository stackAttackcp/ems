package com.fportal.web.controller.system;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.utils.BillBusiCodeUtils;
import com.fportal.system.domain.SysBillBusiType;
import com.fportal.system.domain.SysUploadFile;
import com.fportal.system.service.ISysBillBusiTypeService;
import com.fportal.system.service.ISysUploadFileService;
import org.apache.logging.log4j.util.PropertySource;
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
import com.fportal.system.domain.SysMobileAppBase;
import com.fportal.system.service.ISysMobileAppBaseService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 移动端信息Controller
 * 
 * @author zhouyh
 * @date 2025-07-23
 */
@RestController
@RequestMapping("/system/mobileappbase")
public class SysMobileAppBaseController extends BaseController
{
    @Autowired
    private ISysMobileAppBaseService sysMobileAppBaseService;
    @Autowired
    private ISysUploadFileService sysUploadFileService;
    @Autowired
    private ISysBillBusiTypeService sysBillBusiTypeService;
    /**
     * 查询移动端信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:mobileappbase:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysMobileAppBase sysMobileAppBase)
    {
        startPage();
        List<SysMobileAppBase> list = sysMobileAppBaseService.selectSysMobileAppBaseList(sysMobileAppBase);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('system:mobileappbase:list')")
    @GetMapping("/listturnimg")
    public TableDataInfo listTurnImg(SysMobileAppBase sysMobileAppBase)
    {
        List<SysMobileAppBase> list = sysMobileAppBaseService.selectSysMobileAppBaseList(sysMobileAppBase);
        if(list!=null&&list.size()>0){
            SysUploadFile sysUploadFile=new SysUploadFile();
            sysUploadFile.setBusiClassId(list.get(0).getBusiClassId());
            sysUploadFile.setBusiTypeId(list.get(0).getBusiTypeId());
            sysUploadFile.setBusiNo(list.get(0).getBusiNo());
            sysUploadFile.setCommonTypeId(3L);

            List<SysUploadFile> reslist=sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            return getDataTable(reslist);
        }

        return getDataTable(new ArrayList<>());
    }
    @GetMapping("/mobile/listturnimg")
    public TableDataInfo listTurnImgMobile(SysMobileAppBase sysMobileAppBase)
    {
        return listTurnImg(sysMobileAppBase);
    }

    /**
     * 导出移动端信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:mobileappbase:export')")
    @Log(title = "移动端信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysMobileAppBase sysMobileAppBase)
    {
        List<SysMobileAppBase> list = sysMobileAppBaseService.selectSysMobileAppBaseList(sysMobileAppBase);
        ExcelUtil<SysMobileAppBase> util = new ExcelUtil<SysMobileAppBase>(SysMobileAppBase.class);
        util.exportExcel(response, list, "移动端信息数据");
    }

    /**
     * 获取移动端信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:mobileappbase:list')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        SysMobileAppBase sysMobileAppBase=sysMobileAppBaseService.selectSysMobileAppBaseById(id);
        if(sysMobileAppBase!=null){
            SysUploadFile sysUploadFile=new SysUploadFile();
            sysUploadFile.setBusiClassId(sysMobileAppBase.getBusiClassId());
            sysUploadFile.setBusiTypeId(sysMobileAppBase.getBusiTypeId());
            sysUploadFile.setBusiNo(sysMobileAppBase.getBusiNo());
            sysUploadFile.setCommonTypeId(1L);

            List<SysUploadFile> list=sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if(list!=null&&list.size()>0){
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p->p.getCreateTime()!=null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if(newLogo.isPresent()){
                    sysMobileAppBase.setLogoImgUrl(newLogo.get().getFileUrl());
                }
            }
            sysUploadFile.setCommonTypeId(2L);
            list=sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if(list!=null&&list.size()>0){
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p->p.getCreateTime()!=null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if(newLogo.isPresent()){
                    sysMobileAppBase.setIndexImgUrl(newLogo.get().getFileUrl());
                }
            }
        }

        return success(sysMobileAppBase);
    }

    @PostMapping(value = "/mobile")
    public AjaxResult getInfoMobile(@RequestBody SysMobileAppBase sysMobileAppBase)
    {
       return getInfo(sysMobileAppBase.getId());
    }
    /**
     * 新增移动端信息
     */
    @PreAuthorize("@ss.hasPermi('system:mobileappbase:add')")
    @Log(title = "移动端信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysMobileAppBase sysMobileAppBase)
    {
        //预处理，生成唯一的流水单号
        if (sysMobileAppBase.getBusiTypeId() != null) {
            SysBillBusiType sysBillBusiType = sysBillBusiTypeService.selectSysBillBusiTypeById(sysMobileAppBase.getBusiTypeId());
            if (sysBillBusiType != null) {
                String code = BillBusiCodeUtils.getBillBusiCode(sysBillBusiType.getBusiCode(), sysBillBusiType.getTypeCode());
                sysMobileAppBase.setBusiNo(code);
            }
        }

        return toAjax(sysMobileAppBaseService.insertSysMobileAppBase(sysMobileAppBase));
    }

    /**
     * 修改移动端信息
     */
    @PreAuthorize("@ss.hasPermi('system:mobileappbase:edit')")
    @Log(title = "移动端信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysMobileAppBase sysMobileAppBase)
    {
        return toAjax(sysMobileAppBaseService.updateSysMobileAppBase(sysMobileAppBase));
    }

    /**
     * 删除移动端信息
     */
    @PreAuthorize("@ss.hasPermi('system:mobileappbase:remove')")
    @Log(title = "移动端信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sysMobileAppBaseService.deleteSysMobileAppBaseByIds(ids));
    }
    //轮播图删除
    @PreAuthorize("@ss.hasPermi('system:mobileappbase:remove')")
    @Log(title = "移动端信息轮播图", businessType = BusinessType.DELETE)
    @DeleteMapping("/removeturnimg/{ids}")
    public AjaxResult removeTurnImg(@PathVariable Long ids)
    {
        return toAjax(sysUploadFileService.deleteSysUploadFileById(ids));
    }

}
