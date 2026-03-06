package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsEnergy;

/**
 * 能源信息Mapper接口
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
public interface EmsEnergyMapper 
{
    /**
     * 查询能源信息
     * 
     * @param id 能源信息主键
     * @return 能源信息
     */
    public EmsEnergy selectEmsEnergyById(Long id);

    /**
     * 查询能源信息列表
     * 
     * @param emsEnergy 能源信息
     * @return 能源信息集合
     */
    public List<EmsEnergy> selectEmsEnergyList(EmsEnergy emsEnergy);

    /**
     * 新增能源信息
     * 
     * @param emsEnergy 能源信息
     * @return 结果
     */
    public int insertEmsEnergy(EmsEnergy emsEnergy);

    /**
     * 修改能源信息
     * 
     * @param emsEnergy 能源信息
     * @return 结果
     */
    public int updateEmsEnergy(EmsEnergy emsEnergy);

    /**
     * 删除能源信息
     * 
     * @param id 能源信息主键
     * @return 结果
     */
    public int deleteEmsEnergyById(Long id);

    /**
     * 批量删除能源信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsEnergyByIds(Long[] ids);
}
