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
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.tpln.orx.R;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public abstract class OrxActivityOperatingActivitiesBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivBack;
   @Bindable
   protected LayoutManager mOperatingManager;
   @NonNull
   public final XRecyclerView rvList;
   @NonNull
   public final TextView tvTitle;

   protected OrxActivityOperatingActivitiesBinding(Object var1, View var2, int var3, ImageView var4, XRecyclerView var5, TextView var6) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.rvList = var5;
      this.tvTitle = var6;
   }

   public static OrxActivityOperatingActivitiesBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static OrxActivityOperatingActivitiesBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (OrxActivityOperatingActivitiesBinding)ViewDataBinding.bind(var1, var0, R.layout.orx_activity_operating_activities);
   }

   @NonNull
   public static OrxActivityOperatingActivitiesBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static OrxActivityOperatingActivitiesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static OrxActivityOperatingActivitiesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (OrxActivityOperatingActivitiesBinding)ViewDataBinding.inflateInternal(var0, R.layout.orx_activity_operating_activities, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static OrxActivityOperatingActivitiesBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (OrxActivityOperatingActivitiesBinding)ViewDataBinding.inflateInternal(var0, R.layout.orx_activity_operating_activities, null, false, var1);
   }

   @Nullable
   public LayoutManager getOperatingManager() {
      return this.mOperatingManager;
   }

   public abstract void setOperatingManager(@Nullable LayoutManager var1);
}
