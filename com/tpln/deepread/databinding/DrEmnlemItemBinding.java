package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class DrEmnlemItemBinding extends ViewDataBinding {
   @NonNull
   public final TextView emDes;
   @NonNull
   public final ImageView emImg;
   @NonNull
   public final TextView emName;
   @NonNull
   public final ImageView suo;

   protected DrEmnlemItemBinding(Object var1, View var2, int var3, TextView var4, ImageView var5, TextView var6, ImageView var7) {
      super(var1, var2, var3);
      this.emDes = var4;
      this.emImg = var5;
      this.emName = var6;
      this.suo = var7;
   }

   public static DrEmnlemItemBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrEmnlemItemBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrEmnlemItemBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_emnlem_item);
   }

   @NonNull
   public static DrEmnlemItemBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrEmnlemItemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrEmnlemItemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrEmnlemItemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_emnlem_item, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrEmnlemItemBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrEmnlemItemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_emnlem_item, null, false, var1);
   }
}
