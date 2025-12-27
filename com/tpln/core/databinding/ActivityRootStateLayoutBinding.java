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
import com.tpln.core.base.widget.state.StatusView;

public abstract class ActivityRootStateLayoutBinding extends ViewDataBinding {
   @NonNull
   public final FrameLayout content;
   @NonNull
   public final FrameLayout footer;
   @NonNull
   public final FrameLayout header;
   @NonNull
   public final StatusView stateView;

   protected ActivityRootStateLayoutBinding(Object var1, View var2, int var3, FrameLayout var4, FrameLayout var5, FrameLayout var6, StatusView var7) {
      super(var1, var2, var3);
      this.content = var4;
      this.footer = var5;
      this.header = var6;
      this.stateView = var7;
   }

   public static ActivityRootStateLayoutBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ActivityRootStateLayoutBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ActivityRootStateLayoutBinding)ViewDataBinding.bind(var1, var0, R.layout.activity_root_state_layout);
   }

   @NonNull
   public static ActivityRootStateLayoutBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ActivityRootStateLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ActivityRootStateLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ActivityRootStateLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_root_state_layout, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ActivityRootStateLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ActivityRootStateLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_root_state_layout, null, false, var1);
   }
}
