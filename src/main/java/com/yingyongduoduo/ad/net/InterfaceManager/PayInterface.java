package com.yingyongduoduo.ad.net.InterfaceManager;

import android.app.Activity;
import android.content.Context;

import com.yingyongduoduo.ad.net.AppExecutors;
import com.yingyongduoduo.ad.net.DataResponse;
import com.yingyongduoduo.ad.net.HttpUtils;
import com.yingyongduoduo.ad.net.PayDao;
import com.yingyongduoduo.ad.net.common.CommonApiService;
import com.yingyongduoduo.ad.net.common.dto.ConfirmOrderDto;
import com.yingyongduoduo.ad.net.common.dto.ProductListDto;
import com.yingyongduoduo.ad.net.common.vo.ConfirmOrderVO;
import com.yingyongduoduo.ad.net.common.vo.ProductVO;
import com.yingyongduoduo.ad.net.constants.Constant;
import com.yingyongduoduo.ad.net.constants.FeatureEnum;
import com.yingyongduoduo.ad.net.constants.PayTypeEnum;
import com.yingyongduoduo.ad.net.event.PayEvent;
import com.yingyongduoduo.ad.net.util.PublicUtil;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;


/**
 * Created by yingyongduoduo on 2019/6/24.
 */

public class PayInterface {

    public static void getVipList() {
        AppExecutors.runNetworkIO(() -> {
            List<ProductVO> data = HttpUtils.getInstance().getService(CommonApiService.class)
                    .productList(new ProductListDto(FeatureEnum.AI_TOOL))
                    .getData();
            EventBus.getDefault().post(data == null ? new ArrayList<ProductVO>() : data);
        });
    }

    public static void pay(Activity activity, ProductVO productVO, PayTypeEnum payTypeEnum, String contactPhone, String orderAttr) {
        AppExecutors.runNetworkIO(new Runnable() {
            @Override
            public void run() {
                DataResponse<ConfirmOrderVO> confirmOrderVODataResponse = HttpUtils.getInstance().getService(CommonApiService.class)
                        .confirmOrder(new ConfirmOrderDto(productVO.getSku(), payTypeEnum, contactPhone, getPaydesc(activity), productVO.getPrice(), orderAttr));
                if (confirmOrderVODataResponse.success()) {
                    if (payTypeEnum == PayTypeEnum.ALIPAY_APP)
                        PayDao.getInstance().setActivity(activity).goAlipay(confirmOrderVODataResponse.getData());
                    else if (payTypeEnum == PayTypeEnum.WXPAY_APP) {
                        PayDao.getInstance().setActivity(activity).goWeiXinPay(confirmOrderVODataResponse.getData());
                    }
                } else if (confirmOrderVODataResponse.getCode() == Constant.TOKEN_CODE) {
//                    EventBus.getDefault().post(new TokenEvent());
                } else {
                    EventBus.getDefault().post(new PayEvent().setSucceed(false).setMsg(confirmOrderVODataResponse.getMessage()));
                }
            }
        });
    }

    private static String getPaydesc(Context context) {
        StringBuffer buffer = new StringBuffer();
        if (PublicUtil.checkApkExist(context, "com.eg.android.AlipayGphone")) {
            buffer.append("有 支付宝；");
        } else {
            buffer.append("无 支付宝；");
        }
        if (PublicUtil.checkApkExist(context, "com.tencent.mm")) {
            buffer.append("有 微信。");
        } else {
            buffer.append("无 微信。");
        }
        return buffer.toString();
    }
}
