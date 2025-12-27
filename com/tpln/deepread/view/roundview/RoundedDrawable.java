package com.tpln.deepread.view.roundview;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.Drawable;
import android.widget.ImageView.ScaleType;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

public class RoundedDrawable extends Drawable {
   public static final int DEFAULT_BORDER_COLOR = -16777216;
   public static final String TAG = "RoundedDrawable";
   private final Bitmap mBitmap;
   private final int mBitmapHeight;
   private final Paint mBitmapPaint;
   private final RectF mBitmapRect;
   private final int mBitmapWidth;
   private ColorStateList mBorderColor;
   private final Paint mBorderPaint;
   private final RectF mBorderRect;
   private float mBorderWidth;
   private final RectF mBounds;
   private float mCornerRadius;
   private final boolean[] mCornersRounded;
   private final RectF mDrawableRect;
   private boolean mOval;
   private boolean mRebuildShader;
   private ScaleType mScaleType;
   private final Matrix mShaderMatrix;
   private final RectF mSquareCornersRect;
   private TileMode mTileModeX;
   private TileMode mTileModeY;

   public RoundedDrawable(Bitmap var1) {
   }

   private static boolean all(boolean[] var0) {
      return false;
   }

   private static boolean any(boolean[] var0) {
      return false;
   }

   public static Bitmap drawableToBitmap(Drawable var0) {
      return null;
   }

   public static RoundedDrawable fromBitmap(Bitmap var0) {
      return null;
   }

   public static Drawable fromDrawable(Drawable var0) {
      return null;
   }

   private static boolean only(int var0, boolean[] var1) {
      return false;
   }

   private void redrawBitmapForSquareCorners(Canvas var1) {
   }

   private void redrawBorderForSquareCorners(Canvas var1) {
   }

   private void updateShaderMatrix() {
   }

   public void draw(@NonNull Canvas var1) {
   }

   public int getAlpha() {
      return 0;
   }

   public int getBorderColor() {
      return 0;
   }

   public ColorStateList getBorderColors() {
      return null;
   }

   public float getBorderWidth() {
      return 0.0F;
   }

   public ColorFilter getColorFilter() {
      return null;
   }

   public float getCornerRadius() {
      return 0.0F;
   }

   public float getCornerRadius(int var1) {
      return 0.0F;
   }

   public int getIntrinsicHeight() {
      return 0;
   }

   public int getIntrinsicWidth() {
      return 0;
   }

   public int getOpacity() {
      return -3;
   }

   public ScaleType getScaleType() {
      return null;
   }

   public Bitmap getSourceBitmap() {
      return null;
   }

   public TileMode getTileModeX() {
      return null;
   }

   public TileMode getTileModeY() {
      return null;
   }

   public boolean isOval() {
      return false;
   }

   public boolean isStateful() {
      return false;
   }

   protected void onBoundsChange(@NonNull Rect var1) {
   }

   protected boolean onStateChange(int[] var1) {
      return false;
   }

   public void setAlpha(int var1) {
   }

   public RoundedDrawable setBorderColor(@ColorInt int var1) {
      return null;
   }

   public RoundedDrawable setBorderColor(ColorStateList var1) {
      return null;
   }

   public RoundedDrawable setBorderWidth(float var1) {
      return null;
   }

   public void setColorFilter(ColorFilter var1) {
   }

   public RoundedDrawable setCornerRadius(float var1) {
      return null;
   }

   public RoundedDrawable setCornerRadius(float var1, float var2, float var3, float var4) {
      return null;
   }

   public RoundedDrawable setCornerRadius(int var1, float var2) {
      return null;
   }

   public void setDither(boolean var1) {
   }

   public void setFilterBitmap(boolean var1) {
   }

   public RoundedDrawable setOval(boolean var1) {
      return null;
   }

   public RoundedDrawable setScaleType(ScaleType var1) {
      return null;
   }

   public RoundedDrawable setTileModeX(TileMode var1) {
      return null;
   }

   public RoundedDrawable setTileModeY(TileMode var1) {
      return null;
   }

   public Bitmap toBitmap() {
      return null;
   }
}
