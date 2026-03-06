package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsTagAlarmHistory;

/**
 * 实时报警历史Service接口
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
public interface IEmsTagAlarmHistoryService 
{
    /**
     * 查询实时报警历史
     * 
     * @param id 实时报警历史主键
     * @return 实时报警历史
     */
    public EmsTagAlarmHistory selectEmsTagAlarmHistoryById(Long id);

    public EmsTagAlarmHistory selectEmsTagAlarmHistoryByUI(EmsTagAlarmHistory emsTagAlarmHistory);

    /**
     * 查询实时报警历史列表
     * 
     * @param emsTagAlarmHistory 实时报警历史
     * @return 实时报警历史集合
     */
    public List<EmsTagAlarmHistory> selectEmsTagAlarmHistoryList(EmsTagAlarmHistory emsTagAlarmHistory);

    /**
     * 新增实时报警历史
     * 
     * @param emsTagAlarmHistory 实时报警历史
     * @return 结果
     */
    public int insertEmsTagAlarmHistory(EmsTagAlarmHistory emsTagAlarmHistory);

    /**
     * 修改实时报警历史
     * 
     * @param emsTagAlarmHistory 实时报警历史
     * @return 结果
     */
    public int updateEmsTagAlarmHistory(EmsTagAlarmHistory emsTagAlarmHistory);

    /**
     * 批量删除实时报警历史
     * 
     * @param ids 需要删除的实时报警历史主键集合
     * @return 结果
     */
    public int deleteEmsTagAlarmHistoryByIds(Long[] ids);

    /**
     * 删除实时报警历史信息
     * 
     * @param id 实时报警历史主键
     * @return 结果
     */
    public int deleteEmsTagAlarmHistoryById(Long id);
}
