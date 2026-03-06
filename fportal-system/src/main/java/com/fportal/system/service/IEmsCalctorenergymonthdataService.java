package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsCalctorenergymonthdata;
import com.fportal.system.domain.VEmsCalctorenergymetermaps;

/**
 * 统计节点月能耗Service接口
 * 
 * @author chengp
 * @date 2025-07-04
 */
public interface IEmsCalctorenergymonthdataService 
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
     * 批量删除统计节点月能耗
     * 
     * @param ids 需要删除的统计节点月能耗主键集合
     * @return 结果
     */
    public int deleteEmsCalctorenergymonthdataByIds(Long[] ids);

    /**
     * 删除统计节点月能耗信息
     * 
     * @param id 统计节点月能耗主键
     * @return 结果
     */
    public int deleteEmsCalctorenergymonthdataById(Long id);

    List<VEmsCalctorenergymetermaps> selectEmsMeterenergymonthdataList(Integer calctorid, Integer reportmonth, Integer energyid, Integer energyusetypeid);

    List<EmsCalctorenergymonthdata> selectEmsCalctorenergymonthdataList1(EmsCalctorenergymonthdata emsCalctorenergymonthdata);
}
