package com.fportal.system.service.impl;

import java.util.List;

import com.fportal.common.annotation.TagDataScope;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsTagAlarmRealMapper;
import com.fportal.system.domain.EmsTagAlarmReal;
import com.fportal.system.service.IEmsTagAlarmRealService;

/**
 * 实时报警Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
@Service
public class EmsTagAlarmRealServiceImpl implements IEmsTagAlarmRealService 
{
    @Autowired
    private EmsTagAlarmRealMapper emsTagAlarmRealMapper;

    /**
     * 查询实时报警
     * 
     * @param id 实时报警主键
     * @return 实时报警
     */
    @Override
    public EmsTagAlarmReal selectEmsTagAlarmRealById(Long id)
    {
        return emsTagAlarmRealMapper.selectEmsTagAlarmRealById(id);
    }

    /**
     * 查询实时报警列表
     * 
     * @param emsTagAlarmReal 实时报警
     * @return 实时报警
     */
    @TagDataScope(tagAlias = "sti", dataType = "1")
    @Override
    public List<EmsTagAlarmReal> selectEmsTagAlarmRealList(EmsTagAlarmReal emsTagAlarmReal)
    {
        return emsTagAlarmRealMapper.selectEmsTagAlarmRealList(emsTagAlarmReal);
    }
    @TagDataScope(tagAlias = "sti", dataType = "1")
    @Override
    public List<EmsTagAlarmReal> selectEmsTagAlarmRealListNotice(EmsTagAlarmReal emsTagAlarmReal)
    {
        return emsTagAlarmRealMapper.selectEmsTagAlarmRealListNotice(emsTagAlarmReal);
    }
    /**
     * 新增实时报警
     * 
     * @param emsTagAlarmReal 实时报警
     * @return 结果
     */
    @Override
    public int insertEmsTagAlarmReal(EmsTagAlarmReal emsTagAlarmReal)
    {
        emsTagAlarmReal.setCreateTime(DateUtils.getNowDate());
        return emsTagAlarmRealMapper.insertEmsTagAlarmReal(emsTagAlarmReal);
    }

    /**
     * 修改实时报警
     * 
     * @param emsTagAlarmReal 实时报警
     * @return 结果
     */
    @Override
    public int updateEmsTagAlarmReal(EmsTagAlarmReal emsTagAlarmReal)
    {
        emsTagAlarmReal.setUpdateTime(DateUtils.getNowDate());
        return emsTagAlarmRealMapper.updateEmsTagAlarmReal(emsTagAlarmReal);
    }
    @Override
    public int confirmEmsTagAlarmReal(EmsTagAlarmReal emsTagAlarmReal){
        emsTagAlarmReal.setAckTime(DateUtils.getNowDate());
        emsTagAlarmReal.setUpdateTime(DateUtils.getNowDate());
        return emsTagAlarmRealMapper.confirmEmsTagAlarmReal(emsTagAlarmReal);
    }
    /**
     * 批量删除实时报警
     * 
     * @param ids 需要删除的实时报警主键
     * @return 结果
     */
    @Override
    public int deleteEmsTagAlarmRealByIds(Long[] ids)
    {
        return emsTagAlarmRealMapper.deleteEmsTagAlarmRealByIds(ids);
    }

    /**
     * 删除实时报警信息
     * 
     * @param id 实时报警主键
     * @return 结果
     */
    @Override
    public int deleteEmsTagAlarmRealById(Long id)
    {
        return emsTagAlarmRealMapper.deleteEmsTagAlarmRealById(id);
    }
}
