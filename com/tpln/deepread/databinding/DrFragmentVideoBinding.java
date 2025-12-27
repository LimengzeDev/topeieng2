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
import com.tpln.deepread.alarm.ExamAlarmView;
import com.tpln.deepread.view.PlayerControllerView;

public abstract class DrFragmentVideoBinding extends ViewDataBinding {
   @NonNull
   public final ConstraintLayout answerLayout;
   @NonNull
   public final ImageView goHome;
   @NonNull
   public final ImageView goldImg;
   @NonNull
   public final ImageView goldLabImg;
   @NonNull
   public final ConstraintLayout goldLabLayout;
   @NonNull
   public final TextView goldLabTxt;
   @NonNull
   public final TextView goldNum;
   @NonNull
   public final ImageView ivStatusBg;
   @NonNull
   public final ImageView ivTxStatus;
   @NonNull
   public final PlayerControllerView playerControllerView;
   @NonNull
   public final FrameLayout question;
   @NonNull
   public final View questionBg;
   @NonNull
   public final View questionBg2;
   @NonNull
   public final RelativeLayout relContainer;
   @NonNull
   public final RelativeLayout relContainerLayer;
   @NonNull
   public final RelativeLayout relContent;
   @NonNull
   public final TextView tvQuiz;
   @NonNull
   public final TextView tvSubmit;
   @NonNull
   public final ExamAlarmView viewAlarm;
   @NonNull
   public final View viewBottomHolder;

   protected DrFragmentVideoBinding(
      Object var1,
      View var2,
      int var3,
      ConstraintLayout var4,
      ImageView var5,
      ImageView var6,
      ImageView var7,
      ConstraintLayout var8,
      TextView var9,
      TextView var10,
      ImageView var11,
      ImageView var12,
      PlayerControllerView var13,
      FrameLayout var14,
      View var15,
      View var16,
      RelativeLayout var17,
      RelativeLayout var18,
      RelativeLayout var19,
      TextView var20,
      TextView var21,
      ExamAlarmView var22,
      View var23
   ) {
      super(var1, var2, var3);
      this.answerLayout = var4;
      this.goHome = var5;
      this.goldImg = var6;
      this.goldLabImg = var7;
      this.goldLabLayout = var8;
      this.goldLabTxt = var9;
      this.goldNum = var10;
      this.ivStatusBg = var11;
      this.ivTxStatus = var12;
      this.playerControllerView = var13;
      this.question = var14;
      this.questionBg = var15;
      this.questionBg2 = var16;
      this.relContainer = var17;
      this.relContainerLayer = var18;
      this.relContent = var19;
      this.tvQuiz = var20;
      this.tvSubmit = var21;
      this.viewAlarm = var22;
      this.viewBottomHolder = var23;
   }

   public static DrFragmentVideoBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrFragmentVideoBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrFragmentVideoBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_fragment_video);
   }

   @NonNull
   public static DrFragmentVideoBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrFragmentVideoBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrFragmentVideoBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrFragmentVideoBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_video, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrFragmentVideoBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrFragmentVideoBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_video, null, false, var1);
   }
}
