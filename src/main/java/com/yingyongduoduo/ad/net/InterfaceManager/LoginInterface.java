package com.yingyongduoduo.ad.net.InterfaceManager;


import com.yingyongduoduo.ad.net.ApiResponse;
import com.yingyongduoduo.ad.net.AppExecutors;
import com.yingyongduoduo.ad.net.BaseDto;
import com.yingyongduoduo.ad.net.CacheUtils;
import com.yingyongduoduo.ad.net.DataResponse;
import com.yingyongduoduo.ad.net.HttpUtils;
import com.yingyongduoduo.ad.net.common.CommonApiService;
import com.yingyongduoduo.ad.net.common.dto.DeleteUserBySelfDto;
import com.yingyongduoduo.ad.net.common.dto.MergeFeatureFromOrderDto;
import com.yingyongduoduo.ad.net.common.dto.RegisterUserDto;
import com.yingyongduoduo.ad.net.common.vo.LoginVO;
import com.yingyongduoduo.ad.net.common.vo.UserFeatureVO;
import com.yingyongduoduo.ad.net.constants.Constant;
import com.yingyongduoduo.ad.net.event.AutoLoginEvent;
import com.yingyongduoduo.ad.net.event.ConfigEvent;
import com.yingyongduoduo.ad.net.event.DeleteUserEvent;
import com.yingyongduoduo.ad.net.event.MergeFeatureEvent;
import com.yingyongduoduo.ad.net.event.RegisterEvent;
import com.yingyongduoduo.ad.net.event.ResetLoginEvent;
import com.yingyongduoduo.ad.net.event.TokenEvent;

import org.greenrobot.eventbus.EventBus;

import java.util.List;
import java.util.Map;

/**
 * Created by yingyongduoduo on 2019/6/24.
 */

public class LoginInterface {

    public static void loadConfigs() {
        CacheUtils.isLoginSuccess.set(true);
        AppExecutors.runNetworkIO(() -> {
            DataResponse<Map<String, String>> response = HttpUtils.getInstance().getService(CommonApiService.class)
                    .configs(new BaseDto());
            // 900 token 过期
            if (response.success() && response.getData() != null) {
                LoginVO loginData = CacheUtils.getLoginData();
                loginData.setConfigs(response.getData());
                CacheUtils.setLoginData(loginData);
            } else if (Constant.TOKEN_CODE == response.getCode()) {
                EventBus.getDefault().post(new AutoLoginEvent());
                CacheUtils.isLoginSuccess.set(false);
            } else {
                EventBus.getDefault().post(new AutoLoginEvent());
                CacheUtils.isLoginSuccess.set(false);
            }
        });
    }

    public static void loadSMSConfig() {
        AppExecutors.runNetworkIO(() -> {
            DataResponse<Map<String, String>> response = HttpUtils.getInstance().getService(CommonApiService.class)
                    .configs(new BaseDto());
            // 900 token 过期
            Map<String, String> mapData = response.getData();
            ConfigEvent configEvent = new ConfigEvent();
            if (response.success() && mapData != null) {
                String smsValue = mapData.get(Constant.KEY_NEED_SMS);
                configEvent.setNeedVerificationCode("true".equals(smsValue));
                configEvent.setMsg(response.getMessage());
                EventBus.getDefault().post(configEvent);
            } else if (Constant.TOKEN_CODE == response.getCode()) {
                EventBus.getDefault().post(new TokenEvent());
            } else {
                EventBus.getDefault().post(configEvent);
            }
        });
    }

    /**
     * 注销帐号
     *
     * @param password
     */
    public static void logoutAccount(String password) {
        AppExecutors.runNetworkIO(() -> {
            ApiResponse register = HttpUtils.getInstance().getService(CommonApiService.class)
                    .deleteUserBySelf(new DeleteUserBySelfDto(password));
            // 900 token 过期
            if (register.success()) {
                CacheUtils.exitLogin();
                EventBus.getDefault().post(new DeleteUserEvent().setSuccess(register.success()));
            } else if (Constant.TOKEN_CODE == register.getCode()) {
//                EventBus.getDefault().post(new TokenEvent());
            } else {
                EventBus.getDefault().post(new DeleteUserEvent().setSuccess(register.success()).setMsg(register.getMessage()));
            }
        });
    }

    public static void Login(String username, String password) {
        CacheUtils.isLoginSuccess.set(true);
        AppExecutors.runNetworkIO(() -> {
            DataResponse<LoginVO> login = HttpUtils.getInstance().getService(CommonApiService.class)
                    .login(new RegisterUserDto(username, password));

            if (login.success()) {
                CacheUtils.setLoginData(login.getData());
                CacheUtils.setUserNamePassword(username, password);
            } else {
                CacheUtils.exitLogin();
                loadConfigs();
            }
            EventBus.getDefault().post(new AutoLoginEvent().setSuccess(login.success()).setMsg(login.getMessage()));
        });
    }

    public static void registerLogin2(String username, String password) {
        CacheUtils.isLoginSuccess.set(true);
        AppExecutors.runNetworkIO(() -> {
            ApiResponse login = HttpUtils.getInstance().getService(CommonApiService.class)
                    .register(new RegisterUserDto(username, password));
            if (login.success()) {
                DataResponse<LoginVO> login2 = HttpUtils.getInstance().getService(CommonApiService.class)
                        .login(new RegisterUserDto(username, password));
                if (login2.success()) {
                    CacheUtils.setLoginData(login2.getData());
                    CacheUtils.setUserNamePassword(username, password);
                }
                EventBus.getDefault().post(new RegisterEvent().setSucceed(login2.success()).setMsg(login2.getMessage()));
            } else
                EventBus.getDefault().post(new RegisterEvent().setSucceed(login.success()).setMsg(login.getMessage()));

        });
    }

    public static void register(String username, String password) {
        AppExecutors.runNetworkIO(() -> {
            ApiResponse register = HttpUtils.getInstance().getService(CommonApiService.class)
                    .register(new RegisterUserDto(username, password));
            // 900 token 过期
            if (register.success()) {
                EventBus.getDefault().post(new RegisterEvent().setSucceed(register.success()));
            } else if (Constant.TOKEN_CODE == register.getCode()) {
                EventBus.getDefault().post(new TokenEvent());
            } else {
                EventBus.getDefault().post(new RegisterEvent().setSucceed(register.success()).setMsg(register.getMessage()).setCode(register.getCode()));
            }
        });
    }

    public static void addOldVip() {
        AppExecutors.runNetworkIO(new Runnable() {
            @Override
            public void run() {
                ApiResponse apiResponse = HttpUtils.getInstance().getService(CommonApiService.class).addOldVip(new BaseDto());
                if (apiResponse.success()) {
                    resetLoginDate();
                } else {

                }
            }
        });
    }

    public static void resetLoginDate() {
        AppExecutors.runNetworkIO(new Runnable() {
            @Override
            public void run() {
                DataResponse<List<UserFeatureVO>> listDataResponse = HttpUtils.getInstance().getService(CommonApiService.class)
                        .userFeatures(new BaseDto());
                if (listDataResponse.success()) {
                    LoginVO loginData = CacheUtils.getLoginData();
                    loginData.setUserFeatures(listDataResponse.getData());
                    CacheUtils.setLoginData(loginData);
                }
                EventBus.getDefault().post(new ResetLoginEvent().setSuccess(listDataResponse.success()));
            }
        });

    }

    public static void mergeFeatureFromOrder(String orderNo) {
        AppExecutors.runNetworkIO(new Runnable() {
            @Override
            public void run() {
                DataResponse<List<UserFeatureVO>> apiResponse = HttpUtils.getInstance().getService(CommonApiService.class)
                        .mergeFeatureFromOrder(new MergeFeatureFromOrderDto(orderNo));
                if (apiResponse.success()) {
                    LoginVO loginData = CacheUtils.getLoginData();
                    loginData.setUserFeatures(apiResponse.getData());
                    CacheUtils.setLoginData(loginData);
                }
                EventBus.getDefault().post(new MergeFeatureEvent().setSuccess(apiResponse.success()).setMsg(apiResponse.getMessage()));
            }
        });
    }

}
