package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 权限组用户关联对象 sys_tag_group_user
 * 
 * @author zhouyh
 * @date 2025-07-31
 */
public class SysTagGroupUser extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 权限组编号 */
    @Excel(name = "权限组编号")
    private Long tagPermissionGroupId;

    /** 用户编号 */
    @Excel(name = "用户编号")
    private Long userId;

    //用户ids
    private String[] userIds;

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
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public String[] getUserIds() {
        return userIds;
    }

    public void setUserIds(String[] userids) {
        this.userIds = userids;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tagPermissionGroupId", getTagPermissionGroupId())
            .append("userId", getUserId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
