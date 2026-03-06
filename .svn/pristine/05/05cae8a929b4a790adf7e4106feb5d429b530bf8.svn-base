package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 计量模板参数对象 ems_meter_template_param
 * 
 * @author zhouyh
 * @date 2025-07-07
 */
public class EmsMeterTemplateParam extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 模板id */
    @Excel(name = "模板id")
    private Long templateId;

    /** 参数编码 */
    @Excel(name = "参数编码")
    private String paramCode;

    /** 参数描述 */
    @Excel(name = "参数描述")
    private String paramDesc;

    /** 参数类型 */
    @Excel(name = "参数类型")
    private Long paramTypeId;

    /** 状态 */
    @Excel(name = "状态")
    private Long useState;

    /** 排序号 */
    @Excel(name = "排序号")
    private Long orderNo;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTemplateId(Long templateId) 
    {
        this.templateId = templateId;
    }

    public Long getTemplateId() 
    {
        return templateId;
    }
    public void setParamCode(String paramCode) 
    {
        this.paramCode = paramCode;
    }

    public String getParamCode() 
    {
        return paramCode;
    }
    public void setParamDesc(String paramDesc) 
    {
        this.paramDesc = paramDesc;
    }

    public String getParamDesc() 
    {
        return paramDesc;
    }
    public void setParamTypeId(Long paramTypeId)
    {
        this.paramTypeId = paramTypeId;
    }

    public Long getParamTypeId()
    {
        return paramTypeId;
    }
    public void setUseState(Long useState) 
    {
        this.useState = useState;
    }

    public Long getUseState() 
    {
        return useState;
    }
    public void setOrderNo(Long orderNo) 
    {
        this.orderNo = orderNo;
    }

    public Long getOrderNo() 
    {
        return orderNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("templateId", getTemplateId())
            .append("paramCode", getParamCode())
            .append("paramDesc", getParamDesc())
            .append("paramTypeId", getParamTypeId())
            .append("useState", getUseState())
            .append("orderNo", getOrderNo())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
