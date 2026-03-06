package com.fportal.system.service;

import java.util.List;

import com.fportal.common.core.domain.TreeMix;
import com.fportal.system.domain.SysVisualizationProjectTourNode;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 可视化工程巡游路径Service接口
 * 
 * @author zhouyh
 * @date 2025-09-22
 */
public interface ISysVisualizationProjectTourNodeService 
{
    /**
     * 查询可视化工程巡游路径
     * 
     * @param id 可视化工程巡游路径主键
     * @return 可视化工程巡游路径
     */
    public SysVisualizationProjectTourNode selectSysVisualizationProjectTourNodeById(Long id);
    /**
     * 查询可视化工程巡游路径[唯一索引]
     *
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径主键
     * @return 可视化工程巡游路径
     */
    public SysVisualizationProjectTourNode selectSysVisualizationProjectTourNodeByUI(SysVisualizationProjectTourNode sysVisualizationProjectTourNode);
    /**
     * 查询可视化工程巡游路径列表
     * 
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径
     * @return 可视化工程巡游路径集合
     */
    public List<SysVisualizationProjectTourNode> selectSysVisualizationProjectTourNodeList(SysVisualizationProjectTourNode sysVisualizationProjectTourNode);

    /**
     *
     * 可视化工程巡游-路径排序
     * @param list 可视化工程巡游路径列表
     * @return 可视化工程巡游路径集合
     */
    public int saveOrderTourNode(List<SysVisualizationProjectTourNode> list);


    /**
     * 新增可视化工程巡游路径
     * 
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径
     * @return 结果
     */
    public int insertSysVisualizationProjectTourNode(SysVisualizationProjectTourNode sysVisualizationProjectTourNode);

    /**
     * 修改可视化工程巡游路径
     * 
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径
     * @return 结果
     */
    public int updateSysVisualizationProjectTourNode(SysVisualizationProjectTourNode sysVisualizationProjectTourNode);

    /**
     * 批量删除可视化工程巡游路径
     * 
     * @param ids 需要删除的可视化工程巡游路径主键集合
     * @return 结果
     */
    public int deleteSysVisualizationProjectTourNodeByIds(Long[] ids);

    /**
     * 删除可视化工程巡游路径信息
     * 
     * @param id 可视化工程巡游路径主键
     * @return 结果
     */
    public int deleteSysVisualizationProjectTourNodeById(Long id);
}
