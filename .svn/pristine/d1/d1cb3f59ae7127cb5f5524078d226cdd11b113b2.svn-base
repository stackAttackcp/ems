package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.SysTagInfo;

/**
 * 点位信息Mapper接口
 * 
 * @author zhouyh
 * @date 2025-07-07
 */
public interface SysTagInfoMapper 
{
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
    /*
     * @Author  zhouyh
     * @Description 带权限
     * @Date 12:15 2025/8/1
     * @Param [sysTagInfo]
     * @return java.util.List<com.fportal.system.domain.SysTagInfo>
     **/
    public List<SysTagInfo> selectSysTagInfoListPermission(SysTagInfo sysTagInfo);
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
     * 删除点位信息
     * 
     * @param id 点位信息主键
     * @return 结果
     */
    public int deleteSysTagInfoById(Long id);

    /**
     *
     * @param ids
     * @return
     */
    public int deleteSysTagInfoByIds(Long[] ids);

    public int updateUseStateByIds(SysTagInfo sysTagInfo);
}
