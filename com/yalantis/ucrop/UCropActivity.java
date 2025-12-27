package com.yalantis.ucrop;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap.CompressFormat;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.transition.Transition;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.TransformImageView.TransformImageListener;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import s.h.e.l.l.C;

public class UCropActivity extends AppCompatActivity {
   public static final int ALL = 3;
   private static final long CONTROLS_ANIMATION_DURATION = 50L;
   public static final CompressFormat DEFAULT_COMPRESS_FORMAT = CompressFormat.JPEG;
   public static final int DEFAULT_COMPRESS_QUALITY = 90;
   public static final int NONE = 0;
   public static final int ROTATE = 2;
   private static final int ROTATE_WIDGET_SENSITIVITY_COEFFICIENT = 42;
   public static final int SCALE = 1;
   private static final int SCALE_WIDGET_SENSITIVITY_COEFFICIENT = 15000;
   private static final int TABS_COUNT = 3;
   private static final String TAG = "UCropActivity";
   private boolean isDragFrame;
   private boolean isOpenWhiteStatusBar;
   private boolean isRotateEnabled;
   private boolean isScaleEnabled;
   private int mActiveControlsWidgetColor;
   private int mActiveWidgetColor;
   private int[] mAllowedGestures;
   private List<AspectRatioTextView> mAspectRatioTextViews;
   protected View mBlockingView;
   private CompressFormat mCompressFormat;
   private int mCompressQuality;
   private Transition mControlsTransition;
   private List<ViewGroup> mCropAspectRatioViews;
   private GestureCropImageView mGestureCropImageView;
   private TransformImageListener mImageListener;
   private ViewGroup mLayoutAspectRatio;
   private ViewGroup mLayoutRotate;
   private ViewGroup mLayoutScale;
   private int mLogoColor;
   private OverlayView mOverlayView;
   @ColorInt
   private int mRootViewBackgroundColor;
   protected int mScreenWidth;
   protected boolean mShowBottomControls;
   private boolean mShowLoader;
   private final OnClickListener mStateClickListener;
   private int mStatusBarColor;
   private TextView mTextViewRotateAngle;
   private TextView mTextViewScalePercent;
   @DrawableRes
   private int mToolbarCancelDrawable;
   private int mToolbarColor;
   @DrawableRes
   private int mToolbarCropDrawable;
   private String mToolbarTitle;
   private int mToolbarWidgetColor;
   private UCropView mUCropView;
   private ViewGroup mWrapperStateAspectRatio;
   private ViewGroup mWrapperStateRotate;
   private ViewGroup mWrapperStateScale;
   protected RelativeLayout uCropPhotoBox;

   static {
      C.i(167772197);
      AppCompatDelegate.z(true);
   }

   private void changeSelectedTab(int var1) {
   }

   private void getCustomOptionsData(@NonNull Intent var1) {
   }

   private void initiateRootViews() {
   }

   private boolean isOnTouch() {
      return false;
   }

   private boolean isOnTouch(Uri var1) {
      return false;
   }

   private void processOptions(@NonNull Intent var1) {
   }

   private void resetRotation() {
   }

   private void rotateByAngle(int var1) {
   }

   private void setAllowedGestures(int var1) {
   }

   private void setAngleText(float var1) {
   }

   private void setNavBar() {
   }

   private void setScaleText(float var1) {
   }

   @TargetApi(21)
   private void setStatusBarColor(@ColorInt int var1) {
   }

   private void setWidgetState(@IdRes int var1) {
   }

   private void setupAppBar() {
   }

   private void setupAspectRatioWidget(@NonNull Intent var1) {
   }

   private void setupRotateWidget() {
   }

   private void setupScaleWidget() {
   }

   private void setupStatesWrapper() {
   }

   protected void addBlockingView() {
   }

   protected void closeActivity() {
   }

   protected void cropAndSaveImage() {
   }

   protected void exitAnimation() {
   }

   protected Activity getCurrentActivity() {
      return this;
   }

   public void immersive() {
   }

   public boolean isImmersive() {
      return true;
   }

   public void onBackPressed() {
   }

   public native void onCreate(Bundle var1);

   public boolean onCreateOptionsMenu(Menu var1) {
      return false;
   }

   @SensorsDataInstrumented
   public boolean onOptionsItemSelected(MenuItem var1) {
      return false;
   }

   public boolean onPrepareOptionsMenu(Menu var1) {
      return false;
   }

   protected void onStop() {
   }

   protected void setImageData(@NonNull Intent var1) {
   }

   protected void setInitialState() {
   }

   protected void setNewRequestedOrientation(Intent var1) {
   }

   protected void setResultError(Throwable var1) {
   }

   protected void setResultUri(Uri var1, float var2, int var3, int var4, int var5, int var6) {
   }

   protected void setupViews(@NonNull Intent var1) {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface GestureTypes {
   }
}
