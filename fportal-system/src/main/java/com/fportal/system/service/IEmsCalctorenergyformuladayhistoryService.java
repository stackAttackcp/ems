package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsCalctorenergyformuladayhistory;

/**
 * 节点用能结构日历史记录Service接口
 * 
 * @author wanjc
 * @date 2025-06-27
 */
public interface IEmsCalctorenergyformuladayhistoryService 
{
    /**
     * 查询节点用能结构日历史记录
     * 
     * @param id 节点用能结构日历史记录主键
     * @return 节点用能结构日历史记录
     */
    public EmsCalctorenergyformuladayhistory selectEmsCalctorenergyformuladayhistoryById(Long id);

    /**
     * 查询节点用能结构日历史记录列表
     * 
     * @param emsCalctorenergyformuladayhistory 节点用能结构日历史记录
     * @return 节点用能结构日历史记录集合
     */
    public List<EmsCalctorenergyformuladayhistory> selectEmsCalctorenergyformuladayhistoryList(EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory);

    /**
     * 新增节点用能结构日历史记录
     * 
     * @param emsCalctorenergyformuladayhistory 节点用能结构日历史记录
     * @return 结果
     */
    public int insertEmsCalctorenergyformuladayhistory(EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory);

    /**
     * 修改节点用能结构日历史记录
     * 
     * @param emsCalctorenergyformuladayhistory 节点用能结构日历史记录
     * @return 结果
     */
    public int updateEmsCalctorenergyformuladayhistory(EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory);

    /**
     * 批量删除节点用能结构日历史记录
     * 
     * @param ids 需要删除的节点用能结构日历史记录主键集合
     * @return 结果
     */
    public int deleteEmsCalctorenergyformuladayhistoryByIds(Long[] ids);

    /**
     * 删除节点用能结构日历史记录信息
     * 
     * @param id 节点用能结构日历史记录主键
     * @return 结果
     */
    public int deleteEmsCalctorenergyformuladayhistoryById(Long id);
}
