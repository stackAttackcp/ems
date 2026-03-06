package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.WxMiniProgram;

/**
 * 小程序信息Service接口
 * 
 * @author zhouyh
 * @date 2025-09-03
 */
public interface IWxMiniProgramService 
{
    /**
     * 查询小程序信息
     * 
     * @param id 小程序信息主键
     * @return 小程序信息
     */
    public WxMiniProgram selectWxMiniProgramById(Long id);

    /**
     * 查询小程序信息列表
     * 
     * @param wxMiniProgram 小程序信息
     * @return 小程序信息集合
     */
    public List<WxMiniProgram> selectWxMiniProgramList(WxMiniProgram wxMiniProgram);

    /**
     * 新增小程序信息
     * 
     * @param wxMiniProgram 小程序信息
     * @return 结果
     */
    public int insertWxMiniProgram(WxMiniProgram wxMiniProgram);

    /**
     * 修改小程序信息
     * 
     * @param wxMiniProgram 小程序信息
     * @return 结果
     */
    public int updateWxMiniProgram(WxMiniProgram wxMiniProgram);

    /**
     * 批量删除小程序信息
     * 
     * @param ids 需要删除的小程序信息主键集合
     * @return 结果
     */
    public int deleteWxMiniProgramByIds(Long[] ids);

    /**
     * 删除小程序信息信息
     * 
     * @param id 小程序信息主键
     * @return 结果
     */
    public int deleteWxMiniProgramById(Long id);
}
