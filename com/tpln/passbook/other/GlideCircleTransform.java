package com.tpln.passbook.other;

import android.graphics.Bitmap;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import java.security.MessageDigest;

public class GlideCircleTransform extends BitmapTransformation {
   private Paint mBorderPaint;
   private float mBorderWidth;

   public GlideCircleTransform() {
   }

   public GlideCircleTransform(int var1, int var2) {
   }

   private Bitmap circleCrop(BitmapPool var1, Bitmap var2) {
      return null;
   }

   protected Bitmap transform(BitmapPool var1, Bitmap var2, int var3, int var4) {
      return null;
   }

   public void updateDiskCacheKey(@NonNull MessageDigest var1) {
   }
}
