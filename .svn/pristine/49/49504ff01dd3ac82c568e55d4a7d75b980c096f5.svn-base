package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsMeterenergyteamdataMapper;
import com.fportal.system.domain.EmsMeterenergyteamdata;
import com.fportal.system.service.IEmsMeterenergyteamdataService;

/**
 * 计量表班能耗Service业务层处理
 * 
 * @author chengp
 * @date 2025-07-07
 */
@Service
public class EmsMeterenergyteamdataServiceImpl implements IEmsMeterenergyteamdataService 
{
    @Autowired
    private EmsMeterenergyteamdataMapper emsMeterenergyteamdataMapper;

    /**
     * 查询计量表班能耗
     * 
     * @param id 计量表班能耗主键
     * @return 计量表班能耗
     */
    @Override
    public EmsMeterenergyteamdata selectEmsMeterenergyteamdataById(Long id)
    {
        return emsMeterenergyteamdataMapper.selectEmsMeterenergyteamdataById(id);
    }

    /**
     * 查询计量表班能耗列表
     * 
     * @param emsMeterenergyteamdata 计量表班能耗
     * @return 计量表班能耗
     */
    @Override
    public List<EmsMeterenergyteamdata> selectEmsMeterenergyteamdataList(EmsMeterenergyteamdata emsMeterenergyteamdata)
    {
        return emsMeterenergyteamdataMapper.selectEmsMeterenergyteamdataList(emsMeterenergyteamdata);
    }

    /**
     * 新增计量表班能耗
     * 
     * @param emsMeterenergyteamdata 计量表班能耗
     * @return 结果
     */
    @Override
    public int insertEmsMeterenergyteamdata(EmsMeterenergyteamdata emsMeterenergyteamdata)
    {
        return emsMeterenergyteamdataMapper.insertEmsMeterenergyteamdata(emsMeterenergyteamdata);
    }

    /**
     * 修改计量表班能耗
     * 
     * @param emsMeterenergyteamdata 计量表班能耗
     * @return 结果
     */
    @Override
    public int updateEmsMeterenergyteamdata(EmsMeterenergyteamdata emsMeterenergyteamdata)
    {
        return emsMeterenergyteamdataMapper.updateEmsMeterenergyteamdata(emsMeterenergyteamdata);
    }

    /**
     * 批量删除计量表班能耗
     * 
     * @param ids 需要删除的计量表班能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterenergyteamdataByIds(Long[] ids)
    {
        return emsMeterenergyteamdataMapper.deleteEmsMeterenergyteamdataByIds(ids);
    }

    /**
     * 删除计量表班能耗信息
     * 
     * @param id 计量表班能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterenergyteamdataById(Long id)
    {
        return emsMeterenergyteamdataMapper.deleteEmsMeterenergyteamdataById(id);
    }
}
