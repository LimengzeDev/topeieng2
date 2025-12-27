package com.tpln.core.utils.glidetransform;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import java.security.MessageDigest;
import org.jetbrains.annotations.NotNull;

public class GlideRoundCornersBothSidesTransform extends CenterCrop {
   private static final String ID = "androidx.multidexGlideRoundedCornersTransform.1";
   private static final byte[] ID_BYTES = "androidx.multidexGlideRoundedCornersTransform.1".getBytes(Key.a);
   private static final int VERSION = 1;
   private float mRadiusLeft;
   private float mRadiusRight;

   public GlideRoundCornersBothSidesTransform(float var1, float var2) {
   }

   private void drawPath(float[] var1, Canvas var2, Paint var3, Path var4, int var5, int var6) {
   }

   private void drawRoundRect(Canvas var1, Paint var2, Path var3, int var4, int var5) {
   }

   private Bitmap roundCrop(BitmapPool var1, Bitmap var2) {
      return null;
   }

   public boolean equals(Object var1) {
      return false;
   }

   public int hashCode() {
      return 0;
   }

   protected Bitmap transform(@NotNull BitmapPool var1, @NotNull Bitmap var2, int var3, int var4) {
      return null;
   }

   public void updateDiskCacheKey(MessageDigest var1) {
   }
}
