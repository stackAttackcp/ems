package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsNodeparamsMapper;
import com.fportal.system.domain.EmsNodeparams;
import com.fportal.system.service.IEmsNodeparamsService;

/**
 * 节点参数Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-30
 */
@Service
public class EmsNodeparamsServiceImpl implements IEmsNodeparamsService 
{
    @Autowired
    private EmsNodeparamsMapper emsNodeparamsMapper;

    /**
     * 查询节点参数
     * 
     * @param id 节点参数主键
     * @return 节点参数
     */
    @Override
    public EmsNodeparams selectEmsNodeparamsById(Long id)
    {
        return emsNodeparamsMapper.selectEmsNodeparamsById(id);
    }

    /**
     * 查询节点参数列表
     * 
     * @param emsNodeparams 节点参数
     * @return 节点参数
     */
    @Override
    public List<EmsNodeparams> selectEmsNodeparamsList(EmsNodeparams emsNodeparams)
    {
        return emsNodeparamsMapper.selectEmsNodeparamsList(emsNodeparams);
    }

    /**
     * 新增节点参数
     * 
     * @param emsNodeparams 节点参数
     * @return 结果
     */
    @Override
    public int insertEmsNodeparams(EmsNodeparams emsNodeparams)
    {
        emsNodeparams.setCreateTime(DateUtils.getNowDate());
        return emsNodeparamsMapper.insertEmsNodeparams(emsNodeparams);
    }

    /**
     * 修改节点参数
     * 
     * @param emsNodeparams 节点参数
     * @return 结果
     */
    @Override
    public int updateEmsNodeparams(EmsNodeparams emsNodeparams)
    {
        emsNodeparams.setUpdateTime(DateUtils.getNowDate());
        return emsNodeparamsMapper.updateEmsNodeparams(emsNodeparams);
    }

    /**
     * 批量删除节点参数
     * 
     * @param ids 需要删除的节点参数主键
     * @return 结果
     */
    @Override
    public int deleteEmsNodeparamsByIds(Long[] ids)
    {
        return emsNodeparamsMapper.deleteEmsNodeparamsByIds(ids);
    }

    /**
     * 删除节点参数信息
     * 
     * @param id 节点参数主键
     * @return 结果
     */
    @Override
    public int deleteEmsNodeparamsById(Long id)
    {
        return emsNodeparamsMapper.deleteEmsNodeparamsById(id);
    }
}
