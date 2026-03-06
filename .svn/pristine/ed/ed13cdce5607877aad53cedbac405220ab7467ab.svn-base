package com.fportal.system.mapper;

import java.util.List;
import com.fportal.system.domain.EmsTagAlarmReal;

/**
 * 实时报警Mapper接口
 * 
 * @author zhouyh
 * @date 2025-07-10
 */
public interface EmsTagAlarmRealMapper 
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
    /*
     * @Author  zhouyh
     * @Description 实时报警列表【待确认】【通知】
     * @Date 16:58 2025/7/11
     * @Param [emsTagAlarmReal]
     * @return java.util.List<com.fportal.system.domain.EmsTagAlarmReal>
     **/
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
     * 删除实时报警
     * 
     * @param id 实时报警主键
     * @return 结果
     */
    public int deleteEmsTagAlarmRealById(Long id);

    /**
     * 批量删除实时报警
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEmsTagAlarmRealByIds(Long[] ids);
}
