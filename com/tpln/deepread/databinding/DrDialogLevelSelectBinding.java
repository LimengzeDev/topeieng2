package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.deepread.R;

public abstract class DrDialogLevelSelectBinding extends ViewDataBinding {
   @NonNull
   public final View leftView;
   @NonNull
   public final View rightView;
   @NonNull
   public final RecyclerView rvDrLevelBook;
   @NonNull
   public final RecyclerView rvDrLevelTotal;
   @NonNull
   public final RecyclerView rvDrLevelUnit;
   @NonNull
   public final ConstraintLayout selectLayout;
   @NonNull
   public final RelativeLayout titleLayout;
   @NonNull
   public final TextView tvCancel;
   @NonNull
   public final TextView tvSure;
   @NonNull
   public final TextView tvTitle;

   protected DrDialogLevelSelectBinding(
      Object var1,
      View var2,
      int var3,
      View var4,
      View var5,
      RecyclerView var6,
      RecyclerView var7,
      RecyclerView var8,
      ConstraintLayout var9,
      RelativeLayout var10,
      TextView var11,
      TextView var12,
      TextView var13
   ) {
      super(var1, var2, var3);
      this.leftView = var4;
      this.rightView = var5;
      this.rvDrLevelBook = var6;
      this.rvDrLevelTotal = var7;
      this.rvDrLevelUnit = var8;
      this.selectLayout = var9;
      this.titleLayout = var10;
      this.tvCancel = var11;
      this.tvSure = var12;
      this.tvTitle = var13;
   }

   public static DrDialogLevelSelectBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrDialogLevelSelectBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrDialogLevelSelectBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_dialog_level_select);
   }

   @NonNull
   public static DrDialogLevelSelectBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrDialogLevelSelectBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrDialogLevelSelectBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrDialogLevelSelectBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_dialog_level_select, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrDialogLevelSelectBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrDialogLevelSelectBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_dialog_level_select, null, false, var1);
   }
}
