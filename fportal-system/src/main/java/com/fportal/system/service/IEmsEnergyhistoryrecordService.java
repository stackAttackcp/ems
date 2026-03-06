package com.fportal.system.service;

import java.text.ParseException;
import java.util.List;

import com.fportal.common.core.domain.AjaxResult;
import com.fportal.system.domain.EmsEnergyhistoryrecord;

/**
 * 计量表历史数据补录Service接口
 * 
 * @author chengp
 * @date 2025-07-09
 */
public interface IEmsEnergyhistoryrecordService 
{
    /**
     * 查询计量表历史数据补录
     * 
     * @param id 计量表历史数据补录主键
     * @return 计量表历史数据补录
     */
    public EmsEnergyhistoryrecord selectEmsEnergyhistoryrecordById(Long id);

    /**
     * 查询计量表历史数据补录列表
     * 
     * @param emsEnergyhistoryrecord 计量表历史数据补录
     * @return 计量表历史数据补录集合
     */
    public List<EmsEnergyhistoryrecord> selectEmsEnergyhistoryrecordList(EmsEnergyhistoryrecord emsEnergyhistoryrecord);

    /**
     * 新增计量表历史数据补录
     * 
     * @param emsEnergyhistoryrecord 计量表历史数据补录
     * @return 结果
     */
    public int insertEmsEnergyhistoryrecord(EmsEnergyhistoryrecord emsEnergyhistoryrecord);

    /**
     * 修改计量表历史数据补录
     * 
     * @param emsEnergyhistoryrecord 计量表历史数据补录
     * @return 结果
     */
    public int updateEmsEnergyhistoryrecord(EmsEnergyhistoryrecord emsEnergyhistoryrecord);

    /**
     * 批量删除计量表历史数据补录
     * 
     * @param ids 需要删除的计量表历史数据补录主键集合
     * @return 结果
     */
    public int deleteEmsEnergyhistoryrecordByIds(Long[] ids);

    /**
     * 删除计量表历史数据补录信息
     * 
     * @param id 计量表历史数据补录主键
     * @return 结果
     */
    public int deleteEmsEnergyhistoryrecordById(Long id);

    public AjaxResult buluEmsEnergyhistoryData(EmsEnergyhistoryrecord emsEnergyhistoryrecord) throws ParseException;
}
