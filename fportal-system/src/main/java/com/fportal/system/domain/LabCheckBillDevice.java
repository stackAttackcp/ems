package com.fportal.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 验证单设备对象 lab_check_bill_device
 * 
 * @author zhouyh
 * @date 2025-05-07
 */
public class LabCheckBillDevice extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 验证单id */
    private Long checkBillId;

    /** 设备id */
    @Excel(name = "设备ID")
    private Long deviceId;
    @Excel(name = "设备名称")
    /** 部门名称 */
    private String deptName;


    /** 大类id */
    private Long nodeClassId;

    /** 小类id */
    @Excel(name = "设备类型id")
    private Long nodeTypeId;

    /** 机构类型 */
    @Excel(name = "设备类型")
    private String nodeType;
    /** 部门状态:0正常,1停用 */
    private String status;

    //配置所需参数
    private  String ConfigDeviceIds;

    //参数历史数据查询时的时间范围
    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date paramHistoryStartTime;
    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date paramHistoryEndTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setCheckBillId(Long checkBillId) 
    {
        this.checkBillId = checkBillId;
    }

    public Long getCheckBillId() 
    {
        return checkBillId;
    }
    public void setDeviceId(Long deviceId) 
    {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() 
    {
        return deviceId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public Long getNodeTypeId() {
        return nodeTypeId;
    }

    public void setNodeTypeId(Long nodeTypeId) {
        this.nodeTypeId = nodeTypeId;
    }

    public Long getNodeClassId() {
        return nodeClassId;
    }

    public void setNodeClassId(Long nodeClassId) {
        this.nodeClassId = nodeClassId;
    }

    public String getNodeType() {
        return nodeType;
    }

    public void setNodeType(String nodeType) {
        this.nodeType = nodeType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getConfigDeviceIds() {
        return ConfigDeviceIds;
    }

    public void setConfigDeviceIds(String configDeviceIds) {
        ConfigDeviceIds = configDeviceIds;
    }

    public Date getParamHistoryStartTime() {
        return paramHistoryStartTime;
    }

    public void setParamHistoryStartTime(Date paramHistoryStartTime) {
        this.paramHistoryStartTime = paramHistoryStartTime;
    }

    public Date getParamHistoryEndTime() {
        return paramHistoryEndTime;
    }

    public void setParamHistoryEndTime(Date paramHistoryEndTime) {
        this.paramHistoryEndTime = paramHistoryEndTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("checkBillId", getCheckBillId())
            .append("deviceId", getDeviceId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
                .append("status", getStatus())
                .append("deptName", getDeptName())
                .append("nodeTypeId", getNodeTypeId())
                .append("nodeClassId", getNodeClassId())
                .append("nodeType", getNodeType())
            .toString();
    }
}
