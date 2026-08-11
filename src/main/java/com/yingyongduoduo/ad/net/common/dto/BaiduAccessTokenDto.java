package com.yingyongduoduo.ad.net.common.dto;

import com.yingyongduoduo.ad.net.BaseDto;

public class BaiduAccessTokenDto extends BaseDto {
    private String product;
    private String feature;

    public BaiduAccessTokenDto(String product, String feature) {
        this.product = product;
        this.feature = feature;
    }

    public String getProduct() {
        return product;
    }

    public BaiduAccessTokenDto setProduct(String product) {
        this.product = product;
        return this;
    }

    public String getFeature() {
        return feature;
    }

    public BaiduAccessTokenDto setFeature(String feature) {
        this.feature = feature;
        return this;
    }
}