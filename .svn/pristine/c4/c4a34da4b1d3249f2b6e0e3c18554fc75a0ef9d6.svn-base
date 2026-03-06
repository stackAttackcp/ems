package com.fportal.web.controller.system;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.TreeMix;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.BillBusiCodeUtils;
import com.fportal.system.domain.*;
import com.fportal.system.service.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fportal.common.annotation.Log;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 可视化工程Controller
 *
 * @author zhouyh
 * @date 2025-06-18
 */
@RestController
@RequestMapping("/visualization/visualizationproject")
public class SysVisualizationProjectController extends BaseController {
    @Autowired
    private ISysVisualizationProjectService sysVisualizationProjectService;//可视化工程
    @Autowired
    private ISysBillBusiTypeService sysBillBusiTypeService;
    @Autowired
    private ISysUploadFileService sysUploadFileService;
    @Autowired
    private ISysVisualizationProjectTourService sysVisualizationProjectTourService;

    @Autowired
    private ISysVisualizationSceneService sysVisualizationSceneService;
    @Autowired
    private ISysVisualizationProjectTourNodeService sysVisualizationProjectTourNodeService;
    /**
     * 查询可视化工程列表【可视化工程】
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysVisualizationProject sysVisualizationProject) {
        startPage();
        List<SysVisualizationProject> list = sysVisualizationProjectService.selectSysVisualizationProjectList(sysVisualizationProject);
        return getDataTable(list);
    }

    /**
     * 导出可视化工程列表
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:export')")
    @Log(title = "可视化工程", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysVisualizationProject sysVisualizationProject) {
        List<SysVisualizationProject> list = sysVisualizationProjectService.selectSysVisualizationProjectList(sysVisualizationProject);
        ExcelUtil<SysVisualizationProject> util = new ExcelUtil<SysVisualizationProject>(SysVisualizationProject.class);
        util.exportExcel(response, list, "可视化工程数据");
    }

    /**
     * 获取可视化工程详细信息
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:query')")
    @GetMapping(value = "/{projectId}")
    public AjaxResult getInfo(@PathVariable("projectId") Long projectId) {
        return success(sysVisualizationProjectService.selectSysVisualizationProjectByProjectId(projectId));
    }

    /**
     * 新增可视化工程
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:add')")
    @Log(title = "可视化工程", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysVisualizationProject sysVisualizationProject) {
        if (sysVisualizationProject.getBusiTypeId() != null) {
            SysBillBusiType sysBillBusiType = sysBillBusiTypeService.selectSysBillBusiTypeById(sysVisualizationProject.getBusiTypeId());
            if (sysBillBusiType != null) {
                String code = BillBusiCodeUtils.getBillBusiCode(sysBillBusiType.getBusiCode(), sysBillBusiType.getTypeCode());
                sysVisualizationProject.setBusiNo(code);
            }
        }

        return toAjax(sysVisualizationProjectService.insertSysVisualizationProject(sysVisualizationProject));
    }

    /**
     * 修改可视化工程
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:edit')")
    @Log(title = "可视化工程", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysVisualizationProject sysVisualizationProject) {
        return toAjax(sysVisualizationProjectService.updateSysVisualizationProject(sysVisualizationProject));
    }

    /**
     * 删除可视化工程
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:remove')")
    @Log(title = "可视化工程", businessType = BusinessType.DELETE)
    @DeleteMapping("/{projectIds}")
    public AjaxResult remove(@PathVariable Long[] projectIds) {
        return toAjax(sysVisualizationProjectService.deleteSysVisualizationProjectByProjectIds(projectIds));
    }

    /**
     * 查询可视化文件信息列表【可视化文件信息】
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:uploadfilelist')")
    @GetMapping("/uploadfilelist")
    public TableDataInfo listUploadFile(SysUploadFile sysUploadFile)
    {
        startPage();
        List<SysUploadFile> list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
        return getDataTable(list);
    }

    /**
     * 导出可视化文件信息列表
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:uploadfileexport')")
    @Log(title = "可视化文件信息", businessType = BusinessType.EXPORT)
    @PostMapping("/exportuploadfile")
    public void exportUploadFile(HttpServletResponse response, SysUploadFile sysUploadFile) {
        List<SysUploadFile> list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
        ExcelUtil<SysUploadFile> util = new ExcelUtil<SysUploadFile>(SysUploadFile.class);
        util.exportExcel(response, list, "可视化文件信息数据");
    }

    /**
     * 获取可视化文件信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:uploadfilequery')")
    @GetMapping(value = "/uploadfileinfo/{id}")
    public AjaxResult getUploadFileInfo(@PathVariable("id") Long id) {
        return success(sysUploadFileService.selectSysUploadFileById(id));
    }

    /**
     * 新增可视化文件信息
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:uploadfileadd')")
    @Log(title = "可视化文件信息", businessType = BusinessType.INSERT)
    @PostMapping(value = "/uploadfileadd")
    public AjaxResult addUploadFile(@RequestBody SysUploadFile sysUploadFile) {
        return toAjax(sysUploadFileService.insertSysUploadFile(sysUploadFile));
    }

    /**
     * 修改可视化文件信息
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:uploadfileedit')")
    @Log(title = "可视化文件信息", businessType = BusinessType.UPDATE)
    @PutMapping(value = "uploadfileedit")
    public AjaxResult editUploadFile(@RequestBody SysUploadFile sysUploadFile) {
        return toAjax(sysUploadFileService.updateSysUploadFile(sysUploadFile));
    }

    /**
     * 删除可视化文件信息
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:uploadfileremove')")
    @Log(title = "可视化文件信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/uploadfileremove/{ids}")
    public AjaxResult removeUploadFile(@PathVariable Long[] ids) {
        return toAjax(sysUploadFileService.deleteSysUploadFileByIds(ids));
    }

    /**
     * 查询可视化场景列表【可视化场景、区域、模型】
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:visualizationscenelist')")
    @GetMapping("/visualizationscenelist")
    public TableDataInfo listVisualizationScene(SysVisualizationScene sysVisualizationScene) {
        startPage();
        List<SysVisualizationScene> list = sysVisualizationSceneService.selectSysVisualizationSceneList(sysVisualizationScene);
        return getDataTable(list);
    }

    /**
     * 获取【场景树列表】
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:visualizationscenelist')")
    @GetMapping("/sceneTree")
    public AjaxResult sceneTree(SysVisualizationScene sysVisualizationScene) {
        return success(sysVisualizationSceneService.selectSceneTreeList(sysVisualizationScene));
    }
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:visualizationscenelist')")
    @GetMapping("/visualizationscenelistonetree")
    public  List<SysVisualizationScene> listVisualizationSceneOneTree(SysVisualizationScene sysVisualizationScene) {
        SysVisualizationScene temp=new SysVisualizationScene();
        temp.setTopSceneId(sysVisualizationScene.getTopSceneId());
        //获取根节点
        SysVisualizationScene root=  sysVisualizationSceneService.selectSysVisualizationSceneBySceneId(temp.getTopSceneId());
        List<SysVisualizationScene> list = sysVisualizationSceneService.selectSysVisualizationSceneList(temp);
        if(list!=null&&list.size()>0){
            list.add(0,root);
        }else {
            list=new ArrayList<>();
            list.add(root);
        }
        return list;
    }
    /**
     * 导出可视化场景列表
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:visualizationsceneexport')")
    @Log(title = "可视化场景", businessType = BusinessType.EXPORT)
    @PostMapping("/visualizationsceneexport")
    public void exportVisualizationScene(HttpServletResponse response, SysVisualizationScene sysVisualizationScene) {
        List<SysVisualizationScene> list = sysVisualizationSceneService.selectSysVisualizationSceneList(sysVisualizationScene);
        ExcelUtil<SysVisualizationScene> util = new ExcelUtil<SysVisualizationScene>(SysVisualizationScene.class);
        util.exportExcel(response, list, "可视化场景数据");
    }

    /**
     * 获取可视化场景详细信息
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:visualizationscenequery')")
    @GetMapping(value = "/visualizationscenequery/{sceneId}")
    public AjaxResult getVisualizationSceneInfo(@PathVariable("sceneId") Long sceneId) {
        return success(sysVisualizationSceneService.selectSysVisualizationSceneBySceneId(sceneId));
    }




    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:visualizationscenelist')")
    @GetMapping("/listScenefile")
    public List<SysUploadFile> listScenefile(SysUploadFile sysUploadFile) {
        List<SysUploadFile> list = sysUploadFileService.selectSysUploadFileList(sysUploadFile);
        return list;
    }

    /**
     * 新增可视化场景
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:visualizationsceneadd')")
    @Log(title = "可视化场景", businessType = BusinessType.INSERT)
    @PostMapping(value = "visualizationsceneadd")
    public AjaxResult addVisualizationScene(@RequestBody SysVisualizationScene sysVisualizationScene) {
        if (sysVisualizationSceneService.insertSysVisualizationScene(sysVisualizationScene) > 0) {
            SysVisualizationScene add = sysVisualizationSceneService.selectSysVisualizationSceneByUI(sysVisualizationScene);
            return AjaxResult.success(add.getSceneId());
        } else {
            return AjaxResult.error();
        }
    }

    /**
     * 修改可视化场景
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:visualizationsceneedit')")
    @Log(title = "可视化场景", businessType = BusinessType.UPDATE)
    @PutMapping(value = "visualizationsceneedit")
    public AjaxResult editVisualizationScene(@RequestBody SysVisualizationScene sysVisualizationScene) {
        return toAjax(sysVisualizationSceneService.updateSysVisualizationScene(sysVisualizationScene));
    }

    /**
     * 删除可视化场景
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:visualizationsceneremove')")
    @Log(title = "可视化场景", businessType = BusinessType.DELETE)
    @DeleteMapping("/visualizationsceneremove/{sceneIds}")
    public AjaxResult removeVisualizationScene(@PathVariable Long[] sceneIds) {
        return toAjax(sysVisualizationSceneService.deleteSysVisualizationSceneBySceneIds(sceneIds));
    }
    //巡游
    /**
     * 查询可视化工程巡游列表
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tourlist')")
    @GetMapping("/tourlist")
    public TableDataInfo listTour(SysVisualizationProjectTour sysVisualizationProjectTour)
    {
        startPage();
        List<SysVisualizationProjectTour> list = sysVisualizationProjectTourService.selectSysVisualizationProjectTourList(sysVisualizationProjectTour);
        return getDataTable(list);
    }

    /**
     * 导出可视化工程巡游列表
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tourexport')")
    @Log(title = "可视化工程巡游", businessType = BusinessType.EXPORT)
    @PostMapping("/tourexport")
    public void exportTour(HttpServletResponse response, SysVisualizationProjectTour sysVisualizationProjectTour)
    {
        List<SysVisualizationProjectTour> list = sysVisualizationProjectTourService.selectSysVisualizationProjectTourList(sysVisualizationProjectTour);
        ExcelUtil<SysVisualizationProjectTour> util = new ExcelUtil<SysVisualizationProjectTour>(SysVisualizationProjectTour.class);
        util.exportExcel(response, list, "可视化工程巡游数据");
    }

    /**
     * 获取可视化工程巡游详细信息
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tourquery')")
    @GetMapping(value = "/tourquery/{id}")
    public AjaxResult getTourInfo(@PathVariable("id") Long id)
    {
        return success(sysVisualizationProjectTourService.selectSysVisualizationProjectTourById(id));
    }

    /**
     * 新增可视化工程巡游
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:touradd')")
    @Log(title = "可视化工程巡游", businessType = BusinessType.INSERT)
    @PostMapping(value = "touradd")
    public AjaxResult addTour(@RequestBody SysVisualizationProjectTour sysVisualizationProjectTour)
    {
        if(sysVisualizationProjectTourService.insertSysVisualizationProjectTour(sysVisualizationProjectTour)>0){
            SysVisualizationProjectTour add=sysVisualizationProjectTourService.selectSysVisualizationProjectTourByUI(sysVisualizationProjectTour);
            return AjaxResult.success(add.getId());
        }else {
            return AjaxResult.error();
        }
    }

    /**
     * 修改可视化工程巡游
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:touredit')")
    @Log(title = "可视化工程巡游", businessType = BusinessType.UPDATE)
    @PutMapping(value = "touredit")
    public AjaxResult editTour(@RequestBody SysVisualizationProjectTour sysVisualizationProjectTour)
    {
        return toAjax(sysVisualizationProjectTourService.updateSysVisualizationProjectTour(sysVisualizationProjectTour));
    }

    /**
     * 删除可视化工程巡游
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tourremove')")
    @Log(title = "可视化工程巡游", businessType = BusinessType.DELETE)
    @DeleteMapping("/tourremove/{ids}")
    public AjaxResult removeTour(@PathVariable Long[] ids)
    {
        return toAjax(sysVisualizationProjectTourService.deleteSysVisualizationProjectTourByIds(ids));
    }

    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tourquery')")
    @GetMapping(value = "/tourTree")
    public AjaxResult meterTree(SysVisualizationProjectTour sysVisualizationProjectTour)
    {
        AjaxResult ajax = AjaxResult.success();
//        List<Long> meterids=deptService.selectMeterListByRoleId(roleId);
//        List<String> list=new ArrayList<>();
//        for(Long id:meterids){
//            list.add("M"+id);
//        }
//        ajax.put("checkedKeys", list);
        SysVisualizationProjectTourNode node=  new SysVisualizationProjectTourNode();
        node.setProjectId(sysVisualizationProjectTour.getProjectId());
        List<SysVisualizationProjectTourNode> nodeList = sysVisualizationProjectTourNodeService.selectSysVisualizationProjectTourNodeList(node);
        List<TreeMix> TourList=sysVisualizationProjectTourService.selectTourMixTreeList(sysVisualizationProjectTour);
        if(TourList!=null&&TourList.size()>0){
            for(TreeMix tourTree:TourList){
                TreeMixExtend.loadTreeTourNode(tourTree,nodeList);
            }
        }
        ajax.put("tourTree",TourList);
        return ajax;
    }

    //巡游-路径排序
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tournodeadd')")
    @Log(title = "可视化工程巡游路径", businessType = BusinessType.UPDATE)
    @PostMapping(value = "saveordertournode")
    public AjaxResult saveOrderTourNode(@RequestBody TreeMix tourTree)
    {
        List<TreeMix> list=tourTree.getChildren();
        List<SysVisualizationProjectTourNode> nodeList=new ArrayList<>();
        if(list!=null&&list.size()>0){
            //先获取原有位置
            SysVisualizationProjectTourNode oldQuery=new SysVisualizationProjectTourNode();
            oldQuery.setTourId(tourTree.getOriginId());
            List<SysVisualizationProjectTourNode> listOld = sysVisualizationProjectTourNodeService.selectSysVisualizationProjectTourNodeList(oldQuery);
            Hashtable<Long,Long> oldMap=new Hashtable<>();
            for(Integer i=0;i<listOld.size();i++)
            {
                //原始排序值
                oldMap.put(listOld.get(i).getId(),listOld.get(i).getOrderNo());
            }

            for(Integer i=0;i<list.size();i++)
            {
                if(oldMap.containsKey(list.get(i).getOriginId())){
                    if(oldMap.get(list.get(i).getOriginId())!=(long)(i+1)){
                        //需要调整
                        SysVisualizationProjectTourNode node=new SysVisualizationProjectTourNode();
                        node.setId(list.get(i).getOriginId());
                        node.setOrderNo((long)(i+1));
                        node.setUpdateBy(getUsername());
                        nodeList.add(node);
                    }
                }
            }
            if(nodeList!=null&&nodeList.size()>0){
                //执行更新
                return toAjax( sysVisualizationProjectTourNodeService.saveOrderTourNode(nodeList));
            }else {
                AjaxResult.success("排序已一致，无需保存");
            }
        }else {
            return AjaxResult.error("没有巡游路径，无法保存排序");
        }
        return AjaxResult.error("排序保存错误");
    }
    //可视化巡游路径
    /**
     * 查询可视化工程巡游路径列表
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tournodelist')")
    @GetMapping("/tournodelist")
    public TableDataInfo listTourNode(SysVisualizationProjectTourNode sysVisualizationProjectTourNode)
    {
        startPage();
        List<SysVisualizationProjectTourNode> list = sysVisualizationProjectTourNodeService.selectSysVisualizationProjectTourNodeList(sysVisualizationProjectTourNode);
        return getDataTable(list);
    }

    /**
     * 导出可视化工程巡游路径列表
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tournodeexport')")
    @Log(title = "可视化工程巡游路径", businessType = BusinessType.EXPORT)
    @PostMapping("/tournodeexport")
    public void exportTourNode(HttpServletResponse response, SysVisualizationProjectTourNode sysVisualizationProjectTourNode)
    {
        List<SysVisualizationProjectTourNode> list = sysVisualizationProjectTourNodeService.selectSysVisualizationProjectTourNodeList(sysVisualizationProjectTourNode);
        ExcelUtil<SysVisualizationProjectTourNode> util = new ExcelUtil<SysVisualizationProjectTourNode>(SysVisualizationProjectTourNode.class);
        util.exportExcel(response, list, "可视化工程巡游路径数据");
    }

    /**
     * 获取可视化工程巡游路径详细信息
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tournodequery')")
    @GetMapping(value = "/tournodequery/{id}")
    public AjaxResult getTourNodequeryInfo(@PathVariable("id") Long id)
    {
        return success(sysVisualizationProjectTourNodeService.selectSysVisualizationProjectTourNodeById(id));
    }

    /**
     * 新增可视化工程巡游路径
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tournodeadd')")
    @Log(title = "可视化工程巡游路径", businessType = BusinessType.INSERT)
    @PostMapping(value = "tournodeadd")
    public AjaxResult addTourNode(@RequestBody SysVisualizationProjectTourNode sysVisualizationProjectTourNode)
    {
        if(sysVisualizationProjectTourNodeService.insertSysVisualizationProjectTourNode(sysVisualizationProjectTourNode)>0){
            SysVisualizationProjectTourNode node=  sysVisualizationProjectTourNodeService.selectSysVisualizationProjectTourNodeByUI(sysVisualizationProjectTourNode);
            return  AjaxResult.success(node.getId());
        }else {
            return AjaxResult.error();
        }

    }

    /**
     * 修改可视化工程巡游路径
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tournodeedit')")
    @Log(title = "可视化工程巡游路径", businessType = BusinessType.UPDATE)
    @PutMapping(value = "tournodeedit")
    public AjaxResult editTourNode(@RequestBody SysVisualizationProjectTourNode sysVisualizationProjectTourNode)
    {
        return toAjax(sysVisualizationProjectTourNodeService.updateSysVisualizationProjectTourNode(sysVisualizationProjectTourNode));
    }

    /**
     * 删除可视化工程巡游路径
     */
    @PreAuthorize("@ss.hasPermi('visualization:visualizationproject:tournoderemove')")
    @Log(title = "可视化工程巡游路径", businessType = BusinessType.DELETE)
    @DeleteMapping("/tournoderemove/{ids}")
    public AjaxResult removeTourNode(@PathVariable Long[] ids)
    {
        return toAjax(sysVisualizationProjectTourNodeService.deleteSysVisualizationProjectTourNodeByIds(ids));
    }
}
