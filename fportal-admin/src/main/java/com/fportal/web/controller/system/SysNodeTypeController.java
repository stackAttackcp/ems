package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.system.domain.SysNodeClass;
import com.fportal.system.service.ISysNodeClassService;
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
import com.fportal.system.domain.SysNodeType;
import com.fportal.system.service.ISysNodeTypeService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 机构类型Controller
 * 
 * @author zhouyh
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/system/nodetype")
public class SysNodeTypeController extends BaseController
{
    @Autowired
    private ISysNodeTypeService sysNodeTypeService;
    @Autowired
    private ISysNodeClassService sysNodeClassService;

    /**
     * 查询机构类型列表
     */
    @PreAuthorize("@ss.hasPermi('system:nodetype:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysNodeType sysNodeType)
    {
        startPage();
        List<SysNodeType> list = sysNodeTypeService.selectSysNodeTypeList(sysNodeType);
        return getDataTable(list);
    }

    /**
     * 导出机构类型列表
     */
    @PreAuthorize("@ss.hasPermi('system:nodetype:export')")
    @Log(title = "机构类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysNodeType sysNodeType)
    {
        List<SysNodeType> list = sysNodeTypeService.selectSysNodeTypeList(sysNodeType);
        ExcelUtil<SysNodeType> util = new ExcelUtil<SysNodeType>(SysNodeType.class);
        util.exportExcel(response, list, "机构类型数据");
    }

    @PreAuthorize("@ss.hasPermi('system:nodetype:query')")
    @GetMapping("/nodeclasslist")
    public AjaxResult getSysNodeClassList(){
        AjaxResult ajax = AjaxResult.success();
        SysNodeClass sysNodeClass=new SysNodeClass();
        sysNodeClass.setInUse("1");
        List<SysNodeClass> list=sysNodeClassService.selectSysNodeClassList(sysNodeClass);
        ajax.put(AjaxResult.DATA_TAG,list);
        return ajax;
    }

    /**
     * 获取机构类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:nodetype:query')")
    @GetMapping(value = "/{nodeTypeId}")
    public AjaxResult getInfo(@PathVariable(value = "nodeTypeId", required = false) Long nodeTypeId)
    {
        AjaxResult ajax = AjaxResult.success();
        SysNodeType sysNodeType=  sysNodeTypeService.selectSysNodeTypeByNodeTypeId(nodeTypeId);
        ajax.put(AjaxResult.DATA_TAG, sysNodeType);
        SysNodeClass sysNodeClass=new SysNodeClass();
        sysNodeClass.setInUse("1");
        List<SysNodeClass> list=sysNodeClassService.selectSysNodeClassList(sysNodeClass);
        ajax.put("nodeClassList",list);
       // return success(sysNodeTypeService.selectSysNodeTypeByNodeTypeId(nodeTypeId));
        return ajax;
    }

    /**
     * 新增机构类型
     */
    @PreAuthorize("@ss.hasPermi('system:nodetype:add')")
    @Log(title = "机构类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysNodeType sysNodeType)
    {
        return toAjax(sysNodeTypeService.insertSysNodeType(sysNodeType));
    }

    /**
     * 修改机构类型
     */
    @PreAuthorize("@ss.hasPermi('system:nodetype:edit')")
    @Log(title = "机构类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysNodeType sysNodeType)
    {
        return toAjax(sysNodeTypeService.updateSysNodeType(sysNodeType));
    }

    /**
     * 删除机构类型
     */
    @PreAuthorize("@ss.hasPermi('system:nodetype:remove')")
    @Log(title = "机构类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{nodeTypeIds}")
    public AjaxResult remove(@PathVariable Long[] nodeTypeIds)
    {
        return toAjax(sysNodeTypeService.deleteSysNodeTypeByNodeTypeIds(nodeTypeIds));
    }
}
