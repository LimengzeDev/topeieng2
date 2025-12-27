package com.tpln.passbook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.passbook.R;

public abstract class ItemStudentTotalListPassbookBinding extends ViewDataBinding {
   @NonNull
   public final TextView itemStudentTotalListTvLine;
   @NonNull
   public final TextView itemStudentTotalListTvName;

   protected ItemStudentTotalListPassbookBinding(Object var1, View var2, int var3, TextView var4, TextView var5) {
      super(var1, var2, var3);
      this.itemStudentTotalListTvLine = var4;
      this.itemStudentTotalListTvName = var5;
   }

   public static ItemStudentTotalListPassbookBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ItemStudentTotalListPassbookBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ItemStudentTotalListPassbookBinding)ViewDataBinding.bind(var1, var0, R.layout.item_student_total_list_passbook);
   }

   @NonNull
   public static ItemStudentTotalListPassbookBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ItemStudentTotalListPassbookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ItemStudentTotalListPassbookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ItemStudentTotalListPassbookBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_student_total_list_passbook, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ItemStudentTotalListPassbookBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ItemStudentTotalListPassbookBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_student_total_list_passbook, null, false, var1);
   }
}
