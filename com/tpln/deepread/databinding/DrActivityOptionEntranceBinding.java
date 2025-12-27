package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class DrActivityOptionEntranceBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivDeepEntranceDesTitle;
   @NonNull
   public final ImageView ivDrAboutDr;
   @NonNull
   public final ImageView ivDrBack;
   @NonNull
   public final RelativeLayout rlDeepEntranceDes;
   @NonNull
   public final TextView tvAboutDrRead;
   @NonNull
   public final TextView tvDrToOptionList;
   @NonNull
   public final ConstraintLayout viewDrAboutDr;

   protected DrActivityOptionEntranceBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ImageView var5,
      ImageView var6,
      RelativeLayout var7,
      TextView var8,
      TextView var9,
      ConstraintLayout var10
   ) {
      super(var1, var2, var3);
      this.ivDeepEntranceDesTitle = var4;
      this.ivDrAboutDr = var5;
      this.ivDrBack = var6;
      this.rlDeepEntranceDes = var7;
      this.tvAboutDrRead = var8;
      this.tvDrToOptionList = var9;
      this.viewDrAboutDr = var10;
   }

   public static DrActivityOptionEntranceBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrActivityOptionEntranceBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrActivityOptionEntranceBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_activity_option_entrance);
   }

   @NonNull
   public static DrActivityOptionEntranceBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrActivityOptionEntranceBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrActivityOptionEntranceBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrActivityOptionEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_option_entrance, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrActivityOptionEntranceBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrActivityOptionEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_option_entrance, null, false, var1);
   }
}
