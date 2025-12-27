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

public abstract class DrFragmentMyEmnlemBinding extends ViewDataBinding {
   @NonNull
   public final TextView allEmblem;
   @NonNull
   public final ImageView backIv;
   @NonNull
   public final ImageView close;
   @NonNull
   public final ImageView icon;
   @NonNull
   public final TextView msg1;
   @NonNull
   public final TextView msg2;
   @NonNull
   public final TextView msg3;
   @NonNull
   public final TextView title;

   protected DrFragmentMyEmnlemBinding(
      Object var1,
      View var2,
      int var3,
      TextView var4,
      ImageView var5,
      ImageView var6,
      ImageView var7,
      TextView var8,
      TextView var9,
      TextView var10,
      TextView var11
   ) {
      super(var1, var2, var3);
      this.allEmblem = var4;
      this.backIv = var5;
      this.close = var6;
      this.icon = var7;
      this.msg1 = var8;
      this.msg2 = var9;
      this.msg3 = var10;
      this.title = var11;
   }

   public static DrFragmentMyEmnlemBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrFragmentMyEmnlemBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrFragmentMyEmnlemBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_fragment_my_emnlem);
   }

   @NonNull
   public static DrFragmentMyEmnlemBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrFragmentMyEmnlemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrFragmentMyEmnlemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrFragmentMyEmnlemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_my_emnlem, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrFragmentMyEmnlemBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrFragmentMyEmnlemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_my_emnlem, null, false, var1);
   }
}
