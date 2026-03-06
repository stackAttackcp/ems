package com.fportal.system.domain;

import java.util.List;

/**
 * @author zhouyh
 * @date 2025/7/8 13:50
 * @description: 点位参数保存映射
 */
public class VTagMeterMapSave {
   private   Integer isDevice;
   private  Long id;
   private List<VTagMeterMap> listTagMeter;

    public Integer getIsDevice() {
        return isDevice;
    }

    public void setIsDevice(Integer isDevice) {
        this.isDevice = isDevice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<VTagMeterMap> getListTagMeter() {
        return listTagMeter;
    }

    public void setListTagMeter(List<VTagMeterMap> listTagMeter) {
        this.listTagMeter = listTagMeter;
    }
}
