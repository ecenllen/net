package com.yingyongduoduo.ad.net.common.vo;


import java.sql.Timestamp;

public class BceTokenVO {
    private String token;
    private Timestamp expireTime;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Timestamp getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(Timestamp expireTime) {
        this.expireTime = expireTime;
    }
}