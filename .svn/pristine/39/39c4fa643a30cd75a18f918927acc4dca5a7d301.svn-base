package com.fportal.common.annotation;

import java.lang.annotation.*;

/**
 * @author zhouyh
 * @date 2025/8/1 10:11
 * @description: 点位权限注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public  @interface TagDataScope {
    /**
     * 点位表的别名
     */
    public String tagAlias() default "";

    /**
     * 点位权限组的别名
     */
    public String groupAlias() default "";
    /**
     * 组点位的别名
     */
    public String groupTagAlias() default "";
    /**
     * 组用户的别名
     */
    public String groupUserAlias() default "";

    /**
     * 数据类型0代表点位权限（实时、历史数据）1实时报警2报警消息的小程序推送
     */
    public String dataType() default "0";
}
