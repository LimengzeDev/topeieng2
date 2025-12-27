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

public abstract class TitleBarTopBinding extends ViewDataBinding {
   @NonNull
   public final AppCompatImageView ivBack;
   @NonNull
   public final AppCompatImageView ivBackLine;
   @NonNull
   public final LinearLayout linearTitlebarLeft;
   @NonNull
   public final RelativeLayout rlTitle;
   @NonNull
   public final TextView tvTitle;
   @NonNull
   public final TextView tvTitleRight;

   protected TitleBarTopBinding(
      Object var1, View var2, int var3, AppCompatImageView var4, AppCompatImageView var5, LinearLayout var6, RelativeLayout var7, TextView var8, TextView var9
   ) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.ivBackLine = var5;
      this.linearTitlebarLeft = var6;
      this.rlTitle = var7;
      this.tvTitle = var8;
      this.tvTitleRight = var9;
   }

   public static TitleBarTopBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static TitleBarTopBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (TitleBarTopBinding)ViewDataBinding.bind(var1, var0, R.layout.title_bar_top);
   }

   @NonNull
   public static TitleBarTopBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static TitleBarTopBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static TitleBarTopBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (TitleBarTopBinding)ViewDataBinding.inflateInternal(var0, R.layout.title_bar_top, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static TitleBarTopBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (TitleBarTopBinding)ViewDataBinding.inflateInternal(var0, R.layout.title_bar_top, null, false, var1);
   }
}
