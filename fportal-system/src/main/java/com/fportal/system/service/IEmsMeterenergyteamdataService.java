package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsMeterenergyteamdata;

/**
 * 计量表班能耗Service接口
 * 
 * @author chengp
 * @date 2025-07-07
 */
public interface IEmsMeterenergyteamdataService 
{
    /**
     * 查询计量表班能耗
     * 
     * @param id 计量表班能耗主键
     * @return 计量表班能耗
     */
    public EmsMeterenergyteamdata selectEmsMeterenergyteamdataById(Long id);

    /**
     * 查询计量表班能耗列表
     * 
     * @param emsMeterenergyteamdata 计量表班能耗
     * @return 计量表班能耗集合
     */
    public List<EmsMeterenergyteamdata> selectEmsMeterenergyteamdataList(EmsMeterenergyteamdata emsMeterenergyteamdata);

    /**
     * 新增计量表班能耗
     * 
     * @param emsMeterenergyteamdata 计量表班能耗
     * @return 结果
     */
    public int insertEmsMeterenergyteamdata(EmsMeterenergyteamdata emsMeterenergyteamdata);

    /**
     * 修改计量表班能耗
     * 
     * @param emsMeterenergyteamdata 计量表班能耗
     * @return 结果
     */
    public int updateEmsMeterenergyteamdata(EmsMeterenergyteamdata emsMeterenergyteamdata);

    /**
     * 批量删除计量表班能耗
     * 
     * @param ids 需要删除的计量表班能耗主键集合
     * @return 结果
     */
    public int deleteEmsMeterenergyteamdataByIds(Long[] ids);

    /**
     * 删除计量表班能耗信息
     * 
     * @param id 计量表班能耗主键
     * @return 结果
     */
    public int deleteEmsMeterenergyteamdataById(Long id);
}
