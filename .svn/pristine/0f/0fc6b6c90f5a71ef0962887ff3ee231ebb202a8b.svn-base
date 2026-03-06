package com.fportal.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 能耗指标日数据对象 ems_energydayquotadata
 * 
 * @author chengp
 * @date 2025-07-29
 */
public class EmsEnergydayquotadata extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID  */
    private Long id;

    /** 节点ID */
    @Excel(name = "节点ID")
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
    /** 能源用途ID */
    @Excel(name = "能源用途ID")
    private Long energyusetypeid;
    @Excel(name = "能源用途")
    private String energyusetype;
    /** 数据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "数据日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportdate;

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
    @Excel(name = "P单位名称")
    private String UnitName;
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
    public void setReportdate(Date reportdate) 
    {
        this.reportdate = reportdate;
    }

    public Date getReportdate() {
        return reportdate;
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

    public Long getCalstate() {
        return calstate;
    }

    public void setCalstate(Long calstate) {
        this.calstate = calstate;
    }

    public Long getPid() {
        return pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }

    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }

    public Long getUnitid() {
        return unitid;
    }

    public void setUnitid(Long unitid) {
        this.unitid = unitid;
    }

    public Long getCalcmode() {
        return calcmode;
    }

    public void setCalcmode(Long calcmode) {
        this.calcmode = calcmode;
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

    public String getUnittype() {
        return unittype;
    }

    public void setUnittype(String unittype) {
        this.unittype = unittype;
    }

    @Override
    public String toString() {
        return "EmsEnergydayquotadata{" +
                "id=" + id +
                ", calctorid=" + calctorid +
                ", quotatype=" + quotatype +
                ", producttypeid=" + producttypeid +
                ", energyid=" + energyid +
                ", energyusetypeid=" + energyusetypeid +
                ", reportdate=" + reportdate +
                ", quotavalue=" + quotavalue +
                ", org1=" + org1 +
                ", org2=" + org2 +
                ", quantity=" + quantity +
                ", energycoal=" + energycoal +
                ", calstate=" + calstate +
                ", pid=" + pid +
                ", eid=" + eid +
                ", unitid=" + unitid +
                ", calcmode=" + calcmode +
                ", calcratio=" + calcratio +
                ", updatetime=" + updatetime +
                ", ismainproduct=" + ismainproduct +
                '}';
    }
}
