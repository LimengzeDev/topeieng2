package com.tpln.player.ali.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadUtils {
   private static final int CORE_POOL_SIZE;
   private static final int CPU_COUNT;
   private static final int KEEP_ALIVE_SECONDS = 30;
   private static final int MAXIMUM_POOL_SIZE;
   private static final BlockingQueue<Runnable> POOL_WORK_QUEUE;
   private static final String TAG = ThreadUtils.class.getName();
   private static final ThreadFactory THREAD_FACTORY;
   private static final ThreadPoolExecutor THREAD_POOL_EXECUTOR;
   private static Handler sMainHandler = new Handler(Looper.getMainLooper());

   static {
      int var1 = Runtime.getRuntime().availableProcessors();
      CPU_COUNT = var1;
      int var0 = Math.max(2, Math.min(var1 - 1, 4));
      CORE_POOL_SIZE = var0;
      var1 = var1 * 2 + 1;
      MAXIMUM_POOL_SIZE = var1;
      LinkedBlockingQueue var3 = new LinkedBlockingQueue(128);
      POOL_WORK_QUEUE = var3;
      ThreadFactory var2 = new ThreadFactory() {
         private final AtomicInteger mCount;

         @Override
         public Thread newThread(Runnable var1) {
            return null;
         }
      };
      THREAD_FACTORY = var2;
      ThreadPoolExecutor var5 = new ThreadPoolExecutor(var0, var1, 30L, TimeUnit.SECONDS, var3, var2);
      var5.allowCoreThreadTimeOut(true);
      THREAD_POOL_EXECUTOR = var5;
   }

   public static void runOnSubThread(Runnable var0) {
   }

   public static void runOnUiThread(Runnable var0) {
   }

   public static void runOnUiThread(Runnable var0, long var1) {
   }
}
