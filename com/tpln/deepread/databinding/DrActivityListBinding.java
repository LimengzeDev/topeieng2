package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.deepread.R;

public abstract class DrActivityListBinding extends ViewDataBinding {
   @NonNull
   public final ConstraintLayout clDrListBg;
   @NonNull
   public final ImageView ivDrOptionBack;
   @NonNull
   public final ImageView ivNetError;
   @NonNull
   public final RelativeLayout layoutDrOptionTitle;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final RecyclerView rvDrOptionList;
   @NonNull
   public final ImageView tvDrOptionLevelSelect;
   @NonNull
   public final ImageView tvDrOptionRankSelect;
   @NonNull
   public final TextView tvDrOptionTitle;
   @NonNull
   public final TextView tvErrormsg;
   @NonNull
   public final View viewDrActivityActionbar;

   protected DrActivityListBinding(
      Object var1,
      View var2,
      int var3,
      ConstraintLayout var4,
      ImageView var5,
      ImageView var6,
      RelativeLayout var7,
      LinearLayout var8,
      RecyclerView var9,
      ImageView var10,
      ImageView var11,
      TextView var12,
      TextView var13,
      View var14
   ) {
      super(var1, var2, var3);
      this.clDrListBg = var4;
      this.ivDrOptionBack = var5;
      this.ivNetError = var6;
      this.layoutDrOptionTitle = var7;
      this.llError = var8;
      this.rvDrOptionList = var9;
      this.tvDrOptionLevelSelect = var10;
      this.tvDrOptionRankSelect = var11;
      this.tvDrOptionTitle = var12;
      this.tvErrormsg = var13;
      this.viewDrActivityActionbar = var14;
   }

   public static DrActivityListBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrActivityListBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrActivityListBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_activity_list);
   }

   @NonNull
   public static DrActivityListBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrActivityListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrActivityListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrActivityListBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_list, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrActivityListBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrActivityListBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_list, null, false, var1);
   }
}
