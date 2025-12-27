package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubDialogSegNoRoleSkipBinding extends ViewDataBinding {
   @NonNull
   public final Button btnDialogEnCommonTipsAccept;
   @NonNull
   public final Button btnDialogEnCommonTipsCancel;
   @NonNull
   public final LinearLayout llContent;
   @NonNull
   public final TextView tvDialogEnCommonTipsContent;
   @NonNull
   public final TextView tvDialogEnCommonTipsTitle;

   protected DubDialogSegNoRoleSkipBinding(Object var1, View var2, int var3, Button var4, Button var5, LinearLayout var6, TextView var7, TextView var8) {
      super(var1, var2, var3);
      this.btnDialogEnCommonTipsAccept = var4;
      this.btnDialogEnCommonTipsCancel = var5;
      this.llContent = var6;
      this.tvDialogEnCommonTipsContent = var7;
      this.tvDialogEnCommonTipsTitle = var8;
   }

   public static DubDialogSegNoRoleSkipBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubDialogSegNoRoleSkipBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubDialogSegNoRoleSkipBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_dialog_seg_no_role_skip);
   }

   @NonNull
   public static DubDialogSegNoRoleSkipBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubDialogSegNoRoleSkipBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubDialogSegNoRoleSkipBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubDialogSegNoRoleSkipBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_seg_no_role_skip, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubDialogSegNoRoleSkipBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubDialogSegNoRoleSkipBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_seg_no_role_skip, null, false, var1);
   }
}
