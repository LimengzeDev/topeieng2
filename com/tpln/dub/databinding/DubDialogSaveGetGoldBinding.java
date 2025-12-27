package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubDialogSaveGetGoldBinding extends ViewDataBinding {
   @NonNull
   public final Button btnGet;
   @NonNull
   public final Guideline guidelineBtn;
   @NonNull
   public final Guideline guidelineTv;
   @NonNull
   public final ImageView ivBg;
   @NonNull
   public final TextView tvInfo;

   protected DubDialogSaveGetGoldBinding(Object var1, View var2, int var3, Button var4, Guideline var5, Guideline var6, ImageView var7, TextView var8) {
      super(var1, var2, var3);
      this.btnGet = var4;
      this.guidelineBtn = var5;
      this.guidelineTv = var6;
      this.ivBg = var7;
      this.tvInfo = var8;
   }

   public static DubDialogSaveGetGoldBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubDialogSaveGetGoldBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubDialogSaveGetGoldBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_dialog_save_get_gold);
   }

   @NonNull
   public static DubDialogSaveGetGoldBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubDialogSaveGetGoldBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubDialogSaveGetGoldBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubDialogSaveGetGoldBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_save_get_gold, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubDialogSaveGetGoldBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubDialogSaveGetGoldBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_save_get_gold, null, false, var1);
   }
}
