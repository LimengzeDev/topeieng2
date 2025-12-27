package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.opensource.svgaplayer.SVGAImageView;
import com.tpln.deepread.R;

public abstract class LayoutExamAlarmBinding extends ViewDataBinding {
   @NonNull
   public final SVGAImageView ivOptionAlarmClock;
   @NonNull
   public final TextView tvOptionAlarmTime;

   protected LayoutExamAlarmBinding(Object var1, View var2, int var3, SVGAImageView var4, TextView var5) {
      super(var1, var2, var3);
      this.ivOptionAlarmClock = var4;
      this.tvOptionAlarmTime = var5;
   }

   public static LayoutExamAlarmBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static LayoutExamAlarmBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (LayoutExamAlarmBinding)ViewDataBinding.bind(var1, var0, R.layout.layout_exam_alarm);
   }

   @NonNull
   public static LayoutExamAlarmBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static LayoutExamAlarmBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static LayoutExamAlarmBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (LayoutExamAlarmBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_exam_alarm, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static LayoutExamAlarmBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (LayoutExamAlarmBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_exam_alarm, null, false, var1);
   }
}
