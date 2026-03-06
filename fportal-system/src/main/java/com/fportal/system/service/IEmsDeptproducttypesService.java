package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsDeptproducttypes;

/**
 * 机构产品类型Service接口
 * 
 * @author wanjc
 * @date 2025-06-26
 */
public interface IEmsDeptproducttypesService 
{
    /**
     * 查询机构产品类型
     * 
     * @param id 机构产品类型主键
     * @return 机构产品类型
     */
    public EmsDeptproducttypes selectEmsDeptproducttypesById(Long id);

    /**
     * 查询机构产品类型列表
     * 
     * @param emsDeptproducttypes 机构产品类型
     * @return 机构产品类型集合
     */
    public List<EmsDeptproducttypes> selectEmsDeptproducttypesList(EmsDeptproducttypes emsDeptproducttypes);

    /**
     * 新增机构产品类型
     * 
     * @param emsDeptproducttypes 机构产品类型
     * @return 结果
     */
    public int insertEmsDeptproducttypes(EmsDeptproducttypes emsDeptproducttypes);

    /**
     * 修改机构产品类型
     * 
     * @param emsDeptproducttypes 机构产品类型
     * @return 结果
     */
    public int updateEmsDeptproducttypes(EmsDeptproducttypes emsDeptproducttypes);

    /**
     * 批量删除机构产品类型
     * 
     * @param ids 需要删除的机构产品类型主键集合
     * @return 结果
     */
    public int deleteEmsDeptproducttypesByIds(Long[] ids);

    /**
     * 删除机构产品类型信息
     * 
     * @param id 机构产品类型主键
     * @return 结果
     */
    public int deleteEmsDeptproducttypesById(Long id);
}
