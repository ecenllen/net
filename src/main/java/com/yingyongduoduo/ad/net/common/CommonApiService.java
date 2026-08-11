package com.yingyongduoduo.ad.net.common;


import com.yingyongduoduo.ad.net.ApiResponse;
import com.yingyongduoduo.ad.net.BaseDto;
import com.yingyongduoduo.ad.net.DataResponse;
import com.yingyongduoduo.ad.net.HttpUtils;
import com.yingyongduoduo.ad.net.PagedList;
import com.yingyongduoduo.ad.net.common.dto.AccessTokenDto;
import com.yingyongduoduo.ad.net.common.dto.AddFreeUseCountDto;
import com.yingyongduoduo.ad.net.common.dto.ApplicationDto;
import com.yingyongduoduo.ad.net.common.dto.BaiduAccessTokenDto;
import com.yingyongduoduo.ad.net.common.dto.BceTokenDto;
import com.yingyongduoduo.ad.net.common.dto.ChangePasswordDto;
import com.yingyongduoduo.ad.net.common.dto.ConfirmOrderDto;
import com.yingyongduoduo.ad.net.common.dto.CutdownFeatureAmountDto;
import com.yingyongduoduo.ad.net.common.dto.DashangListDto;
import com.yingyongduoduo.ad.net.common.dto.DeleteUserBySelfDto;
import com.yingyongduoduo.ad.net.common.dto.DownloadFileDto;
import com.yingyongduoduo.ad.net.common.dto.FeedbackDto;
import com.yingyongduoduo.ad.net.common.dto.MergeFeatureFromOrderDto;
import com.yingyongduoduo.ad.net.common.dto.OrderStatusDto;
import com.yingyongduoduo.ad.net.common.dto.PanoramasDto;
import com.yingyongduoduo.ad.net.common.dto.ProductListDto;
import com.yingyongduoduo.ad.net.common.dto.ProvinceListDto;
import com.yingyongduoduo.ad.net.common.dto.ProvinceScenicSpotsDto;
import com.yingyongduoduo.ad.net.common.dto.RegisterBySmsCodeDto;
import com.yingyongduoduo.ad.net.common.dto.RegisterUserDto;
import com.yingyongduoduo.ad.net.common.dto.SearchScenicDto;
import com.yingyongduoduo.ad.net.common.dto.SendSmsCodeDto;
import com.yingyongduoduo.ad.net.common.vo.BceTokenVO;
import com.yingyongduoduo.ad.net.common.vo.ConfirmOrderVO;
import com.yingyongduoduo.ad.net.common.vo.CountryVO;
import com.yingyongduoduo.ad.net.common.vo.DashangVO;
import com.yingyongduoduo.ad.net.common.vo.FreeUseCountVO;
import com.yingyongduoduo.ad.net.common.vo.LoginVO;
import com.yingyongduoduo.ad.net.common.vo.OrderVO;
import com.yingyongduoduo.ad.net.common.vo.ProductVO;
import com.yingyongduoduo.ad.net.common.vo.Province;
import com.yingyongduoduo.ad.net.common.vo.ScenicSpotVO;
import com.yingyongduoduo.ad.net.common.vo.StreetView;
import com.yingyongduoduo.ad.net.common.vo.UserFeatureVO;

import java.net.URL;
import java.util.List;
import java.util.Map;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;


/**
 * Author: liaohaiping
 * Time: 2019-06-15
 * Description:
 */
public interface CommonApiService {
    /**
     * 获取百度Token
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "baiduyun/access_token")
    DataResponse<String> baiduAccessToken(@Body BaiduAccessTokenDto dto);

    //没有使用自定义CallAdapter的时候
//    @POST(HttpUtils.API_PREFIX+"deviceuser/newuser")
//    Call<ApiResponse> newDeviceUser(@Body BaseDto dto);

    //使用RxJava2CallAdapterFactory的时候
//    @POST(HttpUtils.API_PREFIX+"deviceuser/newuser")
//    Observable<ApiResponse> newDeviceUser(@Body BaseDto dto);

    @POST(HttpUtils.API_PREFIX + "baiduyun/bce_token")
    DataResponse<BceTokenVO> getBaiduAceToken(@Body BceTokenDto dto);

    /**
     * 新用户
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "deviceuser/newuser")
    ApiResponse newDeviceUser(@Body ApplicationDto dto);

    /**
     * 获取广告配置
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "config/configs")
    DataResponse<Map<String, String>> configs(@Body BaseDto dto);

    /**
     * 获取百度智能云TOKEN
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "imageedit/baidu_token")
    DataResponse<String> baiduToken(@Body BaseDto dto);

    /**
     * 注册
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/register")
    ApiResponse register(@Body RegisterUserDto dto);

    /**
     * 用户名密码登录
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/login")
    DataResponse<LoginVO> login(@Body RegisterUserDto dto);

    /**
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "order/merge_feature_from_order")
    DataResponse<List<UserFeatureVO>> mergeFeatureFromOrder(@Body MergeFeatureFromOrderDto dto);

    /**
     * 注册用户并同时登录，如果用户已存在则直接登录
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/register_login")
    DataResponse<LoginVO> registerLogin(@Body RegisterUserDto dto);

    /**
     * 注销账号
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/delete_user_by_self")
    ApiResponse deleteUserBySelf(@Body DeleteUserBySelfDto dto);


    /**
     * 修改用户密码
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/change_password")
    ApiResponse changePassword(@Body ChangePasswordDto dto);

    /**
     * 获取用户购买的功能
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/user_features")
    DataResponse<List<UserFeatureVO>> userFeatures(@Body BaseDto dto);

    /**
     * 商品列表
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "product/list")
    DataResponse<List<ProductVO>> productList(@Body ProductListDto dto);

    /**
     * 打赏商品列表
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "product/list_rewards")
    DataResponse<List<ProductVO>> list_rewards(@Body BaseDto dto);

    /**
     * 获取打赏榜数据
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "dashang/list")
    DataResponse<PagedList<DashangVO>> dashang_list(@Body DashangListDto dto);

    /**
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/add_old_vip")
    ApiResponse addOldVip(@Body BaseDto dto);

    /**
     * 下单
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "order/confirm_order")
    DataResponse<ConfirmOrderVO> confirmOrder(@Body ConfirmOrderDto dto);

    /**
     * 订单状态
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "order/order_status")
    DataResponse<OrderVO> orderStatus(@Body OrderStatusDto dto);


    /**
     * 上传文件
     *
     * @param file
     * @return
     */
    @Multipart
    @POST(HttpUtils.API_PREFIX + "file/upload")
    DataResponse<Long> uploadFile(@Part("file") MultipartBody.Part file);


    /**
     * 上传文件
     *
     * @param file
     * @return
     */
    @Multipart
    @POST(HttpUtils.API_PREFIX + "file/upload_forever")
    DataResponse<Long> uploadFileForever(@Part("file") MultipartBody.Part file);

    /**
     * 下传文件
     *
     * @param dto
     * @return
     */
    @Multipart
    @POST(HttpUtils.API_PREFIX + "file/download")
    Call<ResponseBody> downloadFile(@Body DownloadFileDto dto);

    /**
     * VR全景
     *
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "mapvr/panoramas")
    DataResponse<PagedList<StreetView>> getPanoramas(@Body PanoramasDto dto);

    /**
     * 街景
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "mapvr/streetviews")
    DataResponse<PagedList<StreetView>> getStreetList(@Body PanoramasDto dto);


    // 街景新接口

    /**
     * 接口： 国家列表
     * url:  mapvr/countries
     * 参数： BaseDto
     * 返回值： DataResponse<List<Country>>
     */
    @POST(HttpUtils.API_PREFIX + "mapvr/countries")
    DataResponse<List<CountryVO>> getCountryList(@Body BaseDto dto);

    /**
     * 接口： 省份列表
     * url:  mapvr/provinces
     * 参数： ProvinceListDto
     * 返回值： DataResponse<List<Province>>
     */
    @POST(HttpUtils.API_PREFIX + "mapvr/provinces")
    DataResponse<List<Province>> getProvinceList(@Body ProvinceListDto dto);

    /**
     * 接口： 国家下面的景点列表
     * url:  mapvr/country_scenicspots
     * 参数： ProvinceListDto
     * 返回值： DataResponse<PagedList<ScenicSpot>>
     */
    @POST(HttpUtils.API_PREFIX + "mapvr/country_scenicspots")
    DataResponse<PagedList<ScenicSpotVO>> getCountryList(@Body ProvinceListDto dto);

    /**
     * 接口： 省下面的景点列表
     * url:  mapvr/province_scenicspots
     * 参数： ProvinceScenicSpotsDto
     * 返回值： DataResponse<PagedList<ScenicSpot>>
     */
    @POST(HttpUtils.API_PREFIX + "mapvr/province_scenicspots")
    DataResponse<PagedList<ScenicSpotVO>> getProvinceScenicSpotList(@Body ProvinceScenicSpotsDto dto);

    /**
     * 接口： 搜索景点
     * url:  mapvr/search_scenicspots
     * 参数： SearchScenicSpotDto
     * 返回值： DataResponse<PagedList<ScenicSpot>>
     */
    @POST(HttpUtils.API_PREFIX + "mapvr/search_scenicspots")
    DataResponse<PagedList<ScenicSpotVO>> getSearchScenicSpotList(@Body SearchScenicDto dto);

    /**
     * 带验证码的注册
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/register_by_sms_code")
    ApiResponse registerBySmsCode(@Body RegisterBySmsCodeDto dto);

    /**
     * 获取验证码
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/send_register_sms_code")
    ApiResponse sendSmsCode(@Body SendSmsCodeDto dto);

    /**
     * 问题反馈
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "feedback/addfeedback")
    ApiResponse addFeedback(@Body FeedbackDto dto);

    /**
     * 获取BAIDU TOKEN
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "baiduyun/access_token")
    DataResponse<String> getBaiduToken(@Body AccessTokenDto dto);

    /**
     * 设置商品使用次数的方法
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/cutdown_feature_amout")
    DataResponse<List<UserFeatureVO>> cutdownFeatureAmout(@Body CutdownFeatureAmountDto dto);


    /**
     * 获取用户免费已使用次数
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/free_use_count")
    DataResponse<List<FreeUseCountVO>> getUseCount(@Body BaseDto dto);

    /**
     * 增加指定功能的使用次数
     * 服务器记录指定功能的使用次数，并返回最新的已使用次数
     *
     * @param dto
     * @return
     */
    @POST(HttpUtils.API_PREFIX + "user/add_free_use_count")
    DataResponse<Integer> addFreeUseCount(@Body AddFreeUseCountDto dto);
    /**
     * 缓存调用一次
     */
    @POST(HttpUtils.API_PREFIX + "user/add_free_use_count")
    DataResponse<Integer> addUseCount(@Body AddFreeUseCountDto dto);
}
