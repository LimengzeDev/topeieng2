package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubActivityEbookDetailBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivNetError;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final LinearLayout llTitle;
   @NonNull
   public final RelativeLayout rootLayout;
   @NonNull
   public final TextView tvErrormsg;

   protected DubActivityEbookDetailBinding(
      Object var1, View var2, int var3, ImageView var4, LinearLayout var5, LinearLayout var6, RelativeLayout var7, TextView var8
   ) {
      super(var1, var2, var3);
      this.ivNetError = var4;
      this.llError = var5;
      this.llTitle = var6;
      this.rootLayout = var7;
      this.tvErrormsg = var8;
   }

   public static DubActivityEbookDetailBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityEbookDetailBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityEbookDetailBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_ebook_detail);
   }

   @NonNull
   public static DubActivityEbookDetailBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityEbookDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityEbookDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityEbookDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_ebook_detail, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityEbookDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityEbookDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_ebook_detail, null, false, var1);
   }
}
