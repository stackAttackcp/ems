package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * SCADA数据转储配置对象 ems_datatoscada
 * 
 * @author chengp
 * @date 2025-08-20
 */
public class EmsDatatoscada extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 点位ID */
    @Excel(name = "点位ID")
    private Long sysTagId;
    /** 点长名 */
    @Excel(name = "点长名")
    private String longName;

    /** 点描述 */
    @Excel(name = "点描述")
    private String tagDesc;
    /** 源点状态 */
    @Excel(name = "源点状态")
    private Long sourceTagState;
    /** 站点数据key */
    @Excel(name = "站点数据key")
    private String stationKey;

    /** 点位地址编号 */
    @Excel(name = "点位地址编号")
    private Long paraNo;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setSysTagId(Long sysTagId) 
    {
        this.sysTagId = sysTagId;
    }

    public Long getSysTagId() 
    {
        return sysTagId;
    }
    public void setStationKey(String stationKey) 
    {
        this.stationKey = stationKey;
    }

    public String getStationKey() 
    {
        return stationKey;
    }
    public void setParaNo(Long paraNo) 
    {
        this.paraNo = paraNo;
    }

    public Long getParaNo() 
    {
        return paraNo;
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

    public Long getSourceTagState() {
        return sourceTagState;
    }

    public void setSourceTagState(Long sourceTagState) {
        this.sourceTagState = sourceTagState;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("sysTagId", getSysTagId())
            .append("stationKey", getStationKey())
            .append("paraNo", getParaNo())
            .toString();
    }
}
