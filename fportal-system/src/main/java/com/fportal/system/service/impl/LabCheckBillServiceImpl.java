package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.LabCheckBillMapper;
import com.fportal.system.domain.LabCheckBill;
import com.fportal.system.service.ILabCheckBillService;

/**
 * 验证单Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-30
 */
@Service
public class LabCheckBillServiceImpl implements ILabCheckBillService 
{
    @Autowired
    private LabCheckBillMapper labCheckBillMapper;

    /**
     * 查询验证单
     * 
     * @param billId 验证单主键
     * @return 验证单
     */
    @Override
    public LabCheckBill selectLabCheckBillByBillId(Long billId)
    {
        return labCheckBillMapper.selectLabCheckBillByBillId(billId);
    }

    /**
     * 查询验证单列表
     * 
     * @param labCheckBill 验证单
     * @return 验证单
     */
    @Override
    public List<LabCheckBill> selectLabCheckBillList(LabCheckBill labCheckBill)
    {
        return labCheckBillMapper.selectLabCheckBillList(labCheckBill);
    }

    /**
     * 新增验证单
     * 
     * @param labCheckBill 验证单
     * @return 结果
     */
    @Override
    public int insertLabCheckBill(LabCheckBill labCheckBill)
    {
        labCheckBill.setCreateTime(DateUtils.getNowDate());
        return labCheckBillMapper.insertLabCheckBill(labCheckBill);
    }

    /**
     * 修改验证单
     * 
     * @param labCheckBill 验证单
     * @return 结果
     */
    @Override
    public int updateLabCheckBill(LabCheckBill labCheckBill)
    {
        labCheckBill.setUpdateTime(DateUtils.getNowDate());
        return labCheckBillMapper.updateLabCheckBill(labCheckBill);
    }

    /**
     * 批量删除验证单
     * 
     * @param billIds 需要删除的验证单主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillByBillIds(Long[] billIds)
    {
        return labCheckBillMapper.deleteLabCheckBillByBillIds(billIds);
    }

    /**
     * 删除验证单信息
     * 
     * @param billId 验证单主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillByBillId(Long billId)
    {
        return labCheckBillMapper.deleteLabCheckBillByBillId(billId);
    }
}
