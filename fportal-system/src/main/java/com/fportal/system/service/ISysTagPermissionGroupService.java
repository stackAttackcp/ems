package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.SysTagPermissionGroup;

/**
 * 点位权限组Service接口
 * 
 * @author zhouyh
 * @date 2025-07-31
 */
public interface ISysTagPermissionGroupService 
{
    /**
     * 查询点位权限组
     * 
     * @param id 点位权限组主键
     * @return 点位权限组
     */
    public SysTagPermissionGroup selectSysTagPermissionGroupById(Long id);

    /**
     * 查询点位权限组列表
     * 
     * @param sysTagPermissionGroup 点位权限组
     * @return 点位权限组集合
     */
    public List<SysTagPermissionGroup> selectSysTagPermissionGroupList(SysTagPermissionGroup sysTagPermissionGroup);

    /**
     * 新增点位权限组
     * 
     * @param sysTagPermissionGroup 点位权限组
     * @return 结果
     */
    public int insertSysTagPermissionGroup(SysTagPermissionGroup sysTagPermissionGroup);

    /**
     * 修改点位权限组
     * 
     * @param sysTagPermissionGroup 点位权限组
     * @return 结果
     */
    public int updateSysTagPermissionGroup(SysTagPermissionGroup sysTagPermissionGroup);

    /**
     * 批量删除点位权限组
     * 
     * @param ids 需要删除的点位权限组主键集合
     * @return 结果
     */
    public int deleteSysTagPermissionGroupByIds(Long[] ids);

    /**
     * 删除点位权限组信息
     * 
     * @param id 点位权限组主键
     * @return 结果
     */
    public int deleteSysTagPermissionGroupById(Long id);
}
