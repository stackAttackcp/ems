package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsCalctorenergymonthdata;
import com.fportal.system.domain.VEmsCalctorenergymetermaps;
import org.apache.ibatis.annotations.Param;

/**
 * 统计节点月能耗Mapper接口
 * 
 * @author chengp
 * @date 2025-07-04
 */
public interface EmsCalctorenergymonthdataMapper 
{
    /**
     * 查询统计节点月能耗
     * 
     * @param id 统计节点月能耗主键
     * @return 统计节点月能耗
     */
    public EmsCalctorenergymonthdata selectEmsCalctorenergymonthdataById(Long id);

    /**
     * 查询统计节点月能耗列表
     * 
     * @param emsCalctorenergymonthdata 统计节点月能耗
     * @return 统计节点月能耗集合
     */
    public List<EmsCalctorenergymonthdata> selectEmsCalctorenergymonthdataList(EmsCalctorenergymonthdata emsCalctorenergymonthdata);

    /**
     * 新增统计节点月能耗
     * 
     * @param emsCalctorenergymonthdata 统计节点月能耗
     * @return 结果
     */
    public int insertEmsCalctorenergymonthdata(EmsCalctorenergymonthdata emsCalctorenergymonthdata);

    /**
     * 修改统计节点月能耗
     * 
     * @param emsCalctorenergymonthdata 统计节点月能耗
     * @return 结果
     */
    public int updateEmsCalctorenergymonthdata(EmsCalctorenergymonthdata emsCalctorenergymonthdata);

    /**
     * 删除统计节点月能耗
     * 
     * @param id 统计节点月能耗主键
     * @return 结果
     */
    public int deleteEmsCalctorenergymonthdataById(Long id);

    /**
     * 批量删除统计节点月能耗
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsCalctorenergymonthdataByIds(Long[] ids);

    List<VEmsCalctorenergymetermaps> selectEmsMeterenergymonthdataList(@Param("calctorid") Integer calctorid,@Param("reportmonth") Integer reportmonth,@Param("energyid") Integer energyid,@Param("energyusetypeid") Integer energyusetypeid);

    List<EmsCalctorenergymonthdata> selectEmsCalctorenergymonthdataList1(EmsCalctorenergymonthdata emsCalctorenergymonthdata);
}
