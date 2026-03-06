package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 验证单检化验数据对象 lab_check_bill_test
 * 
 * @author zhouyh
 * @date 2025-05-08
 */
public class LabCheckBillTest extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "ID")
    private Long id;

    /** 验证单id */
    private Long checkBillId;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private Integer thingTypeId;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String thingName;

    /** 检测项 */
    @Excel(name = "检测项")
    private String testItem;

    /** 检测值 */
    @Excel(name = "检测值")
    private String testValue;

    /** 显示顺序 */
    @Excel(name = "显示顺序")
    private Integer orderNum;

    /** 化验人员 */
    @Excel(name = "化验人员")
    private String testPerson;

    /** 化验时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "化验时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date testTime;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    //检化验批次号，化验单关联得到
    /** 化验批次号 */
    private String checkBillNo;
    public void setId(Long id) 
    {
        this.id = id;
    }
    /** 业务编码 */
    private String busiNo;
    //查询所需参数
    //化验时间范围
    private String testTimeRange;
    private String testTimeRangeStart;
    private String testTimeRangeEnd;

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
    public void setThingTypeId(Integer thingTypeId) 
    {
        this.thingTypeId = thingTypeId;
    }

    public Integer getThingTypeId() 
    {
        return thingTypeId;
    }
    public void setThingName(String thingName) 
    {
        this.thingName = thingName;
    }

    public String getThingName() 
    {
        return thingName;
    }
    public void setTestItem(String testItem) 
    {
        this.testItem = testItem;
    }

    public String getTestItem() 
    {
        return testItem;
    }
    public void setTestValue(String testValue) 
    {
        this.testValue = testValue;
    }

    public String getTestValue() 
    {
        return testValue;
    }
    public void setOrderNum(Integer orderNum) 
    {
        this.orderNum = orderNum;
    }

    public Integer getOrderNum() 
    {
        return orderNum;
    }
    public void setTestPerson(String testPerson) 
    {
        this.testPerson = testPerson;
    }

    public String getTestPerson() 
    {
        return testPerson;
    }
    public void setTestTime(Date testTime) 
    {
        this.testTime = testTime;
    }

    public Date getTestTime() 
    {
        return testTime;
    }

    public String getCheckBillNo() {
        return checkBillNo;
    }

    public void setCheckBillNo(String checkBillNo) {
        this.checkBillNo = checkBillNo;
    }

    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public String getTestTimeRange() {
        return testTimeRange;
    }

    public void setTestTimeRange(String testTimeRange) {
        this.testTimeRange = testTimeRange;
    }

    public String getTestTimeRangeStart() {
        return testTimeRangeStart;
    }

    public void setTestTimeRangeStart(String testTimeRangeStart) {
        this.testTimeRangeStart = testTimeRangeStart;
    }

    public String getTestTimeRangeEnd() {
        return testTimeRangeEnd;
    }

    public void setTestTimeRangeEnd(String testTimeRangeEnd) {
        this.testTimeRangeEnd = testTimeRangeEnd;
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
            .append("checkBillId", getCheckBillId())
            .append("thingTypeId", getThingTypeId())
            .append("thingName", getThingName())
            .append("testItem", getTestItem())
            .append("testValue", getTestValue())
            .append("orderNum", getOrderNum())
            .append("testPerson", getTestPerson())
            .append("testTime", getTestTime())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("checkBillNo", getCheckBillNo())
                .append("busiNo", getBusiNo())
            .toString();
    }
}
