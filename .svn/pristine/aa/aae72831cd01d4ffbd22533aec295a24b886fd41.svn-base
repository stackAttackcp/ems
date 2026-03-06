package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysTagGroupUserMapper;
import com.fportal.system.domain.SysTagGroupUser;
import com.fportal.system.service.ISysTagGroupUserService;

/**
 * 权限组用户关联Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-31
 */
@Service
public class SysTagGroupUserServiceImpl implements ISysTagGroupUserService 
{
    @Autowired
    private SysTagGroupUserMapper sysTagGroupUserMapper;

    /**
     * 查询权限组用户关联
     * 
     * @param id 权限组用户关联主键
     * @return 权限组用户关联
     */
    @Override
    public SysTagGroupUser selectSysTagGroupUserById(Long id)
    {
        return sysTagGroupUserMapper.selectSysTagGroupUserById(id);
    }

    /**
     * 查询权限组用户关联列表
     * 
     * @param sysTagGroupUser 权限组用户关联
     * @return 权限组用户关联
     */
    @Override
    public List<SysTagGroupUser> selectSysTagGroupUserList(SysTagGroupUser sysTagGroupUser)
    {
        return sysTagGroupUserMapper.selectSysTagGroupUserList(sysTagGroupUser);
    }

    /**
     * 新增权限组用户关联
     * 
     * @param sysTagGroupUser 权限组用户关联
     * @return 结果
     */
    @Override
    public int insertSysTagGroupUser(SysTagGroupUser sysTagGroupUser)
    {
        sysTagGroupUser.setCreateTime(DateUtils.getNowDate());
        return sysTagGroupUserMapper.insertSysTagGroupUser(sysTagGroupUser);
    }

    /**
     * 修改权限组用户关联
     * 
     * @param sysTagGroupUser 权限组用户关联
     * @return 结果
     */
    @Override
    public int updateSysTagGroupUser(SysTagGroupUser sysTagGroupUser)
    {
        sysTagGroupUser.setUpdateTime(DateUtils.getNowDate());
        return sysTagGroupUserMapper.updateSysTagGroupUser(sysTagGroupUser);
    }

    /**
     * 批量删除权限组用户关联
     * 
     * @param ids 需要删除的权限组用户关联主键
     * @return 结果
     */
    @Override
    public int deleteSysTagGroupUserByIds(Long[] ids)
    {
        return sysTagGroupUserMapper.deleteSysTagGroupUserByIds(ids);
    }

    /**
     * 删除权限组用户关联信息
     * 
     * @param id 权限组用户关联主键
     * @return 结果
     */
    @Override
    public int deleteSysTagGroupUserById(Long id)
    {
        return sysTagGroupUserMapper.deleteSysTagGroupUserById(id);
    }

    /*
     * @Author  zhouyh
     * @Description 批量增加组用户关联
     * @Date 9:17 2025/8/1
     * @Param [listAdd]
     * @return int
     **/
    @Override
    public int insertSysTagGroupUserBatch(List<SysTagGroupUser> listAdd) {
        return sysTagGroupUserMapper.insertSysTagGroupUserBatch(listAdd);
    }
}
