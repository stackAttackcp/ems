package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 能源用途对象 ems_energy_usetype
 * 
 * @author wanjc
 * @date 2025-06-24
 */
public class EmsEnergyUsetype extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键编码 */
    private Long id;

    /** 能源用途 */
    @Excel(name = "能源用途")
    private String energyusetype;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setEnergyusetype(String energyusetype) 
    {
        this.energyusetype = energyusetype;
    }

    public String getEnergyusetype() 
    {
        return energyusetype;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("energyusetype", getEnergyusetype())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .toString();
    }
}
