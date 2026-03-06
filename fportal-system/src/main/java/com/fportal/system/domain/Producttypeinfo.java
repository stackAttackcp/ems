package com.fportal.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fportal.common.annotation.Excel;
import com.fportal.common.core.domain.BaseEntity;

/**
 * 产品管理(测试)对象 producttypeinfo
 * 
 * @author chengp
 * @date 2025-06-24
 */
public class Producttypeinfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 产品ID */
    private Long producttypeid;

    /** 产品类型 */
    @Excel(name = "产品类型")
    private String producttype;

//    /** 名称 */
//    @Excel(name = "名称")
//    private String localname;

    /** 编码 */
    @Excel(name = "编码")
    private String code;

    /** 班次编码 */
//    @Excel(name = "班次编码")
//    private String classcode;
//
//    /** 父级分类编号 */
//    @Excel(name = "父级分类编号")
//    private Long parentid;

    /** 型号 */
    @Excel(name = "型号")
    private String model;

    /** 规格 */
    @Excel(name = "规格")
    private String specifiction;

    /** 价格 */
    @Excel(name = "价格")
    private Long price;

    /** 计量单位编号 */
    @Excel(name = "计量单位编号")
    private Long unitid;
    @Excel(name = "单位名称")
    private String unittype;
    /** 原材料 */
    @Excel(name = "原材料")
    private String material;
    @Excel(name = "类型_型号_规格")
    private String productTypeModelSpec;

    /** 备份标记 */
//    @Excel(name = "备份标记")
//    private Integer backuptag;

    public String getUnittype() {
        return unittype;
    }

    public void setUnittype(String unittype) {
        this.unittype = unittype;
    }

    public void setProducttypeid(Long producttypeid)
    {
        this.producttypeid = producttypeid;
    }

    public Long getProducttypeid() 
    {
        return producttypeid;
    }

    public void setModel(String model) 
    {
        this.model = model;
    }

    public String getModel() 
    {
        return model;
    }
    public void setSpecifiction(String specifiction) 
    {
        this.specifiction = specifiction;
    }

    public String getSpecifiction() 
    {
        return specifiction;
    }
    public void setPrice(Long price) 
    {
        this.price = price;
    }

    public Long getPrice() 
    {
        return price;
    }
    public void setUnitID(Long unitid) 
    {
        this.unitid = unitid;
    }

    public Long getUnitID() 
    {
        return unitid;
    }
    public void setMaterial(String material) 
    {
        this.material = material;
    }

    public String getMaterial() 
    {
        return material;
    }

    public String getProducttype() {
        return producttype;
    }

    public void setProducttype(String producttype) {
        this.producttype = producttype;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }


    public Long getUnitid() {
        return unitid;
    }

    public void setUnitid(Long unitid) {
        this.unitid = unitid;
    }



    public String getProductTypeModelSpec() {
        return productTypeModelSpec;
    }

    public void setProductTypeModelSpec(String productTypeModelSpec) {
        this.productTypeModelSpec = productTypeModelSpec;
    }
}
