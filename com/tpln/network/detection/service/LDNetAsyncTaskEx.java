package com.tpln.network.detection.service;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;

public abstract class LDNetAsyncTaskEx<Params, Progress, Result> {
   private static final int MESSAGE_POST_CANCEL = 3;
   private static final int MESSAGE_POST_PROGRESS = 2;
   private static final int MESSAGE_POST_RESULT = 1;
   private static final LDNetAsyncTaskEx.LDNetInternalHandler sHandler = new LDNetAsyncTaskEx.LDNetInternalHandler();
   private final FutureTask<Result> mFuture;
   private volatile LDNetAsyncTaskEx.Status mStatus;
   private final LDNetAsyncTaskEx.LDNetWorkerRunnable<Params, Result> mWorker;

   public final boolean cancel(boolean var1) {
      return false;
   }

   protected abstract Result doInBackground(Params... var1);

   public final LDNetAsyncTaskEx<Params, Progress, Result> execute(Params... var1) {
      return null;
   }

   protected void finish(Result var1) {
   }

   public final LDNetAsyncTaskEx.Status getStatus() {
      return null;
   }

   protected abstract ThreadPoolExecutor getThreadPoolExecutor();

   public final boolean isCancelled() {
      return false;
   }

   protected void onCancelled() {
   }

   protected void onPostExecute(Result var1) {
   }

   protected void onPreExecute() {
   }

   protected void onProgressUpdate(Progress... var1) {
   }

   protected final void publishProgress(Progress... var1) {
   }

   private static class LDNetAsyncTaskResult<Data> {
      final Data[] mData;
      final LDNetAsyncTaskEx mTask;

      LDNetAsyncTaskResult(LDNetAsyncTaskEx var1, Data... var2) {
      }
   }

   private static class LDNetInternalHandler extends Handler {
      private LDNetInternalHandler() {
      }

      public void handleMessage(Message var1) {
      }
   }

   private abstract static class LDNetWorkerRunnable<Params, Result> implements Callable<Result> {
      Params[] mParams;

      private LDNetWorkerRunnable() {
      }
   }

   public static enum Status {
      FINISHED,
      PENDING,
      RUNNING;
      private static final LDNetAsyncTaskEx.Status[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         LDNetAsyncTaskEx.Status var0 = new LDNetAsyncTaskEx.Status();
         PENDING = var0;
         LDNetAsyncTaskEx.Status var2 = new LDNetAsyncTaskEx.Status();
         RUNNING = var2;
         LDNetAsyncTaskEx.Status var1 = new LDNetAsyncTaskEx.Status();
         FINISHED = var1;
         $VALUES = new LDNetAsyncTaskEx.Status[]{var0, var2, var1};
      }
   }
}
