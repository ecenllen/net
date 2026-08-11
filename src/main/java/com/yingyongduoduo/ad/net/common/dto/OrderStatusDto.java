package com.yingyongduoduo.ad.net.common.dto;


import com.yingyongduoduo.ad.net.BaseDto;

public class OrderStatusDto extends BaseDto {
    public String orderNo;

    public OrderStatusDto(String orderNo) {
        this.orderNo = orderNo;
    }
}
