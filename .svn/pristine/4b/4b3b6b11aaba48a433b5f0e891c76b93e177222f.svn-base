package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.LabCheckBill;

/**
 * 验证单Service接口
 * 
 * @author zhouyh
 * @date 2025-04-30
 */
public interface ILabCheckBillService 
{
    /**
     * 查询验证单
     * 
     * @param billId 验证单主键
     * @return 验证单
     */
    public LabCheckBill selectLabCheckBillByBillId(Long billId);

    /**
     * 查询验证单列表
     * 
     * @param labCheckBill 验证单
     * @return 验证单集合
     */
    public List<LabCheckBill> selectLabCheckBillList(LabCheckBill labCheckBill);

    /**
     * 新增验证单
     * 
     * @param labCheckBill 验证单
     * @return 结果
     */
    public int insertLabCheckBill(LabCheckBill labCheckBill);

    /**
     * 修改验证单
     * 
     * @param labCheckBill 验证单
     * @return 结果
     */
    public int updateLabCheckBill(LabCheckBill labCheckBill);

    /**
     * 批量删除验证单
     * 
     * @param billIds 需要删除的验证单主键集合
     * @return 结果
     */
    public int deleteLabCheckBillByBillIds(Long[] billIds);

    /**
     * 删除验证单信息
     * 
     * @param billId 验证单主键
     * @return 结果
     */
    public int deleteLabCheckBillByBillId(Long billId);
}
