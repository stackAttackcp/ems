package com.fportal.web.controller.system;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.fportal.common.annotation.Log;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.TimeUnits;
import com.fportal.common.utils.http.HttpClientUtil;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.system.domain.EmsTagRealTrend;
import com.fportal.system.domain.EmsTagRealTrend;
import com.fportal.system.domain.EmsTagRealTrend;
import com.fportal.system.domain.SysTagInfo;
import com.fportal.system.service.ISysTagInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.*;

//import com.fportal.system.service.IEmsTagRealTrendService;

/**
 * 历史数据曲线Controller
 *
 * @author zhouyh
 * @date 2025-07-17
 */
@RestController
@RequestMapping("/alarm/tagrealtrend")
public class EmsTagRealTrendController extends BaseController {
//    @Autowired
//    private IEmsTagRealTrendService emsTagRealTrendService;

    @Autowired
    private ISysTagInfoService sysTagInfoService;
    @Value("${realhistorydata.usetype}")
    private String realhistorydata_usetype;
    @Value("${psapacewebapi.url}")
    private String psapacewebapi_url;

    /**
     * 查询历史数据曲线列表
     */
    @PreAuthorize("@ss.hasPermi('alarm:tagrealtrend:list')")
    @PostMapping("/list")
    public TableDataInfo list(@RequestBody EmsTagRealTrend emsTagRealTrend) {
        emsTagRealTrend.setQueryEndTime(new Date());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(Calendar.SECOND, -60);
        Date tenSecondsAgo = calendar.getTime();
        emsTagRealTrend.setQueryStartTime(tenSecondsAgo);
        List<EmsTagRealTrend> list = getHistoryData(emsTagRealTrend);
        List<EmsTagRealTrend> pageList=  paginate(list,emsTagRealTrend.getPageNum(),emsTagRealTrend.getPageSize());
        if(pageList==null) pageList=new ArrayList<>();
        TableDataInfo res= getDataTable(pageList);
        res.setTotal(list.size());
        return res;
    }
    @PreAuthorize("@ss.hasPermi('alarm:tagrealtrend:list')")
    @PostMapping("/chartlist")
    public AjaxResult listChart(@RequestBody EmsTagRealTrend emsTagRealTrend) {
        //startPage();
        AjaxResult res=AjaxResult.success();
        List<String> timeList=new ArrayList<>();
        Long interval=10L;
       if(emsTagRealTrend.getTimeCycle()==0){//最近一分钟
        emsTagRealTrend.setQueryEndTime(new Date());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(Calendar.SECOND, -60);
        Date tenSecondsAgo = calendar.getTime();
        emsTagRealTrend.setQueryStartTime(tenSecondsAgo);
            interval=1L;
            //时间轴 时间生成  目前是写死当前时间到前一分钟
            timeList=TimeUnits.generateTimeIntervalsString(emsTagRealTrend.getQueryStartTime(),emsTagRealTrend.getQueryEndTime(),1,false);
        }else if(emsTagRealTrend.getTimeCycle()==1){//最近5分钟
           emsTagRealTrend.setQueryEndTime(new Date());
           Calendar calendar = Calendar.getInstance();
           calendar.setTime(new Date());
           calendar.add(Calendar.SECOND, -300);//最近5分钟
           Date tenSecondsAgo = calendar.getTime();
           emsTagRealTrend.setQueryStartTime(tenSecondsAgo);
           interval=10L;
           timeList=TimeUnits.generateTimeIntervalsString(emsTagRealTrend.getQueryStartTime(),emsTagRealTrend.getQueryEndTime(),10,false);
       }else if(emsTagRealTrend.getTimeCycle()==2){
           emsTagRealTrend.setQueryEndTime(new Date());
           Calendar calendar = Calendar.getInstance();
           calendar.setTime(new Date());
           calendar.add(Calendar.SECOND, -900);
           Date tenSecondsAgo = calendar.getTime();
           emsTagRealTrend.setQueryStartTime(tenSecondsAgo);
            interval=10L;
            timeList=TimeUnits.generateTimeIntervalsString(emsTagRealTrend.getQueryStartTime(),emsTagRealTrend.getQueryEndTime(),10,false);
        }else if(emsTagRealTrend.getTimeCycle()==3){
           emsTagRealTrend.setQueryEndTime(new Date());
           Calendar calendar = Calendar.getInstance();
           calendar.setTime(new Date());
           calendar.add(Calendar.SECOND, -1800);
           Date tenSecondsAgo = calendar.getTime();
           emsTagRealTrend.setQueryStartTime(tenSecondsAgo);
               interval=10L;
               timeList=TimeUnits.generateTimeIntervalsString(emsTagRealTrend.getQueryStartTime(),emsTagRealTrend.getQueryEndTime(),10,false);
       }else if(emsTagRealTrend.getTimeCycle()==4){
           emsTagRealTrend.setQueryEndTime(new Date());
           Calendar calendar = Calendar.getInstance();
           calendar.setTime(new Date());
           calendar.add(Calendar.SECOND, -3600);
           Date tenSecondsAgo = calendar.getTime();
           emsTagRealTrend.setQueryStartTime(tenSecondsAgo);
            interval=60L;
            timeList=TimeUnits.generateTimeIntervalsString(emsTagRealTrend.getQueryStartTime(),emsTagRealTrend.getQueryEndTime(),60,false);
        }else if(emsTagRealTrend.getTimeCycle()==5){
           emsTagRealTrend.setQueryEndTime(new Date());
           Calendar calendar = Calendar.getInstance();
           calendar.setTime(new Date());
           calendar.add(Calendar.SECOND, -14400);
           Date tenSecondsAgo = calendar.getTime();
           emsTagRealTrend.setQueryStartTime(tenSecondsAgo);
           interval=60L;
           timeList=TimeUnits.generateTimeIntervalsString(emsTagRealTrend.getQueryStartTime(),emsTagRealTrend.getQueryEndTime(),60,false);
       }else if(emsTagRealTrend.getTimeCycle()==6){
           emsTagRealTrend.setQueryEndTime(new Date());
           Calendar calendar = Calendar.getInstance();
           calendar.setTime(new Date());
           calendar.add(Calendar.SECOND, -28800);//最近8小时
           Date tenSecondsAgo = calendar.getTime();
           emsTagRealTrend.setQueryStartTime(tenSecondsAgo);
           interval=60L;
           timeList=TimeUnits.generateTimeIntervalsString(emsTagRealTrend.getQueryStartTime(),emsTagRealTrend.getQueryEndTime(),60,false);
       }
        //List<EmsTagRealTrend> list = getHistoryData(emsTagRealTrend);
        List<HashMap<String,Object>> list=  getChartHistoryData(emsTagRealTrend,timeList,interval);
        Set<String> unionSet = new LinkedHashSet<>();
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

       //res.put("timeList",timeList);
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
    @PreAuthorize("@ss.hasPermi('alarm:tagrealtrend:list')")
    @GetMapping("/tagTree")
    public AjaxResult tagTree(SysTagInfo sysTagInfo) {
        sysTagInfo.setSourceTagState(1L);
        sysTagInfo.setUseState(1L);
        List<SysTagInfo> list = sysTagInfoService.selectSysTagInfoListPermissionTag(sysTagInfo);
        return success(sysTagInfoService.buildTagTreeSelect(list));
    }

    @PreAuthorize("@ss.hasPermi('alarm:tagrealtrend:list')")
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
    @PreAuthorize("@ss.hasPermi('alarm:tagrealtrend:export')")
    @Log(title = "历史数据曲线", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
        public void export(HttpServletResponse response, EmsTagRealTrend emsTagRealTrend) {
        List<EmsTagRealTrend> list = getHistoryData(emsTagRealTrend);
        // List<EmsTagRealTrend> list = emsTagRealTrendService.selectEmsTagRealTrendList(emsTagRealTrend);
        ExcelUtil<EmsTagRealTrend> util = new ExcelUtil<EmsTagRealTrend>(EmsTagRealTrend.class);
        util.exportExcel(response, list, "历史数据曲线数据");
    }

    /*
     * @Author  zhouyh
     * @Description 获取历史数据参数
     * @Date 16:19 2025/7/18
     * @Param [emsTagRealTrend]
     * @return java.util.List<com.fportal.system.domain.EmsTagRealTrend>
     **/
//    private List<EmsTagRealTrend> getHistoryData(EmsTagRealTrend emsTagRealTrend) {
//        List<EmsTagRealTrend> list = new ArrayList<>();
//        if (emsTagRealTrend.getTagSourceType() == 1L) {
//            try {
//                Map<String, Object> p2 = new HashMap<>();
//               
//                p2.put("tagnames", String.join(",", emsTagRealTrend.getLongNameArray()));
//                //{"aggredata":{"aggfunc":"ORGINTVE","tagnames":""},"btime":"2025-11-08 10:53:31","etime":"2025-11-08 11:23:31","interval":10}
//                String res = HttpClientUtil.doPostJson(psapacewebapi_url + "/RealData", JSONObject.toJSONString(p2), null);
//                JSONObject resJSON = (JSONObject) JSONObject.parse(res);
//                //JSONObject resJSON = (JSONObject) JSONObject.parse("{\"code\":0,\"mesg\":\"succeed\",\"data\":{\"count\":2,\"values\":[{\"pid\":22,\"name\":\"/demo/Tag01\",\"pv\":11111,\"tm\":\"2025-11-06 16:00:00.511\",\"qy\":32},{\"pid\":23,\"name\":\"/demo/Tag02\",\"pv\":22222,\"tm\":\"2025-11-06 16:00:00.499\",\"qy\":32}]}}");
//                if (resJSON.getString("code").equals("0")||resJSON.getString("code").equals("1")) {
//                    Long id = 1l;
//                    JSONObject dataJSON = resJSON.getJSONObject("data");
//                    JSONArray valuesArray = dataJSON.getJSONArray("values");
//                    List<JSONObject> resData = new ArrayList<>();
//
//                    for (Integer i = 0; i < valuesArray.size(); i++) {
//                        EmsTagRealTrend obj = new EmsTagRealTrend();
//                        JSONObject oneData = valuesArray.getJSONObject(i);
//                        obj.setId(id++);
//                        obj.setTagId(oneData.getLong("pid"));
//                        obj.setLongName(oneData.getString("name").replace("/", "\\"));
//                        // String name=oneData.getString("name").replace("/","\\");
//                        SysTagInfo tagInfo = new SysTagInfo();
//                        tagInfo.setTagId(oneData.getLong("pid"));
//                        List<SysTagInfo> sysTagInfos = sysTagInfoService.selectSysTagInfoList(tagInfo);
//                        for (SysTagInfo s:sysTagInfos){
//                            obj.setTagSourceType(s.getTagSourceType());
//                            obj.setTagDesc(s.getTagDesc());
//                        }
//
//                        //EmsTagRealTrend map = new EmsTagRealTrend();
//                        obj.setDataValue(oneData.getString("pv"));
//                        obj.setDataQuantity(oneData.getLong("qy"));
//                        obj.setDataTime(TimeUnits.getDateByStr(oneData.getString("tm"), "yyyy-MM-dd HH:mm:ss"));
//                        list.add(obj);
//
//                    }
//
//                } else {
//                    //接口调用不成功
//                }
//
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//        return list;
//    }
    private List<EmsTagRealTrend> getHistoryData(EmsTagRealTrend emsTagRealTrend) {
        List<EmsTagRealTrend> list = new ArrayList<>();
        if (emsTagRealTrend.getTagSourceType() == 1L) {
            try {
                Long interval=10L;
                if(emsTagRealTrend.getTimeCycle()<=4){
                    interval=10L;
                }else if(emsTagRealTrend.getTimeCycle()<=6){
                    interval=60L;
                }else {
                    interval=300L;
                }

                Map<String, Object> p2 = new HashMap<>();
                p2.put("btime", TimeUnits.parseDate(emsTagRealTrend.getQueryStartTime()));
                p2.put("etime", TimeUnits.parseDate(emsTagRealTrend.getQueryEndTime()));
                // p2.put("aggredata","{\"aggfunc\":\"ORGINTVE\",  \"tagnames\": \"\\\\demo\\\\Tag02\"}");
                JSONObject aggredata = new JSONObject();
                aggredata.put("aggfunc", "ENDVAL");//原始差值：ORGINTVE  结束数据：ENDVAL
                aggredata.put("tagnames", String.join(",", emsTagRealTrend.getLongNameArray()));
                p2.put("aggredata", aggredata);
                p2.put("interval", interval);

                String res = HttpClientUtil.doPostJson(psapacewebapi_url + "/HistAggreData", JSONObject.toJSONString(p2), null);
                JSONObject resJSON = (JSONObject) JSONObject.parse(res);
                if (resJSON.getString("code").equals("0")||resJSON.getString("code").equals("1")) {
                    Long id = 1l;
                    JSONObject dataJSON = resJSON.getJSONObject("data");
                    JSONArray valuesArray = dataJSON.getJSONArray("values");

                    List<JSONObject> resData = new ArrayList<>();
                    EmsTagRealTrend obj = new EmsTagRealTrend();
                    for (Integer i = 0; i < valuesArray.size(); i++) {
                        JSONObject oneData = valuesArray.getJSONObject(i);
                        //obj.setId(id++);
                        obj.setTagId(oneData.getLong("pid"));
                        obj.setLongName(oneData.getString("name").replace("/", "\\"));
                        // String name=oneData.getString("name").replace("/","\\");
                        JSONArray hisArray = oneData.getJSONArray("items");

                        EmsTagRealTrend map = new EmsTagRealTrend();
                        SysTagInfo tagInfo = new SysTagInfo();
                        tagInfo.setTagId(oneData.getLong("pid"));
                        List<SysTagInfo> sysTagInfos = sysTagInfoService.selectSysTagInfoList(tagInfo);
                        for (SysTagInfo s:sysTagInfos){
                            map.setTagSourceType(s.getTagSourceType());
                            map.setTagDesc(s.getTagDesc());
                        }
                        for (Integer j = 0; j < hisArray.size(); j++) {

                            map.setTagId(obj.getTagId());
                            map.setLongName(obj.getLongName());
                            map.setDataTime(TimeUnits.getDateByStr(hisArray.getJSONObject(j).getString("tm"), "yyyy-MM-dd HH:mm:ss"));
                            map.setDataValue(hisArray.getJSONObject(j).getString("pv"));
                            map.setDataQuantity(hisArray.getJSONObject(j).getLong("qy"));

                        }
                        map.setId(id++);
                        list.add(map);
                    }

                } else {
                    System.out.println("接口调用不成功!"+res);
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
     * @Param [emsTagRealTrend, timeList, interval]
     * @return java.util.List<java.util.HashMap<java.lang.String,java.lang.Object>>
     **/
//    private List<HashMap<String,Object>> getChartHistoryData(EmsTagRealTrend emsTagRealTrend,List<String> timeList, Long interval) {
//        List<HashMap<String,Object>> res = new ArrayList<>();
//        if (emsTagRealTrend.getTagSourceType() == 1L) {
//            try {
//                //初始化
//                Long aaa=1L;
////                String[] ss={"/demo/Tag01","/demo/Tag02"};
////                emsTagRealTrend.setLongNameArray(ss);
//               for(String longname: emsTagRealTrend.getLongNameArray()){
//                   HashMap<String,Object> tag=new HashMap<>();
//                   System.out.println("111:"+longname);  //  \demo\Tag01
//                   tag.put("longName",longname);
//                   res.add(tag);
//                   List<String> dataList=new ArrayList<>();
//                   tag.put("hisData",dataList);
////                   for (String tm :timeList) {
////                       //dataList.add((aaa++).toString());
////                      dataList.add("null");
////                   }
//               }
//                Map<String, Object> p2 = new HashMap<>();
////                p2.put("btime", TimeUnits.parseDate(emsTagRealTrend.getQueryStartTime()));
////                p2.put("etime", TimeUnits.parseDate(emsTagRealTrend.getQueryEndTime()));
////                JSONObject aggredata = new JSONObject();
////                aggredata.put("aggfunc", "ORGINTVE");//原始差值
////                aggredata.put("tagnames", String.join(",", emsTagRealTrend.getLongNameArray()));
////                p2.put("aggredata", aggredata);
////                p2.put("interval", interval);
////                String resString = HttpClientUtil.doPostJson(psapacewebapi_url + "/HistAggreData", JSONObject.toJSONString(p2), null);
//                p2.put("tagnames", String.join(",", emsTagRealTrend.getLongNameArray()));
//                String resString = HttpClientUtil.doPostJson(psapacewebapi_url + "/RealData", JSONObject.toJSONString(p2), null);
//                JSONObject resJSON = (JSONObject) JSONObject.parse(resString);
//                //JSONObject resJSON = (JSONObject) JSONObject.parse("{\"code\":0,\"mesg\":\"succeed\",\"data\":{\"count\":2,\"values\":[{\"pid\":22,\"name\":\"/demo/Tag01\",\"pv\":1111,\"tm\":\"2025-11-08 17:38:00.000\",\"qy\":32},{\"pid\":23,\"name\":\"/demo/Tag02\",\"pv\":1200,\"tm\":\"2025-11-08 17:38:00.000\",\"qy\":32}]}}");
//                //点长名和时间值字典
//                HashMap<String,String> mapData=new HashMap<>();
//                if (resJSON.getString("code").equals("0")||resJSON.getString("code").equals("1")) {
//                    Long id = 1l;
//                    JSONObject dataJSON = resJSON.getJSONObject("data");
//                    JSONArray valuesArray = dataJSON.getJSONArray("values");
//                    System.out.println("4444444444444");
//                    List<JSONObject> resData = new ArrayList<>();
//                    EmsTagRealTrend obj = new EmsTagRealTrend();
//                    for (Integer i = 0; i < valuesArray.size(); i++) {
//                        JSONObject oneData = valuesArray.getJSONObject(i);
//                        //obj.setId(id++);
//                        obj.setTagId(oneData.getLong("pid"));
//                        obj.setLongName(oneData.getString("name"));
//
//                        //obj.setLongName(oneData.getString("name").replace("/", "\\"));
//                        System.out.println(oneData.getString("name"));//      /demo/Tag01
//                        // String name=oneData.getString("name").replace("/","\\");
//                       // JSONArray hisArray = oneData.getJSONArray("items");
//
//                        obj.setDataValue(oneData.getString("pv"));
//                        obj.setDataQuantity(oneData.getLong("qy"));
//                        obj.setDataTime(TimeUnits.getDateByStr(oneData.getString("tm"), "yyyy-MM-dd HH:mm:ss"));
//                        System.out.println(TimeUnits.parseDate(obj.getDataTime()));
//                            mapData.put(obj.getLongName()+TimeUnits.parseDate(obj.getDataTime()),obj.getDataValue());
//
//                    }
//
//                    //匹配数据
//                    for(HashMap<String,Object> d:res){
//                        String longname=d.get("longName").toString();
//                        List<String> dataList= (List<String>) d.get("hisData");
//                        for (Integer i=0;i<timeList.size();i++) {
//                            System.out.println(timeList.get(i));
//                            if(mapData.containsKey(longname+timeList.get(i))){
//                                dataList.set(i,mapData.get(longname+timeList.get(i)));
//
//                            }
//                        }
//                    }
////                    for(Integer i=0;i<res.size();i++){
////
////                       String longname=res.get(i).get("longName").toString();
////                        System.out.println("12"+longname);
////                        List<String> dataList= (List<String>) res.get(i).get("hisData");
////
////                            if(mapData.containsKey(longname)){
////                                dataList.set(i,mapData.get(longname));
////                                dataList.get(i);
////                        }
////                    }
//
//                } else {
//                    //接口调用不成功
//                }
//
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//        return res;
//    }
    private List<HashMap<String,Object>> getChartHistoryData(EmsTagRealTrend emsTagRealTrend,  List<String> timeList, Long interval) {
        List<HashMap<String,Object>> res = new ArrayList<>();
        //List<String> timeList = new ArrayList<>();
        if (emsTagRealTrend.getTagSourceType() == 1L) {
            try {
                //初始化
                Long aaa=1L;
                for(String longname: emsTagRealTrend.getLongNameArray()){
                    HashMap<String,Object> tag=new HashMap<>();
                    tag.put("longName",longname.replace("\\","/"));
                    //System.out.println("111:"+longname); // 111:\demo\Tag02
                    res.add(tag);
                    List<String> dataList=new ArrayList<>();
                    List<String> timeData = new ArrayList<>();
                    tag.put("hisData",dataList);
                    tag.put("timeList",timeData);
//                    for (String tm :timeList) {
//                        //dataList.add((aaa++).toString());
//                        dataList.add("null");
//                    }
                }

                Map<String, Object> p2 = new HashMap<>();
                p2.put("btime", TimeUnits.parseDate(emsTagRealTrend.getQueryStartTime()));
                p2.put("etime", TimeUnits.parseDate(emsTagRealTrend.getQueryEndTime()));
                JSONObject aggredata = new JSONObject();
                aggredata.put("aggfunc", "ENDVAL");//原始差值：ORGINTVE  结束数据：ENDVAL
                aggredata.put("tagnames", String.join(",", emsTagRealTrend.getLongNameArray()));
                p2.put("aggredata", aggredata);
                p2.put("interval", interval);

                String resString = HttpClientUtil.doPostJson(psapacewebapi_url + "/HistAggreData", JSONObject.toJSONString(p2), null);
                JSONObject resJSON = (JSONObject) JSONObject.parse(resString);
                //点长名和时间值字典
                HashMap<String,String> mapData=new HashMap<>();
                List<String> timeData1 = new ArrayList<>();
                if (resJSON.getString("code").equals("0")||resJSON.getString("code").equals("1")) {
                    Long id = 1l;
                    JSONObject dataJSON = resJSON.getJSONObject("data");
                    JSONArray valuesArray = dataJSON.getJSONArray("values");

                    //List<String> resData = new ArrayList<>();
                    EmsTagRealTrend obj = new EmsTagRealTrend();
                    for (Integer i = 0; i < valuesArray.size(); i++) {
                        JSONObject oneData = valuesArray.getJSONObject(i);
                        //obj.setId(id++);
                        obj.setTagId(oneData.getLong("pid"));
                       // System.out.println(oneData.getString("name"));
                        obj.setLongName(oneData.getString("name"));
                        // String name=oneData.getString("name").replace("/","\\");
                        JSONArray hisArray = oneData.getJSONArray("items");

                        for (Integer j = 0; j < hisArray.size(); j++) {
                            EmsTagRealTrend map = new EmsTagRealTrend();
                            map.setId(id++);
                            map.setTagId(obj.getTagId());
                            map.setLongName(obj.getLongName());
                            map.setDataTime(TimeUnits.getDateByStr(hisArray.getJSONObject(j).getString("tm"), "yyyy-MM-dd HH:mm:ss"));
                            map.setDataValue(hisArray.getJSONObject(j).getString("pv"));
                            map.setDataQuantity(hisArray.getJSONObject(j).getLong("qy"));
                            mapData.put(obj.getLongName()+TimeUnits.parseDate(map.getDataTime()),map.getDataValue());
                            //resData.add(map.getDataValue());
                            timeData1.add(TimeUnits.parseDate(map.getDataTime()));
                            List<String> dataList= (List<String>) res.get(i).get("hisData");
                            List<String> timeData= (List<String>) res.get(i).get("timeList");
                            dataList.add(j,map.getDataValue());
                            timeData.add(timeData1.get(j));
                        }
                        //Calendar calendar = Calendar.getInstance();
                        Date etime = TimeUnits.getDateByStr(hisArray.getJSONObject(hisArray.size() - 1).getString("tm"), "yyyy-MM-dd HH:mm:ss");
//                        calendar.setTime(etime);
//                        calendar.add(Calendar.SECOND, -300);
//                        Date stime = calendar.getTime();
//                        timeList=TimeUnits.generateTimeIntervalsString(stime,etime,10,false);
                        if(emsTagRealTrend.getTimeCycle()==0){
                            emsTagRealTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -60);
                            Date stime = calendar.getTime();
                            emsTagRealTrend.setQueryStartTime(stime);
                            //interval=10L;
                            //时间轴 时间生成  目前是写死当前时间到前一分钟
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, Math.toIntExact(interval),false);
                        }else if(emsTagRealTrend.getTimeCycle()==1){
                            emsTagRealTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -300);//最近5分钟
                            Date stime = calendar.getTime();
                            emsTagRealTrend.setQueryStartTime(stime);
                            //interval=10L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, Math.toIntExact(interval),false);
                        }else if(emsTagRealTrend.getTimeCycle()==2){
                            emsTagRealTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -900);
                            Date stime = calendar.getTime();
                            emsTagRealTrend.setQueryStartTime(stime);
                            //interval=10L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, Math.toIntExact(interval),false);
                        }else if(emsTagRealTrend.getTimeCycle()==3){
                            emsTagRealTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -1800);
                            Date stime = calendar.getTime();
                            emsTagRealTrend.setQueryStartTime(stime);
                            //interval=10L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, Math.toIntExact(interval),false);
                        }else if(emsTagRealTrend.getTimeCycle()==4){
                            emsTagRealTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -3600);
                            Date stime = calendar.getTime();
                            emsTagRealTrend.setQueryStartTime(stime);
                            //interval=60L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, Math.toIntExact(interval),false);
                        }else if(emsTagRealTrend.getTimeCycle()==5){
                            emsTagRealTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -14400);
                            Date stime = calendar.getTime();
                            emsTagRealTrend.setQueryStartTime(stime);
                            //interval=60L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, Math.toIntExact(interval),false);
                        }else if(emsTagRealTrend.getTimeCycle()==6){
                            emsTagRealTrend.setQueryEndTime(etime);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(etime);
                            calendar.add(Calendar.SECOND, -28800);//最近8小时
                            Date stime = calendar.getTime();
                            emsTagRealTrend.setQueryStartTime(stime);
                            //interval=60L;
                            timeList=TimeUnits.generateTimeIntervalsString(stime,etime, Math.toIntExact(interval),false);
                        }
                    }

                    //匹配数据
//                    for(HashMap<String,Object> d:res){
//                        String longname=d.get("longName").toString();
//                        List<String> dataList= (List<String>) d.get("hisData");
//                        for (Integer i=0;i<timeList.size();i++) {
//                            if(mapData.containsKey(longname+timeList.get(i))){
//                            dataList.set(i,mapData.get(longname+timeList.get(i)));// 11-20改
//                            //    dataList.set(i,resData.get(i));
//                            }
//                        }
//                    }

                } else {
                    System.out.println("接口调用不成功!"+res);
                }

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
