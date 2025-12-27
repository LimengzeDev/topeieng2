package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubActivityMakeBookBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivEnd;
   @NonNull
   public final ImageView ivFavorite;
   @NonNull
   public final TextView ivMenuShow;
   @NonNull
   public final LinearLayout ivMenuShowLl;
   @NonNull
   public final ImageView ivNetError;
   @NonNull
   public final ImageView ivStart;
   @NonNull
   public final ImageView ivVolume;
   @NonNull
   public final DubLayoutTitleBinding layoutTitle;
   @NonNull
   public final LinearLayout llBookerror;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final ListView lvBook;
   @NonNull
   public final RelativeLayout rlPlay;
   @NonNull
   public final TextView tvBookerrormsg;
   @NonNull
   public final TextView tvErrormsg;

   protected DubActivityMakeBookBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ImageView var5,
      TextView var6,
      LinearLayout var7,
      ImageView var8,
      ImageView var9,
      ImageView var10,
      DubLayoutTitleBinding var11,
      LinearLayout var12,
      LinearLayout var13,
      ListView var14,
      RelativeLayout var15,
      TextView var16,
      TextView var17
   ) {
      super(var1, var2, var3);
      this.ivEnd = var4;
      this.ivFavorite = var5;
      this.ivMenuShow = var6;
      this.ivMenuShowLl = var7;
      this.ivNetError = var8;
      this.ivStart = var9;
      this.ivVolume = var10;
      this.layoutTitle = var11;
      this.llBookerror = var12;
      this.llError = var13;
      this.lvBook = var14;
      this.rlPlay = var15;
      this.tvBookerrormsg = var16;
      this.tvErrormsg = var17;
   }

   public static DubActivityMakeBookBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityMakeBookBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityMakeBookBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_make_book);
   }

   @NonNull
   public static DubActivityMakeBookBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityMakeBookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityMakeBookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityMakeBookBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_make_book, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityMakeBookBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityMakeBookBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_make_book, null, false, var1);
   }
}
