package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysTagGroupMapMapper;
import com.fportal.system.domain.SysTagGroupMap;
import com.fportal.system.service.ISysTagGroupMapService;

/**
 * 权限组点位关联Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-31
 */
@Service
public class SysTagGroupMapServiceImpl implements ISysTagGroupMapService 
{
    @Autowired
    private SysTagGroupMapMapper sysTagGroupMapMapper;

    /**
     * 查询权限组点位关联
     * 
     * @param id 权限组点位关联主键
     * @return 权限组点位关联
     */
    @Override
    public SysTagGroupMap selectSysTagGroupMapById(Long id)
    {
        return sysTagGroupMapMapper.selectSysTagGroupMapById(id);
    }

    /**
     * 查询权限组点位关联列表
     * 
     * @param sysTagGroupMap 权限组点位关联
     * @return 权限组点位关联
     */
    @Override
    public List<SysTagGroupMap> selectSysTagGroupMapList(SysTagGroupMap sysTagGroupMap)
    {
        return sysTagGroupMapMapper.selectSysTagGroupMapList(sysTagGroupMap);
    }

    /**
     * 新增权限组点位关联
     * 
     * @param sysTagGroupMap 权限组点位关联
     * @return 结果
     */
    @Override
    public int insertSysTagGroupMap(SysTagGroupMap sysTagGroupMap)
    {
        sysTagGroupMap.setCreateTime(DateUtils.getNowDate());
        return sysTagGroupMapMapper.insertSysTagGroupMap(sysTagGroupMap);
    }

    @Override
    public int insertSysTagGroupMapBatch(List<SysTagGroupMap> sysTagGroupMap) {
        return sysTagGroupMapMapper.insertSysTagGroupMapBatch(sysTagGroupMap);
    }

    /**
     * 修改权限组点位关联
     * 
     * @param sysTagGroupMap 权限组点位关联
     * @return 结果
     */
    @Override
    public int updateSysTagGroupMap(SysTagGroupMap sysTagGroupMap)
    {
        sysTagGroupMap.setUpdateTime(DateUtils.getNowDate());
        return sysTagGroupMapMapper.updateSysTagGroupMap(sysTagGroupMap);
    }

    /**
     * 批量删除权限组点位关联
     * 
     * @param ids 需要删除的权限组点位关联主键
     * @return 结果
     */
    @Override
    public int deleteSysTagGroupMapByIds(Long[] ids)
    {
        return sysTagGroupMapMapper.deleteSysTagGroupMapByIds(ids);
    }

    /**
     * 删除权限组点位关联信息
     * 
     * @param id 权限组点位关联主键
     * @return 结果
     */
    @Override
    public int deleteSysTagGroupMapById(Long id)
    {
        return sysTagGroupMapMapper.deleteSysTagGroupMapById(id);
    }
}
