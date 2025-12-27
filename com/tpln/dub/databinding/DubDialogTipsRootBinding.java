package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;
import com.tpln.dub.view.DialogBaseView;

public abstract class DubDialogTipsRootBinding extends ViewDataBinding {
   @NonNull
   public final DialogBaseView llDialogEnCommonTipsRoot;

   protected DubDialogTipsRootBinding(Object var1, View var2, int var3, DialogBaseView var4) {
      super(var1, var2, var3);
      this.llDialogEnCommonTipsRoot = var4;
   }

   public static DubDialogTipsRootBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubDialogTipsRootBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubDialogTipsRootBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_dialog_tips_root);
   }

   @NonNull
   public static DubDialogTipsRootBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubDialogTipsRootBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubDialogTipsRootBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubDialogTipsRootBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_tips_root, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubDialogTipsRootBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubDialogTipsRootBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_tips_root, null, false, var1);
   }
}
