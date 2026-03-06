package com.fportal.web.controller.system;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectArrayItemString;
import com.fportal.common.utils.SelectUtils;
import com.fportal.common.utils.TimeUnits;
import com.fportal.common.utils.http.HttpClientUtil;
import com.fportal.system.domain.*;
import com.fportal.system.service.*;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Value;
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
 * 点位信息Controller
 *
 * @author zhouyh
 * @date 2025-07-07
 */
@RestController
@RequestMapping("/alarm/taginfo")
public class SysTagInfoController extends BaseController {
    @Autowired
    private ISysTagInfoService sysTagInfoService;
    @Autowired
    private ISysNodeTypeService sysNodeTypeService;//仪表类型
    @Autowired
    private IEmsMetersService emsMetersService;
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private IEmsMeterTemplateService emsMeterTemplateService;//仪表和设备模板
    @Autowired
    private IEmsMeterTemplateParamService emsMeterTemplateParamService;//仪表和设备模板参数
    @Autowired
    private IEmsMeterparamsService emsMeterparamsService;
    @Autowired
    private IEmsNodeparamsService emsNodeparamsService;
    @Autowired
    private IEmsTagAlarmRuleService emsTagAlarmRuleService;
    @Value("${realhistorydata.usetype}")
    private String realhistorydata_usetype;
    @Value("${psapacewebapi.url}")
    private String psapacewebapi_url;

    /**
     * 查询点位信息列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysTagInfo sysTagInfo) {
        startPage();
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoList(sysTagInfo);
        return getDataTable(list);
    }

    /**
     * 导出点位信息列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:export')")
    @Log(title = "点位信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysTagInfo sysTagInfo) {
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoList(sysTagInfo);
        ExcelUtil<SysTagInfo> util = new ExcelUtil<SysTagInfo>(SysTagInfo.class);
        util.exportExcel(response, list, "点位信息数据");
    }

    /**
     * 获取点位信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(sysTagInfoService.selectSysTagInfoById(id));
    }

    /**
     * 新增点位信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:add')")
    @Log(title = "点位信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysTagInfo sysTagInfo) {
        return toAjax(sysTagInfoService.insertSysTagInfo(sysTagInfo));
    }

    /**
     * 修改点位信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:edit')")
    @Log(title = "点位信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysTagInfo sysTagInfo) {
        return toAjax(sysTagInfoService.updateSysTagInfo(sysTagInfo));
    }

    /**
     * 删除点位信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:remove')")
    @Log(title = "点位信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(sysTagInfoService.deleteSysTagInfoByIds(ids));
    }

    @PreAuthorize("@ss.hasPermi('alarm:taginfo:edit')")
    @Log(title = "点位信息状态切换", businessType = BusinessType.UPDATE)
    @PutMapping("/editstate")
    public AjaxResult editFileState(@RequestBody  SysTagInfo sysTagInfo)
    {
        return toAjax(sysTagInfoService.updateUseStateByIds(sysTagInfo));
    }

    /*
     * @Author  zhouyh
     * @Description 获取点位树列表【需要根据启用类型做判断】
     * @Date 10:11 2025/7/9
     * @Param [sysTagInfo]
     * @return com.fportal.common.core.domain.AjaxResult
     **/
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:list')")
    @GetMapping("/tagTree")
    public AjaxResult tagTree(SysTagInfo sysTagInfo) {
        return success(sysTagInfoService.selectTagTreeList(sysTagInfo));
    }

    /*
     * @Author  zhouyh
     * @Description 同步点位信息
     * @Date 14:46 2025/7/8
     * @Param
     * @return com.fportal.common.core.domain.AjaxResult
     **/
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:gettagfromreal')")
    @Log(title = "同步点位信息", businessType = BusinessType.INSERT)
    @PostMapping(value = "/gettagfromreal")
    public AjaxResult RefreshTag(@RequestBody SysTagInfo sysTagInfo) {
        AjaxResult ajax = AjaxResult.success();
//        if(! realhistorydata_usetype.isEmpty()&& realhistorydata_usetype.length()>0){
//            //判断开关暂时不启用
//        }
        Long tagSourceType = sysTagInfo.getTagSourceType();//只处理当前的
        try {
            if (tagSourceType == 1L) {
                Map<String, Object> p2 = new HashMap<>();
                p2.put("fieldnames", "TagId,LongName,IsNode,ParentId,Desc,DataType,TagType");
                //p2.put("tagnames", "/demo");
                String res = HttpClientUtil.doPostJson(psapacewebapi_url + "/Point", JSONObject.toJSONString(p2), null);
                JSONObject resJSON = (JSONObject) JSONObject.parse(res);
                sysTagInfo = new SysTagInfo();
                sysTagInfo.setTagSourceType(tagSourceType);
                List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoList(sysTagInfo);
                if (resJSON.getString("code").equals("0")) {
                    JSONObject dataJSON = resJSON.getJSONObject("data");
                    JSONArray valuesArray = dataJSON.getJSONArray("values");
                    List<SysTagInfo> listUpdate = new ArrayList<>();
                    List<SysTagInfo> tempList = new ArrayList<>();
                    Boolean update = false;
                    for (Integer i = 0; i < valuesArray.size(); i++) {
                        update = false;
                        String longname = valuesArray.getJSONObject(i).getString("LongName").replace("/", "\\");
                        if (list != null && list.size() > 0) {
                            //查看点位是否已经存在
                            tempList = list.stream()
                                    .filter(p -> p.getTagSourceType() == tagSourceType)
                                    .filter(p -> p.getLongName().toUpperCase().equals(longname.toUpperCase()))
                                    .collect(Collectors.toList());
                            if (tempList != null && tempList.size() > 0) {
                                //需要更新【执行更新】
                                update = true;
                                listUpdate.add(tempList.get(0));
                                sysTagInfo = tempList.get(0);
                                sysTagInfo.setDataType(getWebAPIDataTypeMap(valuesArray.getJSONObject(i).getLong("DataType")));
                                sysTagInfo.setIsNode(valuesArray.getJSONObject(i).getLong("IsNode"));
                                sysTagInfo.setTagId(valuesArray.getJSONObject(i).getLong("TagId"));
                                sysTagInfo.setParentId(valuesArray.getJSONObject(i).getLong("ParentId"));
                                sysTagInfo.setTagDesc(valuesArray.getJSONObject(i).getString("Desc"));
                                sysTagInfo.setUseState(1L);
                                sysTagInfo.setRefreshTime(TimeUnits.getDateNow());
                                try {
                                    sysTagInfoService.updateSysTagInfo(sysTagInfo);
                                    Thread.sleep(1);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                        if (!update) {
                            //新增
                            sysTagInfo = new SysTagInfo();
                            sysTagInfo.setTagSourceType(tagSourceType);//需要处理没有的点位信息
                            sysTagInfo.setSourceTagState(1L);
                            sysTagInfo.setUseState(1L);
                            sysTagInfo.setLongName(longname);
                            sysTagInfo.setDataType(getWebAPIDataTypeMap(valuesArray.getJSONObject(i).getLong("DataType")));//需要转换
                            sysTagInfo.setIsNode(valuesArray.getJSONObject(i).getLong("IsNode"));
                            sysTagInfo.setTagId(valuesArray.getJSONObject(i).getLong("TagId"));
                            sysTagInfo.setParentId(valuesArray.getJSONObject(i).getLong("ParentId"));
                            sysTagInfo.setTagDesc(valuesArray.getJSONObject(i).getString("Desc"));
                            sysTagInfo.setRefreshTime(TimeUnits.getDateNow());
                            try {
                                sysTagInfoService.insertSysTagInfo(sysTagInfo);
                                Thread.sleep(1);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    //处理没有的点位信息
                    if (list != null && list.size() > 0) {
                        for (SysTagInfo tag : list) {
                            if (tag.getTagSourceType() != tagSourceType) {
                                continue;
                            }
                            //查看点位是否已经存在
                            if (listUpdate != null && listUpdate.size() > 0) {
                                tempList = listUpdate.stream()
                                        .filter(p -> p.getTagSourceType() == tagSourceType)
                                        .filter(p -> p.getLongName().toUpperCase().equals(tag.getLongName().toUpperCase()))
                                        .collect(Collectors.toList());
                                if (tempList != null && tempList.size() > 0) {
                                    //已更新
                                } else {
                                    tag.setRefreshTime(TimeUnits.getDateNow());
                                    tag.setSourceTagState(0L);
                                    tag.setUseState(0L);
                                    try {
                                        sysTagInfoService.updateSysTagInfo(tag);
                                        Thread.sleep(1);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                } else {
                    //接口调用不成功
                }
            } else {
                //其他源类型，暂未处理
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return ajax;
    }

    //alarm:taginfo:tagalarmconfig【报警配置】
    /**
     * 通过taginfoid获取点位报警规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:list')")
    @GetMapping(value = "/getinfobytaginfoid/{taginfoid}")
    public AjaxResult getInfoByTagInfoId(@PathVariable("taginfoid") Long taginfoid)
    {
        EmsTagAlarmRule emsTagAlarmRule= emsTagAlarmRuleService.selectEmsTagAlarmRuleByTagInfoId(taginfoid);
        if(emsTagAlarmRule==null||emsTagAlarmRule.getId()<1L){
            //需要赋值
            SysTagInfo sysTagInfo  =sysTagInfoService.selectSysTagInfoById(taginfoid);
            emsTagAlarmRule=new EmsTagAlarmRule();
            emsTagAlarmRule.setTagInfoId(taginfoid);
            emsTagAlarmRule.setLongName(sysTagInfo.getLongName());
            emsTagAlarmRule.setRuleDesc(sysTagInfo.getTagDesc());
            emsTagAlarmRule.setDataType(sysTagInfo.getDataType());
            emsTagAlarmRule.setRuleState(1L);
        }
        return success(emsTagAlarmRule);
    }
    /**
     * 新增点位报警规则
     */
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:tagalarmconfig')")
    @Log(title = "点位报警规则配置", businessType = BusinessType.OTHER)
    @PostMapping(value = "/tagalarmconfig")
    public AjaxResult tagAlarmConfig(@RequestBody EmsTagAlarmRule emsTagAlarmRule)
    {
        if(emsTagAlarmRule!=null&&emsTagAlarmRule.getId()!=null&&emsTagAlarmRule.getId()>1){
            //修改
            return toAjax(emsTagAlarmRuleService.updateEmsTagAlarmRule(emsTagAlarmRule));
        }else {
            //新增
            return toAjax(emsTagAlarmRuleService.insertEmsTagAlarmRule(emsTagAlarmRule));
        }
    }

//    //计量表模型应用
//    ////获取计量仪表类型下拉
//    @PreAuthorize("@ss.hasPermi('alarm:taginfo:meterconfig') or @ss.hasPermi('alarm:taginfo:deviceconfig')")
//    @GetMapping("/metertypeselect")
//    public AjaxResult getMeterTypeSelect(Integer isDevice) {
//        AjaxResult ajax = AjaxResult.success();
//        SysNodeType sysNodeType = new SysNodeType();
//        if (isDevice == 1) {
//            //排除计量器具
//            Long[] ids = new Long[1];
//            ids[0] = 1004L;
//            sysNodeType.setNodeClassIdNotIn(ids);
//        } else {
//            //计量器具
//            sysNodeType.setNodeClassId(1004L);
//        }
//
//        List<SysNodeType> list = sysNodeTypeService.selectSysNodeTypeList(sysNodeType);
//        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "nodeTypeId", "nodeType");
//        ajax.put(AjaxResult.DATA_TAG, rl);
//        return ajax;
//    }

//    //获取仪表列表或者设备列表
//    @PreAuthorize("@ss.hasPermi('alarm:taginfo:meterconfig') or @ss.hasPermi('alarm:taginfo:deviceconfig')")
//    @GetMapping("/meterselect")
//    public AjaxResult getMeterSelect(Integer isDevice, Long meterTypeId) {
//        AjaxResult ajax = AjaxResult.success();
//        if (isDevice == 1) {
//            //排除计量器具
//            SysDept sysDept = new SysDept();
//            sysDept.setNodeTypeId(meterTypeId);
//            sysDept.setStatus("0");
//            sysDept.setDelFlag("0");
//            List<SysDept> list = deptService.selectDeptList(sysDept);
//            List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "deptId", "deptName");
//            ajax.put(AjaxResult.DATA_TAG, rl);
//            return ajax;
//        } else {
//            //计量器具
//            EmsMeters emsMeters = new EmsMeters();
//            emsMeters.setMeterstate(1L);
//            emsMeters.setMetertypeid(meterTypeId);
//            List<EmsMeters> list = emsMetersService.selectEmsMetersList(emsMeters);
//            List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "metername");
//            ajax.put(AjaxResult.DATA_TAG, rl);
//            return ajax;
//        }
//    }

    /*
     * @Author  zhouyh
     * @Description  获取仪表列表或者设备模板
     * @Date 13:16 2025/7/8
     * @Param [isDevice]
     * @return com.fportal.common.core.domain.AjaxResult
     **/
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:meterconfig') or @ss.hasPermi('alarm:taginfo:deviceconfig')")
    @GetMapping("/metertemplateselect")
    public AjaxResult getMeterTemplateSelect(Integer isDevice) {
        AjaxResult ajax = AjaxResult.success();
        EmsMeterTemplate emsMeterTemplate = new EmsMeterTemplate();
        emsMeterTemplate.setUseState(1L);
        List<EmsMeterTemplate> list = emsMeterTemplateService.selectEmsMeterTemplateList(emsMeterTemplate);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "templateName");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    /*
     * @Author  zhouyh
     * @Description 获取仪表或者设备参数下拉
     * @Date 9:57 2025/7/8
     * @Param [isDevice][templateId]
     * @return com.fportal.common.core.domain.AjaxResult
     **/
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:meterconfig') or @ss.hasPermi('alarm:taginfo:deviceconfig')")
    @GetMapping("/metertemplateparamselect")
    public AjaxResult getMeterTemplateParamSelect(Integer isDevice, Long templateId) {
        AjaxResult ajax = AjaxResult.success();
        EmsMeterTemplateParam emsMeterTemplateParam = new EmsMeterTemplateParam();
        emsMeterTemplateParam.setTemplateId(templateId);
        emsMeterTemplateParam.setUseState(1L);
        List<EmsMeterTemplateParam> list = emsMeterTemplateParamService.selectEmsMeterTemplateParamList(emsMeterTemplateParam);
        List<SelectArrayItemString> rl = SelectUtils.ConvertSelectArrayJoinValue(list, "paramCode", "paramDesc", "|", "paramDesc,paramTypeId");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    /*
     * @Author  zhouyh
     * @Description 点位参数匹配保存
     * @Date 13:14 2025/7/8
     * @Param [dataObj]
     * @return com.fportal.common.core.domain.AjaxResult
     **/
    @PreAuthorize("@ss.hasPermi('alarm:taginfo:meterconfig') or @ss.hasPermi('alarm:taginfo:deviceconfig')")
    @Log(title = "点位参数匹配保存", businessType = BusinessType.INSERT)
    @PostMapping(value = "/savetagmeterparam")
    public AjaxResult addMeterParam(@RequestBody VTagMeterMapSave dataObj) {
        AjaxResult ajax = AjaxResult.success();
        Integer addNum = 0;
        Integer updateNum = 0;
        if (dataObj.getIsDevice() == 1) {
            //非计量器具
            EmsNodeparams emsNodeparams = new EmsNodeparams();
            emsNodeparams.setNodeid(dataObj.getId());
            List<EmsNodeparams> paramList = emsNodeparamsService.selectEmsNodeparamsList(emsNodeparams);
            List<EmsNodeparams> updateList = null;
            Boolean update = false;
            for (VTagMeterMap obj : dataObj.getListTagMeter()) {
                update = false;
                if (paramList != null && paramList.size() > 0) {
                    emsNodeparams = new EmsNodeparams();
                    //找到修改的部分【参数编码大小不敏感】
                    updateList = paramList.stream()
                            .filter(p -> p.getParamcode().toUpperCase().equals(obj.getParamcode().toUpperCase()))
                            .collect(Collectors.toList());
                    if (updateList != null && updateList.size() > 0) {
                        update = true;
                        emsNodeparams = updateList.get(0);
                        emsNodeparams.setParamcode(obj.getParamcode());
                        emsNodeparams.setParamcaption(obj.getParamcaption());
                        emsNodeparams.setParamlongname(obj.getLongName());
                        emsNodeparams.setParamtype(obj.getParamtype());
                        updateNum = updateNum + emsNodeparamsService.updateEmsNodeparams(emsNodeparams);
                    }
                }
                if (!update) {
                    //新增
                    emsNodeparams.setNodeid(dataObj.getId());
                    emsNodeparams.setParamcode(obj.getParamcode());
                    emsNodeparams.setParamcaption(obj.getParamcaption());
                    emsNodeparams.setParamlongname(obj.getLongName());
                    emsNodeparams.setParamtype(obj.getParamtype());
                    emsNodeparams.setParamstate(1L);
                    addNum = addNum + emsNodeparamsService.insertEmsNodeparams(emsNodeparams);
                }
            }
            ajax.put("addNum", addNum);
            ajax.put("updateNum", updateNum);
            ajax.put("totalNum", addNum + updateNum);
            return ajax;
        } else {
            //计量器具
            EmsMeterparams emsMeterparams = new EmsMeterparams();
            emsMeterparams.setMeterid(dataObj.getId());
            List<EmsMeterparams> paramList = emsMeterparamsService.selectEmsMeterparamsList(emsMeterparams);
            List<EmsMeterparams> updateList = null;
            Boolean update = false;
            for (VTagMeterMap obj : dataObj.getListTagMeter()) {
                update = false;
                if (paramList != null && paramList.size() > 0) {
                    emsMeterparams = new EmsMeterparams();
                    //找到修改的部分【参数编码大小不敏感】
                    updateList = paramList.stream()
                            .filter(p -> p.getParamcode().toUpperCase().equals(obj.getParamcode().toUpperCase()))
                            .collect(Collectors.toList());
                    if (updateList != null && updateList.size() > 0) {
                        update = true;
                        emsMeterparams = updateList.get(0);
                        emsMeterparams.setParamcode(obj.getParamcode());
                        emsMeterparams.setParamcaption(obj.getParamcaption());
                        emsMeterparams.setParamlongname(obj.getLongName());
                        emsMeterparams.setParamtype(obj.getParamtype());
                        updateNum = updateNum + emsMeterparamsService.updateEmsMeterparams(emsMeterparams);
                    }
                }
                if (!update) {
                    //新增
                    emsMeterparams.setMeterid(dataObj.getId());
                    emsMeterparams.setParamcode(obj.getParamcode());
                    emsMeterparams.setParamcaption(obj.getParamcaption());
                    emsMeterparams.setParamlongname(obj.getLongName());
                    emsMeterparams.setParamtype(obj.getParamtype());
                    emsMeterparams.setParamstate(1L);
                    addNum = addNum + emsMeterparamsService.insertEmsMeterparams(emsMeterparams);
                }
            }
            ajax.put("addNum", addNum);
            ajax.put("updateNum", updateNum);
            ajax.put("totalNum", addNum + updateNum);
            return ajax;
        }

    }

    /*
     * @Author  zhouyh
     * @Description FWebScada和PSpace WebAPI数据类型转换
     * @Date 15:39 2025/7/9
     * @Param [srcType]
     * @return java.lang.Long
     **/
    private Long getWebAPIDataTypeMap(Long srcType) {
        Long res = 0L;//无效
        if (srcType == 1L) {
            //bool
            res = 1L;
        } else if (srcType >= 2L && srcType <= 9L) {
            //整数
            res = 2L;
        } else if (srcType >= 10L && srcType <= 11L) {
            //小数
            res = 3L;
        } else if (srcType == 12L) {
            //时间
            res = 4L;
        } else if (srcType == 13L) {
            //字符串
            res = 5L;
        }
        return res;
    }
}
