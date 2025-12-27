package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;
import com.tpln.webview.WVViewModel;

public abstract class DubActivityMatchEntranceBinding extends ViewDataBinding {
   @Bindable
   protected WVViewModel mVm;
   @NonNull
   public final RelativeLayout rootLayout;

   protected DubActivityMatchEntranceBinding(Object var1, View var2, int var3, RelativeLayout var4) {
      super(var1, var2, var3);
      this.rootLayout = var4;
   }

   public static DubActivityMatchEntranceBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityMatchEntranceBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityMatchEntranceBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_match_entrance);
   }

   @NonNull
   public static DubActivityMatchEntranceBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityMatchEntranceBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityMatchEntranceBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityMatchEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_match_entrance, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityMatchEntranceBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityMatchEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_match_entrance, null, false, var1);
   }

   @Nullable
   public WVViewModel getVm() {
      return this.mVm;
   }

   public abstract void setVm(@Nullable WVViewModel var1);
}
