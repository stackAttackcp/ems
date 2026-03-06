package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsTagAlarmRule;

/**
 * 点位报警规则Service接口
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
public interface IEmsTagAlarmRuleService 
{
    /**
     * 查询点位报警规则
     * 
     * @param id 点位报警规则主键
     * @return 点位报警规则
     */
    public EmsTagAlarmRule selectEmsTagAlarmRuleById(Long id);

    public EmsTagAlarmRule selectEmsTagAlarmRuleByTagInfoId(Long taginfoid);
    /**
     * 查询点位报警规则列表
     * 
     * @param emsTagAlarmRule 点位报警规则
     * @return 点位报警规则集合
     */
    public List<EmsTagAlarmRule> selectEmsTagAlarmRuleList(EmsTagAlarmRule emsTagAlarmRule);

    /**
     * 新增点位报警规则
     * 
     * @param emsTagAlarmRule 点位报警规则
     * @return 结果
     */
    public int insertEmsTagAlarmRule(EmsTagAlarmRule emsTagAlarmRule);

    /**
     * 修改点位报警规则
     * 
     * @param emsTagAlarmRule 点位报警规则
     * @return 结果
     */
    public int updateEmsTagAlarmRule(EmsTagAlarmRule emsTagAlarmRule);

    /**
     * 批量删除点位报警规则
     * 
     * @param ids 需要删除的点位报警规则主键集合
     * @return 结果
     */
    public int deleteEmsTagAlarmRuleByIds(Long[] ids);

    /**
     * 删除点位报警规则信息
     * 
     * @param id 点位报警规则主键
     * @return 结果
     */
    public int deleteEmsTagAlarmRuleById(Long id);

    public int updateUseStateByIds(EmsTagAlarmRule emsTagAlarmRule);
}
