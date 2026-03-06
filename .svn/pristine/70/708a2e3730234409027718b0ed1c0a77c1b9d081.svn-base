package com.fportal.web.controller.system;

import java.text.ParseException;
import java.util.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.fportal.common.utils.TimeUnits;
import com.fportal.common.utils.http.HttpClientUtil;
import com.fportal.system.domain.SysTagInfo;
import com.fportal.system.service.ISysTagInfoService;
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
import com.fportal.system.domain.EmsTagHistoryTrend;
//import com.fportal.system.service.IEmsTagHistoryTrendService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 历史数据曲线Controller
 *
 * @author zhouyh
 * @date 2025-07-17
 */
@RestController
@RequestMapping("/alarm/taghistorytrend")
public class EmsTagHistoryTrendController extends BaseController {
//    @Autowired
//    private IEmsTagHistoryTrendService emsTagHistoryTrendService;

    @Autowired
    private ISysTagInfoService sysTagInfoService;
    @Value("${realhistorydata.usetype}")
    private String realhistorydata_usetype;
    @Value("${psapacewebapi.url}")
    private String psapacewebapi_url;

    /**
     * 查询历史数据曲线列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:taghistorytrend:list')")
    @PostMapping("/list")
    public TableDataInfo list(@RequestBody EmsTagHistoryTrend emsTagHistoryTrend) {
        List<EmsTagHistoryTrend> list = getHistoryData(emsTagHistoryTrend);
        List<EmsTagHistoryTrend> pageList=  paginate(list,emsTagHistoryTrend.getPageNum(),emsTagHistoryTrend.getPageSize());
        if(pageList==null) pageList=new ArrayList<>();
        TableDataInfo res= getDataTable(pageList);
        res.setTotal(list.size());
        return res;
    }
    @PreAuthorize("@ss.hasPermi('alarm:taghistorytrend:list')")
    @PostMapping("/chartlist")
    public AjaxResult listChart(@RequestBody EmsTagHistoryTrend emsTagHistoryTrend) {
        //startPage();
        AjaxResult res=AjaxResult.success();
        List<String> timeList=new ArrayList<>();
        Long interval=60L;
        //List<HashMap<String,Object>> list=new ArrayList<>();
        if(emsTagHistoryTrend.getTimeCycle()<=3){
            interval=10L;
            timeList=TimeUnits.generateTimeIntervalsString(emsTagHistoryTrend.getQueryStartTime(),emsTagHistoryTrend.getQueryEndTime(),10,true);//10秒
            //list=  getChartHistoryData(emsTagHistoryTrend,timeList,interval,1);
        }else if(emsTagHistoryTrend.getTimeCycle()<=5){
            interval=60L;
            timeList=TimeUnits.generateTimeIntervalsString(emsTagHistoryTrend.getQueryStartTime(),emsTagHistoryTrend.getQueryEndTime(),60,true);//60秒
            // list=  getChartHistoryData(emsTagHistoryTrend,timeList,interval,2);
        }else {
            interval=300L;
            timeList=TimeUnits.generateTimeIntervalsString(emsTagHistoryTrend.getQueryStartTime(),emsTagHistoryTrend.getQueryEndTime(),300,true);//300秒
           // list=  getChartHistoryData(emsTagHistoryTrend,timeList,interval,2);
        }
        //List<EmsTagHistoryTrend> list = getHistoryData(emsTagHistoryTrend);
        List<HashMap<String,Object>> list=  getChartHistoryData(emsTagHistoryTrend,timeList,interval,2);

        Set<String> unionSet = new LinkedHashSet<>();
        //List<String> unionList = new ArrayList<>();
        for (HashMap<String, Object> map : list) {
            List<String> list1 = (List<String>) map.get("timeList");
//            if (list1 != null) {
//                unionSet.addAll(list1);
//            }
            for (String item : list1) {
                if (!unionSet.contains(item)) {
                    //unionList.add(item);
                    unionSet.add(item);
                }
            }
        }
        List<String> timeList1 = new ArrayList<>(unionSet);
        Collections.sort(timeList1);
        res.put("timeList",timeList1);
        res.put("data",list);
        return res;
    }
    /*
     * @Author  zhouyh
     * @Description 获取点位树列表【需要根据启用类型做判断】
     * @Date 10:11 2025/7/18
     * @Param [sysTagInfo]
     * @return com.fportal.common.core.domain.AjaxResult
     **/
    @PreAuthorize("@ss.hasPermi('alarm:taghistorytrend:list')")
    @GetMapping("/tagTree")
    public AjaxResult tagTree(SysTagInfo sysTagInfo) {
        sysTagInfo.setSourceTagState(1L);
        sysTagInfo.setUseState(1L);
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTag(sysTagInfo);
        return success(sysTagInfoService.buildTagTreeSelect(list));
    }

    @PreAuthorize("@ss.hasPermi('alarm:taghistorytrend:list')")
    @GetMapping("/taglist")
    public TableDataInfo listTag(SysTagInfo sysTagInfo) {
        startPage();
        sysTagInfo.setSourceTagState(1L);
        sysTagInfo.setUseState(1L);
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTag(sysTagInfo);
        return getDataTable(list);
    }

    /**
     * 导出历史数据曲线列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:taghistorytrend:export')")
    @Log(title = "历史数据曲线", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
        public void export(HttpServletResponse response, EmsTagHistoryTrend emsTagHistoryTrend) {
        List<EmsTagHistoryTrend> list = getHistoryData(emsTagHistoryTrend);
        // List<EmsTagHistoryTrend> list = emsTagHistoryTrendService.selectEmsTagHistoryTrendList(emsTagHistoryTrend);
        ExcelUtil<EmsTagHistoryTrend> util = new ExcelUtil<EmsTagHistoryTrend>(EmsTagHistoryTrend.class);
        util.exportExcel(response, list, "历史数据曲线数据");
    }

    /*
     * @Author  zhouyh
     * @Description 获取历史数据参数
     * @Date 16:19 2025/7/18
     * @Param [emsTagHistoryTrend]
     * @return java.util.List<com.fportal.system.domain.EmsTagHistoryTrend>
     **/
    private List<EmsTagHistoryTrend> getHistoryData(EmsTagHistoryTrend emsTagHistoryTrend) {
        List<EmsTagHistoryTrend> list = new ArrayList<>();
        if (emsTagHistoryTrend.getTagSourceType() == 1L) {
            try {
                String res ="";
                Map<String, Object> p2 = new HashMap<>();
                p2.put("btime", TimeUnits.parseDate(emsTagHistoryTrend.getQueryStartTime()));
                p2.put("etime", TimeUnits.parseDate(emsTagHistoryTrend.getQueryEndTime()));
                Long interval=60L;
                if(emsTagHistoryTrend.getTimeCycle()<=3){
                    interval=10L;
//                    p2.put("tagnames", String.join(",", emsTagHistoryTrend.getLongNameArray()));
//                    res = HttpClientUtil.doPostJson(psapacewebapi_url + "/HistData", JSONObject.toJSONString(p2), null);//默认1秒一条
                }else if(emsTagHistoryTrend.getTimeCycle()<=5){
                    interval=60L;
//                    JSONObject aggredata = new JSONObject();
//                    aggredata.put("aggfunc", "ENDVAL");//原始差值：ORGINTVE  结束数据：ENDVAL
//                    aggredata.put("tagnames", String.join(",", emsTagHistoryTrend.getLongNameArray()));
//                    p2.put("aggredata", aggredata);
//                    p2.put("interval", interval);
//                     res = HttpClientUtil.doPostJson(psapacewebapi_url + "/HistAggreData", JSONObject.toJSONString(p2), null);
                }else {
                    interval=300L;
//                    JSONObject aggredata = new JSONObject();
//                    aggredata.put("aggfunc", "ENDVAL");//原始差值：ORGINTVE  结束数据：ENDVAL
//                    aggredata.put("tagnames", String.join(",", emsTagHistoryTrend.getLongNameArray()));
//                    p2.put("aggredata", aggredata);
//                    p2.put("interval", interval);
//                     res = HttpClientUtil.doPostJson(psapacewebapi_url + "/HistAggreData", JSONObject.toJSONString(p2), null);
                }
                // p2.put("aggredata","{\"aggfunc\":\"ORGINTVE\",  \"tagnames\": \"\\\\demo\\\\Tag02\"}");
                JSONObject aggredata = new JSONObject();
                aggredata.put("aggfunc", "ENDVAL");//原始差值：ORGINTVE  结束数据：ENDVAL
                aggredata.put("tagnames", String.join(",", emsTagHistoryTrend.getLongNameArray()));
                p2.put("aggredata", aggredata);
                p2.put("interval", interval);
                res = HttpClientUtil.doPostJson(psapacewebapi_url + "/HistAggreData", JSONObject.toJSONString(p2), null);
                JSONObject resJSON = (JSONObject) JSONObject.parse(res);
                if (resJSON.getString("code").equals("0")||resJSON.getString("code").equals("1")) {
                    Long id = 1l;
                    JSONObject dataJSON = resJSON.getJSONObject("data");
                    JSONArray valuesArray = dataJSON.getJSONArray("values");

                    //List<JSONObject> resData = new ArrayList<>();
                    EmsTagHistoryTrend obj = new EmsTagHistoryTrend();

                    for (Integer i = 0; i < valuesArray.size(); i++) {
                        JSONObject oneData = valuesArray.getJSONObject(i);
                        //obj.setId(id++);
                        obj.setTagId(oneData.getLong("pid"));
                        obj.setLongName(oneData.getString("name").replace("/", "\\"));
                        // String name=oneData.getString("name").replace("/","\\");
                        JSONArray hisArray = oneData.getJSONArray("items");
                        SysTagInfo tagInfo = new SysTagInfo();
                        tagInfo.setTagId(oneData.getLong("pid"));
                        List<SysTagInfo> sysTagInfos = sysTagInfoService.selectSysTagInfoList(tagInfo);
                        for (SysTagInfo s:sysTagInfos){
                            obj.setTagSourceType(s.getTagSourceType());
                            obj.setTagDesc(s.getTagDesc());
                        }
                        for (Integer j = 0; j < hisArray.size(); j++) {
                            EmsTagHistoryTrend map = new EmsTagHistoryTrend();
                            map.setId(id++);
                            map.setTagId(obj.getTagId());
                           map.setTagSourceType(obj.getTagSourceType());
                           map.setTagDesc(obj.getTagDesc());
                            map.setLongName(obj.getLongName());
                            map.setDataTime(TimeUnits.getDateByStr(hisArray.getJSONObject(j).getString("tm"), "yyyy-MM-dd HH:mm:ss"));
                            map.setDataValue(hisArray.getJSONObject(j).getString("pv"));
                            map.setDataQuantity(hisArray.getJSONObject(j).getLong("qy"));
//                            map.put("pv",hisArray.getJSONObject(j).getString("pv"));
//                            map.put("tm",hisArray.getJSONObject(j).getString("tm"));
//                            map.put("qy",hisArray.getJSONObject(j).getLong("tm"));
                            list.add(map);
                        }
                    }

                } else {
                    //接口调用不成功
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    /*
     * @Author  zhouyh
     * @Description 获取图表展示所需数据
     * @Date 16:17 2025/7/18
     * @Param [emsTagHistoryTrend, timeList, interval]
     * @return java.util.List<java.util.HashMap<java.lang.String,java.lang.Object>>
     **/
    private List<HashMap<String,Object>> getChartHistoryData(EmsTagHistoryTrend emsTagHistoryTrend,List<String> timeList, Long interval,int a) {
        List<HashMap<String,Object>> res = new ArrayList<>();
        if (emsTagHistoryTrend.getTagSourceType() == 1L) {
            try {
                //初始化
                Long aaa=1L;

               for(String longname: emsTagHistoryTrend.getLongNameArray()){
                   HashMap<String,Object> tag=new HashMap<>();
                   tag.put("longName",longname);
                   res.add(tag);
                   List<String> dataList=new ArrayList<>();
                   List<String> timeData = new ArrayList<>();
                   tag.put("hisData",dataList);
                   tag.put("timeList",timeData);
//                   for (String tm :timeList) {
//                       //dataList.add((aaa++).toString());
//                      dataList.add("null");
//                   }
               }
                String resString ="";
                Map<String, Object> p2 = new HashMap<>();
                p2.put("btime", TimeUnits.parseDate(emsTagHistoryTrend.getQueryStartTime()));
                p2.put("etime", TimeUnits.parseDate(emsTagHistoryTrend.getQueryEndTime()));
//               if(a==1){
//                   p2.put("tagnames", String.join(",", emsTagHistoryTrend.getLongNameArray()));
//                   resString = HttpClientUtil.doPostJson(psapacewebapi_url + "/HistData", JSONObject.toJSONString(p2), null);
//               }else {

                   JSONObject aggredata = new JSONObject();
                   aggredata.put("aggfunc", "ENDVAL");//原始差值：ORGINTVE  结束数据：ENDVAL
                   aggredata.put("tagnames", String.join(",", emsTagHistoryTrend.getLongNameArray()));
                   p2.put("aggredata", aggredata);
                   p2.put("interval", interval);
                    resString = HttpClientUtil.doPostJson(psapacewebapi_url + "/HistAggreData", JSONObject.toJSONString(p2), null);
//               }
                JSONObject resJSON = (JSONObject) JSONObject.parse(resString);
                //点长名和时间值字典
                HashMap<String,String> mapData=new HashMap<>();
                List<String> timeData1 = new ArrayList<>();
                if (resJSON.getString("code").equals("0")||resJSON.getString("code").equals("1")) {
                    Long id = 1l;
                    JSONObject dataJSON = resJSON.getJSONObject("data");
                    JSONArray valuesArray = dataJSON.getJSONArray("values");
                    EmsTagHistoryTrend obj = new EmsTagHistoryTrend();
                    for (Integer i = 0; i < valuesArray.size(); i++) {
                        JSONObject oneData = valuesArray.getJSONObject(i);
                        //obj.setId(id++);
                        obj.setTagId(oneData.getLong("pid"));
                        obj.setLongName(oneData.getString("name").replace("/", "\\"));
                        // String name=oneData.getString("name").replace("/","\\");
                        JSONArray hisArray = oneData.getJSONArray("items");
                        for (Integer j = 0; j < hisArray.size(); j++) {
                            EmsTagHistoryTrend map = new EmsTagHistoryTrend();
                            map.setId(id++);
                            map.setTagId(obj.getTagId());
                            map.setLongName(obj.getLongName());
                            map.setDataTime(TimeUnits.getDateByStr(hisArray.getJSONObject(j).getString("tm"), "yyyy-MM-dd HH:mm:ss"));
                            map.setDataValue(hisArray.getJSONObject(j).getString("pv"));
                            map.setDataQuantity(hisArray.getJSONObject(j).getLong("qy"));
//                            map.put("pv",hisArray.getJSONObject(j).getString("pv"));
//                            map.put("tm",hisArray.getJSONObject(j).getString("tm"));
//                            map.put("qy",hisArray.getJSONObject(j).getLong("tm"));
                            mapData.put(obj.getLongName()+TimeUnits.parseDate(map.getDataTime()),map.getDataValue());
                            timeData1.add(TimeUnits.parseDate(map.getDataTime()));
                            //resData.add(map.getDataValue());
                            List<String> dataList= (List<String>) res.get(i).get("hisData");
                            List<String> timeData= (List<String>) res.get(i).get("timeList");
                           // if(mapData.containsKey(res.get(i).get("longName").toString()+timeData1.get(j))) {
                                //dataList.add(j, mapData.get(res.get(i).get("longName") + timeData1.get(j)));
                            dataList.add(j,map.getDataValue());
                                    timeData.add(timeData1.get(j));
                            //}
                        }

                        Date etime = TimeUnits.getDateByStr(hisArray.getJSONObject(hisArray.size() - 1).getString("tm"), "yyyy-MM-dd HH:mm:ss");

                        if(emsTagHistoryTrend.getTimeCycle()==1){//5min
                            emsTagHistoryTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -300);
                            Date stime = calendar.getTime();
                            emsTagHistoryTrend.setQueryStartTime(stime);
                            //interval=10L;
                            //时间轴 时间生成  目前是写死当前时间到前一分钟
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, 10,false);
                        }else if(emsTagHistoryTrend.getTimeCycle()==2){
                            emsTagHistoryTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -900);
                            Date stime = calendar.getTime();
                            emsTagHistoryTrend.setQueryStartTime(stime);
                            //interval=10L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime,10,false);
                        }else if(emsTagHistoryTrend.getTimeCycle()==3){
                            emsTagHistoryTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -1800);
                            Date stime = calendar.getTime();
                            emsTagHistoryTrend.setQueryStartTime(stime);
                            //interval=10L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, 10,false);
                        }else if(emsTagHistoryTrend.getTimeCycle()==4){
                            emsTagHistoryTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -3600);
                            Date stime = calendar.getTime();
                            emsTagHistoryTrend.setQueryStartTime(stime);
                            //interval=10L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime,10,false);
                        }else if(emsTagHistoryTrend.getTimeCycle()==5){//6小时
                            emsTagHistoryTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -21600);
                            Date stime = calendar.getTime();
                            emsTagHistoryTrend.setQueryStartTime(stime);
                            //interval=60L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, 60,false);
                        }else if(emsTagHistoryTrend.getTimeCycle()==6){
                            emsTagHistoryTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -43200);
                            Date stime = calendar.getTime();
                            emsTagHistoryTrend.setQueryStartTime(stime);
                            //interval=60L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, 60,false);
                        }else if(emsTagHistoryTrend.getTimeCycle()==7){
                            emsTagHistoryTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -86400);//24小时
                            Date stime = calendar.getTime();
                            emsTagHistoryTrend.setQueryStartTime(stime);
                            //interval=60L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, 300,false);
                        }
                    }

                    //匹配数据
//                    for(HashMap<String,Object> d:res){
//                       String longname=d.get("longName").toString();
//                        List<String> dataList= (List<String>) d.get("hisData");
//                        List<String> timeData= (List<String>) d.get("timeList");
//                        for (int i = 0; i<timeData1.size(); i++) {
//                            if(mapData.containsKey(longname+timeData1.get(i))){
//                                dataList.add(i,mapData.get(longname+timeData1.get(i)));
//                                timeData.add(timeData1.get(i));
//                                //dataList.set(i,resData.get(i));
////                            }else {
////                                timeList.remove(i);
////                                dataList.remove(i);
////
//                            }
//                        }
//                        //d.get("hisData")=dataList;
//
//                    }

                } else {
                    //接口调用不成功
                }
                HashMap<String, Object> timeList1 = new HashMap<>();
                timeList1.put("timeList", timeData1);
                //res.add(timeList1);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return res;
    }
    /**
     * 内存分页方法
     * @param dataList 原始数据列表
     * @param pageNum 页码(从1开始)
     * @param pageSize 每页条数
     * @return 分页后的子列表
     */
    private  <T> List<T> paginate(List<T> dataList, int pageNum, int pageSize) {
        if (dataList == null || dataList.isEmpty()) {
            return null;
        }

        int total = dataList.size();
        int fromIndex = (pageNum - 1) * pageSize;
        if (fromIndex >= total) {
            return null;
        }

        int toIndex = Math.min(fromIndex + pageSize, total);
        return dataList.subList(fromIndex, toIndex);
    }
}
