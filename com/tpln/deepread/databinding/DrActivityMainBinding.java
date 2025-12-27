package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class DrActivityMainBinding extends ViewDataBinding {
   @NonNull
   public final RelativeLayout drAcMainRlReadData;
   @NonNull
   public final FrameLayout frameContent;
   @NonNull
   public final ConstraintLayout headerLayout;
   @NonNull
   public final View ivCover;
   @NonNull
   public final ImageView ivDrMainBack;
   @NonNull
   public final ImageView ivVoice;
   @NonNull
   public final RelativeLayout relContainer;
   @NonNull
   public final View shadow;
   @NonNull
   public final TextView tvTitle;

   protected DrActivityMainBinding(
      Object var1,
      View var2,
      int var3,
      RelativeLayout var4,
      FrameLayout var5,
      ConstraintLayout var6,
      View var7,
      ImageView var8,
      ImageView var9,
      RelativeLayout var10,
      View var11,
      TextView var12
   ) {
      super(var1, var2, var3);
      this.drAcMainRlReadData = var4;
      this.frameContent = var5;
      this.headerLayout = var6;
      this.ivCover = var7;
      this.ivDrMainBack = var8;
      this.ivVoice = var9;
      this.relContainer = var10;
      this.shadow = var11;
      this.tvTitle = var12;
   }

   public static DrActivityMainBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrActivityMainBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrActivityMainBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_activity_main);
   }

   @NonNull
   public static DrActivityMainBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrActivityMainBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrActivityMainBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrActivityMainBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_main, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrActivityMainBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrActivityMainBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_main, null, false, var1);
   }
}
