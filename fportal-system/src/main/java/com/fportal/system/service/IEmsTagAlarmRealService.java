package com.fportal.system.service;

import java.util.List;
import com.fportal.system.domain.EmsTagAlarmReal;

/**
 * 实时报警Service接口
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
public interface IEmsTagAlarmRealService 
{
    /**
     * 查询实时报警
     * 
     * @param id 实时报警主键
     * @return 实时报警
     */
    public EmsTagAlarmReal selectEmsTagAlarmRealById(Long id);

    /**
     * 查询实时报警列表
     * 
     * @param emsTagAlarmReal 实时报警
     * @return 实时报警集合
     */
    public List<EmsTagAlarmReal> selectEmsTagAlarmRealList(EmsTagAlarmReal emsTagAlarmReal);

    public List<EmsTagAlarmReal> selectEmsTagAlarmRealListNotice(EmsTagAlarmReal emsTagAlarmReal);
    /**
     * 新增实时报警
     * 
     * @param emsTagAlarmReal 实时报警
     * @return 结果
     */
    public int insertEmsTagAlarmReal(EmsTagAlarmReal emsTagAlarmReal);

    /**
     * 修改实时报警
     * 
     * @param emsTagAlarmReal 实时报警
     * @return 结果
     */
    public int updateEmsTagAlarmReal(EmsTagAlarmReal emsTagAlarmReal);

    public int confirmEmsTagAlarmReal(EmsTagAlarmReal emsTagAlarmReal);
    /**
     * 批量删除实时报警
     * 
     * @param ids 需要删除的实时报警主键集合
     * @return 结果
     */
    public int deleteEmsTagAlarmRealByIds(Long[] ids);

    /**
     * 删除实时报警信息
     * 
     * @param id 实时报警主键
     * @return 结果
     */
    public int deleteEmsTagAlarmRealById(Long id);
}
