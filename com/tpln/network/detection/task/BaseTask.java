package com.tpln.network.detection.task;

public abstract class BaseTask {
   TaskCallBack callBack;
   String host;
   String tag;

   public BaseTask(String var1, TaskCallBack var2) {
   }

   public void doTask() {
   }

   public abstract Runnable getExecRunnable();
}
