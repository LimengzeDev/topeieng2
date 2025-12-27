package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class ChoiceResultItemImgBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivChoice;
   @NonNull
   public final LinearLayout llChoiceImg;

   protected ChoiceResultItemImgBinding(Object var1, View var2, int var3, ImageView var4, LinearLayout var5) {
      super(var1, var2, var3);
      this.ivChoice = var4;
      this.llChoiceImg = var5;
   }

   public static ChoiceResultItemImgBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ChoiceResultItemImgBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ChoiceResultItemImgBinding)ViewDataBinding.bind(var1, var0, R.layout.choice_result_item_img);
   }

   @NonNull
   public static ChoiceResultItemImgBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ChoiceResultItemImgBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ChoiceResultItemImgBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ChoiceResultItemImgBinding)ViewDataBinding.inflateInternal(var0, R.layout.choice_result_item_img, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ChoiceResultItemImgBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ChoiceResultItemImgBinding)ViewDataBinding.inflateInternal(var0, R.layout.choice_result_item_img, null, false, var1);
   }
}
