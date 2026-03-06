package com.fportal.system.service.impl;

import java.util.List;

import com.fportal.system.domain.EmsMeterenergydaydata;
import com.fportal.system.domain.VEmsCalctorenergymetermaps;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsCalctorenergydaydataMapper;
import com.fportal.system.domain.EmsCalctorenergydaydata;
import com.fportal.system.service.IEmsCalctorenergydaydataService;

/**
 * 统计节点日能耗Service业务层处理
 * 
 * @author chengp
 * @date 2025-06-26
 */
@Service
public class EmsCalctorenergydaydataServiceImpl implements IEmsCalctorenergydaydataService 
{
    @Autowired
    private EmsCalctorenergydaydataMapper emsCalctorenergydaydataMapper;

    /**
     * 查询统计节点日能耗
     * 
     * @param id 统计节点日能耗主键
     * @return 统计节点日能耗
     */
    @Override
    public EmsCalctorenergydaydata selectEmsCalctorenergydaydataById(Long id)
    {
        return emsCalctorenergydaydataMapper.selectEmsCalctorenergydaydataById(id);
    }

    /**
     * 查询统计节点日能耗列表
     * 
     * @param emsCalctorenergydaydata 统计节点日能耗
     * @return 统计节点日能耗
     */
    @Override
    public List<EmsCalctorenergydaydata> selectEmsCalctorenergydaydataList(EmsCalctorenergydaydata emsCalctorenergydaydata)
    {
        return emsCalctorenergydaydataMapper.selectEmsCalctorenergydaydataList(emsCalctorenergydaydata);
    }

    /**
     * 新增统计节点日能耗
     * 
     * @param emsCalctorenergydaydata 统计节点日能耗
     * @return 结果
     */
    @Override
    public int insertEmsCalctorenergydaydata(EmsCalctorenergydaydata emsCalctorenergydaydata)
    {
        return emsCalctorenergydaydataMapper.insertEmsCalctorenergydaydata(emsCalctorenergydaydata);
    }

    /**
     * 修改统计节点日能耗
     * 
     * @param emsCalctorenergydaydata 统计节点日能耗
     * @return 结果
     */
    @Override
    public int updateEmsCalctorenergydaydata(EmsCalctorenergydaydata emsCalctorenergydaydata)
    {
        return emsCalctorenergydaydataMapper.updateEmsCalctorenergydaydata(emsCalctorenergydaydata);
    }

    /**
     * 批量删除统计节点日能耗
     * 
     * @param ids 需要删除的统计节点日能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergydaydataByIds(Long[] ids)
    {
        return emsCalctorenergydaydataMapper.deleteEmsCalctorenergydaydataByIds(ids);
    }

    /**
     * 删除统计节点日能耗信息
     * 
     * @param id 统计节点日能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergydaydataById(Long id)
    {
        return emsCalctorenergydaydataMapper.deleteEmsCalctorenergydaydataById(id);
    }

    @Override
    public List<VEmsCalctorenergymetermaps> selectEmsMeterenergydaydataList(Integer calctorid, String reportday, Integer energyid, Integer energyusetypeid) {
        return emsCalctorenergydaydataMapper.selectEmsMeterenergydaydataList(calctorid,reportday,energyid,energyusetypeid);
    }

    @Override
    public List<EmsCalctorenergydaydata> selectEmsCalctorenergydaydataList1(EmsCalctorenergydaydata emsCalctorenergydaydata) {
        return emsCalctorenergydaydataMapper.selectEmsCalctorenergymonthdataList1(emsCalctorenergydaydata);
    }
}
