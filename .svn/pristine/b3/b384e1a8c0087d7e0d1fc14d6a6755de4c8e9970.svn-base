package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 统计节点日能耗对象 ems_calctorenergydaydata
 * 
 * @author chengp
 * @date 2025-06-26
 */
public class EmsCalctorenergydaydata extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增ID */
    private Long id;

    /** 节点ID */
    @Excel(name = "节点ID")
    private Integer calctorid;
    /** 节点 */
    @Excel(name = "统计节点")
    private String deptName;
    /** 报表日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报表日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportday;

    /** 能源ID */
    @Excel(name = "能源ID")
    private String energyid;
    /** 能源名称 */
    @Excel(name = "能源名称")
    private String energyname;
    /** 能源用途ID */
    @Excel(name = "能源用途ID")
    private String energyusetypeid;
    /** 能源名称 */
    @Excel(name = "能源用途")
    private String energyusetype;
    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date starttime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endtime;

    /** 计算用量 */
    @Excel(name = "计算用量")
    private Double calcquantity;

    /** 确定用量 */
    @Excel(name = "确定用量")
    private Double quantity;

    /** 计量单位 */
    @Excel(name = "计量单位")
    private String unitid;
    @Excel(name = "单位名称")
    private String unittype;
    /** 数据状态 */
    @Excel(name = "数据状态")
    private Integer datastate;

    /** 状态备注 */
    @Excel(name = "状态备注")
    private String stateremark;

    /** 数据锁定 */
    @Excel(name = "数据锁定")
    private Integer islocked;

    /** 锁定时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "锁定时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date lockedtime;

    /** 最后修改人 */
    @Excel(name = "最后修改人")
    private String modifyuserame;

    /** 最后修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最后修改时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date modifytime;

    /** 是否节点计算 */
    @Excel(name = "是否节点计算")
    private Integer isnormcalc;

    /** 节点计算时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "节点计算时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date normcalctime;

    /** 数据来源(0公式计算，1累计) */
    @Excel(name = "数据来源(0公式计算，1累计)")
    private Long datasource;

    /** 折标系数 */
    @Excel(name = "折标系数")
    private Double energycoal;

    /** 是否指标计算0未计算1已计算 */
    @Excel(name = "是否指标计算0未计算1已计算")
    private Long isquotacalc;

    @Excel(name = "能源ID数组")
    private String[] energyids;
    @Excel(name = "节点ID数组")
    private String[] calctorids;
    private String reportdayrange;
    //月份开始时间
    private String reportdaystart;
    //月份结束时间
    private String reportdayend;

    /** 折标用量*/
    @Excel(name = "折标用量")
    private Double coalQuantity;

    public Double getCoalQuantity() {
        return coalQuantity;
    }

    public void setCoalQuantity(Double coalQuantity) {
        this.coalQuantity = coalQuantity;
    }

    public Double getEnergycoal() {
        return energycoal;
    }

    public Long getIsquotacalc() {
        return isquotacalc;
    }

    public void setIsquotacalc(Long isquotacalc) {
        this.isquotacalc = isquotacalc;
    }

    public void setEnergycoal(Double energycoal) {
        this.energycoal = energycoal;
    }
    public String[] getEnergyids() {
        return energyids;
    }

    public void setEnergyids(String[] energyids) {
        this.energyids = energyids;
    }

    public String[] getCalctorids() {
        return calctorids;
    }

    public void setCalctorids(String[] calctorids) {
        this.calctorids = calctorids;
    }

    public String getReportdayrange() {
        return reportdayrange;
    }

    public void setReportdayrange(String reportdayrange) {
        this.reportdayrange = reportdayrange;
    }

    public String getReportdaystart() {
        return reportdaystart;
    }

    public void setReportdaystart(String reportdaystart) {
        this.reportdaystart = reportdaystart;
    }

    public String getReportdayend() {
        return reportdayend;
    }

    public void setReportdayend(String reportdayend) {
        this.reportdayend = reportdayend;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public Integer getCalctorid() {
        return calctorid;
    }

    public void setCalctorid(Integer calctorid) {
        this.calctorid = calctorid;
    }

    public void setReportday(Date reportday)
    {
        this.reportday = reportday;
    }

    public Date getReportday() 
    {
        return reportday;
    }
    public void setEnergyid(String energyid) 
    {
        this.energyid = energyid;
    }

    public String getEnergyid() 
    {
        return energyid;
    }
    public void setEnergyusetypeid(String energyusetypeid) 
    {
        this.energyusetypeid = energyusetypeid;
    }

    public String getEnergyusetypeid() 
    {
        return energyusetypeid;
    }
    public void setStarttime(Date starttime) 
    {
        this.starttime = starttime;
    }

    public Date getStarttime() 
    {
        return starttime;
    }
    public void setEndtime(Date endtime) 
    {
        this.endtime = endtime;
    }

    public Date getEndtime() 
    {
        return endtime;
    }

    public Double getCalcquantity() {
        return calcquantity;
    }

    public void setCalcquantity(Double calcquantity) {
        this.calcquantity = calcquantity;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public void setUnitid(String unitid)
    {
        this.unitid = unitid;
    }

    public String getUnitid() 
    {
        return unitid;
    }
    public void setDatastate(Integer datastate) 
    {
        this.datastate = datastate;
    }

    public Integer getDatastate() 
    {
        return datastate;
    }
    public void setStateremark(String stateremark) 
    {
        this.stateremark = stateremark;
    }

    public String getStateremark() 
    {
        return stateremark;
    }
    public void setIslocked(Integer islocked) 
    {
        this.islocked = islocked;
    }

    public Integer getIslocked() 
    {
        return islocked;
    }
    public void setLockedtime(Date lockedtime) 
    {
        this.lockedtime = lockedtime;
    }

    public Date getLockedtime() 
    {
        return lockedtime;
    }
    public void setModifyuserame(String modifyuserame) 
    {
        this.modifyuserame = modifyuserame;
    }

    public String getModifyuserame() 
    {
        return modifyuserame;
    }
    public void setModifytime(Date modifytime) 
    {
        this.modifytime = modifytime;
    }

    public Date getModifytime() 
    {
        return modifytime;
    }
    public void setIsnormcalc(Integer isnormcalc) 
    {
        this.isnormcalc = isnormcalc;
    }

    public Integer getIsnormcalc() 
    {
        return isnormcalc;
    }
    public void setNormcalctime(Date normcalctime) 
    {
        this.normcalctime = normcalctime;
    }

    public Date getNormcalctime() 
    {
        return normcalctime;
    }
    public void setDatasource(Long datasource) 
    {
        this.datasource = datasource;
    }

    public Long getDatasource() 
    {
        return datasource;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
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
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("calctorid", getCalctorid())
            .append("reportday", getReportday())
            .append("energyid", getEnergyid())
            .append("energyusetypeid", getEnergyusetypeid())
            .append("starttime", getStarttime())
            .append("endtime", getEndtime())
            .append("calcquantity", getCalcquantity())
            .append("quantity", getQuantity())
            .append("unitid", getUnitid())
            .append("datastate", getDatastate())
            .append("stateremark", getStateremark())
            .append("islocked", getIslocked())
            .append("lockedtime", getLockedtime())
            .append("modifyuserame", getModifyuserame())
            .append("modifytime", getModifytime())
            .append("isnormcalc", getIsnormcalc())
            .append("normcalctime", getNormcalctime())
            .append("datasource", getDatasource())
            .toString();
    }
}
