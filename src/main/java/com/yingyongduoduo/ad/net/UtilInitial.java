package com.yingyongduoduo.ad.net;

import android.content.Context;

import com.yingyongduoduo.ad.net.util.SharePreferenceUtils;

/**
 * Author: liaohaiping
 * Time: 2019-06-09
 * Description:
 */
public class UtilInitial {
    public static void init(Context context){
        CacheUtils.init(context);
        SharePreferenceUtils.initSharePreference(context);
    }
}
