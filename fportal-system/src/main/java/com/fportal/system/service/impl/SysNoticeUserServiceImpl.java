package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysNoticeUserMapper;
import com.fportal.system.domain.SysNoticeUser;
import com.fportal.system.service.ISysNoticeUserService;

/**
 * 通知用户Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-06-09
 */
@Service
public class SysNoticeUserServiceImpl implements ISysNoticeUserService 
{
    @Autowired
    private SysNoticeUserMapper sysNoticeUserMapper;

    /**
     * 查询通知用户
     * 
     * @param id 通知用户主键
     * @return 通知用户
     */
    @Override
    public SysNoticeUser selectSysNoticeUserById(Long id)
    {
        return sysNoticeUserMapper.selectSysNoticeUserById(id);
    }

    /**
     * 查询通知用户列表
     * 
     * @param sysNoticeUser 通知用户
     * @return 通知用户
     */
    @Override
    public List<SysNoticeUser> selectSysNoticeUserList(SysNoticeUser sysNoticeUser)
    {
        return sysNoticeUserMapper.selectSysNoticeUserList(sysNoticeUser);
    }

    /**
     * 新增通知用户
     * 
     * @param sysNoticeUser 通知用户
     * @return 结果
     */
    @Override
    public int insertSysNoticeUser(SysNoticeUser sysNoticeUser)
    {
        sysNoticeUser.setCreateTime(DateUtils.getNowDate());
        return sysNoticeUserMapper.insertSysNoticeUser(sysNoticeUser);
    }

    /**
     * 修改通知用户
     * 
     * @param sysNoticeUser 通知用户
     * @return 结果
     */
    @Override
    public int updateSysNoticeUser(SysNoticeUser sysNoticeUser)
    {
        sysNoticeUser.setUpdateTime(DateUtils.getNowDate());
        return sysNoticeUserMapper.updateSysNoticeUser(sysNoticeUser);
    }

    /**
     * 批量删除通知用户
     * 
     * @param ids 需要删除的通知用户主键
     * @return 结果
     */
    @Override
    public int deleteSysNoticeUserByIds(Long[] ids)
    {
        return sysNoticeUserMapper.deleteSysNoticeUserByIds(ids);
    }

    /**
     * 删除通知用户信息
     * 
     * @param id 通知用户主键
     * @return 结果
     */
    @Override
    public int deleteSysNoticeUserById(Long id)
    {
        return sysNoticeUserMapper.deleteSysNoticeUserById(id);
    }
}
