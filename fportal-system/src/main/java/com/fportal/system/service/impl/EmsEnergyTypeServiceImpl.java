package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsEnergyTypeMapper;
import com.fportal.system.domain.EmsEnergyType;
import com.fportal.system.service.IEmsEnergyTypeService;

/**
 * 能源类型Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
@Service
public class EmsEnergyTypeServiceImpl implements IEmsEnergyTypeService 
{
    @Autowired
    private EmsEnergyTypeMapper emsEnergyTypeMapper;

    /**
     * 查询能源类型
     * 
     * @param id 能源类型主键
     * @return 能源类型
     */
    @Override
    public EmsEnergyType selectEmsEnergyTypeById(Long id)
    {
        return emsEnergyTypeMapper.selectEmsEnergyTypeById(id);
    }

    /**
     * 查询能源类型列表
     * 
     * @param emsEnergyType 能源类型
     * @return 能源类型
     */
    @Override
    public List<EmsEnergyType> selectEmsEnergyTypeList(EmsEnergyType emsEnergyType)
    {
        return emsEnergyTypeMapper.selectEmsEnergyTypeList(emsEnergyType);
    }

    /**
     * 新增能源类型
     * 
     * @param emsEnergyType 能源类型
     * @return 结果
     */
    @Override
    public int insertEmsEnergyType(EmsEnergyType emsEnergyType)
    {
        emsEnergyType.setCreateTime(DateUtils.getNowDate());
        return emsEnergyTypeMapper.insertEmsEnergyType(emsEnergyType);
    }

    /**
     * 修改能源类型
     * 
     * @param emsEnergyType 能源类型
     * @return 结果
     */
    @Override
    public int updateEmsEnergyType(EmsEnergyType emsEnergyType)
    {
        emsEnergyType.setUpdateTime(DateUtils.getNowDate());
        return emsEnergyTypeMapper.updateEmsEnergyType(emsEnergyType);
    }

    /**
     * 批量删除能源类型
     * 
     * @param ids 需要删除的能源类型主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyTypeByIds(Long[] ids)
    {
        return emsEnergyTypeMapper.deleteEmsEnergyTypeByIds(ids);
    }

    /**
     * 删除能源类型信息
     * 
     * @param id 能源类型主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyTypeById(Long id)
    {
        return emsEnergyTypeMapper.deleteEmsEnergyTypeById(id);
    }
}
