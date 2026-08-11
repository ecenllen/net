package com.yingyongduoduo.ad.net.common.dto;


import com.yingyongduoduo.ad.net.BaseDto;

public class CutdownFeatureAmountDto extends BaseDto {

    private String feature;
    private int amount;

    public CutdownFeatureAmountDto(String feature, int amount) {
        this.feature = feature;
        this.amount = amount;
    }

    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}