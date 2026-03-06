package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 验证单对象 lab_check_bill
 * 
 * @author zhouyh
 * @date 2025-04-30
 */
public class LabCheckBill extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 验证单id */
    @Excel(name = "ID")
    private Long billId;

    /** 业务小类 */
    @Excel(name = "业务类型id")
    private Long busiTypeId;

    @Excel(name = "业务类型")
    private String busiType;

    /** 业务编码 */
    @Excel(name = "业务编码")
    private String busiNo;

    /** 所属机构 */
    @Excel(name = "所属机构id")
    private Long orgid;

    @Excel(name = "所属机构")
    private String orgName;

    /** 验证单名称 */
    @Excel(name = "验证单名称")
    private String billName;

    /** 化验批次号 */
    @Excel(name = "化验批次号")
    private String checkBillNo;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date satrtTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 负责人 */
    @Excel(name = "负责人")
    private String billPerson;

    /** 验证内容 */
    @Excel(name = "验证内容")
    private String billContent;

    /** 验证步骤 */
    @Excel(name = "验证步骤")
    private String billStep;

    /** 验证单状态 */
    @Excel(name = "验证单状态")
    private Long billState;


    /** 业务大类 */
    private Long busiClassId;
    private String busiClass;

    //查询所需参数
    //开始时间范围
    private String satrtTimeRange;
    private String satrtTimeRangeStart;
    private String satrtTimeRangeEnd;
    //结束时间范围
    private String endTimeRange;
    private String endTimeRangeStart;
    private String endTimeRangeEnd;
    public void setBillId(Long billId) 
    {
        this.billId = billId;
    }

    public Long getBillId() 
    {
        return billId;
    }
    public void setBusiClassId(Long busiClassId) 
    {
        this.busiClassId = busiClassId;
    }

    public Long getBusiClassId() 
    {
        return busiClassId;
    }
    public void setBusiNo(String busiNo) 
    {
        this.busiNo = busiNo;
    }

    public Long getBusiTypeId() {
        return busiTypeId;
    }

    public void setBusiTypeId(Long busiTypeId) {
        this.busiTypeId = busiTypeId;
    }

    public String getBusiNo()
    {
        return busiNo;
    }
    public void setOrgid(Long orgid) 
    {
        this.orgid = orgid;
    }

    public Long getOrgid() 
    {
        return orgid;
    }
    public void setBillName(String billName) 
    {
        this.billName = billName;
    }

    public String getBillName() 
    {
        return billName;
    }
    public void setCheckBillNo(String checkBillNo) 
    {
        this.checkBillNo = checkBillNo;
    }

    public String getCheckBillNo() 
    {
        return checkBillNo;
    }
    public void setBillPerson(String billPerson) 
    {
        this.billPerson = billPerson;
    }

    public String getBillPerson() 
    {
        return billPerson;
    }
    public void setBillContent(String billContent) 
    {
        this.billContent = billContent;
    }

    public String getBillContent() 
    {
        return billContent;
    }
    public void setBillStep(String billStep) 
    {
        this.billStep = billStep;
    }

    public String getBillStep() 
    {
        return billStep;
    }
    public void setSatrtTime(Date satrtTime) 
    {
        this.satrtTime = satrtTime;
    }

    public Date getSatrtTime() 
    {
        return satrtTime;
    }
    public void setEndTime(Date endTime) 
    {
        this.endTime = endTime;
    }

    public Date getEndTime() 
    {
        return endTime;
    }
    public void setBillState(Long billState) 
    {
        this.billState = billState;
    }

    public Long getBillState() 
    {
        return billState;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getBusiClass() {
        return busiClass;
    }

    public void setBusiClass(String busiClass) {
        this.busiClass = busiClass;
    }

    public String getBusiType() {
        return busiType;
    }

    public void setBusiType(String busiType) {
        this.busiType = busiType;
    }

    public String getSatrtTimeRange() {
        return satrtTimeRange;
    }

    public void setSatrtTimeRange(String satrtTimeRange) {
        this.satrtTimeRange = satrtTimeRange;
    }

    public String getSatrtTimeRangeStart() {
        return satrtTimeRangeStart;
    }

    public void setSatrtTimeRangeStart(String satrtTimeRangeStart) {
        this.satrtTimeRangeStart = satrtTimeRangeStart;
    }

    public String getSatrtTimeRangeEnd() {
        return satrtTimeRangeEnd;
    }

    public void setSatrtTimeRangeEnd(String satrtTimeRangeEnd) {
        this.satrtTimeRangeEnd = satrtTimeRangeEnd;
    }

    public String getEndTimeRange() {
        return endTimeRange;
    }

    public void setEndTimeRange(String endTimeRange) {
        this.endTimeRange = endTimeRange;
    }

    public String getEndTimeRangeStart() {
        return endTimeRangeStart;
    }

    public void setEndTimeRangeStart(String endTimeRangeStart) {
        this.endTimeRangeStart = endTimeRangeStart;
    }

    public String getEndTimeRangeEnd() {
        return endTimeRangeEnd;
    }

    public void setEndTimeRangeEnd(String endTimeRangeEnd) {
        this.endTimeRangeEnd = endTimeRangeEnd;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("billId", getBillId())
                .append("busiClassId", getBusiClassId())
                .append("busiTypeId", getBusiTypeId())
            .append("busiNo", getBusiNo())
            .append("orgid", getOrgid())
            .append("billName", getBillName())
            .append("checkBillNo", getCheckBillNo())
            .append("billPerson", getBillPerson())
            .append("billContent", getBillContent())
            .append("billStep", getBillStep())
            .append("satrtTime", getSatrtTime())
            .append("endTime", getEndTime())
            .append("billState", getBillState())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("orgName", getOrgName())
                .append("busiClass", getBusiClass())
                .append("busiType", getBusiType())
            .toString();
    }
}
