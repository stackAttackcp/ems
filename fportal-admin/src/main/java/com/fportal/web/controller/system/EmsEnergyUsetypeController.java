package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.system.domain.EmsEnergy;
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
import com.fportal.system.domain.EmsEnergyUsetype;
import com.fportal.system.service.IEmsEnergyUsetypeService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 能源用途Controller
 * 
 * @author wanjc
 * @date 2025-06-24
 */
@RestController
@RequestMapping("/ems/usetype")
public class EmsEnergyUsetypeController extends BaseController
{
    @Autowired
    private IEmsEnergyUsetypeService emsEnergyUsetypeService;

    /**
     * 查询能源用途列表
     */
    @PreAuthorize("@ss.hasPermi('ems:usetype:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergyUsetype emsEnergyUsetype)
    {
        startPage();
        List<EmsEnergyUsetype> list = emsEnergyUsetypeService.selectEmsEnergyUsetypeList(emsEnergyUsetype);
        return getDataTable(list);
    }

    //获取能源用途信息下拉
    @PreAuthorize("@ss.hasPermi('ems:usetype:list')")
    @GetMapping("/energyusetypeselect")
    public AjaxResult getEnergyUseTypeSelect(){
        AjaxResult ajax = AjaxResult.success();
        EmsEnergyUsetype emsEnergyUsetype=new EmsEnergyUsetype();
        List<EmsEnergyUsetype> list = emsEnergyUsetypeService.selectEmsEnergyUsetypeList(emsEnergyUsetype);
        ajax.put(AjaxResult.DATA_TAG,list);
        return ajax;
    }

    /**
     * 导出能源用途列表
     */
    @PreAuthorize("@ss.hasPermi('ems:usetype:export')")
    @Log(title = "能源用途", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsEnergyUsetype emsEnergyUsetype)
    {
        List<EmsEnergyUsetype> list = emsEnergyUsetypeService.selectEmsEnergyUsetypeList(emsEnergyUsetype);
        ExcelUtil<EmsEnergyUsetype> util = new ExcelUtil<EmsEnergyUsetype>(EmsEnergyUsetype.class);
        util.exportExcel(response, list, "能源用途数据");
    }

    /**
     * 获取能源用途详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:usetype:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsEnergyUsetypeService.selectEmsEnergyUsetypeById(id));
    }

    /**
     * 新增能源用途
     */
    @PreAuthorize("@ss.hasPermi('ems:usetype:add')")
    @Log(title = "能源用途", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsEnergyUsetype emsEnergyUsetype)
    {
        return toAjax(emsEnergyUsetypeService.insertEmsEnergyUsetype(emsEnergyUsetype));
    }

    /**
     * 修改能源用途
     */
    @PreAuthorize("@ss.hasPermi('ems:usetype:edit')")
    @Log(title = "能源用途", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsEnergyUsetype emsEnergyUsetype)
    {
        return toAjax(emsEnergyUsetypeService.updateEmsEnergyUsetype(emsEnergyUsetype));
    }

    /**
     * 删除能源用途
     */
    @PreAuthorize("@ss.hasPermi('ems:usetype:remove')")
    @Log(title = "能源用途", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsEnergyUsetypeService.deleteEmsEnergyUsetypeByIds(ids));
    }
}
