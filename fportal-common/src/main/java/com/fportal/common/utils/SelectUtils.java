package com.fportal.common.utils;

import com.fportal.common.utils.reflect.ReflectUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author zhouyh
 * @date 2025/4/29 11:07
 * @description: 下拉辅助类
 */
public  class SelectUtils {

    //将数组转换为value,label下拉数组;Long,String
    public static <T> ArrayList<SelectArrayItem> ConvertSelectArray(List<T> list, String valueField, String labelField){
        ArrayList<SelectArrayItem> l=new ArrayList<>();
        for (T obj:list
             ) {
          String label=ReflectUtils.<String>invokeGetter(obj,labelField);
          Long  value=ReflectUtils.<Long>invokeGetter(obj,valueField);
            SelectArrayItem item=new SelectArrayItem();
            item.setLabel(label);
            item.setValue(value);
            l.add(item);
        }

        return l;
    }

    /*
     * @Author  zhouyh
     * @Description 将数组转换为value,label下拉数组;Long,String,label为字符串拼接 joinFields 多个拼接字段用‘,’,有顺序限制
     * @Date 9:51 2025/7/8
     * @Param [list, valueField, labelField, joinStr, joinFields]
     * @return java.util.ArrayList<com.fportal.common.utils.SelectArrayItem>
     **/
    public static <T> ArrayList<SelectArrayItem> ConvertSelectArrayJoinLabel(List<T> list, String valueField, String labelField,String joinStr,String joinFields){
        ArrayList<SelectArrayItem> l=new ArrayList<>();
        if(joinStr.isEmpty()||joinFields.isEmpty()){
            return l;
        }
        String[] extraFields=joinFields.split(",");
        for (T obj:list) {
            String label=ReflectUtils.<String>invokeGetter(obj,labelField);
            Long  value=ReflectUtils.<Long>invokeGetter(obj,valueField);
            SelectArrayItem item=new SelectArrayItem();
            //处理拼接参数
            for (String f:extraFields){
                try {
                    label=label+joinStr+ReflectUtils.<String>invokeGetter(obj,f);
                }catch (Exception e){
                    label=label+joinStr+ReflectUtils.<Long>invokeGetter(obj,f);

                }
            }

            item.setLabel(label);
            item.setValue(value);
            l.add(item);
        }

        return l;
    }
    /*
     * @Author  zhouyh
     * @Description 将数组转换为value,label下拉数组;Long,String,value为字符串拼接 joinFields 多个拼接字段用‘,’,有顺序限制
     * @Date 10:51 2025/7/8
     * @Param [list, valueField, labelField, joinStr, joinFields]
     * @return java.util.ArrayList<com.fportal.common.utils.SelectArrayItem>
     **/
    public static <T> ArrayList<SelectArrayItemString> ConvertSelectArrayJoinValue(List<T> list, String valueField, String labelField,String joinStr,String joinFields){
        ArrayList<SelectArrayItemString> l=new ArrayList<>();
        if(joinStr.isEmpty()||joinFields.isEmpty()){
            return l;
        }
        String[] extraFields=joinFields.split(",");
        for (T obj:list) {
            String label=ReflectUtils.<String>invokeGetter(obj,labelField);
            String value="";
            try{
                value=ReflectUtils.<String>invokeGetter(obj,valueField);
            }catch (Exception e){
                Long  v=ReflectUtils.<Long>invokeGetter(obj,valueField);
                value=v.toString();
            }

            SelectArrayItemString item=new SelectArrayItemString();
            //处理拼接参数
            for (String f:extraFields){
                try {
                    value=value+joinStr+ReflectUtils.<String>invokeGetter(obj,f);
                }catch (Exception e){
                    value=value+joinStr+ReflectUtils.<Long>invokeGetter(obj,f);

                }
            }

            item.setLabel(label);
            item.setValue(value);
            l.add(item);
        }

        return l;
    }
}
