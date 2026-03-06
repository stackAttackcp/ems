package com.fportal.system.service;

import java.util.List;

import com.fportal.common.core.domain.TreeSelect;
import com.fportal.system.domain.SysTagInfo;

/**
 * 点位信息Service接口
 *
 * @author zhouyh
 * @date 2025-07-07
 */
public interface ISysTagInfoService {
    /**
     * 查询点位信息
     *
     * @param id 点位信息主键
     * @return 点位信息
     */
    public SysTagInfo selectSysTagInfoById(Long id);

    /**
     * 查询点位信息列表
     *
     * @param sysTagInfo 点位信息
     * @return 点位信息集合
     */
    public List<SysTagInfo> selectSysTagInfoList(SysTagInfo sysTagInfo);

    /**
     * 查询点位信息列表[点位实时历史数据权限]
     *
     * @param sysTagInfo 点位信息
     * @return 点位信息集合
     */
    public List<SysTagInfo> selectSysTagInfoListPermissionTag(SysTagInfo sysTagInfo);

    /**
     * 查询点位信息列表[点位实时报警权限]
     *
     * @param sysTagInfo 点位信息
     * @return 点位信息集合
     */
    public List<SysTagInfo> selectSysTagInfoListPermissionTagAlarm(SysTagInfo sysTagInfo);

    /**
     * 查询点位信息列表[点位实时报警微信小程序推送权限权限]
     *
     * @param sysTagInfo 点位信息
     * @return 点位信息集合
     */
    public List<SysTagInfo> selectSysTagInfoListPermissionTagAlarmWeChat(SysTagInfo sysTagInfo);

    /*
     * @Author  zhouyh
     * @Description 获取点位树
     * @Date 13:18 2025/7/9
     * @Param [sysTagInfo]
     * @return java.util.List<com.fportal.common.core.domain.TreeSelect>
     **/
    public List<TreeSelect> selectTagTreeList(SysTagInfo sysTagInfo);

    /*
     * @Author  zhouyh
     * @Description 构建点位树
     * @Date 13:21 2025/7/9
     * @Param [tags]
     * @return java.util.List<com.fportal.common.core.domain.TreeSelect>
     **/
    public List<TreeSelect> buildTagTreeSelect(List<SysTagInfo> tags);

    /*
     * @Author  zhouyh
     * @Description 构建树
     * @Date 13:27 2025/7/9
     * @Param [tags]
     * @return java.util.List<com.fportal.system.domain.SysTagInfo>
     **/
    public List<SysTagInfo> buildTagTree(List<SysTagInfo> tags);

    /**
     * 新增点位信息
     *
     * @param sysTagInfo 点位信息
     * @return 结果
     */
    public int insertSysTagInfo(SysTagInfo sysTagInfo);

    /**
     * 修改点位信息
     *
     * @param sysTagInfo 点位信息
     * @return 结果
     */
    public int updateSysTagInfo(SysTagInfo sysTagInfo);

    /**
     * 批量删除点位信息
     *
     * @param ids 需要删除的点位信息主键集合
     * @return 结果
     */
    public int deleteSysTagInfoByIds(Long[] ids);

    /**
     * 删除点位信息信息
     *
     * @param id 点位信息主键
     * @return 结果
     */
    public int deleteSysTagInfoById(Long id);

    public int updateUseStateByIds(SysTagInfo sysTagInfo);
}
