package com.tpln.classword.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.classword.R;

public abstract class StuTaskActivityDetailBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivLessonType;
   @NonNull
   public final ImageView ivTaskType;
   @NonNull
   public final LinearLayout llStuTaskMode0;
   @NonNull
   public final LinearLayout llStuTaskMode1;
   @NonNull
   public final RecyclerView recyclerView;
   @NonNull
   public final RelativeLayout relContent;
   @NonNull
   public final TextView tvEndTime;
   @NonNull
   public final TextView tvLessonType;
   @NonNull
   public final TextView tvTaskType;

   protected StuTaskActivityDetailBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ImageView var5,
      LinearLayout var6,
      LinearLayout var7,
      RecyclerView var8,
      RelativeLayout var9,
      TextView var10,
      TextView var11,
      TextView var12
   ) {
      super(var1, var2, var3);
      this.ivLessonType = var4;
      this.ivTaskType = var5;
      this.llStuTaskMode0 = var6;
      this.llStuTaskMode1 = var7;
      this.recyclerView = var8;
      this.relContent = var9;
      this.tvEndTime = var10;
      this.tvLessonType = var11;
      this.tvTaskType = var12;
   }

   public static StuTaskActivityDetailBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static StuTaskActivityDetailBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (StuTaskActivityDetailBinding)ViewDataBinding.bind(var1, var0, R.layout.stu_task_activity_detail);
   }

   @NonNull
   public static StuTaskActivityDetailBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static StuTaskActivityDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static StuTaskActivityDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (StuTaskActivityDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.stu_task_activity_detail, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static StuTaskActivityDetailBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (StuTaskActivityDetailBinding)ViewDataBinding.inflateInternal(var0, R.layout.stu_task_activity_detail, null, false, var1);
   }
}
