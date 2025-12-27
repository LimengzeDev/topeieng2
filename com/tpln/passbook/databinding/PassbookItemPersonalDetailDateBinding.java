package com.tpln.passbook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.passbook.R;

public abstract class PassbookItemPersonalDetailDateBinding extends ViewDataBinding {
   @NonNull
   public final FrameLayout fragmeAllowRight;
   @NonNull
   public final LinearLayout llItemContent;
   @NonNull
   public final TextView tvRowValue0;
   @NonNull
   public final TextView tvRowValue1;
   @NonNull
   public final TextView tvRowValue2;
   @NonNull
   public final TextView tvRowValue3;
   @NonNull
   public final TextView tvRowValue4;

   protected PassbookItemPersonalDetailDateBinding(
      Object var1, View var2, int var3, FrameLayout var4, LinearLayout var5, TextView var6, TextView var7, TextView var8, TextView var9, TextView var10
   ) {
      super(var1, var2, var3);
      this.fragmeAllowRight = var4;
      this.llItemContent = var5;
      this.tvRowValue0 = var6;
      this.tvRowValue1 = var7;
      this.tvRowValue2 = var8;
      this.tvRowValue3 = var9;
      this.tvRowValue4 = var10;
   }

   public static PassbookItemPersonalDetailDateBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static PassbookItemPersonalDetailDateBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (PassbookItemPersonalDetailDateBinding)ViewDataBinding.bind(var1, var0, R.layout.passbook_item_personal_detail_date);
   }

   @NonNull
   public static PassbookItemPersonalDetailDateBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static PassbookItemPersonalDetailDateBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static PassbookItemPersonalDetailDateBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (PassbookItemPersonalDetailDateBinding)ViewDataBinding.inflateInternal(var0, R.layout.passbook_item_personal_detail_date, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static PassbookItemPersonalDetailDateBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (PassbookItemPersonalDetailDateBinding)ViewDataBinding.inflateInternal(var0, R.layout.passbook_item_personal_detail_date, null, false, var1);
   }
}
