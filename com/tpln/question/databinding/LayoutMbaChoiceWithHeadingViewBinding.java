package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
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

public abstract class LayoutMbaChoiceWithHeadingViewBinding extends ViewDataBinding {
   @NonNull
   public final RoundImageView attachImg;
   @NonNull
   public final ConstraintLayout clTabTitle;
   @NonNull
   public final LinearLayout contentLayout;
   @NonNull
   public final RelativeLayout dragBottomLayout;
   @NonNull
   public final View dragView;
   @NonNull
   public final ExamTestViewPager pager;
   @NonNull
   public final TextView questionChoiceStemTvPlaceholder;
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

   protected LayoutMbaChoiceWithHeadingViewBinding(
      Object var1,
      View var2,
      int var3,
      RoundImageView var4,
      ConstraintLayout var5,
      LinearLayout var6,
      RelativeLayout var7,
      View var8,
      ExamTestViewPager var9,
      TextView var10,
      ScrollView var11,
      TimesFontTextView var12,
      RelativeLayout var13,
      TextView var14,
      HorizontalScrollView var15,
      LinearLayout var16,
      TextView var17,
      TextView var18,
      View var19,
      ExamVDHLayout var20,
      MbaWidgetDirectionsView var21
   ) {
      super(var1, var2, var3);
      this.attachImg = var4;
      this.clTabTitle = var5;
      this.contentLayout = var6;
      this.dragBottomLayout = var7;
      this.dragView = var8;
      this.pager = var9;
      this.questionChoiceStemTvPlaceholder = var10;
      this.scroll = var11;
      this.stemTv = var12;
      this.subLayout = var13;
      this.submitTv = var14;
      this.tabScroll = var15;
      this.tabsLayout = var16;
      this.tvExamType = var17;
      this.tvTotalExamNumber = var18;
      this.vEmpty = var19;
      this.vdLayout = var20;
      this.widgetDirectionsView = var21;
   }

   public static LayoutMbaChoiceWithHeadingViewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static LayoutMbaChoiceWithHeadingViewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (LayoutMbaChoiceWithHeadingViewBinding)ViewDataBinding.bind(var1, var0, R.layout.layout_mba_choice_with_heading_view);
   }

   @NonNull
   public static LayoutMbaChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static LayoutMbaChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static LayoutMbaChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (LayoutMbaChoiceWithHeadingViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_mba_choice_with_heading_view, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static LayoutMbaChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (LayoutMbaChoiceWithHeadingViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_mba_choice_with_heading_view, null, false, var1);
   }
}
