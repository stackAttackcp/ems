package com.fportal.system.service.impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.utils.StringUtils;
import com.fportal.common.utils.BusiTimeUtils;
import com.fportal.common.utils.http.HttpClientUtil;
import com.fportal.system.domain.EmsMeterenergydaydata;
import com.fportal.system.domain.EmsMeterparams;
import com.fportal.system.domain.EmsMeters;
import com.fportal.system.mapper.EmsMeterenergydaydataMapper;
import com.fportal.system.mapper.EmsMeterparamsMapper;
import com.fportal.system.mapper.EmsMetersMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsEnergyhistoryrecordMapper;
import com.fportal.system.domain.EmsEnergyhistoryrecord;
import com.fportal.system.service.IEmsEnergyhistoryrecordService;

/**
 * 计量表历史数据补录Service业务层处理
 * 
 * @author chengp
 * @date 2025-07-09
 */
@Service
public class EmsEnergyhistoryrecordServiceImpl implements IEmsEnergyhistoryrecordService 
{
    @Autowired
    private EmsEnergyhistoryrecordMapper emsEnergyhistoryrecordMapper;
    @Autowired
    private EmsMetersMapper emsMetersMapper;
    @Autowired
    private EmsMeterparamsMapper emsMeterparamsMapper;
    @Autowired
    private EmsMeterenergydaydataMapper emsMeterenergydaydataMapper;

    /**
     * 查询计量表历史数据补录
     * 
     * @param id 计量表历史数据补录主键
     * @return 计量表历史数据补录
     */
    @Override
    public EmsEnergyhistoryrecord selectEmsEnergyhistoryrecordById(Long id)
    {
        return emsEnergyhistoryrecordMapper.selectEmsEnergyhistoryrecordById(id);
    }

    /**
     * 查询计量表历史数据补录列表
     * 
     * @param emsEnergyhistoryrecord 计量表历史数据补录
     * @return 计量表历史数据补录
     */
    @Override
    public List<EmsEnergyhistoryrecord> selectEmsEnergyhistoryrecordList(EmsEnergyhistoryrecord emsEnergyhistoryrecord)
    {
        return emsEnergyhistoryrecordMapper.selectEmsEnergyhistoryrecordList(emsEnergyhistoryrecord);
    }

    /**
     * 新增计量表历史数据补录
     * 
     * @param emsEnergyhistoryrecord 计量表历史数据补录
     * @return 结果
     */
    @Override
    public int insertEmsEnergyhistoryrecord(EmsEnergyhistoryrecord emsEnergyhistoryrecord)
    {
        return emsEnergyhistoryrecordMapper.insertEmsEnergyhistoryrecord(emsEnergyhistoryrecord);
    }

    /**
     * 修改计量表历史数据补录
     * 
     * @param emsEnergyhistoryrecord 计量表历史数据补录
     * @return 结果
     */
    @Override
    public int updateEmsEnergyhistoryrecord(EmsEnergyhistoryrecord emsEnergyhistoryrecord)
    {
        return emsEnergyhistoryrecordMapper.updateEmsEnergyhistoryrecord(emsEnergyhistoryrecord);
    }

    /**
     * 批量删除计量表历史数据补录
     * 
     * @param ids 需要删除的计量表历史数据补录主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyhistoryrecordByIds(Long[] ids)
    {
        return emsEnergyhistoryrecordMapper.deleteEmsEnergyhistoryrecordByIds(ids);
    }

    /**
     * 删除计量表历史数据补录信息
     * 
     * @param id 计量表历史数据补录主键
     * @return 结果
     */
    @Override
    public int deleteEmsEnergyhistoryrecordById(Long id)
    {
        return emsEnergyhistoryrecordMapper.deleteEmsEnergyhistoryrecordById(id);
    }
    @Value("${daySection.dayHours}")
    private int dayHours;//结算时间-小时：8，表示8点结算；
    @Value("${daySection.dayMinutes}")
    private int dayMinutes;//结算时间-分钟：0，表示整分钟
    @Value("${daySection.daySet}")
    private int daySet;//日期取值方式，0表示取起始，1表示取截止；
    @Value("${daySection.queryRange}")
    private int queryRange;//点位查询历史数据的范围，查前多少分钟内数据
    @Value("${psapacewebapi.url}")
    private String psapacewebapi_url;

//数据补录
    @Autowired
    private BusiTimeUtils busiTimeUtils;
    @Override
    public AjaxResult buluEmsEnergyhistoryData(EmsEnergyhistoryrecord emsEnergyhistoryrecord) throws ParseException{

        Double hisvalStart=0.0d;
        Double hisvalEnd=0.0d;
        String starttime1,endtime1,starttime2,endtime2;
        String starttime,endtime;
//        int dayHours=0;//结算时间-小时：8，表示8点结算；
//        int dayMinutes=0;
        //int dayset=0;//日期取值方式，0表示取起始，1表示取截止；
        String reportday;
        //int queryRange = -10; //点位查询历史数据的范围，查前多少分钟内数据
        SimpleDateFormat format2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//获取补录的起始截止日期
        if(emsEnergyhistoryrecord.getStime()==null){
            return AjaxResult.error("没有设置起始日期");
        }
        String sdateStr = emsEnergyhistoryrecord.getStime().toString();

//获取计量表ids
        Long[] meterIds = null;
        String meters ="";
        if(emsEnergyhistoryrecord.getMeters()!=null){
            try {
                meters=emsEnergyhistoryrecord.getMeters();
                meterIds=  Arrays.stream(meters.split(","))
                        .map(String::trim)
                        .map(Long::valueOf)
                        .toArray(Long[]::new);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("包含非数字字符", e);
            }
        }

        Date edate = new Date();
        String edateStr = "";
        if(emsEnergyhistoryrecord.getEtime()!=null){
            edateStr = emsEnergyhistoryrecord.getEtime().toString();
            SimpleDateFormat format = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);
            edate = format.parse(edateStr);
            //edate = getDateByStr(edateStr,"yyyy-MM-dd HH:mm:ss");
        }
        SimpleDateFormat format = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);
        Date sdate = format.parse(sdateStr);
       // Date sdate = getDateByStr(sdateStr,"yyyy-MM-dd HH:mm:ss");
        Date nowtime = new Date();
        long nowtimeMills = nowtime.getTime();
        long edateMills = edate.getTime();

//查询表名存记录表
       // String  mSql ="select metername from ems_meters where id in("+meterIds+")";
        List<EmsMeters> emsMetersList = emsMetersMapper.selectEmsMetersByIds(meterIds);
//        List<Map<String, Object>> list1=dataSource.excuteTenantSqlQuery(mSql,"t01");
        StringBuilder sb=new StringBuilder();
        if(emsMetersList!=null&&emsMetersList.size()>0){
            for(int i = 0; i < emsMetersList.size(); i++) {
                EmsMeters emsMeters = emsMetersList.get(i);
                sb.append(emsMeters.getMetername()).append(",");
                if(i == 1 && emsMetersList.size() > 2) {
                    sb.append("......");
                    break;
                }
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        String metername=sb.toString();
//        List<Map<String,Object>> list = new ArrayList<Map<String,Object>>();
//        List<Map<String,String>> meterlist = new ArrayList<Map<String,String>>();
//补录历史记录
        //String hisuuid=getuuid("");
        SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
        //Date date = format.parse(trantime(new Date()));;
        String upsql="";//写值语句；
        try{
           // EmsEnergyhistoryrecord energyhistoryrecord = new EmsEnergyhistoryrecord();
            emsEnergyhistoryrecord.setRecordtime(new Date());
            emsEnergyhistoryrecord.setBlstate((long) 0);
            emsEnergyhistoryrecord.setMeters(metername);
            emsEnergyhistoryrecordMapper.insertEmsEnergyhistoryrecord(emsEnergyhistoryrecord);
           // String  hisInsertSql ="insert into ems_energyhistoryrecord (id,recordtime,blstate,stime,etime,meters) values('"+hisuuid+"','"+trantime(new Date())+"',0,'"+sdateStr+"','"+edateStr+"','"+metername+"')";

//            String sql="select m.id,m.metername,m.energyid,e.energyname,m.ratio,u.id as unitid,u.unittype from ems_meters m LEFT JOIN ems_energy e on m.energyid=e.id LEFT JOIN ems_energy_unit u on e.unitid=u.id where m.autoacquire=1";//取自动采集的计量表对象
//            if (meterIds!=null) {
//                sql +=" and m.id in("+meterIds+")";
//            }
//            meterlist = dataSource.excuteTenantSqlQuery(sql,"t01");
//            data.put("计量表清单",meterlist);

        }catch(Exception e){
//更新补录历史记录
            emsEnergyhistoryrecord.setBlstate((long) 0);
            emsEnergyhistoryrecord.setResult("补录失败：查询计量表失败");
            emsEnergyhistoryrecordMapper.updateEmsEnergyhistoryrecord(emsEnergyhistoryrecord);
            //String hisupsql="update ems_energyhistoryrecord set blstate=0 ,result='补录失败：查询计量表失败' where id="+hisuuid;
            return AjaxResult.error("补录失败,查询计量表失败");
        }

        for(int i=0; i<emsMetersList.size(); i++){
            try {
                Long id = emsMetersList.get(i).getId();
                EmsMeterparams emsMeterparams = emsMeterparamsMapper.selectEmsMeterparamsBymeterId(id);
//                sql="select paramlongname from ems_meterparams WHERE paramcode='MeterReading' and meterid="+emsMetersList.get(i).get("id");
//                List pnList = dataSource.excuteTenantSqlQuery(sql,"t01");
                //data.put("pnList",pnList);
                //if(pnList.size()>0){
                    String paramlongname=emsMeterparams.getParamlongname();
                    if(paramlongname==null || paramlongname.isEmpty()){
                    }else{
                        emsMetersList.get(i).setParamlongname(paramlongname);
                    }
               // }
            }
            catch(Exception e){
                return AjaxResult.error(e.getMessage());
            }
        }

        while(true){
            try{
                long sdateMills = sdate.getTime();
                if(sdateMills>nowtimeMills||sdateMills>edateMills){
                    break;
                }

                Calendar c1 = Calendar.getInstance();
                Calendar c2 = Calendar.getInstance();
                c1.setTime(sdate);
                c2.setTime(getAfterHour(sdate,1));

                switch(daySet){
                    case 0:
                        //周期翻转时间点
                        c1.set(Calendar.HOUR_OF_DAY, dayHours);
                        c1.set(Calendar.MINUTE, dayMinutes);
                        starttime=trantime(c1.getTime());//起始时间
                        reportday=starttime.substring(0,10);//报表日期
                        endtime1=trantime(c1.getTime());//起始值截止时间
                        c1.add(Calendar.HOUR_OF_DAY, 24);
                        endtime=trantime(c1.getTime());//截止时间
                        c1.add(Calendar.HOUR_OF_DAY, -24);
                        c1.add(Calendar.MINUTE, queryRange);
                        starttime1=trantime(c1.getTime());//起始值起始时间

                        //取截止值时间：
                        c2.set(Calendar.SECOND, 0);
                        endtime2=trantime(c2.getTime());//当前时间
                        c2.add(Calendar.MINUTE, queryRange);
                        starttime2=trantime(c2.getTime());//当前时间早一分钟当起始读数

                     //   data.put("时间：",reportday+";"+starttime+";"+endtime+";"+starttime1+";"+endtime1+";"+starttime2+";"+endtime2);
                        break;
                    case 1:
                        c1.set(Calendar.HOUR_OF_DAY, dayHours);
                        c1.set(Calendar.MINUTE, dayMinutes);
                        c1.set(Calendar.SECOND, 0);
                        starttime=trantime(c1.getTime());//起始时间
                        endtime1=trantime(c1.getTime());//起始值截止时间
                        c1.add(Calendar.HOUR_OF_DAY, 24);
                        endtime=trantime(c1.getTime());//截止时间
                        reportday=endtime.substring(0,10);//报表日期
                        c1.add(Calendar.HOUR_OF_DAY, -24);
                        c1.add(Calendar.MINUTE, queryRange);
                        starttime1=trantime(c1.getTime());//起始值起始时间

                        //取截止值时间：
                        c2.set(Calendar.SECOND, 0);
                        endtime2=trantime(c2.getTime());//截止值截止时间
                        c2.add(Calendar.MINUTE, queryRange);
                        starttime2=trantime(c2.getTime());//截止值起始时间

                       // data.put("时间：",reportday+";"+starttime+";"+endtime+";"+starttime1+";"+endtime1+";"+starttime2+";"+endtime2);
                        break;
                    default:
                        throw new IllegalStateException("Unexpected value: " + daySet);
                }

                for(int i=0; i<emsMetersList.size(); i++){
                    try {
                        if(emsMetersList.get(i).getParamlongname()!=null){
                            String paramlongname=emsMetersList.get(i).getParamlongname();
                            //System.out.println(paramlongname);//  \demo\Tag01
                            Map<String,Object> params=new HashMap<>();
                            Map<String,Object> aggre=new HashMap<>();
                            //params.put("tagnames", "\\demo\\Tag01,\\demo\\Tag02");
                            //params.put("tagnames", paramlongname);//  \\demo\\Tag01
                            aggre.put("tagnames", paramlongname);
                            aggre.put("aggfunc","ENDVAL");//聚合函数 -结束值
                            params.put("aggredata",aggre);
                            params.put("interval", 600);//查询间隔(秒)
                            params.put("btime",starttime1);//2025-07-01 23:50:00
                            params.put("etime",endtime1);//2025-07-02 00:00:00
                            //取原始历史值 --获取历史统计数据
                            String s = JSONObject.toJSONString(params); //todo 若最后一个数据质量戳为bad 不是192 怎么获取最后为good的一条数据-  无接口实现
                            String res= HttpClientUtil.doPostJson(psapacewebapi_url+"/HistAggreData", s, null);
                            //def psData = psSql.getExecQuery("select a.taglongname,a.times,a.hisval from pshisdata as a where a.taglongname = '"+paramlongname+"' and a.starttime ='"+starttime1+"' and a.endtime = '"+endtime1+"' order by a.times desc limitpage 1,1")
                            //System.out.println(res);
                            if(StringUtils.isNotEmpty(res)){
                                JSONObject jsonObj = JSON.parseObject(res);
                                int code = jsonObj.getIntValue("code");
                                if(code==0){
                                    JSONArray items = jsonObj.getJSONObject("data")
                                            .getJSONArray("values")
                                            .getJSONObject(0)
                                            .getJSONArray("items");
                                    JSONObject lastItem = items.getJSONObject(items.size() - 1);
                                    int qy = lastItem.getIntValue("qy");
                                    if(192==qy){
                                        //质量戳为好
                                        hisvalStart = lastItem.getDouble("pv");
                                    }else {
                                        hisvalStart=-999d;
                                    }
                                }else {
                                    return AjaxResult.error("WebAPI接口调用出错，错误码："+code);
                                }
                                // for(int a=0; a<psData.getRows().size(); a++){
                                //     Map itemMap = psData.getRows().get(a).getItemMap();
                                //     hisvalStart=itemMap.get("hisval");
                                // }
//                                int psNum = psData.getRows().size();
//                                Map itemMap = psData.getRows().get(psNum-1).getItemMap();
                              //  hisvalStart=itemMap.get("hisval");
                            }else{
                                hisvalStart=-999d;
                            }
                            Map<String,Object> params1=new HashMap<>();
                            Map<String,Object> aggre1=new HashMap<>();
                            //params.put("tagnames", "\\demo\\Tag01,\\demo\\Tag02");
                            //params1.put("tagnames", paramlongname);
                            aggre1.put("tagnames", paramlongname);
                            aggre1.put("aggfunc","ENDVAL");//聚合函数 -结束值
                            params1.put("aggredata",aggre1);
                            params1.put("interval", 600);//查询间隔(秒)
                            params1.put("btime",starttime2);
                            params1.put("etime",endtime2);
                            //取原始历史值 --获取历史统计数据
                            String res1= HttpClientUtil.doPostJson(psapacewebapi_url+"/HistAggreData", JSONObject.toJSONString(params1), null);
                            //def psData1 = psSql.getExecQuery("select a.taglongname,a.times,a.hisval from pshisdata as a where a.taglongname = '"+paramlongname+"' and a.starttime ='"+starttime2+"' and a.endtime = '"+endtime2+"' order by a.times desc limitpage 1,1")
                            if(StringUtils.isNotEmpty(res1)){
                                JSONObject jsonObj1 = JSON.parseObject(res1);
                                int code = jsonObj1.getIntValue("code");
                                if(code==0){
                                    JSONArray items = jsonObj1.getJSONObject("data")
                                            .getJSONArray("values")
                                            .getJSONObject(0)
                                            .getJSONArray("items");
                                    JSONObject lastItem = items.getJSONObject(items.size() - 1);
                                    int qy = lastItem.getIntValue("qy");
                                    if(192==qy){
                                        //质量戳为好
                                        hisvalEnd = lastItem.getDouble("pv");
                                    }
                                    else {
                                        hisvalEnd=-999d;
                                    }
                                }else {
                                    return AjaxResult.error("WebAPI接口调用出错，错误码："+code);
                                }
                            }else{
                                hisvalEnd=-999d;
                            }
                            //计算起始读数、截止读数、用量；
                            double startValue = Double.parseDouble(String.format("%.2f",hisvalStart*Double.parseDouble(String.valueOf(emsMetersList.get(i).getRatio()))));
                            double endValue = Double.parseDouble(String.format("%.2f",hisvalEnd*Double.parseDouble(String.valueOf(emsMetersList.get(i).getRatio()))));
                            //String quantity=String.format("%.2f", endValue-startValue);
                            double quantity=Double.parseDouble(String.format("%.2f", endValue-startValue));
                            //判断日报是否存在
                            EmsMeterenergydaydata emsMeterenergydaydata = new EmsMeterenergydaydata();
                            emsMeterenergydaydata.setMeterid(emsMetersList.get(i).getId());
                            emsMeterenergydaydata.setReportday(format1.parse(reportday));
                            List<EmsMeterenergydaydata> meterenergydaydataList = emsMeterenergydaydataMapper.selectEmsMeterenergydaydataList(emsMeterenergydaydata);
                            //List<Map<String,String>> meterdaydata = dataSource.excuteTenantSqlQuery("select id from ems_meterenergydaydata where meterid="+meterlist.get(i).get("id")+" and reportday='"+reportday+"'","t01");
                            int datastate;
                            String stateremark="";
                            if(quantity<0){
                                datastate=10;
                                stateremark="用量小于0，异常";
                            } else{
                                datastate=0;
                            }
                            if(meterenergydaydataList.size()>0){
                                //有日数据，更新
                                emsMeterenergydaydata.setOrgstartnumber(startValue);
                                emsMeterenergydaydata.setOrgendnumber(endValue);
                                emsMeterenergydaydata.setOrgquantity(quantity);
                                emsMeterenergydaydata.setQuantity(quantity);
                                emsMeterenergydaydata.setDatastate(datastate);
                                emsMeterenergydaydata.setStateremark(stateremark);
                                emsMeterenergydaydata.setAutoacquired(1);
                                emsMeterenergydaydata.setIszero(0);
                                emsMeterenergydaydata.setIslocked(0);
                                emsMeterenergydaydata.setIssumcalc(0);
                                emsMeterenergydaydata.setModifyuserame("系统程序");
                                emsMeterenergydaydata.setModifytime(new Date());
                                emsMeterenergydaydata.setId(meterenergydaydataList.get(0).getId());
                                emsMeterenergydaydataMapper.updateEmsMeterenergydaydata(emsMeterenergydaydata);
                                //upsql="update ems_meterenergydaydata set orgstartnumber="+startValue+",orgendnumber="+endValue+",orgquantity="+quantity+",quantity="+quantity+",datastate="+datastate+",stateremark='"+stateremark+"',autoacquired=1,iszero=0,islocked=0,issumcalc=0,modifyuserame='系统程序',modifytime='"+trantime(new Date())+"' where id="+meterdaydata.get(0).get("id");
                                //dataSource.excuteTenantSql(upsql,"t01");
                            }
                            else{
                                //无日数据，插入
                                emsMeterenergydaydata.setMeterid(emsMetersList.get(i).getId());
                                emsMeterenergydaydata.setReportday(format1.parse(reportday));
                                emsMeterenergydaydata.setEnergyid(emsMetersList.get(i).getEnergyid());
                                emsMeterenergydaydata.setRatio(1d);
                                emsMeterenergydaydata.setStarttime(format2.parse(starttime));
                                emsMeterenergydaydata.setEndtime(format2.parse(endtime));
                                emsMeterenergydaydata.setOrgstartnumber(startValue);
                                emsMeterenergydaydata.setOrgendnumber(endValue);
                                emsMeterenergydaydata.setOrgquantity(quantity);
                                emsMeterenergydaydata.setQuantity(quantity);
                                emsMeterenergydaydata.setUnitid(emsMetersList.get(i).getUnitid());
                                emsMeterenergydaydata.setDatastate(datastate);
                                emsMeterenergydaydata.setStateremark(stateremark);
                                emsMeterenergydaydata.setAutoacquired(1);
                                emsMeterenergydaydata.setIszero(0);
                                emsMeterenergydaydata.setIslocked(0);
                                emsMeterenergydaydata.setIssumcalc(0);
                                emsMeterenergydaydata.setModifyuserame("系统程序");
                                emsMeterenergydaydata.setModifytime(new Date());
                                emsMeterenergydaydataMapper.insertEmsMeterenergydaydata(emsMeterenergydaydata);
                                //String uuid=getuuid("");
                               // upsql="insert into ems_meterenergydaydata (id,meterid,reportday,energyid,ratio,starttime,endtime,orgstartnumber,orgendnumber,orgquantity,quantity,unitid,datastate,autoacquired,iszero,islocked,issumcalc,modifyuserame,modifytime) values" +
 //"('"+uuid+"','"+meterlist.get(i).get("id")+"','"+reportday+"','"+meterlist.get(i).get("energyid")+"',1,'"+starttime+"','"+endtime+"','"+startValue+"','"+endValue+"','"+quantity+"','"+quantity+"','"+meterlist.get(i).get("unitid")+"',"+datastate+",1,0,0,0,'系统程序','"+trantime(new Date())+"')";
                                //dataSource.excuteTenantSql(upsql,"t01");
                            }
                        }
                    } catch (Exception e) {
                        return AjaxResult.error(e.getMessage());
                    }
                }
            }catch(Exception e){
                return AjaxResult.error(e.getMessage());
            }finally{
                sdate = getAfterHour(sdate,1);
            }

        }

//更新补录历史记录
        try{
            emsEnergyhistoryrecord.setBlstate((long) 1);
            emsEnergyhistoryrecord.setResult("补录成功");
            emsEnergyhistoryrecordMapper.updateEmsEnergyhistoryrecord(emsEnergyhistoryrecord);
//            String hisupsql="update ems_energyhistoryrecord set blstate=1,result='补录成功' where id="+hisuuid;
//            dataSource.excuteTenantSql(hisupsql,"t01");
        }catch(Exception e){
           return AjaxResult.error(e.getMessage());
        }

        return AjaxResult.success();
    }
    public static synchronized String getuuid(String str){
        Random random=new Random();
        Integer number =random.nextInt(900000)+100000;
        return str + System.currentTimeMillis() + String.valueOf(number);
    }

    public static synchronized String trantime(Date date){
        SimpleDateFormat ft = new SimpleDateFormat ("yyyy-MM-dd HH:mm:ss");
        return ft.format(date);
    }

    public static synchronized Date getDateByStr(String str,String parseStr) throws ParseException {
        if(str==null||parseStr==null){
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(parseStr);
        Date date = sdf.parse(str);
        return date;
    }

    //获取指定日期的第num天后的日期
    public static synchronized Date getAfterHour(Date time,int num){
        Calendar calendar = Calendar.getInstance(); //得到日历
        calendar.setTime(time);//把指定时间赋给日历
        calendar.add(Calendar.DAY_OF_MONTH, num);
        Date appointTime = calendar.getTime();
        return appointTime;
    }
}
