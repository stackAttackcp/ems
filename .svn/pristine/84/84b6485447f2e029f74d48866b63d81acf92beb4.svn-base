package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsCalctorenergydaydata;
import com.fportal.system.domain.EmsMeterenergydaydata;
import com.fportal.system.domain.VEmsCalctorenergymetermaps;
import org.apache.ibatis.annotations.Param;

/**
 * 统计节点日能耗Mapper接口
 * 
 * @author chengp
 * @date 2025-06-26
 */
public interface EmsCalctorenergydaydataMapper 
{
    /**
     * 查询统计节点日能耗
     * 
     * @param id 统计节点日能耗主键
     * @return 统计节点日能耗
     */
    public EmsCalctorenergydaydata selectEmsCalctorenergydaydataById(Long id);

    /**
     * 查询统计节点日能耗列表
     * 
     * @param emsCalctorenergydaydata 统计节点日能耗
     * @return 统计节点日能耗集合
     */
    public List<EmsCalctorenergydaydata> selectEmsCalctorenergydaydataList(EmsCalctorenergydaydata emsCalctorenergydaydata);

    /**
     * 新增统计节点日能耗
     * 
     * @param emsCalctorenergydaydata 统计节点日能耗
     * @return 结果
     */
    public int insertEmsCalctorenergydaydata(EmsCalctorenergydaydata emsCalctorenergydaydata);

    /**
     * 修改统计节点日能耗
     * 
     * @param emsCalctorenergydaydata 统计节点日能耗
     * @return 结果
     */
    public int updateEmsCalctorenergydaydata(EmsCalctorenergydaydata emsCalctorenergydaydata);

    /**
     * 删除统计节点日能耗
     * 
     * @param id 统计节点日能耗主键
     * @return 结果
     */
    public int deleteEmsCalctorenergydaydataById(Long id);

    /**
     * 批量删除统计节点日能耗
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsCalctorenergydaydataByIds(Long[] ids);

    List<VEmsCalctorenergymetermaps> selectEmsMeterenergydaydataList(@Param("calctorid") Integer calctorid, @Param("reportday") String reportday, @Param("energyid") Integer energyid, @Param("energyusetypeid") Integer energyusetypeid);

    List<EmsCalctorenergydaydata> selectEmsCalctorenergymonthdataList1(EmsCalctorenergydaydata emsCalctorenergydaydata);
}
