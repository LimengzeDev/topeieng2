package com.tpln.crashlib.bandage

import android.content.Context
import java.io.File

interface IApp {
   public abstract fun cleanCache(context: Context, path: String) {
   }

   public abstract fun donwloadFile(url: String): File? {
   }

   public abstract fun finishCurrentPage() {
   }

   public abstract fun getVersionName(context: Context): String {
   }

   public abstract fun readStringFromCache(key: String): String {
   }

   public abstract fun showToast(context: Context, msg: String) {
   }

   public abstract fun writeStringToCache(file: File, content: String) {
   }
}
