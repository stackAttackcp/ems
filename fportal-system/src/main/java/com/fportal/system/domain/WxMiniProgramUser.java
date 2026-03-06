package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 小程序用户对象 wx_mini_program_user
 * 
 * @author zhouyh
 * @date 2025-09-02
 */
public class WxMiniProgramUser extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 小程序编号 */
    @Excel(name = "小程序编号")
    private Long miniProgramId;

    /** 用户编号 */
    @Excel(name = "用户编号")
    private Long userId;

    /** 用户微信Id */
    @Excel(name = "用户微信Id")
    private String userOpenId;

    /** 用户微信平台Id */
    @Excel(name = "用户微信平台Id")
    private String userUnionId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setMiniProgramId(Long miniProgramId) 
    {
        this.miniProgramId = miniProgramId;
    }

    public Long getMiniProgramId() 
    {
        return miniProgramId;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }
    public void setUserOpenId(String userOpenId) 
    {
        this.userOpenId = userOpenId;
    }

    public String getUserOpenId() 
    {
        return userOpenId;
    }
    public void setUserUnionId(String userUnionId) 
    {
        this.userUnionId = userUnionId;
    }

    public String getUserUnionId() 
    {
        return userUnionId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("miniProgramId", getMiniProgramId())
            .append("userId", getUserId())
            .append("userOpenId", getUserOpenId())
            .append("userUnionId", getUserUnionId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
