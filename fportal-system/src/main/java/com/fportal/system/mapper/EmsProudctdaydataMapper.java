package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsProudctdaydata;

/**
 * 节点产品日数据Mapper接口
 * 
 * @author zhouyh
 * @date 2025-06-27
 */
public interface EmsProudctdaydataMapper 
{
    /**
     * 查询节点产品日数据
     * 
     * @param id 节点产品日数据主键
     * @return 节点产品日数据
     */
    public EmsProudctdaydata selectEmsProudctdaydataById(Long id);

    /**
     * 查询节点产品日数据列表
     * 
     * @param emsProudctdaydata 节点产品日数据
     * @return 节点产品日数据集合
     */
    public List<EmsProudctdaydata> selectEmsProudctdaydataList(EmsProudctdaydata emsProudctdaydata);

    /**
     * 新增节点产品日数据
     * 
     * @param emsProudctdaydata 节点产品日数据
     * @return 结果
     */
    public int insertEmsProudctdaydata(EmsProudctdaydata emsProudctdaydata);

    /**
     * 修改节点产品日数据
     * 
     * @param emsProudctdaydata 节点产品日数据
     * @return 结果
     */
    public int updateEmsProudctdaydata(EmsProudctdaydata emsProudctdaydata);

    /**
     * 删除节点产品日数据
     * 
     * @param id 节点产品日数据主键
     * @return 结果
     */
    public int deleteEmsProudctdaydataById(Long id);

    /**
     * 批量删除节点产品日数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsProudctdaydataByIds(Long[] ids);
}
