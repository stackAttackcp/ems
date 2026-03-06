package com.fportal.common.utils;

import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class InfluxDBUtils {

    //格式化日期字符串
    //把parseStr(例如：yyyy-MM-dd HH:mm:ss)格式化字符串转成influx的日期格式
    public static String getInfluxTimeStr(String str,String parseStr) throws ParseException {
        if(StringUtils.isBlank(str)||StringUtils.isBlank(parseStr)){
            return "";
        }
        SimpleDateFormat sdf = new SimpleDateFormat(parseStr);
        Date date = sdf.parse(str);

        String changeStr="yyyy-MM-dd时间HH:mm:ss";
        SimpleDateFormat cg=new SimpleDateFormat(changeStr);
        String result = cg.format(date).replace("时间", "T")+"+08:00";
        return result;
    }

    //格式化日期
    //把日期转成influx的日期格式
    public static String getInfluxDate(Date date) throws ParseException {
        if(date==null){
            return "";
        }

        String changeStr="yyyy-MM-dd时间HH:mm:ss";
        SimpleDateFormat cg=new SimpleDateFormat(changeStr);
        String result = cg.format(date).replace("时间", "T")+"+08:00";
        return result;
    }


    //获取数据批次号
    public static String getDataNo(){
        String dateNo = TimeUnits.parseDateByFormat(new Date(),"yyyyMMddHHmmssSSS");
        Random random = new Random();
        //数据批次号 日期+4为随机数
        int randomNumber = 1000 + random.nextInt(9000); // 生成1000到9999之间的随机数
        String pno =dateNo+randomNumber;
        return pno;
    }

}
