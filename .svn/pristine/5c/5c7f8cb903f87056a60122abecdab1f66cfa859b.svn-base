package com.fportal.system.service.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import com.fportal.common.annotation.TagDataScope;
import com.fportal.common.core.domain.TreeSelect;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.DateUtils;
import com.fportal.common.utils.StringUtils;
import com.fportal.common.utils.spring.SpringUtils;
import com.fportal.system.domain.TreeSelectExtend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysTagInfoMapper;
import com.fportal.system.domain.SysTagInfo;
import com.fportal.system.service.ISysTagInfoService;

/**
 * 点位信息Service业务层处理
 *
 * @author zhouyh
 * @date 2025-07-07
 */
@Service
public class SysTagInfoServiceImpl implements ISysTagInfoService {
    @Autowired
    private SysTagInfoMapper sysTagInfoMapper;

    /**
     * 查询点位信息
     *
     * @param id 点位信息主键
     * @return 点位信息
     */
    @Override
    public SysTagInfo selectSysTagInfoById(Long id) {
        return sysTagInfoMapper.selectSysTagInfoById(id);
    }

    /**
     * 查询点位信息列表
     *
     * @param sysTagInfo 点位信息
     * @return 点位信息
     */
    @Override
    public List<SysTagInfo> selectSysTagInfoList(SysTagInfo sysTagInfo) {
        return sysTagInfoMapper.selectSysTagInfoList(sysTagInfo);
    }
    // @DataScope(deptAlias = "d")

    /**
     * 查询点位信息列表[点位实时历史数据权限]
     *
     * @param sysTagInfo 点位信息
     * @return 点位信息集合
     */
    @TagDataScope(tagAlias = "sti")
    @Override
    public List<SysTagInfo> selectSysTagInfoListPermissionTag(SysTagInfo sysTagInfo) {
        return sysTagInfoMapper.selectSysTagInfoListPermission(sysTagInfo);
    }

    /**
     * 查询点位信息列表[点位实时报警权限]
     *
     * @param sysTagInfo 点位信息
     * @return 点位信息集合
     */
    @TagDataScope(tagAlias = "sti", dataType = "1")
    @Override
    public List<SysTagInfo> selectSysTagInfoListPermissionTagAlarm(SysTagInfo sysTagInfo) {
        return sysTagInfoMapper.selectSysTagInfoListPermission(sysTagInfo);
    }

    /**
     * 查询点位信息列表[点位实时报警微信小程序推送权限权限]
     *
     * @param sysTagInfo 点位信息
     * @return 点位信息集合
     */
    @TagDataScope(tagAlias = "sti", dataType = "2")
    @Override
    public List<SysTagInfo> selectSysTagInfoListPermissionTagAlarmWeChat(SysTagInfo sysTagInfo) {
        return sysTagInfoMapper.selectSysTagInfoListPermission(sysTagInfo);
    }


    /*
     * @Author  zhouyh
     * @Description 获取点位树
     * @Date 13:18 2025/7/9
     * @Param [sysTagInfo]
     * @return java.util.List<com.fportal.common.core.domain.TreeSelect>
     **/
    @TagDataScope(tagAlias = "sti")
    @Override
    public List<TreeSelect> selectTagTreeList(SysTagInfo sysTagInfo) {
        //  List<SysTagInfo> tags = SpringUtils.getAopProxy(this).selectSysTagInfoList(sysTagInfo);
        List<SysTagInfo> tags = selectSysTagInfoList(sysTagInfo);
        return buildTagTreeSelect(tags);
    }

    @Override
    public List<TreeSelect> buildTagTreeSelect(List<SysTagInfo> tags) {
        List<SysTagInfo> tagTrees = buildTagTree(tags);
        return tagTrees.stream().map(TreeSelectExtend::new).collect(Collectors.toList());
    }

    @Override
    public List<SysTagInfo> buildTagTree(List<SysTagInfo> tags) {
        List<SysTagInfo> returnList = new ArrayList<SysTagInfo>();
        List<Long> tempList = tags.stream().map(SysTagInfo::getTagId).collect(Collectors.toList());
        for (SysTagInfo tag : tags) {
            // 如果是顶级节点, 遍历该父节点的所有子节点
            if (!tempList.contains(tag.getParentId())) {
                recursionFn(tags, tag);
                returnList.add(tag);
            }
        }
        if (returnList.isEmpty()) {
            returnList = tags;
        }
        return returnList;
    }

    /**
     * 新增点位信息
     *
     * @param sysTagInfo 点位信息
     * @return 结果
     */
    @Override
    public int insertSysTagInfo(SysTagInfo sysTagInfo) {
        sysTagInfo.setCreateTime(DateUtils.getNowDate());
        return sysTagInfoMapper.insertSysTagInfo(sysTagInfo);
    }

    /**
     * 修改点位信息
     *
     * @param sysTagInfo 点位信息
     * @return 结果
     */
    @Override
    public int updateSysTagInfo(SysTagInfo sysTagInfo) {
        sysTagInfo.setUpdateTime(DateUtils.getNowDate());
        return sysTagInfoMapper.updateSysTagInfo(sysTagInfo);
    }

    @Override
    public int updateUseStateByIds(SysTagInfo sysTagInfo) {
        sysTagInfo.setUpdateTime(DateUtils.getNowDate());
        return sysTagInfoMapper.updateUseStateByIds(sysTagInfo);
    }

    /**
     * 批量删除点位信息
     *
     * @param ids 需要删除的点位信息主键
     * @return 结果
     */
    @Override
    public int deleteSysTagInfoByIds(Long[] ids) {
        return sysTagInfoMapper.deleteSysTagInfoByIds(ids);
    }

    /**
     * 删除点位信息信息
     *
     * @param id 点位信息主键
     * @return 结果
     */
    @Override
    public int deleteSysTagInfoById(Long id) {
        return sysTagInfoMapper.deleteSysTagInfoById(id);
    }


    private void recursionFn(List<SysTagInfo> list, SysTagInfo t) {
        // 得到子节点列表
        List<SysTagInfo> childList = getChildList(list, t);
        t.setChildren(childList);
        for (SysTagInfo tChild : childList) {
            if (hasChild(list, tChild)) {
                recursionFn(list, tChild);
            }
        }
    }

    /**
     * 得到子节点列表
     */
    private List<SysTagInfo> getChildList(List<SysTagInfo> list, SysTagInfo t) {
        List<SysTagInfo> tlist = new ArrayList<SysTagInfo>();
        Iterator<SysTagInfo> it = list.iterator();
        while (it.hasNext()) {
            SysTagInfo n = (SysTagInfo) it.next();
            if (StringUtils.isNotNull(n.getParentId()) && n.getParentId().longValue() == t.getTagId().longValue()) {
                tlist.add(n);
            }
        }
        return tlist;
    }

    /**
     * 判断是否有子节点
     */
    private boolean hasChild(List<SysTagInfo> list, SysTagInfo t) {
        return getChildList(list, t).size() > 0;
    }
}
