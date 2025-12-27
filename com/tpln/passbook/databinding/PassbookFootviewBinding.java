package com.tpln.passbook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.passbook.R;

public abstract class PassbookFootviewBinding extends ViewDataBinding {
   @NonNull
   public final LinearLayout llContent;
   @NonNull
   public final ProgressBar progress;
   @NonNull
   public final TextView tips;

   protected PassbookFootviewBinding(Object var1, View var2, int var3, LinearLayout var4, ProgressBar var5, TextView var6) {
      super(var1, var2, var3);
      this.llContent = var4;
      this.progress = var5;
      this.tips = var6;
   }

   public static PassbookFootviewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static PassbookFootviewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (PassbookFootviewBinding)ViewDataBinding.bind(var1, var0, R.layout.passbook_footview);
   }

   @NonNull
   public static PassbookFootviewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static PassbookFootviewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static PassbookFootviewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (PassbookFootviewBinding)ViewDataBinding.inflateInternal(var0, R.layout.passbook_footview, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static PassbookFootviewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (PassbookFootviewBinding)ViewDataBinding.inflateInternal(var0, R.layout.passbook_footview, null, false, var1);
   }
}
