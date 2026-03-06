package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.LabCheckBillTest;

/**
 * 验证单检化验数据Mapper接口
 * 
 * @author zhouyh
 * @date 2025-05-08
 */
public interface LabCheckBillTestMapper 
{
    /**
     * 查询验证单检化验数据
     * 
     * @param id 验证单检化验数据主键
     * @return 验证单检化验数据
     */
    public LabCheckBillTest selectLabCheckBillTestById(Long id);

    /**
     * 查询验证单检化验数据列表
     * 
     * @param labCheckBillTest 验证单检化验数据
     * @return 验证单检化验数据集合
     */
    public List<LabCheckBillTest> selectLabCheckBillTestList(LabCheckBillTest labCheckBillTest);

    /**
     * 新增验证单检化验数据
     * 
     * @param labCheckBillTest 验证单检化验数据
     * @return 结果
     */
    public int insertLabCheckBillTest(LabCheckBillTest labCheckBillTest);

    /**
     * 修改验证单检化验数据
     * 
     * @param labCheckBillTest 验证单检化验数据
     * @return 结果
     */
    public int updateLabCheckBillTest(LabCheckBillTest labCheckBillTest);

    /**
     * 删除验证单检化验数据
     * 
     * @param id 验证单检化验数据主键
     * @return 结果
     */
    public int deleteLabCheckBillTestById(Long id);

    /**
     * 批量删除验证单检化验数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLabCheckBillTestByIds(Long[] ids);
}
