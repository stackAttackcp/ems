package com.fportal.common.utils.sign;

/**
 * @author zhouyh
 * @date 2025/6/16 11:44
 * @description: 前后台密码加密处理
 */
public class PasswordUtils {
    //根据首字母截取字符串
    public static String trimByFirstNumber(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        // 查找第一个数字
        int firstDigitIndex = -1;
        int firstDigit = -1;
        for (int i = 0; i < input.length(); i++) {
            if (Character.isDigit(input.charAt(i))) {
                firstDigitIndex = i;
                firstDigit = Character.getNumericValue(input.charAt(i));
                break;
            }
        }
        // 如果没有找到数字，返回原字符串
        if (firstDigitIndex == -1) {
            return input;
        }
        // 计算截取起始位置和结束位置
        int start = firstDigit;
        int end = input.length();
        // 确保截取范围有效
        if (end > input.length()) {
            end = input.length();
        }
        return input.substring(start, end);
    }

    //根据尾字母截取字符串
    public static String trimByLastNumber(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        // 查找第一个数字
        int firstDigitIndex = -1;
        int firstDigit = -1;
        for (int i = input.length()-1; i > -1; i--) {
            if (Character.isDigit(input.charAt(i))) {
                firstDigitIndex = i;
                firstDigit = Character.getNumericValue(input.charAt(i));
                break;
            }
        }

        // 如果没有找到数字，返回原字符串
        if (firstDigitIndex == -1) {
            return input;
        }

        // 计算截取起始位置和结束位置
        int start = 0;
        int end = input.length()-firstDigit;

        // 确保截取范围有效
        if (end > input.length()) {
            end = input.length();
        }

        return input.substring(start, end);
    }

    //去掉首尾得到中间字符串
    public static String getMiddleString(String input){
        String res=trimByFirstNumber(input);
        res=trimByLastNumber(res);
        return  res;
    }
}
