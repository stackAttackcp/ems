package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysVisualizationProjectMapper;
import com.fportal.system.domain.SysVisualizationProject;
import com.fportal.system.service.ISysVisualizationProjectService;

/**
 * 可视化工程Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-06-18
 */
@Service
public class SysVisualizationProjectServiceImpl implements ISysVisualizationProjectService 
{
    @Autowired
    private SysVisualizationProjectMapper sysVisualizationProjectMapper;

    /**
     * 查询可视化工程
     * 
     * @param projectId 可视化工程主键
     * @return 可视化工程
     */
    @Override
    public SysVisualizationProject selectSysVisualizationProjectByProjectId(Long projectId)
    {
        return sysVisualizationProjectMapper.selectSysVisualizationProjectByProjectId(projectId);
    }

    /**
     * 查询可视化工程列表
     * 
     * @param sysVisualizationProject 可视化工程
     * @return 可视化工程
     */
    @Override
    public List<SysVisualizationProject> selectSysVisualizationProjectList(SysVisualizationProject sysVisualizationProject)
    {
        return sysVisualizationProjectMapper.selectSysVisualizationProjectList(sysVisualizationProject);
    }

    /**
     * 新增可视化工程
     * 
     * @param sysVisualizationProject 可视化工程
     * @return 结果
     */
    @Override
    public int insertSysVisualizationProject(SysVisualizationProject sysVisualizationProject)
    {
        sysVisualizationProject.setCreateTime(DateUtils.getNowDate());
        return sysVisualizationProjectMapper.insertSysVisualizationProject(sysVisualizationProject);
    }

    /**
     * 修改可视化工程
     * 
     * @param sysVisualizationProject 可视化工程
     * @return 结果
     */
    @Override
    public int updateSysVisualizationProject(SysVisualizationProject sysVisualizationProject)
    {
        sysVisualizationProject.setUpdateTime(DateUtils.getNowDate());
        return sysVisualizationProjectMapper.updateSysVisualizationProject(sysVisualizationProject);
    }

    /**
     * 批量删除可视化工程
     * 
     * @param projectIds 需要删除的可视化工程主键
     * @return 结果
     */
    @Override
    public int deleteSysVisualizationProjectByProjectIds(Long[] projectIds)
    {
        return sysVisualizationProjectMapper.deleteSysVisualizationProjectByProjectIds(projectIds);
    }

    /**
     * 删除可视化工程信息
     * 
     * @param projectId 可视化工程主键
     * @return 结果
     */
    @Override
    public int deleteSysVisualizationProjectByProjectId(Long projectId)
    {
        return sysVisualizationProjectMapper.deleteSysVisualizationProjectByProjectId(projectId);
    }
}
