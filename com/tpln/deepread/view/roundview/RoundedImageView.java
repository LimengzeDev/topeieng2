package com.tpln.deepread.view.roundview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView.ScaleType;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;

public class RoundedImageView extends AppCompatImageView {
   static final boolean $assertionsDisabled = false;
   public static final float DEFAULT_BORDER_WIDTH = 0.0F;
   public static final float DEFAULT_RADIUS = 0.0F;
   public static final TileMode DEFAULT_TILE_MODE = TileMode.CLAMP;
   private static final ScaleType[] SCALE_TYPES = new ScaleType[]{
      ScaleType.MATRIX,
      ScaleType.FIT_XY,
      ScaleType.FIT_START,
      ScaleType.FIT_CENTER,
      ScaleType.FIT_END,
      ScaleType.CENTER,
      ScaleType.CENTER_CROP,
      ScaleType.CENTER_INSIDE
   };
   public static final String TAG = "RoundedImageView";
   private static final int TILE_MODE_CLAMP = 0;
   private static final int TILE_MODE_MIRROR = 2;
   private static final int TILE_MODE_REPEAT = 1;
   private static final int TILE_MODE_UNDEFINED = -2;
   private Drawable mBackgroundDrawable;
   private int mBackgroundResource;
   private ColorStateList mBorderColor;
   private float mBorderWidth;
   private ColorFilter mColorFilter;
   private boolean mColorMod;
   private final float[] mCornerRadii;
   private Drawable mDrawable;
   private boolean mHasColorFilter;
   private boolean mIsOval;
   private boolean mMutateBackground;
   private int mResource;
   private ScaleType mScaleType;
   private TileMode mTileModeX;
   private TileMode mTileModeY;

   public RoundedImageView(Context var1) {
   }

   public RoundedImageView(Context var1, AttributeSet var2) {
   }

   public RoundedImageView(Context var1, AttributeSet var2, int var3) {
   }

   private void applyColorMod() {
   }

   private static TileMode parseTileMode(int var0) {
      return null;
   }

   private Drawable resolveBackgroundResource() {
      return null;
   }

   private Drawable resolveResource() {
      return null;
   }

   private void updateAttrs(Drawable var1, ScaleType var2) {
   }

   private void updateBackgroundDrawableAttrs(boolean var1) {
   }

   private void updateDrawableAttrs() {
   }

   protected void drawableStateChanged() {
   }

   @ColorInt
   public int getBorderColor() {
      return 0;
   }

   public ColorStateList getBorderColors() {
      return null;
   }

   public float getBorderWidth() {
      return 0.0F;
   }

   public float getCornerRadius() {
      return 0.0F;
   }

   public float getCornerRadius(int var1) {
      return 0.0F;
   }

   public float getMaxCornerRadius() {
      return 0.0F;
   }

   public ScaleType getScaleType() {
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

   public void mutateBackground(boolean var1) {
   }

   public boolean mutatesBackground() {
      return false;
   }

   public void setBackground(Drawable var1) {
   }

   public void setBackgroundColor(int var1) {
   }

   @Deprecated
   public void setBackgroundDrawable(Drawable var1) {
   }

   public void setBackgroundResource(@DrawableRes int var1) {
   }

   public void setBorderColor(@ColorInt int var1) {
   }

   public void setBorderColor(ColorStateList var1) {
   }

   public void setBorderWidth(float var1) {
   }

   public void setBorderWidth(@DimenRes int var1) {
   }

   public void setColorFilter(ColorFilter var1) {
   }

   public void setCornerRadius(float var1) {
   }

   public void setCornerRadius(float var1, float var2, float var3, float var4) {
   }

   public void setCornerRadius(int var1, float var2) {
   }

   public void setCornerRadiusDimen(@DimenRes int var1) {
   }

   public void setCornerRadiusDimen(int var1, @DimenRes int var2) {
   }

   public void setImageBitmap(Bitmap var1) {
   }

   public void setImageDrawable(Drawable var1) {
   }

   public void setImageResource(@DrawableRes int var1) {
   }

   public void setImageURI(Uri var1) {
   }

   public void setOval(boolean var1) {
   }

   public void setScaleType(ScaleType var1) {
   }

   public void setTileModeX(TileMode var1) {
   }

   public void setTileModeY(TileMode var1) {
   }
}
