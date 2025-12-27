package com.tpln.deepread.manager

import android.os.Handler
import com.tpln.core.utils.download.OnDownLoadListener
import com.tpln.deepread.bean.ReadStatusModel
import kotlin.jvm.internal.Intrinsics

class DrPaperManager {
   @JvmStatic
   public DrPaperManager.Companion Companion = new DrPaperManager.Companion(null);
   @JvmStatic
   private java.lang.String TAG;

   private final var fileName: String?
   private final val isExistsDrZip: Boolean
      private final get() {
         return false;
      }

   private final var mHandler: Handler?
   private final val mOnDownLoadListener: OnDownLoadListener
   private final lateinit var readStatusModel: ReadStatusModel
   private final var zipPath: String?

   @JvmStatic
   fun {
      var var0: java.lang.String = DrPaperManager.class.getSimpleName();
      Intrinsics.f(var0, "DrPaperManager::class.java.simpleName");
      TAG = var0;
   }


   private fun unzipContent() {
   }

   public fun handlerPaper(readStatusModel: ReadStatusModel, handler: Handler?) {
   }

   companion object Companion private constructor() {
      private final val TAG: String
      public final val instance: DrPaperManager
         public final get() {
            return null;
         }


   }

   private object Holder private constructor() {
      @JvmStatic
      public DrPaperManager.Holder INSTANCE = new DrPaperManager.Holder();
      @JvmStatic
      private DrPaperManager INSTANCE$1 = new DrPaperManager();

      public final var INSTANCE: DrPaperManager
         internal set

   }
}
