package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 能耗指标日报警记录对象 ems_energydunitusingalarm
 * 
 * @author chengp
 * @date 2025-07-30
 */
public class EmsEnergydunitusingalarm extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 节点 */
    @Excel(name = "节点")
    private Long calctorid;
    @Excel(name = "统计节点")
    private String deptName;
    /** 产品 */
    @Excel(name = "产品ID")
    private Long producttypeid;
    @Excel(name = "产品名称")
    private String producttype;
    /** 能源 */
    @Excel(name = "能源ID")
    private Long energyid;
    @Excel(name = "能源名称")
    private String energyname;
    /** 能源用途 */
    @Excel(name = "能源用途ID")
    private Long energyusetypeid;
    @Excel(name = "能源用途")
    private String energyusetype;
    /** 数据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "数据日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportdate;

    /** 报警时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报警时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date alarmdate;

    /** 报警类型 */
    @Excel(name = "报警类型")
    private Long alarmtype;

    /** 报警状态 */
    @Excel(name = "报警状态")
    private Long alarmstate;

    /** 报警等级 */
    @Excel(name = "报警等级")
    private Long alarmlevel;

    /** 定额值 */
    @Excel(name = "定额值")
    private Double quotavalue;

    /** 报警限值 */
    @Excel(name = "报警限值")
    private Double alarmlimitvalue;

    /** 报警值 */
    @Excel(name = "报警值")
    private Double alarmvalue;

    /** 报警信息 */
    @Excel(name = "报警信息")
    private String alarminfo;
    //月份开始时间
    private String reportstart;
    //月份结束时间
    private String reportend;

    public String getReportstart() {
        return reportstart;
    }

    public void setReportstart(String reportstart) {
        this.reportstart = reportstart;
    }

    public String getReportend() {
        return reportend;
    }

    public void setReportend(String reportend) {
        this.reportend = reportend;
    }
    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setCalctorid(Long calctorid) 
    {
        this.calctorid = calctorid;
    }

    public Long getCalctorid() 
    {
        return calctorid;
    }
    public void setProducttypeid(Long producttypeid) 
    {
        this.producttypeid = producttypeid;
    }

    public Long getProducttypeid() 
    {
        return producttypeid;
    }
    public void setEnergyid(Long energyid) 
    {
        this.energyid = energyid;
    }

    public Long getEnergyid() 
    {
        return energyid;
    }
    public void setEnergyusetypeid(Long energyusetypeid) 
    {
        this.energyusetypeid = energyusetypeid;
    }

    public Long getEnergyusetypeid() 
    {
        return energyusetypeid;
    }
    public void setReportdate(Date reportdate) 
    {
        this.reportdate = reportdate;
    }

    public Date getReportdate() 
    {
        return reportdate;
    }
    public void setAlarmdate(Date alarmdate) 
    {
        this.alarmdate = alarmdate;
    }

    public Date getAlarmdate() 
    {
        return alarmdate;
    }
    public void setAlarmtype(Long alarmtype) 
    {
        this.alarmtype = alarmtype;
    }

    public Long getAlarmtype() 
    {
        return alarmtype;
    }
    public void setAlarmstate(Long alarmstate) 
    {
        this.alarmstate = alarmstate;
    }

    public Long getAlarmstate() 
    {
        return alarmstate;
    }
    public void setAlarmlevel(Long alarmlevel) 
    {
        this.alarmlevel = alarmlevel;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getProducttype() {
        return producttype;
    }

    public void setProducttype(String producttype) {
        this.producttype = producttype;
    }

    public String getEnergyname() {
        return energyname;
    }

    public void setEnergyname(String energyname) {
        this.energyname = energyname;
    }

    public String getEnergyusetype() {
        return energyusetype;
    }

    public void setEnergyusetype(String energyusetype) {
        this.energyusetype = energyusetype;
    }

    public Long getAlarmlevel() {
        return alarmlevel;
    }

    public Double getQuotavalue() {
        return quotavalue;
    }

    public void setQuotavalue(Double quotavalue) {
        this.quotavalue = quotavalue;
    }

    public Double getAlarmlimitvalue() {
        return alarmlimitvalue;
    }

    public void setAlarmlimitvalue(Double alarmlimitvalue) {
        this.alarmlimitvalue = alarmlimitvalue;
    }

    public Double getAlarmvalue() {
        return alarmvalue;
    }

    public void setAlarmvalue(Double alarmvalue) {
        this.alarmvalue = alarmvalue;
    }

    public void setAlarminfo(String alarminfo) {
        this.alarminfo = alarminfo;
    }

    public String getAlarminfo()
    {
        return alarminfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("calctorid", getCalctorid())
            .append("producttypeid", getProducttypeid())
            .append("energyid", getEnergyid())
            .append("energyusetypeid", getEnergyusetypeid())
            .append("reportdate", getReportdate())
            .append("alarmdate", getAlarmdate())
            .append("alarmtype", getAlarmtype())
            .append("alarmstate", getAlarmstate())
            .append("alarmlevel", getAlarmlevel())
            .append("quotavalue", getQuotavalue())
            .append("alarmlimitvalue", getAlarmlimitvalue())
            .append("alarmvalue", getAlarmvalue())
            .append("remark", getRemark())
            .append("alarminfo", getAlarminfo())
            .toString();
    }
}
