package com.tope365.readapp.itakenotes.ucrop;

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
import com.tope365.readapp.itakenotes.ucrop.view.GestureCropImageView;
import com.tope365.readapp.itakenotes.ucrop.view.OverlayView;
import com.tope365.readapp.itakenotes.ucrop.view.UCropView;
import com.tope365.readapp.itakenotes.ucrop.view.TransformImageView.TransformImageListener;
import com.tope365.readapp.itakenotes.ucrop.view.widget.AspectRatioTextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import s.h.e.l.l.C;

public class UCropActivity extends AppCompatActivity {
   public static final CompressFormat A0 = CompressFormat.JPEG;
   private TextView A;
   protected View B;
   private Transition C;
   private CompressFormat D;
   private String a;
   protected int b;
   private int c;
   private int d;
   private int e;
   private int f;
   private int g;
   @ColorInt
   private int h;
   @DrawableRes
   private int i;
   @DrawableRes
   private int j;
   private int k;
   private int k0;
   protected boolean l;
   private boolean m;
   protected RelativeLayout n;
   private UCropView o;
   private GestureCropImageView p;
   private int[] p0;
   private OverlayView q;
   private ViewGroup r;
   private ViewGroup s;
   private ViewGroup t;
   private ViewGroup u;
   private boolean u0;
   private ViewGroup v;
   private boolean v0;
   private ViewGroup w;
   private boolean w0;
   private List<ViewGroup> x;
   private boolean x0;
   private List<AspectRatioTextView> y;
   private TransformImageListener y0;
   private TextView z;
   private final OnClickListener z0;

   static {
      s.h.e.l.l.C.i(167772172);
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
