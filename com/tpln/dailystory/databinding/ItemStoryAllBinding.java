package com.tpln.dailystory.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dailystory.R;

public abstract class ItemStoryAllBinding extends ViewDataBinding {
   @NonNull
   public final AppCompatImageView ivPoint;
   @NonNull
   public final LinearLayout llListenAndSee;
   @NonNull
   public final LinearLayout llPlay;
   @NonNull
   public final RelativeLayout rlStoryCard;
   @NonNull
   public final TextView tvBottomPoint;
   @NonNull
   public final TextView tvBottomPoint2;
   @NonNull
   public final TextView tvContent;
   @NonNull
   public final TextView tvDate;
   @NonNull
   public final TextView tvMask;
   @NonNull
   public final TextView tvMp3Time;
   @NonNull
   public final TextView tvShowText;
   @NonNull
   public final TextView tvShowTextOnly;
   @NonNull
   public final TextView tvTitle;
   @NonNull
   public final TextView tvTopPoint;

   protected ItemStoryAllBinding(
      Object var1,
      View var2,
      int var3,
      AppCompatImageView var4,
      LinearLayout var5,
      LinearLayout var6,
      RelativeLayout var7,
      TextView var8,
      TextView var9,
      TextView var10,
      TextView var11,
      TextView var12,
      TextView var13,
      TextView var14,
      TextView var15,
      TextView var16,
      TextView var17
   ) {
      super(var1, var2, var3);
      this.ivPoint = var4;
      this.llListenAndSee = var5;
      this.llPlay = var6;
      this.rlStoryCard = var7;
      this.tvBottomPoint = var8;
      this.tvBottomPoint2 = var9;
      this.tvContent = var10;
      this.tvDate = var11;
      this.tvMask = var12;
      this.tvMp3Time = var13;
      this.tvShowText = var14;
      this.tvShowTextOnly = var15;
      this.tvTitle = var16;
      this.tvTopPoint = var17;
   }

   public static ItemStoryAllBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ItemStoryAllBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ItemStoryAllBinding)ViewDataBinding.bind(var1, var0, R.layout.item_story_all);
   }

   @NonNull
   public static ItemStoryAllBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ItemStoryAllBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ItemStoryAllBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ItemStoryAllBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_story_all, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ItemStoryAllBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ItemStoryAllBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_story_all, null, false, var1);
   }
}
