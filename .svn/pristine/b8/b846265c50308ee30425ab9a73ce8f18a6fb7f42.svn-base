package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 实时报警对象 ems_tag_alarm_real
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
public class EmsTagAlarmReal extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 点位id */
    @Excel(name = "点位id")
    private Long tagInfoId;

    /** 报警等级 */
    @Excel(name = "报警等级")
    private Long alarmLevel;

    /** 规则类型 */
    @Excel(name = "规则类型")
    private Long ruleTypeId;

    /** 下限值 */
    @Excel(name = "下限值")
    private String lLimitVal;

    /** 上限值 */
    @Excel(name = "上限值")
    private String upLimitVal;

    /** 报警状态 */
    @Excel(name = "报警状态")
    private Long alarmState;
    /** 规则值 */
    @Excel(name = "规则值")
    private String ruleVal;
    /** 报警值 */
    @Excel(name = "报警值")
    private String alarmValue;

    /** 规则描述 */
    @Excel(name = "规则描述")
    private String ruleDesc;

    /** 报警信息 */
    @Excel(name = "报警信息")
    private String alarmMsg;

    /** 报警质量戳 */
    @Excel(name = "报警质量戳")
    private Long alarmQuantity;

    /** 报警开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报警开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date alarmStartTime;

    /** 恢复值 */
    @Excel(name = "恢复值")
    private String recoveryValue;

    /** 报警恢复时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报警恢复时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date recoveryTime;

    /** 确认时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "确认时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date ackTime;

    /** 确认人 */
    @Excel(name = "确认人")
    private String ackUser;

    /** 确认值 */
    @Excel(name = "确认值")
    private String ackValue;

    /** 确认状态 */
    @Excel(name = "确认状态")
    private Long ackState;

    //拓展参数
    /** 点ID */
    @Excel(name = "源点ID")
    private Long tagId;

    /** 点长名 */
    @Excel(name = "点名称")
    private String longName;

    /** 点描述 */
    @Excel(name = "点描述")
    private String tagDesc;
    /** 数据类型 */
    @Excel(name = "数据类型")
    private Long dataType;

    //实时报警确认所需ids
    Long[] ids;
    private String alarmStartTimeRange;
    private Date alarmStartTimeStart;
    private Date alarmStartTimeEnd;

    private String ackTimeRange;
    private Date ackTimeStart;
    private Date ackTimeEnd;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTagInfoId(Long tagInfoId) 
    {
        this.tagInfoId = tagInfoId;
    }

    public Long getTagInfoId() 
    {
        return tagInfoId;
    }
    public void setAlarmLevel(Long alarmLevel) 
    {
        this.alarmLevel = alarmLevel;
    }

    public Long getAlarmLevel() 
    {
        return alarmLevel;
    }
    public void setRuleTypeId(Long ruleTypeId) 
    {
        this.ruleTypeId = ruleTypeId;
    }

    public String getRuleVal() {
        return ruleVal;
    }

    public void setRuleVal(String ruleVal) {
        this.ruleVal = ruleVal;
    }

    public Long getRuleTypeId()
    {
        return ruleTypeId;
    }
    public void setlLimitVal(String lLimitVal) 
    {
        this.lLimitVal = lLimitVal;
    }

    public String getlLimitVal() 
    {
        return lLimitVal;
    }
    public void setUpLimitVal(String upLimitVal) 
    {
        this.upLimitVal = upLimitVal;
    }

    public String getUpLimitVal() 
    {
        return upLimitVal;
    }
    public void setAlarmState(Long alarmState) 
    {
        this.alarmState = alarmState;
    }

    public Long getAlarmState() 
    {
        return alarmState;
    }
    public void setAlarmValue(String alarmValue) 
    {
        this.alarmValue = alarmValue;
    }

    public String getAlarmValue() 
    {
        return alarmValue;
    }
    public void setRuleDesc(String ruleDesc) 
    {
        this.ruleDesc = ruleDesc;
    }

    public String getRuleDesc() 
    {
        return ruleDesc;
    }
    public void setAlarmMsg(String alarmMsg) 
    {
        this.alarmMsg = alarmMsg;
    }

    public String getAlarmMsg() 
    {
        return alarmMsg;
    }
    public void setAlarmQuantity(Long alarmQuantity) 
    {
        this.alarmQuantity = alarmQuantity;
    }

    public Long getAlarmQuantity() 
    {
        return alarmQuantity;
    }
    public void setAlarmStartTime(Date alarmStartTime) 
    {
        this.alarmStartTime = alarmStartTime;
    }

    public Date getAlarmStartTime() 
    {
        return alarmStartTime;
    }
    public void setRecoveryValue(String recoveryValue) 
    {
        this.recoveryValue = recoveryValue;
    }

    public String getRecoveryValue() 
    {
        return recoveryValue;
    }
    public void setRecoveryTime(Date recoveryTime) 
    {
        this.recoveryTime = recoveryTime;
    }

    public Date getRecoveryTime() 
    {
        return recoveryTime;
    }
    public void setAckTime(Date ackTime) 
    {
        this.ackTime = ackTime;
    }

    public Date getAckTime() 
    {
        return ackTime;
    }
    public void setAckUser(String ackUser) 
    {
        this.ackUser = ackUser;
    }

    public String getAckUser() 
    {
        return ackUser;
    }
    public void setAckValue(String ackValue) 
    {
        this.ackValue = ackValue;
    }

    public String getAckValue() 
    {
        return ackValue;
    }
    public void setAckState(Long ackState) 
    {
        this.ackState = ackState;
    }

    public Long getAckState() 
    {
        return ackState;
    }

    public Long getTagId() {
        return tagId;
    }

    public void setTagId(Long tagId) {
        this.tagId = tagId;
    }

    public String getLongName() {
        return longName;
    }

    public void setLongName(String longName) {
        this.longName = longName;
    }

    public String getTagDesc() {
        return tagDesc;
    }

    public void setTagDesc(String tagDesc) {
        this.tagDesc = tagDesc;
    }

    public Long getDataType() {
        return dataType;
    }

    public void setDataType(Long dataType) {
        this.dataType = dataType;
    }

    public Long[] getIds() {
        return ids;
    }

    public void setIds(Long[] ids) {
        this.ids = ids;
    }

    public String getAlarmStartTimeRange() {
        return alarmStartTimeRange;
    }

    public void setAlarmStartTimeRange(String alarmStartTimeRange) {
        this.alarmStartTimeRange = alarmStartTimeRange;
    }

    public Date getAlarmStartTimeStart() {
        return alarmStartTimeStart;
    }

    public void setAlarmStartTimeStart(Date alarmStartTimeStart) {
        this.alarmStartTimeStart = alarmStartTimeStart;
    }

    public Date getAlarmStartTimeEnd() {
        return alarmStartTimeEnd;
    }

    public void setAlarmStartTimeEnd(Date alarmStartTimeEnd) {
        this.alarmStartTimeEnd = alarmStartTimeEnd;
    }

    public String getAckTimeRange() {
        return ackTimeRange;
    }

    public void setAckTimeRange(String ackTimeRange) {
        this.ackTimeRange = ackTimeRange;
    }

    public Date getAckTimeStart() {
        return ackTimeStart;
    }

    public void setAckTimeStart(Date ackTimeStart) {
        this.ackTimeStart = ackTimeStart;
    }

    public Date getAckTimeEnd() {
        return ackTimeEnd;
    }

    public void setAckTimeEnd(Date ackTimeEnd) {
        this.ackTimeEnd = ackTimeEnd;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tagInfoId", getTagInfoId())
            .append("alarmLevel", getAlarmLevel())
                .append("ruleTypeId", getRuleTypeId())
                .append("ruleVal", getRuleVal())
            .append("lLimitVal", getlLimitVal())
            .append("upLimitVal", getUpLimitVal())
            .append("alarmState", getAlarmState())
            .append("alarmValue", getAlarmValue())
            .append("ruleDesc", getRuleDesc())
            .append("alarmMsg", getAlarmMsg())
            .append("alarmQuantity", getAlarmQuantity())
            .append("alarmStartTime", getAlarmStartTime())
            .append("recoveryValue", getRecoveryValue())
            .append("recoveryTime", getRecoveryTime())
            .append("ackTime", getAckTime())
            .append("ackUser", getAckUser())
            .append("ackValue", getAckValue())
            .append("remark", getRemark())
            .append("ackState", getAckState())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
