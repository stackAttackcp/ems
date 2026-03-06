package com.fportal.system.service.impl;

import java.util.Date;
import java.util.List;

import com.fportal.common.core.domain.TreeMix;
import com.fportal.common.core.domain.model.LoginUser;
import com.fportal.common.utils.DateUtils;
import com.fportal.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysVisualizationProjectTourNodeMapper;
import com.fportal.system.domain.SysVisualizationProjectTourNode;
import com.fportal.system.service.ISysVisualizationProjectTourNodeService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 可视化工程巡游路径Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-09-22
 */
@Service
public class SysVisualizationProjectTourNodeServiceImpl implements ISysVisualizationProjectTourNodeService 
{
    @Autowired
    private SysVisualizationProjectTourNodeMapper sysVisualizationProjectTourNodeMapper;

    /**
     * 查询可视化工程巡游路径
     * 
     * @param id 可视化工程巡游路径主键
     * @return 可视化工程巡游路径
     */
    @Override
    public SysVisualizationProjectTourNode selectSysVisualizationProjectTourNodeById(Long id)
    {
        return sysVisualizationProjectTourNodeMapper.selectSysVisualizationProjectTourNodeById(id);
    }
    /**
     * 查询可视化工程巡游路径[唯一索引]
     *
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径主键
     * @return 可视化工程巡游路径
     */
    @Override
    public SysVisualizationProjectTourNode selectSysVisualizationProjectTourNodeByUI(SysVisualizationProjectTourNode sysVisualizationProjectTourNode)
    {
        return sysVisualizationProjectTourNodeMapper.selectSysVisualizationProjectTourNodeByUI(sysVisualizationProjectTourNode);
    }
    /**
     * 查询可视化工程巡游路径列表
     * 
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径
     * @return 可视化工程巡游路径
     */
    @Override
    public List<SysVisualizationProjectTourNode> selectSysVisualizationProjectTourNodeList(SysVisualizationProjectTourNode sysVisualizationProjectTourNode)
    {
        return sysVisualizationProjectTourNodeMapper.selectSysVisualizationProjectTourNodeList(sysVisualizationProjectTourNode);
    }
    /**
     *
     * 可视化工程巡游-路径排序
     * @param list 可视化工程巡游路径列表
     * @return 可视化工程巡游路径集合
     */
    @Override
    @Transactional
    public int saveOrderTourNode(List<SysVisualizationProjectTourNode> list){
        int count=0;
        for (SysVisualizationProjectTourNode node:list
             ) {
            node.setUpdateTime(new Date());
            count+=sysVisualizationProjectTourNodeMapper.updateSysVisualizationProjectTourNodeOrderNo(node);
        }
        return count;
    }
    /**
     * 新增可视化工程巡游路径
     * 
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径
     * @return 结果
     */
    @Override
    public int insertSysVisualizationProjectTourNode(SysVisualizationProjectTourNode sysVisualizationProjectTourNode)
    {
        sysVisualizationProjectTourNode.setCreateTime(DateUtils.getNowDate());
        return sysVisualizationProjectTourNodeMapper.insertSysVisualizationProjectTourNode(sysVisualizationProjectTourNode);
    }

    /**
     * 修改可视化工程巡游路径
     * 
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径
     * @return 结果
     */
    @Override
    public int updateSysVisualizationProjectTourNode(SysVisualizationProjectTourNode sysVisualizationProjectTourNode)
    {
        sysVisualizationProjectTourNode.setUpdateTime(DateUtils.getNowDate());
        return sysVisualizationProjectTourNodeMapper.updateSysVisualizationProjectTourNode(sysVisualizationProjectTourNode);
    }

    /**
     * 批量删除可视化工程巡游路径
     * 
     * @param ids 需要删除的可视化工程巡游路径主键
     * @return 结果
     */
    @Override
    public int deleteSysVisualizationProjectTourNodeByIds(Long[] ids)
    {
        return sysVisualizationProjectTourNodeMapper.deleteSysVisualizationProjectTourNodeByIds(ids);
    }

    /**
     * 删除可视化工程巡游路径信息
     * 
     * @param id 可视化工程巡游路径主键
     * @return 结果
     */
    @Override
    public int deleteSysVisualizationProjectTourNodeById(Long id)
    {
        return sysVisualizationProjectTourNodeMapper.deleteSysVisualizationProjectTourNodeById(id);
    }
}
