package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsMeterparams;

/**
 * 仪表参数Service接口
 * 
 * @author zhouyh
 * @date 2025-04-29
 */
public interface IEmsMeterparamsService 
{
    /**
     * 查询仪表参数
     * 
     * @param id 仪表参数主键
     * @return 仪表参数
     */
    public EmsMeterparams selectEmsMeterparamsById(Long id);

    /**
     * 查询仪表参数列表
     * 
     * @param emsMeterparams 仪表参数
     * @return 仪表参数集合
     */
    public List<EmsMeterparams> selectEmsMeterparamsList(EmsMeterparams emsMeterparams);

    /**
     * 新增仪表参数
     * 
     * @param emsMeterparams 仪表参数
     * @return 结果
     */
    public int insertEmsMeterparams(EmsMeterparams emsMeterparams);

    /**
     * 修改仪表参数
     * 
     * @param emsMeterparams 仪表参数
     * @return 结果
     */
    public int updateEmsMeterparams(EmsMeterparams emsMeterparams);

    /**
     * 批量删除仪表参数
     * 
     * @param ids 需要删除的仪表参数主键集合
     * @return 结果
     */
    public int deleteEmsMeterparamsByIds(Long[] ids);

    /**
     * 删除仪表参数信息
     * 
     * @param id 仪表参数主键
     * @return 结果
     */
    public int deleteEmsMeterparamsById(Long id);
}
