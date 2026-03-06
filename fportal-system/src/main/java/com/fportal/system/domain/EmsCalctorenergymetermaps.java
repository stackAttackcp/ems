package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 节点计量公式配置对象 ems_calctorenergymetermaps
 * 
 * @author wanjc
 * @date 2025-06-30
 */
public class EmsCalctorenergymetermaps extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增ID */
    private Long id;

    /** 节点计算公式编号 */
    @Excel(name = "节点计算公式编号")
    private String calctorformulasId;

    /** 计量表编号 */
    @Excel(name = "计量表编号")
    private Long meterid;

    /** 公式类型 */
    @Excel(name = "公式类型")
    private Long formulatype;

    /** 比例系数 */
    @Excel(name = "比例系数")
    private Double formularatio;

    /** 是否启用 */
    @Excel(name = "是否启用")
    private Long mapstate;

    /** 计量表名称 */
    @Excel(name = "计量表名称")
    private String metername;
    private boolean hasRole=true;
    public boolean getHasRole() {
        return hasRole;
    }

    public void setHasRole(boolean hasRole) {
        this.hasRole = hasRole;
    }
    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setCalctorformulasId(String calctorformulasId) 
    {
        this.calctorformulasId = calctorformulasId;
    }

    public String getCalctorformulasId() 
    {
        return calctorformulasId;
    }
    public void setMeterid(Long meterid)
    {
        this.meterid = meterid;
    }

    public Long getMeterid()
    {
        return meterid;
    }
    public void setFormulatype(Long formulatype) 
    {
        this.formulatype = formulatype;
    }

    public Long getFormulatype() 
    {
        return formulatype;
    }
    public void setFormularatio(Double formularatio)
    {
        this.formularatio = formularatio;
    }

    public Double getFormularatio()
    {
        return formularatio;
    }
    public void setMapstate(Long mapstate) 
    {
        this.mapstate = mapstate;
    }

    public Long getMapstate() 
    {
        return mapstate;
    }

    public String getMetername() {
        return metername;
    }

    public void setMetername(String metername) {
        this.metername = metername;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("calctorformulasId", getCalctorformulasId())
            .append("meterid", getMeterid())
            .append("formulatype", getFormulatype())
            .append("formularatio", getFormularatio())
            .append("mapstate", getMapstate())
            .toString();
    }
}
