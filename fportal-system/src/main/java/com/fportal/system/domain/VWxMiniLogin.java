package com.fportal.system.domain;

/**
 * @author zhouyh
 * @date 2025/9/2 15:14
 * @description: 微信小程序登录
 */
public class VWxMiniLogin {
    private String code;
    private Long type;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Long getType() {
        return type;
    }

    public void setType(Long type) {
        this.type = type;
    }
}
