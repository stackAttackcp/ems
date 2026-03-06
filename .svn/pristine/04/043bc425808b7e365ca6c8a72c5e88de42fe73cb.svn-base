package com.fportal.system.domain;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.core.domain.BaseEntity;
import com.fportal.common.xss.Xss;

import java.util.Date;
import java.util.List;

/**
 * 通知公告表 sys_notice
 * 
 * @author ruoyi
 */
public class SysNotice extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 公告ID */
    private Long noticeId;

    /** 业务大类 */
    private Long busiClassId;

    /** 业务小类 */
    private Long busiTypeId;

    /** 业务编码 */
    private String busiNo;
    /** 公告标题 */
    private String noticeTitle;

    /** 公告类型（1通知 2公告） */
    private String noticeType;

    /** 公告内容 */
    private String noticeContent;

    /** 公告状态（0正常 1关闭） */
    private String status;

    private Long publishDeptId;
    /** 创建日 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDay;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /** 审核者 */
    private String auditBy;

    /** 发布时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date publishTime;

    /** 发布者 */
    private String publishBy;

    /** 通知范围 */
    private String noticeUsers;
    /** 发布部门 */
    private  String publishDept;

    //通知范围，如果是公告则全部通知
    private String[] noticeRanges;

    //上传文件列表
    private List<SysUploadFile> uploadFileList;
    //删除的文件ids列表
    private Long[] deleteFileIds;
    public Long getBusiClassId() {
        return busiClassId;
    }

    public void setBusiClassId(Long busiClassId) {
        this.busiClassId = busiClassId;
    }

    public Long getBusiTypeId() {
        return busiTypeId;
    }

    public void setBusiTypeId(Long busiTypeId) {
        this.busiTypeId = busiTypeId;
    }

    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public Long getNoticeId()
    {
        return noticeId;
    }

    public void setNoticeId(Long noticeId)
    {
        this.noticeId = noticeId;
    }

    public void setNoticeTitle(String noticeTitle)
    {
        this.noticeTitle = noticeTitle;
    }

//    @Xss(message = "公告标题不能包含脚本字符")
//    @NotBlank(message = "公告标题不能为空")
//    @Size(min = 0, max = 50, message = "公告标题不能超过50个字符")
    public String getNoticeTitle()
    {
        return noticeTitle;
    }

    public void setNoticeType(String noticeType)
    {
        this.noticeType = noticeType;
    }

    public String getNoticeType()
    {
        return noticeType;
    }

    public void setNoticeContent(String noticeContent)
    {
        this.noticeContent = noticeContent;
    }

    public String getNoticeContent()
    {
        return noticeContent;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    public Date getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }

    public String getAuditBy() {
        return auditBy;
    }

    public void setAuditBy(String auditBy) {
        this.auditBy = auditBy;
    }

    public Date getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(Date publishTime) {
        this.publishTime = publishTime;
    }

    public String getPublishBy() {
        return publishBy;
    }

    public void setPublishBy(String publishBy) {
        this.publishBy = publishBy;
    }

    public void setPublishDeptId(Long publishDeptId)
    {
        this.publishDeptId = publishDeptId;
    }

    public Long getPublishDeptId()
    {
        return publishDeptId;
    }


    public void setCreateDay(Date createDay)
    {
        this.createDay = createDay;
    }

    public Date getCreateDay()
    {
        return createDay;
    }

    public String[] getNoticeRanges() {
        return noticeRanges;
    }

    public void setNoticeRanges(String[] noticeRanges) {
        this.noticeRanges = noticeRanges;
    }

    public String getNoticeUsers() {
        return noticeUsers;
    }

    public void setNoticeUsers(String noticeUsers) {
        this.noticeUsers = noticeUsers;
    }

    public List<SysUploadFile> getUploadFileList() {
        return uploadFileList;
    }

    public void setUploadFileList(List<SysUploadFile> uploadFileList) {
        this.uploadFileList = uploadFileList;
    }

    public String getPublishDept() {
        return publishDept;
    }

    public void setPublishDept(String publishDept) {
        this.publishDept = publishDept;
    }

    public Long[] getDeleteFileIds() {
        return deleteFileIds;
    }

    public void setDeleteFileIds(Long[] deleteFileIds) {
        this.deleteFileIds = deleteFileIds;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("noticeId", getNoticeId())
                .append("busiClassId", getBusiClassId())
                .append("busiTypeId", getBusiTypeId())
                .append("busiNo", getBusiNo())
                .append("noticeTitle", getNoticeTitle())
                .append("noticeType", getNoticeType())
                .append("noticeContent", getNoticeContent())
                .append("publishDeptId", getPublishDeptId())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createDay", getCreateDay())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .append("auditTime", getAuditTime())
                .append("auditBy", getAuditBy())
                .append("publishTime", getPublishTime())
                .append("publishBy", getPublishBy())
                .toString();
    }
}
