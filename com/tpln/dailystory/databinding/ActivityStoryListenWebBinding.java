package com.tpln.dailystory.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dailystory.R;
import com.tpln.webview.TPWebView;

public abstract class ActivityStoryListenWebBinding extends ViewDataBinding {
   @NonNull
   public final ConstraintLayout clSeeControl;
   @NonNull
   public final AppCompatImageView ivCai;
   @NonNull
   public final AppCompatImageView ivFavorite;
   @NonNull
   public final AppCompatImageView ivImage;
   @NonNull
   public final AppCompatImageView ivNetError;
   @NonNull
   public final AppCompatImageView ivSeeCai;
   @NonNull
   public final AppCompatImageView ivSeeFavorite;
   @NonNull
   public final AppCompatImageView ivSeeZan;
   @NonNull
   public final AppCompatImageView ivStoryBefore;
   @NonNull
   public final AppCompatImageView ivStoryNext;
   @NonNull
   public final AppCompatImageView ivStoryPlay;
   @NonNull
   public final AppCompatImageView ivZan;
   @NonNull
   public final LinearLayout llControl;
   @NonNull
   public final LinearLayout llDown;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final LinearLayout llFavorite;
   @NonNull
   public final LinearLayout llSeeCai;
   @NonNull
   public final LinearLayout llSeeFavorite;
   @NonNull
   public final LinearLayout llSeeZan;
   @NonNull
   public final LinearLayout llShowText;
   @NonNull
   public final LinearLayout llUp;
   @NonNull
   public final LinearLayout llWeberror;
   @NonNull
   public final RelativeLayout rlListenAndSee;
   @NonNull
   public final RelativeLayout rlListenAndSeePlay;
   @NonNull
   public final RelativeLayout rlListenOnly;
   @NonNull
   public final RelativeLayout rlSeekbar;
   @NonNull
   public final RelativeLayout rlStory;
   @NonNull
   public final RelativeLayout rlWeberror;
   @NonNull
   public final SeekBar seekbar;
   @NonNull
   public final TextView tvBookName;
   @NonNull
   public final TextView tvCai;
   @NonNull
   public final TextView tvCurrentPosition;
   @NonNull
   public final TextView tvErrormsg;
   @NonNull
   public final TextView tvFavorites;
   @NonNull
   public final AppCompatImageView tvListenAndSeePlay;
   @NonNull
   public final TextView tvListenAndSeePosition;
   @NonNull
   public final TextView tvSeeCai;
   @NonNull
   public final TextView tvSeeZan;
   @NonNull
   public final TextView tvStoryTitle;
   @NonNull
   public final TextView tvTotalPosition;
   @NonNull
   public final TextView tvWeberrormsg;
   @NonNull
   public final TextView tvWrite;
   @NonNull
   public final TextView tvZan;
   @NonNull
   public final TitleBarTopBinding vTitleBar;
   @NonNull
   public final TPWebView webView;

   protected ActivityStoryListenWebBinding(
      Object var1,
      View var2,
      int var3,
      ConstraintLayout var4,
      AppCompatImageView var5,
      AppCompatImageView var6,
      AppCompatImageView var7,
      AppCompatImageView var8,
      AppCompatImageView var9,
      AppCompatImageView var10,
      AppCompatImageView var11,
      AppCompatImageView var12,
      AppCompatImageView var13,
      AppCompatImageView var14,
      AppCompatImageView var15,
      LinearLayout var16,
      LinearLayout var17,
      LinearLayout var18,
      LinearLayout var19,
      LinearLayout var20,
      LinearLayout var21,
      LinearLayout var22,
      LinearLayout var23,
      LinearLayout var24,
      LinearLayout var25,
      RelativeLayout var26,
      RelativeLayout var27,
      RelativeLayout var28,
      RelativeLayout var29,
      RelativeLayout var30,
      RelativeLayout var31,
      SeekBar var32,
      TextView var33,
      TextView var34,
      TextView var35,
      TextView var36,
      TextView var37,
      AppCompatImageView var38,
      TextView var39,
      TextView var40,
      TextView var41,
      TextView var42,
      TextView var43,
      TextView var44,
      TextView var45,
      TextView var46,
      TitleBarTopBinding var47,
      TPWebView var48
   ) {
      super(var1, var2, var3);
      this.clSeeControl = var4;
      this.ivCai = var5;
      this.ivFavorite = var6;
      this.ivImage = var7;
      this.ivNetError = var8;
      this.ivSeeCai = var9;
      this.ivSeeFavorite = var10;
      this.ivSeeZan = var11;
      this.ivStoryBefore = var12;
      this.ivStoryNext = var13;
      this.ivStoryPlay = var14;
      this.ivZan = var15;
      this.llControl = var16;
      this.llDown = var17;
      this.llError = var18;
      this.llFavorite = var19;
      this.llSeeCai = var20;
      this.llSeeFavorite = var21;
      this.llSeeZan = var22;
      this.llShowText = var23;
      this.llUp = var24;
      this.llWeberror = var25;
      this.rlListenAndSee = var26;
      this.rlListenAndSeePlay = var27;
      this.rlListenOnly = var28;
      this.rlSeekbar = var29;
      this.rlStory = var30;
      this.rlWeberror = var31;
      this.seekbar = var32;
      this.tvBookName = var33;
      this.tvCai = var34;
      this.tvCurrentPosition = var35;
      this.tvErrormsg = var36;
      this.tvFavorites = var37;
      this.tvListenAndSeePlay = var38;
      this.tvListenAndSeePosition = var39;
      this.tvSeeCai = var40;
      this.tvSeeZan = var41;
      this.tvStoryTitle = var42;
      this.tvTotalPosition = var43;
      this.tvWeberrormsg = var44;
      this.tvWrite = var45;
      this.tvZan = var46;
      this.vTitleBar = var47;
      this.webView = var48;
   }

   public static ActivityStoryListenWebBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ActivityStoryListenWebBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ActivityStoryListenWebBinding)ViewDataBinding.bind(var1, var0, R.layout.activity_story_listen_web);
   }

   @NonNull
   public static ActivityStoryListenWebBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ActivityStoryListenWebBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ActivityStoryListenWebBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ActivityStoryListenWebBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_story_listen_web, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ActivityStoryListenWebBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ActivityStoryListenWebBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_story_listen_web, null, false, var1);
   }
}
