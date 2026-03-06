package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsEnergyUnitMapper;
import com.fportal.system.domain.EmsEnergyUnit;
import com.fportal.system.service.IEmsEnergyUnitService;

/**
 * 计量单位Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
@Service
public class EmsEnergyUnitServiceImpl implements IEmsEnergyUnitService 
{
    @Autowired
    private EmsEnergyUnitMapper emsEnergyUnitMapper;

    /**
     * 查询计量单位
     * 
     * @param id 计量单位主键
     * @return 计量单位
     */
    @Override
    public EmsEnergyUnit selectEmsEnergyUnitById(Long id)
    {
        return emsEnergyUnitMapper.selectEmsEnergyUnitById(id);
    }

    /**
     * 查询计量单位列表
     * 
     * @param emsEnergyUnit 计量单位
     * @return 计量单位
     */
    @Override
    public List<EmsEnergyUnit> selectEmsEnergyUnitList(EmsEnergyUnit emsEnergyUnit)
    {
        return emsEnergyUnitMapper.selectEmsEnergyUnitList(emsEnergyUnit);
    }

    /**
     * 新增计量单位
     * 
     * @param emsEnergyUnit 计量单位
     * @return 结果
     */
    @Override
    public int insertEmsEnergyUnit(EmsEnergyUnit emsEnergyUnit)
    {
        emsEnergyUnit.setCreateTime(DateUtils.getNowDate());
        return emsEnergyUnitMapper.insertEmsEnergyUnit(emsEnergyUnit);
    }

    /**
     * 修改计量单位
     * 
     * @param emsEnergyUnit 计量单位
     * @return 结果
     */
    @Override
    public int updateEmsEnergyUnit(EmsEnergyUnit emsEnergyUnit)
    {
        emsEnergyUnit.setUpdateTime(DateUtils.getNowDate());
        return emsEnergyUnitMapper.updateEmsEnergyUnit(emsEnergyUnit);
    }

    /**
     * 批量删除计量单位
     * 
     * @param ids 需要删除的计量单位主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyUnitByIds(Long[] ids)
    {
        return emsEnergyUnitMapper.deleteEmsEnergyUnitByIds(ids);
    }

    /**
     * 删除计量单位信息
     * 
     * @param id 计量单位主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyUnitById(Long id)
    {
        return emsEnergyUnitMapper.deleteEmsEnergyUnitById(id);
    }
}
