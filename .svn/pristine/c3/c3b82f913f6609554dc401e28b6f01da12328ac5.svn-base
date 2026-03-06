package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.WxMiniProgramMapper;
import com.fportal.system.domain.WxMiniProgram;
import com.fportal.system.service.IWxMiniProgramService;

/**
 * 小程序信息Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-09-03
 */
@Service
public class WxMiniProgramServiceImpl implements IWxMiniProgramService 
{
    @Autowired
    private WxMiniProgramMapper wxMiniProgramMapper;

    /**
     * 查询小程序信息
     * 
     * @param id 小程序信息主键
     * @return 小程序信息
     */
    @Override
    public WxMiniProgram selectWxMiniProgramById(Long id)
    {
        return wxMiniProgramMapper.selectWxMiniProgramById(id);
    }

    /**
     * 查询小程序信息列表
     * 
     * @param wxMiniProgram 小程序信息
     * @return 小程序信息
     */
    @Override
    public List<WxMiniProgram> selectWxMiniProgramList(WxMiniProgram wxMiniProgram)
    {
        return wxMiniProgramMapper.selectWxMiniProgramList(wxMiniProgram);
    }

    /**
     * 新增小程序信息
     * 
     * @param wxMiniProgram 小程序信息
     * @return 结果
     */
    @Override
    public int insertWxMiniProgram(WxMiniProgram wxMiniProgram)
    {
        wxMiniProgram.setCreateTime(DateUtils.getNowDate());
        return wxMiniProgramMapper.insertWxMiniProgram(wxMiniProgram);
    }

    /**
     * 修改小程序信息
     * 
     * @param wxMiniProgram 小程序信息
     * @return 结果
     */
    @Override
    public int updateWxMiniProgram(WxMiniProgram wxMiniProgram)
    {
        wxMiniProgram.setUpdateTime(DateUtils.getNowDate());
        return wxMiniProgramMapper.updateWxMiniProgram(wxMiniProgram);
    }

    /**
     * 批量删除小程序信息
     * 
     * @param ids 需要删除的小程序信息主键
     * @return 结果
     */
    @Override
    public int deleteWxMiniProgramByIds(Long[] ids)
    {
        return wxMiniProgramMapper.deleteWxMiniProgramByIds(ids);
    }

    /**
     * 删除小程序信息信息
     * 
     * @param id 小程序信息主键
     * @return 结果
     */
    @Override
    public int deleteWxMiniProgramById(Long id)
    {
        return wxMiniProgramMapper.deleteWxMiniProgramById(id);
    }
}
