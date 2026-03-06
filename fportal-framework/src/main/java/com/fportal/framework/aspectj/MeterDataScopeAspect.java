package com.fportal.framework.aspectj;

import com.fportal.common.annotation.MeterDataScope;
import com.fportal.common.constant.UserConstants;
import com.fportal.common.core.domain.BaseEntity;
import com.fportal.common.core.domain.entity.SysRole;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.core.domain.model.LoginUser;
import com.fportal.common.core.text.Convert;
import com.fportal.common.utils.SecurityUtils;
import com.fportal.common.utils.StringUtils;
import com.fportal.framework.security.context.PermissionContextHolder;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * @author zhouyh
 * @date 2025/6/30 11:37
 * @description: 仪表数据权限过滤注解实现
 */
@Aspect
@Component
public class MeterDataScopeAspect {
    /**
     * 全部数据权限
     */
    public static final String DATA_SCOPE_ALL = "1";

    /**
     * 自定数据权限
     */
    public static final String DATA_SCOPE_CUSTOM = "2";

    /**
     * 部门数据权限
     */
    public static final String DATA_SCOPE_DEPT = "3";

    /**
     * 部门及以下数据权限
     */
    public static final String DATA_SCOPE_DEPT_AND_CHILD = "4";

    /**
     * 仅本人数据权限
     */
    public static final String DATA_SCOPE_SELF = "5";
    /**
     * 机构权限过滤关键字
     */
    public static final String DATA_SCOPE = "dataScope";
    //仪表相关权限字段
    /**
     * 仪表权限跟随所属机构权限
     */
    public static final String METER_SCOPE_ORG = "1";
    /**
     * 自定义仪表所属机构权限
     */
    public static final String METER_SCOPE_CUSTOM_ORG = "2";
    /**
     * 自定义仪表权限
     */
    public static final String METER_SCOPE_CUSTOM = "3";
    /**
     * 仪表权限过滤关键字
     */
    public static final String METER_DATA_SCOPE = "meterDataScope";

    @Before("@annotation(controllerMeterDataScope)")
    public void doBefore(JoinPoint point, MeterDataScope controllerMeterDataScope) throws Throwable
    {
        clearMeterDataScope(point,controllerMeterDataScope);
        handleDataScope(point, controllerMeterDataScope);
    }

    protected void handleDataScope(final JoinPoint joinPoint, MeterDataScope controllerMeterDataScope)
    {
        // 获取当前的用户
        LoginUser loginUser = SecurityUtils.getLoginUser();
        if (StringUtils.isNotNull(loginUser))
        {
            SysUser currentUser = loginUser.getUser();
            // 如果是超级管理员，则不过滤数据
            if (StringUtils.isNotNull(currentUser) && !currentUser.isAdmin())
            {
                String permission = StringUtils.defaultIfEmpty(controllerMeterDataScope.permission(), PermissionContextHolder.getContext());
                meterDataScopeFilter(joinPoint, currentUser, controllerMeterDataScope.deptAlias(), controllerMeterDataScope.userAlias(), permission,controllerMeterDataScope.meterAlias(),controllerMeterDataScope.dataType());
            }
        }
    }

    /**
     * 仪表范围过滤【基于组织机构的权限】
     *
     * @param joinPoint 切点
     * @param user 用户
     * @param deptAlias 部门别名
     * @param userAlias 用户别名
     * @param permission 权限字符
     */
    public static void meterDataScopeFilter(JoinPoint joinPoint, SysUser user, String deptAlias, String userAlias, String permission,String meterAlias,String dataType)
    {
        StringBuilder sqlString = new StringBuilder();
        List<String> conditions = new ArrayList<String>();
        List<String> scopeCustomIds = new ArrayList<String>();
        user.getRoles().forEach(role -> {
            if (DATA_SCOPE_CUSTOM.equals(role.getDataScope()) && StringUtils.equals(role.getStatus(), UserConstants.ROLE_NORMAL) && StringUtils.containsAny(role.getPermissions(), Convert.toStrArray(permission)))
            {
                scopeCustomIds.add(Convert.toStr(role.getRoleId()));
            }
        });

        if(dataType.equals("0")){
            for (SysRole role : user.getRoles())
            {
                String dataScope = role.getDataScope();
                String meterDataScope=role.getMeterScope();
                if (conditions.contains(meterDataScope) || StringUtils.equals(role.getStatus(), UserConstants.ROLE_DISABLE))
                {
                    continue;
                }
                if (!StringUtils.containsAny(role.getPermissions(), Convert.toStrArray(permission)))
                {
                    continue;
                }
                if (METER_SCOPE_CUSTOM.equals(meterDataScope))
                {
                    if (scopeCustomIds.size() > 1)
                    {
                        // 多个自定数据权限使用in查询，避免多次拼接。
                        sqlString.append(StringUtils.format(" OR {}.id IN ( SELECT meter_id FROM sys_role_meter WHERE role_id in ({}) ) ", meterAlias, String.join(",", scopeCustomIds)));
                    }
                    else
                    {
                        sqlString.append(StringUtils.format(" OR {}.id IN ( SELECT meter_id FROM sys_role_meter WHERE role_id = {} ) ", meterAlias, role.getRoleId()));
                    }
                }
                else if (METER_SCOPE_CUSTOM_ORG.equals(meterDataScope))
                {
                    if (scopeCustomIds.size() > 1)
                    {
                        // 多个自定数据权限使用in查询，避免多次拼接。
                        sqlString.append(StringUtils.format(" OR {}.orgid IN ( SELECT dept_id FROM sys_meter_role_dept WHERE role_id in ({}) ) ", meterAlias, String.join(",", scopeCustomIds)));
                    }
                    else
                    {
                        sqlString.append(StringUtils.format(" OR {}.orgid IN ( SELECT dept_id FROM sys_meter_role_dept WHERE role_id = {} ) ", meterAlias, role.getRoleId()));
                    }
                    // sqlString.append(StringUtils.format(" OR {}.orgid = {} ", deptAlias, user.getDeptId()));
                }else if (METER_SCOPE_ORG.equals(meterDataScope))
                {
                    //跟随组织结构，仪表权限【需要先判断机构的权限类型】
                    if (DATA_SCOPE_ALL.equals(dataScope))
                    {
                        sqlString = new StringBuilder();
                        conditions.add(dataScope);
                        break;
                    }
                    else if (DATA_SCOPE_CUSTOM.equals(dataScope))
                    {
                        if (scopeCustomIds.size() > 1)
                        {
                            // 多个自定数据权限使用in查询，避免多次拼接。
                            sqlString.append(StringUtils.format(" OR {}.orgid IN ( SELECT dept_id FROM sys_role_dept WHERE role_id in ({}) ) ", meterAlias, String.join(",", scopeCustomIds)));
                        }
                        else
                        {
                            sqlString.append(StringUtils.format(" OR {}.orgid IN ( SELECT dept_id FROM sys_role_dept WHERE role_id = {} ) ", meterAlias, role.getRoleId()));
                        }
                    }
                    else if (DATA_SCOPE_DEPT.equals(dataScope))
                    {
                        sqlString.append(StringUtils.format(" OR {}.orgid = {} ", meterAlias, user.getDeptId()));
                    }
                    else if (DATA_SCOPE_DEPT_AND_CHILD.equals(dataScope))
                    {
                        sqlString.append(StringUtils.format(" OR {}.orgid IN ( SELECT dept_id FROM sys_dept WHERE dept_id = {} or find_in_set( {} , ancestors ) )", meterAlias, user.getDeptId(), user.getDeptId()));
                    }
                    else if (DATA_SCOPE_SELF.equals(dataScope))
                    {
                        if (StringUtils.isNotBlank(userAlias))
                        {
                            sqlString.append(StringUtils.format(" OR {}.orgid IN ( SELECT dept_id FROM sys_dept WHERE {}.user_id = {} )", meterAlias,userAlias, user.getUserId()));
                        }
                        else
                        {
                            // 数据权限为仅本人且没有userAlias别名不查询任何数据
                            sqlString.append(StringUtils.format(" OR {}.orgid = 0 ", meterAlias));
                        }
                    }
                }

                conditions.add(meterDataScope);
            }

            // 角色都不包含传递过来的权限字符，这个时候sqlString也会为空，所以要限制一下,不查询任何数据
            if (StringUtils.isEmpty(conditions))
            {
                sqlString.append(StringUtils.format(" OR {}.id = 0 ", meterAlias));
            }

            if (StringUtils.isNotBlank(sqlString.toString()))
            {
                Object params = joinPoint.getArgs()[0];
                if (StringUtils.isNotNull(params) && params instanceof BaseEntity)
                {
                    BaseEntity baseEntity = (BaseEntity) params;
                    baseEntity.getParams().put(METER_DATA_SCOPE, " AND (" + sqlString.substring(4) + ")");
                }
            }
        }else {
            //仪表反向关联的机构权限
            for (SysRole role : user.getRoles())
            {
                String dataScope = role.getDataScope();
                String meterDataScope=role.getMeterScope();
                if (conditions.contains(meterDataScope) || StringUtils.equals(role.getStatus(), UserConstants.ROLE_DISABLE))
                {
                    continue;
                }
                if (!StringUtils.containsAny(role.getPermissions(), Convert.toStrArray(permission)))
                {
                    continue;
                }
                if (METER_SCOPE_CUSTOM.equals(meterDataScope))
                {
                    //自定义仪表反向关联机构表
                    if (scopeCustomIds.size() > 1)
                    {
                        // 多个自定数据权限使用in查询，避免多次拼接。
                        sqlString.append(StringUtils.format(" OR {}.dept_id in(SELECT orgid from ems_meters where id IN ( SELECT meter_id FROM sys_role_meter WHERE role_id in ({}) )) ", deptAlias, String.join(",", scopeCustomIds)));
                    }
                    else
                    {
                        sqlString.append(StringUtils.format(" OR {}.dept_id in(SELECT orgid from ems_meters where id IN ( SELECT meter_id FROM sys_role_meter WHERE role_id = {} )) ", deptAlias, role.getRoleId()));
                    }
                }
                else if (METER_SCOPE_CUSTOM_ORG.equals(meterDataScope))
                {
                    if (scopeCustomIds.size() > 1)
                    {
                        // 多个自定数据权限使用in查询，避免多次拼接。
                        sqlString.append(StringUtils.format(" OR {}.dept_id IN ( SELECT dept_id FROM sys_meter_role_dept WHERE role_id in ({}) ) ", deptAlias, String.join(",", scopeCustomIds)));
                    }
                    else
                    {
                        sqlString.append(StringUtils.format(" OR {}.dept_id IN ( SELECT dept_id FROM sys_meter_role_dept WHERE role_id = {} ) ", deptAlias, role.getRoleId()));
                    }
                }else if (METER_SCOPE_ORG.equals(meterDataScope))
                {
                    //跟随组织结构
                    if (DATA_SCOPE_ALL.equals(dataScope))
                    {
                        sqlString = new StringBuilder();
                        conditions.add(dataScope);
                        break;
                    }
                    else if (DATA_SCOPE_CUSTOM.equals(dataScope))
                    {
                        if (scopeCustomIds.size() > 1)
                        {
                            // 多个自定数据权限使用in查询，避免多次拼接。
                            sqlString.append(StringUtils.format(" OR {}.dept_id IN ( SELECT dept_id FROM sys_role_dept WHERE role_id in ({}) ) ", deptAlias, String.join(",", scopeCustomIds)));
                        }
                        else
                        {
                            sqlString.append(StringUtils.format(" OR {}.dept_id IN ( SELECT dept_id FROM sys_role_dept WHERE role_id = {} ) ", deptAlias, role.getRoleId()));
                        }
                    }
                    else if (DATA_SCOPE_DEPT.equals(dataScope))
                    {
                        sqlString.append(StringUtils.format(" OR {}.dept_id = {} ", deptAlias, user.getDeptId()));
                    }
                    else if (DATA_SCOPE_DEPT_AND_CHILD.equals(dataScope))
                    {
                        sqlString.append(StringUtils.format(" OR {}.dept_id IN ( SELECT dept_id FROM sys_dept WHERE dept_id = {} or find_in_set( {} , ancestors ) )", deptAlias, user.getDeptId(), user.getDeptId()));
                    }
                    else if (DATA_SCOPE_SELF.equals(dataScope))
                    {
                        if (StringUtils.isNotBlank(userAlias))
                        {
                            sqlString.append(StringUtils.format(" OR {}.dept_id IN ( SELECT dept_id FROM sys_dept WHERE {}.user_id = {} )", deptAlias,userAlias, user.getUserId()));
                        }
                        else
                        {
                            // 数据权限为仅本人且没有userAlias别名不查询任何数据
                            sqlString.append(StringUtils.format(" OR {}.dept_id = 0 ", deptAlias));
                        }
                    }
                }

                conditions.add(dataScope);
            }

            // 角色都不包含传递过来的权限字符，这个时候sqlString也会为空，所以要限制一下,不查询任何数据
            if (StringUtils.isEmpty(conditions))
            {
                sqlString.append(StringUtils.format(" OR {}.dept_id = 0 ", deptAlias));
            }

            if (StringUtils.isNotBlank(sqlString.toString()))
            {
                Object params = joinPoint.getArgs()[0];
                if (StringUtils.isNotNull(params) && params instanceof BaseEntity)
                {
                    BaseEntity baseEntity = (BaseEntity) params;
                    baseEntity.getParams().put(DATA_SCOPE, " AND (" + sqlString.substring(4) + ")");
                }
            }

        }
    }

    /**
     * 拼接权限sql前先清空params.dataScope参数防止注入
     */
    private void clearMeterDataScope(final JoinPoint joinPoint,MeterDataScope controllerMeterDataScope)
    {
        Object params = joinPoint.getArgs()[0];
        if (StringUtils.isNotNull(params) && params instanceof BaseEntity)
        {
            BaseEntity baseEntity = (BaseEntity) params;
            if(controllerMeterDataScope.dataType().equals("0")){
                baseEntity.getParams().put(METER_DATA_SCOPE, "");
            }else {
                baseEntity.getParams().put(DATA_SCOPE, "");
            }
        }
    }

}
