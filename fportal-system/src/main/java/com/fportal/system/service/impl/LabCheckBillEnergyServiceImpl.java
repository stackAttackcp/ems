package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.LabCheckBillEnergyMapper;
import com.fportal.system.domain.LabCheckBillEnergy;
import com.fportal.system.service.ILabCheckBillEnergyService;

/**
 * 验证单能耗Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-05-08
 */
@Service
public class LabCheckBillEnergyServiceImpl implements ILabCheckBillEnergyService 
{
    @Autowired
    private LabCheckBillEnergyMapper labCheckBillEnergyMapper;

    /**
     * 查询验证单能耗
     * 
     * @param id 验证单能耗主键
     * @return 验证单能耗
     */
    @Override
    public LabCheckBillEnergy selectLabCheckBillEnergyById(Long id)
    {
        return labCheckBillEnergyMapper.selectLabCheckBillEnergyById(id);
    }

    /**
     * 查询验证单能耗列表
     * 
     * @param labCheckBillEnergy 验证单能耗
     * @return 验证单能耗
     */
    @Override
    public List<LabCheckBillEnergy> selectLabCheckBillEnergyList(LabCheckBillEnergy labCheckBillEnergy)
    {
        return labCheckBillEnergyMapper.selectLabCheckBillEnergyList(labCheckBillEnergy);
    }

    /**
     * 新增验证单能耗
     * 
     * @param labCheckBillEnergy 验证单能耗
     * @return 结果
     */
    @Override
    public int insertLabCheckBillEnergy(LabCheckBillEnergy labCheckBillEnergy)
    {
        labCheckBillEnergy.setCreateTime(DateUtils.getNowDate());
        return labCheckBillEnergyMapper.insertLabCheckBillEnergy(labCheckBillEnergy);
    }

    /**
     * 修改验证单能耗
     * 
     * @param labCheckBillEnergy 验证单能耗
     * @return 结果
     */
    @Override
    public int updateLabCheckBillEnergy(LabCheckBillEnergy labCheckBillEnergy)
    {
        labCheckBillEnergy.setUpdateTime(DateUtils.getNowDate());
        return labCheckBillEnergyMapper.updateLabCheckBillEnergy(labCheckBillEnergy);
    }

    /**
     * 批量删除验证单能耗
     * 
     * @param ids 需要删除的验证单能耗主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillEnergyByIds(Long[] ids)
    {
        return labCheckBillEnergyMapper.deleteLabCheckBillEnergyByIds(ids);
    }

    /**
     * 删除验证单能耗信息
     * 
     * @param id 验证单能耗主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillEnergyById(Long id)
    {
        return labCheckBillEnergyMapper.deleteLabCheckBillEnergyById(id);
    }
}
