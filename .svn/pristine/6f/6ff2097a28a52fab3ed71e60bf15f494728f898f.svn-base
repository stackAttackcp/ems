package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 系统基础信息对象 sys_base_info
 * 
 * @author zhouyh
 * @date 2025-07-28
 */
public class SysBaseInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 业务大类 */
    @Excel(name = "业务大类")
    private Long busiClassId;

    /** 业务小类 */
    @Excel(name = "业务小类")
    private Long busiTypeId;

    /** 业务编码 */
    @Excel(name = "业务编码")
    private String busiNo;

    /** 系统名称 */
    @Excel(name = "系统名称")
    private String sysName;

    /** 系统描述 */
    @Excel(name = "系统描述")
    private String sysDesc;

    /** 启用状态 */
    @Excel(name = "启用状态")
    private Long useState;

    /** 介绍内容 */
    @Excel(name = "介绍内容")
    private String describeContent;

    private String whiteLogoUrl;

    private String blackLogoUrl;

    private String loginImgUrl;

    private  String briefImgUrl;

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
    public void setBusiTypeId(Long busiTypeId) 
    {
        this.busiTypeId = busiTypeId;
    }

    public Long getBusiTypeId() 
    {
        return busiTypeId;
    }
    public void setBusiNo(String busiNo) 
    {
        this.busiNo = busiNo;
    }

    public String getBusiNo() 
    {
        return busiNo;
    }
    public void setSysName(String sysName) 
    {
        this.sysName = sysName;
    }

    public String getSysName() 
    {
        return sysName;
    }
    public void setSysDesc(String sysDesc) 
    {
        this.sysDesc = sysDesc;
    }

    public String getSysDesc() 
    {
        return sysDesc;
    }
    public void setUseState(Long useState) 
    {
        this.useState = useState;
    }

    public Long getUseState() 
    {
        return useState;
    }
    public void setDescribeContent(String describeContent) 
    {
        this.describeContent = describeContent;
    }

    public String getDescribeContent() 
    {
        return describeContent;
    }

    public String getWhiteLogoUrl() {
        return whiteLogoUrl;
    }

    public void setWhiteLogoUrl(String whiteLogoUrl) {
        this.whiteLogoUrl = whiteLogoUrl;
    }

    public String getBlackLogoUrl() {
        return blackLogoUrl;
    }

    public void setBlackLogoUrl(String blackLogoUrl) {
        this.blackLogoUrl = blackLogoUrl;
    }

    public String getLoginImgUrl() {
        return loginImgUrl;
    }

    public void setLoginImgUrl(String loginImgUrl) {
        this.loginImgUrl = loginImgUrl;
    }

    public String getBriefImgUrl() {
        return briefImgUrl;
    }

    public void setBriefImgUrl(String briefImgUrl) {
        this.briefImgUrl = briefImgUrl;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("busiClassId", getBusiClassId())
            .append("busiTypeId", getBusiTypeId())
            .append("busiNo", getBusiNo())
            .append("sysName", getSysName())
            .append("sysDesc", getSysDesc())
            .append("useState", getUseState())
            .append("describeContent", getDescribeContent())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
