package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;
import com.tpln.dub.widget.NoScrollViewPager;
import com.tpln.dub.widget.PagerSlidingTabStrip;

public abstract class DubFragmentEbookListBinding extends ViewDataBinding {
   @NonNull
   public final PagerSlidingTabStrip PagerSlidingTab;
   @NonNull
   public final NoScrollViewPager viewpager;

   protected DubFragmentEbookListBinding(Object var1, View var2, int var3, PagerSlidingTabStrip var4, NoScrollViewPager var5) {
      super(var1, var2, var3);
      this.PagerSlidingTab = var4;
      this.viewpager = var5;
   }

   public static DubFragmentEbookListBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubFragmentEbookListBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubFragmentEbookListBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_fragment_ebook_list);
   }

   @NonNull
   public static DubFragmentEbookListBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubFragmentEbookListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubFragmentEbookListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubFragmentEbookListBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_fragment_ebook_list, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubFragmentEbookListBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubFragmentEbookListBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_fragment_ebook_list, null, false, var1);
   }
}
