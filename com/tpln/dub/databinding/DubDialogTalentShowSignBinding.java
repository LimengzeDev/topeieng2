package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubDialogTalentShowSignBinding extends ViewDataBinding {
   @NonNull
   public final TextView textDialogTitle;
   @NonNull
   public final TextView textKnow;

   protected DubDialogTalentShowSignBinding(Object var1, View var2, int var3, TextView var4, TextView var5) {
      super(var1, var2, var3);
      this.textDialogTitle = var4;
      this.textKnow = var5;
   }

   public static DubDialogTalentShowSignBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubDialogTalentShowSignBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubDialogTalentShowSignBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_dialog_talent_show_sign);
   }

   @NonNull
   public static DubDialogTalentShowSignBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubDialogTalentShowSignBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubDialogTalentShowSignBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubDialogTalentShowSignBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_talent_show_sign, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubDialogTalentShowSignBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubDialogTalentShowSignBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_dialog_talent_show_sign, null, false, var1);
   }
}
