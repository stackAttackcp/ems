package com.fportal.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 验证单仪表对象 lab_check_bill_meter
 * 
 * @author zhouyh
 * @date 2025-05-07
 */
public class LabCheckBillMeter extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 验证单id */
    private Long checkBillId;

    /** 验证单id */
    @Excel(name = "仪表ID")
    private Long meterId;
  //[仪表相关参数]
    /** 仪表名称 */
    @Excel(name = "仪表名称")
    private String metername;

    /** 计量类型 */
    @Excel(name = "计量类型id")
    private Long metertypeid;
    @Excel(name = "计量类型")
    private String metertype;
    /** 计量能源 */
    @Excel(name = "计量能源id")
    private Long energyid;
    /** 计量能源 */
    @Excel(name = "计量能源")
    private String energy;
    /** 仪表编号 */
    @Excel(name = "仪表编号")
    private String uniquecode;
    /** 倍率 */
    @Excel(name = "倍率")
    private Long ratio;

    //批量配置时，选中的ids
    private  String configMeterIds;
    //参数历史数据查询时的时间范围
    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date paramHistoryStartTime;
    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date paramHistoryEndTime;
    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setCheckBillId(Long checkBillId) 
    {
        this.checkBillId = checkBillId;
    }

    public Long getCheckBillId() 
    {
        return checkBillId;
    }
    public void setMeterId(Long meterId) 
    {
        this.meterId = meterId;
    }

    public Long getMeterId() 
    {
        return meterId;
    }

    public String getMetername() {
        return metername;
    }

    public void setMetername(String metername) {
        this.metername = metername;
    }

    public Long getMetertypeid() {
        return metertypeid;
    }

    public void setMetertypeid(Long metertypeid) {
        this.metertypeid = metertypeid;
    }

    public String getMetertype() {
        return metertype;
    }

    public void setMetertype(String metertype) {
        this.metertype = metertype;
    }

    public Long getEnergyid() {
        return energyid;
    }

    public void setEnergyid(Long energyid) {
        this.energyid = energyid;
    }

    public String getEnergy() {
        return energy;
    }

    public void setEnergy(String energy) {
        this.energy = energy;
    }

    public String getUniquecode() {
        return uniquecode;
    }

    public void setUniquecode(String uniquecode) {
        this.uniquecode = uniquecode;
    }

    public Long getRatio() {
        return ratio;
    }

    public void setRatio(Long ratio) {
        this.ratio = ratio;
    }

    public String getConfigMeterIds() {
        return configMeterIds;
    }

    public void setConfigMeterIds(String configMeterIds) {
        this.configMeterIds = configMeterIds;
    }

    public Date getParamHistoryStartTime() {
        return paramHistoryStartTime;
    }

    public void setParamHistoryStartTime(Date paramHistoryStartTime) {
        this.paramHistoryStartTime = paramHistoryStartTime;
    }

    public Date getParamHistoryEndTime() {
        return paramHistoryEndTime;
    }

    public void setParamHistoryEndTime(Date paramHistoryEndTime) {
        this.paramHistoryEndTime = paramHistoryEndTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("checkBillId", getCheckBillId())
            .append("meterId", getMeterId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
                .append("metername", getMetername())
                .append("metertypeid", getMetertypeid())
                .append("metertype", getMetertypeid())
                .append("energyid", getEnergyid())
                .append("energy", getEnergyid())
                .append("uniquecode", getUniquecode())
                .append("ratio", getRatio())
            .toString();
    }
}
