package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsEnergyUsetypeMapper;
import com.fportal.system.domain.EmsEnergyUsetype;
import com.fportal.system.service.IEmsEnergyUsetypeService;

/**
 * 能源用途Service业务层处理
 * 
 * @author wanjc
 * @date 2025-06-24
 */
@Service
public class EmsEnergyUsetypeServiceImpl implements IEmsEnergyUsetypeService 
{
    @Autowired
    private EmsEnergyUsetypeMapper emsEnergyUsetypeMapper;

    /**
     * 查询能源用途
     * 
     * @param id 能源用途主键
     * @return 能源用途
     */
    @Override
    public EmsEnergyUsetype selectEmsEnergyUsetypeById(Long id)
    {
        return emsEnergyUsetypeMapper.selectEmsEnergyUsetypeById(id);
    }

    /**
     * 查询能源用途列表
     * 
     * @param emsEnergyUsetype 能源用途
     * @return 能源用途
     */
    @Override
    public List<EmsEnergyUsetype> selectEmsEnergyUsetypeList(EmsEnergyUsetype emsEnergyUsetype)
    {
        return emsEnergyUsetypeMapper.selectEmsEnergyUsetypeList(emsEnergyUsetype);
    }

    /**
     * 新增能源用途
     * 
     * @param emsEnergyUsetype 能源用途
     * @return 结果
     */
    @Override
    public int insertEmsEnergyUsetype(EmsEnergyUsetype emsEnergyUsetype)
    {
        emsEnergyUsetype.setCreateTime(DateUtils.getNowDate());
        return emsEnergyUsetypeMapper.insertEmsEnergyUsetype(emsEnergyUsetype);
    }

    /**
     * 修改能源用途
     * 
     * @param emsEnergyUsetype 能源用途
     * @return 结果
     */
    @Override
    public int updateEmsEnergyUsetype(EmsEnergyUsetype emsEnergyUsetype)
    {
        return emsEnergyUsetypeMapper.updateEmsEnergyUsetype(emsEnergyUsetype);
    }

    /**
     * 批量删除能源用途
     * 
     * @param ids 需要删除的能源用途主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyUsetypeByIds(Long[] ids)
    {
        return emsEnergyUsetypeMapper.deleteEmsEnergyUsetypeByIds(ids);
    }

    /**
     * 删除能源用途信息
     * 
     * @param id 能源用途主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyUsetypeById(Long id)
    {
        return emsEnergyUsetypeMapper.deleteEmsEnergyUsetypeById(id);
    }
}
