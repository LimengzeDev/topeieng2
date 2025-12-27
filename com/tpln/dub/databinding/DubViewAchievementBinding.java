package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.dub.R;

public abstract class DubViewAchievementBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivAchArrow;
   @NonNull
   public final RecyclerView rvAch;

   protected DubViewAchievementBinding(Object var1, View var2, int var3, ImageView var4, RecyclerView var5) {
      super(var1, var2, var3);
      this.ivAchArrow = var4;
      this.rvAch = var5;
   }

   public static DubViewAchievementBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubViewAchievementBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubViewAchievementBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_view_achievement);
   }

   @NonNull
   public static DubViewAchievementBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubViewAchievementBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubViewAchievementBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubViewAchievementBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_view_achievement, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubViewAchievementBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubViewAchievementBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_view_achievement, null, false, var1);
   }
}
