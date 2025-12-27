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
import com.flyco.tablayout.SegmentTabLayout;
import com.tpln.passbook.R;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public abstract class FragmentPassbookBinding extends ViewDataBinding {
   @NonNull
   public final LinearLayout CLRowTitle2;
   @NonNull
   public final TextView fgPersonalInfoTvCorrectRate;
   @NonNull
   public final ImageView ivAvatar;
   @NonNull
   public final ImageView ivTitle2;
   @NonNull
   public final LinearLayout liReadWordTotal;
   @NonNull
   public final LinearLayout llCunZhe1;
   @NonNull
   public final LinearLayout llCunZhe3;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final LinearLayout llTestAccuracy;
   @NonNull
   public final ImageView passBookCardBg;
   @NonNull
   public final RelativeLayout personalPassBookRlHeader;
   @NonNull
   public final TextView personalPassBookTvRetry;
   @NonNull
   public final RecyclerView rvEnSprintTag;
   @NonNull
   public final XRecyclerView rvList;
   @NonNull
   public final SegmentTabLayout tablayoutSunMoon;
   @NonNull
   public final TextView tvDataEmpty;
   @NonNull
   public final TextView tvNickName;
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
   public final TextView tvRowTitle0;
   @NonNull
   public final TextView tvRowTitle1;
   @NonNull
   public final TextView tvRowTitle2;
   @NonNull
   public final TextView tvRowTitle3;
   @NonNull
   public final TextView tvRowTitle4;
   @NonNull
   public final TextView tvRowTitle5;
   @NonNull
   public final TextView tvRowTitle6;
   @NonNull
   public final TextView tvTestAccuracy;

   protected FragmentPassbookBinding(
      Object var1,
      View var2,
      int var3,
      LinearLayout var4,
      TextView var5,
      ImageView var6,
      ImageView var7,
      LinearLayout var8,
      LinearLayout var9,
      LinearLayout var10,
      LinearLayout var11,
      LinearLayout var12,
      ImageView var13,
      RelativeLayout var14,
      TextView var15,
      RecyclerView var16,
      XRecyclerView var17,
      SegmentTabLayout var18,
      TextView var19,
      TextView var20,
      TextView var21,
      TextView var22,
      TextView var23,
      TextView var24,
      TextView var25,
      TextView var26,
      TextView var27,
      TextView var28,
      TextView var29,
      TextView var30,
      TextView var31,
      TextView var32,
      TextView var33,
      TextView var34
   ) {
      super(var1, var2, var3);
      this.CLRowTitle2 = var4;
      this.fgPersonalInfoTvCorrectRate = var5;
      this.ivAvatar = var6;
      this.ivTitle2 = var7;
      this.liReadWordTotal = var8;
      this.llCunZhe1 = var9;
      this.llCunZhe3 = var10;
      this.llError = var11;
      this.llTestAccuracy = var12;
      this.passBookCardBg = var13;
      this.personalPassBookRlHeader = var14;
      this.personalPassBookTvRetry = var15;
      this.rvEnSprintTag = var16;
      this.rvList = var17;
      this.tablayoutSunMoon = var18;
      this.tvDataEmpty = var19;
      this.tvNickName = var20;
      this.tvReadBook = var21;
      this.tvReadBookTotal = var22;
      this.tvReadTime = var23;
      this.tvReadTimeTotal = var24;
      this.tvReadWordNum = var25;
      this.tvReadWordTotal = var26;
      this.tvRowTitle0 = var27;
      this.tvRowTitle1 = var28;
      this.tvRowTitle2 = var29;
      this.tvRowTitle3 = var30;
      this.tvRowTitle4 = var31;
      this.tvRowTitle5 = var32;
      this.tvRowTitle6 = var33;
      this.tvTestAccuracy = var34;
   }

   public static FragmentPassbookBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static FragmentPassbookBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (FragmentPassbookBinding)ViewDataBinding.bind(var1, var0, R.layout.fragment_passbook);
   }

   @NonNull
   public static FragmentPassbookBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static FragmentPassbookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static FragmentPassbookBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (FragmentPassbookBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_passbook, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static FragmentPassbookBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (FragmentPassbookBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_passbook, null, false, var1);
   }
}
