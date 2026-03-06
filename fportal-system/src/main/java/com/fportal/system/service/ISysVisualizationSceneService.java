package com.fportal.system.service;

import java.util.List;

import com.fportal.common.core.domain.TreeSelect;
import com.fportal.system.domain.SysVisualizationScene;

/**
 * 可视化场景Service接口
 *
 * @author zhouyh
 * @date 2025-08-14
 */
public interface ISysVisualizationSceneService
{
    /**
     * 查询可视化场景
     *
     * @param sceneId 可视化场景主键
     * @return 可视化场景
     */
    public SysVisualizationScene selectSysVisualizationSceneBySceneId(Long sceneId);
    /**
     * 查询可视化场景(通过唯一索引)
     *
     * @param sysVisualizationScene 可视化场景
     * @return 可视化场景
     */
    public SysVisualizationScene selectSysVisualizationSceneByUI(SysVisualizationScene sysVisualizationScene);
    /**
     * 查询可视化场景列表
     *
     * @param sysVisualizationScene 可视化场景
     * @return 可视化场景集合
     */
    public List<SysVisualizationScene> selectSysVisualizationSceneList(SysVisualizationScene sysVisualizationScene);

    /**
     * 查询可视化场景树
     *
     * @param sysVisualizationScene 可视化场景
     * @return 可视化场景树
     */
    public List<TreeSelect> selectSceneTreeList(SysVisualizationScene sysVisualizationScene);
    /**
     * 构建可视化场景树
     *
     * @param list 可视化场景列表
     * @return 可视化场景树
     */
    public List<TreeSelect> buildSceneTreeSelect(List<SysVisualizationScene> list);

    /**
     * 可视化场景树的列表结构
     *
     * @param list 可视化场景列表
     * @return 可视化场景树的列表结构
     */
    public List<SysVisualizationScene> buildSceneTree(List<SysVisualizationScene> list);


    /**
     * 新增可视化场景
     *
     * @param sysVisualizationScene 可视化场景
     * @return 结果
     */
    public int insertSysVisualizationScene(SysVisualizationScene sysVisualizationScene);

    /**
     * 修改可视化场景
     *
     * @param sysVisualizationScene 可视化场景
     * @return 结果
     */
    public int updateSysVisualizationScene(SysVisualizationScene sysVisualizationScene);

    /**
     * 批量删除可视化场景
     *
     * @param sceneIds 需要删除的可视化场景主键集合
     * @return 结果
     */
    public int deleteSysVisualizationSceneBySceneIds(Long[] sceneIds);

    /**
     * 删除可视化场景信息
     *
     * @param sceneId 可视化场景主键
     * @return 结果
     */
    public int deleteSysVisualizationSceneBySceneId(Long sceneId);
}
