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

public abstract class DubActivityVideoRankBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivBack;
   @NonNull
   public final ImageView ivNetError;
   @NonNull
   public final ImageView ivTitleRank;
   @NonNull
   public final ImageView ivTitleRank2;
   @NonNull
   public final LinearLayout llEmpty;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final LinearLayout llGuanzhuall;
   @NonNull
   public final RelativeLayout llRank;
   @NonNull
   public final RelativeLayout llRank1;
   @NonNull
   public final WrapContentListView lvRank;
   @NonNull
   public final RelativeLayout rlRank;
   @NonNull
   public final RelativeLayout rlTitle1;
   @NonNull
   public final RecyclerView rvAttention;
   @NonNull
   public final SpokenIpeiyinScrollView scrollView;
   @NonNull
   public final TextView tvDivider;
   @NonNull
   public final TextView tvEmptymsg;
   @NonNull
   public final TextView tvErrormsg;
   @NonNull
   public final TextView tvGuanzhuNum;
   @NonNull
   public final TextView tvRankNum;
   @NonNull
   public final TextView tvRankNum1;
   @NonNull
   public final TextView tvStart;
   @NonNull
   public final TextView tvVideoTitle;
   @NonNull
   public final SpokenVideoView videoView;

   protected DubActivityVideoRankBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      ImageView var5,
      ImageView var6,
      ImageView var7,
      LinearLayout var8,
      LinearLayout var9,
      LinearLayout var10,
      RelativeLayout var11,
      RelativeLayout var12,
      WrapContentListView var13,
      RelativeLayout var14,
      RelativeLayout var15,
      RecyclerView var16,
      SpokenIpeiyinScrollView var17,
      TextView var18,
      TextView var19,
      TextView var20,
      TextView var21,
      TextView var22,
      TextView var23,
      TextView var24,
      TextView var25,
      SpokenVideoView var26
   ) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.ivNetError = var5;
      this.ivTitleRank = var6;
      this.ivTitleRank2 = var7;
      this.llEmpty = var8;
      this.llError = var9;
      this.llGuanzhuall = var10;
      this.llRank = var11;
      this.llRank1 = var12;
      this.lvRank = var13;
      this.rlRank = var14;
      this.rlTitle1 = var15;
      this.rvAttention = var16;
      this.scrollView = var17;
      this.tvDivider = var18;
      this.tvEmptymsg = var19;
      this.tvErrormsg = var20;
      this.tvGuanzhuNum = var21;
      this.tvRankNum = var22;
      this.tvRankNum1 = var23;
      this.tvStart = var24;
      this.tvVideoTitle = var25;
      this.videoView = var26;
   }

   public static DubActivityVideoRankBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityVideoRankBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityVideoRankBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_video_rank);
   }

   @NonNull
   public static DubActivityVideoRankBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityVideoRankBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityVideoRankBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityVideoRankBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_video_rank, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityVideoRankBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityVideoRankBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_video_rank, null, false, var1);
   }
}
