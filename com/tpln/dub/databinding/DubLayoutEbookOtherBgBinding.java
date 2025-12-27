package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubLayoutEbookOtherBgBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivDubOtherCorver;
   @NonNull
   public final ImageView ivTop;

   protected DubLayoutEbookOtherBgBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5) {
      super(var1, var2, var3);
      this.ivDubOtherCorver = var4;
      this.ivTop = var5;
   }

   public static DubLayoutEbookOtherBgBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubLayoutEbookOtherBgBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubLayoutEbookOtherBgBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_layout_ebook_other_bg);
   }

   @NonNull
   public static DubLayoutEbookOtherBgBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubLayoutEbookOtherBgBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubLayoutEbookOtherBgBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubLayoutEbookOtherBgBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_layout_ebook_other_bg, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubLayoutEbookOtherBgBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubLayoutEbookOtherBgBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_layout_ebook_other_bg, null, false, var1);
   }
}
