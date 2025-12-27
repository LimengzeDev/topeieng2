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

public abstract class DrItemViewChoiceFillMutipleBinding extends ViewDataBinding {
   @NonNull
   public final TextView tvItemSubTitle;

   protected DrItemViewChoiceFillMutipleBinding(Object var1, View var2, int var3, TextView var4) {
      super(var1, var2, var3);
      this.tvItemSubTitle = var4;
   }

   public static DrItemViewChoiceFillMutipleBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrItemViewChoiceFillMutipleBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrItemViewChoiceFillMutipleBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_item_view_choice_fill_mutiple);
   }

   @NonNull
   public static DrItemViewChoiceFillMutipleBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrItemViewChoiceFillMutipleBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrItemViewChoiceFillMutipleBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrItemViewChoiceFillMutipleBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_view_choice_fill_mutiple, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrItemViewChoiceFillMutipleBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrItemViewChoiceFillMutipleBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_view_choice_fill_mutiple, null, false, var1);
   }
}
