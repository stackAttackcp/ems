package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * 移动端信息对象 sys_mobile_app_base
 * 
 * @author zhouyh
 * @date 2025-07-23
 */
public class SysMobileAppBase extends BaseEntity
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

    /** 应用名称 */
    @Excel(name = "应用名称")
    private String appName;

    /** 应用描述 */
    @Excel(name = "应用描述")
    private String appDesc;

    /** 启用状态 */
    @Excel(name = "启用状态")
    private Long useState;

    /** 公司名称 */
    @Excel(name = "公司名称")
    private String companyName;

    /** 公司电话 */
    @Excel(name = "公司电话")
    private String companyTel;

    /** 公司官网 */
    @Excel(name = "公司官网")
    private String companySite;

    //扩展参数
    private String logoImgUrl;
    private  String indexImgUrl;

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
    public void setAppName(String appName) 
    {
        this.appName = appName;
    }

    public String getAppName() 
    {
        return appName;
    }
    public void setAppDesc(String appDesc) 
    {
        this.appDesc = appDesc;
    }

    public String getAppDesc() 
    {
        return appDesc;
    }
    public void setUseState(Long useState) 
    {
        this.useState = useState;
    }

    public Long getUseState() 
    {
        return useState;
    }
    public void setCompanyName(String companyName) 
    {
        this.companyName = companyName;
    }

    public String getCompanyName() 
    {
        return companyName;
    }
    public void setCompanyTel(String companyTel) 
    {
        this.companyTel = companyTel;
    }

    public String getCompanyTel() 
    {
        return companyTel;
    }
    public void setCompanySite(String companySite) 
    {
        this.companySite = companySite;
    }

    public String getCompanySite() 
    {
        return companySite;
    }

    public String getLogoImgUrl() {
        return logoImgUrl;
    }

    public void setLogoImgUrl(String logoImgUrl) {
        this.logoImgUrl = logoImgUrl;
    }

    public String getIndexImgUrl() {
        return indexImgUrl;
    }

    public void setIndexImgUrl(String indexImgUrl) {
        this.indexImgUrl = indexImgUrl;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("busiClassId", getBusiClassId())
            .append("busiTypeId", getBusiTypeId())
            .append("busiNo", getBusiNo())
            .append("appName", getAppName())
            .append("appDesc", getAppDesc())
            .append("useState", getUseState())
            .append("companyName", getCompanyName())
            .append("companyTel", getCompanyTel())
            .append("companySite", getCompanySite())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
