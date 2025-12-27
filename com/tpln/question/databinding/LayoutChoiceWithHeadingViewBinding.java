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
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.question.R;
import com.tpln.question.widget.ExamTestViewPager;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class LayoutChoiceWithHeadingViewBinding extends ViewDataBinding {
   @NonNull
   public final RoundImageView attachImg;
   @NonNull
   public final ImageView audioImg;
   @NonNull
   public final LinearLayout contentLayout;
   @NonNull
   public final RelativeLayout dragBottomLayout;
   @NonNull
   public final View dragView;
   @NonNull
   public final TextView headingTv;
   @NonNull
   public final ExamTestViewPager pager;
   @NonNull
   public final TextView questionChoiceStemTvPlaceholder;
   @NonNull
   public final RoundImageView rivHeading;
   @NonNull
   public final RelativeLayout rlExamTitle;
   @NonNull
   public final ScrollView scroll;
   @NonNull
   public final TextView stemTv;
   @NonNull
   public final RelativeLayout subLayout;
   @NonNull
   public final TextView submitTv;
   @NonNull
   public final HorizontalScrollView tabScroll;
   @NonNull
   public final LinearLayout tabsLayout;
   @NonNull
   public final View vEmpty;
   @NonNull
   public final ExamVDHLayout vdLayout;
   @NonNull
   public final ImageView writeImg;

   protected LayoutChoiceWithHeadingViewBinding(
      Object var1,
      View var2,
      int var3,
      RoundImageView var4,
      ImageView var5,
      LinearLayout var6,
      RelativeLayout var7,
      View var8,
      TextView var9,
      ExamTestViewPager var10,
      TextView var11,
      RoundImageView var12,
      RelativeLayout var13,
      ScrollView var14,
      TextView var15,
      RelativeLayout var16,
      TextView var17,
      HorizontalScrollView var18,
      LinearLayout var19,
      View var20,
      ExamVDHLayout var21,
      ImageView var22
   ) {
      super(var1, var2, var3);
      this.attachImg = var4;
      this.audioImg = var5;
      this.contentLayout = var6;
      this.dragBottomLayout = var7;
      this.dragView = var8;
      this.headingTv = var9;
      this.pager = var10;
      this.questionChoiceStemTvPlaceholder = var11;
      this.rivHeading = var12;
      this.rlExamTitle = var13;
      this.scroll = var14;
      this.stemTv = var15;
      this.subLayout = var16;
      this.submitTv = var17;
      this.tabScroll = var18;
      this.tabsLayout = var19;
      this.vEmpty = var20;
      this.vdLayout = var21;
      this.writeImg = var22;
   }

   public static LayoutChoiceWithHeadingViewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static LayoutChoiceWithHeadingViewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (LayoutChoiceWithHeadingViewBinding)ViewDataBinding.bind(var1, var0, R.layout.layout_choice_with_heading_view);
   }

   @NonNull
   public static LayoutChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static LayoutChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static LayoutChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (LayoutChoiceWithHeadingViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_choice_with_heading_view, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static LayoutChoiceWithHeadingViewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (LayoutChoiceWithHeadingViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_choice_with_heading_view, null, false, var1);
   }
}
