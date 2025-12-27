package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;
import com.tpln.deepread.bean.BookState;

public abstract class DrItemLevelBookBinding extends ViewDataBinding {
   @NonNull
   public final LinearLayout ll;
   @Bindable
   protected BookState mBookstate;
   @NonNull
   public final TextView tvLevelBook;
   @NonNull
   public final TextView tvLevelRate;

   protected DrItemLevelBookBinding(Object var1, View var2, int var3, LinearLayout var4, TextView var5, TextView var6) {
      super(var1, var2, var3);
      this.ll = var4;
      this.tvLevelBook = var5;
      this.tvLevelRate = var6;
   }

   public static DrItemLevelBookBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrItemLevelBookBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrItemLevelBookBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_item_level_book);
   }

   @NonNull
   public static DrItemLevelBookBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrItemLevelBookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrItemLevelBookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrItemLevelBookBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_level_book, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrItemLevelBookBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrItemLevelBookBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_level_book, null, false, var1);
   }

   @Nullable
   public BookState getBookstate() {
      return this.mBookstate;
   }

   public abstract void setBookstate(@Nullable BookState var1);
}
