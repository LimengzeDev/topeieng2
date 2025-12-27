package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.question.R;
import com.tpln.question.view.nodrag.ImageTextNoScrollView;

public abstract class NsefcAnalysisLayoutBinding extends ViewDataBinding {
   @NonNull
   public final ImageTextNoScrollView itvBottomContext;
   @NonNull
   public final ConstraintLayout llAnswer;
   @NonNull
   public final LinearLayout llInspirations;
   @NonNull
   public final LinearLayout llSilkBag;
   @NonNull
   public final TextView tvAnswerKey;
   @NonNull
   public final TextView tvSilkBag;
   @NonNull
   public final View vAnswerKeyTag;
   @NonNull
   public final View vSilkBagTag;

   protected NsefcAnalysisLayoutBinding(
      Object var1,
      View var2,
      int var3,
      ImageTextNoScrollView var4,
      ConstraintLayout var5,
      LinearLayout var6,
      LinearLayout var7,
      TextView var8,
      TextView var9,
      View var10,
      View var11
   ) {
      super(var1, var2, var3);
      this.itvBottomContext = var4;
      this.llAnswer = var5;
      this.llInspirations = var6;
      this.llSilkBag = var7;
      this.tvAnswerKey = var8;
      this.tvSilkBag = var9;
      this.vAnswerKeyTag = var10;
      this.vSilkBagTag = var11;
   }

   public static NsefcAnalysisLayoutBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static NsefcAnalysisLayoutBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (NsefcAnalysisLayoutBinding)ViewDataBinding.bind(var1, var0, R.layout.nsefc_analysis_layout);
   }

   @NonNull
   public static NsefcAnalysisLayoutBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static NsefcAnalysisLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static NsefcAnalysisLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (NsefcAnalysisLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.nsefc_analysis_layout, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static NsefcAnalysisLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (NsefcAnalysisLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.nsefc_analysis_layout, null, false, var1);
   }
}
