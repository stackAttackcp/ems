package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsCalctorenergyformuladayhistoryMapper;
import com.fportal.system.domain.EmsCalctorenergyformuladayhistory;
import com.fportal.system.service.IEmsCalctorenergyformuladayhistoryService;

/**
 * 节点用能结构日历史记录Service业务层处理
 * 
 * @author wanjc
 * @date 2025-06-27
 */
@Service
public class EmsCalctorenergyformuladayhistoryServiceImpl implements IEmsCalctorenergyformuladayhistoryService 
{
    @Autowired
    private EmsCalctorenergyformuladayhistoryMapper emsCalctorenergyformuladayhistoryMapper;

    /**
     * 查询节点用能结构日历史记录
     * 
     * @param id 节点用能结构日历史记录主键
     * @return 节点用能结构日历史记录
     */
    @Override
    public EmsCalctorenergyformuladayhistory selectEmsCalctorenergyformuladayhistoryById(Long id)
    {
        return emsCalctorenergyformuladayhistoryMapper.selectEmsCalctorenergyformuladayhistoryById(id);
    }

    /**
     * 查询节点用能结构日历史记录列表
     * 
     * @param emsCalctorenergyformuladayhistory 节点用能结构日历史记录
     * @return 节点用能结构日历史记录
     */
    @Override
    public List<EmsCalctorenergyformuladayhistory> selectEmsCalctorenergyformuladayhistoryList(EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory)
    {
        return emsCalctorenergyformuladayhistoryMapper.selectEmsCalctorenergyformuladayhistoryList(emsCalctorenergyformuladayhistory);
    }

    /**
     * 新增节点用能结构日历史记录
     * 
     * @param emsCalctorenergyformuladayhistory 节点用能结构日历史记录
     * @return 结果
     */
    @Override
    public int insertEmsCalctorenergyformuladayhistory(EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory)
    {
        return emsCalctorenergyformuladayhistoryMapper.insertEmsCalctorenergyformuladayhistory(emsCalctorenergyformuladayhistory);
    }

    /**
     * 修改节点用能结构日历史记录
     * 
     * @param emsCalctorenergyformuladayhistory 节点用能结构日历史记录
     * @return 结果
     */
    @Override
    public int updateEmsCalctorenergyformuladayhistory(EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory)
    {
        return emsCalctorenergyformuladayhistoryMapper.updateEmsCalctorenergyformuladayhistory(emsCalctorenergyformuladayhistory);
    }

    /**
     * 批量删除节点用能结构日历史记录
     * 
     * @param ids 需要删除的节点用能结构日历史记录主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergyformuladayhistoryByIds(Long[] ids)
    {
        return emsCalctorenergyformuladayhistoryMapper.deleteEmsCalctorenergyformuladayhistoryByIds(ids);
    }

    /**
     * 删除节点用能结构日历史记录信息
     * 
     * @param id 节点用能结构日历史记录主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergyformuladayhistoryById(Long id)
    {
        return emsCalctorenergyformuladayhistoryMapper.deleteEmsCalctorenergyformuladayhistoryById(id);
    }
}
