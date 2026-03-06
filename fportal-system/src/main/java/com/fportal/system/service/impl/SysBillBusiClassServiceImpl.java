package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysBillBusiClassMapper;
import com.fportal.system.domain.SysBillBusiClass;
import com.fportal.system.service.ISysBillBusiClassService;

/**
 * 工单业务大类Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-05-06
 */
@Service
public class SysBillBusiClassServiceImpl implements ISysBillBusiClassService 
{
    @Autowired
    private SysBillBusiClassMapper sysBillBusiClassMapper;

    /**
     * 查询工单业务大类
     * 
     * @param id 工单业务大类主键
     * @return 工单业务大类
     */
    @Override
    public SysBillBusiClass selectSysBillBusiClassById(Long id)
    {
        return sysBillBusiClassMapper.selectSysBillBusiClassById(id);
    }

    /**
     * 查询工单业务大类列表
     * 
     * @param sysBillBusiClass 工单业务大类
     * @return 工单业务大类
     */
    @Override
    public List<SysBillBusiClass> selectSysBillBusiClassList(SysBillBusiClass sysBillBusiClass)
    {
        return sysBillBusiClassMapper.selectSysBillBusiClassList(sysBillBusiClass);
    }

    /**
     * 新增工单业务大类
     * 
     * @param sysBillBusiClass 工单业务大类
     * @return 结果
     */
    @Override
    public int insertSysBillBusiClass(SysBillBusiClass sysBillBusiClass)
    {
        sysBillBusiClass.setCreateTime(DateUtils.getNowDate());
        return sysBillBusiClassMapper.insertSysBillBusiClass(sysBillBusiClass);
    }

    /**
     * 修改工单业务大类
     * 
     * @param sysBillBusiClass 工单业务大类
     * @return 结果
     */
    @Override
    public int updateSysBillBusiClass(SysBillBusiClass sysBillBusiClass)
    {
        sysBillBusiClass.setUpdateTime(DateUtils.getNowDate());
        return sysBillBusiClassMapper.updateSysBillBusiClass(sysBillBusiClass);
    }

    /**
     * 批量删除工单业务大类
     * 
     * @param ids 需要删除的工单业务大类主键
     * @return 结果
     */
    @Override
    public int deleteSysBillBusiClassByIds(Long[] ids)
    {
        return sysBillBusiClassMapper.deleteSysBillBusiClassByIds(ids);
    }

    /**
     * 删除工单业务大类信息
     * 
     * @param id 工单业务大类主键
     * @return 结果
     */
    @Override
    public int deleteSysBillBusiClassById(Long id)
    {
        return sysBillBusiClassMapper.deleteSysBillBusiClassById(id);
    }
}
