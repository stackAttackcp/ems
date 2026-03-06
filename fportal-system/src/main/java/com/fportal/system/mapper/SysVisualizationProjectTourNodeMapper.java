package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.SysVisualizationProjectTourNode;

/**
 * 可视化工程巡游路径Mapper接口
 * 
 * @author zhouyh
 * @date 2025-09-22
 */
public interface SysVisualizationProjectTourNodeMapper 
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
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径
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
     * 修改可视化工程巡游路径[排序]
     *
     * @param sysVisualizationProjectTourNode 可视化工程巡游路径
     * @return 结果
     */
    public int updateSysVisualizationProjectTourNodeOrderNo(SysVisualizationProjectTourNode sysVisualizationProjectTourNode);
    /**
     * 删除可视化工程巡游路径
     * 
     * @param id 可视化工程巡游路径主键
     * @return 结果
     */
    public int deleteSysVisualizationProjectTourNodeById(Long id);

    /**
     * 批量删除可视化工程巡游路径
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysVisualizationProjectTourNodeByIds(Long[] ids);
}
