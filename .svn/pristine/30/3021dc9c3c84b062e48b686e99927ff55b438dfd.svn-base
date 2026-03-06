package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 可视化工程对象 sys_visualization_project
 * 
 * @author zhouyh
 * @date 2025-06-18
 */
public class SysVisualizationProject extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 工程id */
    private Long projectId;

    /** 业务大类 */
    @Excel(name = "业务大类")
    private Long busiClassId;

    /** 业务小类 */
    @Excel(name = "业务小类")
    private Long busiTypeId;

    /** 业务编码 */
    @Excel(name = "业务编码")
    private String busiNo;

    /** 工程名称 */
    @Excel(name = "工程名称")
    private String projectName;

    /** 工程状态 */
    @Excel(name = "工程状态")
    private Long projectState;

    /** 初始宽度 */
    @Excel(name = "初始宽度")
    private Long initWidth;

    /** 初始高度 */
    @Excel(name = "初始高度")
    private Long initHeight;

    public void setProjectId(Long projectId) 
    {
        this.projectId = projectId;
    }

    public Long getProjectId() 
    {
        return projectId;
    }
    public void setBusiClassId(Long busiClassId) 
    {
        this.busiClassId = busiClassId;
    }

    public Long getBusiClassId() 
    {
        return busiClassId;
    }
    public void setBusiTypeId(Long busiTypeId) 
    {
        this.busiTypeId = busiTypeId;
    }

    public Long getBusiTypeId() 
    {
        return busiTypeId;
    }
    public void setBusiNo(String busiNo) 
    {
        this.busiNo = busiNo;
    }

    public String getBusiNo() 
    {
        return busiNo;
    }
    public void setProjectName(String projectName) 
    {
        this.projectName = projectName;
    }

    public String getProjectName() 
    {
        return projectName;
    }
    public void setProjectState(Long projectState) 
    {
        this.projectState = projectState;
    }

    public Long getProjectState() 
    {
        return projectState;
    }
    public void setInitWidth(Long initWidth) 
    {
        this.initWidth = initWidth;
    }

    public Long getInitWidth() 
    {
        return initWidth;
    }
    public void setInitHeight(Long initHeight) 
    {
        this.initHeight = initHeight;
    }

    public Long getInitHeight() 
    {
        return initHeight;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("projectId", getProjectId())
            .append("busiClassId", getBusiClassId())
            .append("busiTypeId", getBusiTypeId())
            .append("busiNo", getBusiNo())
            .append("projectName", getProjectName())
            .append("projectState", getProjectState())
            .append("initWidth", getInitWidth())
            .append("initHeight", getInitHeight())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
