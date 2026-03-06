package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 计量表历史数据补录对象 ems_energyhistoryrecord
 * 
 * @author chengp
 * @date 2025-07-09
 */
public class EmsEnergyhistoryrecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 0正在补录1补录成功2补录失败 */
    @Excel(name = "0正在补录1补录成功2补录失败")
    private Long blstate;

    /**  */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date stime;

    /**  */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date etime;

    /**  */
    @Excel(name = "")
    private String result;

    /**  */
    @Excel(name = "")
    private String meters;

    /**  */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date recordtime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setBlstate(Long blstate) 
    {
        this.blstate = blstate;
    }

    public Long getBlstate() 
    {
        return blstate;
    }
    public void setStime(Date stime) 
    {
        this.stime = stime;
    }

    public Date getStime() 
    {
        return stime;
    }
    public void setEtime(Date etime) 
    {
        this.etime = etime;
    }

    public Date getEtime() 
    {
        return etime;
    }
    public void setResult(String result) 
    {
        this.result = result;
    }

    public String getResult() 
    {
        return result;
    }
    public void setMeters(String meters) 
    {
        this.meters = meters;
    }

    public String getMeters() 
    {
        return meters;
    }
    public void setRecordtime(Date recordtime) 
    {
        this.recordtime = recordtime;
    }

    public Date getRecordtime() 
    {
        return recordtime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("blstate", getBlstate())
            .append("stime", getStime())
            .append("etime", getEtime())
            .append("result", getResult())
            .append("meters", getMeters())
            .append("recordtime", getRecordtime())
            .toString();
    }
}
