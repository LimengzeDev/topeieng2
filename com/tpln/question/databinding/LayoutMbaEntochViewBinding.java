package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.question.R;
import com.tpln.question.mba.widget.MbaWidgetDirectionsView;
import com.tpln.question.widget.ExamTestViewPager;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.question.widget.font.TimesFontTextView;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class LayoutMbaEntochViewBinding extends ViewDataBinding {
   @NonNull
   public final RoundImageView attachImg;
   @NonNull
   public final ImageView audioImg;
   @NonNull
   public final ConstraintLayout clTabTitle;
   @NonNull
   public final LinearLayout contentLayout;
   @NonNull
   public final RelativeLayout dragBottomLayout;
   @NonNull
   public final ExamTestViewPager pager;
   @NonNull
   public final TextView questionChoiceStemTvPlaceholder;
   @NonNull
   public final RoundImageView rivHeading;
   @NonNull
   public final ScrollView scroll;
   @NonNull
   public final TimesFontTextView stemTv;
   @NonNull
   public final RelativeLayout subLayout;
   @NonNull
   public final TextView submitTv;
   @NonNull
   public final HorizontalScrollView tabScroll;
   @NonNull
   public final LinearLayout tabsLayout;
   @NonNull
   public final TextView tvExamType;
   @NonNull
   public final TextView tvTotalExamNumber;
   @NonNull
   public final View vEmpty;
   @NonNull
   public final ExamVDHLayout vdLayout;
   @NonNull
   public final MbaWidgetDirectionsView widgetDirectionsView;

   protected LayoutMbaEntochViewBinding(
      Object var1,
      View var2,
      int var3,
      RoundImageView var4,
      ImageView var5,
      ConstraintLayout var6,
      LinearLayout var7,
      RelativeLayout var8,
      ExamTestViewPager var9,
      TextView var10,
      RoundImageView var11,
      ScrollView var12,
      TimesFontTextView var13,
      RelativeLayout var14,
      TextView var15,
      HorizontalScrollView var16,
      LinearLayout var17,
      TextView var18,
      TextView var19,
      View var20,
      ExamVDHLayout var21,
      MbaWidgetDirectionsView var22
   ) {
      super(var1, var2, var3);
      this.attachImg = var4;
      this.audioImg = var5;
      this.clTabTitle = var6;
      this.contentLayout = var7;
      this.dragBottomLayout = var8;
      this.pager = var9;
      this.questionChoiceStemTvPlaceholder = var10;
      this.rivHeading = var11;
      this.scroll = var12;
      this.stemTv = var13;
      this.subLayout = var14;
      this.submitTv = var15;
      this.tabScroll = var16;
      this.tabsLayout = var17;
      this.tvExamType = var18;
      this.tvTotalExamNumber = var19;
      this.vEmpty = var20;
      this.vdLayout = var21;
      this.widgetDirectionsView = var22;
   }

   public static LayoutMbaEntochViewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static LayoutMbaEntochViewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (LayoutMbaEntochViewBinding)ViewDataBinding.bind(var1, var0, R.layout.layout_mba_entoch_view);
   }

   @NonNull
   public static LayoutMbaEntochViewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static LayoutMbaEntochViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static LayoutMbaEntochViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (LayoutMbaEntochViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_mba_entoch_view, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static LayoutMbaEntochViewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (LayoutMbaEntochViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_mba_entoch_view, null, false, var1);
   }
}
