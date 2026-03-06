package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsMeterparams;

/**
 * 仪表参数Mapper接口
 * 
 * @author zhouyh
 * @date 2025-04-29
 */
public interface EmsMeterparamsMapper 
{
    /**
     * 查询仪表参数
     * 
     * @param id 仪表参数主键
     * @return 仪表参数
     */
    public EmsMeterparams selectEmsMeterparamsById(Long id);
    public EmsMeterparams selectEmsMeterparamsBymeterId(Long id);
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
     * 删除仪表参数
     * 
     * @param id 仪表参数主键
     * @return 结果
     */
    public int deleteEmsMeterparamsById(Long id);

    /**
     * 批量删除仪表参数
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsMeterparamsByIds(Long[] ids);
}
