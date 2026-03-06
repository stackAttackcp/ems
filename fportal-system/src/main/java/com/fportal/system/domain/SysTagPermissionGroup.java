package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 点位权限组对象 sys_tag_permission_group
 * 
 * @author zhouyh
 * @date 2025-07-31
 */
public class SysTagPermissionGroup extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 组名称 */
    @Excel(name = "组名称")
    private String groupName;

    /** 组描述 */
    @Excel(name = "组描述")
    private String groupDesc;

    /** 状态 */
    @Excel(name = "状态")
    private Long groupState;

    /** 实时报警 */
    @Excel(name = "实时报警")
    private Long viewRealAlarm;

    /** 小程序通知 */
    @Excel(name = "小程序通知")
    private Long wxappRealAlarm;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setGroupName(String groupName) 
    {
        this.groupName = groupName;
    }

    public String getGroupName() 
    {
        return groupName;
    }
    public void setGroupDesc(String groupDesc) 
    {
        this.groupDesc = groupDesc;
    }

    public String getGroupDesc() 
    {
        return groupDesc;
    }
    public void setGroupState(Long groupState) 
    {
        this.groupState = groupState;
    }

    public Long getGroupState() 
    {
        return groupState;
    }
    public void setViewRealAlarm(Long viewRealAlarm) 
    {
        this.viewRealAlarm = viewRealAlarm;
    }

    public Long getViewRealAlarm() 
    {
        return viewRealAlarm;
    }
    public void setWxappRealAlarm(Long wxappRealAlarm) 
    {
        this.wxappRealAlarm = wxappRealAlarm;
    }

    public Long getWxappRealAlarm() 
    {
        return wxappRealAlarm;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("groupName", getGroupName())
            .append("groupDesc", getGroupDesc())
            .append("groupState", getGroupState())
            .append("viewRealAlarm", getViewRealAlarm())
            .append("wxappRealAlarm", getWxappRealAlarm())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
