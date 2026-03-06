package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsMeterparamsMapper;
import com.fportal.system.domain.EmsMeterparams;
import com.fportal.system.service.IEmsMeterparamsService;

/**
 * 仪表参数Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-29
 */
@Service
public class EmsMeterparamsServiceImpl implements IEmsMeterparamsService 
{
    @Autowired
    private EmsMeterparamsMapper emsMeterparamsMapper;

    /**
     * 查询仪表参数
     * 
     * @param id 仪表参数主键
     * @return 仪表参数
     */
    @Override
    public EmsMeterparams selectEmsMeterparamsById(Long id)
    {
        return emsMeterparamsMapper.selectEmsMeterparamsById(id);
    }

    /**
     * 查询仪表参数列表
     * 
     * @param emsMeterparams 仪表参数
     * @return 仪表参数
     */
    @Override
    public List<EmsMeterparams> selectEmsMeterparamsList(EmsMeterparams emsMeterparams)
    {
        return emsMeterparamsMapper.selectEmsMeterparamsList(emsMeterparams);
    }

    /**
     * 新增仪表参数
     * 
     * @param emsMeterparams 仪表参数
     * @return 结果
     */
    @Override
    public int insertEmsMeterparams(EmsMeterparams emsMeterparams)
    {
        emsMeterparams.setCreateTime(DateUtils.getNowDate());
        return emsMeterparamsMapper.insertEmsMeterparams(emsMeterparams);
    }

    /**
     * 修改仪表参数
     * 
     * @param emsMeterparams 仪表参数
     * @return 结果
     */
    @Override
    public int updateEmsMeterparams(EmsMeterparams emsMeterparams)
    {
        emsMeterparams.setUpdateTime(DateUtils.getNowDate());
        return emsMeterparamsMapper.updateEmsMeterparams(emsMeterparams);
    }

    /**
     * 批量删除仪表参数
     * 
     * @param ids 需要删除的仪表参数主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterparamsByIds(Long[] ids)
    {
        return emsMeterparamsMapper.deleteEmsMeterparamsByIds(ids);
    }

    /**
     * 删除仪表参数信息
     * 
     * @param id 仪表参数主键
     * @return 结果
     */
    @Override
    public int deleteEmsMeterparamsById(Long id)
    {
        return emsMeterparamsMapper.deleteEmsMeterparamsById(id);
    }
}
