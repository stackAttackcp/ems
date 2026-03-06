package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.SysBaseInfo;

/**
 * 系统基础信息Service接口
 * 
 * @author zhouyh
 * @date 2025-07-28
 */
public interface ISysBaseInfoService 
{
    /**
     * 查询系统基础信息
     * 
     * @param id 系统基础信息主键
     * @return 系统基础信息
     */
    public SysBaseInfo selectSysBaseInfoById(Long id);

    /**
     * 查询系统基础信息列表
     * 
     * @param sysBaseInfo 系统基础信息
     * @return 系统基础信息集合
     */
    public List<SysBaseInfo> selectSysBaseInfoList(SysBaseInfo sysBaseInfo);

    /**
     * 新增系统基础信息
     * 
     * @param sysBaseInfo 系统基础信息
     * @return 结果
     */
    public int insertSysBaseInfo(SysBaseInfo sysBaseInfo);

    /**
     * 修改系统基础信息
     * 
     * @param sysBaseInfo 系统基础信息
     * @return 结果
     */
    public int updateSysBaseInfo(SysBaseInfo sysBaseInfo);

    /**
     * 修改系统基础信息
     *
     * @param sysBaseInfo 系统基础信息【基础信息】
     * @return 结果
     */
    public int updateSysBaseInfoBase(SysBaseInfo sysBaseInfo);
    /**
     * 修改系统基础信息
     *
     * @param sysBaseInfo 系统基础信息【主页简介】
     * @return 结果
     */
    public int updateSysBaseInfoBrief(SysBaseInfo sysBaseInfo);

    /**
     * 批量删除系统基础信息
     * 
     * @param ids 需要删除的系统基础信息主键集合
     * @return 结果
     */
    public int deleteSysBaseInfoByIds(Long[] ids);

    /**
     * 删除系统基础信息信息
     * 
     * @param id 系统基础信息主键
     * @return 结果
     */
    public int deleteSysBaseInfoById(Long id);
}
