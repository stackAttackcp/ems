package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsMeterenergymonthdataMapper;
import com.fportal.system.domain.EmsMeterenergymonthdata;
import com.fportal.system.service.IEmsMeterenergymonthdataService;

/**
 * 计量表月能耗Service业务层处理
 * 
 * @author chengp
 * @date 2025-07-04
 */
@Service
public class EmsMeterenergymonthdataServiceImpl implements IEmsMeterenergymonthdataService 
{
    @Autowired
    private EmsMeterenergymonthdataMapper emsMeterenergymonthdataMapper;

    /**
     * 查询计量表月能耗
     * 
     * @param id 计量表月能耗主键
     * @return 计量表月能耗
     */
    @Override
    public EmsMeterenergymonthdata selectEmsMeterenergymonthdataById(Long id)
    {
        return emsMeterenergymonthdataMapper.selectEmsMeterenergymonthdataById(id);
    }

    /**
     * 查询计量表月能耗列表
     * 
     * @param emsMeterenergymonthdata 计量表月能耗
     * @return 计量表月能耗
     */
    @Override
    public List<EmsMeterenergymonthdata> selectEmsMeterenergymonthdataList(EmsMeterenergymonthdata emsMeterenergymonthdata)
    {
        return emsMeterenergymonthdataMapper.selectEmsMeterenergymonthdataList(emsMeterenergymonthdata);
    }

    /**
     * 新增计量表月能耗
     * 
     * @param emsMeterenergymonthdata 计量表月能耗
     * @return 结果
     */
    @Override
    public int insertEmsMeterenergymonthdata(EmsMeterenergymonthdata emsMeterenergymonthdata)
    {
        return emsMeterenergymonthdataMapper.insertEmsMeterenergymonthdata(emsMeterenergymonthdata);
    }

    /**
     * 修改计量表月能耗
     * 
     * @param emsMeterenergymonthdata 计量表月能耗
     * @return 结果
     */
    @Override
    public int updateEmsMeterenergymonthdata(EmsMeterenergymonthdata emsMeterenergymonthdata)
    {
        return emsMeterenergymonthdataMapper.updateEmsMeterenergymonthdata(emsMeterenergymonthdata);
    }

    /**
     * 批量删除计量表月能耗
     * 
     * @param ids 需要删除的计量表月能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterenergymonthdataByIds(Long[] ids)
    {
        return emsMeterenergymonthdataMapper.deleteEmsMeterenergymonthdataByIds(ids);
    }

    /**
     * 删除计量表月能耗信息
     * 
     * @param id 计量表月能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterenergymonthdataById(Long id)
    {
        return emsMeterenergymonthdataMapper.deleteEmsMeterenergymonthdataById(id);
    }
}
