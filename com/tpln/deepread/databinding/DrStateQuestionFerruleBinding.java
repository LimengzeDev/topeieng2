package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.deepread.R;
import com.tpln.deepread.widgetremote.TagFlowLayout;

public abstract class DrStateQuestionFerruleBinding extends ViewDataBinding {
   @NonNull
   public final TagFlowLayout flowLayout;
   @NonNull
   public final RadioGroup radioGroup;
   @NonNull
   public final RadioButton rbBoth;
   @NonNull
   public final RadioButton rbLeft;
   @NonNull
   public final RadioButton rbRight;
   @NonNull
   public final RecyclerView recyclerViewBoth;
   @NonNull
   public final RecyclerView recyclerViewLeft;
   @NonNull
   public final RecyclerView recyclerViewRight;
   @NonNull
   public final TextView tvStem;
   @NonNull
   public final View viewLeft;
   @NonNull
   public final View viewRight;

   protected DrStateQuestionFerruleBinding(
      Object var1,
      View var2,
      int var3,
      TagFlowLayout var4,
      RadioGroup var5,
      RadioButton var6,
      RadioButton var7,
      RadioButton var8,
      RecyclerView var9,
      RecyclerView var10,
      RecyclerView var11,
      TextView var12,
      View var13,
      View var14
   ) {
      super(var1, var2, var3);
      this.flowLayout = var4;
      this.radioGroup = var5;
      this.rbBoth = var6;
      this.rbLeft = var7;
      this.rbRight = var8;
      this.recyclerViewBoth = var9;
      this.recyclerViewLeft = var10;
      this.recyclerViewRight = var11;
      this.tvStem = var12;
      this.viewLeft = var13;
      this.viewRight = var14;
   }

   public static DrStateQuestionFerruleBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrStateQuestionFerruleBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrStateQuestionFerruleBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_state_question_ferrule);
   }

   @NonNull
   public static DrStateQuestionFerruleBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrStateQuestionFerruleBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrStateQuestionFerruleBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrStateQuestionFerruleBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_state_question_ferrule, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrStateQuestionFerruleBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrStateQuestionFerruleBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_state_question_ferrule, null, false, var1);
   }
}
