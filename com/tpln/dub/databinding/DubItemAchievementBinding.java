package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;
import com.tpln.dub.match.bean.DubAchievementIconsMode;

public abstract class DubItemAchievementBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivAch;
   @NonNull
   public final LinearLayout llItem;
   @Bindable
   protected DubAchievementIconsMode mItemAchievment;

   protected DubItemAchievementBinding(Object var1, View var2, int var3, ImageView var4, LinearLayout var5) {
      super(var1, var2, var3);
      this.ivAch = var4;
      this.llItem = var5;
   }

   public static DubItemAchievementBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubItemAchievementBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubItemAchievementBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_item_achievement);
   }

   @NonNull
   public static DubItemAchievementBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubItemAchievementBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubItemAchievementBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubItemAchievementBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_item_achievement, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubItemAchievementBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubItemAchievementBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_item_achievement, null, false, var1);
   }

   @Nullable
   public DubAchievementIconsMode getItemAchievment() {
      return this.mItemAchievment;
   }

   public abstract void setItemAchievment(@Nullable DubAchievementIconsMode var1);
}
