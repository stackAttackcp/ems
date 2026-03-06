package com.fportal.system.service.impl;

import java.util.List;

import com.fportal.system.domain.EmsFormulamapsdayhistory;
import com.fportal.system.mapper.EmsFormulamapsdayhistoryMapper;
import com.fportal.system.service.IEmsFormulamapsdayhistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 节点计量日历史公式配置Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-03
 */
@Service
public class EmsFormulamapsdayhistoryServiceImpl implements IEmsFormulamapsdayhistoryService
{
    @Autowired
    private EmsFormulamapsdayhistoryMapper emsFormulamapsdayhistoryMapper;

    /**
     * 查询节点计量日历史公式配置
     * 
     * @param id 节点计量日历史公式配置主键
     * @return 节点计量日历史公式配置
     */
    @Override
    public EmsFormulamapsdayhistory selectEmsFormulamapsdayhistoryById(Long id)
    {
        return emsFormulamapsdayhistoryMapper.selectEmsFormulamapsdayhistoryById(id);
    }

    /**
     * 查询节点计量日历史公式配置列表
     * 
     * @param emsFormulamapsdayhistory 节点计量日历史公式配置
     * @return 节点计量日历史公式配置
     */
    @Override
    public List<EmsFormulamapsdayhistory> selectEmsFormulamapsdayhistoryList(EmsFormulamapsdayhistory emsFormulamapsdayhistory)
    {
        return emsFormulamapsdayhistoryMapper.selectEmsFormulamapsdayhistoryList(emsFormulamapsdayhistory);
    }

    /**
     * 新增节点计量日历史公式配置
     * 
     * @param emsFormulamapsdayhistory 节点计量日历史公式配置
     * @return 结果
     */
    @Override
    public int insertEmsFormulamapsdayhistory(EmsFormulamapsdayhistory emsFormulamapsdayhistory)
    {
        return emsFormulamapsdayhistoryMapper.insertEmsFormulamapsdayhistory(emsFormulamapsdayhistory);
    }

    /**
     * 修改节点计量日历史公式配置
     * 
     * @param emsFormulamapsdayhistory 节点计量日历史公式配置
     * @return 结果
     */
    @Override
    public int updateEmsFormulamapsdayhistory(EmsFormulamapsdayhistory emsFormulamapsdayhistory)
    {
        return emsFormulamapsdayhistoryMapper.updateEmsFormulamapsdayhistory(emsFormulamapsdayhistory);
    }

    /**
     * 批量删除节点计量日历史公式配置
     * 
     * @param ids 需要删除的节点计量日历史公式配置主键
     * @return 结果
     */
    @Override
    public int deleteEmsFormulamapsdayhistoryByIds(Long[] ids)
    {
        return emsFormulamapsdayhistoryMapper.deleteEmsFormulamapsdayhistoryByIds(ids);
    }

    /**
     * 删除节点计量日历史公式配置信息
     * 
     * @param id 节点计量日历史公式配置主键
     * @return 结果
     */
    @Override
    public int deleteEmsFormulamapsdayhistoryById(Long id)
    {
        return emsFormulamapsdayhistoryMapper.deleteEmsFormulamapsdayhistoryById(id);
    }
}
