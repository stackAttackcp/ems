package com.fportal.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 能耗指标月数据对象 ems_energymonthquotadata
 * 
 * @author chengp
 * @date 2025-07-30
 */
public class EmsEnergymonthquotadata extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 节点 */
    @Excel(name = "节点")
    private Long calctorid;
    @Excel(name = "统计节点")
    private String deptName;
    /** 指标类型 */
    @Excel(name = "指标类型")
    private Long quotatype;

    /** 产品编号 */
    @Excel(name = "产品编号")
    private Long producttypeid;
    @Excel(name = "产品名称")
    private String producttype;
    /** 能源编号 */
    @Excel(name = "能源编号")
    private Long energyid;
    @Excel(name = "能源名称")
    private String energyname;
    /** 能源用途 */
    @Excel(name = "能源用途")
    private Long energyusetypeid;
    @Excel(name = "能源用途")
    private String energyusetype;
    /** 数据月份 */
    @Excel(name = "数据月份")
    private Integer reportmonth;

    /** 能耗定额值 */
    @Excel(name = "能耗定额值")
    private Double quotavalue;

    /** 能耗量 */
    @Excel(name = "能耗量")
    private Double org1;

    /** 产量 */
    @Excel(name = "产量")
    private Double org2;

    /** 能耗指标值 */
    @Excel(name = "能耗指标值")
    private Double quantity;

    /** 折标煤系数 */
    @Excel(name = "折标煤系数")
    private Double energycoal;

    /** 计算标志 */
    @Excel(name = "计算标志")
    private Long calstate;

    /** 产品产量记录编号 */
    @Excel(name = "产品产量记录编号")
    private Long pid;

    /** 能耗报表记录编号 */
    @Excel(name = "能耗报表记录编号")
    private Long eid;

    /** 计量单位编号 */
    @Excel(name = "计量单位编号")
    private Long unitid;
    @Excel(name = "单位名称")
    private String unittype;
    /** 计算方式 */
    @Excel(name = "计算方式")
    private Long calcmode;

    /** 计算系数 */
    @Excel(name = "计算系数")
    private BigDecimal calcratio;
    /** 数据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatetime;
    /** 是否主产品 */
    @Excel(name = "是否主产品")
    private Long ismainproduct;
    //月份开始时间
    private String reportstart;
    //月份结束时间
    private String reportend;
    @Excel(name = "能源ID数组")
    private String[] energyids;
    @Excel(name = "P单位名称")
    private String UnitName;
    public String[] getEnergyids() {
        return energyids;
    }

    public void setEnergyids(String[] energyids) {
        this.energyids = energyids;
    }

    public String getUnitName() {
        return UnitName;
    }

    public void setUnitName(String unitName) {
        UnitName = unitName;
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
    public void setQuotatype(Long quotatype) 
    {
        this.quotatype = quotatype;
    }

    public Long getQuotatype() 
    {
        return quotatype;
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
    public void setReportmonth(Integer reportmonth) 
    {
        this.reportmonth = reportmonth;
    }

    public Integer getReportmonth() 
    {
        return reportmonth;
    }


    public Long getCalstate() 
    {
        return calstate;
    }
    public void setPid(Long pid) 
    {
        this.pid = pid;
    }

    public Long getPid() 
    {
        return pid;
    }
    public void setEid(Long eid) 
    {
        this.eid = eid;
    }

    public Long getEid() 
    {
        return eid;
    }
    public void setUnitid(Long unitid) 
    {
        this.unitid = unitid;
    }

    public Long getUnitid() 
    {
        return unitid;
    }
    public void setCalcmode(Long calcmode) 
    {
        this.calcmode = calcmode;
    }

    public Long getCalcmode() 
    {
        return calcmode;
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

    public Double getQuotavalue() {
        return quotavalue;
    }

    public void setQuotavalue(Double quotavalue) {
        this.quotavalue = quotavalue;
    }

    public Double getOrg1() {
        return org1;
    }

    public void setOrg1(Double org1) {
        this.org1 = org1;
    }

    public Double getOrg2() {
        return org2;
    }

    public void setOrg2(Double org2) {
        this.org2 = org2;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getEnergycoal() {
        return energycoal;
    }

    public void setEnergycoal(Double energycoal) {
        this.energycoal = energycoal;
    }

    public void setCalstate(Long calstate) {
        this.calstate = calstate;
    }

    public String getUnittype() {
        return unittype;
    }

    public void setUnittype(String unittype) {
        this.unittype = unittype;
    }

    public BigDecimal getCalcratio() {
        return calcratio;
    }

    public void setCalcratio(BigDecimal calcratio) {
        this.calcratio = calcratio;
    }

    public Date getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(Date updatetime) {
        this.updatetime = updatetime;
    }

    public Long getIsmainproduct() {
        return ismainproduct;
    }

    public void setIsmainproduct(Long ismainproduct) {
        this.ismainproduct = ismainproduct;
    }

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

    @Override
    public String toString() {
        return "EmsEnergymonthquotadata{" +
                "id=" + id +
                ", calctorid=" + calctorid +
                ", deptName='" + deptName + '\'' +
                ", quotatype=" + quotatype +
                ", producttypeid=" + producttypeid +
                ", producttype='" + producttype + '\'' +
                ", energyid=" + energyid +
                ", energyname='" + energyname + '\'' +
                ", energyusetypeid=" + energyusetypeid +
                ", energyusetype='" + energyusetype + '\'' +
                ", reportmonth=" + reportmonth +
                ", quotavalue=" + quotavalue +
                ", org1=" + org1 +
                ", org2=" + org2 +
                ", quantity=" + quantity +
                ", energycoal=" + energycoal +
                ", calstate=" + calstate +
                ", pid=" + pid +
                ", eid=" + eid +
                ", unitid=" + unitid +
                ", unittype='" + unittype + '\'' +
                ", calcmode=" + calcmode +
                ", calcratio=" + calcratio +
                ", updatetime=" + updatetime +
                ", ismainproduct=" + ismainproduct +
                ", reportstart='" + reportstart + '\'' +
                ", reportend='" + reportend + '\'' +
                '}';
    }
}
