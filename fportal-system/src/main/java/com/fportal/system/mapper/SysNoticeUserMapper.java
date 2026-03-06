package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.SysNoticeUser;

/**
 * 通知用户Mapper接口
 * 
 * @author zhouyh
 * @date 2025-06-09
 */
public interface SysNoticeUserMapper 
{
    /**
     * 查询通知用户
     * 
     * @param id 通知用户主键
     * @return 通知用户
     */
    public SysNoticeUser selectSysNoticeUserById(Long id);

    /**
     * 查询通知用户列表
     * 
     * @param sysNoticeUser 通知用户
     * @return 通知用户集合
     */
    public List<SysNoticeUser> selectSysNoticeUserList(SysNoticeUser sysNoticeUser);

    /**
     * 新增通知用户
     * 
     * @param sysNoticeUser 通知用户
     * @return 结果
     */
    public int insertSysNoticeUser(SysNoticeUser sysNoticeUser);

    /**
     * 修改通知用户
     * 
     * @param sysNoticeUser 通知用户
     * @return 结果
     */
    public int updateSysNoticeUser(SysNoticeUser sysNoticeUser);

    /**
     * 删除通知用户
     * 
     * @param id 通知用户主键
     * @return 结果
     */
    public int deleteSysNoticeUserById(Long id);

    /**
     * 批量删除通知用户
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysNoticeUserByIds(Long[] ids);
}
