package com.fportal.common.core.domain;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fportal.common.constant.UserConstants;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.domain.entity.SysMenu;
import com.fportal.common.utils.StringUtils;

/**
 * Treeselect树结构实体类
 * 
 * @author ruoyi
 */
public class TreeSelect implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 节点ID */
    private Long id;

    /** 节点名称 */
    private String label;

    /** 节点禁用 */
    private boolean disabled = false;

    //图标
    private String icon;
    //zhouyh 部门升级为节点，增加参数
    private Long propId1;

    private String propLabel1;
    private Long propId2;

    private String propLabel2;
    /** 子节点 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<TreeSelect> children;

    public TreeSelect()
    {

    }

    public TreeSelect(SysDept dept)
    {
        this.id = dept.getDeptId();
        this.label = dept.getDeptName();
        this.disabled = StringUtils.equals(UserConstants.DEPT_DISABLE, dept.getStatus());
        this.icon=dept.getIcon();
        this.propId1=dept.getNodeClassId();
        this.propLabel1=dept.getNodeClass();
        this.propId2=dept.getNodeTypeId();
        this.propLabel2=dept.getNodeType();
        this.children = dept.getChildren().stream().map(TreeSelect::new).collect(Collectors.toList());
    }

    public TreeSelect(SysMenu menu)
    {
        this.id = menu.getMenuId();
        this.label = menu.getMenuName();
        this.children = menu.getChildren().stream().map(TreeSelect::new).collect(Collectors.toList());
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getLabel()
    {
        return label;
    }

    public void setLabel(String label)
    {
        this.label = label;
    }

    public boolean isDisabled()
    {
        return disabled;
    }

    public void setDisabled(boolean disabled)
    {
        this.disabled = disabled;
    }

    public List<TreeSelect> getChildren()
    {
        return children;
    }

    public void setChildren(List<TreeSelect> children)
    {
        this.children = children;
    }

    public Long getPropId1() {
        return propId1;
    }

    public void setPropId1(Long propId1) {
        this.propId1 = propId1;
    }

    public String getPropLabel1() {
        return propLabel1;
    }

    public void setPropLabel1(String propLabel1) {
        this.propLabel1 = propLabel1;
    }

    public Long getPropId2() {
        return propId2;
    }

    public void setPropId2(Long propId2) {
        this.propId2 = propId2;
    }

    public String getPropLabel2() {
        return propLabel2;
    }

    public void setPropLabel2(String propLabel2) {
        this.propLabel2 = propLabel2;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
