package com.tpln.passbook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.tpln.passbook.R;

public abstract class ActivityPersonalPassbookBinding extends ViewDataBinding {
   @NonNull
   public final LinearLayout ivBack;
   @NonNull
   public final LinearLayout llCollect;
   @NonNull
   public final RecyclerView titleBtnRecyclerView;
   @NonNull
   public final ViewPager viewPager;

   protected ActivityPersonalPassbookBinding(Object var1, View var2, int var3, LinearLayout var4, LinearLayout var5, RecyclerView var6, ViewPager var7) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.llCollect = var5;
      this.titleBtnRecyclerView = var6;
      this.viewPager = var7;
   }

   public static ActivityPersonalPassbookBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ActivityPersonalPassbookBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ActivityPersonalPassbookBinding)ViewDataBinding.bind(var1, var0, R.layout.activity_personal_passbook);
   }

   @NonNull
   public static ActivityPersonalPassbookBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ActivityPersonalPassbookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ActivityPersonalPassbookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ActivityPersonalPassbookBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_personal_passbook, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ActivityPersonalPassbookBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ActivityPersonalPassbookBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_personal_passbook, null, false, var1);
   }
}
