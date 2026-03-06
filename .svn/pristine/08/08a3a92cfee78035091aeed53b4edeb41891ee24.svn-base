package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysBaseInfoMapper;
import com.fportal.system.domain.SysBaseInfo;
import com.fportal.system.service.ISysBaseInfoService;

/**
 * 系统基础信息Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-28
 */
@Service
public class SysBaseInfoServiceImpl implements ISysBaseInfoService 
{
    @Autowired
    private SysBaseInfoMapper sysBaseInfoMapper;

    /**
     * 查询系统基础信息
     * 
     * @param id 系统基础信息主键
     * @return 系统基础信息
     */
    @Override
    public SysBaseInfo selectSysBaseInfoById(Long id)
    {
        return sysBaseInfoMapper.selectSysBaseInfoById(id);
    }

    /**
     * 查询系统基础信息列表
     * 
     * @param sysBaseInfo 系统基础信息
     * @return 系统基础信息
     */
    @Override
    public List<SysBaseInfo> selectSysBaseInfoList(SysBaseInfo sysBaseInfo)
    {
        return sysBaseInfoMapper.selectSysBaseInfoList(sysBaseInfo);
    }

    /**
     * 新增系统基础信息
     * 
     * @param sysBaseInfo 系统基础信息
     * @return 结果
     */
    @Override
    public int insertSysBaseInfo(SysBaseInfo sysBaseInfo)
    {
        sysBaseInfo.setCreateTime(DateUtils.getNowDate());
        return sysBaseInfoMapper.insertSysBaseInfo(sysBaseInfo);
    }

    /**
     * 修改系统基础信息
     * 
     * @param sysBaseInfo 系统基础信息
     * @return 结果
     */
    @Override
    public int updateSysBaseInfo(SysBaseInfo sysBaseInfo)
    {
        sysBaseInfo.setUpdateTime(DateUtils.getNowDate());
        return sysBaseInfoMapper.updateSysBaseInfo(sysBaseInfo);
    }
    /**
     * 修改系统基础信息
     *
     * @param sysBaseInfo 系统基础信息【基础信息】
     * @return 结果
     */
    @Override
    public int updateSysBaseInfoBase(SysBaseInfo sysBaseInfo)    {
        sysBaseInfo.setUpdateTime(DateUtils.getNowDate());
        return sysBaseInfoMapper.updateSysBaseInfoBase(sysBaseInfo);
    }
    /**
     * 修改系统基础信息
     *
     * @param sysBaseInfo 系统基础信息【主页简介】
     * @return 结果
     */
    @Override
    public int updateSysBaseInfoBrief(SysBaseInfo sysBaseInfo)    {
        sysBaseInfo.setUpdateTime(DateUtils.getNowDate());
        return sysBaseInfoMapper.updateSysBaseInfoBrief(sysBaseInfo);
    }

    /**
     * 批量删除系统基础信息
     * 
     * @param ids 需要删除的系统基础信息主键
     * @return 结果
     */
    @Override
    public int deleteSysBaseInfoByIds(Long[] ids)
    {
        return sysBaseInfoMapper.deleteSysBaseInfoByIds(ids);
    }

    /**
     * 删除系统基础信息信息
     * 
     * @param id 系统基础信息主键
     * @return 结果
     */
    @Override
    public int deleteSysBaseInfoById(Long id)
    {
        return sysBaseInfoMapper.deleteSysBaseInfoById(id);
    }
}
