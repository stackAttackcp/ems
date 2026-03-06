package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsCalctorenergyteamdata;
import com.fportal.system.domain.VEmsCalctorenergymetermaps;

/**
 * 统计节点班能耗Service接口
 * 
 * @author chengp
 * @date 2025-07-07
 */
public interface IEmsCalctorenergyteamdataService 
{
    /**
     * 查询统计节点班能耗
     * 
     * @param id 统计节点班能耗主键
     * @return 统计节点班能耗
     */
    public EmsCalctorenergyteamdata selectEmsCalctorenergyteamdataById(Long id);

    /**
     * 查询统计节点班能耗列表
     * 
     * @param emsCalctorenergyteamdata 统计节点班能耗
     * @return 统计节点班能耗集合
     */
    public List<EmsCalctorenergyteamdata> selectEmsCalctorenergyteamdataList(EmsCalctorenergyteamdata emsCalctorenergyteamdata);

    /**
     * 新增统计节点班能耗
     * 
     * @param emsCalctorenergyteamdata 统计节点班能耗
     * @return 结果
     */
    public int insertEmsCalctorenergyteamdata(EmsCalctorenergyteamdata emsCalctorenergyteamdata);

    /**
     * 修改统计节点班能耗
     * 
     * @param emsCalctorenergyteamdata 统计节点班能耗
     * @return 结果
     */
    public int updateEmsCalctorenergyteamdata(EmsCalctorenergyteamdata emsCalctorenergyteamdata);

    /**
     * 批量删除统计节点班能耗
     * 
     * @param ids 需要删除的统计节点班能耗主键集合
     * @return 结果
     */
    public int deleteEmsCalctorenergyteamdataByIds(Long[] ids);

    /**
     * 删除统计节点班能耗信息
     * 
     * @param id 统计节点班能耗主键
     * @return 结果
     */
    public int deleteEmsCalctorenergyteamdataById(Long id);

    List<VEmsCalctorenergymetermaps> selectEmsMeterenergyteamdataList(Integer calctorid, String reportday,Integer shift,Integer termNo, Integer energyid, Integer energyusetypeid);
}
