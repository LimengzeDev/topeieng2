package com.tpln.orx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.orx.R;
import com.tpln.orx.operating.bean.OperatingActivitiesItem;

public abstract class ItemOperatingActivitiesListBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivActivities;
   @Bindable
   protected OperatingActivitiesItem mActivitiesItem;
   @NonNull
   public final TextView tvDes;
   @NonNull
   public final TextView tvTime;
   @NonNull
   public final TextView tvTitle;

   protected ItemOperatingActivitiesListBinding(Object var1, View var2, int var3, ImageView var4, TextView var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.ivActivities = var4;
      this.tvDes = var5;
      this.tvTime = var6;
      this.tvTitle = var7;
   }

   public static ItemOperatingActivitiesListBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ItemOperatingActivitiesListBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ItemOperatingActivitiesListBinding)ViewDataBinding.bind(var1, var0, R.layout.item_operating_activities_list);
   }

   @NonNull
   public static ItemOperatingActivitiesListBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ItemOperatingActivitiesListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ItemOperatingActivitiesListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ItemOperatingActivitiesListBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_operating_activities_list, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ItemOperatingActivitiesListBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ItemOperatingActivitiesListBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_operating_activities_list, null, false, var1);
   }

   @Nullable
   public OperatingActivitiesItem getActivitiesItem() {
      return this.mActivitiesItem;
   }

   public abstract void setActivitiesItem(@Nullable OperatingActivitiesItem var1);
}
