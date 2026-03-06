package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 可视化工程巡游对象 sys_visualization_project_tour
 * 
 * @author zhouyh
 * @date 2025-09-22
 */
public class SysVisualizationProjectTour extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 巡游id */
    private Long id;

    /** 工程id */
    @Excel(name = "工程id")
    private Long projectId;

    /** 巡游名称 */
    @Excel(name = "巡游名称")
    private String tourName;

    /** 巡游状态 */
    @Excel(name = "巡游状态")
    private Long tourState;

    /** 排序号 */
    @Excel(name = "排序号")
    private Long orderNo;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setProjectId(Long projectId) 
    {
        this.projectId = projectId;
    }

    public Long getProjectId() 
    {
        return projectId;
    }
    public void setTourName(String tourName) 
    {
        this.tourName = tourName;
    }

    public String getTourName() 
    {
        return tourName;
    }
    public void setTourState(Long tourState) 
    {
        this.tourState = tourState;
    }

    public Long getTourState() 
    {
        return tourState;
    }
    public void setOrderNo(Long orderNo) 
    {
        this.orderNo = orderNo;
    }

    public Long getOrderNo() 
    {
        return orderNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("tourName", getTourName())
            .append("remark", getRemark())
            .append("tourState", getTourState())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("orderNo", getOrderNo())
            .toString();
    }
}
