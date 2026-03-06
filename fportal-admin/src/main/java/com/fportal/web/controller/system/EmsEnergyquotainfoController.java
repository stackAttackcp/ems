package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.*;
import com.fportal.system.service.*;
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
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 能源定额管理Controller
 * 
 * @author chengp
 * @date 2025-07-29
 */
@RestController
@RequestMapping("/ems/energyquotainfo")
public class EmsEnergyquotainfoController extends BaseController
{
    @Autowired
    private IEmsEnergyquotainfoService emsEnergyquotainfoService;
    @Autowired
    private IEmsEnergyService emsEnergyService;
    @Autowired
    private IEmsDeptproducttypesService emsDeptproducttypesService;
    @Autowired
    private IEmsCalctorenergyformulasService emsCalctorenergyformulasService;
    /**
     * 查询能源定额管理列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergyquotainfo emsEnergyquotainfo)
    {
        startPage();
        List<EmsEnergyquotainfo> list = emsEnergyquotainfoService.selectEmsEnergyquotainfoList(emsEnergyquotainfo);
        return getDataTable(list);
    }
    //根据节点加载产品
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:list')")
    @GetMapping("/getProductByCalctorid")
    public AjaxResult getProductByCalctorid(Long calctorid)
    {
        AjaxResult ajax = AjaxResult.success();
        EmsDeptproducttypes emsDeptproducttypes = new EmsDeptproducttypes();
        emsDeptproducttypes.setDeptId(calctorid);
        List<EmsDeptproducttypes> Productlist=emsDeptproducttypesService.selectEmsDeptproducttypesList(emsDeptproducttypes);
        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(Productlist,"producttypeId","productType");
        ajax.put(AjaxResult.DATA_TAG,rl);

        return ajax;
    }
    //根据节点加载能源和能源用途
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:list')")
    @GetMapping("/getenergyByCalctorid")
    public AjaxResult getenergyByCalctorid(Long calctorid)
    {
        AjaxResult ajax = AjaxResult.success();
        EmsCalctorenergyformulas emsDeptproducttypes = new EmsCalctorenergyformulas();
        emsDeptproducttypes.setCalctorId(calctorid);
        List<EmsCalctorenergyformulas> list=emsCalctorenergyformulasService.selectEmsCalctorenergyformulasList(emsDeptproducttypes);
        ajax.put(AjaxResult.DATA_TAG,list);
        return ajax;
    }
    //根据能源加载单位
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:list')")
    @GetMapping("/getunitByEnergyid/{energyid}")
    public AjaxResult getunitByEnergyid(@PathVariable("energyid") Long energyid)
    {
        AjaxResult ajax = AjaxResult.success();
        EmsEnergy emsEnergy=new EmsEnergy();
        emsEnergy.setId(energyid);
        List<EmsEnergy> list=emsEnergyService.selectEmsEnergyList(emsEnergy);
        ajax.put(AjaxResult.DATA_TAG,list);
        return ajax;
    }
    //根据能源加载折标系数
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:list')")
    @GetMapping("/getenergycoalByEnergyid/{energyid}")
    public AjaxResult getenergycoalByEnergyid(@PathVariable("energyid") Long energyid)
    {
        AjaxResult ajax = AjaxResult.success();
        EmsEnergy emsEnergy=emsEnergyService.selectEmsEnergyById(energyid);
        ajax.put(AjaxResult.DATA_TAG,emsEnergy);
        return ajax;
    }
    /**
     * 导出能源定额管理列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:export')")
    @Log(title = "能源定额管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsEnergyquotainfo emsEnergyquotainfo)
    {
        List<EmsEnergyquotainfo> list = emsEnergyquotainfoService.selectEmsEnergyquotainfoList(emsEnergyquotainfo);
        ExcelUtil<EmsEnergyquotainfo> util = new ExcelUtil<EmsEnergyquotainfo>(EmsEnergyquotainfo.class);
        util.exportExcel(response, list, "能源定额管理数据");
    }

    /**
     * 获取能源定额管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsEnergyquotainfoService.selectEmsEnergyquotainfoById(id));
    }
    /**
     * 新增能源定额管理
     */
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:add')")
    @Log(title = "能源定额管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsEnergyquotainfo emsEnergyquotainfo)
    {
        return toAjax(emsEnergyquotainfoService.insertEmsEnergyquotainfo(emsEnergyquotainfo));
    }

    /**
     * 修改能源定额管理
     */
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:edit')")
    @Log(title = "能源定额管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsEnergyquotainfo emsEnergyquotainfo)
    {
        return toAjax(emsEnergyquotainfoService.updateEmsEnergyquotainfo(emsEnergyquotainfo));
    }

    /**
     * 删除能源定额管理
     */
    @PreAuthorize("@ss.hasPermi('ems:energyquotainfo:remove')")
    @Log(title = "能源定额管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsEnergyquotainfoService.deleteEmsEnergyquotainfoByIds(ids));
    }
}
