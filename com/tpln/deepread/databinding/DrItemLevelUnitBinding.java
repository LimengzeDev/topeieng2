package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;
import com.tpln.deepread.bean.Level;

public abstract class DrItemLevelUnitBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivLevelLockState;
   @NonNull
   public final LinearLayout ll;
   @Bindable
   protected Level mLevel;
   @NonNull
   public final TextView tvLevel;

   protected DrItemLevelUnitBinding(Object var1, View var2, int var3, ImageView var4, LinearLayout var5, TextView var6) {
      super(var1, var2, var3);
      this.ivLevelLockState = var4;
      this.ll = var5;
      this.tvLevel = var6;
   }

   public static DrItemLevelUnitBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrItemLevelUnitBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrItemLevelUnitBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_item_level_unit);
   }

   @NonNull
   public static DrItemLevelUnitBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrItemLevelUnitBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrItemLevelUnitBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrItemLevelUnitBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_level_unit, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrItemLevelUnitBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrItemLevelUnitBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_item_level_unit, null, false, var1);
   }

   @Nullable
   public Level getLevel() {
      return this.mLevel;
   }

   public abstract void setLevel(@Nullable Level var1);
}
