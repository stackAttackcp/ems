package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.LabCheckBillThingMapper;
import com.fportal.system.domain.LabCheckBillThing;
import com.fportal.system.service.ILabCheckBillThingService;

/**
 * 验证单物料信息Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-05-07
 */
@Service
public class LabCheckBillThingServiceImpl implements ILabCheckBillThingService 
{
    @Autowired
    private LabCheckBillThingMapper labCheckBillThingMapper;

    /**
     * 查询验证单物料信息
     * 
     * @param id 验证单物料信息主键
     * @return 验证单物料信息
     */
    @Override
    public LabCheckBillThing selectLabCheckBillThingById(Long id)
    {
        return labCheckBillThingMapper.selectLabCheckBillThingById(id);
    }

    /**
     * 查询验证单物料信息列表
     * 
     * @param labCheckBillThing 验证单物料信息
     * @return 验证单物料信息
     */
    @Override
    public List<LabCheckBillThing> selectLabCheckBillThingList(LabCheckBillThing labCheckBillThing)
    {
        return labCheckBillThingMapper.selectLabCheckBillThingList(labCheckBillThing);
    }

    /**
     * 新增验证单物料信息
     * 
     * @param labCheckBillThing 验证单物料信息
     * @return 结果
     */
    @Override
    public int insertLabCheckBillThing(LabCheckBillThing labCheckBillThing)
    {
        labCheckBillThing.setCreateTime(DateUtils.getNowDate());
        return labCheckBillThingMapper.insertLabCheckBillThing(labCheckBillThing);
    }

    /**
     * 修改验证单物料信息
     * 
     * @param labCheckBillThing 验证单物料信息
     * @return 结果
     */
    @Override
    public int updateLabCheckBillThing(LabCheckBillThing labCheckBillThing)
    {
        labCheckBillThing.setUpdateTime(DateUtils.getNowDate());
        return labCheckBillThingMapper.updateLabCheckBillThing(labCheckBillThing);
    }

    /**
     * 批量删除验证单物料信息
     * 
     * @param ids 需要删除的验证单物料信息主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillThingByIds(Long[] ids)
    {
        return labCheckBillThingMapper.deleteLabCheckBillThingByIds(ids);
    }

    /**
     * 删除验证单物料信息信息
     * 
     * @param id 验证单物料信息主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillThingById(Long id)
    {
        return labCheckBillThingMapper.deleteLabCheckBillThingById(id);
    }
}
