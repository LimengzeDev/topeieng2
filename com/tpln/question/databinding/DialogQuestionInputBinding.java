package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.question.R;
import com.tpln.question.view.errorCorrection.weight.ErrorCorrectionEditText;

public abstract class DialogQuestionInputBinding extends ViewDataBinding {
   @NonNull
   public final ErrorCorrectionEditText dialogQuestionInputEtDes;
   @NonNull
   public final ImageView dialogQuestionInputIvClose;
   @NonNull
   public final ImageView dialogQuestionInputIvTips;
   @NonNull
   public final LinearLayout dialogQuestionInputLlContent;
   @NonNull
   public final TextView dialogQuestionInputTvCancel;
   @NonNull
   public final TextView dialogQuestionInputTvSure;
   @NonNull
   public final TextView dialogQuestionInputTvTitle;

   protected DialogQuestionInputBinding(
      Object var1,
      View var2,
      int var3,
      ErrorCorrectionEditText var4,
      ImageView var5,
      ImageView var6,
      LinearLayout var7,
      TextView var8,
      TextView var9,
      TextView var10
   ) {
      super(var1, var2, var3);
      this.dialogQuestionInputEtDes = var4;
      this.dialogQuestionInputIvClose = var5;
      this.dialogQuestionInputIvTips = var6;
      this.dialogQuestionInputLlContent = var7;
      this.dialogQuestionInputTvCancel = var8;
      this.dialogQuestionInputTvSure = var9;
      this.dialogQuestionInputTvTitle = var10;
   }

   public static DialogQuestionInputBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DialogQuestionInputBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DialogQuestionInputBinding)ViewDataBinding.bind(var1, var0, R.layout.dialog_question_input);
   }

   @NonNull
   public static DialogQuestionInputBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DialogQuestionInputBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DialogQuestionInputBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DialogQuestionInputBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_question_input, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DialogQuestionInputBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DialogQuestionInputBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_question_input, null, false, var1);
   }
}
