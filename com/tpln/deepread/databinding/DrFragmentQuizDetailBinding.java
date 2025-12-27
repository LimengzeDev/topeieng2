package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.deepread.R;
import com.tpln.deepread.view.OptionAlarmView;

public abstract class DrFragmentQuizDetailBinding extends ViewDataBinding {
   @NonNull
   public final OptionAlarmView alarmView;
   @NonNull
   public final RecyclerView recyclerView;
   @NonNull
   public final RelativeLayout rlDrFragmentQuizDetailSubmit;
   @NonNull
   public final TextView tvSubmit;

   protected DrFragmentQuizDetailBinding(Object var1, View var2, int var3, OptionAlarmView var4, RecyclerView var5, RelativeLayout var6, TextView var7) {
      super(var1, var2, var3);
      this.alarmView = var4;
      this.recyclerView = var5;
      this.rlDrFragmentQuizDetailSubmit = var6;
      this.tvSubmit = var7;
   }

   public static DrFragmentQuizDetailBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrFragmentQuizDetailBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrFragmentQuizDetailBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_fragment_quiz_detail);
   }

   @NonNull
   public static DrFragmentQuizDetailBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrFragmentQuizDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrFragmentQuizDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrFragmentQuizDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_quiz_detail, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrFragmentQuizDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrFragmentQuizDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_quiz_detail, null, false, var1);
   }
}
