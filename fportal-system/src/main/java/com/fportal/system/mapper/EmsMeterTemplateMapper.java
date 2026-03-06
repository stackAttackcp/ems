package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsMeterTemplate;

/**
 * 计量模板管理Mapper接口
 * 
 * @author zhouyh
 * @date 2025-07-07
 */
public interface EmsMeterTemplateMapper 
{
    /**
     * 查询计量模板管理
     * 
     * @param id 计量模板管理主键
     * @return 计量模板管理
     */
    public EmsMeterTemplate selectEmsMeterTemplateById(Long id);

    /**
     * 查询计量模板管理列表
     * 
     * @param emsMeterTemplate 计量模板管理
     * @return 计量模板管理集合
     */
    public List<EmsMeterTemplate> selectEmsMeterTemplateList(EmsMeterTemplate emsMeterTemplate);

    /**
     * 新增计量模板管理
     * 
     * @param emsMeterTemplate 计量模板管理
     * @return 结果
     */
    public int insertEmsMeterTemplate(EmsMeterTemplate emsMeterTemplate);

    /**
     * 修改计量模板管理
     * 
     * @param emsMeterTemplate 计量模板管理
     * @return 结果
     */
    public int updateEmsMeterTemplate(EmsMeterTemplate emsMeterTemplate);

    /**
     * 删除计量模板管理
     * 
     * @param id 计量模板管理主键
     * @return 结果
     */
    public int deleteEmsMeterTemplateById(Long id);

    /**
     * 批量删除计量模板管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsMeterTemplateByIds(Long[] ids);
}
