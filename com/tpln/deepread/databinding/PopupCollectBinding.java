package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class PopupCollectBinding extends ViewDataBinding {
   @NonNull
   public final TextView collectpopupTvCollect;
   @NonNull
   public final TextView collectpopupTvErrorLine;
   @NonNull
   public final TextView collectpopupTvKnowledge;
   @NonNull
   public final TextView collectpopupTvLine;
   @NonNull
   public final TextView collectpopupTvReport;
   @NonNull
   public final TextView collectpopupTvTranslate;
   @NonNull
   public final TextView transitionpopupTvErrorLine;

   protected PopupCollectBinding(
      Object var1, View var2, int var3, TextView var4, TextView var5, TextView var6, TextView var7, TextView var8, TextView var9, TextView var10
   ) {
      super(var1, var2, var3);
      this.collectpopupTvCollect = var4;
      this.collectpopupTvErrorLine = var5;
      this.collectpopupTvKnowledge = var6;
      this.collectpopupTvLine = var7;
      this.collectpopupTvReport = var8;
      this.collectpopupTvTranslate = var9;
      this.transitionpopupTvErrorLine = var10;
   }

   public static PopupCollectBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static PopupCollectBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (PopupCollectBinding)ViewDataBinding.bind(var1, var0, R.layout.popup_collect);
   }

   @NonNull
   public static PopupCollectBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static PopupCollectBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static PopupCollectBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (PopupCollectBinding)ViewDataBinding.inflateInternal(var0, R.layout.popup_collect, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static PopupCollectBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (PopupCollectBinding)ViewDataBinding.inflateInternal(var0, R.layout.popup_collect, null, false, var1);
   }
}
