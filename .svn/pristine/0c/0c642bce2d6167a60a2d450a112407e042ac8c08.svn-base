package com.fportal.common.annotation;

import java.lang.annotation.*;

/**
 * @author zhouyh
 * @date 2025/6/30 11:35
 * @description: 仪表数据权限过滤注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface MeterDataScope {
    /**
     * 部门表的别名
     */
    public String deptAlias() default "";

    /**
     * 用户表的别名
     */
    public String userAlias() default "";

    /**
     * 权限字符（用于多个角色匹配符合要求的权限）默认根据权限注解@ss获取，多个权限用逗号分隔开来
     */
    public String permission() default "";

    public String meterAlias() default "";
    /**
     * 数据类型0代表仪表数据1代表机构数据
     */
    public String dataType() default "0";
}
