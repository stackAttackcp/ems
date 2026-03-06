package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsCalctorenergydaydata;
import com.fportal.system.domain.EmsMeterenergydaydata;
import com.fportal.system.domain.VEmsCalctorenergymetermaps;

/**
 * 统计节点日能耗Service接口
 * 
 * @author chengp
 * @date 2025-06-26
 */
public interface IEmsCalctorenergydaydataService 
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
     * 批量删除统计节点日能耗
     * 
     * @param ids 需要删除的统计节点日能耗主键集合
     * @return 结果
     */
    public int deleteEmsCalctorenergydaydataByIds(Long[] ids);

    /**
     * 删除统计节点日能耗信息
     * 
     * @param id 统计节点日能耗主键
     * @return 结果
     */
    public int deleteEmsCalctorenergydaydataById(Long id);

    List<VEmsCalctorenergymetermaps> selectEmsMeterenergydaydataList(Integer calctorid, String reportday, Integer energyid, Integer energyusetypeid);

    List<EmsCalctorenergydaydata> selectEmsCalctorenergydaydataList1(EmsCalctorenergydaydata emsCalctorenergydaydata);
}
