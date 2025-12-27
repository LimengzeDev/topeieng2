package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.tpln.deepread.R;
import com.tpln.deepread.view.roundview.RoundedImageView;

public abstract class DrFragmentOptionRankBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivDrOptionRankCard;
   @NonNull
   public final ImageView ivDrOptionRankClose;
   @NonNull
   public final ImageView ivDrOptionRankPrompt;
   @NonNull
   public final RelativeLayout llDrOptionRankSelf;
   @NonNull
   public final SmartRefreshLayout refreshLayoutOptionRank;
   @NonNull
   public final RoundedImageView rvDrOptionRankAvatar;
   @NonNull
   public final RecyclerView rvDrOptionRankList;
   @NonNull
   public final LottieAnimationView selfAnimLottie;
   @NonNull
   public final TextView tvDrOptionRankIndex;
   @NonNull
   public final TextView tvDrOptionRankName;
   @NonNull
   public final TextView tvDrOptionRankNum;

   protected DrFragmentOptionRankBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ImageView var5,
      ImageView var6,
      RelativeLayout var7,
      SmartRefreshLayout var8,
      RoundedImageView var9,
      RecyclerView var10,
      LottieAnimationView var11,
      TextView var12,
      TextView var13,
      TextView var14
   ) {
      super(var1, var2, var3);
      this.ivDrOptionRankCard = var4;
      this.ivDrOptionRankClose = var5;
      this.ivDrOptionRankPrompt = var6;
      this.llDrOptionRankSelf = var7;
      this.refreshLayoutOptionRank = var8;
      this.rvDrOptionRankAvatar = var9;
      this.rvDrOptionRankList = var10;
      this.selfAnimLottie = var11;
      this.tvDrOptionRankIndex = var12;
      this.tvDrOptionRankName = var13;
      this.tvDrOptionRankNum = var14;
   }

   public static DrFragmentOptionRankBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrFragmentOptionRankBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrFragmentOptionRankBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_fragment_option_rank);
   }

   @NonNull
   public static DrFragmentOptionRankBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrFragmentOptionRankBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrFragmentOptionRankBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrFragmentOptionRankBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_option_rank, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrFragmentOptionRankBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrFragmentOptionRankBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_option_rank, null, false, var1);
   }
}
