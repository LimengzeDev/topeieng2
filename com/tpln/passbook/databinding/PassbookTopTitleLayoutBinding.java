package com.tpln.passbook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.passbook.R;

public abstract class PassbookTopTitleLayoutBinding extends ViewDataBinding {
   @NonNull
   public final TextView itemPersonInfoTvName;
   @Bindable
   protected OnClickListener mListener;

   protected PassbookTopTitleLayoutBinding(Object var1, View var2, int var3, TextView var4) {
      super(var1, var2, var3);
      this.itemPersonInfoTvName = var4;
   }

   public static PassbookTopTitleLayoutBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static PassbookTopTitleLayoutBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (PassbookTopTitleLayoutBinding)ViewDataBinding.bind(var1, var0, R.layout.passbook_top_title_layout);
   }

   @NonNull
   public static PassbookTopTitleLayoutBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static PassbookTopTitleLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static PassbookTopTitleLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (PassbookTopTitleLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.passbook_top_title_layout, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static PassbookTopTitleLayoutBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (PassbookTopTitleLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.passbook_top_title_layout, null, false, var1);
   }

   @Nullable
   public OnClickListener getListener() {
      return this.mListener;
   }

   public abstract void setListener(@Nullable OnClickListener var1);
}
