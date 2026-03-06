package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsDatatoscada;

/**
 * SCADA数据转储配置Service接口
 * 
 * @author chengp
 * @date 2025-08-20
 */
public interface IEmsDatatoscadaService 
{
    /**
     * 查询SCADA数据转储配置
     * 
     * @param id SCADA数据转储配置主键
     * @return SCADA数据转储配置
     */
    public EmsDatatoscada selectEmsDatatoscadaById(Long id);

    /**
     * 查询SCADA数据转储配置列表
     * 
     * @param emsDatatoscada SCADA数据转储配置
     * @return SCADA数据转储配置集合
     */
    public List<EmsDatatoscada> selectEmsDatatoscadaList(EmsDatatoscada emsDatatoscada);

    /**
     * 新增SCADA数据转储配置
     * 
     * @param emsDatatoscada SCADA数据转储配置
     * @return 结果
     */
    public int insertEmsDatatoscada(EmsDatatoscada emsDatatoscada);

    /**
     * 修改SCADA数据转储配置
     * 
     * @param emsDatatoscada SCADA数据转储配置
     * @return 结果
     */
    public int updateEmsDatatoscada(EmsDatatoscada emsDatatoscada);

    /**
     * 批量删除SCADA数据转储配置
     * 
     * @param ids 需要删除的SCADA数据转储配置主键集合
     * @return 结果
     */
    public int deleteEmsDatatoscadaByIds(Long[] ids);

    /**
     * 删除SCADA数据转储配置信息
     * 
     * @param id SCADA数据转储配置主键
     * @return 结果
     */
    public int deleteEmsDatatoscadaById(Long id);

    int getIdByTagId(Long id);
}
