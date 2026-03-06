package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.EmsEnergyType;
import com.fportal.system.domain.EmsEnergyUnit;
import com.fportal.system.domain.SysNodeClass;
import com.fportal.system.service.IEmsEnergyTypeService;
import com.fportal.system.service.IEmsEnergyUnitService;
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
import com.fportal.system.domain.EmsEnergy;
import com.fportal.system.service.IEmsEnergyService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 能源信息Controller
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
@RestController
@RequestMapping("/ems/energy")
public class EmsEnergyController extends BaseController
{
    @Autowired
    private IEmsEnergyService emsEnergyService;
    @Autowired
    private IEmsEnergyTypeService emsEnergyTypeService;
    @Autowired
    private IEmsEnergyUnitService emsEnergyUnitService;

    ////获取物料计量单位下拉
    @PreAuthorize("@ss.hasPermi('ems:energy:list')")
    @GetMapping("/energyunitselect")
    public AjaxResult getThingUnitSelect(){
        AjaxResult ajax = AjaxResult.success();
        EmsEnergyUnit emsEnergyUnit=new EmsEnergyUnit();
        List<EmsEnergyUnit> list=emsEnergyUnitService.selectEmsEnergyUnitList(emsEnergyUnit);
        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(list,"id","unitType");
        ajax.put(AjaxResult.DATA_TAG,rl);
        return ajax;
    }

    //获取能源信息下拉
    @PreAuthorize("@ss.hasPermi('ems:energy:list')")
    @GetMapping("/energyselect")
    public AjaxResult getEnergySelect(){
        AjaxResult ajax = AjaxResult.success();
        EmsEnergy emsEnergy=new EmsEnergy();
        List<EmsEnergy> list = emsEnergyService.selectEmsEnergyList(emsEnergy);
//        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(list,"id","energyname");
        ajax.put(AjaxResult.DATA_TAG,list);
        return ajax;
    }

    /**
     * 查询能源信息列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energy:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergy emsEnergy)
    {
        startPage();
        List<EmsEnergy> list = emsEnergyService.selectEmsEnergyList(emsEnergy);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('ems:energy:list')")
    @GetMapping("/energytypelist")
    public AjaxResult getSysNodeClassList(){
        AjaxResult ajax = AjaxResult.success();
        EmsEnergyType emsEnergyType=new EmsEnergyType();
        //emsEnergyType.setInUse("1");
        List<EmsEnergyType> list=emsEnergyTypeService.selectEmsEnergyTypeList(emsEnergyType);
        ajax.put(AjaxResult.DATA_TAG,list);
        return ajax;
    }
    /**
     * 导出能源信息列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energy:export')")
    @Log(title = "能源信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsEnergy emsEnergy)
    {
        List<EmsEnergy> list = emsEnergyService.selectEmsEnergyList(emsEnergy);
        ExcelUtil<EmsEnergy> util = new ExcelUtil<EmsEnergy>(EmsEnergy.class);
        util.exportExcel(response, list, "能源信息数据");
    }

    /**
     * 获取能源信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energy:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsEnergyService.selectEmsEnergyById(id));
    }

    /**
     * 新增能源信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energy:add')")
    @Log(title = "能源信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsEnergy emsEnergy)
    {
        return toAjax(emsEnergyService.insertEmsEnergy(emsEnergy));
    }

    /**
     * 修改能源信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energy:edit')")
    @Log(title = "能源信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsEnergy emsEnergy)
    {
        return toAjax(emsEnergyService.updateEmsEnergy(emsEnergy));
    }

    /**
     * 删除能源信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energy:remove')")
    @Log(title = "能源信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsEnergyService.deleteEmsEnergyByIds(ids));
    }
}
