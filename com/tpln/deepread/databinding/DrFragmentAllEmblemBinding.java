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
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.deepread.R;

public abstract class DrFragmentAllEmblemBinding extends ViewDataBinding {
   @NonNull
   public final ImageView back;
   @NonNull
   public final ImageView close;
   @NonNull
   public final RecyclerView rvDrOptionRankList;
   @NonNull
   public final TextView title;

   protected DrFragmentAllEmblemBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, RecyclerView var6, TextView var7) {
      super(var1, var2, var3);
      this.back = var4;
      this.close = var5;
      this.rvDrOptionRankList = var6;
      this.title = var7;
   }

   public static DrFragmentAllEmblemBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrFragmentAllEmblemBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrFragmentAllEmblemBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_fragment_all_emblem);
   }

   @NonNull
   public static DrFragmentAllEmblemBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrFragmentAllEmblemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrFragmentAllEmblemBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrFragmentAllEmblemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_all_emblem, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrFragmentAllEmblemBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrFragmentAllEmblemBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_all_emblem, null, false, var1);
   }
}
