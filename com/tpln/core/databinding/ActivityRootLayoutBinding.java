package com.tpln.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.R;

public abstract class ActivityRootLayoutBinding extends ViewDataBinding {
   @NonNull
   public final FrameLayout content;
   @NonNull
   public final FrameLayout footer;
   @NonNull
   public final FrameLayout header;

   protected ActivityRootLayoutBinding(Object var1, View var2, int var3, FrameLayout var4, FrameLayout var5, FrameLayout var6) {
      super(var1, var2, var3);
      this.content = var4;
      this.footer = var5;
      this.header = var6;
   }

   public static ActivityRootLayoutBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ActivityRootLayoutBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ActivityRootLayoutBinding)ViewDataBinding.bind(var1, var0, R.layout.activity_root_layout);
   }

   @NonNull
   public static ActivityRootLayoutBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ActivityRootLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ActivityRootLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ActivityRootLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_root_layout, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ActivityRootLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ActivityRootLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_root_layout, null, false, var1);
   }
}
