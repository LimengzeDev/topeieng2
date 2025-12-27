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

public abstract class DrActivityQuizDetailBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivTitlebarRight;
   @NonNull
   public final RelativeLayout relContainer;
   @NonNull
   public final RelativeLayout relTitlebar;
   @NonNull
   public final TextView tvTitlebarRight;
   @NonNull
   public final TextView tvTitlebarTitle;
   @NonNull
   public final View viewLine;

   protected DrActivityQuizDetailBinding(
      Object var1, View var2, int var3, ImageView var4, RelativeLayout var5, RelativeLayout var6, TextView var7, TextView var8, View var9
   ) {
      super(var1, var2, var3);
      this.ivTitlebarRight = var4;
      this.relContainer = var5;
      this.relTitlebar = var6;
      this.tvTitlebarRight = var7;
      this.tvTitlebarTitle = var8;
      this.viewLine = var9;
   }

   public static DrActivityQuizDetailBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrActivityQuizDetailBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrActivityQuizDetailBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_activity_quiz_detail);
   }

   @NonNull
   public static DrActivityQuizDetailBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrActivityQuizDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrActivityQuizDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrActivityQuizDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_quiz_detail, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrActivityQuizDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrActivityQuizDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_activity_quiz_detail, null, false, var1);
   }
}
