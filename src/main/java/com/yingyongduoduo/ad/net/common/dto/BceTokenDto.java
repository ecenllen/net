package com.yingyongduoduo.ad.net.common.dto;


import com.yingyongduoduo.ad.net.BaseDto;

public class BceTokenDto extends BaseDto {
    private String product;
    private String feature;
    private String encKey;

    public BceTokenDto(String product, String feature, String encKey) {
        this.product = product;
        this.feature = feature;
        this.encKey = encKey;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public String getEncKey() {
        return encKey;
    }

    public void setEncKey(String encKey) {
        this.encKey = encKey;
    }
}