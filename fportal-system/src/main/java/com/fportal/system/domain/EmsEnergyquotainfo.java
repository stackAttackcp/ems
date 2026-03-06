package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 能源定额管理对象 ems_energyquotainfo
 * 
 * @author chengp
 * @date 2025-07-29
 */
public class EmsEnergyquotainfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 节点ID */
    @Excel(name = "节点ID")
    private Long calctorid;
    /** 节点 */
    @Excel(name = "统计节点")
    private String deptName;
    /** 产品编号 */
    @Excel(name = "产品编号")
    private Long producttypeid;
    @Excel(name = "产品名称")
    private String producttype;
    /** 能源编号 */
    @Excel(name = "能源编号")
    private Long energyid;
    /** 能源名称 */
    @Excel(name = "能源名称")
    private String energyname;
    /** 能源用途ID */
    @Excel(name = "能源用途ID")
    private Long energyusetypeid;
    @Excel(name = "能源用途")
    private String energyusetype;

    /** 定额值（实物） */
    @Excel(name = "定额值", readConverterExp = "实=物")
    private Double quotavalue;

    /** 启用状态 */
    @Excel(name = "启用状态")
    private Long state;

    /** 折标煤系数 */
    @Excel(name = "折标煤系数")
    private Double energycoal;

    /** 计量单位编号 */
    @Excel(name = "计量单位编号")
    private Long unitid;
    @Excel(name = "单位名称")
    private String unittype;
    /** 计算方式(0不计算1加-1减) */
    @Excel(name = "计算方式(0不计算1加-1减)")
    private Long calcmode;

    /** 计算系数 */
    @Excel(name = "计算系数")
    private BigDecimal calcratio;

    /** 报警类型（0，不报警；1，百分比报警；2，限值报警） */
    @Excel(name = "报警类型", readConverterExp = "0=，不报警；1，百分比报警；2，限值报警")
    private Long alarmtype;

    /** 高级报警值 */
    @Excel(name = "高级报警值")
    private Double alarmvalue2;

    /** 普通报警值 */
    @Excel(name = "普通报警值")
    private Double alarmvalue1;
//    @Excel(name = "节点ID数组")
//    private Long[] calctorids;
//
//    public Long[] getCalctorids() {
//        return calctorids;
//    }
//
//    public void setCalctorids(Long[] calctorids) {
//        this.calctorids = calctorids;
//    }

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

    public Double getQuotavalue() {
        return quotavalue;
    }

    public void setQuotavalue(Double quotavalue) {
        this.quotavalue = quotavalue;
    }

    public Long getState() {
        return state;
    }

    public void setState(Long state) {
        this.state = state;
    }

    public Double getEnergycoal() {
        return energycoal;
    }

    public void setEnergycoal(Double energycoal) {
        this.energycoal = energycoal;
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

    public Long getAlarmtype() {
        return alarmtype;
    }

    public void setAlarmtype(Long alarmtype) {
        this.alarmtype = alarmtype;
    }

    public Double getAlarmvalue2() {
        return alarmvalue2;
    }

    public void setAlarmvalue2(Double alarmvalue2) {
        this.alarmvalue2 = alarmvalue2;
    }

    public Double getAlarmvalue1() {
        return alarmvalue1;
    }

    public void setAlarmvalue1(Double alarmvalue1) {
        this.alarmvalue1 = alarmvalue1;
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
        return "EmsEnergyquotainfo{" +
                "id=" + id +
                ", calctorid=" + calctorid +
                ", deptName='" + deptName + '\'' +
                ", producttypeid=" + producttypeid +
                ", producttype='" + producttype + '\'' +
                ", energyid=" + energyid +
                ", energyname='" + energyname + '\'' +
                ", energyusetypeid=" + energyusetypeid +
                ", energyusetype='" + energyusetype + '\'' +
                ", quotavalue=" + quotavalue +
                ", state=" + state +
                ", energycoal=" + energycoal +
                ", unitid=" + unitid +
                ", unittype='" + unittype + '\'' +
                ", calcmode=" + calcmode +
                ", calcratio=" + calcratio +
                ", alarmtype=" + alarmtype +
                ", alarmvalue2=" + alarmvalue2 +
                ", alarmvalue1=" + alarmvalue1 +
                '}';
    }
}
