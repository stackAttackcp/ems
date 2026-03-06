package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 报表权限组对象 thrid_page_group
 * 
 * @author zhouyh
 * @date 2025-04-11
 */
public class ThridPageGroup extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 报表页面类型ID */
    @Excel(name = "报表页面类型ID")
    private Integer thridPageTypeId;

    /** 权限组名称 */
    @Excel(name = "权限组名称")
    private String groupName;

    /** 权限组编码 */
    @Excel(name = "权限组编码")
    private String groupCode;

    /** 展示报表 */
    @Excel(name = "展示报表")
    private Integer isReport;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setThridPageTypeId(Integer thridPageTypeId) 
    {
        this.thridPageTypeId = thridPageTypeId;
    }

    public Integer getThridPageTypeId() 
    {
        return thridPageTypeId;
    }
    public void setGroupName(String groupName) 
    {
        this.groupName = groupName;
    }

    public String getGroupName() 
    {
        return groupName;
    }
    public void setGroupCode(String groupCode) 
    {
        this.groupCode = groupCode;
    }

    public String getGroupCode() 
    {
        return groupCode;
    }
    public void setIsReport(Integer isReport) 
    {
        this.isReport = isReport;
    }

    public Integer getIsReport() 
    {
        return isReport;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("thridPageTypeId", getThridPageTypeId())
            .append("groupName", getGroupName())
            .append("groupCode", getGroupCode())
            .append("isReport", getIsReport())
            .toString();
    }
}
