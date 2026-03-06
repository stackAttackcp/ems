package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.TdvFileMapper;
import com.fportal.system.domain.TdvFile;
import com.fportal.system.service.ITdvFileService;

/**
 * tdv文件Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-03-12
 */
@Service
public class TdvFileServiceImpl implements ITdvFileService 
{
    @Autowired
    private TdvFileMapper tdvFileMapper;

    /**
     * 查询tdv文件
     * 
     * @param tdvFileId tdv文件主键
     * @return tdv文件
     */
    @Override
    public TdvFile selectTdvFileByTdvFileId(Long tdvFileId)
    {
        return tdvFileMapper.selectTdvFileByTdvFileId(tdvFileId);
    }

    /**
     * 查询tdv文件列表
     * 
     * @param tdvFile tdv文件
     * @return tdv文件
     */
    @Override
    public List<TdvFile> selectTdvFileList(TdvFile tdvFile)
    {
        return tdvFileMapper.selectTdvFileList(tdvFile);
    }

    /**
     * 新增tdv文件
     * 
     * @param tdvFile tdv文件
     * @return 结果
     */
    @Override
    public int insertTdvFile(TdvFile tdvFile)
    {
        tdvFile.setCreateTime(DateUtils.getNowDate());
        return tdvFileMapper.insertTdvFile(tdvFile);
    }

    /**
     * 修改tdv文件
     * 
     * @param tdvFile tdv文件
     * @return 结果
     */
    @Override
    public int updateTdvFile(TdvFile tdvFile)
    {
        tdvFile.setUpdateTime(DateUtils.getNowDate());
        return tdvFileMapper.updateTdvFile(tdvFile);
    }

    /**
     * 批量删除tdv文件
     * 
     * @param tdvFileIds 需要删除的tdv文件主键
     * @return 结果
     */
    @Override
    public int deleteTdvFileByTdvFileIds(Long[] tdvFileIds)
    {
        return tdvFileMapper.deleteTdvFileByTdvFileIds(tdvFileIds);
    }

    /**
     * 删除tdv文件信息
     * 
     * @param tdvFileId tdv文件主键
     * @return 结果
     */
    @Override
    public int deleteTdvFileByTdvFileId(Long tdvFileId)
    {
        return tdvFileMapper.deleteTdvFileByTdvFileId(tdvFileId);
    }
}
