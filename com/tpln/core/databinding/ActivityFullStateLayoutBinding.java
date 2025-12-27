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

public abstract class ActivityFullStateLayoutBinding extends ViewDataBinding {
   @NonNull
   public final FrameLayout content;
   @NonNull
   public final StatusView stateView;

   protected ActivityFullStateLayoutBinding(Object var1, View var2, int var3, FrameLayout var4, StatusView var5) {
      super(var1, var2, var3);
      this.content = var4;
      this.stateView = var5;
   }

   public static ActivityFullStateLayoutBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ActivityFullStateLayoutBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ActivityFullStateLayoutBinding)ViewDataBinding.bind(var1, var0, R.layout.activity_full_state_layout);
   }

   @NonNull
   public static ActivityFullStateLayoutBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ActivityFullStateLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ActivityFullStateLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ActivityFullStateLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_full_state_layout, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ActivityFullStateLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ActivityFullStateLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_full_state_layout, null, false, var1);
   }
}
