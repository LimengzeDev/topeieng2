package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.deepread.R;
import com.tpln.deepread.widgetremote.TagFlowLayout;

public abstract class DrViewChoiceFillMutipleBinding extends ViewDataBinding {
   @NonNull
   public final TagFlowLayout flowLayout;
   @NonNull
   public final RecyclerView recyclerView;
   @NonNull
   public final TextView tvBookName;

   protected DrViewChoiceFillMutipleBinding(Object var1, View var2, int var3, TagFlowLayout var4, RecyclerView var5, TextView var6) {
      super(var1, var2, var3);
      this.flowLayout = var4;
      this.recyclerView = var5;
      this.tvBookName = var6;
   }

   public static DrViewChoiceFillMutipleBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrViewChoiceFillMutipleBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrViewChoiceFillMutipleBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_view_choice_fill_mutiple);
   }

   @NonNull
   public static DrViewChoiceFillMutipleBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrViewChoiceFillMutipleBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrViewChoiceFillMutipleBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrViewChoiceFillMutipleBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_view_choice_fill_mutiple, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrViewChoiceFillMutipleBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrViewChoiceFillMutipleBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_view_choice_fill_mutiple, null, false, var1);
   }
}
