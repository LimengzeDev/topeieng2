package com.tpln.deepread.databinding;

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
import com.tpln.deepread.R;

public abstract class DrDialogSelectBinding extends ViewDataBinding {
   @NonNull
   public final Button btnSelectLeft;
   @NonNull
   public final Button btnSelectRight;
   @NonNull
   public final ImageView imageView4;
   @NonNull
   public final LinearLayout llTip;
   @NonNull
   public final TextView textView2;

   protected DrDialogSelectBinding(Object var1, View var2, int var3, Button var4, Button var5, ImageView var6, LinearLayout var7, TextView var8) {
      super(var1, var2, var3);
      this.btnSelectLeft = var4;
      this.btnSelectRight = var5;
      this.imageView4 = var6;
      this.llTip = var7;
      this.textView2 = var8;
   }

   public static DrDialogSelectBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrDialogSelectBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrDialogSelectBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_dialog_select);
   }

   @NonNull
   public static DrDialogSelectBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrDialogSelectBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrDialogSelectBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrDialogSelectBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_dialog_select, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrDialogSelectBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrDialogSelectBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_dialog_select, null, false, var1);
   }
}
