package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubPopAchievementBinding extends ViewDataBinding {
   @NonNull
   public final RelativeLayout rlFacMoreContainer;
   @NonNull
   public final RelativeLayout rlPopwindowPool;
   @NonNull
   public final TextView tvAchName;

   protected DubPopAchievementBinding(Object var1, View var2, int var3, RelativeLayout var4, RelativeLayout var5, TextView var6) {
      super(var1, var2, var3);
      this.rlFacMoreContainer = var4;
      this.rlPopwindowPool = var5;
      this.tvAchName = var6;
   }

   public static DubPopAchievementBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubPopAchievementBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubPopAchievementBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_pop_achievement);
   }

   @NonNull
   public static DubPopAchievementBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubPopAchievementBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubPopAchievementBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubPopAchievementBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_pop_achievement, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubPopAchievementBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubPopAchievementBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_pop_achievement, null, false, var1);
   }
}
