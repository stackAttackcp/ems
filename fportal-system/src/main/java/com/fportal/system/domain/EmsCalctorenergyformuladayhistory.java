package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 节点用能结构日历史记录对象 ems_calctorenergyformuladayhistory
 * 
 * @author wanjc
 * @date 2025-06-27
 */
public class EmsCalctorenergyformuladayhistory extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增ID */
    private Long id;

    /** 节点编号 */
    @Excel(name = "节点编号")
    private Long calctorId;

    /** 能源编号 */
    @Excel(name = "能源编号")
    private Long energyId;

    /** 能源用途编号 */
    @Excel(name = "能源用途编号")
    private Long energyUsetypeId;

    /** 是否启用 */
    @Excel(name = "是否启用")
    private Long formulaState;

    /** 计算顺序 */
    @Excel(name = "计算顺序")
    private Long calciOrder;

    /** 最后修改人 */
    @Excel(name = "最后修改人")
    private String modifyUserName;

    /** 最后修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "最后修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modifyTime;

    /** 产量编号 */
    @Excel(name = "产量编号")
    private Long productId;

    /** 记录日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "记录日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportday;

    /** 节点名称 */
    @Excel(name = "节点名称")
    private String deptName;
    /** 能源名称 */
    @Excel(name = "能源名称")
    private String energyname;
    /** 能源用途 */
    @Excel(name = "能源用途")
    private String energyusetype;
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
    public void setEnergyId(Long energyId) 
    {
        this.energyId = energyId;
    }

    public Long getEnergyId() 
    {
        return energyId;
    }
    public void setEnergyUsetypeId(Long energyUsetypeId) 
    {
        this.energyUsetypeId = energyUsetypeId;
    }

    public Long getEnergyUsetypeId() 
    {
        return energyUsetypeId;
    }
    public void setFormulaState(Long formulaState) 
    {
        this.formulaState = formulaState;
    }

    public Long getFormulaState() 
    {
        return formulaState;
    }
    public void setCalciOrder(Long calciOrder) 
    {
        this.calciOrder = calciOrder;
    }

    public Long getCalciOrder() 
    {
        return calciOrder;
    }
    public void setModifyUserName(String modifyUserName) 
    {
        this.modifyUserName = modifyUserName;
    }

    public String getModifyUserName() 
    {
        return modifyUserName;
    }
    public void setModifyTime(Date modifyTime) 
    {
        this.modifyTime = modifyTime;
    }

    public Date getModifyTime() 
    {
        return modifyTime;
    }
    public void setProductId(Long productId) 
    {
        this.productId = productId;
    }

    public Long getProductId() 
    {
        return productId;
    }
    public void setReportday(Date reportday) 
    {
        this.reportday = reportday;
    }

    public Date getReportday() 
    {
        return reportday;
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
            .append("energyId", getEnergyId())
            .append("energyUsetypeId", getEnergyUsetypeId())
            .append("formulaState", getFormulaState())
            .append("calciOrder", getCalciOrder())
            .append("remark", getRemark())
            .append("modifyUserName", getModifyUserName())
            .append("modifyTime", getModifyTime())
            .append("productId", getProductId())
            .append("reportday", getReportday())
            .toString();
    }
}
