package com.fportal.common.utils;

import org.apache.commons.lang3.StringUtils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 时间处理类
 *
 * @author zhouyh
 * @date 2025-05-06
 */
public class TimeUnits {
    //日期格式化为字符串
    public static String parseDate(Date date) {
        if (date == null) {
            return "";
        }
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String str = dateFormat.format(date);
        return str;
    }

    //日期格式化为指定字符串
    public static String parseDateByFormat(Date date, String format) {
        if (date == null) {
            return "";
        }
        DateFormat dateFormat = new SimpleDateFormat(format);
        String str = dateFormat.format(date);
        return str;
    }

    //获取当前日期多少毫秒后的日期
    public static Date getDateMs(Date d, long ms) {
        Date rd = new Date();
        rd.setTime(d.getTime() + ms);
        return rd;
    }

    //把yyyy-MM-dd HH:mm:ss格式化字符串转成日期
    public static Date getDateByStr(String str, String parseStr) throws ParseException {
        if (StringUtils.isBlank(str) || StringUtils.isBlank(parseStr)) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(parseStr);
        Date date = sdf.parse(str);
        return date;
    }

    //获取当前时间所在日 【当天的00:00:00】
    public static Date getDateToday() throws ParseException {
        // 获取当前系统时间
        LocalDateTime now = LocalDateTime.now();

        // 设置为当天的00:00:00
        LocalDateTime midnight = now.withHour(0)
                .withMinute(0)
                .withSecond(0)
                .withNano(0);
        // 格式化为yyyy-MM-dd 00:00:00
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = midnight.format(formatter);
        return getDateByStr(formattedDateTime, "yyyy-MM-dd HH:mm:ss");
    }

    //获取当前系统时间
    public static Date getDateNow() throws ParseException {
        // 获取当前系统时间
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = now.format(formatter);
        return getDateByStr(formattedDateTime, "yyyy-MM-dd HH:mm:ss");
    }

    public static List<Date> generateTimeIntervals(Date sDate, Date eDate, Integer second, Boolean useEndTime) {
        List<Date> result = new ArrayList<>();
        if (eDate.before(sDate)) return result;
        if(second<1) second=1;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(sDate);

        while (calendar.getTime().before(eDate)) {
            result.add(calendar.getTime());
            calendar.add(Calendar.SECOND, second); // 增加10秒
        }
        // 包含结束时间点
        if (useEndTime && calendar.getTime().equals(eDate)) {
            result.add(calendar.getTime());
        }
        return result;
    }

    public static List<String> generateTimeIntervalsString(Date sDate, Date eDate, Integer second, Boolean useEndTime) {
        List<String> result = new ArrayList<>();
        if (eDate.before(sDate)) return result;
        if(second<1) second=1;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(sDate);
// 跳过开始时间点，直接从第一个间隔开始
        calendar.add(Calendar.SECOND, second);
        while (calendar.getTime().before(eDate)) {
            result.add(parseDate(calendar.getTime()));
            calendar.add(Calendar.SECOND, second); // 增加10秒
        }
        // 包含结束时间点
        if (useEndTime && calendar.getTime().equals(eDate)) {
            result.add(parseDate(calendar.getTime()));
        }
        return result;
    }
}
