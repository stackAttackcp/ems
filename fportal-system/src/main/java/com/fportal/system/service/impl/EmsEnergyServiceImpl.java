package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsEnergyMapper;
import com.fportal.system.domain.EmsEnergy;
import com.fportal.system.service.IEmsEnergyService;

/**
 * 能源信息Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
@Service
public class EmsEnergyServiceImpl implements IEmsEnergyService 
{
    @Autowired
    private EmsEnergyMapper emsEnergyMapper;

    /**
     * 查询能源信息
     * 
     * @param id 能源信息主键
     * @return 能源信息
     */
    @Override
    public EmsEnergy selectEmsEnergyById(Long id)
    {
        return emsEnergyMapper.selectEmsEnergyById(id);
    }

    /**
     * 查询能源信息列表
     * 
     * @param emsEnergy 能源信息
     * @return 能源信息
     */
    @Override
    public List<EmsEnergy> selectEmsEnergyList(EmsEnergy emsEnergy)
    {
        return emsEnergyMapper.selectEmsEnergyList(emsEnergy);
    }

    /**
     * 新增能源信息
     * 
     * @param emsEnergy 能源信息
     * @return 结果
     */
    @Override
    public int insertEmsEnergy(EmsEnergy emsEnergy)
    {
        emsEnergy.setCreateTime(DateUtils.getNowDate());
        return emsEnergyMapper.insertEmsEnergy(emsEnergy);
    }

    /**
     * 修改能源信息
     * 
     * @param emsEnergy 能源信息
     * @return 结果
     */
    @Override
    public int updateEmsEnergy(EmsEnergy emsEnergy)
    {
        emsEnergy.setUpdateTime(DateUtils.getNowDate());
        return emsEnergyMapper.updateEmsEnergy(emsEnergy);
    }

    /**
     * 批量删除能源信息
     * 
     * @param ids 需要删除的能源信息主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyByIds(Long[] ids)
    {
        return emsEnergyMapper.deleteEmsEnergyByIds(ids);
    }

    /**
     * 删除能源信息信息
     * 
     * @param id 能源信息主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyById(Long id)
    {
        return emsEnergyMapper.deleteEmsEnergyById(id);
    }
}
