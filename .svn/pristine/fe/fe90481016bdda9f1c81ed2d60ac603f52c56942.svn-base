package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsCalctorenergyteamdata;
import com.fportal.system.domain.VEmsCalctorenergymetermaps;
import org.apache.ibatis.annotations.Param;

/**
 * 统计节点班能耗Mapper接口
 * 
 * @author chengp
 * @date 2025-07-07
 */
public interface EmsCalctorenergyteamdataMapper 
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
     * 删除统计节点班能耗
     * 
     * @param id 统计节点班能耗主键
     * @return 结果
     */
    public int deleteEmsCalctorenergyteamdataById(Long id);

    /**
     * 批量删除统计节点班能耗
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsCalctorenergyteamdataByIds(Long[] ids);

    List<VEmsCalctorenergymetermaps> selectEmsMeterenergyteamdataList(@Param("calctorid") Integer calctorid, @Param("reportday") String reportday,@Param("shift") Integer shift,@Param("termNo") Integer termNo, @Param("energyid") Integer energyid, @Param("energyusetypeid") Integer energyusetypeid);
}
