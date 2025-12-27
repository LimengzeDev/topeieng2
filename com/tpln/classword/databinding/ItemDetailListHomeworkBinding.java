package com.tpln.classword.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.R;

public abstract class ItemDetailListHomeworkBinding extends ViewDataBinding {
   @NonNull
   public final Group groupFinish;
   @NonNull
   public final ImageView ivCompleteArrow;
   @NonNull
   public final ImageView ivCompleteTo;
   @NonNull
   public final LinearLayout llNum;
   @Bindable
   protected OnClickListener mListener;
   @NonNull
   public final ConstraintLayout relContentTask;
   @NonNull
   public final TextView tvCompletePercent;
   @NonNull
   public final TextView tvGoTest;
   @NonNull
   public final TextView tvLookDuration;
   @NonNull
   public final TextView tvLookDurationTitle;
   @NonNull
   public final TextView tvRightRate;
   @NonNull
   public final TextView tvSentencesNum;
   @NonNull
   public final TextView tvStuTaskFinish;
   @NonNull
   public final TextView tvStuTaskTimeCount;
   @NonNull
   public final TextView tvStuVideoTimeCount;
   @NonNull
   public final TextView tvTitle;
   @NonNull
   public final TextView tvVideoDurationTitle;
   @NonNull
   public final TextView tvWordsNum;

   protected ItemDetailListHomeworkBinding(
      Object var1,
      View var2,
      int var3,
      Group var4,
      ImageView var5,
      ImageView var6,
      LinearLayout var7,
      ConstraintLayout var8,
      TextView var9,
      TextView var10,
      TextView var11,
      TextView var12,
      TextView var13,
      TextView var14,
      TextView var15,
      TextView var16,
      TextView var17,
      TextView var18,
      TextView var19,
      TextView var20
   ) {
      super(var1, var2, var3);
      this.groupFinish = var4;
      this.ivCompleteArrow = var5;
      this.ivCompleteTo = var6;
      this.llNum = var7;
      this.relContentTask = var8;
      this.tvCompletePercent = var9;
      this.tvGoTest = var10;
      this.tvLookDuration = var11;
      this.tvLookDurationTitle = var12;
      this.tvRightRate = var13;
      this.tvSentencesNum = var14;
      this.tvStuTaskFinish = var15;
      this.tvStuTaskTimeCount = var16;
      this.tvStuVideoTimeCount = var17;
      this.tvTitle = var18;
      this.tvVideoDurationTitle = var19;
      this.tvWordsNum = var20;
   }

   public static ItemDetailListHomeworkBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ItemDetailListHomeworkBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ItemDetailListHomeworkBinding)ViewDataBinding.bind(var1, var0, R.layout.item_detail_list_homework);
   }

   @NonNull
   public static ItemDetailListHomeworkBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ItemDetailListHomeworkBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ItemDetailListHomeworkBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ItemDetailListHomeworkBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_detail_list_homework, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ItemDetailListHomeworkBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ItemDetailListHomeworkBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_detail_list_homework, null, false, var1);
   }

   @Nullable
   public OnClickListener getListener() {
      return this.mListener;
   }

   public abstract void setListener(@Nullable OnClickListener var1);
}
