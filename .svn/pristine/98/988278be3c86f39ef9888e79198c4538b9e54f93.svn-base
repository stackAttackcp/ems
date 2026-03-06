package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsEnergyquotainfoMapper;
import com.fportal.system.domain.EmsEnergyquotainfo;
import com.fportal.system.service.IEmsEnergyquotainfoService;

/**
 * 能源定额管理Service业务层处理
 * 
 * @author chengp
 * @date 2025-07-29
 */
@Service
public class EmsEnergyquotainfoServiceImpl implements IEmsEnergyquotainfoService 
{
    @Autowired
    private EmsEnergyquotainfoMapper emsEnergyquotainfoMapper;

    /**
     * 查询能源定额管理
     * 
     * @param id 能源定额管理主键
     * @return 能源定额管理
     */
    @Override
    public EmsEnergyquotainfo selectEmsEnergyquotainfoById(Long id)
    {
        return emsEnergyquotainfoMapper.selectEmsEnergyquotainfoById(id);
    }

    /**
     * 查询能源定额管理列表
     * 
     * @param emsEnergyquotainfo 能源定额管理
     * @return 能源定额管理
     */
    @Override
    public List<EmsEnergyquotainfo> selectEmsEnergyquotainfoList(EmsEnergyquotainfo emsEnergyquotainfo)
    {
        return emsEnergyquotainfoMapper.selectEmsEnergyquotainfoList(emsEnergyquotainfo);
    }

    /**
     * 新增能源定额管理
     * 
     * @param emsEnergyquotainfo 能源定额管理
     * @return 结果
     */
    @Override
    public int insertEmsEnergyquotainfo(EmsEnergyquotainfo emsEnergyquotainfo)
    {
        return emsEnergyquotainfoMapper.insertEmsEnergyquotainfo(emsEnergyquotainfo);
    }

    /**
     * 修改能源定额管理
     * 
     * @param emsEnergyquotainfo 能源定额管理
     * @return 结果
     */
    @Override
    public int updateEmsEnergyquotainfo(EmsEnergyquotainfo emsEnergyquotainfo)
    {
        return emsEnergyquotainfoMapper.updateEmsEnergyquotainfo(emsEnergyquotainfo);
    }

    /**
     * 批量删除能源定额管理
     * 
     * @param ids 需要删除的能源定额管理主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyquotainfoByIds(Long[] ids)
    {
        return emsEnergyquotainfoMapper.deleteEmsEnergyquotainfoByIds(ids);
    }

    /**
     * 删除能源定额管理信息
     * 
     * @param id 能源定额管理主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyquotainfoById(Long id)
    {
        return emsEnergyquotainfoMapper.deleteEmsEnergyquotainfoById(id);
    }
}
