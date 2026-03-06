package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 节点产品日数据对象 ems_proudctdaydata
 * 
 * @author zhouyh
 * @date 2025-06-27
 */
public class EmsProudctdaydata extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 组织机构id */
    @Excel(name = "组织机构id")
    private Long calctorId;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportday;

    /** 产品类型id */
    @Excel(name = "产品类型id")
    private Long producttypeId;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date starttime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endtime;

    /** 总产量 */
    @Excel(name = "总产量")
    private Double totalquantity;

    /** 合格产量 */
    @Excel(name = "合格产量")
    private Double goodquantity;

    /** 数据锁定 */
    @Excel(name = "数据锁定")
    private Long islocked;

    /** 锁定时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "锁定时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date lockedtime;

    /** 是否节点计算 */
    @Excel(name = "是否节点计算")
    private Long isnormcalc;

    /** 节点计算时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "节点计算时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date normcalctime;

    /** 节点名称 */
    @Excel(name = "节点名称")
    private String deptName;
    /** 计量单位 */
    @Excel(name = "计量单位")
    private String unittype;
    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setCalctorId(Long calctorId) 
    {
        this.calctorId = calctorId;
    }

    public Long getCalctorId() 
    {
        return calctorId;
    }
    public void setReportday(Date reportday) 
    {
        this.reportday = reportday;
    }

    public Date getReportday() 
    {
        return reportday;
    }
    public void setProducttypeId(Long producttypeId) 
    {
        this.producttypeId = producttypeId;
    }

    public Long getProducttypeId() 
    {
        return producttypeId;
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
    public void setTotalquantity(Double totalquantity) 
    {
        this.totalquantity = totalquantity;
    }

    public Double getTotalquantity() 
    {
        return totalquantity;
    }
    public void setGoodquantity(Double goodquantity) 
    {
        this.goodquantity = goodquantity;
    }

    public Double getGoodquantity() 
    {
        return goodquantity;
    }
    public void setIslocked(Long islocked) 
    {
        this.islocked = islocked;
    }

    public Long getIslocked() 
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
    public void setIsnormcalc(Long isnormcalc) 
    {
        this.isnormcalc = isnormcalc;
    }

    public Long getIsnormcalc() 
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

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getUnittype() {
        return unittype;
    }

    public void setUnittype(String unittype) {
        this.unittype = unittype;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("calctorId", getCalctorId())
            .append("reportday", getReportday())
            .append("producttypeId", getProducttypeId())
            .append("starttime", getStarttime())
            .append("endtime", getEndtime())
            .append("totalquantity", getTotalquantity())
            .append("goodquantity", getGoodquantity())
            .append("islocked", getIslocked())
            .append("lockedtime", getLockedtime())
            .append("isnormcalc", getIsnormcalc())
            .append("normcalctime", getNormcalctime())
            .toString();
    }
}
