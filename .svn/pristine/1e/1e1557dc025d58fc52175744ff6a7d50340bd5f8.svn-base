package com.fportal.common.utils;

import org.omg.CORBA.PRIVATE_MEMBER;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author zhouyh
 * @date 2025/9/3 8:56
 * @description: 小程序工具类
 */
@Component
public class MiniProgramUtils {
    @Value("${miniProgram.miniProgramId}")
    private Long miniProgramId;
    @Value("${miniProgram.jscode2sessionUrl}")
    private  String jscode2sessionUrl;
    public Long getMiniProgramId() {
        return miniProgramId;
    }

    public String getJscode2sessionUrl() {
        return jscode2sessionUrl;
    }

}
