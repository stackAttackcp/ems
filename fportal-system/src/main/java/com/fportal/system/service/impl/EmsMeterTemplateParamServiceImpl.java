package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsMeterTemplateParamMapper;
import com.fportal.system.domain.EmsMeterTemplateParam;
import com.fportal.system.service.IEmsMeterTemplateParamService;

/**
 * 计量模板参数Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-07
 */
@Service
public class EmsMeterTemplateParamServiceImpl implements IEmsMeterTemplateParamService 
{
    @Autowired
    private EmsMeterTemplateParamMapper emsMeterTemplateParamMapper;

    /**
     * 查询计量模板参数
     * 
     * @param id 计量模板参数主键
     * @return 计量模板参数
     */
    @Override
    public EmsMeterTemplateParam selectEmsMeterTemplateParamById(Long id)
    {
        return emsMeterTemplateParamMapper.selectEmsMeterTemplateParamById(id);
    }

    /**
     * 查询计量模板参数列表
     * 
     * @param emsMeterTemplateParam 计量模板参数
     * @return 计量模板参数
     */
    @Override
    public List<EmsMeterTemplateParam> selectEmsMeterTemplateParamList(EmsMeterTemplateParam emsMeterTemplateParam)
    {
        return emsMeterTemplateParamMapper.selectEmsMeterTemplateParamList(emsMeterTemplateParam);
    }

    /**
     * 新增计量模板参数
     * 
     * @param emsMeterTemplateParam 计量模板参数
     * @return 结果
     */
    @Override
    public int insertEmsMeterTemplateParam(EmsMeterTemplateParam emsMeterTemplateParam)
    {
        emsMeterTemplateParam.setCreateTime(DateUtils.getNowDate());
        return emsMeterTemplateParamMapper.insertEmsMeterTemplateParam(emsMeterTemplateParam);
    }

    /**
     * 修改计量模板参数
     * 
     * @param emsMeterTemplateParam 计量模板参数
     * @return 结果
     */
    @Override
    public int updateEmsMeterTemplateParam(EmsMeterTemplateParam emsMeterTemplateParam)
    {
        emsMeterTemplateParam.setUpdateTime(DateUtils.getNowDate());
        return emsMeterTemplateParamMapper.updateEmsMeterTemplateParam(emsMeterTemplateParam);
    }

    /**
     * 批量删除计量模板参数
     * 
     * @param ids 需要删除的计量模板参数主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterTemplateParamByIds(Long[] ids)
    {
        return emsMeterTemplateParamMapper.deleteEmsMeterTemplateParamByIds(ids);
    }

    /**
     * 删除计量模板参数信息
     * 
     * @param id 计量模板参数主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterTemplateParamById(Long id)
    {
        return emsMeterTemplateParamMapper.deleteEmsMeterTemplateParamById(id);
    }
}
