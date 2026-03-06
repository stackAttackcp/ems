package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysBillBusiTypeMapper;
import com.fportal.system.domain.SysBillBusiType;
import com.fportal.system.service.ISysBillBusiTypeService;

/**
 * 工单业务小类Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-05-06
 */
@Service
public class SysBillBusiTypeServiceImpl implements ISysBillBusiTypeService 
{
    @Autowired
    private SysBillBusiTypeMapper sysBillBusiTypeMapper;

    /**
     * 查询工单业务小类
     * 
     * @param id 工单业务小类主键
     * @return 工单业务小类
     */
    @Override
    public SysBillBusiType selectSysBillBusiTypeById(Long id)
    {
        return sysBillBusiTypeMapper.selectSysBillBusiTypeById(id);
    }
    public List<SysBillBusiType>  selectSysBillBusiTypeByBusiClassId(Long busiClassId){
        return  sysBillBusiTypeMapper.selectSysBillBusiTypeByBusiClassId(busiClassId);
    }
    /**
     * 查询工单业务小类列表
     * 
     * @param sysBillBusiType 工单业务小类
     * @return 工单业务小类
     */
    @Override
    public List<SysBillBusiType> selectSysBillBusiTypeList(SysBillBusiType sysBillBusiType)
    {
        return sysBillBusiTypeMapper.selectSysBillBusiTypeList(sysBillBusiType);
    }

    /**
     * 新增工单业务小类
     * 
     * @param sysBillBusiType 工单业务小类
     * @return 结果
     */
    @Override
    public int insertSysBillBusiType(SysBillBusiType sysBillBusiType)
    {
        sysBillBusiType.setCreateTime(DateUtils.getNowDate());
        return sysBillBusiTypeMapper.insertSysBillBusiType(sysBillBusiType);
    }

    /**
     * 修改工单业务小类
     * 
     * @param sysBillBusiType 工单业务小类
     * @return 结果
     */
    @Override
    public int updateSysBillBusiType(SysBillBusiType sysBillBusiType)
    {
        sysBillBusiType.setUpdateTime(DateUtils.getNowDate());
        return sysBillBusiTypeMapper.updateSysBillBusiType(sysBillBusiType);
    }

    /**
     * 批量删除工单业务小类
     * 
     * @param ids 需要删除的工单业务小类主键
     * @return 结果
     */
    @Override
    public int deleteSysBillBusiTypeByIds(Long[] ids)
    {
        return sysBillBusiTypeMapper.deleteSysBillBusiTypeByIds(ids);
    }

    /**
     * 删除工单业务小类信息
     * 
     * @param id 工单业务小类主键
     * @return 结果
     */
    @Override
    public int deleteSysBillBusiTypeById(Long id)
    {
        return sysBillBusiTypeMapper.deleteSysBillBusiTypeById(id);
    }
}
