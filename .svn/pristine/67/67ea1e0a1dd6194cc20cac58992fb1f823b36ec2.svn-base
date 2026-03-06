package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 工单业务小类对象 sys_bill_busi_type
 * 
 * @author zhouyh
 * @date 2025-05-06
 */
public class SysBillBusiType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "ID")
    private Long id;

    /** 业务大类 */
    @Excel(name = "业务大类id")
    private Long busiClassId;

    @Excel(name = "业务大类")
    private String busiClass;

    /** 业务小类 */
    @Excel(name = "类型名称")
    private String busiType;

    /** 小类编码 */
    @Excel(name = "类型编码")
    private String typeCode;

    /** 小类描述 */
    @Excel(name = "类型描述")
    private String busiDesc;

    /** 显示顺序 */
    @Excel(name = "显示顺序")
    private Integer orderNum;

    /** 启用状态 */
    @Excel(name = "状态")
    private Integer inUse;

    /** 文件上传策略 */
    @Excel(name = "文件上传策略")
    private Integer uploadFileStrategy;

    /** 上传文件类型 */
    @Excel(name = "上传文件类型")
    private String uploadFileTypes;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 业务大类编码 */
    private String busiCode;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setBusiClassId(Long busiClassId) 
    {
        this.busiClassId = busiClassId;
    }

    public Long getBusiClassId() 
    {
        return busiClassId;
    }
    public void setBusiType(String busiType) 
    {
        this.busiType = busiType;
    }

    public String getBusiType() 
    {
        return busiType;
    }
    public void setTypeCode(String typeCode) 
    {
        this.typeCode = typeCode;
    }

    public String getTypeCode() 
    {
        return typeCode;
    }
    public void setBusiDesc(String busiDesc) 
    {
        this.busiDesc = busiDesc;
    }

    public String getBusiDesc() 
    {
        return busiDesc;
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
    public void setUploadFileStrategy(Integer uploadFileStrategy) 
    {
        this.uploadFileStrategy = uploadFileStrategy;
    }

    public Integer getUploadFileStrategy() 
    {
        return uploadFileStrategy;
    }
    public void setUploadFileTypes(String uploadFileTypes) 
    {
        this.uploadFileTypes = uploadFileTypes;
    }

    public String getUploadFileTypes() 
    {
        return uploadFileTypes;
    }

    public String getBusiClass() {
        return busiClass;
    }

    public void setBusiClass(String busiClass) {
        this.busiClass = busiClass;
    }

    public String getBusiCode() {
        return busiCode;
    }

    public void setBusiCode(String busiCode) {
        this.busiCode = busiCode;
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
                .append("busiClassId", getBusiClassId())
                .append("busiClass", getBusiClass())
            .append("busiType", getBusiType())
            .append("typeCode", getTypeCode())
            .append("busiDesc", getBusiDesc())
            .append("orderNum", getOrderNum())
            .append("inUse", getInUse())
            .append("uploadFileStrategy", getUploadFileStrategy())
            .append("uploadFileTypes", getUploadFileTypes())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
