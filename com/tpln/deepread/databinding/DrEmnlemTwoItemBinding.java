package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class DrEmnlemTwoItemBinding extends ViewDataBinding {
   @NonNull
   public final TextView emDes;
   @NonNull
   public final TextView emDes2;
   @NonNull
   public final ImageView emImg;
   @NonNull
   public final ImageView emImg2;
   @NonNull
   public final TextView emName;
   @NonNull
   public final TextView emName2;
   @NonNull
   public final ConstraintLayout item1;
   @NonNull
   public final ConstraintLayout item2;
   @NonNull
   public final ImageView suo;
   @NonNull
   public final ImageView suo2;

   protected DrEmnlemTwoItemBinding(
      Object var1,
      View var2,
      int var3,
      TextView var4,
      TextView var5,
      ImageView var6,
      ImageView var7,
      TextView var8,
      TextView var9,
      ConstraintLayout var10,
      ConstraintLayout var11,
      ImageView var12,
      ImageView var13
   ) {
      super(var1, var2, var3);
      this.emDes = var4;
      this.emDes2 = var5;
      this.emImg = var6;
      this.emImg2 = var7;
      this.emName = var8;
      this.emName2 = var9;
      this.item1 = var10;
      this.item2 = var11;
      this.suo = var12;
      this.suo2 = var13;
   }

   public static DrEmnlemTwoItemBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrEmnlemTwoItemBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrEmnlemTwoItemBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_emnlem_two_item);
   }

   @NonNull
   public static DrEmnlemTwoItemBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrEmnlemTwoItemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrEmnlemTwoItemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrEmnlemTwoItemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_emnlem_two_item, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrEmnlemTwoItemBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrEmnlemTwoItemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_emnlem_two_item, null, false, var1);
   }
}
