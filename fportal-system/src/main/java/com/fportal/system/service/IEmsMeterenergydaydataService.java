package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsMeterenergydaydata;

/**
 * 计量表日能耗Service接口
 * 
 * @author chengp
 * @date 2025-06-24
 */
public interface IEmsMeterenergydaydataService 
{
    /**
     * 查询计量表日能耗
     * 
     * @param id 计量表日能耗主键
     * @return 计量表日能耗
     */
    public EmsMeterenergydaydata selectEmsMeterenergydaydataById(Long id);

    /**
     * 查询计量表日能耗列表
     * 
     * @param emsMeterenergydaydata 计量表日能耗
     * @return 计量表日能耗集合
     */
    public List<EmsMeterenergydaydata> selectEmsMeterenergydaydataList(EmsMeterenergydaydata emsMeterenergydaydata);

    /**
     * 新增计量表日能耗
     * 
     * @param emsMeterenergydaydata 计量表日能耗
     * @return 结果
     */
    public int insertEmsMeterenergydaydata(EmsMeterenergydaydata emsMeterenergydaydata);

    /**
     * 修改计量表日能耗
     * 
     * @param emsMeterenergydaydata 计量表日能耗
     * @return 结果
     */
    public int updateEmsMeterenergydaydata(EmsMeterenergydaydata emsMeterenergydaydata);

    /**
     * 批量删除计量表日能耗
     * 
     * @param ids 需要删除的计量表日能耗主键集合
     * @return 结果
     */
    public int deleteEmsMeterenergydaydataByIds(Long[] ids);

    /**
     * 删除计量表日能耗信息
     * 
     * @param id 计量表日能耗主键
     * @return 结果
     */
    public int deleteEmsMeterenergydaydataById(Long id);
}
