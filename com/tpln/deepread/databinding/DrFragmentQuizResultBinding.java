package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.deepread.R;
import com.tpln.deepread.question.circlebar.CircleBar;
import com.tpln.deepread.view.StartsViewThree;

public abstract class DrFragmentQuizResultBinding extends ViewDataBinding {
   @NonNull
   public final Button btnDialogCancel;
   @NonNull
   public final Button btnDialogConfirm;
   @NonNull
   public final CircleBar circleBar;
   @NonNull
   public final ConstraintLayout constraintLayout2;
   @NonNull
   public final ImageView drCircleBarShadow;
   @NonNull
   public final ImageView imageView3;
   @NonNull
   public final ImageView ivDrQuizIcon;
   @NonNull
   public final ImageView ivQuizTimeIcon;
   @NonNull
   public final ImageView ivVoice;
   @NonNull
   public final LinearLayout linearLayout;
   @NonNull
   public final RelativeLayout llCount;
   @NonNull
   public final LinearLayout llDesc;
   @NonNull
   public final LinearLayout llResult;
   @Bindable
   protected String mText;
   @NonNull
   public final TextView passTxt;
   @NonNull
   public final RelativeLayout relContentResult;
   @NonNull
   public final RelativeLayout relLoadSimple;
   @NonNull
   public final ImageView rightIcon;
   @NonNull
   public final TextView rightTxt;
   @NonNull
   public final RelativeLayout rlDrQuizContainer;
   @NonNull
   public final RelativeLayout rlOkey;
   @NonNull
   public final RecyclerView rvQuizResult;
   @NonNull
   public final ImageView startsRule;
   @NonNull
   public final StartsViewThree startsView;
   @NonNull
   public final TextView tvDialogContent;
   @NonNull
   public final TextView tvDialogTitle;
   @NonNull
   public final TextView tvDrQuizIconPlus;
   @NonNull
   public final TextView tvGold;
   @NonNull
   public final TextView tvOkey;
   @NonNull
   public final TextView tvQuizState;
   @NonNull
   public final TextView tvResultDesc;
   @NonNull
   public final ConstraintLayout tvRight;
   @NonNull
   public final TextView tvTime;
   @NonNull
   public final View vDrFragmentQuizResultLine;
   @NonNull
   public final ImageView wrongIcon;
   @NonNull
   public final TextView wrongTxt;

   protected DrFragmentQuizResultBinding(
      Object var1,
      View var2,
      int var3,
      Button var4,
      Button var5,
      CircleBar var6,
      ConstraintLayout var7,
      ImageView var8,
      ImageView var9,
      ImageView var10,
      ImageView var11,
      ImageView var12,
      LinearLayout var13,
      RelativeLayout var14,
      LinearLayout var15,
      LinearLayout var16,
      TextView var17,
      RelativeLayout var18,
      RelativeLayout var19,
      ImageView var20,
      TextView var21,
      RelativeLayout var22,
      RelativeLayout var23,
      RecyclerView var24,
      ImageView var25,
      StartsViewThree var26,
      TextView var27,
      TextView var28,
      TextView var29,
      TextView var30,
      TextView var31,
      TextView var32,
      TextView var33,
      ConstraintLayout var34,
      TextView var35,
      View var36,
      ImageView var37,
      TextView var38
   ) {
      super(var1, var2, var3);
      this.btnDialogCancel = var4;
      this.btnDialogConfirm = var5;
      this.circleBar = var6;
      this.constraintLayout2 = var7;
      this.drCircleBarShadow = var8;
      this.imageView3 = var9;
      this.ivDrQuizIcon = var10;
      this.ivQuizTimeIcon = var11;
      this.ivVoice = var12;
      this.linearLayout = var13;
      this.llCount = var14;
      this.llDesc = var15;
      this.llResult = var16;
      this.passTxt = var17;
      this.relContentResult = var18;
      this.relLoadSimple = var19;
      this.rightIcon = var20;
      this.rightTxt = var21;
      this.rlDrQuizContainer = var22;
      this.rlOkey = var23;
      this.rvQuizResult = var24;
      this.startsRule = var25;
      this.startsView = var26;
      this.tvDialogContent = var27;
      this.tvDialogTitle = var28;
      this.tvDrQuizIconPlus = var29;
      this.tvGold = var30;
      this.tvOkey = var31;
      this.tvQuizState = var32;
      this.tvResultDesc = var33;
      this.tvRight = var34;
      this.tvTime = var35;
      this.vDrFragmentQuizResultLine = var36;
      this.wrongIcon = var37;
      this.wrongTxt = var38;
   }

   public static DrFragmentQuizResultBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrFragmentQuizResultBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrFragmentQuizResultBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_fragment_quiz_result);
   }

   @NonNull
   public static DrFragmentQuizResultBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrFragmentQuizResultBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrFragmentQuizResultBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrFragmentQuizResultBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_quiz_result, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrFragmentQuizResultBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrFragmentQuizResultBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_quiz_result, null, false, var1);
   }

   @Nullable
   public String getText() {
      return this.mText;
   }

   public abstract void setText(@Nullable String var1);
}
