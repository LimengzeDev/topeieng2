package com.tpln.classword.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.R;
import com.tpln.classwork.grindears.MaxLimitRecyclerView;

public abstract class DialogHomeworkHomeBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivCloseDialogHomework;
   @NonNull
   public final ImageView ivIHead;
   @NonNull
   public final ImageView ivWork;
   @NonNull
   public final LinearLayout llContent;
   @NonNull
   public final LinearLayout llInner;
   @NonNull
   public final MaxLimitRecyclerView rvHomework;
   @NonNull
   public final TextView tvTitleTotal;

   protected DialogHomeworkHomeBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ImageView var5,
      ImageView var6,
      LinearLayout var7,
      LinearLayout var8,
      MaxLimitRecyclerView var9,
      TextView var10
   ) {
      super(var1, var2, var3);
      this.ivCloseDialogHomework = var4;
      this.ivIHead = var5;
      this.ivWork = var6;
      this.llContent = var7;
      this.llInner = var8;
      this.rvHomework = var9;
      this.tvTitleTotal = var10;
   }

   public static DialogHomeworkHomeBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DialogHomeworkHomeBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DialogHomeworkHomeBinding)ViewDataBinding.bind(var1, var0, R.layout.dialog_homework_home);
   }

   @NonNull
   public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DialogHomeworkHomeBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_homework_home, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DialogHomeworkHomeBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_homework_home, null, false, var1);
   }
}
