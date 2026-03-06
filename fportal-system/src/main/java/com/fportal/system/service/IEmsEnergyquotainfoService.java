package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsEnergyquotainfo;

/**
 * 能源定额管理Service接口
 * 
 * @author chengp
 * @date 2025-07-29
 */
public interface IEmsEnergyquotainfoService 
{
    /**
     * 查询能源定额管理
     * 
     * @param id 能源定额管理主键
     * @return 能源定额管理
     */
    public EmsEnergyquotainfo selectEmsEnergyquotainfoById(Long id);

    /**
     * 查询能源定额管理列表
     * 
     * @param emsEnergyquotainfo 能源定额管理
     * @return 能源定额管理集合
     */
    public List<EmsEnergyquotainfo> selectEmsEnergyquotainfoList(EmsEnergyquotainfo emsEnergyquotainfo);

    /**
     * 新增能源定额管理
     * 
     * @param emsEnergyquotainfo 能源定额管理
     * @return 结果
     */
    public int insertEmsEnergyquotainfo(EmsEnergyquotainfo emsEnergyquotainfo);

    /**
     * 修改能源定额管理
     * 
     * @param emsEnergyquotainfo 能源定额管理
     * @return 结果
     */
    public int updateEmsEnergyquotainfo(EmsEnergyquotainfo emsEnergyquotainfo);

    /**
     * 批量删除能源定额管理
     * 
     * @param ids 需要删除的能源定额管理主键集合
     * @return 结果
     */
    public int deleteEmsEnergyquotainfoByIds(Long[] ids);

    /**
     * 删除能源定额管理信息
     * 
     * @param id 能源定额管理主键
     * @return 结果
     */
    public int deleteEmsEnergyquotainfoById(Long id);
}
