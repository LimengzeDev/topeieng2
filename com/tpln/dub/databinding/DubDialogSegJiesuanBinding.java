package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubDialogSegJiesuanBinding extends ViewDataBinding {
   @NonNull
   public final Guideline guidelineBtn;
   @NonNull
   public final Guideline guidelineTv;
   @NonNull
   public final ImageView ivBg;
   @NonNull
   public final TextView tvChose;
   @NonNull
   public final TextView tvContinue;
   @NonNull
   public final TextView tvLook;
   @NonNull
   public final TextView tvPublish;
   @NonNull
   public final TextView tvTitle;

   protected DubDialogSegJiesuanBinding(
      Object var1,
      View var2,
      int var3,
      Guideline var4,
      Guideline var5,
      ImageView var6,
      TextView var7,
      TextView var8,
      TextView var9,
      TextView var10,
      TextView var11
   ) {
      super(var1, var2, var3);
      this.guidelineBtn = var4;
      this.guidelineTv = var5;
      this.ivBg = var6;
      this.tvChose = var7;
      this.tvContinue = var8;
      this.tvLook = var9;
      this.tvPublish = var10;
      this.tvTitle = var11;
   }

   public static DubDialogSegJiesuanBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubDialogSegJiesuanBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubDialogSegJiesuanBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_dialog_seg_jiesuan);
   }

   @NonNull
   public static DubDialogSegJiesuanBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubDialogSegJiesuanBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubDialogSegJiesuanBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubDialogSegJiesuanBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_seg_jiesuan, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubDialogSegJiesuanBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubDialogSegJiesuanBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_seg_jiesuan, null, false, var1);
   }
}
