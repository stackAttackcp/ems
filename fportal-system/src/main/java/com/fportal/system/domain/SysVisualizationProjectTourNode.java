package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 可视化工程巡游路径对象 sys_visualization_project_tour_node
 * 
 * @author zhouyh
 * @date 2025-09-22
 */
public class SysVisualizationProjectTourNode extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 路径编号 */
    private Long id;

    /** 巡游编号 */
    @Excel(name = "巡游编号")
    private Long tourId;

    /** 场景编号 */
    @Excel(name = "场景编号")
    private Long sceneId;

    /** 路径名称 */
    @Excel(name = "路径名称")
    private String nodeName;

    /** 路径参数 */
    @Excel(name = "路径参数")
    private String nodeJson;

    /** 速度 */
    @Excel(name = "速度")
    private Long tourSpeed;

    /** 排序号 */
    @Excel(name = "排序号")
    private Long orderNo;

    /** 路径状态 */
    @Excel(name = "路径状态")
    private Long nodeState;
    /** 停留秒数 */
    @Excel(name = "停留秒数")
    private Long staySecond;

    //拓展参数
    /** 工程ID */
    private Long projectId;
    @Excel(name = "巡游名称")
    private String tourName;
    /** 场景名称 */
    @Excel(name = "场景名称")
    private String sceneName;
    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTourId(Long tourId) 
    {
        this.tourId = tourId;
    }

    public Long getTourId() 
    {
        return tourId;
    }
    public void setSceneId(Long sceneId) 
    {
        this.sceneId = sceneId;
    }

    public Long getSceneId() 
    {
        return sceneId;
    }
    public void setNodeName(String nodeName) 
    {
        this.nodeName = nodeName;
    }

    public String getNodeName() 
    {
        return nodeName;
    }
    public void setNodeJson(String nodeJson) 
    {
        this.nodeJson = nodeJson;
    }

    public String getNodeJson() 
    {
        return nodeJson;
    }
    public void setTourSpeed(Long tourSpeed) 
    {
        this.tourSpeed = tourSpeed;
    }

    public Long getTourSpeed() 
    {
        return tourSpeed;
    }
    public void setOrderNo(Long orderNo) 
    {
        this.orderNo = orderNo;
    }

    public Long getOrderNo() 
    {
        return orderNo;
    }
    public void setNodeState(Long nodeState) 
    {
        this.nodeState = nodeState;
    }

    public Long getNodeState() 
    {
        return nodeState;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getTourName() {
        return tourName;
    }

    public void setTourName(String tourName) {
        this.tourName = tourName;
    }

    public String getSceneName() {
        return sceneName;
    }

    public void setSceneName(String sceneName) {
        this.sceneName = sceneName;
    }

    public Long getStaySecond() {
        return staySecond;
    }

    public void setStaySecond(Long staySecond) {
        this.staySecond = staySecond;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tourId", getTourId())
            .append("sceneId", getSceneId())
            .append("nodeName", getNodeName())
            .append("remark", getRemark())
            .append("nodeJson", getNodeJson())
            .append("tourSpeed", getTourSpeed())
            .append("orderNo", getOrderNo())
            .append("nodeState", getNodeState())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
