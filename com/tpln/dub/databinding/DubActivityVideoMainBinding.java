package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
import com.tpln.dub.video.view.SpokenVideoView;
import com.tpln.dub.view.MyStrokeTextView;
import com.tpln.dub.view.NoScrollListView;

public abstract class DubActivityVideoMainBinding extends ViewDataBinding {
   @NonNull
   public final FrameLayout clResult;
   @NonNull
   public final ImageView ivBack;
   @NonNull
   public final ImageView ivIcon;
   @NonNull
   public final ImageView ivOption;
   @NonNull
   public final ImageView ivSkip;
   @NonNull
   public final View layoutFoot;
   @NonNull
   public final LinearLayout llBookerror;
   @NonNull
   public final RelativeLayout llClipsPort;
   @NonNull
   public final NoScrollListView lvBook;
   @NonNull
   public final RecyclerView optionRv;
   @NonNull
   public final TextView tvBookerrormsg;
   @NonNull
   public final MyStrokeTextView tvSrt;
   @NonNull
   public final SpokenVideoView videoView;

   protected DubActivityVideoMainBinding(
      Object var1,
      View var2,
      int var3,
      FrameLayout var4,
      ImageView var5,
      ImageView var6,
      ImageView var7,
      ImageView var8,
      View var9,
      LinearLayout var10,
      RelativeLayout var11,
      NoScrollListView var12,
      RecyclerView var13,
      TextView var14,
      MyStrokeTextView var15,
      SpokenVideoView var16
   ) {
      super(var1, var2, var3);
      this.clResult = var4;
      this.ivBack = var5;
      this.ivIcon = var6;
      this.ivOption = var7;
      this.ivSkip = var8;
      this.layoutFoot = var9;
      this.llBookerror = var10;
      this.llClipsPort = var11;
      this.lvBook = var12;
      this.optionRv = var13;
      this.tvBookerrormsg = var14;
      this.tvSrt = var15;
      this.videoView = var16;
   }

   public static DubActivityVideoMainBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityVideoMainBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityVideoMainBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_video_main);
   }

   @NonNull
   public static DubActivityVideoMainBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityVideoMainBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityVideoMainBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityVideoMainBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_video_main, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityVideoMainBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityVideoMainBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_video_main, null, false, var1);
   }
}
