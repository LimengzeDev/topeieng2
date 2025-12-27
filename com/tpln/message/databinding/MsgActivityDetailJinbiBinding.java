package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.message.R;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public abstract class MsgActivityDetailJinbiBinding extends ViewDataBinding {
   @NonNull
   public final FrameLayout flContent;
   @NonNull
   public final AppCompatImageView ivBack;
   @NonNull
   public final ConstraintLayout relContent;
   @NonNull
   public final RelativeLayout rlTopBar;
   @NonNull
   public final TextView tvGetAllGold;
   @NonNull
   public final TextView tvTitle;
   @NonNull
   public final XRecyclerView xrvRecyclerView;

   protected MsgActivityDetailJinbiBinding(
      Object var1,
      View var2,
      int var3,
      FrameLayout var4,
      AppCompatImageView var5,
      ConstraintLayout var6,
      RelativeLayout var7,
      TextView var8,
      TextView var9,
      XRecyclerView var10
   ) {
      super(var1, var2, var3);
      this.flContent = var4;
      this.ivBack = var5;
      this.relContent = var6;
      this.rlTopBar = var7;
      this.tvGetAllGold = var8;
      this.tvTitle = var9;
      this.xrvRecyclerView = var10;
   }

   public static MsgActivityDetailJinbiBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static MsgActivityDetailJinbiBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (MsgActivityDetailJinbiBinding)ViewDataBinding.bind(var1, var0, R.layout.msg_activity_detail_jinbi);
   }

   @NonNull
   public static MsgActivityDetailJinbiBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static MsgActivityDetailJinbiBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static MsgActivityDetailJinbiBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (MsgActivityDetailJinbiBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_activity_detail_jinbi, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static MsgActivityDetailJinbiBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (MsgActivityDetailJinbiBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_activity_detail_jinbi, null, false, var1);
   }
}
