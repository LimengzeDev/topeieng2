package com.tpln.mvvm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.mvvm.R;

public abstract class ActivityControllOldChineseBinding extends ViewDataBinding {
   @NonNull
   public final LinearLayout content;
   @NonNull
   public final TextView des;
   @NonNull
   public final TextView ok;
   @NonNull
   public final TextView title;

   protected ActivityControllOldChineseBinding(Object var1, View var2, int var3, LinearLayout var4, TextView var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.content = var4;
      this.des = var5;
      this.ok = var6;
      this.title = var7;
   }

   public static ActivityControllOldChineseBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ActivityControllOldChineseBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ActivityControllOldChineseBinding)ViewDataBinding.bind(var1, var0, R.layout.activity_controll_old_chinese);
   }

   @NonNull
   public static ActivityControllOldChineseBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ActivityControllOldChineseBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ActivityControllOldChineseBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ActivityControllOldChineseBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_controll_old_chinese, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ActivityControllOldChineseBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ActivityControllOldChineseBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_controll_old_chinese, null, false, var1);
   }
}
