package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.deepread.R;

public abstract class ChoiceResultViewBinding extends ViewDataBinding {
   @NonNull
   public final RecyclerView recyclerView;

   protected ChoiceResultViewBinding(Object var1, View var2, int var3, RecyclerView var4) {
      super(var1, var2, var3);
      this.recyclerView = var4;
   }

   public static ChoiceResultViewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ChoiceResultViewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ChoiceResultViewBinding)ViewDataBinding.bind(var1, var0, R.layout.choice_result_view);
   }

   @NonNull
   public static ChoiceResultViewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ChoiceResultViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ChoiceResultViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ChoiceResultViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.choice_result_view, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ChoiceResultViewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ChoiceResultViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.choice_result_view, null, false, var1);
   }
}
