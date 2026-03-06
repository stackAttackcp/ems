package com.fportal.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsDatatoscadaMapper;
import com.fportal.system.domain.EmsDatatoscada;
import com.fportal.system.service.IEmsDatatoscadaService;

/**
 * SCADA数据转储配置Service业务层处理
 * 
 * @author chengp
 * @date 2025-08-20
 */
@Service
public class EmsDatatoscadaServiceImpl implements IEmsDatatoscadaService 
{
    @Autowired
    private EmsDatatoscadaMapper emsDatatoscadaMapper;

    /**
     * 查询SCADA数据转储配置
     * 
     * @param id SCADA数据转储配置主键
     * @return SCADA数据转储配置
     */
    @Override
    public EmsDatatoscada selectEmsDatatoscadaById(Long id)
    {
        return emsDatatoscadaMapper.selectEmsDatatoscadaById(id);
    }

    /**
     * 查询SCADA数据转储配置列表
     * 
     * @param emsDatatoscada SCADA数据转储配置
     * @return SCADA数据转储配置
     */
    @Override
    public List<EmsDatatoscada> selectEmsDatatoscadaList(EmsDatatoscada emsDatatoscada)
    {
        return emsDatatoscadaMapper.selectEmsDatatoscadaList(emsDatatoscada);
    }

    /**
     * 新增SCADA数据转储配置
     * 
     * @param emsDatatoscada SCADA数据转储配置
     * @return 结果
     */
    @Override
    public int insertEmsDatatoscada(EmsDatatoscada emsDatatoscada)
    {
        return emsDatatoscadaMapper.insertEmsDatatoscada(emsDatatoscada);
    }

    /**
     * 修改SCADA数据转储配置
     * 
     * @param emsDatatoscada SCADA数据转储配置
     * @return 结果
     */
    @Override
    public int updateEmsDatatoscada(EmsDatatoscada emsDatatoscada)
    {
        return emsDatatoscadaMapper.updateEmsDatatoscada(emsDatatoscada);
    }

    /**
     * 批量删除SCADA数据转储配置
     * 
     * @param ids 需要删除的SCADA数据转储配置主键
     * @return 结果
     */
    @Override
    public int deleteEmsDatatoscadaByIds(Long[] ids)
    {
        return emsDatatoscadaMapper.deleteEmsDatatoscadaByIds(ids);
    }

    /**
     * 删除SCADA数据转储配置信息
     * 
     * @param id SCADA数据转储配置主键
     * @return 结果
     */
    @Override
    public int deleteEmsDatatoscadaById(Long id)
    {
        return emsDatatoscadaMapper.deleteEmsDatatoscadaById(id);
    }

    @Override
    public int getIdByTagId(Long id) {
        return emsDatatoscadaMapper.getIdByTagId(id);
    }
}
