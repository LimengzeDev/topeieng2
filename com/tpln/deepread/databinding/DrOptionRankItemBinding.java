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
import com.tpln.deepread.R;
import com.tpln.deepread.view.roundview.RoundedImageView;

public abstract class DrOptionRankItemBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivDrOptionRankIndex;
   @NonNull
   public final RelativeLayout llDrOptionRankSelf;
   @NonNull
   public final RoundedImageView rvDrOptionRankAvatar;
   @NonNull
   public final TextView tvDrOptionRankIndex;
   @NonNull
   public final TextView tvDrOptionRankName;
   @NonNull
   public final TextView tvDrOptionRankNum;

   protected DrOptionRankItemBinding(
      Object var1, View var2, int var3, ImageView var4, RelativeLayout var5, RoundedImageView var6, TextView var7, TextView var8, TextView var9
   ) {
      super(var1, var2, var3);
      this.ivDrOptionRankIndex = var4;
      this.llDrOptionRankSelf = var5;
      this.rvDrOptionRankAvatar = var6;
      this.tvDrOptionRankIndex = var7;
      this.tvDrOptionRankName = var8;
      this.tvDrOptionRankNum = var9;
   }

   public static DrOptionRankItemBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrOptionRankItemBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrOptionRankItemBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_option_rank_item);
   }

   @NonNull
   public static DrOptionRankItemBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrOptionRankItemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrOptionRankItemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrOptionRankItemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_option_rank_item, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrOptionRankItemBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrOptionRankItemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_option_rank_item, null, false, var1);
   }
}
