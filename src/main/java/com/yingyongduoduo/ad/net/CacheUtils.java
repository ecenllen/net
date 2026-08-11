package com.yingyongduoduo.ad.net;


import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;

import androidx.core.graphics.PathUtils;

import com.yingyongduoduo.ad.net.common.vo.LoginVO;
import com.yingyongduoduo.ad.net.common.vo.UserFeatureVO;
import com.yingyongduoduo.ad.net.common.vo.UserPassword;
import com.yingyongduoduo.ad.net.constants.Constant;
import com.yingyongduoduo.ad.net.constants.FeatureEnum;
import com.yingyongduoduo.ad.net.constants.SysConfigEnum;
import com.yingyongduoduo.ad.net.util.AESUtil;
import com.yingyongduoduo.ad.net.util.GsonUtil;
import com.yingyongduoduo.ad.net.util.SharePreferenceUtils;
import com.google.gson.reflect.TypeToken;

import org.json.JSONException;
import org.json.JSONObject;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class CacheUtils {
    private static String SHARED_PREFERENCE_KEY;
    private static Context context;
    public static AtomicBoolean isLoginSuccess = new AtomicBoolean(false);

    public static void init(Context ctx) {
        context = ctx;
        SHARED_PREFERENCE_KEY = ctx.getPackageName();
    }

    public static boolean isNeedPay() {
        return CacheUtils.getLoginData().getConfigBoolean("ischarge", false);
    }

    public static boolean isFreeOrVip(FeatureEnum featureEnum) {
        return !isNeedPay() || canUse(featureEnum);
    }

    public static int getFreeCount(String configName, int defaultValue) {
        return getSharedPreferences("freeCount").getInt(configName, defaultValue);
    }

    public static void setFreeCountConfigInt(String configName, int defaultValue) {
        getSharedPreferences("freeCount").edit().putInt(configName, defaultValue).apply();
    }

    public static void setBaiduAceTokenExpireTime(String productAndFeature, long l) {
        getPublicPreferences().edit()
                .putLong("baiduAceTokenTime" + productAndFeature, l)
                .apply();
    }

    public static long getBaiduAceTokenExpireTime(String productAndFeature) {
        return getPublicPreferences().getLong("baiduAceTokenTime" + productAndFeature, 0L);
    }

    public static boolean isBaiduAceTokenValid(long expireTime) {
        return expireTime > System.currentTimeMillis() + 2000; //给点容差
    }

    public static void setBaiduAceToken(String productAndFeature, String s) {
        getPublicPreferences().edit()
                .putString("baiduAceToken" + productAndFeature, s)
                .apply();
    }

    public static String getBaiduAceToken(String productAndFeature) {
        return getPublicPreferences().getString("baiduAceToken" + productAndFeature, "");
    }

    public static boolean isNeedLocPermission() {
        return !(boolean) SharePreferenceUtils.get(Constant.LOCATION_PERMISSION, false)
                && Build.VERSION.SDK_INT <= Build.VERSION_CODES.O && (Build.BRAND.equalsIgnoreCase("VIVO")
                || Build.BRAND.equalsIgnoreCase("OPPO"));
    }


    public static void setBaiduTokenTime(String strCache, long time) {
        getPublicPreferences().edit()
                .putLong("setBaiduTokenTime_" + strCache, time)
                .apply();
    }

    public static long getBaiduTokenTime(String strCache) {
        return getPublicPreferences().getLong("setBaiduTokenTime_" + strCache, 0);
    }

    private static SharedPreferences getSharedPreferences(String key) {
        return context.getSharedPreferences(key, Context.MODE_PRIVATE);
    }

    private static SharedPreferences getPublicPreferences() {
        return getSharedPreferences(SHARED_PREFERENCE_KEY);
    }

    public static void setConfigs(Map<String, String> configs) {
        SharedPreferences.Editor edit = getPublicPreferences().edit();
        for (String key : configs.keySet()) {
            String value = configs.get(key);
            edit.putString(key, value);
        }
        edit.apply();
    }

    private static String encryptRefreshTokenKey = "VFR1pK95XZ2bm1rv5iQtww==";

    public static void setLoginData(LoginVO loginData) {

        try {
            String encryptToken = loginData.getEncryptedRefreshToken();
            if (!TextUtils.isEmpty(loginData.getEncryptedRefreshToken())) {
                encryptToken = AESUtil.encrypt(encryptToken, encryptRefreshTokenKey);
                loginData.setEncryptedRefreshToken(encryptToken);
            }

            String musicVersion = loginData.getConfig(SysConfigEnum.AITOOL_MUSIC_VERSION);
            if (!TextUtils.isEmpty(musicVersion))
                Constant.mvVersion = musicVersion;

            int maxLoadingCount = loginData.getConfigInt(SysConfigEnum.AITOOL_MUSIC_MAXCOUNT.getKeyName(), 0);
            if (maxLoadingCount > 0)
                Constant.maxLoadingCount = maxLoadingCount;

            String json = GsonUtil.toJson(loginData);
            isLoginSuccess.set(!TextUtils.isEmpty(json));

            getPublicPreferences().edit()
                    .putString("loginData", json)
                    .putString("loginData.token", loginData.getToken())
                    .putString("loginData.refreshtoken", encryptToken) //一键登录token
                    .putString("loginData.configs", GsonUtil.toJson(loginData.getConfigs())) //一键登录token
                    .apply();
        } catch (Exception e) {
            getPublicPreferences().edit()
                    .putString("loginData", GsonUtil.toJson(loginData))
                    .putString("loginData.token", loginData.getToken())
                    .putString("loginData.refreshtoken", loginData.getEncryptedRefreshToken()) //一键登录token
                    .putString("loginData.configs", GsonUtil.toJson(loginData.getConfigs())) //一键登录token
                    .apply();
        }

    }

    public static void setBaiduToken(String productAndFeature, String s) {
        getPublicPreferences().edit()
                .putString("baiduToken" + productAndFeature, s)
                .apply();
    }
    public static String getBaiduToken(String productAndFeature) {
        return getPublicPreferences().getString("baiduToken" + productAndFeature, "");
    }

    /**
     * 不添加AIGC 提示音， true 不添加
     *
     * @return
     */
    public static boolean notAddAIGCVoice() {

        if (CacheUtils.getOrderListSize() > 0) {
            return true;
        }
        //后台添加用户名单，可以不添加显式标识音
        String notaigcUsername = CacheUtils.getConfig(SysConfigEnum.AITOOL_MUSIC_NOTAIGC_USERNAME);
        if (!TextUtils.isEmpty(notaigcUsername)) {
            String[] split = notaigcUsername.split(",");
            for (String s : split) {
                if (!TextUtils.isEmpty(s) && (s.equals(CacheUtils.getUserPassword().getUserName())) ||
                        s.contains("***")) {//配上三个***，则全部都不会添加AIGC音（嘟嘟嘟声音）
                    return true;
                }
            }
        }
        return false;
    }

    public static void setOrderListSize(int orderSize) {
        SharePreferenceUtils.put("orderSize", orderSize);
    }

    public static int getOrderListSize() {
        return (int) SharePreferenceUtils.get("orderSize", 0);
    }


    public static boolean isBaiduTokenValid(String token) {
//        String token = getBaiduToken(feature);24.96f32e0c7b9a63fbf3670b509d393292.2592000.1719472733.282335-62993868
        if (TextUtils.isEmpty(token)) {
            return false;
        }
        String[] arr = token.split("\\.");

        if (arr.length != 5)
            return false;

//        byte[] bytes = Base64.decode(arr[2], Base64.URL_SAFE);
//        //        {"jti":"lhp","sub":"TEXT2VOICE","iss":"com.xbq.webapi","iat":1560650388,"exp":1560657588}
//        String json = Charset.forName("utf-8").decode(ByteBuffer.wrap(bytes)).toString();

        long expireTime = Long.parseLong(arr[3]);

        return expireTime * 1000 > System.currentTimeMillis();
    }

    public static void setUserNamePassword(String userName, String password) {
        getPublicPreferences().edit()
                .putString("login.userName", userName)
                .putString("login.password", password)
                .apply();
    }

    public static UserPassword getUserPassword() {
        SharedPreferences publicPreferences = getPublicPreferences();
        if (publicPreferences.contains("login.userName")) {
            String userName = publicPreferences.getString("login.userName", "");
            String password = publicPreferences.getString("login.password", "");
            return new UserPassword(userName, password);
        }
        return new UserPassword();

    }

    public static LoginVO getLoginData() {
        SharedPreferences preferences = getPublicPreferences();
        if (!preferences.contains("loginData")) {
            return new LoginVO();
        }
        String json = preferences.getString("loginData", "");
        if (TextUtils.isEmpty(json)) {
            return new LoginVO();
        }
        try {
            LoginVO loginVo = GsonUtil.fromJson(json, new TypeToken<LoginVO>() {
            }.getType());
            String decrypt = AESUtil.decrypt(loginVo.getEncryptedRefreshToken(), encryptRefreshTokenKey);
            loginVo.setEncryptedRefreshToken(decrypt);
            return loginVo;

        } catch (Exception e) {
            try {
                return GsonUtil.fromJson(json, new TypeToken<LoginVO>() {
                }.getType());
            } catch (Exception exception) {
                return new LoginVO();
            }
        }

    }

    public static boolean isLogin() {
//        return !TextUtils.isEmpty(CacheUtils.getUserPassword().getUserName());
        String token = getToken();
        if (TextUtils.isEmpty(token)) {
            return false;
        }
        String[] arr = token.split("\\.");
        if (arr.length != 3) {
            return false;
        }
        byte[] bytes = Base64.decode(arr[1], Base64.URL_SAFE);
        //        {"jti":"lhp","sub":"TEXT2VOICE","iss":"com.xbq.webapi","iat":1560650388,"exp":1560657588}
        String json = Charset.forName("utf-8").decode(ByteBuffer.wrap(bytes)).toString();
        try {
            Log.d("lhp", "token payload: " + json);
            JSONObject jsonObject = new JSONObject(json);
            long expireTime = jsonObject.optLong("exp", TimeUtils.getTimeAfterNow(1, TimeUnitEnum.DAY).getTime());
            return expireTime * 1000 > System.currentTimeMillis();

        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void exitLogin() {
//        getPublicPreferences().edit()
//                .clear()
//                .apply();
        CacheUtils.setUserNamePassword("", "");
        LoginVO loginData = CacheUtils.getLoginData();
        if (loginData.getConfigs().size() == 0 && TextUtils.isEmpty(loginData.getUserName()))
            CacheUtils.isLoginSuccess.set(false);
        loginData.setUserName("");
        loginData.setUserId("");
        loginData.setToken("");
        loginData.setUserFeatures(null);
        setLoginData(loginData);
    }


    public static String getToken() {
        return getPublicPreferences().getString("loginData.token", "");
    }


    public static boolean canUse(FeatureEnum featureEnum) {
        LoginVO loginData = getLoginData();
        UserFeatureVO feature = Linq.of(loginData.getUserFeatures()).first(f -> f.getFeature().equals(featureEnum));
        if (feature != null && feature.isValid()) {
            return true;
        }
        return false;
    }

    public static Map<String, String> getConfigMap() {
        String configs = getPublicPreferences().getString("loginData.configs", "");
        if (TextUtils.isEmpty(configs)) return new HashMap<>();

        try {
            Map<String, String> configsMap = GsonUtil.fromJson(configs, new TypeToken<Map<String, String>>() {
            }.getType());
            if (configsMap != null)
                return configsMap;
            else
                return new HashMap<>();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new HashMap<>();
    }

    public static String getConfig(String configName, String defaultValue) {

        try {
            Map<String, String> configsMap = getConfigMap();
            if (configsMap != null && configsMap.containsKey(configName))
                return configsMap.get(configName);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return defaultValue;
//        return getLoginData().getConfig(configName, defaultValue);
    }


    public static String getConfig(SysConfigEnum configEnum) {
        return getConfig(configEnum.getKeyName(), configEnum.getValue());
    }

    public static int getConfigInt(String configName, int defaultValue) {
        String config = getConfig(configName, String.valueOf(defaultValue));
        try {
            return Integer.valueOf(config);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public static int getConfigInt(SysConfigEnum configEnum) {
        return getConfigInt(configEnum.getKeyName(), configEnum.getValueInt());
    }

    public static boolean getConfigBoolean(String configName, boolean defaultValue) {
        String config = getConfig(configName, String.valueOf(defaultValue));
        try {
            return Boolean.valueOf(config);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public static boolean getConfigBoolean(SysConfigEnum configEnum) {
        return getConfigBoolean(configEnum.getKeyName(), configEnum.getValueBoolean());
    }

    public static String getADConfig(String configName, String defaultValue) {
        return getPublicPreferences().getString(configName, defaultValue);
    }

    public static String getADConfig(SysConfigEnum configEnum) {
        return getPublicPreferences().getString(configEnum.getKeyName(), configEnum.getValue());
    }

    public static void save(String key, String value) {
        getPublicPreferences()
                .edit()
                .putString(key, value)
                .apply();
    }

    public static boolean isCanRequestPermission() {
        long requestTime = getPublicPreferences().getLong("isRequestPermission", 0L);
        if (System.currentTimeMillis() - requestTime < 1000 * 60 * 60 * 48) {
            return false;
        }
        getPublicPreferences().edit().putLong("isRequestPermission", System.currentTimeMillis()).apply();
        return true;
    }

}
