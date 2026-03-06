package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.SysTagGroupMap;

/**
 * 权限组点位关联Mapper接口
 * 
 * @author zhouyh
 * @date 2025-07-31
 */
public interface SysTagGroupMapMapper 
{
    /**
     * 查询权限组点位关联
     * 
     * @param id 权限组点位关联主键
     * @return 权限组点位关联
     */
    public SysTagGroupMap selectSysTagGroupMapById(Long id);

    /**
     * 查询权限组点位关联列表
     * 
     * @param sysTagGroupMap 权限组点位关联
     * @return 权限组点位关联集合
     */
    public List<SysTagGroupMap> selectSysTagGroupMapList(SysTagGroupMap sysTagGroupMap);

    /**
     * 新增权限组点位关联
     * 
     * @param sysTagGroupMap 权限组点位关联
     * @return 结果
     */
    public int insertSysTagGroupMap(SysTagGroupMap sysTagGroupMap);
    public int insertSysTagGroupMapBatch(List<SysTagGroupMap> sysTagGroupMap);

    /**
     * 修改权限组点位关联
     * 
     * @param sysTagGroupMap 权限组点位关联
     * @return 结果
     */
    public int updateSysTagGroupMap(SysTagGroupMap sysTagGroupMap);

    /**
     * 删除权限组点位关联
     * 
     * @param id 权限组点位关联主键
     * @return 结果
     */
    public int deleteSysTagGroupMapById(Long id);

    /**
     * 批量删除权限组点位关联
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysTagGroupMapByIds(Long[] ids);

}
