package com.tpln.core.utils.glidetransform;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import java.security.MessageDigest;

public class GlideRoundedCornersTransform extends CenterCrop {
   private static final String ID = "androidx.multidexGlideRoundedCornersTransform.1";
   private static final byte[] ID_BYTES = "androidx.multidexGlideRoundedCornersTransform.1".getBytes(Key.a);
   private static final int VERSION = 1;
   private GlideRoundedCornersTransform.CornerType mCornerType;
   private float mRadius;

   public GlideRoundedCornersTransform(float var1, GlideRoundedCornersTransform.CornerType var2) {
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

   protected Bitmap transform(BitmapPool var1, Bitmap var2, int var3, int var4) {
      return null;
   }

   public void updateDiskCacheKey(MessageDigest var1) {
   }

   public static enum CornerType {
      ALL,
      BOTTOM,
      BOTTOM_LEFT,
      BOTTOM_RIGHT,
      LEFT,
      RIGHT,
      TOP,
      TOP_LEFT,
      TOP_LEFT_BOTTOM_RIGHT,
      TOP_LEFT_TOP_RIGHT_BOTTOM_RIGHT,
      TOP_RIGHT,
      TOP_RIGHT_BOTTOM_LEFT,
      TOP_RIGHT_BOTTOM_RIGHT_BOTTOM_LEFT;
      private static final GlideRoundedCornersTransform.CornerType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         GlideRoundedCornersTransform.CornerType var5 = new GlideRoundedCornersTransform.CornerType();
         ALL = var5;
         GlideRoundedCornersTransform.CornerType var4 = new GlideRoundedCornersTransform.CornerType();
         TOP_LEFT = var4;
         GlideRoundedCornersTransform.CornerType var0 = new GlideRoundedCornersTransform.CornerType();
         TOP_RIGHT = var0;
         GlideRoundedCornersTransform.CornerType var9 = new GlideRoundedCornersTransform.CornerType();
         BOTTOM_LEFT = var9;
         GlideRoundedCornersTransform.CornerType var11 = new GlideRoundedCornersTransform.CornerType();
         BOTTOM_RIGHT = var11;
         GlideRoundedCornersTransform.CornerType var3 = new GlideRoundedCornersTransform.CornerType();
         TOP = var3;
         GlideRoundedCornersTransform.CornerType var7 = new GlideRoundedCornersTransform.CornerType();
         BOTTOM = var7;
         GlideRoundedCornersTransform.CornerType var10 = new GlideRoundedCornersTransform.CornerType();
         LEFT = var10;
         GlideRoundedCornersTransform.CornerType var6 = new GlideRoundedCornersTransform.CornerType();
         RIGHT = var6;
         GlideRoundedCornersTransform.CornerType var12 = new GlideRoundedCornersTransform.CornerType();
         TOP_LEFT_BOTTOM_RIGHT = var12;
         GlideRoundedCornersTransform.CornerType var1 = new GlideRoundedCornersTransform.CornerType();
         TOP_RIGHT_BOTTOM_LEFT = var1;
         GlideRoundedCornersTransform.CornerType var2 = new GlideRoundedCornersTransform.CornerType();
         TOP_LEFT_TOP_RIGHT_BOTTOM_RIGHT = var2;
         GlideRoundedCornersTransform.CornerType var8 = new GlideRoundedCornersTransform.CornerType();
         TOP_RIGHT_BOTTOM_RIGHT_BOTTOM_LEFT = var8;
         $VALUES = new GlideRoundedCornersTransform.CornerType[]{var5, var4, var0, var9, var11, var3, var7, var10, var6, var12, var1, var2, var8};
      }
   }
}
