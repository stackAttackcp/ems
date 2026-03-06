package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsMeterTemplateParam;

/**
 * 计量模板参数Service接口
 * 
 * @author zhouyh
 * @date 2025-07-07
 */
public interface IEmsMeterTemplateParamService 
{
    /**
     * 查询计量模板参数
     * 
     * @param id 计量模板参数主键
     * @return 计量模板参数
     */
    public EmsMeterTemplateParam selectEmsMeterTemplateParamById(Long id);

    /**
     * 查询计量模板参数列表
     * 
     * @param emsMeterTemplateParam 计量模板参数
     * @return 计量模板参数集合
     */
    public List<EmsMeterTemplateParam> selectEmsMeterTemplateParamList(EmsMeterTemplateParam emsMeterTemplateParam);

    /**
     * 新增计量模板参数
     * 
     * @param emsMeterTemplateParam 计量模板参数
     * @return 结果
     */
    public int insertEmsMeterTemplateParam(EmsMeterTemplateParam emsMeterTemplateParam);

    /**
     * 修改计量模板参数
     * 
     * @param emsMeterTemplateParam 计量模板参数
     * @return 结果
     */
    public int updateEmsMeterTemplateParam(EmsMeterTemplateParam emsMeterTemplateParam);

    /**
     * 批量删除计量模板参数
     * 
     * @param ids 需要删除的计量模板参数主键集合
     * @return 结果
     */
    public int deleteEmsMeterTemplateParamByIds(Long[] ids);

    /**
     * 删除计量模板参数信息
     * 
     * @param id 计量模板参数主键
     * @return 结果
     */
    public int deleteEmsMeterTemplateParamById(Long id);
}
