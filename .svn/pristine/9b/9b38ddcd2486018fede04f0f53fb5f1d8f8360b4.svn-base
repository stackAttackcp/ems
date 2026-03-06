package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.EmsEnergy;
import com.fportal.system.domain.EmsEnergyUsetype;
import com.fportal.system.service.IEmsEnergyService;
import com.fportal.system.service.IEmsEnergyUsetypeService;
import com.fportal.system.service.ISysDeptService;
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
import com.fportal.system.domain.EmsCalctorenergymonthdata;
import com.fportal.system.service.IEmsCalctorenergymonthdataService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;
/**
 * @author zhouyh
 * @date 2025/7/9 15:07
 * @description: 节点月能耗趋势
 */
@RestController
@RequestMapping("/ems/calctorenergymonthtrend")
public class EmsCalctorenergymonthtrendController extends BaseController{

    @Autowired
    private IEmsCalctorenergymonthdataService emsCalctorenergymonthdataService;
    /**
     * 查询节点月能耗趋势列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergymonthtrend:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsCalctorenergymonthdata emsCalctorenergymonthdata)
    {
        //时间范围预处理
        if(emsCalctorenergymonthdata.getReportmonthrange()!=null&&!emsCalctorenergymonthdata.getReportmonthrange().isEmpty()){
            String[] months= emsCalctorenergymonthdata.getReportmonthrange().split(",");
            if(months!=null&&months.length==2){
                emsCalctorenergymonthdata.setReportmonthstart(Long.parseLong(months[0].replace("-","")));
                emsCalctorenergymonthdata.setReportmonthend(Long.parseLong(months[1].replace("-","")));
            }
        }
        startPage();

        List<EmsCalctorenergymonthdata> list = emsCalctorenergymonthdataService.selectEmsCalctorenergymonthdataList(emsCalctorenergymonthdata);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('ems:calctorenergymonthtrend:list')")
    @GetMapping("/listall")
    public TableDataInfo listAll(EmsCalctorenergymonthdata emsCalctorenergymonthdata)
    {
        //时间范围预处理
        if(emsCalctorenergymonthdata.getReportmonthrange()!=null&&!emsCalctorenergymonthdata.getReportmonthrange().isEmpty()){
            String[] months= emsCalctorenergymonthdata.getReportmonthrange().split(",");
            if(months!=null&&months.length==2){
                emsCalctorenergymonthdata.setReportmonthstart(Long.parseLong(months[0].replace("-","")));
                emsCalctorenergymonthdata.setReportmonthend(Long.parseLong(months[1].replace("-","")));
            }
        }
        List<EmsCalctorenergymonthdata> list = emsCalctorenergymonthdataService.selectEmsCalctorenergymonthdataList(emsCalctorenergymonthdata);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('ems:calctorenergymonthtrend:list')")
    @GetMapping("/listall1")
    public TableDataInfo listAll1(EmsCalctorenergymonthdata emsCalctorenergymonthdata)
    {
        //时间范围预处理
        if(emsCalctorenergymonthdata.getReportmonthrange()!=null&&!emsCalctorenergymonthdata.getReportmonthrange().isEmpty()){
            String[] months= emsCalctorenergymonthdata.getReportmonthrange().split(",");
            if(months!=null&&months.length==2){
                emsCalctorenergymonthdata.setReportmonthstart(Long.parseLong(months[0].replace("-","")));
                emsCalctorenergymonthdata.setReportmonthend(Long.parseLong(months[1].replace("-","")));
            }
        }
        List<EmsCalctorenergymonthdata> list = emsCalctorenergymonthdataService.selectEmsCalctorenergymonthdataList1(emsCalctorenergymonthdata);
        return getDataTable(list);
    }

}
