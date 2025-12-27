package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class DrItemChoiceFillBinding extends ViewDataBinding {
   @NonNull
   public final TextView tvChoiceTag;

   protected DrItemChoiceFillBinding(Object var1, View var2, int var3, TextView var4) {
      super(var1, var2, var3);
      this.tvChoiceTag = var4;
   }

   public static DrItemChoiceFillBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrItemChoiceFillBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrItemChoiceFillBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_item_choice_fill);
   }

   @NonNull
   public static DrItemChoiceFillBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrItemChoiceFillBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrItemChoiceFillBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrItemChoiceFillBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_choice_fill, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrItemChoiceFillBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrItemChoiceFillBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_choice_fill, null, false, var1);
   }
}
