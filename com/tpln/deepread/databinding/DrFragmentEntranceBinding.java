package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class DrFragmentEntranceBinding extends ViewDataBinding {
   @NonNull
   public final RelativeLayout containerLayout;
   @NonNull
   public final LinearLayout contentPopBg;
   @NonNull
   public final ImageView ivAttentionVoice;
   @NonNull
   public final ImageView ivEntranceVoice;
   @NonNull
   public final ImageView ivLoad;
   @NonNull
   public final TextView jump;
   @NonNull
   public final LinearLayout llBottom;
   @NonNull
   public final LinearLayout llContent;
   @Bindable
   protected OnClickListener mListener;
   @NonNull
   public final RelativeLayout relEntranceAttentionContent;
   @NonNull
   public final RelativeLayout relLoadSimple;
   @NonNull
   public final ScrollView svDpContentParent;
   @NonNull
   public final ImageView topPopBg;
   @NonNull
   public final TextView tvDesc1;
   @NonNull
   public final TextView tvDesc2;
   @NonNull
   public final TextView tvDesc3;
   @NonNull
   public final TextView tvDesc4;
   @NonNull
   public final TextView tvDpContent;
   @NonNull
   public final TextView tvDrChooseTitle;
   @NonNull
   public final TextView tvLetGo;
   @NonNull
   public final TextView tvStartDp;

   protected DrFragmentEntranceBinding(
      Object var1,
      View var2,
      int var3,
      RelativeLayout var4,
      LinearLayout var5,
      ImageView var6,
      ImageView var7,
      ImageView var8,
      TextView var9,
      LinearLayout var10,
      LinearLayout var11,
      RelativeLayout var12,
      RelativeLayout var13,
      ScrollView var14,
      ImageView var15,
      TextView var16,
      TextView var17,
      TextView var18,
      TextView var19,
      TextView var20,
      TextView var21,
      TextView var22,
      TextView var23
   ) {
      super(var1, var2, var3);
      this.containerLayout = var4;
      this.contentPopBg = var5;
      this.ivAttentionVoice = var6;
      this.ivEntranceVoice = var7;
      this.ivLoad = var8;
      this.jump = var9;
      this.llBottom = var10;
      this.llContent = var11;
      this.relEntranceAttentionContent = var12;
      this.relLoadSimple = var13;
      this.svDpContentParent = var14;
      this.topPopBg = var15;
      this.tvDesc1 = var16;
      this.tvDesc2 = var17;
      this.tvDesc3 = var18;
      this.tvDesc4 = var19;
      this.tvDpContent = var20;
      this.tvDrChooseTitle = var21;
      this.tvLetGo = var22;
      this.tvStartDp = var23;
   }

   public static DrFragmentEntranceBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DrFragmentEntranceBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DrFragmentEntranceBinding)ViewDataBinding.bind(var1, var0, R.layout.dr_fragment_entrance);
   }

   @NonNull
   public static DrFragmentEntranceBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DrFragmentEntranceBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DrFragmentEntranceBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DrFragmentEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_entrance, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DrFragmentEntranceBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DrFragmentEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.dr_fragment_entrance, null, false, var1);
   }

   @Nullable
   public OnClickListener getListener() {
      return this.mListener;
   }

   public abstract void setListener(@Nullable OnClickListener var1);
}
