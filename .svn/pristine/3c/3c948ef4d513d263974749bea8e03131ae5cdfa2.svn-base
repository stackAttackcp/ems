package com.fportal.system.domain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fportal.common.core.domain.entity.SysDept;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 点位信息对象 sys_tag_info
 * 
 * @author zhouyh
 * @date 2025-07-07
 */
public class SysTagInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 源类型 */
    @Excel(name = "源类型")
    private Long tagSourceType;

    /** 点ID */
    @Excel(name = "点ID")
    private Long tagId;

    /** 点长名 */
    @Excel(name = "点长名")
    private String longName;

    /** 点描述 */
    @Excel(name = "点描述")
    private String tagDesc;

    /** 父节点ID */
    @Excel(name = "父节点ID")
    private Long parentId;

    /** 是否节点 */
    @Excel(name = "是否节点")
    private Long isNode;

    /** 状态 */
    @Excel(name = "状态")
    private Long useState;

    /** 源点状态 */
    @Excel(name = "源点状态")
    private Long sourceTagState;

    /** 同步时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "同步时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date refreshTime;

    /** 数据类型 */
    @Excel(name = "数据类型")
    private Long dataType;

    //查询所用 源父id或者源点位id
    private Long parentIdOrTagId;
    //批量更改状态所需参数,多id数组
    private Long[] ids;
    //树
    private List<SysTagInfo> children = new ArrayList<SysTagInfo>();

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTagSourceType(Long tagSourceType) 
    {
        this.tagSourceType = tagSourceType;
    }

    public Long getTagSourceType() 
    {
        return tagSourceType;
    }
    public void setTagId(Long tagId) 
    {
        this.tagId = tagId;
    }

    public Long getTagId() 
    {
        return tagId;
    }
    public void setLongName(String longName) 
    {
        this.longName = longName;
    }

    public String getLongName() 
    {
        return longName;
    }
    public void setTagDesc(String tagDesc) 
    {
        this.tagDesc = tagDesc;
    }

    public String getTagDesc() 
    {
        return tagDesc;
    }
    public void setParentId(Long parentId) 
    {
        this.parentId = parentId;
    }

    public Long getParentId() 
    {
        return parentId;
    }
    public void setIsNode(Long isNode) 
    {
        this.isNode = isNode;
    }

    public Long getIsNode() 
    {
        return isNode;
    }
    public void setUseState(Long useState) 
    {
        this.useState = useState;
    }

    public Long getUseState() 
    {
        return useState;
    }
    public void setSourceTagState(Long sourceTagState) 
    {
        this.sourceTagState = sourceTagState;
    }

    public Long getSourceTagState() 
    {
        return sourceTagState;
    }
    public void setRefreshTime(Date refreshTime) 
    {
        this.refreshTime = refreshTime;
    }

    public Date getRefreshTime() 
    {
        return refreshTime;
    }
    public void setDataType(Long dataType) 
    {
        this.dataType = dataType;
    }

    public Long getDataType() 
    {
        return dataType;
    }

    public List<SysTagInfo> getChildren() {
        return children;
    }

    public void setChildren(List<SysTagInfo> children) {
        this.children = children;
    }

    public Long getParentIdOrTagId() {
        return parentIdOrTagId;
    }

    public void setParentIdOrTagId(Long parentIdOrTagId) {
        this.parentIdOrTagId = parentIdOrTagId;
    }

    public Long[] getIds() {
        return ids;
    }

    public void setIds(Long[] ids) {
        this.ids = ids;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tagSourceType", getTagSourceType())
            .append("tagId", getTagId())
            .append("longName", getLongName())
            .append("tagDesc", getTagDesc())
            .append("parentId", getParentId())
            .append("isNode", getIsNode())
            .append("useState", getUseState())
            .append("sourceTagState", getSourceTagState())
            .append("refreshTime", getRefreshTime())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("dataType", getDataType())
            .toString();
    }
}
