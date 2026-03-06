package com.fportal.system.service;

import java.util.List;

import com.fportal.system.domain.EmsMeters;

/**
 * 计量仪表Service接口
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
public interface IEmsMetersService 
{
    /**
     * 查询计量仪表
     * 
     * @param id 计量仪表主键
     * @return 计量仪表
     */
    public EmsMeters selectEmsMetersById(Long id);

    public  List<EmsMeters> selectEmsMetersByOrgId(Long orgid);
    /**
     * 查询计量仪表列表
     * 
     * @param emsMeters 计量仪表
     * @return 计量仪表集合
     */
    public List<EmsMeters> selectEmsMetersList(EmsMeters emsMeters);

    /**
     * 新增计量仪表
     * 
     * @param emsMeters 计量仪表
     * @return 结果
     */
    public int insertEmsMeters(EmsMeters emsMeters);

    /**
     * 修改计量仪表
     * 
     * @param emsMeters 计量仪表
     * @return 结果
     */
    public int updateEmsMeters(EmsMeters emsMeters);

    /**
     * 批量删除计量仪表
     * 
     * @param ids 需要删除的计量仪表主键集合
     * @return 结果
     */
    public int deleteEmsMetersByIds(Long[] ids);

    /**
     * 删除计量仪表信息
     * 
     * @param id 计量仪表主键
     * @return 结果
     */
    public int deleteEmsMetersById(Long id);

    List<EmsMeters> selectEmsMetersByOrgIds(Long[] orgids);
}
