package com.fportal.system.service.impl;

import java.util.List;

import com.fportal.common.annotation.TagDataScope;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsTagAlarmRuleMapper;
import com.fportal.system.domain.EmsTagAlarmRule;
import com.fportal.system.service.IEmsTagAlarmRuleService;

/**
 * 点位报警规则Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
@Service
public class EmsTagAlarmRuleServiceImpl implements IEmsTagAlarmRuleService 
{
    @Autowired
    private EmsTagAlarmRuleMapper emsTagAlarmRuleMapper;

    /**
     * 查询点位报警规则
     * 
     * @param id 点位报警规则主键
     * @return 点位报警规则
     */
    @Override
    public EmsTagAlarmRule selectEmsTagAlarmRuleById(Long id)
    {
        return emsTagAlarmRuleMapper.selectEmsTagAlarmRuleById(id);
    }

    @Override
    public EmsTagAlarmRule selectEmsTagAlarmRuleByTagInfoId(Long taginfoid)
    {
        return emsTagAlarmRuleMapper.selectEmsTagAlarmRuleById(taginfoid);
    }


    /**
     * 查询点位报警规则列表
     * 
     * @param emsTagAlarmRule 点位报警规则
     * @return 点位报警规则
     */
    @TagDataScope(tagAlias = "sti", dataType = "1")
    @Override
    public List<EmsTagAlarmRule> selectEmsTagAlarmRuleList(EmsTagAlarmRule emsTagAlarmRule)
    {
        return emsTagAlarmRuleMapper.selectEmsTagAlarmRuleList(emsTagAlarmRule);
    }

    /**
     * 新增点位报警规则
     * 
     * @param emsTagAlarmRule 点位报警规则
     * @return 结果
     */
    @Override
    public int insertEmsTagAlarmRule(EmsTagAlarmRule emsTagAlarmRule)
    {
        emsTagAlarmRule.setCreateTime(DateUtils.getNowDate());
        return emsTagAlarmRuleMapper.insertEmsTagAlarmRule(emsTagAlarmRule);
    }

    /**
     * 修改点位报警规则
     * 
     * @param emsTagAlarmRule 点位报警规则
     * @return 结果
     */
    @Override
    public int updateEmsTagAlarmRule(EmsTagAlarmRule emsTagAlarmRule)
    {
        emsTagAlarmRule.setUpdateTime(DateUtils.getNowDate());
        return emsTagAlarmRuleMapper.updateEmsTagAlarmRule(emsTagAlarmRule);
    }

    /**
     * 批量删除点位报警规则
     * 
     * @param ids 需要删除的点位报警规则主键
     * @return 结果
     */
    @Override
    public int deleteEmsTagAlarmRuleByIds(Long[] ids)
    {
        return emsTagAlarmRuleMapper.deleteEmsTagAlarmRuleByIds(ids);
    }

    /**
     * 删除点位报警规则信息
     * 
     * @param id 点位报警规则主键
     * @return 结果
     */
    @Override
    public int deleteEmsTagAlarmRuleById(Long id)
    {
        return emsTagAlarmRuleMapper.deleteEmsTagAlarmRuleById(id);
    }

    @Override
    public int updateUseStateByIds(EmsTagAlarmRule emsTagAlarmRule) {
        emsTagAlarmRule.setUpdateTime(DateUtils.getNowDate());
        return emsTagAlarmRuleMapper.updateUseStateByIds(emsTagAlarmRule);
    }
}
