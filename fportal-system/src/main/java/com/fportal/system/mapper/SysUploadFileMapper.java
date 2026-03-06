package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.SysUploadFile;

/**
 * 上传文件信息Mapper接口
 * 
 * @author zhouyh
 * @date 2025-06-05
 */
public interface SysUploadFileMapper 
{
    /**
     * 查询上传文件信息
     * 
     * @param id 上传文件信息主键
     * @return 上传文件信息
     */
    public SysUploadFile selectSysUploadFileById(Long id);

    /**
     * 查询上传文件信息列表
     * 
     * @param sysUploadFile 上传文件信息
     * @return 上传文件信息集合
     */
    public List<SysUploadFile> selectSysUploadFileList(SysUploadFile sysUploadFile);

    /**
     * 新增上传文件信息
     * 
     * @param sysUploadFile 上传文件信息
     * @return 结果
     */
    public int insertSysUploadFile(SysUploadFile sysUploadFile);

    /**
     * 修改上传文件信息
     * 
     * @param sysUploadFile 上传文件信息
     * @return 结果
     */
    public int updateSysUploadFile(SysUploadFile sysUploadFile);
    /**
     * 修改上传文件状态信息 批量
     *
     * @param sysUploadFile 上传文件状态信息
     * @return 结果
     */
    public int updateSysUploadFileStateByIds(SysUploadFile sysUploadFile);

    /**
     * 删除上传文件信息
     * 
     * @param id 上传文件信息主键
     * @return 结果
     */
    public int deleteSysUploadFileById(Long id);

    /**
     * 批量删除上传文件信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysUploadFileByIds(Long[] ids);
}
