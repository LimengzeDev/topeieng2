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
import androidx.viewpager2.widget.ViewPager2;
import com.tpln.question.R;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class NsefcLayoutChoiceEtiHeadingViewBinding extends ViewDataBinding {
   @NonNull
   public final RoundImageView attachImg;
   @NonNull
   public final ImageView audioImg;
   @NonNull
   public final RelativeLayout barLayout;
   @NonNull
   public final LinearLayout contentLayout;
   @NonNull
   public final RelativeLayout dragBottomLayout;
   @NonNull
   public final View dragView;
   @NonNull
   public final TextView headingTv;
   @NonNull
   public final ViewPager2 pager;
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
   public final ExamVDHLayout vdLayout;
   @NonNull
   public final ImageView writeImg;

   protected NsefcLayoutChoiceEtiHeadingViewBinding(
      Object var1,
      View var2,
      int var3,
      RoundImageView var4,
      ImageView var5,
      RelativeLayout var6,
      LinearLayout var7,
      RelativeLayout var8,
      View var9,
      TextView var10,
      ViewPager2 var11,
      ScrollView var12,
      TextView var13,
      RelativeLayout var14,
      TextView var15,
      HorizontalScrollView var16,
      LinearLayout var17,
      ExamVDHLayout var18,
      ImageView var19
   ) {
      super(var1, var2, var3);
      this.attachImg = var4;
      this.audioImg = var5;
      this.barLayout = var6;
      this.contentLayout = var7;
      this.dragBottomLayout = var8;
      this.dragView = var9;
      this.headingTv = var10;
      this.pager = var11;
      this.scroll = var12;
      this.stemTv = var13;
      this.subLayout = var14;
      this.submitTv = var15;
      this.tabScroll = var16;
      this.tabsLayout = var17;
      this.vdLayout = var18;
      this.writeImg = var19;
   }

   public static NsefcLayoutChoiceEtiHeadingViewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static NsefcLayoutChoiceEtiHeadingViewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (NsefcLayoutChoiceEtiHeadingViewBinding)ViewDataBinding.bind(var1, var0, R.layout.nsefc_layout_choice_eti_heading_view);
   }

   @NonNull
   public static NsefcLayoutChoiceEtiHeadingViewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static NsefcLayoutChoiceEtiHeadingViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static NsefcLayoutChoiceEtiHeadingViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (NsefcLayoutChoiceEtiHeadingViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.nsefc_layout_choice_eti_heading_view, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static NsefcLayoutChoiceEtiHeadingViewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (NsefcLayoutChoiceEtiHeadingViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.nsefc_layout_choice_eti_heading_view, null, false, var1);
   }
}
