package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;
import com.tpln.deepread.view.StartsView;

public abstract class DrListItemBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivArrow;
   @NonNull
   public final ImageView ivLeft;
   @NonNull
   public final ImageView ivLeftLastRead;
   @NonNull
   public final ImageView ivRight;
   @NonNull
   public final ImageView ivRightLastRead;
   @NonNull
   public final LinearLayout llBookLeft;
   @NonNull
   public final LinearLayout llBookRight;
   @NonNull
   public final StartsView startsViewLeft;
   @NonNull
   public final StartsView startsViewRight;
   @NonNull
   public final TextView tvBookNameLeft;
   @NonNull
   public final TextView tvBookNameRight;
   @NonNull
   public final TextView tvLeftLastRead;
   @NonNull
   public final TextView tvLeftScale;
   @NonNull
   public final TextView tvLeftStatus;
   @NonNull
   public final TextView tvLevelLeft;
   @NonNull
   public final TextView tvLevelRight;
   @NonNull
   public final TextView tvRightLastRead;
   @NonNull
   public final TextView tvRightScale;
   @NonNull
   public final TextView tvRightStatus;
   @NonNull
   public final TextView tvSerialLeft;
   @NonNull
   public final TextView tvSerialRight;

   protected DrListItemBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ImageView var5,
      ImageView var6,
      ImageView var7,
      ImageView var8,
      LinearLayout var9,
      LinearLayout var10,
      StartsView var11,
      StartsView var12,
      TextView var13,
      TextView var14,
      TextView var15,
      TextView var16,
      TextView var17,
      TextView var18,
      TextView var19,
      TextView var20,
      TextView var21,
      TextView var22,
      TextView var23,
      TextView var24
   ) {
      super(var1, var2, var3);
      this.ivArrow = var4;
      this.ivLeft = var5;
      this.ivLeftLastRead = var6;
      this.ivRight = var7;
      this.ivRightLastRead = var8;
      this.llBookLeft = var9;
      this.llBookRight = var10;
      this.startsViewLeft = var11;
      this.startsViewRight = var12;
      this.tvBookNameLeft = var13;
      this.tvBookNameRight = var14;
      this.tvLeftLastRead = var15;
      this.tvLeftScale = var16;
      this.tvLeftStatus = var17;
      this.tvLevelLeft = var18;
      this.tvLevelRight = var19;
      this.tvRightLastRead = var20;
      this.tvRightScale = var21;
      this.tvRightStatus = var22;
      this.tvSerialLeft = var23;
      this.tvSerialRight = var24;
   }

   public static DrListItemBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrListItemBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrListItemBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_list_item);
   }

   @NonNull
   public static DrListItemBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrListItemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrListItemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrListItemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_list_item, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrListItemBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrListItemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_list_item, null, false, var1);
   }
}
