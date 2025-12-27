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

public abstract class DrViewQuizDescBinding extends ViewDataBinding {
   @NonNull
   public final TextView tvQuizDesc;
   @NonNull
   public final TextView tvTitle;

   protected DrViewQuizDescBinding(Object var1, View var2, int var3, TextView var4, TextView var5) {
      super(var1, var2, var3);
      this.tvQuizDesc = var4;
      this.tvTitle = var5;
   }

   public static DrViewQuizDescBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrViewQuizDescBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrViewQuizDescBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_view_quiz_desc);
   }

   @NonNull
   public static DrViewQuizDescBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrViewQuizDescBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrViewQuizDescBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrViewQuizDescBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_view_quiz_desc, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrViewQuizDescBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrViewQuizDescBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_view_quiz_desc, null, false, var1);
   }
}
