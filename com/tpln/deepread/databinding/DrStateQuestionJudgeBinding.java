package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class DrStateQuestionJudgeBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivQuestionDesc;
   @NonNull
   public final LinearLayout llContent;
   @Bindable
   protected OnClickListener mListener;
   @NonNull
   public final RelativeLayout relJudge;
   @NonNull
   public final TextView tvFalse;
   @NonNull
   public final TextView tvQustionTitle;
   @NonNull
   public final TextView tvTrue;

   protected DrStateQuestionJudgeBinding(
      Object var1, View var2, int var3, ImageView var4, LinearLayout var5, RelativeLayout var6, TextView var7, TextView var8, TextView var9
   ) {
      super(var1, var2, var3);
      this.ivQuestionDesc = var4;
      this.llContent = var5;
      this.relJudge = var6;
      this.tvFalse = var7;
      this.tvQustionTitle = var8;
      this.tvTrue = var9;
   }

   public static DrStateQuestionJudgeBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrStateQuestionJudgeBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrStateQuestionJudgeBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_state_question_judge);
   }

   @NonNull
   public static DrStateQuestionJudgeBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrStateQuestionJudgeBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrStateQuestionJudgeBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrStateQuestionJudgeBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_state_question_judge, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrStateQuestionJudgeBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrStateQuestionJudgeBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_state_question_judge, null, false, var1);
   }

   @Nullable
   public OnClickListener getListener() {
      return this.mListener;
   }

   public abstract void setListener(@Nullable OnClickListener var1);
}
