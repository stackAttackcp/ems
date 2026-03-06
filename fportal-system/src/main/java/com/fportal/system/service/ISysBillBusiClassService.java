package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.SysBillBusiClass;

/**
 * 工单业务大类Service接口
 * 
 * @author zhouyh
 * @date 2025-05-06
 */
public interface ISysBillBusiClassService 
{
    /**
     * 查询工单业务大类
     * 
     * @param id 工单业务大类主键
     * @return 工单业务大类
     */
    public SysBillBusiClass selectSysBillBusiClassById(Long id);

    /**
     * 查询工单业务大类列表
     * 
     * @param sysBillBusiClass 工单业务大类
     * @return 工单业务大类集合
     */
    public List<SysBillBusiClass> selectSysBillBusiClassList(SysBillBusiClass sysBillBusiClass);

    /**
     * 新增工单业务大类
     * 
     * @param sysBillBusiClass 工单业务大类
     * @return 结果
     */
    public int insertSysBillBusiClass(SysBillBusiClass sysBillBusiClass);

    /**
     * 修改工单业务大类
     * 
     * @param sysBillBusiClass 工单业务大类
     * @return 结果
     */
    public int updateSysBillBusiClass(SysBillBusiClass sysBillBusiClass);

    /**
     * 批量删除工单业务大类
     * 
     * @param ids 需要删除的工单业务大类主键集合
     * @return 结果
     */
    public int deleteSysBillBusiClassByIds(Long[] ids);

    /**
     * 删除工单业务大类信息
     * 
     * @param id 工单业务大类主键
     * @return 结果
     */
    public int deleteSysBillBusiClassById(Long id);
}
