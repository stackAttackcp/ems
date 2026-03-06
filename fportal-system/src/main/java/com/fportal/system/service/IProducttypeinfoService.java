package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.Producttypeinfo;

/**
 * 产品管理(测试)Service接口
 * 
 * @author chengp
 * @date 2025-06-24
 */
public interface IProducttypeinfoService 
{
    /**
     * 查询产品管理(测试)
     * 
     * @param producttypeid 产品管理(测试)主键
     * @return 产品管理(测试)
     */
    public Producttypeinfo selectProducttypeinfoByProducttypeid(Long producttypeid);

    /**
     * 查询产品管理(测试)列表
     * 
     * @param producttypeinfo 产品管理(测试)
     * @return 产品管理(测试)集合
     */
    public List<Producttypeinfo> selectProducttypeinfoList(Producttypeinfo producttypeinfo);

    /**
     * 新增产品管理(测试)
     * 
     * @param producttypeinfo 产品管理(测试)
     * @return 结果
     */
    public int insertProducttypeinfo(Producttypeinfo producttypeinfo);

    /**
     * 修改产品管理(测试)
     * 
     * @param producttypeinfo 产品管理(测试)
     * @return 结果
     */
    public int updateProducttypeinfo(Producttypeinfo producttypeinfo);

    /**
     * 批量删除产品管理(测试)
     * 
     * @param producttypeids 需要删除的产品管理(测试)主键集合
     * @return 结果
     */
    public int deleteProducttypeinfoByProducttypeids(Long[] producttypeids);

    /**
     * 删除产品管理(测试)信息
     * 
     * @param producttypeid 产品管理(测试)主键
     * @return 结果
     */
    public int deleteProducttypeinfoByProducttypeid(Long producttypeid);
}
