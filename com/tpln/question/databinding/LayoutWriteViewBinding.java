package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.question.R;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class LayoutWriteViewBinding extends ViewDataBinding {
   @NonNull
   public final RoundImageView attachImg;
   @NonNull
   public final RelativeLayout barLayout;
   @NonNull
   public final LinearLayout contentLayout;
   @NonNull
   public final RelativeLayout dragBottomLayout;
   @NonNull
   public final View dragView;
   @NonNull
   public final TextView headingTv;
   @NonNull
   public final ScrollView scroll;
   @NonNull
   public final TextView stemTv;
   @NonNull
   public final RelativeLayout subLayout;
   @NonNull
   public final TextView submitTv;
   @NonNull
   public final ExamVDHLayout vdLayout;
   @NonNull
   public final EditTextWithSouGouInput writeEdit;
   @NonNull
   public final ImageView writeImg;

   protected LayoutWriteViewBinding(
      Object var1,
      View var2,
      int var3,
      RoundImageView var4,
      RelativeLayout var5,
      LinearLayout var6,
      RelativeLayout var7,
      View var8,
      TextView var9,
      ScrollView var10,
      TextView var11,
      RelativeLayout var12,
      TextView var13,
      ExamVDHLayout var14,
      EditTextWithSouGouInput var15,
      ImageView var16
   ) {
      super(var1, var2, var3);
      this.attachImg = var4;
      this.barLayout = var5;
      this.contentLayout = var6;
      this.dragBottomLayout = var7;
      this.dragView = var8;
      this.headingTv = var9;
      this.scroll = var10;
      this.stemTv = var11;
      this.subLayout = var12;
      this.submitTv = var13;
      this.vdLayout = var14;
      this.writeEdit = var15;
      this.writeImg = var16;
   }

   public static LayoutWriteViewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static LayoutWriteViewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (LayoutWriteViewBinding)ViewDataBinding.bind(var1, var0, R.layout.layout_write_view);
   }

   @NonNull
   public static LayoutWriteViewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static LayoutWriteViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static LayoutWriteViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (LayoutWriteViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_write_view, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static LayoutWriteViewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (LayoutWriteViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_write_view, null, false, var1);
   }
}
