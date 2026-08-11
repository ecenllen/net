package com.yingyongduoduo.ad.net.common.dto;


import com.yingyongduoduo.ad.net.BaseDto;

public class SendSmsCodeDto extends BaseDto {
    private String phoneNumber;

    public SendSmsCodeDto(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}