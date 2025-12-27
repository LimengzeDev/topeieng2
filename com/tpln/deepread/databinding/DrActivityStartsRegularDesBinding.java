package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class DrActivityStartsRegularDesBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivDrOptionBack;
   @NonNull
   public final RelativeLayout layoutDrOptionTitle;
   @NonNull
   public final TextView tvDrOptionTitle;
   @NonNull
   public final TextView tvOptionRegularContent1;
   @NonNull
   public final TextView tvOptionRegularContent2;
   @NonNull
   public final TextView tvOptionRegularContent3;
   @NonNull
   public final TextView tvOptionRegularContentName;
   @NonNull
   public final TextView tvOptionRegularDesName;
   @NonNull
   public final TextView tvOptionRegularDesName2;

   protected DrActivityStartsRegularDesBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      RelativeLayout var5,
      TextView var6,
      TextView var7,
      TextView var8,
      TextView var9,
      TextView var10,
      TextView var11,
      TextView var12
   ) {
      super(var1, var2, var3);
      this.ivDrOptionBack = var4;
      this.layoutDrOptionTitle = var5;
      this.tvDrOptionTitle = var6;
      this.tvOptionRegularContent1 = var7;
      this.tvOptionRegularContent2 = var8;
      this.tvOptionRegularContent3 = var9;
      this.tvOptionRegularContentName = var10;
      this.tvOptionRegularDesName = var11;
      this.tvOptionRegularDesName2 = var12;
   }

   public static DrActivityStartsRegularDesBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrActivityStartsRegularDesBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrActivityStartsRegularDesBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_activity_starts_regular_des);
   }

   @NonNull
   public static DrActivityStartsRegularDesBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrActivityStartsRegularDesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrActivityStartsRegularDesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrActivityStartsRegularDesBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_starts_regular_des, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrActivityStartsRegularDesBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrActivityStartsRegularDesBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_starts_regular_des, null, false, var1);
   }
}
