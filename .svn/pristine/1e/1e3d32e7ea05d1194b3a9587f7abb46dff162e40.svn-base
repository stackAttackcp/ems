package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysNodeClassMapper;
import com.fportal.system.domain.SysNodeClass;
import com.fportal.system.service.ISysNodeClassService;

/**
 * 机构大类Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-22
 */
@Service
public class SysNodeClassServiceImpl implements ISysNodeClassService 
{
    @Autowired
    private SysNodeClassMapper sysNodeClassMapper;

    /**
     * 查询机构大类
     * 
     * @param id 机构大类主键
     * @return 机构大类
     */
    @Override
    public SysNodeClass selectSysNodeClassById(Long id)
    {
        return sysNodeClassMapper.selectSysNodeClassById(id);
    }

    /**
     * 查询机构大类列表
     * 
     * @param sysNodeClass 机构大类
     * @return 机构大类
     */
    @Override
    public List<SysNodeClass> selectSysNodeClassList(SysNodeClass sysNodeClass)
    {
        return sysNodeClassMapper.selectSysNodeClassList(sysNodeClass);
    }

    /**
     * 新增机构大类
     * 
     * @param sysNodeClass 机构大类
     * @return 结果
     */
    @Override
    public int insertSysNodeClass(SysNodeClass sysNodeClass)
    {
        sysNodeClass.setCreateTime(DateUtils.getNowDate());
        return sysNodeClassMapper.insertSysNodeClass(sysNodeClass);
    }

    /**
     * 修改机构大类
     * 
     * @param sysNodeClass 机构大类
     * @return 结果
     */
    @Override
    public int updateSysNodeClass(SysNodeClass sysNodeClass)
    {
        sysNodeClass.setUpdateTime(DateUtils.getNowDate());
        return sysNodeClassMapper.updateSysNodeClass(sysNodeClass);
    }

    /**
     * 批量删除机构大类
     * 
     * @param ids 需要删除的机构大类主键
     * @return 结果
     */
    @Override
    public int deleteSysNodeClassByIds(Long[] ids)
    {
        return sysNodeClassMapper.deleteSysNodeClassByIds(ids);
    }

    /**
     * 删除机构大类信息
     * 
     * @param id 机构大类主键
     * @return 结果
     */
    @Override
    public int deleteSysNodeClassById(Long id)
    {
        return sysNodeClassMapper.deleteSysNodeClassById(id);
    }
}
