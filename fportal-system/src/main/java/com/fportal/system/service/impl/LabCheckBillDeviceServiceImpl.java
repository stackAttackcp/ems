package com.fportal.system.service.impl;

import java.util.List;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.LabCheckBillDeviceMapper;
import com.fportal.system.domain.LabCheckBillDevice;
import com.fportal.system.service.ILabCheckBillDeviceService;

/**
 * 验证单设备Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-05-07
 */
@Service
public class LabCheckBillDeviceServiceImpl implements ILabCheckBillDeviceService 
{
    @Autowired
    private LabCheckBillDeviceMapper labCheckBillDeviceMapper;

    /**
     * 查询验证单设备
     * 
     * @param id 验证单设备主键
     * @return 验证单设备
     */
    @Override
    public LabCheckBillDevice selectLabCheckBillDeviceById(Long id)
    {
        return labCheckBillDeviceMapper.selectLabCheckBillDeviceById(id);
    }

    /**
     * 查询验证单设备列表
     * 
     * @param labCheckBillDevice 验证单设备
     * @return 验证单设备
     */
    @Override
    public List<LabCheckBillDevice> selectLabCheckBillDeviceList(LabCheckBillDevice labCheckBillDevice)
    {
        return labCheckBillDeviceMapper.selectLabCheckBillDeviceList(labCheckBillDevice);
    }

    /**
     * 新增验证单设备
     * 
     * @param labCheckBillDevice 验证单设备
     * @return 结果
     */
    @Override
    public int insertLabCheckBillDevice(LabCheckBillDevice labCheckBillDevice)
    {
        labCheckBillDevice.setCreateTime(DateUtils.getNowDate());
        return labCheckBillDeviceMapper.insertLabCheckBillDevice(labCheckBillDevice);
    }

    /**
     * 修改验证单设备
     * 
     * @param labCheckBillDevice 验证单设备
     * @return 结果
     */
    @Override
    public int updateLabCheckBillDevice(LabCheckBillDevice labCheckBillDevice)
    {
        labCheckBillDevice.setUpdateTime(DateUtils.getNowDate());
        return labCheckBillDeviceMapper.updateLabCheckBillDevice(labCheckBillDevice);
    }

    /**
     * 批量删除验证单设备
     * 
     * @param ids 需要删除的验证单设备主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillDeviceByIds(Long[] ids)
    {
        return labCheckBillDeviceMapper.deleteLabCheckBillDeviceByIds(ids);
    }

    /**
     * 删除验证单设备信息
     * 
     * @param id 验证单设备主键
     * @return 结果
     */
    @Override
    public int deleteLabCheckBillDeviceById(Long id)
    {
        return labCheckBillDeviceMapper.deleteLabCheckBillDeviceById(id);
    }
}
