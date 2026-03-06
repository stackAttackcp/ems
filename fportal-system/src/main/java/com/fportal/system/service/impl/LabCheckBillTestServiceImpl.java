package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.LabCheckBillTestMapper;
import com.fportal.system.domain.LabCheckBillTest;
import com.fportal.system.service.ILabCheckBillTestService;

/**
 * 验证单检化验数据Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-05-08
 */
@Service
public class LabCheckBillTestServiceImpl implements ILabCheckBillTestService 
{
    @Autowired
    private LabCheckBillTestMapper labCheckBillTestMapper;

    /**
     * 查询验证单检化验数据
     * 
     * @param id 验证单检化验数据主键
     * @return 验证单检化验数据
     */
    @Override
    public LabCheckBillTest selectLabCheckBillTestById(Long id)
    {
        return labCheckBillTestMapper.selectLabCheckBillTestById(id);
    }

    /**
     * 查询验证单检化验数据列表
     * 
     * @param labCheckBillTest 验证单检化验数据
     * @return 验证单检化验数据
     */
    @Override
    public List<LabCheckBillTest> selectLabCheckBillTestList(LabCheckBillTest labCheckBillTest)
    {
        return labCheckBillTestMapper.selectLabCheckBillTestList(labCheckBillTest);
    }

    /**
     * 新增验证单检化验数据
     * 
     * @param labCheckBillTest 验证单检化验数据
     * @return 结果
     */
    @Override
    public int insertLabCheckBillTest(LabCheckBillTest labCheckBillTest)
    {
        labCheckBillTest.setCreateTime(DateUtils.getNowDate());
        return labCheckBillTestMapper.insertLabCheckBillTest(labCheckBillTest);
    }

    /**
     * 修改验证单检化验数据
     * 
     * @param labCheckBillTest 验证单检化验数据
     * @return 结果
     */
    @Override
    public int updateLabCheckBillTest(LabCheckBillTest labCheckBillTest)
    {
        labCheckBillTest.setUpdateTime(DateUtils.getNowDate());
        return labCheckBillTestMapper.updateLabCheckBillTest(labCheckBillTest);
    }

    /**
     * 批量删除验证单检化验数据
     * 
     * @param ids 需要删除的验证单检化验数据主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillTestByIds(Long[] ids)
    {
        return labCheckBillTestMapper.deleteLabCheckBillTestByIds(ids);
    }

    /**
     * 删除验证单检化验数据信息
     * 
     * @param id 验证单检化验数据主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillTestById(Long id)
    {
        return labCheckBillTestMapper.deleteLabCheckBillTestById(id);
    }
}
