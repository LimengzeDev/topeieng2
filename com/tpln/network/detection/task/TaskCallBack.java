package com.tpln.network.detection.task;

public interface TaskCallBack {
   void onFailed(Exception var1);

   void onFinish(String var1);

   void onGetOSSTokenStatus(Boolean var1);

   void onUpdated(String var1);

   void onUploadStatus(Boolean var1);
}
