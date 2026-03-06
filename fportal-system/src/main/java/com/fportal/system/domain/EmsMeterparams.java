package com.fportal.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 仪表参数对象 ems_meterparams
 * 
 * @author zhouyh
 * @date 2025-04-29
 */
public class EmsMeterparams extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增ID */
    private Long id;

    /** 计量表编号 */
    @Excel(name = "计量表编号")
    private Long meterid;

    /** 参数编码 */
    @Excel(name = "参数编码")
    private String paramcode;

    /** 参数说明 */
    @Excel(name = "参数说明")
    private String paramcaption;

    /** 参数类型 */
    @Excel(name = "参数类型")
    private Long paramtype;

    /** 参数点长名 */
    @Excel(name = "参数点长名")
    private String paramlongname;

    /** 参数状态 */
    @Excel(name = "参数状态")
    private Long paramstate;

    /** 状态说明 */
    @Excel(name = "状态说明")
    private String stateremark;

    /** 离线检测类型 */
    @Excel(name = "离线检测类型")
    private Long offlinechecklevel;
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

    //多个仪表的ids
    private  String meteridString;

    public Long getId() 
    {
        return id;
    }
    public void setMeterid(Long meterid) 
    {
        this.meterid = meterid;
    }

    public Long getMeterid() 
    {
        return meterid;
    }
    public void setParamcode(String paramcode) 
    {
        this.paramcode = paramcode;
    }

    public String getParamcode() 
    {
        return paramcode;
    }
    public void setParamcaption(String paramcaption) 
    {
        this.paramcaption = paramcaption;
    }

    public String getParamcaption() 
    {
        return paramcaption;
    }
    public void setParamtype(Long paramtype) 
    {
        this.paramtype = paramtype;
    }

    public Long getParamtype() 
    {
        return paramtype;
    }
    public void setParamlongname(String paramlongname) 
    {
        this.paramlongname = paramlongname;
    }

    public String getParamlongname() 
    {
        return paramlongname;
    }
    public void setParamstate(Long paramstate) 
    {
        this.paramstate = paramstate;
    }

    public Long getParamstate() 
    {
        return paramstate;
    }
    public void setStateremark(String stateremark) 
    {
        this.stateremark = stateremark;
    }

    public String getStateremark() 
    {
        return stateremark;
    }
    public void setOfflinechecklevel(Long offlinechecklevel) 
    {
        this.offlinechecklevel = offlinechecklevel;
    }

    public Long getOfflinechecklevel() 
    {
        return offlinechecklevel;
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

    public String getMeteridString() {
        return meteridString;
    }

    public void setMeteridString(String meteridString) {
        this.meteridString = meteridString;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("meterid", getMeterid())
            .append("paramcode", getParamcode())
            .append("paramcaption", getParamcaption())
            .append("paramtype", getParamtype())
            .append("paramlongname", getParamlongname())
            .append("paramstate", getParamstate())
            .append("stateremark", getStateremark())
            .append("offlinechecklevel", getOfflinechecklevel())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
