package com.fportal.web.controller.system;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.fportal.common.core.domain.TreeMix;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.utils.BillBusiCodeUtils;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.common.utils.TimeUnits;
import com.fportal.system.domain.SysBillBusiType;
import com.fportal.system.domain.SysNoticeUser;
import com.fportal.system.domain.SysUploadFile;
import com.fportal.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fportal.common.annotation.Log;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.common.enums.BusinessType;
import com.fportal.system.domain.SysNotice;

/**
 * 公告 信息操作处理
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/notice")
public class SysNoticeController extends BaseController
{
    @Autowired
    private ISysNoticeService noticeService;
    @Autowired
    private ISysBillBusiTypeService sysBillBusiTypeService;

    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private ISysUploadFileService sysUploadFileService;
    @Autowired
    private ISysNoticeUserService sysNoticeUserService;
    /**
     * 获取通知公告列表
     */
    @PreAuthorize("@ss.hasPermi('system:notice:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysNotice notice)
    {
        startPage();
        List<SysNotice> list = noticeService.selectNoticeList(notice);
        //获取通知的附件
        for (SysNotice obj:list)
        {
            SysUploadFile file=new SysUploadFile();
            file.setBusiClassId(obj.getBusiClassId());
            file.setBusiId(obj.getNoticeId());
            file.setBusiNo(obj.getBusiNo());
            file.setBusiTypeId(obj.getBusiTypeId());
            file.setFileState(1L);
            obj.setUploadFileList(sysUploadFileService.selectSysUploadFileList(file));
        }
        return getDataTable(list);
    }
    ////获取业务小类下拉
    @PreAuthorize("@ss.hasPermi('system:notice:list')")
    @GetMapping("/billbusitypeselect")
    public AjaxResult getSysBillBusiTypeSelect(Long busiClassId) {
        AjaxResult ajax = AjaxResult.success();
        SysBillBusiType sysBillBusiType = new SysBillBusiType();
        sysBillBusiType.setBusiClassId(busiClassId);
        sysBillBusiType.setInUse(1);
        List<SysBillBusiType> list = sysBillBusiTypeService.selectSysBillBusiTypeList(sysBillBusiType);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "busiType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }
    /**
     * 获取【组织机构部门树】列表
     */
    @PreAuthorize("@ss.hasPermi('system:notice:list')")
    @GetMapping("/deptTree")
    public AjaxResult deptTree(SysDept dept)
    {
        return success(deptService.selectOrgTreeList(dept));
    }
    /**
     * 获取部门-人员混合树列表
     */
    @PreAuthorize("@ss.hasPermi('system:notice:list')")
    @GetMapping("/deptPersonTree")
    public AjaxResult deptPersonTree(SysDept dept)
    {
        SysUser user=new SysUser();
         List<SysUser> userList= userService.selectUserList(user);
         List<TreeMix> deptList=deptService.selectOrgMixTreeList(dept);
         if(deptList!=null&&deptList.size()>0){
             for(TreeMix deptTree:deptList){
                 deptTree.loadTreeUser(userList);
             }
         }
        return success(deptList);
    }
    /**
     * 根据通知公告编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:notice:query')")
    @GetMapping(value = "/{noticeId}")
    public AjaxResult getInfo(@PathVariable Long noticeId)
    {
        SysNotice notice=noticeService.selectNoticeById(noticeId);
        if(notice.getNoticeUsers()!=null&&notice.getNoticeUsers().length()>0){
          String[] noticeRanges=  notice.getNoticeUsers().split(",");
            notice.setNoticeRanges(noticeRanges);
        }
        SysUploadFile file=new SysUploadFile();
        file.setBusiClassId(notice.getBusiClassId());
        file.setBusiId(notice.getNoticeId());
        file.setBusiNo(notice.getBusiNo());
        file.setBusiTypeId(notice.getBusiTypeId());
        file.setFileState(1L);
        notice.setUploadFileList(sysUploadFileService.selectSysUploadFileList(file));
        return success(notice);
    }

    /**
     * 新增通知公告
     */
    @PreAuthorize("@ss.hasPermi('system:notice:add')")
    @Log(title = "通知公告", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysNotice notice)
    {
        //预处理，生成唯一的流水单号
        if (notice.getBusiTypeId() != null) {
            SysBillBusiType sysBillBusiType = sysBillBusiTypeService.selectSysBillBusiTypeById(notice.getBusiTypeId());
            if (sysBillBusiType != null) {
                String code = BillBusiCodeUtils.getBillBusiCode(sysBillBusiType.getBusiCode(), sysBillBusiType.getTypeCode());
                notice.setBusiNo(code);
            }
        }
        if(notice.getNoticeRanges()!=null&&notice.getNoticeRanges().length>0){
            //通知范围处理
            String result =  String.join(",", notice.getNoticeRanges());
            notice.setNoticeUsers(result);
        }else {
            notice.setNoticeUsers("");
        }

        notice.setNoticeType("0");//后面删除字段
        notice.setCreateBy(getUsername());
        try {
            notice.setCreateDay(TimeUnits.getDateToday());
        } catch (ParseException e) {
            e.printStackTrace();
        }
        //获取生成的id
        if(noticeService.insertNotice(notice)>0)
        {
            SysNotice noticeAdd  =noticeService.selectNoticeByUi(notice);
            noticeAdd.setNoticeContent("");
            return  success(noticeAdd);
        }else {
            return  error("新增保存失败！");
        }
    }

    /**
     * 修改通知公告
     */
    @PreAuthorize("@ss.hasPermi('system:notice:edit')")
    @Log(title = "通知公告", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysNotice notice)
    {
        if(notice.getNoticeRanges()!=null&&notice.getNoticeRanges().length>0){
            //通知范围处理
            String result =  String.join(",", notice.getNoticeRanges());
            notice.setNoticeUsers(result);
        }else {
            notice.setNoticeUsers("");
        }
        //处理需要删除的文件
        if(notice.getDeleteFileIds()!=null&&notice.getDeleteFileIds().length>0)
        {

            SysUploadFile file=new SysUploadFile();
            file.setBusiClassId(file.getBusiClassId());
            file.setBusiId(notice.getNoticeId());
            file.setBusiNo(notice.getBusiNo());
            file.setBusiTypeId(notice.getBusiTypeId());
            file.setFileState(1L);
           List<SysUploadFile>  listFiles = sysUploadFileService.selectSysUploadFileList(file);
           if(listFiles!=null&&listFiles.size()>0){
               //为了文件安全，只匹配关联的文件【待完成】
               List<Long> idList=new ArrayList<>();
               for(Long id :notice.getDeleteFileIds()){
                   List<SysUploadFile> tempFileList=   listFiles.stream().filter(r -> r.getId()==id).collect(Collectors.toList());
                   if(tempFileList!=null&&tempFileList.size()>0){
                       idList.add(id);
                   }
               }
               Long[] updateIds=idList.toArray(new Long[0]);
               SysUploadFile fileUpdateState=new SysUploadFile();
               fileUpdateState.setFileState(0L);
               fileUpdateState.setIds(updateIds);
               sysUploadFileService.updateSysUploadFileStateByIds(fileUpdateState);
               sysUploadFileService.deleteSysUploadFileByIds(updateIds);
           }
        }

        //所有的状态，保存后，都是编辑中
        notice.setStatus("0");
        notice.setUpdateBy(getUsername());
        return toAjax(noticeService.updateNotice(notice));
    }
    /**
     * 更改发布状态0,1,4,5
     */
    @PreAuthorize("@ss.hasPermi('system:notice:edit')")
    @PutMapping("/changeStatus")
    public AjaxResult editStatus(@Validated @RequestBody SysNotice notice)
    {
        if("0".equals(notice.getStatus())||"1".equals(notice.getStatus())||"4".equals(notice.getStatus())||"5".equals(notice.getStatus())){
            SysNotice obj= noticeService.selectNoticeById(notice.getNoticeId());
            if("4".equals(notice.getStatus())){
                //发布要做的处理，要判断是通知还是公告
                if("2".equals(obj.getStatus())){
                    obj.setStatus(notice.getStatus());
                    obj.setPublishBy(getUsername());
                    try {
                        obj.setPublishTime(TimeUnits.getDateNow());
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                    //需要根据通知类型，生成通知到用户【待完成】
                    if(obj.getBusiTypeId()==4)
                    {
                        String msg="";
                        SysNoticeUser sysNoticeUser=new SysNoticeUser();
                        sysNoticeUser.setNoticeId(notice.getNoticeId());
                        List<SysNoticeUser> list=  sysNoticeUserService.selectSysNoticeUserList(sysNoticeUser);
                        if(list!=null&&list.size()>0){
                            Long[] ids=new Long[list.size()];
                            sysNoticeUserService.deleteSysNoticeUserByIds(ids);
                        }
                        //已通知的人员列表
                        String[] userIds= obj.getNoticeUsers().split(",");
                        if(userIds!=null&&userIds.length>0){
                            for (String id:userIds) {
                                try{
                                    if(id.startsWith("U")){
                                        id=id.substring(1);
                                        SysNoticeUser add=new SysNoticeUser();
                                        add.setNoticeId(obj.getNoticeId());
                                        add.setUserId(Long.parseLong(id));
                                        add.setCreateDay(TimeUnits.getDateToday());
                                        add.setCreateBy(getUsername());
                                        add.setPublishTime(TimeUnits.getDateNow());
                                        add.setMessageState("1");
                                        sysNoticeUserService.insertSysNoticeUser(add);
                                    }
                                }catch (Exception e){
                                    //单个用户通知异常
                                    msg+=id+"通知异常，";
                                }

                            }
                        }
                        if(msg.length()>0){
                            return error("通知人员异常："+msg);
                        }
                    }
                    return toAjax(noticeService.updateNotice(obj));
                }else {
                    //不用审核
                    return   error("当前状态不能发布");
                }
            }else {
                //直接更新
                obj.setStatus(notice.getStatus());
                return toAjax(noticeService.updateNotice(obj));
            }
        }else {
            return error("不支持的修改状态");
        }
    }
    /**
     * 审核通知公告
     */
    @PreAuthorize("@ss.hasPermi('system:notice:audit')")
    @PutMapping("/audit")
    public AjaxResult audit(@Validated @RequestBody SysNotice notice)
    {
        if("2".equals(notice.getStatus())||"3".equals(notice.getStatus())){
            SysNotice obj= noticeService.selectNoticeById(notice.getNoticeId());
            if("1".equals(obj.getStatus())){
                obj.setStatus(notice.getStatus());
                obj.setRemark(notice.getRemark());
                obj.setUpdateBy(getUsername());
                try {
                    obj.setAuditTime(TimeUnits.getDateNow());
                } catch (ParseException e) {
                    e.printStackTrace();
                }
               return toAjax(noticeService.updateNotice(obj));
            }else {
                //不用审核
                return   error("当前状态不需要审核");
            }
        }else {
            return error("不支持的审核状态");
        }
    }
    /**
     * 删除通知公告
     */
    @PreAuthorize("@ss.hasPermi('system:notice:remove')")
    @Log(title = "通知公告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{noticeIds}")
    public AjaxResult remove(@PathVariable Long[] noticeIds)
    {
        return toAjax(noticeService.deleteNoticeByIds(noticeIds));
    }
    //查看通知
    /**
     * 查询通知用户列表
     */
    @PreAuthorize("@ss.hasPermi('system:notice:list')")
    @GetMapping("/noticeuserlist")
    public TableDataInfo noticeUserList(SysNoticeUser sysNoticeUser)
    {
        startPage();
        List<SysNoticeUser> list = sysNoticeUserService.selectSysNoticeUserList(sysNoticeUser);
        return getDataTable(list);
    }
}
