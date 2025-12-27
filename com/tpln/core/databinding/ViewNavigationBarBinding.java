package com.tpln.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.R;

public abstract class ViewNavigationBarBinding extends ViewDataBinding {
   @NonNull
   public final ConstraintLayout clViewNavigationBackground;
   @NonNull
   public final ImageView ivViewNavigationBarBack;
   @NonNull
   public final TextView tvViewNavigationBarRight;
   @NonNull
   public final TextView tvViewNavigationBarTitle;
   @NonNull
   public final View vEmpty;

   protected ViewNavigationBarBinding(Object var1, View var2, int var3, ConstraintLayout var4, ImageView var5, TextView var6, TextView var7, View var8) {
      super(var1, var2, var3);
      this.clViewNavigationBackground = var4;
      this.ivViewNavigationBarBack = var5;
      this.tvViewNavigationBarRight = var6;
      this.tvViewNavigationBarTitle = var7;
      this.vEmpty = var8;
   }

   public static ViewNavigationBarBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ViewNavigationBarBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ViewNavigationBarBinding)ViewDataBinding.bind(var1, var0, R.layout.view_navigation_bar);
   }

   @NonNull
   public static ViewNavigationBarBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ViewNavigationBarBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ViewNavigationBarBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ViewNavigationBarBinding)ViewDataBinding.inflateInternal(var0, R.layout.view_navigation_bar, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ViewNavigationBarBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ViewNavigationBarBinding)ViewDataBinding.inflateInternal(var0, R.layout.view_navigation_bar, null, false, var1);
   }
}
