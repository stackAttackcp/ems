package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsEnergydayquotadataMapper;
import com.fportal.system.domain.EmsEnergydayquotadata;
import com.fportal.system.service.IEmsEnergydayquotadataService;

/**
 * 能耗指标日数据Service业务层处理
 * 
 * @author chengp
 * @date 2025-07-29
 */
@Service
public class EmsEnergydayquotadataServiceImpl implements IEmsEnergydayquotadataService 
{
    @Autowired
    private EmsEnergydayquotadataMapper emsEnergydayquotadataMapper;

    /**
     * 查询能耗指标日数据
     * 
     * @param id 能耗指标日数据主键
     * @return 能耗指标日数据
     */
    @Override
    public EmsEnergydayquotadata selectEmsEnergydayquotadataById(Long id)
    {
        return emsEnergydayquotadataMapper.selectEmsEnergydayquotadataById(id);
    }

    /**
     * 查询能耗指标日数据列表
     * 
     * @param emsEnergydayquotadata 能耗指标日数据
     * @return 能耗指标日数据
     */
    @Override
    public List<EmsEnergydayquotadata> selectEmsEnergydayquotadataList(EmsEnergydayquotadata emsEnergydayquotadata)
    {
        return emsEnergydayquotadataMapper.selectEmsEnergydayquotadataList(emsEnergydayquotadata);
    }

    /**
     * 新增能耗指标日数据
     * 
     * @param emsEnergydayquotadata 能耗指标日数据
     * @return 结果
     */
    @Override
    public int insertEmsEnergydayquotadata(EmsEnergydayquotadata emsEnergydayquotadata)
    {
        return emsEnergydayquotadataMapper.insertEmsEnergydayquotadata(emsEnergydayquotadata);
    }

    /**
     * 修改能耗指标日数据
     * 
     * @param emsEnergydayquotadata 能耗指标日数据
     * @return 结果
     */
    @Override
    public int updateEmsEnergydayquotadata(EmsEnergydayquotadata emsEnergydayquotadata)
    {
        return emsEnergydayquotadataMapper.updateEmsEnergydayquotadata(emsEnergydayquotadata);
    }

    /**
     * 批量删除能耗指标日数据
     * 
     * @param ids 需要删除的能耗指标日数据主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergydayquotadataByIds(Long[] ids)
    {
        return emsEnergydayquotadataMapper.deleteEmsEnergydayquotadataByIds(ids);
    }

    /**
     * 删除能耗指标日数据信息
     * 
     * @param id 能耗指标日数据主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergydayquotadataById(Long id)
    {
        return emsEnergydayquotadataMapper.deleteEmsEnergydayquotadataById(id);
    }
}
