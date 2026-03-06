package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsDeptproducttypesMapper;
import com.fportal.system.domain.EmsDeptproducttypes;
import com.fportal.system.service.IEmsDeptproducttypesService;

/**
 * 机构产品类型Service业务层处理
 * 
 * @author wanjc
 * @date 2025-06-26
 */
@Service
public class EmsDeptproducttypesServiceImpl implements IEmsDeptproducttypesService 
{
    @Autowired
    private EmsDeptproducttypesMapper emsDeptproducttypesMapper;

    /**
     * 查询机构产品类型
     * 
     * @param id 机构产品类型主键
     * @return 机构产品类型
     */
    @Override
    public EmsDeptproducttypes selectEmsDeptproducttypesById(Long id)
    {
        return emsDeptproducttypesMapper.selectEmsDeptproducttypesById(id);
    }

    /**
     * 查询机构产品类型列表
     * 
     * @param emsDeptproducttypes 机构产品类型
     * @return 机构产品类型
     */
    @Override
    public List<EmsDeptproducttypes> selectEmsDeptproducttypesList(EmsDeptproducttypes emsDeptproducttypes)
    {
        return emsDeptproducttypesMapper.selectEmsDeptproducttypesList(emsDeptproducttypes);
    }

    /**
     * 新增机构产品类型
     * 
     * @param emsDeptproducttypes 机构产品类型
     * @return 结果
     */
    @Override
    public int insertEmsDeptproducttypes(EmsDeptproducttypes emsDeptproducttypes)
    {
        emsDeptproducttypes.setCreateTime(DateUtils.getNowDate());
        return emsDeptproducttypesMapper.insertEmsDeptproducttypes(emsDeptproducttypes);
    }

    /**
     * 修改机构产品类型
     * 
     * @param emsDeptproducttypes 机构产品类型
     * @return 结果
     */
    @Override
    public int updateEmsDeptproducttypes(EmsDeptproducttypes emsDeptproducttypes)
    {
        emsDeptproducttypes.setUpdateTime(DateUtils.getNowDate());
        return emsDeptproducttypesMapper.updateEmsDeptproducttypes(emsDeptproducttypes);
    }

    /**
     * 批量删除机构产品类型
     * 
     * @param ids 需要删除的机构产品类型主键
     * @return 结果
     */
    @Override
    public int deleteEmsDeptproducttypesByIds(Long[] ids)
    {
        return emsDeptproducttypesMapper.deleteEmsDeptproducttypesByIds(ids);
    }

    /**
     * 删除机构产品类型信息
     * 
     * @param id 机构产品类型主键
     * @return 结果
     */
    @Override
    public int deleteEmsDeptproducttypesById(Long id)
    {
        return emsDeptproducttypesMapper.deleteEmsDeptproducttypesById(id);
    }
}
