package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 节点小类对象 sys_node_type
 *
 * @author zhouyh
 * @date 2025-04-22
 */
public class SysNodeType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 类型id */
    @Excel(name = "小类编码")
    private Long nodeTypeId;

    /** 大类id */
    @Excel(name = "节点大类id")
    private Long nodeClassId;

    /** 大类名称 */
    @Excel(name = "节点大类")
    private String nodeClass;

    /** 节点小类 */
    @Excel(name = "节点小类")
    private String nodeType;

    /** 组织机构 */
    @Excel(name = "组织机构")
    private String orgTreeShow;

    /** 启用状态 */
    @Excel(name = "状态")
    private String status;

    /** 显示顺序 */
    @Excel(name = "显示顺序")
    private Integer orderNum;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 图标 */
    @Excel(name = "图标")
    private String icon;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    //扩展参数
    //查询使用，反向筛选大类使用
    private  Long[] nodeClassIdNotIn;


    public void setNodeTypeId(Long nodeTypeId)
    {
        this.nodeTypeId = nodeTypeId;
    }

    public Long getNodeTypeId()
    {
        return nodeTypeId;
    }
    public void setNodeClassId(Long nodeClassId)
    {
        this.nodeClassId = nodeClassId;
    }

    public Long getNodeClassId()
    {
        return nodeClassId;
    }

    public String getNodeClass() {
        return nodeClass;
    }

    public void setNodeClass(String nodeClass) {
        this.nodeClass = nodeClass;
    }

    public void setNodeType(String nodeType)
    {
        this.nodeType = nodeType;
    }

    public String getNodeType()
    {
        return nodeType;
    }
    public void setOrderNum(Integer orderNum)
    {
        this.orderNum = orderNum;
    }

    public Integer getOrderNum()
    {
        return orderNum;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }
    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag()
    {
        return delFlag;
    }
    public void setOrgTreeShow(String orgTreeShow)
    {
        this.orgTreeShow = orgTreeShow;
    }

    public String getOrgTreeShow()
    {
        return orgTreeShow;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getRemark() {
        return remark;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Long[] getNodeClassIdNotIn() {
        return nodeClassIdNotIn;
    }

    public void setNodeClassIdNotIn(Long[] nodeClassIdNotIn) {
        this.nodeClassIdNotIn = nodeClassIdNotIn;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("nodeTypeId", getNodeTypeId())
                .append("nodeClassId", getNodeClassId())
                .append("nodeClass", getNodeClass())
                .append("nodeType", getNodeType())
                .append("orderNum", getOrderNum())
                .append("status", getStatus())
                .append("remark", getRemark())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("orgTreeShow", getOrgTreeShow())
                .append("icon", getIcon())
                .toString();
    }
}
