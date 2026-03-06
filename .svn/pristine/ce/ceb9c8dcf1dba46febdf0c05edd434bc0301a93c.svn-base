package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.ProducttypeinfoMapper;
import com.fportal.system.domain.Producttypeinfo;
import com.fportal.system.service.IProducttypeinfoService;

/**
 * 产品管理(测试)Service业务层处理
 * 
 * @author chengp
 * @date 2025-06-24
 */
@Service
public class ProducttypeinfoServiceImpl implements IProducttypeinfoService 
{
    @Autowired
    private ProducttypeinfoMapper producttypeinfoMapper;

    /**
     * 查询产品管理(测试)
     * 
     * @param producttypeid 产品管理(测试)主键
     * @return 产品管理(测试)
     */
    @Override
    public Producttypeinfo selectProducttypeinfoByProducttypeid(Long producttypeid)
    {
        return producttypeinfoMapper.selectProducttypeinfoByProducttypeid(producttypeid);
    }

    /**
     * 查询产品管理(测试)列表
     * 
     * @param producttypeinfo 产品管理(测试)
     * @return 产品管理(测试)
     */
    @Override
    public List<Producttypeinfo> selectProducttypeinfoList(Producttypeinfo producttypeinfo)
    {
        return producttypeinfoMapper.selectProducttypeinfoList(producttypeinfo);
    }

    /**
     * 新增产品管理(测试)
     * 
     * @param producttypeinfo 产品管理(测试)
     * @return 结果
     */
    @Override
    public int insertProducttypeinfo(Producttypeinfo producttypeinfo)
    {
        producttypeinfo.setCreateTime(DateUtils.getNowDate());
        return producttypeinfoMapper.insertProducttypeinfo(producttypeinfo);
    }

    /**
     * 修改产品管理(测试)
     * 
     * @param producttypeinfo 产品管理(测试)
     * @return 结果
     */
    @Override
    public int updateProducttypeinfo(Producttypeinfo producttypeinfo)
    {
        producttypeinfo.setUpdateTime(DateUtils.getNowDate());
        return producttypeinfoMapper.updateProducttypeinfo(producttypeinfo);
    }

    /**
     * 批量删除产品管理(测试)
     * 
     * @param producttypeids 需要删除的产品管理(测试)主键
     * @return 结果
     */
    @Override
    public int deleteProducttypeinfoByProducttypeids(Long[] producttypeids)
    {
        return producttypeinfoMapper.deleteProducttypeinfoByProducttypeids(producttypeids);
    }

    /**
     * 删除产品管理(测试)信息
     * 
     * @param producttypeid 产品管理(测试)主键
     * @return 结果
     */
    @Override
    public int deleteProducttypeinfoByProducttypeid(Long producttypeid)
    {
        return producttypeinfoMapper.deleteProducttypeinfoByProducttypeid(producttypeid);
    }
}
