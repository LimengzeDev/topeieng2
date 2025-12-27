package com.tpln.passbook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.passbook.R;

public abstract class PassbookItemRealexamDateBinding extends ViewDataBinding {
   @NonNull
   public final LinearLayout llItemContent;
   @NonNull
   public final TextView tvRowValue0;
   @NonNull
   public final TextView tvRowValue1;
   @NonNull
   public final TextView tvRowValue2;

   protected PassbookItemRealexamDateBinding(Object var1, View var2, int var3, LinearLayout var4, TextView var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.llItemContent = var4;
      this.tvRowValue0 = var5;
      this.tvRowValue1 = var6;
      this.tvRowValue2 = var7;
   }

   public static PassbookItemRealexamDateBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static PassbookItemRealexamDateBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (PassbookItemRealexamDateBinding)ViewDataBinding.bind(var1, var0, R.layout.passbook_item_realexam_date);
   }

   @NonNull
   public static PassbookItemRealexamDateBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static PassbookItemRealexamDateBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static PassbookItemRealexamDateBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (PassbookItemRealexamDateBinding)ViewDataBinding.inflateInternal(var0, R.layout.passbook_item_realexam_date, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static PassbookItemRealexamDateBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (PassbookItemRealexamDateBinding)ViewDataBinding.inflateInternal(var0, R.layout.passbook_item_realexam_date, null, false, var1);
   }
}
