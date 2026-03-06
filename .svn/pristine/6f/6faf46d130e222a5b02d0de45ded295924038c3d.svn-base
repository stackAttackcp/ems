package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.SysUploadFileMapper;
import com.fportal.system.domain.SysUploadFile;
import com.fportal.system.service.ISysUploadFileService;

/**
 * 上传文件信息Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-06-05
 */
@Service
public class SysUploadFileServiceImpl implements ISysUploadFileService 
{
    @Autowired
    private SysUploadFileMapper sysUploadFileMapper;

    /**
     * 查询上传文件信息
     * 
     * @param id 上传文件信息主键
     * @return 上传文件信息
     */
    @Override
    public SysUploadFile selectSysUploadFileById(Long id)
    {
        return sysUploadFileMapper.selectSysUploadFileById(id);
    }

    /**
     * 查询上传文件信息列表
     * 
     * @param sysUploadFile 上传文件信息
     * @return 上传文件信息
     */
    @Override
    public List<SysUploadFile> selectSysUploadFileList(SysUploadFile sysUploadFile)
    {
        return sysUploadFileMapper.selectSysUploadFileList(sysUploadFile);
    }

    /**
     * 新增上传文件信息
     * 
     * @param sysUploadFile 上传文件信息
     * @return 结果
     */
    @Override
    public int insertSysUploadFile(SysUploadFile sysUploadFile)
    {
        sysUploadFile.setCreateTime(DateUtils.getNowDate());
        return sysUploadFileMapper.insertSysUploadFile(sysUploadFile);
    }

    /**
     * 修改上传文件信息
     * 
     * @param sysUploadFile 上传文件信息
     * @return 结果
     */
    @Override
    public int updateSysUploadFile(SysUploadFile sysUploadFile)
    {
        sysUploadFile.setUpdateTime(DateUtils.getNowDate());
        return sysUploadFileMapper.updateSysUploadFile(sysUploadFile);
    }
    /**
     * 修改上传文件状态信息 批量
     *
     * @param sysUploadFile 上传文件信息
     * @return 结果
     */
    @Override
    public int updateSysUploadFileStateByIds(SysUploadFile sysUploadFile)
    {
        sysUploadFile.setUpdateTime(DateUtils.getNowDate());
        return sysUploadFileMapper.updateSysUploadFileStateByIds(sysUploadFile);
    }

    /**
     * 批量删除上传文件信息
     * 
     * @param ids 需要删除的上传文件信息主键
     * @return 结果
     */
    @Override
    public int deleteSysUploadFileByIds(Long[] ids)
    {
        return sysUploadFileMapper.deleteSysUploadFileByIds(ids);
    }

    /**
     * 删除上传文件信息信息
     * 
     * @param id 上传文件信息主键
     * @return 结果
     */
    @Override
    public int deleteSysUploadFileById(Long id)
    {
        return sysUploadFileMapper.deleteSysUploadFileById(id);
    }
}
