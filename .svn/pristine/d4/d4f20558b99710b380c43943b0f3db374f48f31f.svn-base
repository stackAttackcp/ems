package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 验证单物料信息对象 lab_check_bill_thing
 * 
 * @author zhouyh
 * @date 2025-05-07
 */
public class LabCheckBillThing extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "ID")
    private Long id;

    /** 验证单id */
    private Long checkBillId;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String thingName;

    /** 显示顺序 */
    @Excel(name = "显示顺序")
    private Integer orderNum;

    /** 状态 */
    @Excel(name = "状态")
    private Integer inUse;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private Integer thingTypeId;

    /** 物料量 */
    @Excel(name = "物料量")
    private Long thingValue;

    /** 计量单位 */
    @Excel(name = "计量单位id")
    private Long unitId;
    /** 计量单位 */
    @Excel(name = "计量单位")
    private String unitname;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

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
    public void setThingName(String thingName) 
    {
        this.thingName = thingName;
    }

    public String getThingName() 
    {
        return thingName;
    }
    public void setOrderNum(Integer orderNum) 
    {
        this.orderNum = orderNum;
    }

    public Integer getOrderNum() 
    {
        return orderNum;
    }
    public void setInUse(Integer inUse) 
    {
        this.inUse = inUse;
    }

    public Integer getInUse() 
    {
        return inUse;
    }
    public void setThingTypeId(Integer thingTypeId) 
    {
        this.thingTypeId = thingTypeId;
    }

    public Integer getThingTypeId() 
    {
        return thingTypeId;
    }
    public void setThingValue(Long thingValue) 
    {
        this.thingValue = thingValue;
    }

    public Long getThingValue() 
    {
        return thingValue;
    }
    public void setUnitId(Long unitId) 
    {
        this.unitId = unitId;
    }

    public Long getUnitId() 
    {
        return unitId;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("checkBillId", getCheckBillId())
            .append("thingName", getThingName())
            .append("orderNum", getOrderNum())
            .append("inUse", getInUse())
            .append("thingTypeId", getThingTypeId())
            .append("thingValue", getThingValue())
            .append("unitId", getUnitId())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
