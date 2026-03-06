package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsMeterenergydaydataMapper;
import com.fportal.system.domain.EmsMeterenergydaydata;
import com.fportal.system.service.IEmsMeterenergydaydataService;

/**
 * 计量表日能耗Service业务层处理
 * 
 * @author chengp
 * @date 2025-06-24
 */
@Service
public class EmsMeterenergydaydataServiceImpl implements IEmsMeterenergydaydataService 
{
    @Autowired
    private EmsMeterenergydaydataMapper emsMeterenergydaydataMapper;

    /**
     * 查询计量表日能耗
     * 
     * @param id 计量表日能耗主键
     * @return 计量表日能耗
     */
    @Override
    public EmsMeterenergydaydata selectEmsMeterenergydaydataById(Long id)
    {
        return emsMeterenergydaydataMapper.selectEmsMeterenergydaydataById(id);
    }

    /**
     * 查询计量表日能耗列表
     * 
     * @param emsMeterenergydaydata 计量表日能耗
     * @return 计量表日能耗
     */
    @Override
    public List<EmsMeterenergydaydata> selectEmsMeterenergydaydataList(EmsMeterenergydaydata emsMeterenergydaydata)
    {
        return emsMeterenergydaydataMapper.selectEmsMeterenergydaydataList(emsMeterenergydaydata);
    }

    /**
     * 新增计量表日能耗
     * 
     * @param emsMeterenergydaydata 计量表日能耗
     * @return 结果
     */
    @Override
    public int insertEmsMeterenergydaydata(EmsMeterenergydaydata emsMeterenergydaydata)
    {
        return emsMeterenergydaydataMapper.insertEmsMeterenergydaydata(emsMeterenergydaydata);
    }

    /**
     * 修改计量表日能耗
     * 
     * @param emsMeterenergydaydata 计量表日能耗
     * @return 结果
     */
    @Override
    public int updateEmsMeterenergydaydata(EmsMeterenergydaydata emsMeterenergydaydata)
    {
        return emsMeterenergydaydataMapper.updateEmsMeterenergydaydata(emsMeterenergydaydata);
    }

    /**
     * 批量删除计量表日能耗
     * 
     * @param ids 需要删除的计量表日能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterenergydaydataByIds(Long[] ids)
    {
        return emsMeterenergydaydataMapper.deleteEmsMeterenergydaydataByIds(ids);
    }

    /**
     * 删除计量表日能耗信息
     * 
     * @param id 计量表日能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterenergydaydataById(Long id)
    {
        return emsMeterenergydaydataMapper.deleteEmsMeterenergydaydataById(id);
    }
}
