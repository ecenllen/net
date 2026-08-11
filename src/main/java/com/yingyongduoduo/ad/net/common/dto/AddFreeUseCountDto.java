package com.yingyongduoduo.ad.net.common.dto;


import com.yingyongduoduo.ad.net.BaseDto;

public class AddFreeUseCountDto extends BaseDto {
    private String functionName; //功能名称

    public AddFreeUseCountDto(String functionName) {
        this.functionName = functionName;
    }

    public String getFunctionName() {
        return functionName;
    }

    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }
}