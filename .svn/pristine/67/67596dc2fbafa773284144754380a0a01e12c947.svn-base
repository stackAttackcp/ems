package com.fportal.system.service;

import java.util.List;

import com.fportal.common.core.domain.TreeMix;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.spring.SpringUtils;
import com.fportal.system.domain.SysVisualizationProjectTour;

/**
 * 可视化工程巡游Service接口
 * 
 * @author zhouyh
 * @date 2025-09-22
 */
public interface ISysVisualizationProjectTourService 
{
    /**
     * 查询可视化工程巡游
     * 
     * @param id 可视化工程巡游主键
     * @return 可视化工程巡游
     */
    public SysVisualizationProjectTour selectSysVisualizationProjectTourById(Long id);
    public SysVisualizationProjectTour selectSysVisualizationProjectTourByUI(SysVisualizationProjectTour sysVisualizationProjectTour);
    /**
     * 查询可视化工程巡游列表
     * 
     * @param sysVisualizationProjectTour 可视化工程巡游
     * @return 可视化工程巡游集合
     */
    public List<SysVisualizationProjectTour> selectSysVisualizationProjectTourList(SysVisualizationProjectTour sysVisualizationProjectTour);

    //获取巡游树根节点
    public List<TreeMix> selectTourMixTreeList(SysVisualizationProjectTour sysVisualizationProjectTour);

    /**
     * 新增可视化工程巡游
     * 
     * @param sysVisualizationProjectTour 可视化工程巡游
     * @return 结果
     */
    public int insertSysVisualizationProjectTour(SysVisualizationProjectTour sysVisualizationProjectTour);

    /**
     * 修改可视化工程巡游
     * 
     * @param sysVisualizationProjectTour 可视化工程巡游
     * @return 结果
     */
    public int updateSysVisualizationProjectTour(SysVisualizationProjectTour sysVisualizationProjectTour);

    /**
     * 批量删除可视化工程巡游
     * 
     * @param ids 需要删除的可视化工程巡游主键集合
     * @return 结果
     */
    public int deleteSysVisualizationProjectTourByIds(Long[] ids);

    /**
     * 删除可视化工程巡游信息
     * 
     * @param id 可视化工程巡游主键
     * @return 结果
     */
    public int deleteSysVisualizationProjectTourById(Long id);
}
