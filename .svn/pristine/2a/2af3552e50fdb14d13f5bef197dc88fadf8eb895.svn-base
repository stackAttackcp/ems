package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 上传文件信息对象 sys_upload_file
 * 
 * @author zhouyh
 * @date 2025-06-05
 */
public class SysUploadFile extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 业务大类 */
    @Excel(name = "业务大类")
    private Long busiClassId;
    @Excel(name = "业务大类")
    private String busiClass;
    /** 业务小类 */
    @Excel(name = "业务小类")
    private Long busiTypeId;
    /** 业务小类 */
    @Excel(name = "类型名称")
    private String busiType;
    /** 业务编码 */
    @Excel(name = "业务编码")
    private String busiNo;

    /** 业务数据id */
    @Excel(name = "业务数据id")
    private Long busiId;

    /** 文件类型 */
    @Excel(name = "文件类型")
    private String fileDetailType;

    /** 文件名称 */
    @Excel(name = "文件名称")
    private String fileName;

    /** 文件路径 */
    @Excel(name = "文件路径")
    private String fileUrl;

    /** 文件状态 */
    @Excel(name = "文件状态")
    private Long fileState;

    /** 原始文件名称 */
    @Excel(name = "原始文件名称")
    private String originalFileName;

    //通用类型Id
    private Long commonTypeId;


    //批量更改状态所需参数,多id数组
    private Long[] ids;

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
    public void setBusiId(Long busiId) 
    {
        this.busiId = busiId;
    }

    public Long getBusiId() 
    {
        return busiId;
    }
    public void setFileDetailType(String fileDetailType) 
    {
        this.fileDetailType = fileDetailType;
    }

    public String getFileDetailType() 
    {
        return fileDetailType;
    }
    public void setFileName(String fileName) 
    {
        this.fileName = fileName;
    }

    public String getFileName() 
    {
        return fileName;
    }
    public void setFileUrl(String fileUrl) 
    {
        this.fileUrl = fileUrl;
    }

    public String getFileUrl() 
    {
        return fileUrl;
    }
    public void setFileState(Long fileState) 
    {
        this.fileState = fileState;
    }

    public Long getFileState() 
    {
        return fileState;
    }

    public String getBusiClass() {
        return busiClass;
    }

    public void setBusiClass(String busiClass) {
        this.busiClass = busiClass;
    }

    public String getBusiType() {
        return busiType;
    }

    public void setBusiType(String busiType) {
        this.busiType = busiType;
    }

    public Long[] getIds() {
        return ids;
    }

    public void setIds(Long[] ids) {
        this.ids = ids;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public Long getCommonTypeId() {
        return commonTypeId;
    }

    public void setCommonTypeId(Long commonTypeId) {
        this.commonTypeId = commonTypeId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("busiClassId", getBusiClassId())
            .append("busiTypeId", getBusiTypeId())
            .append("busiNo", getBusiNo())
            .append("busiId", getBusiId())
            .append("fileDetailType", getFileDetailType())
            .append("fileName", getFileName())
            .append("fileUrl", getFileUrl())
            .append("fileState", getFileState())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("commonTypeId", getCommonTypeId())
            .toString();
    }
}
