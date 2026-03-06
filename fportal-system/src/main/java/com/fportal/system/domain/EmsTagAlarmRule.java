package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 点位报警规则对象 ems_tag_alarm_rule
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
public class EmsTagAlarmRule extends BaseEntity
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

    /** 规则值 */
    @Excel(name = "规则值")
    private String ruleVal;

    /** 低低报警限值 */
    @Excel(name = "低低报警限值")
    private String llLimitVal;

    /** 低报警限值 */
    @Excel(name = "低报警限值")
    private String lLimitVal;

    /** 高报限值 */
    @Excel(name = "高报限值")
    private String upLimitVal;

    /** 高高报限值 */
    @Excel(name = "高高报限值")
    private String upUpLimitVal;

    /** 小数位数 */
    @Excel(name = "小数位数")
    private Long decimalPlace;

    /** 规则状态 */
    @Excel(name = "规则状态")
    private Long ruleState;

    /** 规则描述 */
    @Excel(name = "规则描述")
    private String ruleDesc;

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

    //点位源类型
    private Long tagSourceType;
    //父节点id
    private Long parentId;
    //查询所用 源父id或者源点位id
    private Long parentIdOrTagId;
    //批量更改状态所需参数,多id数组
    private Long[] ids;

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

    public Long getRuleTypeId() 
    {
        return ruleTypeId;
    }
    public void setRuleVal(String ruleVal) 
    {
        this.ruleVal = ruleVal;
    }

    public String getRuleVal() 
    {
        return ruleVal;
    }
    public void setLlLimitVal(String llLimitVal) 
    {
        this.llLimitVal = llLimitVal;
    }

    public String getLlLimitVal() 
    {
        return llLimitVal;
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
    public void setUpUpLimitVal(String upUpLimitVal) 
    {
        this.upUpLimitVal = upUpLimitVal;
    }

    public String getUpUpLimitVal() 
    {
        return upUpLimitVal;
    }
    public void setDecimalPlace(Long decimalPlace) 
    {
        this.decimalPlace = decimalPlace;
    }

    public Long getDecimalPlace() 
    {
        return decimalPlace;
    }
    public void setRuleState(Long ruleState) 
    {
        this.ruleState = ruleState;
    }

    public Long getRuleState() 
    {
        return ruleState;
    }
    public void setRuleDesc(String ruleDesc) 
    {
        this.ruleDesc = ruleDesc;
    }

    public String getRuleDesc() 
    {
        return ruleDesc;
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

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Long getTagSourceType() {
        return tagSourceType;
    }

    public void setTagSourceType(Long tagSourceType) {
        this.tagSourceType = tagSourceType;
    }

    public Long getParentIdOrTagId() {
        return parentIdOrTagId;
    }

    public void setParentIdOrTagId(Long parentIdOrTagId) {
        this.parentIdOrTagId = parentIdOrTagId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tagInfoId", getTagInfoId())
            .append("alarmLevel", getAlarmLevel())
            .append("ruleTypeId", getRuleTypeId())
            .append("ruleVal", getRuleVal())
            .append("llLimitVal", getLlLimitVal())
            .append("lLimitVal", getlLimitVal())
            .append("upLimitVal", getUpLimitVal())
            .append("upUpLimitVal", getUpUpLimitVal())
            .append("decimalPlace", getDecimalPlace())
            .append("ruleState", getRuleState())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("ruleDesc", getRuleDesc())
            .toString();
    }
}
