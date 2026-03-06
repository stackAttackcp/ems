package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.SysBillBusiClass;
import com.fportal.system.service.ISysBillBusiClassService;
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
import com.fportal.system.domain.SysBillBusiType;
import com.fportal.system.service.ISysBillBusiTypeService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 工单业务小类Controller
 * 
 * @author zhouyh
 * @date 2025-05-06
 */
@RestController
@RequestMapping("/system/billbusitype")
public class SysBillBusiTypeController extends BaseController
{
    @Autowired
    private ISysBillBusiTypeService sysBillBusiTypeService;
    @Autowired
    private ISysBillBusiClassService sysBillBusiClassService;
    /**
     * 查询工单业务小类列表
     */
    @PreAuthorize("@ss.hasPermi('system:billbusitype:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysBillBusiType sysBillBusiType)
    {
        startPage();
        List<SysBillBusiType> list = sysBillBusiTypeService.selectSysBillBusiTypeList(sysBillBusiType);
        return getDataTable(list);
    }
    //获取业务大类下拉
    @PreAuthorize("@ss.hasPermi('system:billbusitype:list')")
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
    /**
     * 导出工单业务小类列表
     */
    @PreAuthorize("@ss.hasPermi('system:billbusitype:export')")
    @Log(title = "工单业务小类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysBillBusiType sysBillBusiType)
    {
        List<SysBillBusiType> list = sysBillBusiTypeService.selectSysBillBusiTypeList(sysBillBusiType);
        ExcelUtil<SysBillBusiType> util = new ExcelUtil<SysBillBusiType>(SysBillBusiType.class);
        util.exportExcel(response, list, "工单业务小类数据");
    }

    /**
     * 获取工单业务小类详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:billbusitype:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(sysBillBusiTypeService.selectSysBillBusiTypeById(id));
    }

    /**
     * 新增工单业务小类
     */
    @PreAuthorize("@ss.hasPermi('system:billbusitype:add')")
    @Log(title = "工单业务小类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysBillBusiType sysBillBusiType)
    {
        return toAjax(sysBillBusiTypeService.insertSysBillBusiType(sysBillBusiType));
    }

    /**
     * 修改工单业务小类
     */
    @PreAuthorize("@ss.hasPermi('system:billbusitype:edit')")
    @Log(title = "工单业务小类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysBillBusiType sysBillBusiType)
    {
        return toAjax(sysBillBusiTypeService.updateSysBillBusiType(sysBillBusiType));
    }

    /**
     * 删除工单业务小类
     */
    @PreAuthorize("@ss.hasPermi('system:billbusitype:remove')")
    @Log(title = "工单业务小类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sysBillBusiTypeService.deleteSysBillBusiTypeByIds(ids));
    }
}
