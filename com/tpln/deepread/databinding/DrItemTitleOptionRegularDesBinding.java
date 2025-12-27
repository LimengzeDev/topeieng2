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

public abstract class DrItemTitleOptionRegularDesBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivOptionRegularIcon;
   @NonNull
   public final TextView tvOptionRegularContent;
   @NonNull
   public final TextView tvOptionRegularTitle;

   protected DrItemTitleOptionRegularDesBinding(Object var1, View var2, int var3, ImageView var4, TextView var5, TextView var6) {
      super(var1, var2, var3);
      this.ivOptionRegularIcon = var4;
      this.tvOptionRegularContent = var5;
      this.tvOptionRegularTitle = var6;
   }

   public static DrItemTitleOptionRegularDesBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrItemTitleOptionRegularDesBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrItemTitleOptionRegularDesBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_item_title_option_regular_des);
   }

   @NonNull
   public static DrItemTitleOptionRegularDesBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrItemTitleOptionRegularDesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrItemTitleOptionRegularDesBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrItemTitleOptionRegularDesBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_title_option_regular_des, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrItemTitleOptionRegularDesBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrItemTitleOptionRegularDesBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_title_option_regular_des, null, false, var1);
   }
}
