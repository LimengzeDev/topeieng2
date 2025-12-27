package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubDialogBookSkipBinding extends ViewDataBinding {
   @NonNull
   public final Button btnDialogEnCommonTipsAccept;
   @NonNull
   public final Button btnDialogEnCommonTipsCancel;
   @NonNull
   public final ImageView ivDialogEnCommonTips;
   @NonNull
   public final LinearLayout llContent;
   @NonNull
   public final TextView tvDialogEnCommonTipsContent;
   @NonNull
   public final TextView tvDialogEnCommonTipsTitle;

   protected DubDialogBookSkipBinding(
      Object var1, View var2, int var3, Button var4, Button var5, ImageView var6, LinearLayout var7, TextView var8, TextView var9
   ) {
      super(var1, var2, var3);
      this.btnDialogEnCommonTipsAccept = var4;
      this.btnDialogEnCommonTipsCancel = var5;
      this.ivDialogEnCommonTips = var6;
      this.llContent = var7;
      this.tvDialogEnCommonTipsContent = var8;
      this.tvDialogEnCommonTipsTitle = var9;
   }

   public static DubDialogBookSkipBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubDialogBookSkipBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubDialogBookSkipBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_dialog_book_skip);
   }

   @NonNull
   public static DubDialogBookSkipBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubDialogBookSkipBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubDialogBookSkipBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubDialogBookSkipBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_book_skip, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubDialogBookSkipBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubDialogBookSkipBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_book_skip, null, false, var1);
   }
}
