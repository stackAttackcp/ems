package com.fportal.system.domain;

import com.fportal.common.core.domain.TreeMix;
import com.fportal.common.core.domain.entity.SysUser;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author zhouyh
 * @date 2025/6/27 14:27
 * @description: 混合树拓展【解决循环引用】
 */
public class TreeMixExtend extends TreeMix{


    public TreeMixExtend(EmsMeters meter){
       setOriginId(meter.getId());
       setNodeType(2);
       setIcon(meter.getIcon());
       setValue("M"+meter.getId());
       setId("M"+meter.getId());
       setLabel(meter.getMetername());
        //this.children = user.getChildren().stream().map(TreeMix::new).collect(Collectors.toList());
    }

    //巡游
    public TreeMixExtend(SysVisualizationProjectTour sysVisualizationProjectTour){
        setOriginId(sysVisualizationProjectTour.getId());
        setNodeType(1);
        setValue("T"+sysVisualizationProjectTour.getId());
        setId("T"+sysVisualizationProjectTour.getId());
        setLabel(sysVisualizationProjectTour.getTourName());
        List<TreeMix> l=new ArrayList<>();
        setChildren(l);
    }
    //巡游-节点
    public TreeMixExtend(SysVisualizationProjectTourNode sysVisualizationProjectTourNode){
        setOriginId(sysVisualizationProjectTourNode.getId());
        setNodeType(2);
        setValue("N"+sysVisualizationProjectTourNode.getId());
        setId("N"+sysVisualizationProjectTourNode.getId());
        setLabel(sysVisualizationProjectTourNode.getNodeName());
    }
    //加载【机构】节点下面的【仪表】
    public static void loadTreeMeter(TreeMix parent,List<EmsMeters> meters){
        //加载本机构下的用户
        if(meters!=null&&meters.size()>0){
            List<EmsMeters> result = meters.stream()
                    .filter(obj -> obj.getOrgid().equals(parent.getOriginId()))
                    .collect(Collectors.toList());
            if(result!=null&&result.size()>0){
                for(EmsMeters meter :result){
                    TreeMix userTree=new TreeMixExtend(meter);
                    parent.getChildren().add(userTree);
                }
            }
        }
        //加载子机构下的仪表
        if(parent.getChildren()!=null&&parent.getChildren().size()>0){
            for(TreeMix treeMix :parent.getChildren()){
                if(treeMix.getNodeType()==0){
                    TreeMixExtend.loadTreeMeter(treeMix,meters);
                }
            }
        }
    }
    //加载【巡游】节点下面的【路径】
    public static void loadTreeTourNode(TreeMix parent,List<SysVisualizationProjectTourNode>  sysVisualizationProjectTourNodes){
        //加载本机构下的用户
        if(sysVisualizationProjectTourNodes!=null&&sysVisualizationProjectTourNodes.size()>0){
            List<SysVisualizationProjectTourNode> result = sysVisualizationProjectTourNodes.stream()
                    .filter(obj -> obj.getTourId().equals(parent.getOriginId()))
                    .collect(Collectors.toList());
            if(result!=null&&result.size()>0){
                for(SysVisualizationProjectTourNode node :result){
                    TreeMix tourNode=new TreeMixExtend(node);
                    parent.getChildren().add(tourNode);
                }
            }
        }
        //加载子机构下的仪表
        if(parent.getChildren()!=null&&parent.getChildren().size()>0){
            for(TreeMix treeMix :parent.getChildren()){
                if(treeMix.getNodeType()==0){
                    TreeMixExtend.loadTreeTourNode(treeMix,sysVisualizationProjectTourNodes);
                }
            }
        }
    }

}
