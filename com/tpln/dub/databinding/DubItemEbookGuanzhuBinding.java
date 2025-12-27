package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubItemEbookGuanzhuBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivPhoto;
   @NonNull
   public final LinearLayout ivPhoto1;
   @NonNull
   public final TextView tvFansNum;
   @NonNull
   public final TextView tvGuanzhu;
   @NonNull
   public final TextView tvName;
   @NonNull
   public final TextView tvSchool;
   @NonNull
   public final TextView tvTotalNum;

   protected DubItemEbookGuanzhuBinding(
      Object var1, View var2, int var3, ImageView var4, LinearLayout var5, TextView var6, TextView var7, TextView var8, TextView var9, TextView var10
   ) {
      super(var1, var2, var3);
      this.ivPhoto = var4;
      this.ivPhoto1 = var5;
      this.tvFansNum = var6;
      this.tvGuanzhu = var7;
      this.tvName = var8;
      this.tvSchool = var9;
      this.tvTotalNum = var10;
   }

   public static DubItemEbookGuanzhuBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubItemEbookGuanzhuBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubItemEbookGuanzhuBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_item_ebook_guanzhu);
   }

   @NonNull
   public static DubItemEbookGuanzhuBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubItemEbookGuanzhuBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubItemEbookGuanzhuBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubItemEbookGuanzhuBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_item_ebook_guanzhu, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubItemEbookGuanzhuBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubItemEbookGuanzhuBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_item_ebook_guanzhu, null, false, var1);
   }
}
