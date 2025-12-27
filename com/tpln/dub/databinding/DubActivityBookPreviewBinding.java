package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;
import com.tpln.webview.TPWebView;

public abstract class DubActivityBookPreviewBinding extends ViewDataBinding {
   @NonNull
   public final ImageView ivPlayStory;
   @NonNull
   public final DubLayoutTitleBinding layoutTitle;
   @NonNull
   public final LinearLayout llSavePreview;
   @NonNull
   public final RelativeLayout rlStoryPlay;
   @NonNull
   public final SeekBar seekbar;
   @NonNull
   public final TextView tvSave;
   @NonNull
   public final TextView tvStoryStop;
   @NonNull
   public final TextView tvStoryTime;
   @NonNull
   public final TPWebView webView;

   protected DubActivityBookPreviewBinding(
      Object var1,
      View var2,
      int var3,
      ImageView var4,
      DubLayoutTitleBinding var5,
      LinearLayout var6,
      RelativeLayout var7,
      SeekBar var8,
      TextView var9,
      TextView var10,
      TextView var11,
      TPWebView var12
   ) {
      super(var1, var2, var3);
      this.ivPlayStory = var4;
      this.layoutTitle = var5;
      this.llSavePreview = var6;
      this.rlStoryPlay = var7;
      this.seekbar = var8;
      this.tvSave = var9;
      this.tvStoryStop = var10;
      this.tvStoryTime = var11;
      this.webView = var12;
   }

   public static DubActivityBookPreviewBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityBookPreviewBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityBookPreviewBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_book_preview);
   }

   @NonNull
   public static DubActivityBookPreviewBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityBookPreviewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityBookPreviewBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityBookPreviewBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_book_preview, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityBookPreviewBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityBookPreviewBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_book_preview, null, false, var1);
   }
}
