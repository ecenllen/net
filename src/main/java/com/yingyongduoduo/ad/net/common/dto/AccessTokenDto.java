package com.yingyongduoduo.ad.net.common.dto;


import com.yingyongduoduo.ad.net.BaseDto;

public class AccessTokenDto extends BaseDto {

    /**
     * AccessTokenDto中`product`的值如下：
     * 1. IMAGE_RECOG， 表示图像识别产品
     * 2. IMAGE_SEARCH， 表示图像搜索产品
     * 3. IMAGE_ENHANCE， 表示图像增强产品
     * 4. OCR， 表示文字识别产品
     * 5. FACE， 表示人脸识别产品
     * 6. AI， 表示AI（千帆大模型）产品
     * 7. AUDIO， 表示语音识别产品
     * 8. BODY， 表示人体识别产品
     * 9. CREATOR， 表示智能创作产品（ai作画）
     * 10. TRANSLATE， 表示机器翻译产品
     */
    private String product;
    private String feature;

    public AccessTokenDto(String product, String feature) {
        this.product = product;
        this.feature = feature;
    }

    public String getProduct() {
        return product;
    }

    public AccessTokenDto setProduct(String product) {
        this.product = product;
        return this;
    }

    public String getFeature() {
        return feature;
    }

    public AccessTokenDto setFeature(String feature) {
        this.feature = feature;
        return this;
    }
}