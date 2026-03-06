package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.SysVisualizationProject;

/**
 * 可视化工程Service接口
 * 
 * @author zhouyh
 * @date 2025-06-18
 */
public interface ISysVisualizationProjectService 
{
    /**
     * 查询可视化工程
     * 
     * @param projectId 可视化工程主键
     * @return 可视化工程
     */
    public SysVisualizationProject selectSysVisualizationProjectByProjectId(Long projectId);

    /**
     * 查询可视化工程列表
     * 
     * @param sysVisualizationProject 可视化工程
     * @return 可视化工程集合
     */
    public List<SysVisualizationProject> selectSysVisualizationProjectList(SysVisualizationProject sysVisualizationProject);

    /**
     * 新增可视化工程
     * 
     * @param sysVisualizationProject 可视化工程
     * @return 结果
     */
    public int insertSysVisualizationProject(SysVisualizationProject sysVisualizationProject);

    /**
     * 修改可视化工程
     * 
     * @param sysVisualizationProject 可视化工程
     * @return 结果
     */
    public int updateSysVisualizationProject(SysVisualizationProject sysVisualizationProject);

    /**
     * 批量删除可视化工程
     * 
     * @param projectIds 需要删除的可视化工程主键集合
     * @return 结果
     */
    public int deleteSysVisualizationProjectByProjectIds(Long[] projectIds);

    /**
     * 删除可视化工程信息
     * 
     * @param projectId 可视化工程主键
     * @return 结果
     */
    public int deleteSysVisualizationProjectByProjectId(Long projectId);
}
