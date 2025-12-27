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

public abstract class DrActivityOptionDesBinding extends ViewDataBinding {
   @NonNull
   public final View ivDpOptionAlarm;
   @NonNull
   public final ImageView ivDrOptionDesBack;
   @NonNull
   public final RelativeLayout layoutDrOptionDesTitle;
   @NonNull
   public final RelativeLayout rlDeepEntranceDes;
   @NonNull
   public final TextView tvDpOptionContent1;
   @NonNull
   public final TextView tvDpOptionContent2;
   @NonNull
   public final TextView tvDpOptionContent3;
   @NonNull
   public final TextView tvDpOptionContent4;
   @NonNull
   public final TextView tvDpOptionContent5;
   @NonNull
   public final TextView tvDpOptionContent6;
   @NonNull
   public final TextView tvDrOptionDesTitle;

   protected DrActivityOptionDesBinding(
      Object var1,
      View var2,
      int var3,
      View var4,
      ImageView var5,
      RelativeLayout var6,
      RelativeLayout var7,
      TextView var8,
      TextView var9,
      TextView var10,
      TextView var11,
      TextView var12,
      TextView var13,
      TextView var14
   ) {
      super(var1, var2, var3);
      this.ivDpOptionAlarm = var4;
      this.ivDrOptionDesBack = var5;
      this.layoutDrOptionDesTitle = var6;
      this.rlDeepEntranceDes = var7;
      this.tvDpOptionContent1 = var8;
      this.tvDpOptionContent2 = var9;
      this.tvDpOptionContent3 = var10;
      this.tvDpOptionContent4 = var11;
      this.tvDpOptionContent5 = var12;
      this.tvDpOptionContent6 = var13;
      this.tvDrOptionDesTitle = var14;
   }

   public static DrActivityOptionDesBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrActivityOptionDesBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrActivityOptionDesBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_activity_option_des);
   }

   @NonNull
   public static DrActivityOptionDesBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrActivityOptionDesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrActivityOptionDesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrActivityOptionDesBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_option_des, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrActivityOptionDesBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrActivityOptionDesBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_option_des, null, false, var1);
   }
}
