package com.fportal.system.service;

import java.util.List;

import com.fportal.common.core.domain.TreeMix;
import com.fportal.common.core.domain.TreeSelect;
import com.fportal.common.core.domain.entity.SysDept;

/**
 * 部门管理 服务层
 * 
 * @author ruoyi
 */
public interface ISysDeptService
{
    /**
     * 查询部门管理数据
     * 
     * @param dept 部门信息
     * @return 部门信息集合
     */
    public List<SysDept> selectDeptList(SysDept dept);

    /**
     * 查询【组织机构】数据zhouyh
     *
     * @param dept 部门信息
     * @return 部门信息集合
     */
    public List<SysDept> selectOrgList(SysDept dept);

    /**
     * 查询【仪表关联】【组织机构】数据zhouyh
     *
     * @param dept 部门信息
     * @return 部门信息集合
     */
    public List<SysDept> selectMeterOrgList(SysDept dept);
    /**
     * 查询【节点树】结构信息
     * 
     * @param dept 部门信息
     * @return 部门树信息集合
     */
    public List<TreeSelect> selectDeptTreeList(SysDept dept);
    /**
     * 查询【组织结构树】信息zhouyh
     *
     * @param dept 部门信息
     * @return 部门树信息集合
     */
    public List<TreeSelect> selectOrgTreeList(SysDept dept);

    /**
     * 查询【仪表关联】【组织结构树】信息zhouyh
     *
     * @param dept 部门信息
     * @return 部门树信息集合
     */
    public List<TreeSelect> selectMeterOrgTreeList(SysDept dept);


    //查询【组织结构树】【混合树】信息zhouyh
    public List<TreeMix> selectOrgMixTreeList(SysDept dept);

    //加载【组织结构树】混合树zhouyh
    public List<TreeMix> buildDeptTreeMix(List<SysDept> depts);

    /**
     * 构建前端所需要树结构
     * 
     * @param depts 部门列表
     * @return 树结构列表
     */
    public List<SysDept> buildDeptTree(List<SysDept> depts);

    /**
     * 构建前端所需要下拉树结构
     * 
     * @param depts 部门列表
     * @return 下拉树结构列表
     */
    public List<TreeSelect> buildDeptTreeSelect(List<SysDept> depts);

    /**
     * 根据角色ID查询部门树信息
     * 
     * @param roleId 角色ID
     * @return 选中部门列表
     */
    public List<Long> selectDeptListByRoleId(Long roleId);

    /**
     * 根据角色ID查询【仪表权限相关的组织机构节点】
     *
     * @param roleId 角色ID
     * @return 选中部门列表
     */
    public List<Long> selectMeterDeptListByRoleId(Long roleId);

    /**
     * 根据角色ID查询【仪表】
     *
     * @param roleId 角色ID
     * @return 选中仪表列表
     */
    public List<Long> selectMeterListByRoleId(Long roleId);

    /**
     * 根据部门ID查询信息
     * 
     * @param deptId 部门ID
     * @return 部门信息
     */
    public SysDept selectDeptById(Long deptId);

    /**
     * 根据ID查询所有子部门（正常状态）
     * 
     * @param deptId 部门ID
     * @return 子部门数
     */
    public int selectNormalChildrenDeptById(Long deptId);

    /**
     * 是否存在部门子节点
     * 
     * @param deptId 部门ID
     * @return 结果
     */
    public boolean hasChildByDeptId(Long deptId);

    /**
     * 查询部门是否存在用户
     * 
     * @param deptId 部门ID
     * @return 结果 true 存在 false 不存在
     */
    public boolean checkDeptExistUser(Long deptId);

    /**
     * 校验部门名称是否唯一
     * 
     * @param dept 部门信息
     * @return 结果
     */
    public boolean checkDeptNameUnique(SysDept dept);

    /**
     * 校验部门是否有数据权限
     * 
     * @param deptId 部门id
     */
    public void checkDeptDataScope(Long deptId);

    /**
     * 新增保存部门信息
     * 
     * @param dept 部门信息
     * @return 结果
     */
    public int insertDept(SysDept dept);

    /**
     * 修改保存部门信息
     * 
     * @param dept 部门信息
     * @return 结果
     */
    public int updateDept(SysDept dept);

    /**
     * 删除部门管理信息
     * 
     * @param deptId 部门ID
     * @return 结果
     */
    public int deleteDeptById(Long deptId);

    List<SysDept> selectChildrenDeptById(Long deptId);
}
