package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysTagPermissionGroupMapper;
import com.fportal.system.domain.SysTagPermissionGroup;
import com.fportal.system.service.ISysTagPermissionGroupService;

/**
 * 点位权限组Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-31
 */
@Service
public class SysTagPermissionGroupServiceImpl implements ISysTagPermissionGroupService 
{
    @Autowired
    private SysTagPermissionGroupMapper sysTagPermissionGroupMapper;

    /**
     * 查询点位权限组
     * 
     * @param id 点位权限组主键
     * @return 点位权限组
     */
    @Override
    public SysTagPermissionGroup selectSysTagPermissionGroupById(Long id)
    {
        return sysTagPermissionGroupMapper.selectSysTagPermissionGroupById(id);
    }

    /**
     * 查询点位权限组列表
     * 
     * @param sysTagPermissionGroup 点位权限组
     * @return 点位权限组
     */
    @Override
    public List<SysTagPermissionGroup> selectSysTagPermissionGroupList(SysTagPermissionGroup sysTagPermissionGroup)
    {
        return sysTagPermissionGroupMapper.selectSysTagPermissionGroupList(sysTagPermissionGroup);
    }

    /**
     * 新增点位权限组
     * 
     * @param sysTagPermissionGroup 点位权限组
     * @return 结果
     */
    @Override
    public int insertSysTagPermissionGroup(SysTagPermissionGroup sysTagPermissionGroup)
    {
        sysTagPermissionGroup.setCreateTime(DateUtils.getNowDate());
        return sysTagPermissionGroupMapper.insertSysTagPermissionGroup(sysTagPermissionGroup);
    }

    /**
     * 修改点位权限组
     * 
     * @param sysTagPermissionGroup 点位权限组
     * @return 结果
     */
    @Override
    public int updateSysTagPermissionGroup(SysTagPermissionGroup sysTagPermissionGroup)
    {
        sysTagPermissionGroup.setUpdateTime(DateUtils.getNowDate());
        return sysTagPermissionGroupMapper.updateSysTagPermissionGroup(sysTagPermissionGroup);
    }

    /**
     * 批量删除点位权限组
     * 
     * @param ids 需要删除的点位权限组主键
     * @return 结果
     */
    @Override
    public int deleteSysTagPermissionGroupByIds(Long[] ids)
    {
        return sysTagPermissionGroupMapper.deleteSysTagPermissionGroupByIds(ids);
    }

    /**
     * 删除点位权限组信息
     * 
     * @param id 点位权限组主键
     * @return 结果
     */
    @Override
    public int deleteSysTagPermissionGroupById(Long id)
    {
        return sysTagPermissionGroupMapper.deleteSysTagPermissionGroupById(id);
    }
}
