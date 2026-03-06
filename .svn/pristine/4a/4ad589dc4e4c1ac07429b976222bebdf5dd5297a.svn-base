package com.fportal.system.service.impl;

import java.util.List;

import com.fportal.system.domain.VEmsCalctorenergymetermaps;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsCalctorenergymonthdataMapper;
import com.fportal.system.domain.EmsCalctorenergymonthdata;
import com.fportal.system.service.IEmsCalctorenergymonthdataService;

/**
 * 统计节点月能耗Service业务层处理
 * 
 * @author chengp
 * @date 2025-07-04
 */
@Service
public class EmsCalctorenergymonthdataServiceImpl implements IEmsCalctorenergymonthdataService 
{
    @Autowired
    private EmsCalctorenergymonthdataMapper emsCalctorenergymonthdataMapper;

    /**
     * 查询统计节点月能耗
     * 
     * @param id 统计节点月能耗主键
     * @return 统计节点月能耗
     */
    @Override
    public EmsCalctorenergymonthdata selectEmsCalctorenergymonthdataById(Long id)
    {
        return emsCalctorenergymonthdataMapper.selectEmsCalctorenergymonthdataById(id);
    }

    /**
     * 查询统计节点月能耗列表
     * 
     * @param emsCalctorenergymonthdata 统计节点月能耗
     * @return 统计节点月能耗
     */
    @Override
    public List<EmsCalctorenergymonthdata> selectEmsCalctorenergymonthdataList(EmsCalctorenergymonthdata emsCalctorenergymonthdata)
    {
        return emsCalctorenergymonthdataMapper.selectEmsCalctorenergymonthdataList(emsCalctorenergymonthdata);
    }

    /**
     * 新增统计节点月能耗
     * 
     * @param emsCalctorenergymonthdata 统计节点月能耗
     * @return 结果
     */
    @Override
    public int insertEmsCalctorenergymonthdata(EmsCalctorenergymonthdata emsCalctorenergymonthdata)
    {
        return emsCalctorenergymonthdataMapper.insertEmsCalctorenergymonthdata(emsCalctorenergymonthdata);
    }

    /**
     * 修改统计节点月能耗
     * 
     * @param emsCalctorenergymonthdata 统计节点月能耗
     * @return 结果
     */
    @Override
    public int updateEmsCalctorenergymonthdata(EmsCalctorenergymonthdata emsCalctorenergymonthdata)
    {
        return emsCalctorenergymonthdataMapper.updateEmsCalctorenergymonthdata(emsCalctorenergymonthdata);
    }

    /**
     * 批量删除统计节点月能耗
     * 
     * @param ids 需要删除的统计节点月能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergymonthdataByIds(Long[] ids)
    {
        return emsCalctorenergymonthdataMapper.deleteEmsCalctorenergymonthdataByIds(ids);
    }

    /**
     * 删除统计节点月能耗信息
     * 
     * @param id 统计节点月能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergymonthdataById(Long id)
    {
        return emsCalctorenergymonthdataMapper.deleteEmsCalctorenergymonthdataById(id);
    }

    @Override
    public List<VEmsCalctorenergymetermaps> selectEmsMeterenergymonthdataList(Integer calctorid, Integer reportmonth, Integer energyid, Integer energyusetypeid) {
        return emsCalctorenergymonthdataMapper.selectEmsMeterenergymonthdataList(calctorid,reportmonth,energyid,energyusetypeid);
    }

    @Override
    public List<EmsCalctorenergymonthdata> selectEmsCalctorenergymonthdataList1(EmsCalctorenergymonthdata emsCalctorenergymonthdata) {
        return emsCalctorenergymonthdataMapper.selectEmsCalctorenergymonthdataList1(emsCalctorenergymonthdata);
    }
}
