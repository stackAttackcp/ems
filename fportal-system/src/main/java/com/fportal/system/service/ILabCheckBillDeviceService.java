package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.LabCheckBillDevice;

/**
 * 验证单设备Service接口
 * 
 * @author zhouyh
 * @date 2025-05-07
 */
public interface ILabCheckBillDeviceService 
{
    /**
     * 查询验证单设备
     * 
     * @param id 验证单设备主键
     * @return 验证单设备
     */
    public LabCheckBillDevice selectLabCheckBillDeviceById(Long id);

    /**
     * 查询验证单设备列表
     * 
     * @param labCheckBillDevice 验证单设备
     * @return 验证单设备集合
     */
    public List<LabCheckBillDevice> selectLabCheckBillDeviceList(LabCheckBillDevice labCheckBillDevice);

    /**
     * 新增验证单设备
     * 
     * @param labCheckBillDevice 验证单设备
     * @return 结果
     */
    public int insertLabCheckBillDevice(LabCheckBillDevice labCheckBillDevice);

    /**
     * 修改验证单设备
     * 
     * @param labCheckBillDevice 验证单设备
     * @return 结果
     */
    public int updateLabCheckBillDevice(LabCheckBillDevice labCheckBillDevice);

    /**
     * 批量删除验证单设备
     * 
     * @param ids 需要删除的验证单设备主键集合
     * @return 结果
     */
    public int deleteLabCheckBillDeviceByIds(Long[] ids);

    /**
     * 删除验证单设备信息
     * 
     * @param id 验证单设备主键
     * @return 结果
     */
    public int deleteLabCheckBillDeviceById(Long id);
}
