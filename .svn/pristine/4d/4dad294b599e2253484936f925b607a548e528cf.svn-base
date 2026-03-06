package com.fportal.system.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import com.fportal.common.core.domain.TreeMix;
import com.fportal.common.utils.DateUtils;
import com.fportal.system.domain.TreeMixExtend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysVisualizationProjectTourMapper;
import com.fportal.system.domain.SysVisualizationProjectTour;
import com.fportal.system.service.ISysVisualizationProjectTourService;

/**
 * 可视化工程巡游Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-09-22
 */
@Service
public class SysVisualizationProjectTourServiceImpl implements ISysVisualizationProjectTourService 
{
    @Autowired
    private SysVisualizationProjectTourMapper sysVisualizationProjectTourMapper;

    /**
     * 查询可视化工程巡游
     * 
     * @param id 可视化工程巡游主键
     * @return 可视化工程巡游
     */
    @Override
    public SysVisualizationProjectTour selectSysVisualizationProjectTourById(Long id)
    {
        return sysVisualizationProjectTourMapper.selectSysVisualizationProjectTourById(id);
    }
    @Override
    public SysVisualizationProjectTour selectSysVisualizationProjectTourByUI(SysVisualizationProjectTour sysVisualizationProjectTour){
        return sysVisualizationProjectTourMapper.selectSysVisualizationProjectTourByUI(sysVisualizationProjectTour);
    }

    /**
     * 查询可视化工程巡游列表
     * 
     * @param sysVisualizationProjectTour 可视化工程巡游
     * @return 可视化工程巡游
     */
    @Override
    public List<SysVisualizationProjectTour> selectSysVisualizationProjectTourList(SysVisualizationProjectTour sysVisualizationProjectTour)
    {
        return sysVisualizationProjectTourMapper.selectSysVisualizationProjectTourList(sysVisualizationProjectTour);
    }
    //获取巡游树根节点
    @Override
    public List<TreeMix> selectTourMixTreeList(SysVisualizationProjectTour sysVisualizationProjectTour){
        List<SysVisualizationProjectTour> list=  sysVisualizationProjectTourMapper.selectSysVisualizationProjectTourList(sysVisualizationProjectTour);
        return list.stream().map(TreeMixExtend::new).collect(Collectors.toList());
    }
    /**
     * 新增可视化工程巡游
     * 
     * @param sysVisualizationProjectTour 可视化工程巡游
     * @return 结果
     */
    @Override
    public int insertSysVisualizationProjectTour(SysVisualizationProjectTour sysVisualizationProjectTour)
    {
        sysVisualizationProjectTour.setCreateTime(DateUtils.getNowDate());
        return sysVisualizationProjectTourMapper.insertSysVisualizationProjectTour(sysVisualizationProjectTour);
    }

    /**
     * 修改可视化工程巡游
     * 
     * @param sysVisualizationProjectTour 可视化工程巡游
     * @return 结果
     */
    @Override
    public int updateSysVisualizationProjectTour(SysVisualizationProjectTour sysVisualizationProjectTour)
    {
        sysVisualizationProjectTour.setUpdateTime(DateUtils.getNowDate());
        return sysVisualizationProjectTourMapper.updateSysVisualizationProjectTour(sysVisualizationProjectTour);
    }

    /**
     * 批量删除可视化工程巡游
     * 
     * @param ids 需要删除的可视化工程巡游主键
     * @return 结果
     */
    @Override
    public int deleteSysVisualizationProjectTourByIds(Long[] ids)
    {
        return sysVisualizationProjectTourMapper.deleteSysVisualizationProjectTourByIds(ids);
    }

    /**
     * 删除可视化工程巡游信息
     * 
     * @param id 可视化工程巡游主键
     * @return 结果
     */
    @Override
    public int deleteSysVisualizationProjectTourById(Long id)
    {
        return sysVisualizationProjectTourMapper.deleteSysVisualizationProjectTourById(id);
    }
}
