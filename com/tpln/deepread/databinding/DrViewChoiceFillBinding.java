package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;
import com.tpln.deepread.widgetremote.TagFlowLayout;

public abstract class DrViewChoiceFillBinding extends ViewDataBinding {
   @NonNull
   public final TagFlowLayout flowLayout;
   @NonNull
   public final ImageView ivCover;
   @NonNull
   public final ImageView ivFillClose;
   @NonNull
   public final TextView tvBookName;
   @NonNull
   public final TextView tvSubTitle;

   protected DrViewChoiceFillBinding(Object var1, View var2, int var3, TagFlowLayout var4, ImageView var5, ImageView var6, TextView var7, TextView var8) {
      super(var1, var2, var3);
      this.flowLayout = var4;
      this.ivCover = var5;
      this.ivFillClose = var6;
      this.tvBookName = var7;
      this.tvSubTitle = var8;
   }

   public static DrViewChoiceFillBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrViewChoiceFillBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrViewChoiceFillBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_view_choice_fill);
   }

   @NonNull
   public static DrViewChoiceFillBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrViewChoiceFillBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrViewChoiceFillBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrViewChoiceFillBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_view_choice_fill, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrViewChoiceFillBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrViewChoiceFillBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_view_choice_fill, null, false, var1);
   }
}
