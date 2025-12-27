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

public abstract class DubLayoutEbookBgBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivIpeiyinOwnCorverCustom;
   @NonNull
   public final ImageView ivIpeiyinOwnCorverDefault;

   protected DubLayoutEbookBgBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5) {
      super(var1, var2, var3);
      this.ivIpeiyinOwnCorverCustom = var4;
      this.ivIpeiyinOwnCorverDefault = var5;
   }

   public static DubLayoutEbookBgBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubLayoutEbookBgBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubLayoutEbookBgBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_layout_ebook_bg);
   }

   @NonNull
   public static DubLayoutEbookBgBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubLayoutEbookBgBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubLayoutEbookBgBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubLayoutEbookBgBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_layout_ebook_bg, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubLayoutEbookBgBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubLayoutEbookBgBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_layout_ebook_bg, null, false, var1);
   }
}
