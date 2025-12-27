package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.question.R;

public abstract class DialogErrorCorrectionBinding extends ViewDataBinding {
   @NonNull
   public final LinearLayout dialogErrorCorrectionLlAdd;
   @NonNull
   public final LinearLayout dialogErrorCorrectionLlWithdraw;
   @NonNull
   public final RelativeLayout dialogErrorCorrectionRlBody;
   @NonNull
   public final RelativeLayout dialogErrorCorrectionRlMarginTop;
   @NonNull
   public final TextView dialogErrorCorrectionTvAdd;
   @NonNull
   public final TextView dialogErrorCorrectionTvDelete;
   @NonNull
   public final TextView dialogErrorCorrectionTvUpdate;
   @NonNull
   public final TextView dialogErrorCorrectionTvWithdraw;

   protected DialogErrorCorrectionBinding(
      Object var1,
      View var2,
      int var3,
      LinearLayout var4,
      LinearLayout var5,
      RelativeLayout var6,
      RelativeLayout var7,
      TextView var8,
      TextView var9,
      TextView var10,
      TextView var11
   ) {
      super(var1, var2, var3);
      this.dialogErrorCorrectionLlAdd = var4;
      this.dialogErrorCorrectionLlWithdraw = var5;
      this.dialogErrorCorrectionRlBody = var6;
      this.dialogErrorCorrectionRlMarginTop = var7;
      this.dialogErrorCorrectionTvAdd = var8;
      this.dialogErrorCorrectionTvDelete = var9;
      this.dialogErrorCorrectionTvUpdate = var10;
      this.dialogErrorCorrectionTvWithdraw = var11;
   }

   public static DialogErrorCorrectionBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DialogErrorCorrectionBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DialogErrorCorrectionBinding)ViewDataBinding.bind(var1, var0, R.layout.dialog_error_correction);
   }

   @NonNull
   public static DialogErrorCorrectionBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DialogErrorCorrectionBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DialogErrorCorrectionBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DialogErrorCorrectionBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_error_correction, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DialogErrorCorrectionBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DialogErrorCorrectionBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_error_correction, null, false, var1);
   }
}
