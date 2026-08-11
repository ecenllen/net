package com.yingyongduoduo.ad.net.common.dto;


import com.yingyongduoduo.ad.net.BaseDto;

/**
 * @Author: liaohaiping
 * @Description:
 * @Date: Created in 2019/6/20 0020 11:34
 */
public class DownloadFileDto extends BaseDto {
    public long fileId;

    public DownloadFileDto(long fileId) {
        this.fileId = fileId;
    }
}
