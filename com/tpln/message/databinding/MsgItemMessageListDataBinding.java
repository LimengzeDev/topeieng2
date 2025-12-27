package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.message.R;
import com.tpln.message.model.MainMesssageData;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class MsgItemMessageListDataBinding extends ViewDataBinding {
   @NonNull
   public final RoundImageView ivCover;
   @NonNull
   public final AppCompatImageView ivIsread;
   @NonNull
   public final LinearLayout llItemContent;
   @Bindable
   protected MainMesssageData mMessage;
   @Bindable
   protected String mTime;
   @NonNull
   public final RelativeLayout relConverContent;
   @NonNull
   public final TextView tvContentSimple;
   @NonNull
   public final TextView tvMask;
   @NonNull
   public final TextView tvTitle;

   protected MsgItemMessageListDataBinding(
      Object var1,
      View var2,
      int var3,
      RoundImageView var4,
      AppCompatImageView var5,
      LinearLayout var6,
      RelativeLayout var7,
      TextView var8,
      TextView var9,
      TextView var10
   ) {
      super(var1, var2, var3);
      this.ivCover = var4;
      this.ivIsread = var5;
      this.llItemContent = var6;
      this.relConverContent = var7;
      this.tvContentSimple = var8;
      this.tvMask = var9;
      this.tvTitle = var10;
   }

   public static MsgItemMessageListDataBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static MsgItemMessageListDataBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (MsgItemMessageListDataBinding)ViewDataBinding.bind(var1, var0, R.layout.msg_item_message_list_data);
   }

   @NonNull
   public static MsgItemMessageListDataBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static MsgItemMessageListDataBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static MsgItemMessageListDataBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (MsgItemMessageListDataBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_item_message_list_data, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static MsgItemMessageListDataBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (MsgItemMessageListDataBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_item_message_list_data, null, false, var1);
   }

   @Nullable
   public MainMesssageData getMessage() {
      return this.mMessage;
   }

   @Nullable
   public String getTime() {
      return this.mTime;
   }

   public abstract void setMessage(@Nullable MainMesssageData var1);

   public abstract void setTime(@Nullable String var1);
}
