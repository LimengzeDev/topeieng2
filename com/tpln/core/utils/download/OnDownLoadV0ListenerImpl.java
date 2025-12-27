package com.tpln.core.utils.download

import kotlin.jvm.internal.Intrinsics

abstract class OnDownLoadV0ListenerImpl : OnDownLoadV0Listener {
   public override fun completed() {
      var var1: StringBuilder = new StringBuilder();
      var1.append("An operation is not implemented: ");
      var1.append("Not yet implemented");
      throw new NotImplementedError(var1.toString());
   }

   public override fun completed(downloadInfo: DownloadInfo) {
      Intrinsics.g(var1, "downloadInfo");
      var var2: StringBuilder = new StringBuilder();
      var2.append("An operation is not implemented: ");
      var2.append("Not yet implemented");
      throw new NotImplementedError(var2.toString());
   }

   public override fun error(e: Throwable?) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("An operation is not implemented: ");
      var2.append("Not yet implemented");
      throw new NotImplementedError(var2.toString());
   }

   public override fun onPause() {
      var var1: StringBuilder = new StringBuilder();
      var1.append("An operation is not implemented: ");
      var1.append("Not yet implemented");
      throw new NotImplementedError(var1.toString());
   }

   public override fun progress(progress: Int) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("An operation is not implemented: ");
      var2.append("Not yet implemented");
      throw new NotImplementedError(var2.toString());
   }

   public abstract fun progress(progress: Int, downloadInfo: DownloadInfo) {
   }

   public override fun start(downloadInfo: DownloadInfo) {
      Intrinsics.g(var1, "downloadInfo");
      var var2: StringBuilder = new StringBuilder();
      var2.append("An operation is not implemented: ");
      var2.append("Not yet implemented");
      throw new NotImplementedError(var2.toString());
   }
}
