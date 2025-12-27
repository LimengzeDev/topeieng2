package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.question.R;
import com.tpln.question.view.drag.DragBottomView;
import com.tpln.question.view.drag.DragContentImageTextView;
import com.tpln.question.widget.ExamVDHLayout;

public abstract class LayoutDragQuestionViewBinding extends ViewDataBinding {
   @NonNull
   public final DragContentImageTextView contentLayout;
   @NonNull
   public final DragBottomView dragBottomLayout;
   @NonNull
   public final NestedScrollView scroll;
   @NonNull
   public final RelativeLayout subLayout;
   @NonNull
   public final TextView submitTv;
   @NonNull
   public final ExamVDHLayout vdLayout;

   protected LayoutDragQuestionViewBinding(
      Object var1,
      View var2,
      int var3,
      DragContentImageTextView var4,
      DragBottomView var5,
      NestedScrollView var6,
      RelativeLayout var7,
      TextView var8,
      ExamVDHLayout var9
   ) {
      super(var1, var2, var3);
      this.contentLayout = var4;
      this.dragBottomLayout = var5;
      this.scroll = var6;
      this.subLayout = var7;
      this.submitTv = var8;
      this.vdLayout = var9;
   }

   public static LayoutDragQuestionViewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static LayoutDragQuestionViewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (LayoutDragQuestionViewBinding)ViewDataBinding.bind(var1, var0, R.layout.layout_drag_question_view);
   }

   @NonNull
   public static LayoutDragQuestionViewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static LayoutDragQuestionViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static LayoutDragQuestionViewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (LayoutDragQuestionViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_drag_question_view, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static LayoutDragQuestionViewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (LayoutDragQuestionViewBinding)ViewDataBinding.inflateInternal(var0, R.layout.layout_drag_question_view, null, false, var1);
   }
}
