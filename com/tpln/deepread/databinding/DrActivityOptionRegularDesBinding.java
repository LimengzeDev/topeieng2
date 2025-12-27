package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class DrActivityOptionRegularDesBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivDrOptionBack;
   @NonNull
   public final RelativeLayout layoutDrOptionTitle;
   @NonNull
   public final ListView lsvOptionRegularList;
   @NonNull
   public final TextView tvDrOptionTitle;
   @NonNull
   public final TextView tvOptionRegularContentName;
   @NonNull
   public final TextView tvOptionRegularDesName;

   protected DrActivityOptionRegularDesBinding(
      Object var1, View var2, int var3, ImageView var4, RelativeLayout var5, ListView var6, TextView var7, TextView var8, TextView var9
   ) {
      super(var1, var2, var3);
      this.ivDrOptionBack = var4;
      this.layoutDrOptionTitle = var5;
      this.lsvOptionRegularList = var6;
      this.tvDrOptionTitle = var7;
      this.tvOptionRegularContentName = var8;
      this.tvOptionRegularDesName = var9;
   }

   public static DrActivityOptionRegularDesBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrActivityOptionRegularDesBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrActivityOptionRegularDesBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_activity_option_regular_des);
   }

   @NonNull
   public static DrActivityOptionRegularDesBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrActivityOptionRegularDesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrActivityOptionRegularDesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrActivityOptionRegularDesBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_option_regular_des, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrActivityOptionRegularDesBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrActivityOptionRegularDesBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_option_regular_des, null, false, var1);
   }
}
