package com.yingyongduoduo.ad.net.common.dto;


import com.yingyongduoduo.ad.net.BaseDto;

public class RegisterBySmsCodeDto extends BaseDto {
    private String userName;
    private String password;
    private String phoneNumber;
    private String verificationCode;

    public RegisterBySmsCodeDto(String userName, String password, String phoneNumber, String verificationCode) {
        this.userName = userName;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.verificationCode = verificationCode;
    }
}