package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;
import com.tpln.dub.video.view.SpokenVideoView;

public abstract class DubActivityVideoPreviewBinding extends ViewDataBinding {
   @NonNull
   public final FrameLayout clResult;
   @NonNull
   public final Guideline guidelineH;
   @NonNull
   public final Guideline guidelineW;
   @NonNull
   public final ImageView ivBack;
   @NonNull
   public final LinearLayout llBookerror;
   @NonNull
   public final LinearLayout llSave;
   @NonNull
   public final LinearLayout llSaveSelf;
   @NonNull
   public final TextView tvBookerrormsg;
   @NonNull
   public final TextView tvCompleteContent;
   @NonNull
   public final TextView tvSave;
   @NonNull
   public final TextView tvSaveAndPublish;
   @NonNull
   public final TextView tvSaveSelf;
   @NonNull
   public final TextView tvVideoTitle;
   @NonNull
   public final SpokenVideoView videoView;

   protected DubActivityVideoPreviewBinding(
      Object var1,
      View var2,
      int var3,
      FrameLayout var4,
      Guideline var5,
      Guideline var6,
      ImageView var7,
      LinearLayout var8,
      LinearLayout var9,
      LinearLayout var10,
      TextView var11,
      TextView var12,
      TextView var13,
      TextView var14,
      TextView var15,
      TextView var16,
      SpokenVideoView var17
   ) {
      super(var1, var2, var3);
      this.clResult = var4;
      this.guidelineH = var5;
      this.guidelineW = var6;
      this.ivBack = var7;
      this.llBookerror = var8;
      this.llSave = var9;
      this.llSaveSelf = var10;
      this.tvBookerrormsg = var11;
      this.tvCompleteContent = var12;
      this.tvSave = var13;
      this.tvSaveAndPublish = var14;
      this.tvSaveSelf = var15;
      this.tvVideoTitle = var16;
      this.videoView = var17;
   }

   public static DubActivityVideoPreviewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityVideoPreviewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityVideoPreviewBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_video_preview);
   }

   @NonNull
   public static DubActivityVideoPreviewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityVideoPreviewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityVideoPreviewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityVideoPreviewBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_video_preview, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityVideoPreviewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityVideoPreviewBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_video_preview, null, false, var1);
   }
}
