package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.SysBaseInfo;

/**
 * 系统基础信息Mapper接口
 * 
 * @author zhouyh
 * @date 2025-07-28
 */
public interface SysBaseInfoMapper 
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
     * 删除系统基础信息
     * 
     * @param id 系统基础信息主键
     * @return 结果
     */
    public int deleteSysBaseInfoById(Long id);

    /**
     * 批量删除系统基础信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysBaseInfoByIds(Long[] ids);

    public int updateSysBaseInfoBase(SysBaseInfo sysBaseInfo);

    public  int updateSysBaseInfoBrief(SysBaseInfo sysBaseInfo);
}
