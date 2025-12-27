package com.tpln.verification.utils

import android.content.Context
import android.graphics.Bitmap
import android.util.LruCache

object ImageUtil private constructor() {
   @JvmStatic
   public ImageUtil INSTANCE = new ImageUtil();

   private final var cacheSize: Int
   private final var mMemoryCache: LruCache<String, Bitmap>?


   public fun base64ToBitmap(base64Data: String): Bitmap? {
      return null;
   }

   public fun bitmapToBase64(bitmap: Bitmap): String {
      return null;
   }

   public fun getBitmap(context: Context, resId: Int): Bitmap {
      return null;
   }
}
