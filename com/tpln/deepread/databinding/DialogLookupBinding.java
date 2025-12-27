package com.tpln.deepread.databinding;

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
import com.tpln.deepread.R;

public abstract class DialogLookupBinding extends ViewDataBinding {
   @NonNull
   public final TextView errorText;
   @NonNull
   public final RelativeLayout layoutContent;
   @NonNull
   public final ListView layoutListview;
   @NonNull
   public final ImageView loadingImg;
   @NonNull
   public final LinearLayout loadingLayout;
   @NonNull
   public final TextView loadingText;
   @NonNull
   public final LinearLayout lookupLayoutCancel;

   protected DialogLookupBinding(
      Object var1, View var2, int var3, TextView var4, RelativeLayout var5, ListView var6, ImageView var7, LinearLayout var8, TextView var9, LinearLayout var10
   ) {
      super(var1, var2, var3);
      this.errorText = var4;
      this.layoutContent = var5;
      this.layoutListview = var6;
      this.loadingImg = var7;
      this.loadingLayout = var8;
      this.loadingText = var9;
      this.lookupLayoutCancel = var10;
   }

   public static DialogLookupBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DialogLookupBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DialogLookupBinding)ViewDataBinding.bind(var1, var0, R.layout.dialog_lookup);
   }

   @NonNull
   public static DialogLookupBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DialogLookupBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DialogLookupBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DialogLookupBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_lookup, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DialogLookupBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DialogLookupBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_lookup, null, false, var1);
   }
}
