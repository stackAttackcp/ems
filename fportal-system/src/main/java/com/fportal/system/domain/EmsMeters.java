package com.fportal.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 计量仪表对象 ems_meters
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
public class EmsMeters extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 仪表id */
    @Excel(name = "ID")
    private Long id;

    /** 仪表名称 */
    @Excel(name = "仪表名称")
    private String metername;

    /** 计量类型 */
    @Excel(name = "计量类型id")
    private Long metertypeid;
    @Excel(name = "计量类型")
    private String metertype;
    /** 所属机构 */
    @Excel(name = "所属机构id")
    private Long orgid;
    @Excel(name = "所属机构")
    private String orgname;
    /** 计量能源 */
    @Excel(name = "计量能源id")
    private Long energyid;
    /** 计量能源 */
    @Excel(name = "计量能源")
    private String energy;
    /** 仪表编号 */
    @Excel(name = "仪表编号")
    private String uniquecode;

    /** 仪表状态 */
    @Excel(name = "仪表状态")
    private Long meterstate;

    /** 自动采集 */
    @Excel(name = "自动采集")
    private Long autoacquire;

    /** 虚拟表 */
    @Excel(name = "虚拟表")
    private Long isvirtual;

    /** 计量等级 */
    @Excel(name = "计量等级")
    private Long meterlevel;

    /** 倍率 */
    @Excel(name = "倍率")
    private Long ratio;

    //拓展参数
    /** 图标 */
    private  String icon;
    private  String paramlongname;
    private Long unitid;

    public Long getUnitid() {
        return unitid;
    }

    public void setUnitid(Long unitid) {
        this.unitid = unitid;
    }

    public String getParamlongname() {
        return paramlongname;
    }

    public void setParamlongname(String paramlongname) {
        this.paramlongname = paramlongname;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setMetername(String metername) 
    {
        this.metername = metername;
    }

    public String getMetername() 
    {
        return metername;
    }
    public void setMetertypeid(Long metertypeid) 
    {
        this.metertypeid = metertypeid;
    }

    public Long getMetertypeid() 
    {
        return metertypeid;
    }
    public void setOrgid(Long orgid) 
    {
        this.orgid = orgid;
    }

    public Long getOrgid() 
    {
        return orgid;
    }
    public void setEnergyid(Long energyid) 
    {
        this.energyid = energyid;
    }

    public Long getEnergyid() 
    {
        return energyid;
    }
    public void setUniquecode(String uniquecode) 
    {
        this.uniquecode = uniquecode;
    }

    public String getUniquecode() 
    {
        return uniquecode;
    }
    public void setMeterstate(Long meterstate) 
    {
        this.meterstate = meterstate;
    }

    public Long getMeterstate() 
    {
        return meterstate;
    }
    public void setAutoacquire(Long autoacquire) 
    {
        this.autoacquire = autoacquire;
    }

    public Long getAutoacquire() 
    {
        return autoacquire;
    }
    public void setIsvirtual(Long isvirtual) 
    {
        this.isvirtual = isvirtual;
    }

    public Long getIsvirtual() 
    {
        return isvirtual;
    }
    public void setMeterlevel(Long meterlevel) 
    {
        this.meterlevel = meterlevel;
    }

    public Long getMeterlevel() 
    {
        return meterlevel;
    }
    public void setRatio(Long ratio) 
    {
        this.ratio = ratio;
    }

    public Long getRatio() 
    {
        return ratio;
    }

    public String getMetertype() {
        return metertype;
    }

    public void setMetertype(String metertype) {
        this.metertype = metertype;
    }

    public String getOrgname() {
        return orgname;
    }

    public void setOrgname(String orgname) {
        this.orgname = orgname;
    }

    public String getEnergy() {
        return energy;
    }

    public void setEnergy(String energy) {
        this.energy = energy;
    }

    public String getIcon() {
        return icon;
    }
    public void setIcon(String icon) {
        this.icon = icon;
    }
    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("metername", getMetername())
                .append("metertypeid", getMetertypeid())
                .append("metertype", getMetertypeid())
                .append("orgid", getOrgid())
                .append("orgname", getOrgid())
                .append("energyid", getEnergyid())
                .append("energy", getEnergyid())
            .append("uniquecode", getUniquecode())
            .append("meterstate", getMeterstate())
            .append("autoacquire", getAutoacquire())
            .append("isvirtual", getIsvirtual())
            .append("meterlevel", getMeterlevel())
            .append("ratio", getRatio())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
