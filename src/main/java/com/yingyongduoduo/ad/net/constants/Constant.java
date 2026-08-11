package com.yingyongduoduo.ad.net.constants;

public class Constant {
    /**
     * 音乐模型版，有5个版本 v3.5=chirp-v3-5; v4=chirp-v4; v4.5=chirp-auk; v4.5+=chirp-bluejay; v5=chirp-crow; V5.5=chirp-fenix
     */
    public static String mvVersion = "chirp-fenix";//设默认值
    public static int maxLoadingCount = 10;

    public static String MUSIC_PRODUCT = "music_product"; //创作音乐

    public static String MUSIC_PRODUCT2 = "music_product2"; //二次创作-全部二次创作共用一次免费体验

    public static String TRACK_TWELVE_PRODUCT = "track_twelve_product";//全轨分离
    public static String TRACK_TWO_PRODUCT = "track_two_product";//伴奏分离
    public static String CONTINUE_PRODUCT = "continue_product";//我要续唱
    public static String COVER_PRODUCT = "cover_product";//我要翻唱
    public static String VOCAL_PRODUCT = "vocal_product";//伴奏配唱
    public static String Instrumental_PRODUCT = "Instrumental_product";//我要翻唱

    public static String LYRIC_PRODUCT = "lyric_product";
    public static String QUERY_PRODUCT = "query_product";

    public static final int TOKEN_CODE = 900; // token 过期码
    public static final String ASSET_KESHI_NAME = "keshi.txt";

    public static final String WXAPPID_KEY = "wxappId";
    public static final String disableAlipay_KEY = "disableAlipay";
    public static final String CENSOR = "CENSOR"; //内容审核
    public static final String AI = "AI"; //表示AI（千帆大模型）产品


    public static final String KEY_NEED_SMS = "need_sms_verification_code";
    public static final String LOCATION_PERMISSION = "location_permission";
}

