package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsEnergymonthquotadataMapper;
import com.fportal.system.domain.EmsEnergymonthquotadata;
import com.fportal.system.service.IEmsEnergymonthquotadataService;

/**
 * 能耗指标月数据Service业务层处理
 * 
 * @author chengp
 * @date 2025-07-30
 */
@Service
public class EmsEnergymonthquotadataServiceImpl implements IEmsEnergymonthquotadataService 
{
    @Autowired
    private EmsEnergymonthquotadataMapper emsEnergymonthquotadataMapper;

    /**
     * 查询能耗指标月数据
     * 
     * @param id 能耗指标月数据主键
     * @return 能耗指标月数据
     */
    @Override
    public EmsEnergymonthquotadata selectEmsEnergymonthquotadataById(Long id)
    {
        return emsEnergymonthquotadataMapper.selectEmsEnergymonthquotadataById(id);
    }

    /**
     * 查询能耗指标月数据列表
     * 
     * @param emsEnergymonthquotadata 能耗指标月数据
     * @return 能耗指标月数据
     */
    @Override
    public List<EmsEnergymonthquotadata> selectEmsEnergymonthquotadataList(EmsEnergymonthquotadata emsEnergymonthquotadata)
    {
        return emsEnergymonthquotadataMapper.selectEmsEnergymonthquotadataList(emsEnergymonthquotadata);
    }

    /**
     * 新增能耗指标月数据
     * 
     * @param emsEnergymonthquotadata 能耗指标月数据
     * @return 结果
     */
    @Override
    public int insertEmsEnergymonthquotadata(EmsEnergymonthquotadata emsEnergymonthquotadata)
    {
        return emsEnergymonthquotadataMapper.insertEmsEnergymonthquotadata(emsEnergymonthquotadata);
    }

    /**
     * 修改能耗指标月数据
     * 
     * @param emsEnergymonthquotadata 能耗指标月数据
     * @return 结果
     */
    @Override
    public int updateEmsEnergymonthquotadata(EmsEnergymonthquotadata emsEnergymonthquotadata)
    {
        return emsEnergymonthquotadataMapper.updateEmsEnergymonthquotadata(emsEnergymonthquotadata);
    }

    /**
     * 批量删除能耗指标月数据
     * 
     * @param ids 需要删除的能耗指标月数据主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergymonthquotadataByIds(Long[] ids)
    {
        return emsEnergymonthquotadataMapper.deleteEmsEnergymonthquotadataByIds(ids);
    }

    /**
     * 删除能耗指标月数据信息
     * 
     * @param id 能耗指标月数据主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergymonthquotadataById(Long id)
    {
        return emsEnergymonthquotadataMapper.deleteEmsEnergymonthquotadataById(id);
    }
}
