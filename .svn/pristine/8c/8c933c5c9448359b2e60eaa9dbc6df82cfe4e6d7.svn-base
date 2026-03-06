package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.utils.DateUtils;
import com.fportal.common.utils.TimeUnits;
import com.fportal.system.domain.EmsTagAlarmHistory;
import com.fportal.system.service.IEmsTagAlarmHistoryService;
import org.springframework.beans.BeanUtils;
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
import com.fportal.system.domain.EmsTagAlarmReal;
import com.fportal.system.service.IEmsTagAlarmRealService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 实时报警Controller
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
@RestController
@RequestMapping("/alarm/tagalarmreal")
public class EmsTagAlarmRealController extends BaseController
{
    @Autowired
    private IEmsTagAlarmRealService emsTagAlarmRealService;
    @Autowired
    private IEmsTagAlarmHistoryService emsTagAlarmHistoryService;
    /**
     * 查询实时报警列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsTagAlarmReal emsTagAlarmReal)
    {
        //时间预处理
        if(emsTagAlarmReal.getAlarmStartTimeRange()!=null&&!emsTagAlarmReal.getAlarmStartTimeRange().isEmpty()){
            String[] times=emsTagAlarmReal.getAlarmStartTimeRange().split(",");
            if(times!=null&&times.length==2){
                emsTagAlarmReal.setAlarmStartTimeStart(DateUtils.parseDate(times[0]));
                emsTagAlarmReal.setAlarmStartTimeEnd(DateUtils.parseDate(times[1]));
            }
        }
        if(emsTagAlarmReal.getAckTimeRange()!=null&&!emsTagAlarmReal.getAckTimeRange().isEmpty()){
            String[] times=emsTagAlarmReal.getAckTimeRange().split(",");
            if(times!=null&&times.length==2){
                emsTagAlarmReal.setAckTimeStart(DateUtils.parseDate(times[0]));
                emsTagAlarmReal.setAckTimeEnd(DateUtils.parseDate(times[1]));
            }
        }
        //点长名 /预处理
        if(emsTagAlarmReal.getLongName()!=null){
            emsTagAlarmReal.setLongName(emsTagAlarmReal.getLongName().replaceAll("\\\\","\\\\\\\\"));
        }

        startPage();
        List<EmsTagAlarmReal> list = emsTagAlarmRealService.selectEmsTagAlarmRealList(emsTagAlarmReal);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:list')")
    @GetMapping("/noticealarmlist")
    public TableDataInfo listNoticeAlarm()
    {
        EmsTagAlarmReal emsTagAlarmReal=new EmsTagAlarmReal();
        //emsTagAlarmReal.setAckState(0L);
        List<EmsTagAlarmReal> list = emsTagAlarmRealService.selectEmsTagAlarmRealListNotice(emsTagAlarmReal);
        return getDataTable(list);
    }



    /**
     * 导出实时报警列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:export')")
    @Log(title = "实时报警", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsTagAlarmReal emsTagAlarmReal)
    {
        List<EmsTagAlarmReal> list = emsTagAlarmRealService.selectEmsTagAlarmRealList(emsTagAlarmReal);
        ExcelUtil<EmsTagAlarmReal> util = new ExcelUtil<EmsTagAlarmReal>(EmsTagAlarmReal.class);
        util.exportExcel(response, list, "实时报警数据");
    }

    /**
     * 获取实时报警详细信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsTagAlarmRealService.selectEmsTagAlarmRealById(id));
    }

    /**
     * 新增实时报警
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:add')")
    @Log(title = "实时报警", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsTagAlarmReal emsTagAlarmReal)
    {
        return toAjax(emsTagAlarmRealService.insertEmsTagAlarmReal(emsTagAlarmReal));
    }

    /**
     * 修改实时报警
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:edit')")
    @Log(title = "实时报警", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsTagAlarmReal emsTagAlarmReal)
    {
        emsTagAlarmReal.setUpdateBy(getUsername());
        return toAjax(emsTagAlarmRealService.updateEmsTagAlarmReal(emsTagAlarmReal));
    }

    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:edit')")
    @Log(title = "实时报警确认", businessType = BusinessType.UPDATE)
    @PutMapping(value = "/alarmconfirmbatch")
    public AjaxResult alarmConfirmBatch(@RequestBody EmsTagAlarmReal emsTagAlarmReal)
    {
        EmsTagAlarmHistory history;
        EmsTagAlarmReal real;
        StringBuilder msg=new StringBuilder();
        for (Long id:emsTagAlarmReal.getIds()) {
            try{
                real=emsTagAlarmRealService.selectEmsTagAlarmRealById(id);
                if(real.getAckState()!=0L){
                    msg.append("ID="+id+"状态不需要确认;");
                    continue;
                }
                real.setRemark(emsTagAlarmReal.getRemark());
                real.setAckValue(real.getAlarmValue());
                real.setUpdateBy(getUsername());
                real.setAckUser(getUsername());
                real.setAckTime(DateUtils.getNowDate());
                real.setAckState(1L);
                if(emsTagAlarmRealService.confirmEmsTagAlarmReal(real)>0){
                    //查看是否有对应报警历史数据数据
                    history=new EmsTagAlarmHistory();
                    history.setTagInfoId(real.getTagInfoId());
                    history.setAlarmState(real.getAlarmState());
                    history.setAlarmStartTime(real.getAlarmStartTime());
                    history= emsTagAlarmHistoryService.selectEmsTagAlarmHistoryByUI(history);
                    if(history!=null&&history.getId()!=null){
                        history.setRemark(real.getRemark());
                        history.setAckValue(real.getAlarmValue());
                        history.setUpdateBy(getUsername());
                        history.setAckUser(getUsername());
                        history.setAckTime(DateUtils.getNowDate());
                        history.setAckState(real.getAckState());
                        emsTagAlarmHistoryService.updateEmsTagAlarmHistory(history);
                    }else{
                        history=new EmsTagAlarmHistory();
                        BeanUtils.copyProperties(real, history);
                        history.setId(null);//主键需要设置为null
                        emsTagAlarmHistoryService.insertEmsTagAlarmHistory(history);
                    }
                }else {
                    msg.append("ID="+id+"确认未成功;");
                }
            }catch (Exception e){
                msg.append("ID="+id+"确认出错;");
            }
        }
        if(msg.length()>0){
            return success(msg.toString());
        }else {
            return success();
        }

    }


    /**
     * 删除实时报警
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:remove')")
    @Log(title = "实时报警", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsTagAlarmRealService.deleteEmsTagAlarmRealByIds(ids));
    }
    //实时报警历史数据

    /**
     * 查询实时报警历史列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:historylist')")
    @GetMapping("/historylist")
    public TableDataInfo listHistory(EmsTagAlarmHistory emsTagAlarmHistory)
    {
        //时间预处理
        if(emsTagAlarmHistory.getAlarmStartTimeRange()!=null&&!emsTagAlarmHistory.getAlarmStartTimeRange().isEmpty()){
            String[] times=emsTagAlarmHistory.getAlarmStartTimeRange().split(",");
            if(times!=null&&times.length==2){
                emsTagAlarmHistory.setAlarmStartTimeStart(DateUtils.parseDate(times[0]));
                emsTagAlarmHistory.setAlarmStartTimeEnd(DateUtils.parseDate(times[1]));
            }
        }
        if(emsTagAlarmHistory.getAckTimeRange()!=null&&!emsTagAlarmHistory.getAckTimeRange().isEmpty()){
            String[] times=emsTagAlarmHistory.getAckTimeRange().split(",");
            if(times!=null&&times.length==2){
                emsTagAlarmHistory.setAckTimeStart(DateUtils.parseDate(times[0]));
                emsTagAlarmHistory.setAckTimeEnd(DateUtils.parseDate(times[1]));
            }
        }
        startPage();
        List<EmsTagAlarmHistory> list = emsTagAlarmHistoryService.selectEmsTagAlarmHistoryList(emsTagAlarmHistory);
        return getDataTable(list);
    }

    /**
     * 导出实时报警历史列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:historyexport')")
    @Log(title = "实时报警历史", businessType = BusinessType.EXPORT)
    @PostMapping("/historyexport")
    public void exportHistory(HttpServletResponse response, EmsTagAlarmHistory emsTagAlarmHistory)
    {
        List<EmsTagAlarmHistory> list = emsTagAlarmHistoryService.selectEmsTagAlarmHistoryList(emsTagAlarmHistory);
        ExcelUtil<EmsTagAlarmHistory> util = new ExcelUtil<EmsTagAlarmHistory>(EmsTagAlarmHistory.class);
        util.exportExcel(response, list, "实时报警历史数据");
    }

    /**
     * 获取实时报警历史详细信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:historyquery')")
    @GetMapping(value = "/historyquery/{id}")
    public AjaxResult getHistoryInfo(@PathVariable("id") Long id)
    {
        return success(emsTagAlarmHistoryService.selectEmsTagAlarmHistoryById(id));
    }

    /**
     * 新增实时报警历史
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:historyadd')")
    @Log(title = "实时报警历史", businessType = BusinessType.INSERT)
    @PostMapping(value = "historyadd")
    public AjaxResult addHistory(@RequestBody EmsTagAlarmHistory emsTagAlarmHistory)
    {
        return toAjax(emsTagAlarmHistoryService.insertEmsTagAlarmHistory(emsTagAlarmHistory));
    }

    /**
     * 修改实时报警历史
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:historyedit')")
    @Log(title = "实时报警历史", businessType = BusinessType.UPDATE)
    @PutMapping(value = "historyedit")
    public AjaxResult editHistory(@RequestBody EmsTagAlarmHistory emsTagAlarmHistory)
    {
        return toAjax(emsTagAlarmHistoryService.updateEmsTagAlarmHistory(emsTagAlarmHistory));
    }

    /**
     * 删除实时报警历史
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagalarmreal:historyremove')")
    @Log(title = "实时报警历史", businessType = BusinessType.DELETE)
    @DeleteMapping("/historyremove/{ids}")
    public AjaxResult removeHistory(@PathVariable Long[] ids)
    {
        return toAjax(emsTagAlarmHistoryService.deleteEmsTagAlarmHistoryByIds(ids));
    }

}
