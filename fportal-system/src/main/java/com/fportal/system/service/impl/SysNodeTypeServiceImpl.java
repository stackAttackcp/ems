package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysNodeTypeMapper;
import com.fportal.system.domain.SysNodeType;
import com.fportal.system.service.ISysNodeTypeService;

/**
 * 机构类型Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-22
 */
@Service
public class SysNodeTypeServiceImpl implements ISysNodeTypeService 
{
    @Autowired
    private SysNodeTypeMapper sysNodeTypeMapper;

    /**
     * 查询机构类型
     * 
     * @param nodeTypeId 机构类型主键
     * @return 机构类型
     */
    @Override
    public SysNodeType selectSysNodeTypeByNodeTypeId(Long nodeTypeId)
    {
        return sysNodeTypeMapper.selectSysNodeTypeByNodeTypeId(nodeTypeId);
    }

    @Override
    public List<SysNodeType> selectSysNodeTypeListByNodeClassId(Long nodeClassId) {
        return sysNodeTypeMapper.selectSysNodeTypeListByNodeClassId(nodeClassId);
    }

    /**
     * 查询机构类型列表
     * 
     * @param sysNodeType 机构类型
     * @return 机构类型
     */
    @Override
    public List<SysNodeType> selectSysNodeTypeList(SysNodeType sysNodeType)
    {
        return sysNodeTypeMapper.selectSysNodeTypeList(sysNodeType);
    }

    /**
     * 新增机构类型
     * 
     * @param sysNodeType 机构类型
     * @return 结果
     */
    @Override
    public int insertSysNodeType(SysNodeType sysNodeType)
    {
        sysNodeType.setCreateTime(DateUtils.getNowDate());
        return sysNodeTypeMapper.insertSysNodeType(sysNodeType);
    }

    /**
     * 修改机构类型
     * 
     * @param sysNodeType 机构类型
     * @return 结果
     */
    @Override
    public int updateSysNodeType(SysNodeType sysNodeType)
    {
        sysNodeType.setUpdateTime(DateUtils.getNowDate());
        return sysNodeTypeMapper.updateSysNodeType(sysNodeType);
    }

    /**
     * 批量删除机构类型
     * 
     * @param nodeTypeIds 需要删除的机构类型主键
     * @return 结果
     */
    @Override
    public int deleteSysNodeTypeByNodeTypeIds(Long[] nodeTypeIds)
    {
        return sysNodeTypeMapper.deleteSysNodeTypeByNodeTypeIds(nodeTypeIds);
    }

    /**
     * 删除机构类型信息
     * 
     * @param nodeTypeId 机构类型主键
     * @return 结果
     */
    @Override
    public int deleteSysNodeTypeByNodeTypeId(Long nodeTypeId)
    {
        return sysNodeTypeMapper.deleteSysNodeTypeByNodeTypeId(nodeTypeId);
    }
}
