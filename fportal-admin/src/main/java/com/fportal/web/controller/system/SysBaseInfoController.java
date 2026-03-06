package com.fportal.web.controller.system;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import javax.servlet.http.HttpServletResponse;

import com.fportal.system.domain.SysMobileAppBase;
import com.fportal.system.domain.SysUploadFile;
import com.fportal.system.service.ISysBillBusiTypeService;
import com.fportal.system.service.ISysUploadFileService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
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
import com.fportal.system.domain.SysBaseInfo;
import com.fportal.system.service.ISysBaseInfoService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 系统基础信息Controller
 *
 * @author zhouyh
 * @date 2025-07-28
 */
@RestController
@RequestMapping("/system/sysbaseinfo")
public class SysBaseInfoController extends BaseController {
    @Autowired
    private ISysBaseInfoService sysBaseInfoService;
    @Autowired
    private ISysUploadFileService sysUploadFileService;
    @Autowired
    private ISysBillBusiTypeService sysBillBusiTypeService;

    /**
     * 查询系统基础信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:sysbaseinfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysBaseInfo sysBaseInfo) {
        startPage();
        List<SysBaseInfo> list = sysBaseInfoService.selectSysBaseInfoList(sysBaseInfo);
        return getDataTable(list);
    }

    /**
     * 导出系统基础信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:sysbaseinfo:export')")
    @Log(title = "系统基础信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysBaseInfo sysBaseInfo) {
        List<SysBaseInfo> list = sysBaseInfoService.selectSysBaseInfoList(sysBaseInfo);
        ExcelUtil<SysBaseInfo> util = new ExcelUtil<SysBaseInfo>(SysBaseInfo.class);
        util.exportExcel(response, list, "系统基础信息数据");
    }

    /**
     * 获取系统基础信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:sysbaseinfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        SysBaseInfo sysBaseInfo = sysBaseInfoService.selectSysBaseInfoById(id);
        if (sysBaseInfo != null) {
            SysUploadFile sysUploadFile = new SysUploadFile();
            sysUploadFile.setBusiClassId(sysBaseInfo.getBusiClassId());
            sysUploadFile.setBusiTypeId(sysBaseInfo.getBusiTypeId());
            sysUploadFile.setBusiNo(sysBaseInfo.getBusiNo());
            sysUploadFile.setCommonTypeId(1L);

            List<SysUploadFile> list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if (list != null && list.size() > 0) {
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p -> p.getCreateTime() != null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if (newLogo.isPresent()) {
                    sysBaseInfo.setWhiteLogoUrl(newLogo.get().getFileUrl());
                }
            }
            sysUploadFile.setCommonTypeId(2L);
            list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if (list != null && list.size() > 0) {
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p -> p.getCreateTime() != null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if (newLogo.isPresent()) {
                    sysBaseInfo.setBlackLogoUrl(newLogo.get().getFileUrl());
                }
            }
            sysUploadFile.setCommonTypeId(3L);
            list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if (list != null && list.size() > 0) {
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p -> p.getCreateTime() != null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if (newLogo.isPresent()) {
                    sysBaseInfo.setLoginImgUrl(newLogo.get().getFileUrl());
                }
            }
            sysUploadFile.setCommonTypeId(4L);
            list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if (list != null && list.size() > 0) {
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p -> p.getCreateTime() != null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if (newLogo.isPresent()) {
                    sysBaseInfo.setBriefImgUrl(newLogo.get().getFileUrl());
                }
            }
        }

        return success(sysBaseInfo);
    }

    @PostMapping(value = "/pc")
    public AjaxResult getInfoPC(@RequestBody SysBaseInfo obj) {
        SysBaseInfo sysBaseInfo = sysBaseInfoService.selectSysBaseInfoById(obj.getId());
        if (sysBaseInfo != null) {
            SysUploadFile sysUploadFile = new SysUploadFile();
            sysUploadFile.setBusiClassId(sysBaseInfo.getBusiClassId());
            sysUploadFile.setBusiTypeId(sysBaseInfo.getBusiTypeId());
            sysUploadFile.setBusiNo(sysBaseInfo.getBusiNo());
            sysUploadFile.setCommonTypeId(1L);

            List<SysUploadFile> list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if (list != null && list.size() > 0) {
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p -> p.getCreateTime() != null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if (newLogo.isPresent()) {
                    sysBaseInfo.setWhiteLogoUrl(newLogo.get().getFileUrl());
                }
            }
            sysUploadFile.setCommonTypeId(2L);
            list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if (list != null && list.size() > 0) {
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p -> p.getCreateTime() != null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if (newLogo.isPresent()) {
                    sysBaseInfo.setBlackLogoUrl(newLogo.get().getFileUrl());
                }
            }
            sysUploadFile.setCommonTypeId(3L);
            list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if (list != null && list.size() > 0) {
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p -> p.getCreateTime() != null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if (newLogo.isPresent()) {
                    sysBaseInfo.setLoginImgUrl(newLogo.get().getFileUrl());
                }
            }
        }
        return success(sysBaseInfo);
    }

    @PostMapping(value = "/pcbrief")
    public AjaxResult getInfoPCBrief(@RequestBody SysBaseInfo obj) {
        SysBaseInfo sysBaseInfo = sysBaseInfoService.selectSysBaseInfoById(obj.getId());
        if (sysBaseInfo != null) {
            SysUploadFile sysUploadFile = new SysUploadFile();
            sysUploadFile.setBusiClassId(sysBaseInfo.getBusiClassId());
            sysUploadFile.setBusiTypeId(sysBaseInfo.getBusiTypeId());
            sysUploadFile.setBusiNo(sysBaseInfo.getBusiNo());
            sysUploadFile.setCommonTypeId(4L);

            List<SysUploadFile> list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
            if (list != null && list.size() > 0) {
                Optional<SysUploadFile> newLogo = list.stream()
                        .filter(p -> p.getCreateTime() != null)
                        .max(Comparator.comparing(SysUploadFile::getCreateTime));
                if (newLogo.isPresent()) {
                    sysBaseInfo.setBriefImgUrl(newLogo.get().getFileUrl());
                }
            }
        }
        return success(sysBaseInfo);

    }

    /**
     * 新增系统基础信息
     */
    @PreAuthorize("@ss.hasPermi('system:sysbaseinfo:add')")
    @Log(title = "系统基础信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysBaseInfo sysBaseInfo) {
        return toAjax(sysBaseInfoService.insertSysBaseInfo(sysBaseInfo));
    }

    /**
     * 修改系统基础信息
     */
    @PreAuthorize("@ss.hasPermi('system:sysbaseinfo:edit')")
    @Log(title = "系统基础信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysBaseInfo sysBaseInfo) {
        return toAjax(sysBaseInfoService.updateSysBaseInfo(sysBaseInfo));
    }

    /**
     * 修改系统基础信息
     */
    @PreAuthorize("@ss.hasPermi('system:sysbaseinfo:editsysbase')")
    @Log(title = "系统基础信息", businessType = BusinessType.UPDATE)
    @PutMapping("/editsysbase")
    public AjaxResult editSysBase(@RequestBody SysBaseInfo sysBaseInfo) {
        return toAjax(sysBaseInfoService.updateSysBaseInfoBase(sysBaseInfo));
    }

    @PreAuthorize("@ss.hasPermi('system:sysbaseinfo:editsysbrief')")
    @Log(title = "系统简介", businessType = BusinessType.UPDATE)
    @PutMapping("/editsysbrief")
    public AjaxResult editSysBrief(@Validated @RequestBody SysBaseInfo sysBaseInfo) {
        return toAjax(sysBaseInfoService.updateSysBaseInfoBrief(sysBaseInfo));
    }

    /**
     * 删除系统基础信息
     */
    @PreAuthorize("@ss.hasPermi('system:sysbaseinfo:remove')")
    @Log(title = "系统基础信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(sysBaseInfoService.deleteSysBaseInfoByIds(ids));
    }
}
