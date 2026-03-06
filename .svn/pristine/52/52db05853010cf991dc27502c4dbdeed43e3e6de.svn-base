package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsCalctorenergymetermapsMapper;
import com.fportal.system.domain.EmsCalctorenergymetermaps;
import com.fportal.system.service.IEmsCalctorenergymetermapsService;

/**
 * 节点计量公式配置Service业务层处理
 * 
 * @author wanjc
 * @date 2025-06-30
 */
@Service
public class EmsCalctorenergymetermapsServiceImpl implements IEmsCalctorenergymetermapsService 
{
    @Autowired
    private EmsCalctorenergymetermapsMapper emsCalctorenergymetermapsMapper;

    /**
     * 查询节点计量公式配置
     * 
     * @param id 节点计量公式配置主键
     * @return 节点计量公式配置
     */
    @Override
    public EmsCalctorenergymetermaps selectEmsCalctorenergymetermapsById(Long id)
    {
        return emsCalctorenergymetermapsMapper.selectEmsCalctorenergymetermapsById(id);
    }

    /**
     * 查询节点计量公式配置列表
     * 
     * @param emsCalctorenergymetermaps 节点计量公式配置
     * @return 节点计量公式配置
     */
    @Override
    public List<EmsCalctorenergymetermaps> selectEmsCalctorenergymetermapsList(EmsCalctorenergymetermaps emsCalctorenergymetermaps)
    {
        return emsCalctorenergymetermapsMapper.selectEmsCalctorenergymetermapsList(emsCalctorenergymetermaps);
    }

    /**
     * 新增节点计量公式配置
     * 
     * @param emsCalctorenergymetermaps 节点计量公式配置
     * @return 结果
     */
    @Override
    public int insertEmsCalctorenergymetermaps(EmsCalctorenergymetermaps emsCalctorenergymetermaps)
    {
        return emsCalctorenergymetermapsMapper.insertEmsCalctorenergymetermaps(emsCalctorenergymetermaps);
    }

    /**
     * 修改节点计量公式配置
     * 
     * @param emsCalctorenergymetermaps 节点计量公式配置
     * @return 结果
     */
    @Override
    public int updateEmsCalctorenergymetermaps(EmsCalctorenergymetermaps emsCalctorenergymetermaps)
    {
        return emsCalctorenergymetermapsMapper.updateEmsCalctorenergymetermaps(emsCalctorenergymetermaps);
    }

    /**
     * 批量删除节点计量公式配置
     * 
     * @param ids 需要删除的节点计量公式配置主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergymetermapsByIds(Long[] ids)
    {
        return emsCalctorenergymetermapsMapper.deleteEmsCalctorenergymetermapsByIds(ids);
    }

    /**
     * 删除节点计量公式配置信息
     * 
     * @param id 节点计量公式配置主键
     * @return 结果
     */
    @Override
    public int deleteEmsCalctorenergymetermapsById(Long id)
    {
        return emsCalctorenergymetermapsMapper.deleteEmsCalctorenergymetermapsById(id);
    }
}
