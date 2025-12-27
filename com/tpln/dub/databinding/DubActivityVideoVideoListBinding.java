package com.tpln.dub.databinding;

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
import com.tpln.dub.R;
import com.tpln.dub.video.view.SpokenIpeiyinScrollView;
import com.tpln.dub.video.view.SpokenVideoView;
import com.tpln.dub.video.view.WrapContentListView;

public abstract class DubActivityVideoVideoListBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivBack;
   @NonNull
   public final ImageView ivNetError;
   @NonNull
   public final ImageView ivPhoto;
   @NonNull
   public final ImageView ivReport;
   @NonNull
   public final ImageView ivShoucang;
   @NonNull
   public final ImageView ivTitleRank;
   @NonNull
   public final ImageView ivTitleRank2;
   @NonNull
   public final ImageView ivZan;
   @NonNull
   public final LinearLayout llEmpty;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final LinearLayout llGuanzhuAll;
   @NonNull
   public final LinearLayout llListError;
   @NonNull
   public final RelativeLayout llRank;
   @NonNull
   public final RelativeLayout llRank1;
   @NonNull
   public final LinearLayout llShoucang;
   @NonNull
   public final LinearLayout llZan;
   @NonNull
   public final WrapContentListView lvRank;
   @NonNull
   public final RelativeLayout rlRank;
   @NonNull
   public final RelativeLayout rlStartMux;
   @NonNull
   public final RelativeLayout rlTitle1;
   @NonNull
   public final RecyclerView rvAttention;
   @NonNull
   public final SpokenIpeiyinScrollView scrollView;
   @NonNull
   public final TextView tvAddress;
   @NonNull
   public final TextView tvDivider;
   @NonNull
   public final TextView tvEmptymsg;
   @NonNull
   public final TextView tvErrormsg;
   @NonNull
   public final TextView tvFannum;
   @NonNull
   public final TextView tvGuanzhu;
   @NonNull
   public final TextView tvGuanzhuNum;
   @NonNull
   public final TextView tvName;
   @NonNull
   public final TextView tvRankNum;
   @NonNull
   public final TextView tvRankNum1;
   @NonNull
   public final TextView tvStartMux;
   @NonNull
   public final TextView tvVideoTitle;
   @NonNull
   public final TextView tvZanNum;
   @NonNull
   public final SpokenVideoView videoView;

   protected DubActivityVideoVideoListBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ImageView var5,
      ImageView var6,
      ImageView var7,
      ImageView var8,
      ImageView var9,
      ImageView var10,
      ImageView var11,
      LinearLayout var12,
      LinearLayout var13,
      LinearLayout var14,
      LinearLayout var15,
      RelativeLayout var16,
      RelativeLayout var17,
      LinearLayout var18,
      LinearLayout var19,
      WrapContentListView var20,
      RelativeLayout var21,
      RelativeLayout var22,
      RelativeLayout var23,
      RecyclerView var24,
      SpokenIpeiyinScrollView var25,
      TextView var26,
      TextView var27,
      TextView var28,
      TextView var29,
      TextView var30,
      TextView var31,
      TextView var32,
      TextView var33,
      TextView var34,
      TextView var35,
      TextView var36,
      TextView var37,
      TextView var38,
      SpokenVideoView var39
   ) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.ivNetError = var5;
      this.ivPhoto = var6;
      this.ivReport = var7;
      this.ivShoucang = var8;
      this.ivTitleRank = var9;
      this.ivTitleRank2 = var10;
      this.ivZan = var11;
      this.llEmpty = var12;
      this.llError = var13;
      this.llGuanzhuAll = var14;
      this.llListError = var15;
      this.llRank = var16;
      this.llRank1 = var17;
      this.llShoucang = var18;
      this.llZan = var19;
      this.lvRank = var20;
      this.rlRank = var21;
      this.rlStartMux = var22;
      this.rlTitle1 = var23;
      this.rvAttention = var24;
      this.scrollView = var25;
      this.tvAddress = var26;
      this.tvDivider = var27;
      this.tvEmptymsg = var28;
      this.tvErrormsg = var29;
      this.tvFannum = var30;
      this.tvGuanzhu = var31;
      this.tvGuanzhuNum = var32;
      this.tvName = var33;
      this.tvRankNum = var34;
      this.tvRankNum1 = var35;
      this.tvStartMux = var36;
      this.tvVideoTitle = var37;
      this.tvZanNum = var38;
      this.videoView = var39;
   }

   public static DubActivityVideoVideoListBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityVideoVideoListBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityVideoVideoListBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_video_video_list);
   }

   @NonNull
   public static DubActivityVideoVideoListBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityVideoVideoListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityVideoVideoListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityVideoVideoListBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_video_video_list, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityVideoVideoListBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityVideoVideoListBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_video_video_list, null, false, var1);
   }
}
