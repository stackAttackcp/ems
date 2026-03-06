package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsEnergyUsetype;

/**
 * 能源用途Service接口
 * 
 * @author wanjc
 * @date 2025-06-24
 */
public interface IEmsEnergyUsetypeService 
{
    /**
     * 查询能源用途
     * 
     * @param id 能源用途主键
     * @return 能源用途
     */
    public EmsEnergyUsetype selectEmsEnergyUsetypeById(Long id);

    /**
     * 查询能源用途列表
     * 
     * @param emsEnergyUsetype 能源用途
     * @return 能源用途集合
     */
    public List<EmsEnergyUsetype> selectEmsEnergyUsetypeList(EmsEnergyUsetype emsEnergyUsetype);

    /**
     * 新增能源用途
     * 
     * @param emsEnergyUsetype 能源用途
     * @return 结果
     */
    public int insertEmsEnergyUsetype(EmsEnergyUsetype emsEnergyUsetype);

    /**
     * 修改能源用途
     * 
     * @param emsEnergyUsetype 能源用途
     * @return 结果
     */
    public int updateEmsEnergyUsetype(EmsEnergyUsetype emsEnergyUsetype);

    /**
     * 批量删除能源用途
     * 
     * @param ids 需要删除的能源用途主键集合
     * @return 结果
     */
    public int deleteEmsEnergyUsetypeByIds(Long[] ids);

    /**
     * 删除能源用途信息
     * 
     * @param id 能源用途主键
     * @return 结果
     */
    public int deleteEmsEnergyUsetypeById(Long id);
}
