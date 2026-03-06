package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsProudctdaydataMapper;
import com.fportal.system.domain.EmsProudctdaydata;
import com.fportal.system.service.IEmsProudctdaydataService;

/**
 * 节点产品日数据Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-06-27
 */
@Service
public class EmsProudctdaydataServiceImpl implements IEmsProudctdaydataService 
{
    @Autowired
    private EmsProudctdaydataMapper emsProudctdaydataMapper;

    /**
     * 查询节点产品日数据
     * 
     * @param id 节点产品日数据主键
     * @return 节点产品日数据
     */
    @Override
    public EmsProudctdaydata selectEmsProudctdaydataById(Long id)
    {
        return emsProudctdaydataMapper.selectEmsProudctdaydataById(id);
    }

    /**
     * 查询节点产品日数据列表
     * 
     * @param emsProudctdaydata 节点产品日数据
     * @return 节点产品日数据
     */
    @Override
    public List<EmsProudctdaydata> selectEmsProudctdaydataList(EmsProudctdaydata emsProudctdaydata)
    {
        return emsProudctdaydataMapper.selectEmsProudctdaydataList(emsProudctdaydata);
    }

    /**
     * 新增节点产品日数据
     * 
     * @param emsProudctdaydata 节点产品日数据
     * @return 结果
     */
    @Override
    public int insertEmsProudctdaydata(EmsProudctdaydata emsProudctdaydata)
    {
        return emsProudctdaydataMapper.insertEmsProudctdaydata(emsProudctdaydata);
    }

    /**
     * 修改节点产品日数据
     * 
     * @param emsProudctdaydata 节点产品日数据
     * @return 结果
     */
    @Override
    public int updateEmsProudctdaydata(EmsProudctdaydata emsProudctdaydata)
    {
        return emsProudctdaydataMapper.updateEmsProudctdaydata(emsProudctdaydata);
    }

    /**
     * 批量删除节点产品日数据
     * 
     * @param ids 需要删除的节点产品日数据主键
     * @return 结果
     */
    @Override
    public int deleteEmsProudctdaydataByIds(Long[] ids)
    {
        return emsProudctdaydataMapper.deleteEmsProudctdaydataByIds(ids);
    }

    /**
     * 删除节点产品日数据信息
     * 
     * @param id 节点产品日数据主键
     * @return 结果
     */
    @Override
    public int deleteEmsProudctdaydataById(Long id)
    {
        return emsProudctdaydataMapper.deleteEmsProudctdaydataById(id);
    }
}
