package com.tpln.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import com.tpln.core.R;

public abstract class RootLayoutBinding extends ViewDataBinding {
   @NonNull
   public final FrameLayout flRootLayoutContent;
   @NonNull
   public final LinearLayout llHeader;
   @NonNull
   public final ViewStubProxy vError;

   protected RootLayoutBinding(Object var1, View var2, int var3, FrameLayout var4, LinearLayout var5, ViewStubProxy var6) {
      super(var1, var2, var3);
      this.flRootLayoutContent = var4;
      this.llHeader = var5;
      this.vError = var6;
   }

   public static RootLayoutBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static RootLayoutBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (RootLayoutBinding)ViewDataBinding.bind(var1, var0, R.layout.root_layout);
   }

   @NonNull
   public static RootLayoutBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static RootLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static RootLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (RootLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.root_layout, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static RootLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (RootLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.root_layout, null, false, var1);
   }
}
