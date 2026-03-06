package com.fportal.framework.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author zhouyh
 * @date 2025/5/12 16:26【取不到值，暂停使用】
 * @description: 时序库InfluDb2.0以上版本配置
 */
@Configuration
//@ConfigurationProperties(prefix = "influxdb")
public class InfluxDbConfig {
   // @Value("${influxdb.url}")
   @Value(value = "${user.password.maxRetryCount}")
    private String url;
   //  @Value("${influxdb.token}")
    private String token;
    //@Value("${influxdb.org}")
    private  String org;
   // @Value("${influxdb.bucket}")
    private  String bucket;

//    public String getUrl() {
//        return url;
//    }
//
//    public void setUrl(String url) {
//        this.url = url;
//    }
//
//    public String getToken() {
//        return token;
//    }
//
//    public void setToken(String token) {
//        this.token = token;
//    }
//
//    public String getOrg() {
//        return org;
//    }
//
//    public void setOrg(String org) {
//        this.org = org;
//    }
//
//    public String getBucket() {
//        return bucket;
//    }
//
//    public void setBucket(String bucket) {
//        this.bucket = bucket;
//    }

    public void test(){
        String sss=this.url;
    }
}
