package com.fportal.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 历史数据曲线对象 ems_tag_history_trend
 *
 * @author zhouyh
 * @date 2025-07-17
 */
public class EmsTagRealTrend extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 源类型 */
   // @Excel(name = "源类型")
    private Long tagSourceType;

    /** 源点ID */
    @Excel(name = "源点ID")
    private Long tagId;

    /** 源点长名 */
    @Excel(name = "源点长名")
    private String longName;

    /** 源点描述 */
   // @Excel(name = "源点描述")
    private String tagDesc;

    /** 数据时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "数据时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date dataTime;

    /** 数据值 */
    @Excel(name = "数据值")
    private String dataValue;

    /** 质量戳 */
    @Excel(name = "质量戳")
    private Long dataQuantity;

    //查询所需参数
    //数据周期
    private Integer timeCycle;

    //点长名数组
    private String[] longNameArray;
    //点id数组
    private String[] tagIdArray;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date queryStartTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date queryEndTime;

    private Integer pageNum;

    private  Integer pageSize;


    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setTagSourceType(Long tagSourceType)
    {
        this.tagSourceType = tagSourceType;
    }

    public Long getTagSourceType()
    {
        return tagSourceType;
    }
    public void setTagId(Long tagId)
    {
        this.tagId = tagId;
    }

    public Long getTagId()
    {
        return tagId;
    }
    public void setLongName(String longName)
    {
        this.longName = longName;
    }

    public String getLongName()
    {
        return longName;
    }
    public void setTagDesc(String tagDesc)
    {
        this.tagDesc = tagDesc;
    }

    public String getTagDesc()
    {
        return tagDesc;
    }
    public void setDataTime(Date dataTime)
    {
        this.dataTime = dataTime;
    }

    public Date getDataTime()
    {
        return dataTime;
    }
    public void setDataValue(String dataValue)
    {
        this.dataValue = dataValue;
    }

    public String getDataValue()
    {
        return dataValue;
    }
    public void setDataQuantity(Long dataQuantity)
    {
        this.dataQuantity = dataQuantity;
    }

    public Long getDataQuantity()
    {
        return dataQuantity;
    }

    public Integer getTimeCycle() {
        return timeCycle;
    }

    public void setTimeCycle(Integer timeCycle) {
        this.timeCycle = timeCycle;
    }

    public String[] getLongNameArray() {
        return longNameArray;
    }

    public void setLongNameArray(String[] longNameArray) {
        this.longNameArray = longNameArray;
    }

    public Date getQueryStartTime() {
        return queryStartTime;
    }

    public void setQueryStartTime(Date queryStartTime) {
        this.queryStartTime = queryStartTime;
    }

    public Date getQueryEndTime() {
        return queryEndTime;
    }

    public void setQueryEndTime(Date queryEndTime) {
        this.queryEndTime = queryEndTime;
    }

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    public String[] getTagIdArray() {
        return tagIdArray;
    }

    public void setTagIdArray(String[] tagIdArray) {
        this.tagIdArray = tagIdArray;
    }
    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("tagSourceType", getTagSourceType())
                .append("tagId", getTagId())
                .append("longName", getLongName())
                .append("tagDesc", getTagDesc())
                .append("dataTime", getDataTime())
                .append("dataValue", getDataValue())
                .append("dataQuantity", getDataQuantity())
                .toString();
    }
}
