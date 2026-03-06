package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.LabCheckBillMeterMapper;
import com.fportal.system.domain.LabCheckBillMeter;
import com.fportal.system.service.ILabCheckBillMeterService;

/**
 * 验证单仪表Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-05-07
 */
@Service
public class LabCheckBillMeterServiceImpl implements ILabCheckBillMeterService 
{
    @Autowired
    private LabCheckBillMeterMapper labCheckBillMeterMapper;

    /**
     * 查询验证单仪表
     * 
     * @param id 验证单仪表主键
     * @return 验证单仪表
     */
    @Override
    public LabCheckBillMeter selectLabCheckBillMeterById(Long id)
    {
        return labCheckBillMeterMapper.selectLabCheckBillMeterById(id);
    }

    /**
     * 查询验证单仪表列表
     * 
     * @param labCheckBillMeter 验证单仪表
     * @return 验证单仪表
     */
    @Override
    public List<LabCheckBillMeter> selectLabCheckBillMeterList(LabCheckBillMeter labCheckBillMeter)
    {
        return labCheckBillMeterMapper.selectLabCheckBillMeterList(labCheckBillMeter);
    }

    /**
     * 新增验证单仪表
     * 
     * @param labCheckBillMeter 验证单仪表
     * @return 结果
     */
    @Override
    public int insertLabCheckBillMeter(LabCheckBillMeter labCheckBillMeter)
    {
        labCheckBillMeter.setCreateTime(DateUtils.getNowDate());
        return labCheckBillMeterMapper.insertLabCheckBillMeter(labCheckBillMeter);
    }

    /**
     * 修改验证单仪表
     * 
     * @param labCheckBillMeter 验证单仪表
     * @return 结果
     */
    @Override
    public int updateLabCheckBillMeter(LabCheckBillMeter labCheckBillMeter)
    {
        labCheckBillMeter.setUpdateTime(DateUtils.getNowDate());
        return labCheckBillMeterMapper.updateLabCheckBillMeter(labCheckBillMeter);
    }

    /**
     * 批量删除验证单仪表
     * 
     * @param ids 需要删除的验证单仪表主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillMeterByIds(Long[] ids)
    {
        return labCheckBillMeterMapper.deleteLabCheckBillMeterByIds(ids);
    }

    /**
     * 删除验证单仪表信息
     * 
     * @param id 验证单仪表主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillMeterById(Long id)
    {
        return labCheckBillMeterMapper.deleteLabCheckBillMeterById(id);
    }
}
