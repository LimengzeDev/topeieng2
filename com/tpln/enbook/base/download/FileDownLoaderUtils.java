package com.tpln.enbook.base.download;

import androidx.annotation.Nullable;
import com.tpln.core.utils.download.DownLoadUtils;

public class FileDownLoaderUtils {
   DownLoadUtils downLoadUtils = new DownLoadUtils();
   private FileDownLoaderUtils.OnDownLoadListener onDownLoadListener;

   public FileDownLoaderUtils() {
      this(2);
   }

   public FileDownLoaderUtils(int var1) {
   }

   public void downLoadFile(String var1, String var2) {
      this.downloadBookFile(var1, var2, this.onDownLoadListener);
   }

   public void downloadBookFile(String var1, String var2, FileDownLoaderUtils.OnDownLoadListener var3) {
      this.downLoadUtils.setOnDownLoadListener(new com.tpln.core.utils.download.OnDownLoadListener(this, var3) {
         final FileDownLoaderUtils this$0;
         final FileDownLoaderUtils.OnDownLoadListener val$listener;

         public void completed() {
         }

         public void error(@Nullable Throwable var1) {
         }

         public void onPause() {
         }

         public void progress(int var1) {
         }
      });
      this.downLoadUtils.downLoadFile(var1, var2, false);
   }

   public void ienglishDownLoad(String var1, String var2) {
      this.downLoadFile(var1, var2);
   }

   public void pause() {
      this.downLoadUtils.pauseAll();
   }

   public void setOnDownLoadListener(FileDownLoaderUtils.OnDownLoadListener var1) {
      this.onDownLoadListener = var1;
   }

   public interface OnDownLoadListener {
      void completed();

      void error(Throwable var1);

      void onPause();

      void progress(int var1);
   }
}
