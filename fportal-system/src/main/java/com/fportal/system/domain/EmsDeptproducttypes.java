package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 机构产品类型对象 ems_deptproducttypes
 * 
 * @author wanjc
 * @date 2025-06-26
 */
public class EmsDeptproducttypes extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键编号 */
    private Long id;

    /** 机构编号 */
    @Excel(name = "机构编号")
    private Long deptId;

    /** 产品编号 */
    @Excel(name = "产品编号")
    private Long producttypeId;

    /** 是否主产品 */
    @Excel(name = "是否主产品")
    private String isMainproudct;

    /** 使用状态 */
    @Excel(name = "使用状态")
    private String usestate;

    /** 产品类型 */
    @Excel(name = "产品类型")
    private String productType;

    /** 机构名称 */
    @Excel(name = "机构名称")
    private String deptName;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setDeptId(Long deptId) 
    {
        this.deptId = deptId;
    }

    public Long getDeptId() 
    {
        return deptId;
    }
    public void setProducttypeId(Long producttypeId) 
    {
        this.producttypeId = producttypeId;
    }

    public Long getProducttypeId() 
    {
        return producttypeId;
    }
    public void setIsMainproudct(String isMainproudct) 
    {
        this.isMainproudct = isMainproudct;
    }

    public String getIsMainproudct() 
    {
        return isMainproudct;
    }
    public void setUsestate(String usestate) 
    {
        this.usestate = usestate;
    }

    public String getUsestate() 
    {
        return usestate;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("deptId", getDeptId())
            .append("producttypeId", getProducttypeId())
            .append("isMainproudct", getIsMainproudct())
            .append("usestate", getUsestate())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
