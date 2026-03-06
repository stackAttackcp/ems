package com.fportal.web.controller.common;

/**
 * @author zhouyh
 * @date 2025/8/7 14:10
 * @description: 公共下拉控制器
 */

import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.*;
import com.fportal.system.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/commonselect")
public class CommonSelectController {
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);
    @Autowired
    private IEmsEnergyUnitService emsEnergyUnitService;
    @Autowired
    private IEmsEnergyTypeService emsEnergyTypeService;
    @Autowired
    private IEmsEnergyService emsEnergyService;
    @Autowired
    private IEmsEnergyUsetypeService emsEnergyUsetypeService;
    @Autowired
    private IProducttypeinfoService producttypeinfoService;
    @Autowired
    private ISysNodeTypeService sysNodeTypeService;
    @Autowired
    private IEmsMetersService emsMetersService;
    @Autowired
    private ISysDeptService deptService;

    ////获取物料【计量单位】下拉 【无权限】
    //@PreAuthorize("@ss.hasPermi('ems:energy:list') or @ss.hasPermi('ems:producttypeinfo:list')")
    @GetMapping("/energyunitselect")
    public AjaxResult getThingUnitSelect() {
        AjaxResult ajax = AjaxResult.success();
        EmsEnergyUnit emsEnergyUnit = new EmsEnergyUnit();
        List<EmsEnergyUnit> list = emsEnergyUnitService.selectEmsEnergyUnitList(emsEnergyUnit);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "unitType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    ////获取【能源类型】下拉 【无权限】
    //@PreAuthorize("@ss.hasPermi('ems:energy:list')")
    @GetMapping("/energytypeselect")
    public AjaxResult getEnergyTypeSelect() {
        AjaxResult ajax = AjaxResult.success();
        EmsEnergyType emsEnergyType = new EmsEnergyType();
        //emsEnergyType.setInUse("1");
        List<EmsEnergyType> list = emsEnergyTypeService.selectEmsEnergyTypeList(emsEnergyType);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "energytype");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;

    }

    ////获取【能源介质】下拉 【无权限】
    @GetMapping("/energyselect")
    public AjaxResult getEnergySelect(EmsEnergy emsEnergy) {
        AjaxResult ajax = AjaxResult.success();
        //EmsEnergy emsEnergy=new EmsEnergy();
        List<EmsEnergy> list = emsEnergyService.selectEmsEnergyList(emsEnergy);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "energyname");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    //productTypeModelSpec
    ////获取【能源用途】下拉 【无权限】
    //@PreAuthorize("@ss.hasPermi('ems:usetype:list')")
    @GetMapping("/energyusetypeselect")
    public AjaxResult getEnergyUseTypeSelect() {
        AjaxResult ajax = AjaxResult.success();
        EmsEnergyUsetype emsEnergyUsetype = new EmsEnergyUsetype();
        List<EmsEnergyUsetype> list = emsEnergyUsetypeService.selectEmsEnergyUsetypeList(emsEnergyUsetype);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "energyusetype");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    ////获取【产品类型】下拉 【无权限】
    @GetMapping("/producttypeselect")
    public AjaxResult getProductTypeSelect(Producttypeinfo producttypeinfo) {
        AjaxResult ajax = AjaxResult.success();
        List<Producttypeinfo> list = producttypeinfoService.selectProducttypeinfoList(producttypeinfo);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "producttypeid", "productTypeModelSpec");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    ////获取【计量类型】(原能管叫仪表类型)下拉 【无权限】
    @GetMapping("/metertypeselect")
    public AjaxResult getMeterTypeSelect() {
        AjaxResult ajax = AjaxResult.success();
        SysNodeType sysNodeType = new SysNodeType();
        sysNodeType.setNodeClassId(1004L);
        sysNodeType.setStatus("1");
        List<SysNodeType> list = sysNodeTypeService.selectSysNodeTypeList(sysNodeType);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "nodeTypeId", "nodeType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    ////获取【仪表】下拉 【带数据权限】【也需要带页面权限】
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:meterconfig') " +
            "or @ss.hasPermi('ems:meterenergyteamdata:list')" +
            " or @ss.hasPermi('ems:meterenergydaydata:list') "+
            " or @ss.hasPermi('ems:meterenergymonthdata:list') "+
            " or @ss.hasPermi('ems:calctorenergyformulas:maplist') "+
            " or @ss.hasPermi('ems:calctorenergyformulas:list') "+
            " or @ss.hasPermi('ems:calctorenergyformuladayhistory:list') ")
    @GetMapping("/meterselect")
    public AjaxResult getMeterSelect(EmsMeters emsMeters) {
        AjaxResult ajax = AjaxResult.success();
        emsMeters.setMeterstate(1L);
        List<EmsMeters> list = emsMetersService.selectEmsMetersList(emsMeters);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "metername");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    ////获取【节点类型，含组织机构】下拉 【无权限】
    @GetMapping("/nodetypeselect")
    public AjaxResult getNodeTypeSelect(SysNodeType sysNodeType) {
        AjaxResult ajax = AjaxResult.success();
        Long[] ids = new Long[1];
        ids[0] = 1004L;
        sysNodeType.setNodeClassIdNotIn(ids);
        sysNodeType.setStatus("1");
        List<SysNodeType> list = sysNodeTypeService.selectSysNodeTypeList(sysNodeType);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "nodeTypeId", "nodeType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    ////获取【节点，含组织机构】下拉 【带数据权限】【也需要带页面权限】
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:deviceconfig')"+" or @ss.hasPermi('ems:energydunitusingalarm:list')"+
            " or @ss.hasPermi('ems:energyquotainfo:list')"+" or @ss.hasPermi('ems:calctorenergydaydata:list')"+
            " or @ss.hasPermi('ems:calctorenergymonthdata:list')"+" or @ss.hasPermi('ems:calctorenergyteamdata:list')"+
            " or @ss.hasPermi('ems:energydayquotadata:list')"+" or @ss.hasPermi('ems:energymonthquotadata:list')"+
            " or @ss.hasPermi('ems:calctorenergymonthtrend:list')"+" or @ss.hasPermi('ems:calctorenergydaytrend:list')"+
            " or @ss.hasPermi('ems:energyPerformanceAppraisal:list')"+" or @ss.hasPermi('ems:energyhistoryrecord:list')"+
            " or @ss.hasPermi('ems:proudctdaydata:list')"+" or @ss.hasPermi('ems:deptproducttypes:list')"
            +" or @ss.hasPermi('ems:calctorenergyformulas:list')"+" or @ss.hasPermi('ems:calctorenergyformuladayhistory:list')" )
    @GetMapping("/nodeselect")
    public AjaxResult getNodeSelect(SysDept sysDept) {
        AjaxResult ajax = AjaxResult.success();
        sysDept.setStatus("0");
        sysDept.setDelFlag("0");
        List<SysDept> list = deptService.selectDeptList(sysDept);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "deptId", "deptName");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }
}

