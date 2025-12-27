package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubActivityVoiceResultBinding extends ViewDataBinding {
   @NonNull
   public final ImageView imageVoiceSmallAi;
   @NonNull
   public final ImageView ivBack;
   @NonNull
   public final ImageView ivResultScore;
   @NonNull
   public final LinearLayout layoutAddViewsParent;
   @NonNull
   public final ProgressBar progressBar;
   @NonNull
   public final ConstraintLayout rlTitle;
   @NonNull
   public final TextView textAddNum;
   @NonNull
   public final TextView textBackMain;
   @NonNull
   public final TextView textContinueVoice;
   @NonNull
   public final TextView textCurrentNum;
   @NonNull
   public final TextView textPromotionString;
   @NonNull
   public final TextView textRepeatHint;
   @NonNull
   public final TextView textResultHintString;
   @NonNull
   public final TextView textVoiceCompleteScore;
   @NonNull
   public final TextView tvTitle;

   protected DubActivityVoiceResultBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ImageView var5,
      ImageView var6,
      LinearLayout var7,
      ProgressBar var8,
      ConstraintLayout var9,
      TextView var10,
      TextView var11,
      TextView var12,
      TextView var13,
      TextView var14,
      TextView var15,
      TextView var16,
      TextView var17,
      TextView var18
   ) {
      super(var1, var2, var3);
      this.imageVoiceSmallAi = var4;
      this.ivBack = var5;
      this.ivResultScore = var6;
      this.layoutAddViewsParent = var7;
      this.progressBar = var8;
      this.rlTitle = var9;
      this.textAddNum = var10;
      this.textBackMain = var11;
      this.textContinueVoice = var12;
      this.textCurrentNum = var13;
      this.textPromotionString = var14;
      this.textRepeatHint = var15;
      this.textResultHintString = var16;
      this.textVoiceCompleteScore = var17;
      this.tvTitle = var18;
   }

   public static DubActivityVoiceResultBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityVoiceResultBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityVoiceResultBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_voice_result);
   }

   @NonNull
   public static DubActivityVoiceResultBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityVoiceResultBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityVoiceResultBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityVoiceResultBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_voice_result, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityVoiceResultBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityVoiceResultBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_voice_result, null, false, var1);
   }
}
