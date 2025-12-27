package com.tpln.network.detection.task

import com.tpln.network.detection.service.LDNetDiagnoListener

class TraceTask(host: String?, callBack: TaskCallBack?) : BaseTask, LDNetDiagnoListener {
   private final var alwaysPing: Boolean
   private final var appCode: String
   private final var appName: String
   private final var appVersion: String
   public final val createTime: Long
   public final var customDataMap: Map<String, Any>
      internal set
   private final var deviceId: String
   public final var mExecRunnable: Runnable
      internal set
   private final val maxCount: Int
   private final var url: String?


   private fun getAppName(): String {
      return null;
   }

   @JvmStatic
   fun `mExecRunnable$lambda-0`(var0: TraceTask, var1: java.lang.String, var2: TaskCallBack) {
   }

   public override fun OnNetDiagnoFinished(log: String) {
   }

   public override fun OnNetDiagnoUpdated(log: String) {
   }

   public fun extractTimeStamp(str: String): String {
      return null;
   }

   public override fun getExecRunnable(): Runnable {
      return null;
   }

   public fun setAlwaysPing(alwaysPing: Boolean) {
   }

   public fun setAppCode(appCode: String) {
   }

   public fun setAppName(appName: String) {
   }

   public fun setAppVersion(appVersion: String) {
   }

   public fun setDeviceId(deviceId: String) {
   }

   public fun setUrl(url: String?) {
   }
}
