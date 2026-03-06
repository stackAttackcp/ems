package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.ThridPageGroupMapper;
import com.fportal.system.domain.ThridPageGroup;
import com.fportal.system.service.IThridPageGroupService;

/**
 * 报表权限组Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-11
 */
@Service
public class ThridPageGroupServiceImpl implements IThridPageGroupService 
{
    @Autowired
    private ThridPageGroupMapper thridPageGroupMapper;

    /**
     * 查询报表权限组
     * 
     * @param id 报表权限组主键
     * @return 报表权限组
     */
    @Override
    public ThridPageGroup selectThridPageGroupById(Long id)
    {
        return thridPageGroupMapper.selectThridPageGroupById(id);
    }
    @Override
    public List<ThridPageGroup> selectThridPageGroupByThridPageTypeId(Integer thridPageTypeId){
        return thridPageGroupMapper.selectThridPageGroupByThridPageTypeId(thridPageTypeId);
    }
    /**
     * 查询报表权限组列表
     * 
     * @param thridPageGroup 报表权限组
     * @return 报表权限组
     */
    @Override
    public List<ThridPageGroup> selectThridPageGroupList(ThridPageGroup thridPageGroup)
    {
        return thridPageGroupMapper.selectThridPageGroupList(thridPageGroup);
    }

    /**
     * 新增报表权限组
     * 
     * @param thridPageGroup 报表权限组
     * @return 结果
     */
    @Override
    public int insertThridPageGroup(ThridPageGroup thridPageGroup)
    {
        return thridPageGroupMapper.insertThridPageGroup(thridPageGroup);
    }

    /**
     * 修改报表权限组
     * 
     * @param thridPageGroup 报表权限组
     * @return 结果
     */
    @Override
    public int updateThridPageGroup(ThridPageGroup thridPageGroup)
    {
        return thridPageGroupMapper.updateThridPageGroup(thridPageGroup);
    }

    /**
     * 批量删除报表权限组
     * 
     * @param ids 需要删除的报表权限组主键
     * @return 结果
     */
    @Override
    public int deleteThridPageGroupByIds(Long[] ids)
    {
        return thridPageGroupMapper.deleteThridPageGroupByIds(ids);
    }

    /**
     * 删除报表权限组信息
     * 
     * @param id 报表权限组主键
     * @return 结果
     */
    @Override
    public int deleteThridPageGroupById(Long id)
    {
        return thridPageGroupMapper.deleteThridPageGroupById(id);
    }
}
