package com.fportal.common.utils;

import com.fportal.common.utils.bean.DateTimeObject;

import org.joda.time.DateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.Date;
import java.sql.*;

@Component
public class BusiTimeUtils {
    //实际生产中的起始日期（正数为本年，负数为上一年，数字代表时间的月份）
    private static int Start_Year = 1;
    public static int Start_Month = 1;
    public static int Start_Day = 0;
    public static float Start_Hour = 0;
    private static boolean Initailed = false;
    public static int StartMode = 0;//0从月初推算，1从月末倒推
    private static int BusiTimeUseEnd_Day;
    private static int BusiTimeUseEnd_Month;
    private static int BusiTimeUseEnd_Tour;
    private static int TourLength;//班号总数,总长度，索引从1开始
    private static Date FirstTourTime;//班号为1的一个日期（需精确到时,起始时间）
    /// <summary>
    /// 班次间隔时间
    /// </summary>
    public static int TourCycle = 8;
    public static Double Tour_Start = 0d;//班起始时间

   @Value("${daySection.dayHours}")
   private int dayHours;//结算时间-小时：8，表示8点结算；
    @Value("${daySection.dayMinutes}")
    private int dayMinutes;//结算时间-分钟：0，表示整分钟
    @Value("${daySection.daySet}")
    private int daySet;//日期取值方式，0表示取起始，1表示取截止；

    @Value("${teamSection.teamHours}")
    private int teamHours;//班次时间-小时：8，表示8点开始；
    @Value("${teamSection.teamMinutes}")
    private int teamMinutes;//班次时间-分钟：0，表示整分钟
    @Value("${teamSection.teamSet}")
    private int teamSet;// 0表示取起始，1表示取截止；
    @Value("${teamSection.length}")
    private Double length;//      #  班次时长 12


    @Value("${monthSection.monthSet}")
    private int monthSet;// 0表示取起始，1表示取截止；
    @Value("${monthSection.calculationType}")
    private int calculationType;//推算类型0从某日推算1是从月倒数天数推算
    @Value("${monthSection.monthStart}")
    private int monthStart;//#推算日期 monthStart=0代表从本月月初第一天到月末；其他数字代表从本月monthStart号到下一个月monthEnd号
    @Value("${monthSection.monthEnd}")
    private int monthEnd;
    @Value("${monthSection.sDayNum}")
    private int sDayNum;//#  起始日上个月倒数多少天
    @Value("${monthSection.eDayNum}")
    private int eDayNum;//#  截止日这个月倒数多少天

//    @Autowired
//    public void initConfig(@Value("${daySection.dayHours}") int  dayHours) {
//        Time.dayHours = dayHours;
//
//    }
//
//    public static int getDayHours() {
//        return dayHours;
//    }
//    @Autowired
//    public Time(Environment env) {
//        dayHours = Integer.parseInt(env.getProperty("daySection.dayHours"));
//        if(dayHours == 0) {
//            throw new IllegalStateException("配置缺失: your.property");
//        }
//    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        BusiTimeUtils busiTimeUtils = new BusiTimeUtils();
        DateTimeObject dt = busiTimeUtils.GetTimeSection("班", new DateTime());
        System.out.println(busiTimeUtils.GetMonth(new DateTime()));
        System.out.println(dt.getStartTime().toDate());
        System.out.println(dt.getEndTime().toDate());

    }

    /// 根据指定【自然时间点】获取该时间点对应【业务时间点】周期范围
    /// <param name="theTime">[自然时间点，不需转换为业务时间]</param>
    public  DateTimeObject GetTimeSection(String timeUnit, DateTime theTime) throws SQLException, ClassNotFoundException {
        DateTime STime = new DateTime();
        DateTime ETime = new DateTime();
        DateTimeObject dt = new DateTimeObject();
        switch (timeUnit)
        {
//            case 时:
//                STime = theTime.plusMinutes(-theTime.getMinuteOfHour()).plusSeconds(-theTime.getSecondOfMinute());
//                ETime = STime.plusHours(1);
//                dt.setStartTime(STime);
//                dt.setEndTime(ETime);
//                break;
            case "班":
                dt = GetTourSection(GetTour(theTime),STime,ETime);
                break;
            case "日":
                dt =  GetDaySection(GetDate(theTime),STime,ETime);
                break;
//            case eTimeUnit.周:
//                GetWeekSection(theTime, ref STime, ref ETime);
//                break;
            case "月":
                dt =  GetMonthDateSection(GetMonth(theTime),STime,ETime);
                break;
//            case eTimeUnit.季:
//                GetQuarterDate(GetQuarter(theTime), ref STime, ref ETime);
//                break;
//            case eTimeUnit.年:
//                GetYearDate(GetYear(theTime), ref STime, ref ETime);
//                break;
        }
        return dt;
    }

    /// 根据班次【业务时间】获取自然时间区间
    /// <param name="tour">班次业务时间</param>
    /// <param name="STime">起始自然时间</param>
    /// <param name="ETime">截止自然时间</param>
    public  DateTimeObject GetTourSection(DateTime tour,DateTime STime,DateTime ETime)
    {
        DateTimeObject dt = new DateTimeObject();
        if (teamSet == 0)//班次业务时间取起始
        {
            STime = tour;
            ETime = addHours(tour,length);
        }
        else
        {
            STime = addHours(tour,-length);
            ETime = tour;
        }
        dt.setStartTime(STime);
        dt.setEndTime(ETime);
        return dt;
    }

    /// 根据【自然时间】判断所属的班次(也可传入【业务时间】,只有班次可以这么传)
    /// <param name="time">自然时间</param>
    public  DateTime GetTour(DateTime time)
    {
        DateTime s;
        s = new DateTime(time.getYear(), time.getMonthOfYear(), time.getDayOfMonth(),0,0);
        int tour = (int)Math.ceil((time.getHourOfDay() - teamHours) / length);
        s = addHours(s,teamHours + length * tour);

        if (teamSet == 1)//取截止
        {
            while (s.getMillis() >= time.getMillis())
            {
                s = addHours(s,-length);
            }
            s = addHours(s,length);
        }
        else
        {
            while (s.getMillis() > time.getMillis())
            {
                s = addHours(s,-length);
            }
        }
        return s;
    }


    /// 根据业务时间【天】获取起始和截止时间范围[2019-01-04]
    /// <param name="Time">业务时间天</param>
    public  DateTimeObject GetDaySection(DateTime Time, DateTime STime, DateTime ETime)
    {
        DateTimeObject dt = new DateTimeObject();
        if (daySet == 0)//业务时间取起始的date
        {
            STime = addHours(Time,dayHours);
            ETime = STime.plusDays(1);
        }
        else
        {
            STime = addHours(Time.plusDays(-1),dayHours);
            ETime = STime.plusDays(1);
        }
        dt.setStartTime(STime);
        dt.setEndTime(ETime);
        return dt;

    }

    /// 根据【自然时间点】获取所属【业务时间 天】[2019 -01-04]
    /// <param name="time">传入当前时间</param>
    public  DateTime GetDate(DateTime time)
    {
        DateTime zero = new DateTime(time.getYear(), time.getMonthOfYear(), time.getDayOfMonth(),dayHours,dayMinutes);
        DateTime tempStart = addHours(zero,dayHours);
        if (tempStart.getMillis() > time.getMillis()) tempStart = tempStart.plusDays(-1);//跨天未跨周期
        DateTime tempEnd = tempStart.plusDays(1);

        if (daySet == 0)//取起始
        {
            return new DateTime(tempStart.getYear(), tempStart.getMonthOfYear(), tempStart.getDayOfMonth(),dayHours,dayMinutes);
        }
        else
        {
            return new DateTime(tempEnd.getYear(), tempEnd.getMonthOfYear(), tempEnd.getDayOfMonth(),dayHours,dayMinutes);
        }
    }

    /// 根据时间获取业务月
    /// <param name="time">传入当前时间</param>
    public  int GetMonth(DateTime time)
    {
        DateTime s = new DateTime(), e = new DateTime();
        DateTime temp = time;
        DateTimeObject dt = GetMonthDateSection(temp.getYear() * 100 + temp.getMonthOfYear(),s,e);
        s = dt.getStartTime();
        e = dt.getEndTime();
        if (time.getMillis() >= e.getMillis())
        {
            temp = time.plusMonths(1);
        }
        else if (time.getMillis()< s.getMillis())
        {
            temp = time.plusMonths(-1);
        }
        DateTimeObject newdt = GetMonthDateSection(temp.getYear() * 100 + temp.getMonthOfYear(), s, e);//矫正之后取起始和截止
        s = newdt.getStartTime();
        e = newdt.getEndTime();
        if (monthSet == 0)
        {
            return s.getYear() * 100 + s.getMonthOfYear();//取起始
        }
        else
        {
            return e.getYear() * 100 + e.getMonthOfYear();//取截止
        }
        //return time.Year * 100 + time.Month;
    }

    /// 根据业务月获取时间区间【2019-01-04】
    /// </summary>
    /// <param name="YearMonth"></param>
    /// <param name="StartDate"></param>
    /// <param name="EndDate"></param>
     public DateTimeObject GetMonthDateSection(int YearMonth, DateTime StartDate,DateTime EndDate)
    {
        int Year = YearMonth / 100;
        int Month = YearMonth % 100;
        if (monthSet == 0) //取起始
        {
            StartDate = new DateTime(Year, Month, 1,0,0);
            EndDate = StartDate.plusMonths(1);
        } else
        {
            StartDate = new DateTime(Year, Month, 1,0,0).plusMonths(-1);
            EndDate = StartDate.plusMonths(1);
        }

        if (calculationType == 0) //从期初推算 推算类型0从某日推算
        {
            StartDate = addHours(StartDate.plusDays(monthStart-1),dayHours);
            EndDate = addHours(EndDate.plusDays(monthEnd),dayHours);
        } else//1是从月倒数天数推算
        {
            //逆向
            StartDate = addHours(StartDate.plusDays(sDayNum - 1),dayHours);
            EndDate = addHours(EndDate.plusDays(eDayNum - 1),dayHours);
        }

        DateTimeObject dt = new DateTimeObject();
        dt.setStartTime(StartDate);
        dt.setEndTime(EndDate);
        return dt;

    }
    // Date -> DateTime
    public static DateTime toDateTime(Date date) {
        return new DateTime(date.getTime());
    }

    // DateTime -> Date
    public static Date toDate(DateTime dateTime) {
        return (Date) dateTime.toDate();
    }


    //增加日期-小时，参数为double类型
    public static DateTime addHours(DateTime d,double hour){
        //判断是否是整数
        if (hour == (int)hour){
            return d.plusHours((int)hour);
        }else {
            return d.plusHours((int)hour).plusMinutes((int)(hour-(int)hour)*60);
        }
    }
}

