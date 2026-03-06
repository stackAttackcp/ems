package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 工单业务大类对象 sys_bill_busi_class
 * 
 * @author zhouyh
 * @date 2025-05-06
 */
public class SysBillBusiClass extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "ID")
    private Long id;

    /** 业务大类 */
    @Excel(name = "业务大类")
    private String busiClass;

    /** 大类编码 */
    @Excel(name = "大类编码")
    private String busiCode;

    /** 大类描述 */
    @Excel(name = "大类描述")
    private String busiDesc;

    /** 显示顺序 */
    @Excel(name = "显示顺序")
    private Integer orderNum;

    /** 启用状态 */
    @Excel(name = "状态")
    private Integer inUse;

    /** 允许文件上传 */
    @Excel(name = "允许文件上传")
    private Integer allowUpload;

    /** 上传文件类型 */
    @Excel(name = "上传文件类型")
    private String uploadFileTypes;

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
    public void setBusiClass(String busiClass) 
    {
        this.busiClass = busiClass;
    }

    public String getBusiClass() 
    {
        return busiClass;
    }
    public void setBusiCode(String busiCode) 
    {
        this.busiCode = busiCode;
    }

    public String getBusiCode() 
    {
        return busiCode;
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
    public void setAllowUpload(Integer allowUpload) 
    {
        this.allowUpload = allowUpload;
    }

    public Integer getAllowUpload() 
    {
        return allowUpload;
    }
    public void setUploadFileTypes(String uploadFileTypes) 
    {
        this.uploadFileTypes = uploadFileTypes;
    }

    public String getUploadFileTypes() 
    {
        return uploadFileTypes;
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
            .append("busiClass", getBusiClass())
            .append("busiCode", getBusiCode())
            .append("busiDesc", getBusiDesc())
            .append("orderNum", getOrderNum())
            .append("inUse", getInUse())
            .append("allowUpload", getAllowUpload())
            .append("uploadFileTypes", getUploadFileTypes())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
