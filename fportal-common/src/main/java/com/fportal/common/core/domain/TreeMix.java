package com.fportal.common.core.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fportal.common.constant.UserConstants;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.utils.StringUtils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author zhouyh
 * @date 2025/6/9 10:54
 * @description: 混合树
 */
public class TreeMix implements Serializable {
    //适配前端树组件
    private String id;
    private String value;
    private String label;
    //0部门1人员2仪表
    private int nodeType;
    //图标
    private String icon;
    //原始id
    private Long originId;
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<TreeMix> children;

    public TreeMix() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getNodeType() {
        return nodeType;
    }

    public void setNodeType(int nodeType) {
        this.nodeType = nodeType;
    }

    public List<TreeMix> getChildren() {
        return children;
    }

    public void setChildren(List<TreeMix> children) {
        this.children = children;
    }

    public Long getOriginId() {
        return originId;
    }

    public void setOriginId(Long originId) {
        this.originId = originId;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public TreeMix(SysDept dept)
    {
        this.originId=dept.getDeptId();
        this.nodeType=0;
        this.icon=dept.getIcon();
        this.value = "D"+dept.getDeptId().toString();
        this.id= "D"+dept.getDeptId().toString();
        this.label = dept.getDeptName();
        //this.children = dept.getChildren().stream().map(TreeMix::new).collect(Collectors.toList());
        this.children=this.buildMixTree(dept.getChildren(),dept.getDeptId());
    }
    public TreeMix(SysUser user)
    {
        this.originId=user.getUserId();
        this.nodeType=1;
        this.value = "U"+user.getUserId();
        this.id= "U"+user.getUserId();
        this.label = user.getNickName();
        //this.children = user.getChildren().stream().map(TreeMix::new).collect(Collectors.toList());
    }

    //加载【机构】节点下面的【用户】
    public void loadTreeUser(List<SysUser> users){
        //加载本机构下的用户
        if(users!=null&&users.size()>0){
            List<SysUser> result = users.stream()
                    .filter(obj -> obj.getDeptId().equals(this.originId))
                    .collect(Collectors.toList());
            if(result!=null&&result.size()>0){
                for(SysUser user :result){
                    TreeMix userTree=new TreeMix(user);
                    this.children.add(userTree);
                }
            }
        }
        //加载子机构下的用户
        if(this.children!=null&&this.children.size()>0){
            for(TreeMix treeMix :this.children){
                if(treeMix.getNodeType()==0){
                    treeMix.loadTreeUser(users);
                }
            }
        }
    }

    public List<TreeMix> buildMixTree(List<SysDept> nodes, Long parentId) {
        List<TreeMix> tree = new ArrayList<>();
        for (SysDept node : nodes) {
            if (node.getParentId() == parentId) {
                TreeMix newNode=new TreeMix(node);
               // newNode.value=node.getDeptId();
                //node.children = buildTree(nodes, node.getDeptId());
                tree.add(newNode);
            }
        }
        return tree;
    }

}
