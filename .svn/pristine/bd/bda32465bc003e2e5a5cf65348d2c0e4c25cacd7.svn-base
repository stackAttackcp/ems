package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.SysNodeType;

/**
 * 机构类型Service接口
 * 
 * @author zhouyh
 * @date 2025-04-22
 */
public interface ISysNodeTypeService 
{
    /**
     * 查询机构类型
     * 
     * @param nodeTypeId 机构类型主键
     * @return 机构类型
     */
    public SysNodeType selectSysNodeTypeByNodeTypeId(Long nodeTypeId);


    public List<SysNodeType> selectSysNodeTypeListByNodeClassId(Long nodeClassId);
    /**
     * 查询机构类型列表
     * 
     * @param sysNodeType 机构类型
     * @return 机构类型集合
     */
    public List<SysNodeType> selectSysNodeTypeList(SysNodeType sysNodeType);

    /**
     * 新增机构类型
     * 
     * @param sysNodeType 机构类型
     * @return 结果
     */
    public int insertSysNodeType(SysNodeType sysNodeType);

    /**
     * 修改机构类型
     * 
     * @param sysNodeType 机构类型
     * @return 结果
     */
    public int updateSysNodeType(SysNodeType sysNodeType);

    /**
     * 批量删除机构类型
     * 
     * @param nodeTypeIds 需要删除的机构类型主键集合
     * @return 结果
     */
    public int deleteSysNodeTypeByNodeTypeIds(Long[] nodeTypeIds);

    /**
     * 删除机构类型信息
     * 
     * @param nodeTypeId 机构类型主键
     * @return 结果
     */
    public int deleteSysNodeTypeByNodeTypeId(Long nodeTypeId);
}
