package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubFragmentEbookListDetailBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivNetError;
   @NonNull
   public final ListView listview;
   @NonNull
   public final LinearLayout llEmpty;
   @NonNull
   public final LinearLayout llEmptySmall;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final TextView tvEmptymsg;
   @NonNull
   public final TextView tvEmptymsgSmall;
   @NonNull
   public final TextView tvErrormsg;

   protected DubFragmentEbookListDetailBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ListView var5,
      LinearLayout var6,
      LinearLayout var7,
      LinearLayout var8,
      TextView var9,
      TextView var10,
      TextView var11
   ) {
      super(var1, var2, var3);
      this.ivNetError = var4;
      this.listview = var5;
      this.llEmpty = var6;
      this.llEmptySmall = var7;
      this.llError = var8;
      this.tvEmptymsg = var9;
      this.tvEmptymsgSmall = var10;
      this.tvErrormsg = var11;
   }

   public static DubFragmentEbookListDetailBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubFragmentEbookListDetailBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubFragmentEbookListDetailBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_fragment_ebook_list_detail);
   }

   @NonNull
   public static DubFragmentEbookListDetailBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubFragmentEbookListDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubFragmentEbookListDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubFragmentEbookListDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_fragment_ebook_list_detail, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubFragmentEbookListDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubFragmentEbookListDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_fragment_ebook_list_detail, null, false, var1);
   }
}
