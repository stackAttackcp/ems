package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * 可视化场景对象 sys_visualization_scene
 *
 * @author zhouyh
 * @date 2025-08-14
 */
public class SysVisualizationScene extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 场景id */
    private Long sceneId;

    /** 根级id */
    @Excel(name = "根级id")
    private Long topSceneId;

    /** 父级id */
    @Excel(name = "父级id")
    private Long parentId;

    /** 项目id */
    @Excel(name = "项目id")
    private Long projectId;
    /** 场景名称 */
    @Excel(name = "场景名称")
    private String sceneName;
    /** 项目名称 */
    @Excel(name = "项目名称")
    private String projectName;

    /** 场景状态 */
    @Excel(name = "场景状态")
    private Long sceneState;

    /** 场景类型编号 */
    @Excel(name = "场景类型编号")
    private Long sceneTypeId;

    /** 上传文件编号 */
    @Excel(name = "上传文件编号")
    private Long uploadFileId;

    /** 初始宽度 */
    @Excel(name = "初始宽度")
    private Long initWidth;

    /** 初始高度 */
    @Excel(name = "初始高度")
    private Long initHeight;

    /** 排序号 */
    @Excel(name = "排序号")
    private Long orderNo;

    /** 贴图文件编号 */
    @Excel(name = "贴图文件编号")
    private Long bgImageFileId;

    /** 配置参数 */
    @Excel(name = "配置参数")
    private String configJson;

    /** 上传文件路径 */
    private String uploadFileUrl;
    /** 上传文件路径 */
    private String originalFileName;
    //包含自身或者下级
    private Long parentIdOrSceneId;
    //包含根节点id或者下级
    private Long topSceneIdOrSceneId;

    private List<SysVisualizationScene> children= new ArrayList<SysVisualizationScene>();

    public void setSceneId(Long sceneId)
    {
        this.sceneId = sceneId;
    }

    public Long getSceneId()
    {
        return sceneId;
    }
    public void setParentId(Long parentId)
    {
        this.parentId = parentId;
    }

    public Long getParentId()
    {
        return parentId;
    }
    public void setProjectId(Long projectId)
    {
        this.projectId = projectId;
    }

    public Long getProjectId()
    {
        return projectId;
    }
    public void setSceneName(String sceneName)
    {
        this.sceneName = sceneName;
    }

    public String getSceneName()
    {
        return sceneName;
    }
    public void setSceneState(Long sceneState)
    {
        this.sceneState = sceneState;
    }

    public Long getSceneState()
    {
        return sceneState;
    }
    public void setSceneTypeId(Long sceneTypeId)
    {
        this.sceneTypeId = sceneTypeId;
    }

    public Long getSceneTypeId()
    {
        return sceneTypeId;
    }
    public void setUploadFileId(Long uploadFileId)
    {
        this.uploadFileId = uploadFileId;
    }

    public Long getUploadFileId()
    {
        return uploadFileId;
    }
    public void setInitWidth(Long initWidth)
    {
        this.initWidth = initWidth;
    }

    public Long getInitWidth()
    {
        return initWidth;
    }
    public void setInitHeight(Long initHeight)
    {
        this.initHeight = initHeight;
    }

    public Long getInitHeight()
    {
        return initHeight;
    }
    public void setOrderNo(Long orderNo)
    {
        this.orderNo = orderNo;
    }

    public Long getOrderNo()
    {
        return orderNo;
    }
    public void setBgImageFileId(Long bgImageFileId)
    {
        this.bgImageFileId = bgImageFileId;
    }

    public Long getBgImageFileId()
    {
        return bgImageFileId;
    }

    public List<SysVisualizationScene> getChildren() {
        return children;
    }

    public void setChildren(List<SysVisualizationScene> children) {
        this.children = children;
    }

    public Long getParentIdOrSceneId() {
        return parentIdOrSceneId;
    }

    public void setParentIdOrSceneId(Long parentIdOrSceneId) {
        this.parentIdOrSceneId = parentIdOrSceneId;
    }

    public Long getTopSceneId() {
        return topSceneId;
    }

    public void setTopSceneId(Long topSceneId) {
        this.topSceneId = topSceneId;
    }

    public Long getTopSceneIdOrSceneId() {
        return topSceneIdOrSceneId;
    }

    public void setTopSceneIdOrSceneId(Long topSceneIdOrSceneId) {
        this.topSceneIdOrSceneId = topSceneIdOrSceneId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getUploadFileUrl() {
        return uploadFileUrl;
    }

    public void setUploadFileUrl(String uploadFileUrl) {
        this.uploadFileUrl = uploadFileUrl;
    }

    public String getConfigJson() {
        return configJson;
    }

    public void setConfigJson(String configJson) {
        this.configJson = configJson;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("sceneId", getSceneId())
                .append("parentId", getParentId())
                .append("projectId", getProjectId())
                .append("sceneName", getSceneName())
                .append("sceneState", getSceneState())
                .append("sceneTypeId", getSceneTypeId())
                .append("uploadFileId", getUploadFileId())
                .append("initWidth", getInitWidth())
                .append("initHeight", getInitHeight())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .append("orderNo", getOrderNo())
                .append("bgImageFileId", getBgImageFileId())
                .toString();
    }
}
