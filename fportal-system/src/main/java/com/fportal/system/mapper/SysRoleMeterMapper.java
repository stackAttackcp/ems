package com.fportal.system.mapper;

import com.fportal.system.domain.SysRoleMeter;

import java.util.List;

/**
 * @author zhouyh
 * @date 2025/6/27 13:52
 * @description: 角色和仪表关联表
 */
public interface SysRoleMeterMapper {
    /**
     * 通过角色ID删除角色和部门关联
     *
     * @param roleId 角色ID
     * @return 结果
     */
    public int deleteRoleMeterByRoleId(Long roleId);

    /**
     * 批量删除角色仪表关联信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteRoleMeter(Long[] ids);

    /**
     * 查询仪表使用数量
     *
     * @param meterId 仪表ID
     * @return 结果
     */
    public int selectCountRoleMeterByMeterId(Long meterId);

    /**
     * 批量新增角色仪表信息
     *
     * @param roleMeterList 角色部门列表
     * @return 结果
     */
    public int batchRoleMeter(List<SysRoleMeter> roleMeterList);
}
