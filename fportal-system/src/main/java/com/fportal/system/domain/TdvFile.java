package com.fportal.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * tdv文件对象 tdv_file
 * 
 * @author ruoyi
 * @date 2025-03-12
 */
public class TdvFile extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 文件id */
    private Long tdvFileId;

    /** 文件用途0默认1场景2物体3场景物体共用 */
    @Excel(name = "文件用途0默认1场景2物体3场景物体共用")
    private Integer fileUse;

    /** 文件名称 */
    @Excel(name = "文件名称")
    private String fileName;

    /** 文件后缀名 */
    @Excel(name = "文件后缀名")
    private String fileExtension;

    /** 文件位置 */
    @Excel(name = "文件位置")
    private String filePath;

    /** 上传时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "上传时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date uploadTime;

    /** 显示顺序 */
    @Excel(name = "显示顺序")
    private Integer orderNum;

    /** 使用状态（0正常 1停用） */
    @Excel(name = "使用状态", readConverterExp = "0=正常,1=停用")
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setTdvFileId(Long tdvFileId) 
    {
        this.tdvFileId = tdvFileId;
    }

    public Long getTdvFileId() 
    {
        return tdvFileId;
    }
    public void setFileUse(Integer fileUse) 
    {
        this.fileUse = fileUse;
    }

    public Integer getFileUse() 
    {
        return fileUse;
    }
    public void setFileName(String fileName) 
    {
        this.fileName = fileName;
    }

    public String getFileName() 
    {
        return fileName;
    }
    public void setFileExtension(String fileExtension) 
    {
        this.fileExtension = fileExtension;
    }

    public String getFileExtension() 
    {
        return fileExtension;
    }
    public void setFilePath(String filePath) 
    {
        this.filePath = filePath;
    }

    public String getFilePath() 
    {
        return filePath;
    }
    public void setUploadTime(Date uploadTime) 
    {
        this.uploadTime = uploadTime;
    }

    public Date getUploadTime() 
    {
        return uploadTime;
    }
    public void setOrderNum(Integer orderNum) 
    {
        this.orderNum = orderNum;
    }

    public Integer getOrderNum() 
    {
        return orderNum;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("tdvFileId", getTdvFileId())
            .append("fileUse", getFileUse())
            .append("fileName", getFileName())
            .append("fileExtension", getFileExtension())
            .append("filePath", getFilePath())
            .append("uploadTime", getUploadTime())
            .append("orderNum", getOrderNum())
            .append("status", getStatus())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
