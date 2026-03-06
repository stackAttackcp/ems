package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.WxMiniProgramUser;

/**
 * 小程序用户Mapper接口
 * 
 * @author zhouyh
 * @date 2025-09-02
 */
public interface WxMiniProgramUserMapper 
{
    /**
     * 查询小程序用户
     * 
     * @param id 小程序用户主键
     * @return 小程序用户
     */
    public WxMiniProgramUser selectWxMiniProgramUserById(Long id);

    /**
     * 查询小程序用户列表
     * 
     * @param wxMiniProgramUser 小程序用户
     * @return 小程序用户集合
     */
    public List<WxMiniProgramUser> selectWxMiniProgramUserList(WxMiniProgramUser wxMiniProgramUser);

    /**
     * 新增小程序用户
     * 
     * @param wxMiniProgramUser 小程序用户
     * @return 结果
     */
    public int insertWxMiniProgramUser(WxMiniProgramUser wxMiniProgramUser);

    /**
     * 修改小程序用户
     * 
     * @param wxMiniProgramUser 小程序用户
     * @return 结果
     */
    public int updateWxMiniProgramUser(WxMiniProgramUser wxMiniProgramUser);

    /**
     * 删除小程序用户
     * 
     * @param id 小程序用户主键
     * @return 结果
     */
    public int deleteWxMiniProgramUserById(Long id);

    /**
     * 批量删除小程序用户
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxMiniProgramUserByIds(Long[] ids);
}
