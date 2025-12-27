package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.message.R;

public abstract class MsgItemMainMessageBinding extends ViewDataBinding {
   @NonNull
   public final AppCompatImageView ivIcon;
   @NonNull
   public final AppCompatImageView ivNext;
   @NonNull
   public final View line;
   @NonNull
   public final LinearLayout llItemContent;
   @NonNull
   public final TextView readNum;
   @NonNull
   public final FrameLayout relReadNum;
   @NonNull
   public final TextView tvTitle;

   protected MsgItemMainMessageBinding(
      Object var1,
      View var2,
      int var3,
      AppCompatImageView var4,
      AppCompatImageView var5,
      View var6,
      LinearLayout var7,
      TextView var8,
      FrameLayout var9,
      TextView var10
   ) {
      super(var1, var2, var3);
      this.ivIcon = var4;
      this.ivNext = var5;
      this.line = var6;
      this.llItemContent = var7;
      this.readNum = var8;
      this.relReadNum = var9;
      this.tvTitle = var10;
   }

   public static MsgItemMainMessageBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static MsgItemMainMessageBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (MsgItemMainMessageBinding)ViewDataBinding.bind(var1, var0, R.layout.msg_item_main_message);
   }

   @NonNull
   public static MsgItemMainMessageBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static MsgItemMainMessageBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static MsgItemMainMessageBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (MsgItemMainMessageBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_item_main_message, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static MsgItemMainMessageBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (MsgItemMainMessageBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_item_main_message, null, false, var1);
   }
}
