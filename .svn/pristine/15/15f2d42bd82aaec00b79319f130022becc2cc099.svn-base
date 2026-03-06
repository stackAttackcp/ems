package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 机构大类对象 sys_node_class
 * 
 * @author zhouyh
 * @date 2025-04-22
 */
public class SysNodeClass extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "ID")
    private Long id;

    /** 大类编码 */
    @Excel(name = "大类编码")
    private Long nodeClassId;

    /** 大类名称 */
    @Excel(name = "大类名称")
    private String nodeClass;

    /** 显示顺序 */
    @Excel(name = "显示顺序")
    private Integer orderNum;

    /** 启用状态 */
    @Excel(name = "状态")
    private String inUse;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 删除标志 */
    private String delFlag;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setNodeClassId(Long nodeClassId) 
    {
        this.nodeClassId = nodeClassId;
    }

    public Long getNodeClassId() 
    {
        return nodeClassId;
    }
    public void setNodeClass(String nodeClass) 
    {
        this.nodeClass = nodeClass;
    }

    public String getNodeClass() 
    {
        return nodeClass;
    }
    public void setOrderNum(Integer orderNum) 
    {
        this.orderNum = orderNum;
    }

    public Integer getOrderNum() 
    {
        return orderNum;
    }
    public void setInUse(String inUse) 
    {
        this.inUse = inUse;
    }

    public String getInUse() 
    {
        return inUse;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getRemark() {
        return remark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("nodeClassId", getNodeClassId())
            .append("nodeClass", getNodeClass())
            .append("orderNum", getOrderNum())
            .append("inUse", getInUse())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
