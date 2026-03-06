package com.fportal.system.domain;

import com.fportal.common.core.domain.TreeSelect;

import java.util.stream.Collectors;

/**
 * @author zhouyh
 * @date 2025/6/18 16:18
 * @description: 树拓展
 */
public class TreeSelectExtend  extends TreeSelect {

    //场景树拓展
    public TreeSelectExtend(SysVisualizationScene scene)
    {
        setId(scene.getSceneId());
        setLabel(scene.getSceneName());
        setPropId1(scene.getSceneTypeId());
        setChildren(scene.getChildren().stream().map(TreeSelectExtend::new).collect(Collectors.toList()));
    }

    /*
     * @Author  zhouyh
     * @Description 点位树
     * @Date 13:35 2025/7/9
     * @Param [tag]
     * @return
     **/
    public TreeSelectExtend(SysTagInfo tag){
        if(tag.getTagSourceType()==1){
            setId(tag.getTagId());
            setLabel(tag.getLongName());
            setPropId1(tag.getId());//系统中的主键
            //截取点长名
            if(tag.getLongName().equals("\\")){
                setLabel("根节点");
            }else {
                //截取最后节点
               String[] names= tag.getLongName().split("\\\\");
               setLabel(names[names.length-1]);
            }

            setChildren(tag.getChildren().stream().map(TreeSelectExtend::new).collect(Collectors.toList()));
        }else {
            setId(tag.getTagId());
            setLabel(tag.getLongName());
            setPropId1(tag.getId());//系统中的主键
            setChildren(tag.getChildren().stream().map(TreeSelectExtend::new).collect(Collectors.toList()));
        }
    }
}
