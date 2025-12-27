package com.tpln.classword.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.R;

public abstract class ItemListHomeworkNewBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivHomeworkArrow;
   @Bindable
   protected OnClickListener mListener;
   @NonNull
   public final ConstraintLayout relCoverContent;
   @NonNull
   public final ConstraintLayout relCoverTask;
   @NonNull
   public final TextView tvCompletePercent;
   @NonNull
   public final TextView tvContent;
   @NonNull
   public final TextView tvEndTime;
   @NonNull
   public final TextView tvFinish;
   @NonNull
   public final TextView tvLessonType;
   @NonNull
   public final TextView tvStudyMode;
   @NonNull
   public final TextView tvTaskType;
   @NonNull
   public final TextView tvTime;

   protected ItemListHomeworkNewBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ConstraintLayout var5,
      ConstraintLayout var6,
      TextView var7,
      TextView var8,
      TextView var9,
      TextView var10,
      TextView var11,
      TextView var12,
      TextView var13,
      TextView var14
   ) {
      super(var1, var2, var3);
      this.ivHomeworkArrow = var4;
      this.relCoverContent = var5;
      this.relCoverTask = var6;
      this.tvCompletePercent = var7;
      this.tvContent = var8;
      this.tvEndTime = var9;
      this.tvFinish = var10;
      this.tvLessonType = var11;
      this.tvStudyMode = var12;
      this.tvTaskType = var13;
      this.tvTime = var14;
   }

   public static ItemListHomeworkNewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ItemListHomeworkNewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ItemListHomeworkNewBinding)ViewDataBinding.bind(var1, var0, R.layout.item_list_homework_new);
   }

   @NonNull
   public static ItemListHomeworkNewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ItemListHomeworkNewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ItemListHomeworkNewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ItemListHomeworkNewBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_list_homework_new, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ItemListHomeworkNewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ItemListHomeworkNewBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_list_homework_new, null, false, var1);
   }

   @Nullable
   public OnClickListener getListener() {
      return this.mListener;
   }

   public abstract void setListener(@Nullable OnClickListener var1);
}
