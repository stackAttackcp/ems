package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsMeterenergymonthdata;

/**
 * 计量表月能耗Service接口
 * 
 * @author chengp
 * @date 2025-07-04
 */
public interface IEmsMeterenergymonthdataService 
{
    /**
     * 查询计量表月能耗
     * 
     * @param id 计量表月能耗主键
     * @return 计量表月能耗
     */
    public EmsMeterenergymonthdata selectEmsMeterenergymonthdataById(Long id);

    /**
     * 查询计量表月能耗列表
     * 
     * @param emsMeterenergymonthdata 计量表月能耗
     * @return 计量表月能耗集合
     */
    public List<EmsMeterenergymonthdata> selectEmsMeterenergymonthdataList(EmsMeterenergymonthdata emsMeterenergymonthdata);

    /**
     * 新增计量表月能耗
     * 
     * @param emsMeterenergymonthdata 计量表月能耗
     * @return 结果
     */
    public int insertEmsMeterenergymonthdata(EmsMeterenergymonthdata emsMeterenergymonthdata);

    /**
     * 修改计量表月能耗
     * 
     * @param emsMeterenergymonthdata 计量表月能耗
     * @return 结果
     */
    public int updateEmsMeterenergymonthdata(EmsMeterenergymonthdata emsMeterenergymonthdata);

    /**
     * 批量删除计量表月能耗
     * 
     * @param ids 需要删除的计量表月能耗主键集合
     * @return 结果
     */
    public int deleteEmsMeterenergymonthdataByIds(Long[] ids);

    /**
     * 删除计量表月能耗信息
     * 
     * @param id 计量表月能耗主键
     * @return 结果
     */
    public int deleteEmsMeterenergymonthdataById(Long id);
}
