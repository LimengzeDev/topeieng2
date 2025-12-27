package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.dub.R;

public abstract class DubDialogFeatsBinding extends ViewDataBinding {
   @NonNull
   public final Group groupFeats;
   @NonNull
   public final Guideline guidelineTop;
   @NonNull
   public final LottieAnimationView ivLottie;
   @NonNull
   public final ConstraintLayout rootLayout;
   @NonNull
   public final TextView tvFeatsContent;
   @NonNull
   public final TextView tvFeatsProgress;
   @NonNull
   public final TextView tvFeatsTips;

   protected DubDialogFeatsBinding(
      Object var1,
      View var2,
      int var3,
      Group var4,
      Guideline var5,
      LottieAnimationView var6,
      ConstraintLayout var7,
      TextView var8,
      TextView var9,
      TextView var10
   ) {
      super(var1, var2, var3);
      this.groupFeats = var4;
      this.guidelineTop = var5;
      this.ivLottie = var6;
      this.rootLayout = var7;
      this.tvFeatsContent = var8;
      this.tvFeatsProgress = var9;
      this.tvFeatsTips = var10;
   }

   public static DubDialogFeatsBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubDialogFeatsBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubDialogFeatsBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_dialog_feats);
   }

   @NonNull
   public static DubDialogFeatsBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubDialogFeatsBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubDialogFeatsBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubDialogFeatsBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_feats, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubDialogFeatsBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubDialogFeatsBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_feats, null, false, var1);
   }
}
