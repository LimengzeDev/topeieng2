package com.tpln.passbook.databinding;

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
import com.tpln.passbook.R;

public abstract class FragmentPersonalBottom2Binding extends ViewDataBinding {
   @NonNull
   public final LinearLayout clssAddSubtract;
   @NonNull
   public final TextView fgPersonalInfoTvCorrectRate;
   @NonNull
   public final LinearLayout liReadWordTotal;
   @NonNull
   public final LinearLayout llCunZhe1;
   @NonNull
   public final LinearLayout llCunZhe3;
   @NonNull
   public final LinearLayout llMyinfo;
   @NonNull
   public final LinearLayout llTestAccuracy;
   @NonNull
   public final ImageView passBookMore;
   @NonNull
   public final View passbookLine;
   @NonNull
   public final RelativeLayout rlInfoBottom;
   @NonNull
   public final RecyclerView rvEnSprintTag;
   @NonNull
   public final RecyclerView rvInfoList;
   @NonNull
   public final ImageView tvAdd;
   @NonNull
   public final TextView tvCurrentLevel;
   @NonNull
   public final LinearLayout tvInfoDetail;
   @NonNull
   public final TextView tvLevelLab;
   @NonNull
   public final ImageView tvMinus;
   @NonNull
   public final TextView tvReadBook;
   @NonNull
   public final TextView tvReadBookTotal;
   @NonNull
   public final TextView tvReadTime;
   @NonNull
   public final TextView tvReadTimeTotal;
   @NonNull
   public final TextView tvReadWordNum;
   @NonNull
   public final TextView tvReadWordTotal;
   @NonNull
   public final TextView tvTestAccuracy;

   protected FragmentPersonalBottom2Binding(
      Object var1,
      View var2,
      int var3,
      LinearLayout var4,
      TextView var5,
      LinearLayout var6,
      LinearLayout var7,
      LinearLayout var8,
      LinearLayout var9,
      LinearLayout var10,
      ImageView var11,
      View var12,
      RelativeLayout var13,
      RecyclerView var14,
      RecyclerView var15,
      ImageView var16,
      TextView var17,
      LinearLayout var18,
      TextView var19,
      ImageView var20,
      TextView var21,
      TextView var22,
      TextView var23,
      TextView var24,
      TextView var25,
      TextView var26,
      TextView var27
   ) {
      super(var1, var2, var3);
      this.clssAddSubtract = var4;
      this.fgPersonalInfoTvCorrectRate = var5;
      this.liReadWordTotal = var6;
      this.llCunZhe1 = var7;
      this.llCunZhe3 = var8;
      this.llMyinfo = var9;
      this.llTestAccuracy = var10;
      this.passBookMore = var11;
      this.passbookLine = var12;
      this.rlInfoBottom = var13;
      this.rvEnSprintTag = var14;
      this.rvInfoList = var15;
      this.tvAdd = var16;
      this.tvCurrentLevel = var17;
      this.tvInfoDetail = var18;
      this.tvLevelLab = var19;
      this.tvMinus = var20;
      this.tvReadBook = var21;
      this.tvReadBookTotal = var22;
      this.tvReadTime = var23;
      this.tvReadTimeTotal = var24;
      this.tvReadWordNum = var25;
      this.tvReadWordTotal = var26;
      this.tvTestAccuracy = var27;
   }

   public static FragmentPersonalBottom2Binding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static FragmentPersonalBottom2Binding bind(@NonNull View var0, @Nullable Object var1) {
      return (FragmentPersonalBottom2Binding)ViewDataBinding.bind(var1, var0, R.layout.fragment_personal_bottom2);
   }

   @NonNull
   public static FragmentPersonalBottom2Binding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static FragmentPersonalBottom2Binding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static FragmentPersonalBottom2Binding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (FragmentPersonalBottom2Binding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_personal_bottom2, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static FragmentPersonalBottom2Binding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (FragmentPersonalBottom2Binding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_personal_bottom2, null, false, var1);
   }
}
