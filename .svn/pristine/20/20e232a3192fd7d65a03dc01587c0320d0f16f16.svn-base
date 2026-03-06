package com.fportal.system.service.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import com.fportal.common.core.domain.TreeSelect;
import com.fportal.common.utils.DateUtils;
import com.fportal.common.utils.StringUtils;
import com.fportal.system.domain.TreeSelectExtend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysVisualizationSceneMapper;
import com.fportal.system.domain.SysVisualizationScene;
import com.fportal.system.service.ISysVisualizationSceneService;

/**
 * 可视化场景Service业务层处理
 *
 * @author zhouyh
 * @date 2025-08-14
 */
@Service
public class SysVisualizationSceneServiceImpl implements ISysVisualizationSceneService
{
    @Autowired
    private SysVisualizationSceneMapper sysVisualizationSceneMapper;

    /**
     * 查询可视化场景
     *
     * @param sceneId 可视化场景主键
     * @return 可视化场景
     */
    @Override
    public SysVisualizationScene selectSysVisualizationSceneBySceneId(Long sceneId)
    {
        return sysVisualizationSceneMapper.selectSysVisualizationSceneBySceneId(sceneId);
    }
    /**
     * 查询可视化场景(通过唯一索引)
     *
     * @param sysVisualizationScene 可视化场景
     * @return 可视化场景
     */
    @Override
    public SysVisualizationScene selectSysVisualizationSceneByUI(SysVisualizationScene sysVisualizationScene){
        return sysVisualizationSceneMapper.selectSysVisualizationSceneByUI(sysVisualizationScene);
    }
    /**
     * 查询可视化场景列表
     *
     * @param sysVisualizationScene 可视化场景
     * @return 可视化场景
     */
    @Override
    public List<SysVisualizationScene> selectSysVisualizationSceneList(SysVisualizationScene sysVisualizationScene)
    {
        return sysVisualizationSceneMapper.selectSysVisualizationSceneList(sysVisualizationScene);
    }

    @Override
    public List<TreeSelect> selectSceneTreeList(SysVisualizationScene sysVisualizationScene) {

        List<SysVisualizationScene> list= sysVisualizationSceneMapper.selectSysVisualizationSceneList(sysVisualizationScene);
        return buildSceneTreeSelect(list);
    }
    @Override
    public List<TreeSelect> buildSceneTreeSelect(List<SysVisualizationScene> list) {
        List<SysVisualizationScene> senceTrees = buildSceneTree(list);
        return senceTrees.stream().map(TreeSelectExtend::new).collect(Collectors.toList());
    }
    @Override
    public List<SysVisualizationScene> buildSceneTree(List<SysVisualizationScene> list) {
        List<SysVisualizationScene> returnList = new ArrayList<SysVisualizationScene>();
        List<Long> tempList = list.stream().map(SysVisualizationScene::getSceneId).collect(Collectors.toList());
        for (SysVisualizationScene sence : list)
        {
            // 如果是顶级节点, 遍历该父节点的所有子节点
            if (!tempList.contains(sence.getParentId()))
            {
                recursionFn(list, sence);
                returnList.add(sence);
            }
        }
        if (returnList.isEmpty())
        {
            returnList = list;
        }
        return returnList;
    }

    //递归方法
    private void recursionFn(List<SysVisualizationScene> list, SysVisualizationScene sence) {
        // 得到子节点列表
        List<SysVisualizationScene> childList = getChildList(list, sence);
        sence.setChildren(childList);
        for (SysVisualizationScene tChild : childList)
        {
            if (hasChild(list, tChild))
            {
                recursionFn(list, tChild);
            }
        }
    }

    private boolean hasChild(List<SysVisualizationScene> list, SysVisualizationScene tChild) {
        return getChildList(list, tChild).size() > 0;
    }

    private List<SysVisualizationScene> getChildList(List<SysVisualizationScene> list, SysVisualizationScene sence) {
        List<SysVisualizationScene> tlist = new ArrayList<SysVisualizationScene>();
        Iterator<SysVisualizationScene> it = list.iterator();
        while (it.hasNext())
        {
            SysVisualizationScene n = (SysVisualizationScene) it.next();
            if (StringUtils.isNotNull(n.getParentId()) && n.getParentId().longValue() == sence.getSceneId().longValue())
            {
                tlist.add(n);
            }
        }
        return tlist;
    }

    /**
     * 新增可视化场景
     *
     * @param sysVisualizationScene 可视化场景
     * @return 结果
     */
    @Override
    public int insertSysVisualizationScene(SysVisualizationScene sysVisualizationScene)
    {
        sysVisualizationScene.setCreateTime(DateUtils.getNowDate());
        return sysVisualizationSceneMapper.insertSysVisualizationScene(sysVisualizationScene);
    }

    /**
     * 修改可视化场景
     *
     * @param sysVisualizationScene 可视化场景
     * @return 结果
     */
    @Override
    public int updateSysVisualizationScene(SysVisualizationScene sysVisualizationScene)
    {
        sysVisualizationScene.setUpdateTime(DateUtils.getNowDate());
        return sysVisualizationSceneMapper.updateSysVisualizationScene(sysVisualizationScene);
    }

    /**
     * 批量删除可视化场景
     *
     * @param sceneIds 需要删除的可视化场景主键
     * @return 结果
     */
    @Override
    public int deleteSysVisualizationSceneBySceneIds(Long[] sceneIds)
    {
        return sysVisualizationSceneMapper.deleteSysVisualizationSceneBySceneIds(sceneIds);
    }

    /**
     * 删除可视化场景信息
     *
     * @param sceneId 可视化场景主键
     * @return 结果
     */
    @Override
    public int deleteSysVisualizationSceneBySceneId(Long sceneId)
    {
        return sysVisualizationSceneMapper.deleteSysVisualizationSceneBySceneId(sceneId);
    }
}
