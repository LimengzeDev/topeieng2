package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;
import com.tpln.dub.view.PeiYinTabView;

public abstract class DubFragmentEbookTabBinding extends ViewDataBinding {
   @NonNull
   public final FrameLayout flTabContent;
   @NonNull
   public final PeiYinTabView ipvTabTitle;

   protected DubFragmentEbookTabBinding(Object var1, View var2, int var3, FrameLayout var4, PeiYinTabView var5) {
      super(var1, var2, var3);
      this.flTabContent = var4;
      this.ipvTabTitle = var5;
   }

   public static DubFragmentEbookTabBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubFragmentEbookTabBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubFragmentEbookTabBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_fragment_ebook_tab);
   }

   @NonNull
   public static DubFragmentEbookTabBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubFragmentEbookTabBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubFragmentEbookTabBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubFragmentEbookTabBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_fragment_ebook_tab, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubFragmentEbookTabBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubFragmentEbookTabBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_fragment_ebook_tab, null, false, var1);
   }
}
