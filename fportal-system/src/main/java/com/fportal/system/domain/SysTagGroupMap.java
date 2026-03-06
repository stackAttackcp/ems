package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 权限组点位关联对象 sys_tag_group_map
 * 
 * @author zhouyh
 * @date 2025-07-31
 */
public class SysTagGroupMap extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 权限组编号 */
    @Excel(name = "权限组编号")
    private Long tagPermissionGroupId;

    /** 点编号 */
    @Excel(name = "点编号")
    private Long tagInfoId;

    /** 源类型 */
    @Excel(name = "源类型")
    private Long tagSourceType;
    @Excel(name = "源点ID")
    private Long tagId;
    /** 父节点ID */
    @Excel(name = "父节点ID")
    private Long parentId;
    /** 是否节点 */
    @Excel(name = "是否节点")
    private Long isNode;
    //配置使用
    private Long[] tagInfoIds;
    //配置用户时使用
    private String[] userids;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTagPermissionGroupId(Long tagPermissionGroupId) 
    {
        this.tagPermissionGroupId = tagPermissionGroupId;
    }

    public Long getTagPermissionGroupId() 
    {
        return tagPermissionGroupId;
    }
    public void setTagInfoId(Long tagInfoId) 
    {
        this.tagInfoId = tagInfoId;
    }

    public Long getTagInfoId() 
    {
        return tagInfoId;
    }

    public Long getTagSourceType() {
        return tagSourceType;
    }

    public void setTagSourceType(Long tagSourceType) {
        this.tagSourceType = tagSourceType;
    }

    public Long getTagId() {
        return tagId;
    }

    public void setTagId(Long tagId) {
        this.tagId = tagId;
    }

    public Long getIsNode() {
        return isNode;
    }

    public void setIsNode(Long isNode) {
        this.isNode = isNode;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Long[] getTagInfoIds() {
        return tagInfoIds;
    }

    public void setTagInfoIds(Long[] tagInfoIds) {
        this.tagInfoIds = tagInfoIds;
    }

    public String[] getUserids() {
        return userids;
    }

    public void setUserids(String[] userids) {
        this.userids = userids;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tagPermissionGroupId", getTagPermissionGroupId())
            .append("tagInfoId", getTagInfoId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
