package com.yingyongduoduo.ad.net.constants;

public enum FeatureEnum {
    AI_TOOL("AI绘图");


    private String desc;

    FeatureEnum(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

    public FeatureEnum setDesc(String desc) {
        this.desc = desc;
        return this;
    }
}
