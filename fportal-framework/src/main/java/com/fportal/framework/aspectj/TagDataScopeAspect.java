package com.fportal.framework.aspectj;

import com.fportal.common.annotation.TagDataScope;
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
 * @date 2025/8/1 10:17
 * @description: 点位数据权限过滤注解实现
 */
@Aspect
@Component
public class TagDataScopeAspect {
    /**
     * 实时报警权限
     */
    public static final String  VIEW_REAL_ALARM= "1";

    /**
     * 微信小程序推送实时报警消息
     */
    public static final String WXAPP_REAL_ALARM= "2";


    /**
     * 点位数据权限过滤关键字
     */
    public static final String TAG_DATA_SCOPE = "tagDataScope";

    @Before("@annotation(controllerDataScope)")
    public void doBefore(JoinPoint point, TagDataScope controllerDataScope) throws Throwable
    {
        clearTagDataScope(point);
        handleTagDataScope(point, controllerDataScope);
    }

    protected void handleTagDataScope(final JoinPoint joinPoint, TagDataScope controllerDataScope)
    {
        // 获取当前的用户
        LoginUser loginUser = SecurityUtils.getLoginUser();
        if (StringUtils.isNotNull(loginUser))
        {
            SysUser currentUser = loginUser.getUser();
            tagDataScopeFilter(joinPoint, currentUser, controllerDataScope.tagAlias(),controllerDataScope.groupAlias(),controllerDataScope.groupTagAlias(),controllerDataScope.groupUserAlias(),controllerDataScope.dataType());
//            String permission = StringUtils.defaultIfEmpty(controllerDataScope.permission(), PermissionContextHolder.getContext());
//            // 如果是超级管理员，则不过滤数据
//            if (StringUtils.isNotNull(currentUser) && !currentUser.isAdmin())
//            {
//                String permission = StringUtils.defaultIfEmpty(controllerDataScope.permission(), PermissionContextHolder.getContext());
//                dataScopeFilter(joinPoint, currentUser, controllerDataScope.deptAlias(), controllerDataScope.userAlias(), permission);
//            }
        }
    }



    /*
     * @Author  zhouyh
     * @Description //点位权限的过滤【部分表别名未使用】
     * @Date 11:39 2025/8/1
     * @Param [joinPoint, user, tagAlias, groupAlias, groupTagAlias, groupUserAlias, dataType]
     * @return void
     **/
    public static void tagDataScopeFilter(JoinPoint joinPoint, SysUser user, String tagAlias, String groupAlias, String groupTagAlias,String groupUserAlias,String dataType)
    {
        StringBuilder sqlString = new StringBuilder();
        sqlString.append(StringUtils.format(" AND {}.id IN (select DISTINCT {}.id from ", StringUtils.isNotEmpty(tagAlias)?tagAlias:"sys_tag_info",StringUtils.isNotEmpty(tagAlias)?tagAlias:"sys_tag_info"));
        sqlString.append(StringUtils.format(" (select * from sys_tag_group_user where  user_id={}) sys_tag_group_user  INNER JOIN sys_tag_permission_group on sys_tag_group_user.tag_permission_group_id=sys_tag_permission_group.id",
                user.getUserId()));
        sqlString.append(StringUtils.format(" INNER JOIN sys_tag_group_map on sys_tag_permission_group.id=sys_tag_group_map.tag_permission_group_id and sys_tag_permission_group.group_state=1"));
        sqlString.append(StringUtils.format(" INNER JOIN sys_tag_info {} on sys_tag_group_map.tag_info_id={}.id",StringUtils.isNotEmpty(tagAlias)?tagAlias:"sys_tag_info",StringUtils.isNotEmpty(tagAlias)?tagAlias:"sys_tag_info"));
        if(StringUtils.equals(VIEW_REAL_ALARM,dataType)){
            sqlString.append("  where     sys_tag_permission_group.view_real_alarm=1)");

        }else   if(StringUtils.equals(WXAPP_REAL_ALARM,dataType)){
            sqlString.append("  where     sys_tag_permission_group.wxapp_real_alarm=1)");
        }else {
            //默认为0
            sqlString.append(")");
        }

        //        and id in
//            (select DISTINCT sys_tag_info.id from
//                            (select * from sys_tag_group_user where  user_id=8) sys_tag_group_user INNER JOIN sys_tag_permission_group on sys_tag_group_user.tag_permission_group_id=sys_tag_permission_group.id
//                    INNER JOIN sys_tag_group_map on sys_tag_permission_group.id=sys_tag_group_map.tag_permission_group_id and sys_tag_permission_group.group_state=1
//                    INNER JOIN sys_tag_info on sys_tag_group_map.tag_info_id=sys_tag_info.id
//                    where     sys_tag_permission_group.view_real_alarm=1)


        if (StringUtils.isNotBlank(sqlString.toString()))
        {
            Object params = joinPoint.getArgs()[0];
            if (StringUtils.isNotNull(params) && params instanceof BaseEntity)
            {
                BaseEntity baseEntity = (BaseEntity) params;
                baseEntity.getParams().put(TAG_DATA_SCOPE, sqlString.toString());
            }
        }
    }

    /**
     * 拼接权限sql前先清空params.dataScope参数防止注入
     */
    private void clearTagDataScope(final JoinPoint joinPoint)
    {
        Object params = joinPoint.getArgs()[0];
        if (StringUtils.isNotNull(params) && params instanceof BaseEntity)
        {
            BaseEntity baseEntity = (BaseEntity) params;
            baseEntity.getParams().put(TAG_DATA_SCOPE, "");
        }
    }
}
