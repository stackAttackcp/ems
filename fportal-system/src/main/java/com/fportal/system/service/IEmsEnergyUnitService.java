package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsEnergyUnit;

/**
 * 计量单位Service接口
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
public interface IEmsEnergyUnitService 
{
    /**
     * 查询计量单位
     * 
     * @param id 计量单位主键
     * @return 计量单位
     */
    public EmsEnergyUnit selectEmsEnergyUnitById(Long id);

    /**
     * 查询计量单位列表
     * 
     * @param emsEnergyUnit 计量单位
     * @return 计量单位集合
     */
    public List<EmsEnergyUnit> selectEmsEnergyUnitList(EmsEnergyUnit emsEnergyUnit);

    /**
     * 新增计量单位
     * 
     * @param emsEnergyUnit 计量单位
     * @return 结果
     */
    public int insertEmsEnergyUnit(EmsEnergyUnit emsEnergyUnit);

    /**
     * 修改计量单位
     * 
     * @param emsEnergyUnit 计量单位
     * @return 结果
     */
    public int updateEmsEnergyUnit(EmsEnergyUnit emsEnergyUnit);

    /**
     * 批量删除计量单位
     * 
     * @param ids 需要删除的计量单位主键集合
     * @return 结果
     */
    public int deleteEmsEnergyUnitByIds(Long[] ids);

    /**
     * 删除计量单位信息
     * 
     * @param id 计量单位主键
     * @return 结果
     */
    public int deleteEmsEnergyUnitById(Long id);
}
