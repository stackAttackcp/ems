package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsMeterTemplateMapper;
import com.fportal.system.domain.EmsMeterTemplate;
import com.fportal.system.service.IEmsMeterTemplateService;

/**
 * 计量模板管理Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-07
 */
@Service
public class EmsMeterTemplateServiceImpl implements IEmsMeterTemplateService 
{
    @Autowired
    private EmsMeterTemplateMapper emsMeterTemplateMapper;

    /**
     * 查询计量模板管理
     * 
     * @param id 计量模板管理主键
     * @return 计量模板管理
     */
    @Override
    public EmsMeterTemplate selectEmsMeterTemplateById(Long id)
    {
        return emsMeterTemplateMapper.selectEmsMeterTemplateById(id);
    }

    /**
     * 查询计量模板管理列表
     * 
     * @param emsMeterTemplate 计量模板管理
     * @return 计量模板管理
     */
    @Override
    public List<EmsMeterTemplate> selectEmsMeterTemplateList(EmsMeterTemplate emsMeterTemplate)
    {
        return emsMeterTemplateMapper.selectEmsMeterTemplateList(emsMeterTemplate);
    }

    /**
     * 新增计量模板管理
     * 
     * @param emsMeterTemplate 计量模板管理
     * @return 结果
     */
    @Override
    public int insertEmsMeterTemplate(EmsMeterTemplate emsMeterTemplate)
    {
        emsMeterTemplate.setCreateTime(DateUtils.getNowDate());
        return emsMeterTemplateMapper.insertEmsMeterTemplate(emsMeterTemplate);
    }

    /**
     * 修改计量模板管理
     * 
     * @param emsMeterTemplate 计量模板管理
     * @return 结果
     */
    @Override
    public int updateEmsMeterTemplate(EmsMeterTemplate emsMeterTemplate)
    {
        emsMeterTemplate.setUpdateTime(DateUtils.getNowDate());
        return emsMeterTemplateMapper.updateEmsMeterTemplate(emsMeterTemplate);
    }

    /**
     * 批量删除计量模板管理
     * 
     * @param ids 需要删除的计量模板管理主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterTemplateByIds(Long[] ids)
    {
        return emsMeterTemplateMapper.deleteEmsMeterTemplateByIds(ids);
    }

    /**
     * 删除计量模板管理信息
     * 
     * @param id 计量模板管理主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterTemplateById(Long id)
    {
        return emsMeterTemplateMapper.deleteEmsMeterTemplateById(id);
    }
}
