package com.fportal.web.controller.system;

import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.EmsCalctorenergydaydata;
import com.fportal.system.domain.EmsEnergy;
import com.fportal.system.domain.EmsEnergyUsetype;
import com.fportal.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author zhouyh
 * @date 2025/7/9 15:07
 * @description: 节点月能耗趋势
 */
@RestController
@RequestMapping("/ems/calctorenergydaytrend")
public class EmsCalctorenergydaytrendController extends BaseController{

    @Autowired
    private IEmsCalctorenergydaydataService emsCalctorenergydaydataService;
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private IEmsEnergyService emsEnergyService;
    @Autowired
    private IEmsEnergyUsetypeService emsEnergyUsetypeService;
    /**
     * 查询节点月能耗趋势列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergydaytrend:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsCalctorenergydaydata emsCalctorenergydaydata)
    {
        //时间范围预处理
        if(emsCalctorenergydaydata.getReportdayrange()!=null&&!emsCalctorenergydaydata.getReportdayrange().isEmpty()){
            String[] days= emsCalctorenergydaydata.getReportdayrange().split(",");
            if(days!=null&&days.length==2){
                emsCalctorenergydaydata.setReportdaystart(days[0]);
                emsCalctorenergydaydata.setReportdayend((days[1]));
            }
        }
        startPage();

        List<EmsCalctorenergydaydata> list = emsCalctorenergydaydataService.selectEmsCalctorenergydaydataList(emsCalctorenergydaydata);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('ems:calctorenergydaytrend:list')")
    @GetMapping("/listall")
    public TableDataInfo listAll(EmsCalctorenergydaydata emsCalctorenergydaydata)
    {
        //时间范围预处理
        if(emsCalctorenergydaydata.getReportdayrange()!=null&&!emsCalctorenergydaydata.getReportdayrange().isEmpty()){
            String[] days= emsCalctorenergydaydata.getReportdayrange().split(",");
            if(days!=null&&days.length==2){
                emsCalctorenergydaydata.setReportdaystart(days[0]);
                emsCalctorenergydaydata.setReportdayend((days[1]));
            }
        }
        List<EmsCalctorenergydaydata> list = emsCalctorenergydaydataService.selectEmsCalctorenergydaydataList(emsCalctorenergydaydata);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('ems:calctorenergydaytrend:list')")
    @GetMapping("/listall1")
    public TableDataInfo listAll1(EmsCalctorenergydaydata emsCalctorenergydaydata)
    {
        //时间范围预处理
        if(emsCalctorenergydaydata.getReportdayrange()!=null&&!emsCalctorenergydaydata.getReportdayrange().isEmpty()){
            String[] days= emsCalctorenergydaydata.getReportdayrange().split(",");
            if(days!=null&&days.length==2){
                emsCalctorenergydaydata.setReportdaystart(days[0]);
                emsCalctorenergydaydata.setReportdayend((days[1]));
            }
        }
        List<EmsCalctorenergydaydata> list = emsCalctorenergydaydataService.selectEmsCalctorenergydaydataList1(emsCalctorenergydaydata);
        return getDataTable(list);
    }
    //搜索框下拉
//    @PreAuthorize("@ss.hasPermi('ems:calctorenergydaytrend:list')")
//    @GetMapping("/calctorsselect/{orgid}")
//    public AjaxResult geCalctorsSelect(@PathVariable("orgid") Long orgid){
//        AjaxResult ajax = AjaxResult.success();
//        //EmsEnergy emsEnergy=new EmsEnergy();
//        List<SysDept> sysDeptList = deptService.selectChildrenDeptById(orgid);
//        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(sysDeptList,"deptId","deptName");
//        ajax.put(AjaxResult.DATA_TAG,rl);
//        return ajax;
//    }
//    //搜索框下拉
//    @PreAuthorize("@ss.hasPermi('ems:calctorenergydaytrend:list')")
//    @GetMapping("/energyselect")
//    public AjaxResult getEnergySelect(){
//        AjaxResult ajax = AjaxResult.success();
//        EmsEnergy emsEnergy=new EmsEnergy();
//        List<EmsEnergy> list=emsEnergyService.selectEmsEnergyList(emsEnergy);
//        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(list,"id","energyname");
//        ajax.put(AjaxResult.DATA_TAG,rl);
//        return ajax;
//    }
//    //搜索框下拉
//    @PreAuthorize("@ss.hasPermi('ems:calctorenergydaytrend:list')")
//    @GetMapping("/energyusetypeselect")
//    public AjaxResult getEnergyUseSelect(){
//        AjaxResult ajax = AjaxResult.success();
//        EmsEnergyUsetype emsEnergyUsetype=new EmsEnergyUsetype();
//        List<EmsEnergyUsetype> list=emsEnergyUsetypeService.selectEmsEnergyUsetypeList(emsEnergyUsetype);
//        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(list,"id","energyusetype");
//        ajax.put(AjaxResult.DATA_TAG,rl);
//        return ajax;
//    }
//    /**
//     * 获取【所有节点机构树列表】列表
//     */
//    @PreAuthorize("@ss.hasPermi('ems:calctorenergydaytrend:list')")
//    @GetMapping("/orgTree")
//    public AjaxResult calctorOrgTree(SysDept dept)
//    {
//        return success(deptService.selectDeptTreeList(dept));
//    }//selectOrgTreeList
}
