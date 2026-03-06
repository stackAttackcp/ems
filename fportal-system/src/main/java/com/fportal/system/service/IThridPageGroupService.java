package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.ThridPageGroup;

/**
 * 报表权限组Service接口
 * 
 * @author zhouyh
 * @date 2025-04-11
 */
public interface IThridPageGroupService 
{
    /**
     * 查询报表权限组
     * 
     * @param id 报表权限组主键
     * @return 报表权限组
     */
    public ThridPageGroup selectThridPageGroupById(Long id);


    public List<ThridPageGroup> selectThridPageGroupByThridPageTypeId(Integer thridPageTypeId);

    /**
     * 查询报表权限组列表
     * 
     * @param thridPageGroup 报表权限组
     * @return 报表权限组集合
     */
    public List<ThridPageGroup> selectThridPageGroupList(ThridPageGroup thridPageGroup);

    /**
     * 新增报表权限组
     * 
     * @param thridPageGroup 报表权限组
     * @return 结果
     */
    public int insertThridPageGroup(ThridPageGroup thridPageGroup);

    /**
     * 修改报表权限组
     * 
     * @param thridPageGroup 报表权限组
     * @return 结果
     */
    public int updateThridPageGroup(ThridPageGroup thridPageGroup);

    /**
     * 批量删除报表权限组
     * 
     * @param ids 需要删除的报表权限组主键集合
     * @return 结果
     */
    public int deleteThridPageGroupByIds(Long[] ids);

    /**
     * 删除报表权限组信息
     * 
     * @param id 报表权限组主键
     * @return 结果
     */
    public int deleteThridPageGroupById(Long id);
}
