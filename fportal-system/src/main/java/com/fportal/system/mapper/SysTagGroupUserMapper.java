package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.SysTagGroupUser;

/**
 * 权限组用户关联Mapper接口
 * 
 * @author zhouyh
 * @date 2025-07-31
 */
public interface SysTagGroupUserMapper 
{
    /**
     * 查询权限组用户关联
     * 
     * @param id 权限组用户关联主键
     * @return 权限组用户关联
     */
    public SysTagGroupUser selectSysTagGroupUserById(Long id);

    /**
     * 查询权限组用户关联列表
     * 
     * @param sysTagGroupUser 权限组用户关联
     * @return 权限组用户关联集合
     */
    public List<SysTagGroupUser> selectSysTagGroupUserList(SysTagGroupUser sysTagGroupUser);

    /**
     * 新增权限组用户关联
     * 
     * @param sysTagGroupUser 权限组用户关联
     * @return 结果
     */
    public int insertSysTagGroupUser(SysTagGroupUser sysTagGroupUser);

    /**
     * 修改权限组用户关联
     * 
     * @param sysTagGroupUser 权限组用户关联
     * @return 结果
     */
    public int updateSysTagGroupUser(SysTagGroupUser sysTagGroupUser);

    /**
     * 删除权限组用户关联
     * 
     * @param id 权限组用户关联主键
     * @return 结果
     */
    public int deleteSysTagGroupUserById(Long id);

    /**
     * 批量删除权限组用户关联
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysTagGroupUserByIds(Long[] ids);

    public int insertSysTagGroupUserBatch(List<SysTagGroupUser> listAdd);
}
