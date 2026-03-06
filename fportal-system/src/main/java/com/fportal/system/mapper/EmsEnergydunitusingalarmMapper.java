package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsEnergydunitusingalarm;

/**
 * 能耗指标日报警记录Mapper接口
 * 
 * @author chengp
 * @date 2025-07-30
 */
public interface EmsEnergydunitusingalarmMapper 
{
    /**
     * 查询能耗指标日报警记录
     * 
     * @param id 能耗指标日报警记录主键
     * @return 能耗指标日报警记录
     */
    public EmsEnergydunitusingalarm selectEmsEnergydunitusingalarmById(Long id);

    /**
     * 查询能耗指标日报警记录列表
     * 
     * @param emsEnergydunitusingalarm 能耗指标日报警记录
     * @return 能耗指标日报警记录集合
     */
    public List<EmsEnergydunitusingalarm> selectEmsEnergydunitusingalarmList(EmsEnergydunitusingalarm emsEnergydunitusingalarm);

    /**
     * 新增能耗指标日报警记录
     * 
     * @param emsEnergydunitusingalarm 能耗指标日报警记录
     * @return 结果
     */
    public int insertEmsEnergydunitusingalarm(EmsEnergydunitusingalarm emsEnergydunitusingalarm);

    /**
     * 修改能耗指标日报警记录
     * 
     * @param emsEnergydunitusingalarm 能耗指标日报警记录
     * @return 结果
     */
    public int updateEmsEnergydunitusingalarm(EmsEnergydunitusingalarm emsEnergydunitusingalarm);

    /**
     * 删除能耗指标日报警记录
     * 
     * @param id 能耗指标日报警记录主键
     * @return 结果
     */
    public int deleteEmsEnergydunitusingalarmById(Long id);

    /**
     * 批量删除能耗指标日报警记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsEnergydunitusingalarmByIds(Long[] ids);
}
