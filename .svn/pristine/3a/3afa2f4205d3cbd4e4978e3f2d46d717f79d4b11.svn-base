package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fportal.common.core.domain.entity.SysUser;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * 计量表班能耗对象 ems_meterenergyteamdata
 * 
 * @author chengp
 * @date 2025-07-07
 */
public class EmsMeterenergyteamdata extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增ID */
    private Long id;

    /** 仪表ID */
    @Excel(name = "仪表ID")
    private Long meterid;
    @Excel(name = "仪表名称")
    private String metername;
    /** 报表日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报表日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportday;

    /** 班次 0白班1夜班 */
    @Excel(name = "班次")
    private Long termNo;

    /** 班组 0甲班1乙班2丙班 */
    @Excel(name = "班组")
    private Long shift;

    /** 能源ID */
    @Excel(name = "能源ID")
    private Long energyid;
    /** 能源名称 */
    @Excel(name = "能源名称")
    private String energyname;
    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date starttime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endtime;

    /** 倍率 */
    @Excel(name = "倍率")
    private String ratio;

    /** 原始起始读数 */
    @Excel(name = "原始起始读数")
    private Double orgstartnumber;

    /** 原始截止读数 */
    @Excel(name = "原始截止读数")
    private Double orgendnumber;

    /** 原始修正值 */
    @Excel(name = "原始修正值")
    private Double orgcorrectvalue;

    /** 原始用量 */
    @Excel(name = "原始用量")
    private Double orgquantity;

    /** 确定用量 */
    @Excel(name = "确定用量")
    private Double quantity;

    /** 计量单位 */
    @Excel(name = "计量单位")
    private Long unitid;
    @Excel(name = "单位名称")
    private String unittype;
    /** 数据状态-1初始化0正常1已认证10异常 */
    @Excel(name = "数据状态-1初始化0正常1已认证10异常")
    private Integer datastate;

    /** 状态备注 */
    @Excel(name = "状态备注")
    private String stateremark;

    /** 自动采集 */
    @Excel(name = "自动采集")
    private Integer autoacquired;

    /** 数据清零0未清零1已清零 */
    @Excel(name = "数据清零0未清零1已清零")
    private Integer iszero;

    /** 清零翻转时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "清零翻转时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date zerotime;

    /** 数据锁定0未锁定1已锁定 */
    @Excel(name = "数据锁定0未锁定1已锁定")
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

    /** 是否节点计算0未进行1已计算(固定比例)2已计算(动态公式) */
    @Excel(name = "是否节点计算0未进行1已计算(固定比例)2已计算(动态公式)")
    private Integer issumcalc;

    /** 节点计算时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "节点计算时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date sumcalctime;
    /** 数据来源 */
    @Excel(name = "数据来源")
    private Long datasource;
    /** 类型id */
    @Excel(name = "小类编码")
    private Long nodeTypeId;

    public Long getNodeTypeId() {
        return nodeTypeId;
    }

    public void setNodeTypeId(Long nodeTypeId) {
        this.nodeTypeId = nodeTypeId;
    }

    public Long getShift() {
        return shift;
    }

    public void setShift(Long shift) {
        this.shift = shift;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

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

    public Date getReportday() {
        return reportday;
    }

    public void setReportday(Date reportday) {
        this.reportday = reportday;
    }

    public Long getTermNo() {
        return termNo;
    }

    public void setTermNo(Long termNo) {
        this.termNo = termNo;
    }

    public void setEnergyid(Long energyid)
    {
        this.energyid = energyid;
    }

    public Long getEnergyid() 
    {
        return energyid;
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
    public void setRatio(String ratio) 
    {
        this.ratio = ratio;
    }

    public String getRatio() 
    {
        return ratio;
    }

    public String getMetername() {
        return metername;
    }

    public void setMetername(String metername) {
        this.metername = metername;
    }

    public String getEnergyname() {
        return energyname;
    }

    public void setEnergyname(String energyname) {
        this.energyname = energyname;
    }

    public Double getOrgstartnumber() {
        return orgstartnumber;
    }

    public void setOrgstartnumber(Double orgstartnumber) {
        this.orgstartnumber = orgstartnumber;
    }

    public Double getOrgendnumber() {
        return orgendnumber;
    }

    public void setOrgendnumber(Double orgendnumber) {
        this.orgendnumber = orgendnumber;
    }

    public Double getOrgcorrectvalue() {
        return orgcorrectvalue;
    }

    public void setOrgcorrectvalue(Double orgcorrectvalue) {
        this.orgcorrectvalue = orgcorrectvalue;
    }

    public Double getOrgquantity() {
        return orgquantity;
    }

    public void setOrgquantity(Double orgquantity) {
        this.orgquantity = orgquantity;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public String getUnittype() {
        return unittype;
    }

    public void setUnittype(String unittype) {
        this.unittype = unittype;
    }

    public void setUnitid(Long unitid)
    {
        this.unitid = unitid;
    }

    public Long getUnitid() 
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
    public void setAutoacquired(Integer autoacquired) 
    {
        this.autoacquired = autoacquired;
    }

    public Integer getAutoacquired() 
    {
        return autoacquired;
    }
    public void setIszero(Integer iszero) 
    {
        this.iszero = iszero;
    }

    public Integer getIszero() 
    {
        return iszero;
    }
    public void setZerotime(Date zerotime) 
    {
        this.zerotime = zerotime;
    }

    public Date getZerotime() 
    {
        return zerotime;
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
    public void setIssumcalc(Integer issumcalc) 
    {
        this.issumcalc = issumcalc;
    }

    public Integer getIssumcalc() 
    {
        return issumcalc;
    }
    public void setSumcalctime(Date sumcalctime) 
    {
        this.sumcalctime = sumcalctime;
    }

    public Date getSumcalctime() 
    {
        return sumcalctime;
    }

    public Long getDatasource() {
        return datasource;
    }

    public void setDatasource(Long datasource) {
        this.datasource = datasource;
    }

    @Override
    public String toString() {
        return "EmsMeterenergyteamdata{" +
                "id=" + id +
                ", meterid=" + meterid +
                ", metername='" + metername + '\'' +
                ", reportday=" + reportday +
                ", termNo=" + termNo +
                ", energyid=" + energyid +
                ", energyname='" + energyname + '\'' +
                ", starttime=" + starttime +
                ", endtime=" + endtime +
                ", ratio='" + ratio + '\'' +
                ", orgstartnumber=" + orgstartnumber +
                ", orgendnumber=" + orgendnumber +
                ", orgcorrectvalue=" + orgcorrectvalue +
                ", orgquantity=" + orgquantity +
                ", quantity=" + quantity +
                ", unitid=" + unitid +
                ", unittype='" + unittype + '\'' +
                ", datastate=" + datastate +
                ", stateremark='" + stateremark + '\'' +
                ", autoacquired=" + autoacquired +
                ", iszero=" + iszero +
                ", zerotime=" + zerotime +
                ", islocked=" + islocked +
                ", lockedtime=" + lockedtime +
                ", modifyuserame='" + modifyuserame + '\'' +
                ", modifytime=" + modifytime +
                ", issumcalc=" + issumcalc +
                ", sumcalctime=" + sumcalctime +
                '}';
    }
}
