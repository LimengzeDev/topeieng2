package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;
import com.tpln.deepread.question.choice.ChoiceTextView;
import com.tpln.deepread.view.ChoiceImageView;

public abstract class DrItemQuizDetailBinding extends ViewDataBinding {
   @NonNull
   public final ChoiceImageView choiceViewImg;
   @NonNull
   public final ChoiceTextView choiceViewText;
   @NonNull
   public final ImageView ivQuestionTitle;
   @NonNull
   public final TextView tvQuestionTitle;

   protected DrItemQuizDetailBinding(Object var1, View var2, int var3, ChoiceImageView var4, ChoiceTextView var5, ImageView var6, TextView var7) {
      super(var1, var2, var3);
      this.choiceViewImg = var4;
      this.choiceViewText = var5;
      this.ivQuestionTitle = var6;
      this.tvQuestionTitle = var7;
   }

   public static DrItemQuizDetailBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrItemQuizDetailBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrItemQuizDetailBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_item_quiz_detail);
   }

   @NonNull
   public static DrItemQuizDetailBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrItemQuizDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrItemQuizDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrItemQuizDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_quiz_detail, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrItemQuizDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrItemQuizDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_quiz_detail, null, false, var1);
   }
}
