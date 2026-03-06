package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsTagAlarmHistoryMapper;
import com.fportal.system.domain.EmsTagAlarmHistory;
import com.fportal.system.service.IEmsTagAlarmHistoryService;

/**
 * 实时报警历史Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
@Service
public class EmsTagAlarmHistoryServiceImpl implements IEmsTagAlarmHistoryService 
{
    @Autowired
    private EmsTagAlarmHistoryMapper emsTagAlarmHistoryMapper;

    /**
     * 查询实时报警历史
     * 
     * @param id 实时报警历史主键
     * @return 实时报警历史
     */
    @Override
    public EmsTagAlarmHistory selectEmsTagAlarmHistoryById(Long id)
    {
        return emsTagAlarmHistoryMapper.selectEmsTagAlarmHistoryById(id);
    }
    @Override
    public EmsTagAlarmHistory selectEmsTagAlarmHistoryByUI(EmsTagAlarmHistory emsTagAlarmHistory)
    {
        return emsTagAlarmHistoryMapper.selectEmsTagAlarmHistoryByUI(emsTagAlarmHistory);

    }

    /**
     * 查询实时报警历史列表
     * 
     * @param emsTagAlarmHistory 实时报警历史
     * @return 实时报警历史
     */
    @Override
    public List<EmsTagAlarmHistory> selectEmsTagAlarmHistoryList(EmsTagAlarmHistory emsTagAlarmHistory)
    {
        return emsTagAlarmHistoryMapper.selectEmsTagAlarmHistoryList(emsTagAlarmHistory);
    }

    /**
     * 新增实时报警历史
     * 
     * @param emsTagAlarmHistory 实时报警历史
     * @return 结果
     */
    @Override
    public int insertEmsTagAlarmHistory(EmsTagAlarmHistory emsTagAlarmHistory)
    {
        emsTagAlarmHistory.setCreateTime(DateUtils.getNowDate());
        return emsTagAlarmHistoryMapper.insertEmsTagAlarmHistory(emsTagAlarmHistory);
    }

    /**
     * 修改实时报警历史
     * 
     * @param emsTagAlarmHistory 实时报警历史
     * @return 结果
     */
    @Override
    public int updateEmsTagAlarmHistory(EmsTagAlarmHistory emsTagAlarmHistory)
    {
        emsTagAlarmHistory.setUpdateTime(DateUtils.getNowDate());
        return emsTagAlarmHistoryMapper.updateEmsTagAlarmHistory(emsTagAlarmHistory);
    }

    /**
     * 批量删除实时报警历史
     * 
     * @param ids 需要删除的实时报警历史主键
     * @return 结果
     */
    @Override
    public int deleteEmsTagAlarmHistoryByIds(Long[] ids)
    {
        return emsTagAlarmHistoryMapper.deleteEmsTagAlarmHistoryByIds(ids);
    }

    /**
     * 删除实时报警历史信息
     * 
     * @param id 实时报警历史主键
     * @return 结果
     */
    @Override
    public int deleteEmsTagAlarmHistoryById(Long id)
    {
        return emsTagAlarmHistoryMapper.deleteEmsTagAlarmHistoryById(id);
    }
}
