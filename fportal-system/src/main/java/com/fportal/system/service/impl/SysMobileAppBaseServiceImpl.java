package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysMobileAppBaseMapper;
import com.fportal.system.domain.SysMobileAppBase;
import com.fportal.system.service.ISysMobileAppBaseService;

/**
 * 移动端信息Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-23
 */
@Service
public class SysMobileAppBaseServiceImpl implements ISysMobileAppBaseService 
{
    @Autowired
    private SysMobileAppBaseMapper sysMobileAppBaseMapper;

    /**
     * 查询移动端信息
     * 
     * @param id 移动端信息主键
     * @return 移动端信息
     */
    @Override
    public SysMobileAppBase selectSysMobileAppBaseById(Long id)
    {
        return sysMobileAppBaseMapper.selectSysMobileAppBaseById(id);
    }

    /**
     * 查询移动端信息列表
     * 
     * @param sysMobileAppBase 移动端信息
     * @return 移动端信息
     */
    @Override
    public List<SysMobileAppBase> selectSysMobileAppBaseList(SysMobileAppBase sysMobileAppBase)
    {
        return sysMobileAppBaseMapper.selectSysMobileAppBaseList(sysMobileAppBase);
    }

    /**
     * 新增移动端信息
     * 
     * @param sysMobileAppBase 移动端信息
     * @return 结果
     */
    @Override
    public int insertSysMobileAppBase(SysMobileAppBase sysMobileAppBase)
    {
        sysMobileAppBase.setCreateTime(DateUtils.getNowDate());
        return sysMobileAppBaseMapper.insertSysMobileAppBase(sysMobileAppBase);
    }

    /**
     * 修改移动端信息
     * 
     * @param sysMobileAppBase 移动端信息
     * @return 结果
     */
    @Override
    public int updateSysMobileAppBase(SysMobileAppBase sysMobileAppBase)
    {
        sysMobileAppBase.setUpdateTime(DateUtils.getNowDate());
        return sysMobileAppBaseMapper.updateSysMobileAppBase(sysMobileAppBase);
    }

    /**
     * 批量删除移动端信息
     * 
     * @param ids 需要删除的移动端信息主键
     * @return 结果
     */
    @Override
    public int deleteSysMobileAppBaseByIds(Long[] ids)
    {
        return sysMobileAppBaseMapper.deleteSysMobileAppBaseByIds(ids);
    }

    /**
     * 删除移动端信息信息
     * 
     * @param id 移动端信息主键
     * @return 结果
     */
    @Override
    public int deleteSysMobileAppBaseById(Long id)
    {
        return sysMobileAppBaseMapper.deleteSysMobileAppBaseById(id);
    }
}
