package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 验证单能耗对象 lab_check_bill_energy
 * 
 * @author zhouyh
 * @date 2025-05-08
 */
public class LabCheckBillEnergy extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "ID")
    private Long id;

    /** 验证单id */
    private Long checkBillId;

    /** 仪表id */
    @Excel(name = "仪表id")
    private Long meterId;
    /** 仪表名称 */
    @Excel(name = "仪表")
    private String metername;
    /** 计量能源id */
    @Excel(name = "计量能源id")
    private Long energyId;
    /** 计量能源 */
    @Excel(name = "计量能源")
    private String energy;
    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 倍率 */
    @Excel(name = "倍率")
    private Long ratio;

    /** 起始读数 */
    @Excel(name = "起始读数")
    private Double startReading;

    /** 截止读数 */
    @Excel(name = "截止读数")
    private Double endReading;

    /** 用量 */
    @Excel(name = "用量")
    private Double quantity;

    /** 计量单位id */
    @Excel(name = "计量单位id")
    private Long unitid;

    /** 计量单位id */
    @Excel(name = "计量单位")
    private String unitname;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;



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
    public void setEnergyId(Long energyId) 
    {
        this.energyId = energyId;
    }

    public Long getEnergyId() 
    {
        return energyId;
    }
    public void setStartTime(Date startTime) 
    {
        this.startTime = startTime;
    }

    public Date getStartTime() 
    {
        return startTime;
    }
    public void setEndTime(Date endTime) 
    {
        this.endTime = endTime;
    }

    public Date getEndTime() 
    {
        return endTime;
    }
    public void setRatio(Long ratio)
    {
        this.ratio = ratio;
    }

    public Long getRatio()
    {
        return ratio;
    }
    public void setStartReading(Double startReading)
    {
        this.startReading = startReading;
    }

    public Double getStartReading()
    {
        return startReading;
    }
    public void setEndReading(Double endReading)
    {
        this.endReading = endReading;
    }

    public Double getEndReading()
    {
        return endReading;
    }
    public void setQuantity(Double quantity)
    {
        this.quantity = quantity;
    }

    public Double getQuantity()
    {
        return quantity;
    }
    public void setUnitid(Long unitid) 
    {
        this.unitid = unitid;
    }

    public Long getUnitid() 
    {
        return unitid;
    }

    public String getMetername() {
        return metername;
    }

    public void setMetername(String metername) {
        this.metername = metername;
    }

    public String getEnergy() {
        return energy;
    }

    public void setEnergy(String energy) {
        this.energy = energy;
    }

    public String getUnitname() {
        return unitname;
    }

    public void setUnitname(String unitname) {
        this.unitname = unitname;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getRemark() {
        return remark;
    }

    public void setUpdateTime(Date updateTime)
    {
        this.updateTime = updateTime;
    }

    public Date getUpdateTime()
    {
        return updateTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("checkBillId", getCheckBillId())
            .append("meterId", getMeterId())
            .append("energyId", getEnergyId())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("ratio", getRatio())
            .append("startReading", getStartReading())
            .append("endReading", getEndReading())
            .append("quantity", getQuantity())
            .append("unitid", getUnitid())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
                .append("metername", getMetername())
                .append("energy", getEnergy())
                .append("unitname", getUnitname())
            .toString();
    }
}
