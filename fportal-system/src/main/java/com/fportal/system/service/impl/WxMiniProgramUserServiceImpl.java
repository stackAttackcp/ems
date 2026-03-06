package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.WxMiniProgramUserMapper;
import com.fportal.system.domain.WxMiniProgramUser;
import com.fportal.system.service.IWxMiniProgramUserService;

/**
 * 小程序用户Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-09-02
 */
@Service
public class WxMiniProgramUserServiceImpl implements IWxMiniProgramUserService 
{
    @Autowired
    private WxMiniProgramUserMapper wxMiniProgramUserMapper;

    /**
     * 查询小程序用户
     * 
     * @param id 小程序用户主键
     * @return 小程序用户
     */
    @Override
    public WxMiniProgramUser selectWxMiniProgramUserById(Long id)
    {
        return wxMiniProgramUserMapper.selectWxMiniProgramUserById(id);
    }

    /**
     * 查询小程序用户列表
     * 
     * @param wxMiniProgramUser 小程序用户
     * @return 小程序用户
     */
    @Override
    public List<WxMiniProgramUser> selectWxMiniProgramUserList(WxMiniProgramUser wxMiniProgramUser)
    {
        return wxMiniProgramUserMapper.selectWxMiniProgramUserList(wxMiniProgramUser);
    }

    /**
     * 新增小程序用户
     * 
     * @param wxMiniProgramUser 小程序用户
     * @return 结果
     */
    @Override
    public int insertWxMiniProgramUser(WxMiniProgramUser wxMiniProgramUser)
    {
        wxMiniProgramUser.setCreateTime(DateUtils.getNowDate());
        return wxMiniProgramUserMapper.insertWxMiniProgramUser(wxMiniProgramUser);
    }

    /**
     * 修改小程序用户
     * 
     * @param wxMiniProgramUser 小程序用户
     * @return 结果
     */
    @Override
    public int updateWxMiniProgramUser(WxMiniProgramUser wxMiniProgramUser)
    {
        wxMiniProgramUser.setUpdateTime(DateUtils.getNowDate());
        return wxMiniProgramUserMapper.updateWxMiniProgramUser(wxMiniProgramUser);
    }

    /**
     * 批量删除小程序用户
     * 
     * @param ids 需要删除的小程序用户主键
     * @return 结果
     */
    @Override
    public int deleteWxMiniProgramUserByIds(Long[] ids)
    {
        return wxMiniProgramUserMapper.deleteWxMiniProgramUserByIds(ids);
    }

    /**
     * 删除小程序用户信息
     * 
     * @param id 小程序用户主键
     * @return 结果
     */
    @Override
    public int deleteWxMiniProgramUserById(Long id)
    {
        return wxMiniProgramUserMapper.deleteWxMiniProgramUserById(id);
    }
}
