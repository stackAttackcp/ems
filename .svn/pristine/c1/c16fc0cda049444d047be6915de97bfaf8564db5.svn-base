package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 能源信息对象 ems_energy
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
public class EmsEnergy extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    @Excel(name = "ID")
    private Long id;

    /** 能源名称 */
    @Excel(name = "能源名称")
    private String energyname;

    /**  能源类型 */
    @Excel(name = " 能源类型id")
    private Long energytypeid;
    /** 能源名称 */
    @Excel(name = "能源类型")
    private String energytype;

    /** 统一计量单位 */
    @Excel(name = "统一计量单位id")
    private Long unitid;
    /** 统一计量单位 */
    @Excel(name = "统一计量单位")
    private  String unitname;

    /** 默认折标系数 */
    @Excel(name = "默认折标系数")
    private Long energycoal;

    /** 默认碳排系数 */
    @Excel(name = "默认碳排系数")
    private Long energycarbon;

    /** 默认价格 */
    @Excel(name = "默认价格")
    private Long price;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setEnergyname(String energyname) 
    {
        this.energyname = energyname;
    }

    public String getEnergyname() 
    {
        return energyname;
    }
    public void setEnergytypeid(Long energytypeid) 
    {
        this.energytypeid = energytypeid;
    }

    public Long getEnergytypeid() 
    {
        return energytypeid;
    }
    public void setUnitid(Long unitid) 
    {
        this.unitid = unitid;
    }

    public Long getUnitid() 
    {
        return unitid;
    }
    public void setEnergycoal(Long energycoal) 
    {
        this.energycoal = energycoal;
    }

    public Long getEnergycoal() 
    {
        return energycoal;
    }
    public void setEnergycarbon(Long energycarbon) 
    {
        this.energycarbon = energycarbon;
    }

    public Long getEnergycarbon() 
    {
        return energycarbon;
    }
    public void setPrice(Long price) 
    {
        this.price = price;
    }

    public Long getPrice() 
    {
        return price;
    }

    public String getEnergytype() {
        return energytype;
    }

    public void setEnergytype(String energytype) {
        this.energytype = energytype;
    }

    public String getUnitname() {
        return unitname;
    }

    public void setUnitname(String unitname) {
        this.unitname = unitname;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("energyname", getEnergyname())
                .append("energytypeid", getEnergytypeid())
                .append("energytype", getEnergytype())
            .append("unitid", getUnitid())
            .append("energycoal", getEnergycoal())
            .append("energycarbon", getEnergycarbon())
            .append("price", getPrice())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("unitname", getUnitname())
            .toString();
    }
}
