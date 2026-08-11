package com.yingyongduoduo.ad.net;

import android.os.Handler;
import android.os.Looper;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AppExecutors {

    // 操作数据库线程池
    private static final Executor diskIO = Executors.newSingleThreadExecutor();

    // 操作网络线程池
    private static final ExecutorService networkIO = Executors.newFixedThreadPool(4);
    private static final Handler handler = new Handler(Looper.getMainLooper());


    public static void runNetworkIO(Runnable runnable) {
        networkIO.execute(runnable);
    }

    public static void runDbIO(Runnable runnable) {
        diskIO.execute(runnable);
    }
    public static void runOnUi(Runnable runnable){
        handler.post(runnable);
    }

}
