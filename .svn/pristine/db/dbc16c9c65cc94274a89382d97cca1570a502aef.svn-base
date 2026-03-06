package com.fportal.system.service.impl;

import java.util.List;

import com.fportal.common.annotation.MeterDataScope;
import com.fportal.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fportal.system.mapper.EmsMetersMapper;
import com.fportal.system.domain.EmsMeters;
import com.fportal.system.service.IEmsMetersService;

/**
 * 计量仪表Service业务层处理
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
@Service
public class EmsMetersServiceImpl implements IEmsMetersService 
{
    @Autowired
    private EmsMetersMapper emsMetersMapper;

    /**
     * 查询计量仪表
     * 
     * @param id 计量仪表主键
     * @return 计量仪表
     */
    @Override
    public EmsMeters selectEmsMetersById(Long id)
    {
        return emsMetersMapper.selectEmsMetersById(id);
    }

    @Override
    public List<EmsMeters> selectEmsMetersByOrgId(Long orgid) {
        return emsMetersMapper.selectEmsMetersByOrgId(orgid);
    }

    /**
     * 查询计量仪表列表
     * 
     * @param emsMeters 计量仪表
     * @return 计量仪表
     */
    @Override
    @MeterDataScope(meterAlias = "em",deptAlias = "sdp")
    public List<EmsMeters> selectEmsMetersList(EmsMeters emsMeters)
    {
        return emsMetersMapper.selectEmsMetersList(emsMeters);
    }

    /**
     * 新增计量仪表
     * 
     * @param emsMeters 计量仪表
     * @return 结果
     */
    @Override
    public int insertEmsMeters(EmsMeters emsMeters)
    {
        emsMeters.setCreateTime(DateUtils.getNowDate());
        return emsMetersMapper.insertEmsMeters(emsMeters);
    }

    /**
     * 修改计量仪表
     * 
     * @param emsMeters 计量仪表
     * @return 结果
     */
    @Override
    public int updateEmsMeters(EmsMeters emsMeters)
    {
        emsMeters.setUpdateTime(DateUtils.getNowDate());
        return emsMetersMapper.updateEmsMeters(emsMeters);
    }

    /**
     * 批量删除计量仪表
     * 
     * @param ids 需要删除的计量仪表主键
     * @return 结果
     */
    @Override
    public int deleteEmsMetersByIds(Long[] ids)
    {
        return emsMetersMapper.deleteEmsMetersByIds(ids);
    }

    /**
     * 删除计量仪表信息
     * 
     * @param id 计量仪表主键
     * @return 结果
     */
    @Override
    public int deleteEmsMetersById(Long id)
    {
        return emsMetersMapper.deleteEmsMetersById(id);
    }

    @Override
    public List<EmsMeters> selectEmsMetersByOrgIds(Long[] orgids) {
        return emsMetersMapper.selectEmsMetersByOrgIds(orgids);
    }
}
