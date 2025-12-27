package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class ChoiceItemTextBinding extends ViewDataBinding {
   @NonNull
   public final LinearLayout llChoiceText;
   @NonNull
   public final TextView tvSelection;
   @NonNull
   public final TextView tvText;

   protected ChoiceItemTextBinding(Object var1, View var2, int var3, LinearLayout var4, TextView var5, TextView var6) {
      super(var1, var2, var3);
      this.llChoiceText = var4;
      this.tvSelection = var5;
      this.tvText = var6;
   }

   public static ChoiceItemTextBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ChoiceItemTextBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ChoiceItemTextBinding)ViewDataBinding.bind(var1, var0, R.layout.choice_item_text);
   }

   @NonNull
   public static ChoiceItemTextBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ChoiceItemTextBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ChoiceItemTextBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ChoiceItemTextBinding)ViewDataBinding.inflateInternal(var0, R.layout.choice_item_text, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ChoiceItemTextBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ChoiceItemTextBinding)ViewDataBinding.inflateInternal(var0, R.layout.choice_item_text, null, false, var1);
   }
}
