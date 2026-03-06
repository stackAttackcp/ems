package com.fportal.system.service.impl;

import java.util.List;

import com.fportal.system.domain.VEmsCalctorenergymetermaps;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsCalctorenergyteamdataMapper;
import com.fportal.system.domain.EmsCalctorenergyteamdata;
import com.fportal.system.service.IEmsCalctorenergyteamdataService;

/**
 * 统计节点班能耗Service业务层处理
 * 
 * @author chengp
 * @date 2025-07-07
 */
@Service
public class EmsCalctorenergyteamdataServiceImpl implements IEmsCalctorenergyteamdataService 
{
    @Autowired
    private EmsCalctorenergyteamdataMapper emsCalctorenergyteamdataMapper;

    /**
     * 查询统计节点班能耗
     * 
     * @param id 统计节点班能耗主键
     * @return 统计节点班能耗
     */
    @Override
    public EmsCalctorenergyteamdata selectEmsCalctorenergyteamdataById(Long id)
    {
        return emsCalctorenergyteamdataMapper.selectEmsCalctorenergyteamdataById(id);
    }

    /**
     * 查询统计节点班能耗列表
     * 
     * @param emsCalctorenergyteamdata 统计节点班能耗
     * @return 统计节点班能耗
     */
    @Override
    public List<EmsCalctorenergyteamdata> selectEmsCalctorenergyteamdataList(EmsCalctorenergyteamdata emsCalctorenergyteamdata)
    {
        return emsCalctorenergyteamdataMapper.selectEmsCalctorenergyteamdataList(emsCalctorenergyteamdata);
    }

    /**
     * 新增统计节点班能耗
     * 
     * @param emsCalctorenergyteamdata 统计节点班能耗
     * @return 结果
     */
    @Override
    public int insertEmsCalctorenergyteamdata(EmsCalctorenergyteamdata emsCalctorenergyteamdata)
    {
        return emsCalctorenergyteamdataMapper.insertEmsCalctorenergyteamdata(emsCalctorenergyteamdata);
    }

    /**
     * 修改统计节点班能耗
     * 
     * @param emsCalctorenergyteamdata 统计节点班能耗
     * @return 结果
     */
    @Override
    public int updateEmsCalctorenergyteamdata(EmsCalctorenergyteamdata emsCalctorenergyteamdata)
    {
        return emsCalctorenergyteamdataMapper.updateEmsCalctorenergyteamdata(emsCalctorenergyteamdata);
    }

    /**
     * 批量删除统计节点班能耗
     * 
     * @param ids 需要删除的统计节点班能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergyteamdataByIds(Long[] ids)
    {
        return emsCalctorenergyteamdataMapper.deleteEmsCalctorenergyteamdataByIds(ids);
    }

    /**
     * 删除统计节点班能耗信息
     * 
     * @param id 统计节点班能耗主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergyteamdataById(Long id)
    {
        return emsCalctorenergyteamdataMapper.deleteEmsCalctorenergyteamdataById(id);
    }

    @Override
    public List<VEmsCalctorenergymetermaps> selectEmsMeterenergyteamdataList(Integer calctorid, String reportday,Integer shift,Integer termNo, Integer energyid, Integer energyusetypeid) {
        return emsCalctorenergyteamdataMapper.selectEmsMeterenergyteamdataList(calctorid,reportday,shift,termNo,energyid,energyusetypeid);
    }
}
