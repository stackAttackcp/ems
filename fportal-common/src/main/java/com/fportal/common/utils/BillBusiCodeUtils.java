package com.fportal.common.utils;

import com.fportal.common.utils.TimeUnits;

import java.util.Date;
import java.util.Random;

/**
 * @author zhouyh
 * @date 2025/5/6 16:00
 * @description: 工单业务编码辅助类
 */
public class BillBusiCodeUtils {
    //获取数据批次号
    public static String getDataNo(){
        String dateNo = TimeUnits.parseDateByFormat(new Date(),"yyyyMMddHHmmssSSS");
        Random random = new Random();
        //数据批次号 日期+4为随机数
        int randomNumber = 1000 + random.nextInt(9000); // 生成1000到9999之间的随机数
        String pno =dateNo+randomNumber;
        return pno;
    }

    //根据业务大类编码和业务小类编码，生成时间相关的流水码
    public static String getBillBusiCode(String busiClassCode,String busiTypeCode){
        return busiClassCode+busiTypeCode+getDataNo();
    }

}
