package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * @author zhouyh
 * @date 2025/6/9 13:44
 * @description: 通知用户表
 */
public class SysNoticeUser extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 公告ID */
    @Excel(name = "公告ID")
    private Long noticeId;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 创建日 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建日", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createDay;

    /** 消息状态0初始化1已发布2已阅读 */
    @Excel(name = "消息状态0初始化1已发布2已阅读")
    private String messageState;

    /** 查看时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "查看时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date readTime;

    /** 查看者 */
    @Excel(name = "查看者")
    private String readBy;

    /** 发布时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发布时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publishTime;

    /** 用户账号 */
    @Excel(name = "用户账号")
    private String userName;

    /** 用户姓名 */
    @Excel(name = "用户姓名")
    private String nickName;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setNoticeId(Long noticeId)
    {
        this.noticeId = noticeId;
    }

    public Long getNoticeId()
    {
        return noticeId;
    }
    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }
    public void setCreateDay(Date createDay)
    {
        this.createDay = createDay;
    }

    public Date getCreateDay()
    {
        return createDay;
    }
    public void setMessageState(String messageState)
    {
        this.messageState = messageState;
    }

    public String getMessageState()
    {
        return messageState;
    }
    public void setReadTime(Date readTime)
    {
        this.readTime = readTime;
    }

    public Date getReadTime()
    {
        return readTime;
    }
    public void setReadBy(String readBy)
    {
        this.readBy = readBy;
    }

    public String getReadBy()
    {
        return readBy;
    }
    public void setPublishTime(Date publishTime)
    {
        this.publishTime = publishTime;
    }

    public Date getPublishTime()
    {
        return publishTime;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("noticeId", getNoticeId())
                .append("userId", getUserId())
                .append("createDay", getCreateDay())
                .append("messageState", getMessageState())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("readTime", getReadTime())
                .append("readBy", getReadBy())
                .append("publisTime", getPublishTime())
                .toString();
    }
}