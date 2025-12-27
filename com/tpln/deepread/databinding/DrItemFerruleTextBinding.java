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

public abstract class DrItemFerruleTextBinding extends ViewDataBinding {
   @NonNull
   public final TextView tvWord;

   protected DrItemFerruleTextBinding(Object var1, View var2, int var3, TextView var4) {
      super(var1, var2, var3);
      this.tvWord = var4;
   }

   public static DrItemFerruleTextBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrItemFerruleTextBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrItemFerruleTextBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_item_ferrule_text);
   }

   @NonNull
   public static DrItemFerruleTextBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrItemFerruleTextBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrItemFerruleTextBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrItemFerruleTextBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_ferrule_text, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrItemFerruleTextBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrItemFerruleTextBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_ferrule_text, null, false, var1);
   }
}
