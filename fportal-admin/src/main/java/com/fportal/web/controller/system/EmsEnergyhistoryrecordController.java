package com.fportal.web.controller.system;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.EmsMeters;
import com.fportal.system.service.IEmsMetersService;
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
import com.fportal.system.domain.EmsEnergyhistoryrecord;
import com.fportal.system.service.IEmsEnergyhistoryrecordService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 计量表历史数据补录Controller
 * 
 * @author chengp
 * @date 2025-07-09
 */
@RestController
@RequestMapping("/ems/energyhistoryrecord")
public class EmsEnergyhistoryrecordController extends BaseController
{
    @Autowired
    private IEmsEnergyhistoryrecordService emsEnergyhistoryrecordService;
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private IEmsMetersService emsMetersService;
    /**
     * 查询计量表历史数据补录列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energyhistoryrecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergyhistoryrecord emsEnergyhistoryrecord)
    {
        startPage();
        List<EmsEnergyhistoryrecord> list = emsEnergyhistoryrecordService.selectEmsEnergyhistoryrecordList(emsEnergyhistoryrecord);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('ems:energyhistoryrecord:bulu')")
    @PostMapping("/bulu")
    public AjaxResult bulu(@RequestBody EmsEnergyhistoryrecord emsEnergyhistoryrecord) throws ParseException {
        return (emsEnergyhistoryrecordService.buluEmsEnergyhistoryData(emsEnergyhistoryrecord));
    }
    ////获取节点下计量表下拉
    @PreAuthorize("@ss.hasPermi('ems:energyhistoryrecord:meterslist')")
    @GetMapping(value = "/metersselect/{orgid}")
    public AjaxResult getEnergySelect(@PathVariable("orgid") Long orgid){
        AjaxResult ajax = AjaxResult.success();

        List<SysDept> sysDeptList = deptService.selectChildrenDeptById(orgid);
        List<EmsMeters> list= new ArrayList<>();
        if(sysDeptList.size()==0){
            list = emsMetersService.selectEmsMetersByOrgId(orgid);
        }else {
            Long[] orgids =  sysDeptList.stream()
                    .map(SysDept::getDeptId)
                    .toArray(Long[]::new);

           list = emsMetersService.selectEmsMetersByOrgIds(orgids);
        }
        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(list,"id","metername");
        ajax.put(AjaxResult.DATA_TAG,rl);
        return ajax;
    }
    /**
     * 导出计量表历史数据补录列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energyhistoryrecord:export')")
    @Log(title = "计量表历史数据补录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsEnergyhistoryrecord emsEnergyhistoryrecord)
    {
        List<EmsEnergyhistoryrecord> list = emsEnergyhistoryrecordService.selectEmsEnergyhistoryrecordList(emsEnergyhistoryrecord);
        ExcelUtil<EmsEnergyhistoryrecord> util = new ExcelUtil<EmsEnergyhistoryrecord>(EmsEnergyhistoryrecord.class);
        util.exportExcel(response, list, "计量表历史数据补录数据");
    }

    /**
     * 删除计量表历史数据补录
     */
    @PreAuthorize("@ss.hasPermi('ems:energyhistoryrecord:remove')")
    @Log(title = "计量表历史数据补录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsEnergyhistoryrecordService.deleteEmsEnergyhistoryrecordByIds(ids));
    }
}
