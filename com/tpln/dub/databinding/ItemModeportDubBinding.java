package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class ItemModeportDubBinding extends ViewDataBinding {
   @NonNull
   public final TextView btnModePortName;
   @NonNull
   public final LinearLayout relItemContent;

   protected ItemModeportDubBinding(Object var1, View var2, int var3, TextView var4, LinearLayout var5) {
      super(var1, var2, var3);
      this.btnModePortName = var4;
      this.relItemContent = var5;
   }

   public static ItemModeportDubBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ItemModeportDubBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ItemModeportDubBinding)ViewDataBinding.bind(var1, var0, R.layout.item_modeport_dub);
   }

   @NonNull
   public static ItemModeportDubBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ItemModeportDubBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ItemModeportDubBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ItemModeportDubBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_modeport_dub, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ItemModeportDubBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ItemModeportDubBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_modeport_dub, null, false, var1);
   }
}
