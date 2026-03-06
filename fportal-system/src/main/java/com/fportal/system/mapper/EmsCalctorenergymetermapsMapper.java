package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsCalctorenergymetermaps;

/**
 * 节点计量公式配置Mapper接口
 * 
 * @author wanjc
 * @date 2025-06-30
 */
public interface EmsCalctorenergymetermapsMapper 
{
    /**
     * 查询节点计量公式配置
     * 
     * @param id 节点计量公式配置主键
     * @return 节点计量公式配置
     */
    public EmsCalctorenergymetermaps selectEmsCalctorenergymetermapsById(Long id);

    /**
     * 查询节点计量公式配置列表
     * 
     * @param emsCalctorenergymetermaps 节点计量公式配置
     * @return 节点计量公式配置集合
     */
    public List<EmsCalctorenergymetermaps> selectEmsCalctorenergymetermapsList(EmsCalctorenergymetermaps emsCalctorenergymetermaps);

    /**
     * 新增节点计量公式配置
     * 
     * @param emsCalctorenergymetermaps 节点计量公式配置
     * @return 结果
     */
    public int insertEmsCalctorenergymetermaps(EmsCalctorenergymetermaps emsCalctorenergymetermaps);

    /**
     * 修改节点计量公式配置
     * 
     * @param emsCalctorenergymetermaps 节点计量公式配置
     * @return 结果
     */
    public int updateEmsCalctorenergymetermaps(EmsCalctorenergymetermaps emsCalctorenergymetermaps);

    /**
     * 删除节点计量公式配置
     * 
     * @param id 节点计量公式配置主键
     * @return 结果
     */
    public int deleteEmsCalctorenergymetermapsById(Long id);

    /**
     * 批量删除节点计量公式配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsCalctorenergymetermapsByIds(Long[] ids);
}
