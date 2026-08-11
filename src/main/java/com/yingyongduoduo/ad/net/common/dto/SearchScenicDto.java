package com.yingyongduoduo.ad.net.common.dto;


public class SearchScenicDto extends PageBaseDto {
    private String keyword;
    private String tag;
    private long countryId;
    private long provinceId;
    private Boolean international;
    private Boolean userUpload;

    public SearchScenicDto(){};
    public SearchScenicDto(String text, String tag, boolean international, int currentPage, int totalSize) {
        this.keyword = text;
        this.tag = tag;
        this.international = international;
        setPageIndex(currentPage);
        setPageSize(totalSize);
    }


    public String getKeyword() {
        return keyword;
    }

    public SearchScenicDto setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }

    public String getTag() {
        return tag;
    }

    public SearchScenicDto setTag(String tag) {
        this.tag = tag;
        return this;
    }

    public long getCountryId() {
        return countryId;
    }

    public SearchScenicDto setCountryId(long countryId) {
        this.countryId = countryId;
        return this;
    }

    public long getProvinceId() {
        return provinceId;
    }

    public SearchScenicDto setProvinceId(long provinceId) {
        this.provinceId = provinceId;
        return this;
    }

    public Boolean getInternational() {
        return international;
    }

    public SearchScenicDto setInternational(Boolean international) {
        this.international = international;
        return this;
    }

    public Boolean getUserUpload() {
        return userUpload;
    }

    public SearchScenicDto setUserUpload(Boolean userUpload) {
        this.userUpload = userUpload;
        return this;
    }
}
