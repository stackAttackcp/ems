package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsEnergydunitusingalarmMapper;
import com.fportal.system.domain.EmsEnergydunitusingalarm;
import com.fportal.system.service.IEmsEnergydunitusingalarmService;

/**
 * 能耗指标日报警记录Service业务层处理
 * 
 * @author chengp
 * @date 2025-07-30
 */
@Service
public class EmsEnergydunitusingalarmServiceImpl implements IEmsEnergydunitusingalarmService 
{
    @Autowired
    private EmsEnergydunitusingalarmMapper emsEnergydunitusingalarmMapper;

    /**
     * 查询能耗指标日报警记录
     * 
     * @param id 能耗指标日报警记录主键
     * @return 能耗指标日报警记录
     */
    @Override
    public EmsEnergydunitusingalarm selectEmsEnergydunitusingalarmById(Long id)
    {
        return emsEnergydunitusingalarmMapper.selectEmsEnergydunitusingalarmById(id);
    }

    /**
     * 查询能耗指标日报警记录列表
     * 
     * @param emsEnergydunitusingalarm 能耗指标日报警记录
     * @return 能耗指标日报警记录
     */
    @Override
    public List<EmsEnergydunitusingalarm> selectEmsEnergydunitusingalarmList(EmsEnergydunitusingalarm emsEnergydunitusingalarm)
    {
        return emsEnergydunitusingalarmMapper.selectEmsEnergydunitusingalarmList(emsEnergydunitusingalarm);
    }

    /**
     * 新增能耗指标日报警记录
     * 
     * @param emsEnergydunitusingalarm 能耗指标日报警记录
     * @return 结果
     */
    @Override
    public int insertEmsEnergydunitusingalarm(EmsEnergydunitusingalarm emsEnergydunitusingalarm)
    {
        return emsEnergydunitusingalarmMapper.insertEmsEnergydunitusingalarm(emsEnergydunitusingalarm);
    }

    /**
     * 修改能耗指标日报警记录
     * 
     * @param emsEnergydunitusingalarm 能耗指标日报警记录
     * @return 结果
     */
    @Override
    public int updateEmsEnergydunitusingalarm(EmsEnergydunitusingalarm emsEnergydunitusingalarm)
    {
        return emsEnergydunitusingalarmMapper.updateEmsEnergydunitusingalarm(emsEnergydunitusingalarm);
    }

    /**
     * 批量删除能耗指标日报警记录
     * 
     * @param ids 需要删除的能耗指标日报警记录主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergydunitusingalarmByIds(Long[] ids)
    {
        return emsEnergydunitusingalarmMapper.deleteEmsEnergydunitusingalarmByIds(ids);
    }

    /**
     * 删除能耗指标日报警记录信息
     * 
     * @param id 能耗指标日报警记录主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergydunitusingalarmById(Long id)
    {
        return emsEnergydunitusingalarmMapper.deleteEmsEnergydunitusingalarmById(id);
    }
}
