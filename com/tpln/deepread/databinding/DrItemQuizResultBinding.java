package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;
import com.tpln.deepread.question.choice.ChoiceTextResultView;
import com.tpln.deepread.view.ChoiceImageResultView;

public abstract class DrItemQuizResultBinding extends ViewDataBinding {
   @NonNull
   public final ChoiceImageResultView choiceViewImg;
   @NonNull
   public final ChoiceTextResultView choiceViewText;
   @NonNull
   public final ConstraintLayout clResultTitle;
   @NonNull
   public final ImageView ivExpandArrow;
   @NonNull
   public final ImageView ivQuestionTitle;
   @NonNull
   public final LinearLayout llResultContent;
   @NonNull
   public final TextView tvAnswerResult;
   @NonNull
   public final TextView tvCorrectAnswer;
   @NonNull
   public final TextView tvQuestionTitle;
   @NonNull
   public final TextView tvTitleNum;

   protected DrItemQuizResultBinding(
      Object var1,
      View var2,
      int var3,
      ChoiceImageResultView var4,
      ChoiceTextResultView var5,
      ConstraintLayout var6,
      ImageView var7,
      ImageView var8,
      LinearLayout var9,
      TextView var10,
      TextView var11,
      TextView var12,
      TextView var13
   ) {
      super(var1, var2, var3);
      this.choiceViewImg = var4;
      this.choiceViewText = var5;
      this.clResultTitle = var6;
      this.ivExpandArrow = var7;
      this.ivQuestionTitle = var8;
      this.llResultContent = var9;
      this.tvAnswerResult = var10;
      this.tvCorrectAnswer = var11;
      this.tvQuestionTitle = var12;
      this.tvTitleNum = var13;
   }

   public static DrItemQuizResultBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrItemQuizResultBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrItemQuizResultBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_item_quiz_result);
   }

   @NonNull
   public static DrItemQuizResultBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrItemQuizResultBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrItemQuizResultBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrItemQuizResultBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_quiz_result, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrItemQuizResultBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrItemQuizResultBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_quiz_result, null, false, var1);
   }
}
