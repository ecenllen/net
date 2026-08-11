package com.yingyongduoduo.ad.net.common.vo;

import com.yingyongduoduo.ad.net.NetApplication;
import com.yingyongduoduo.ad.net.constants.SysConfigEnum;
import com.yingyongduoduo.ad.net.util.PublicUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoginVO {
    private String token;
    private String userName;
    private String userId;
    private String encryptedRefreshToken;
    private List<UserFeatureVO> userFeatures;
    private Map<String, String> configs = new HashMap<>();

    public String getToken() {
        return token;
    }

    public String getUserId() {
        return userId;
    }

    public LoginVO setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getEncryptedRefreshToken() {
        return encryptedRefreshToken;
    }

    public void setEncryptedRefreshToken(String encryptedRefreshToken) {
        this.encryptedRefreshToken = encryptedRefreshToken;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<UserFeatureVO> getUserFeatures() {
        return userFeatures;
    }

    public void setUserFeatures(List<UserFeatureVO> userFeatures) {
        this.userFeatures = userFeatures;
    }

    public Map<String, String> getConfigs() {
        if(configs == null)
            configs = new HashMap<>();
        return configs;
    }

    public void setConfigs(Map<String, String> configs) {
        this.configs = configs;
    }

    public int getConfigInt(String configName, int defaultValue) {
        if (configs.containsKey(configName)) {
            return Integer.valueOf(configs.get(configName));
        } else {
            return defaultValue;
        }
    }

    public long getConfigLong(String configName, long defaultValue) {
        if (configs.containsKey(configName)) {
            return Long.valueOf(configs.get(configName));
        } else {
            return defaultValue;
        }
    }

    public String getConfig(SysConfigEnum configEnum) {
        return getConfig(configEnum.getKeyName(), configEnum.getValue());
    }

    public String getConfig(String configName, String defaultValue) {
        if (configs.containsKey(configName)) {
            return configs.get(configName);
        } else {
            return defaultValue;
        }
    }

    public String getDownloadUrl() {
        return getConfig("app_download_url", PublicUtil.getAppName(NetApplication.appContext));
    }


    public boolean getConfigBoolean(String configName, boolean defaultValue) {
        if (configs.containsKey(configName)) {
            return Boolean.parseBoolean(configs.get(configName));
        } else {
            return defaultValue;
        }
    }

    public double getConfigDouble(String configName, double defaultValue) {
        if (configs.containsKey(configName)) {
            return Long.valueOf(configs.get(configName));
        } else {
            return defaultValue;
        }
    }
}
