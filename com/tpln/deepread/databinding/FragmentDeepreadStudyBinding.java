package com.tpln.deepread.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.R;

public abstract class FragmentDeepreadStudyBinding extends ViewDataBinding {
   @NonNull
   public final ImageView drFragmentIvVolumeEnd;
   @NonNull
   public final ImageView drFragmentIvVolumeStart;
   @NonNull
   public final ImageView ivEnd;
   @NonNull
   public final ImageView ivFavorite;
   @NonNull
   public final ImageView ivNetError;
   @NonNull
   public final ImageView ivStart;
   @NonNull
   public final ImageView ivVolume;
   @NonNull
   public final RelativeLayout layoutAddLabel;
   @NonNull
   public final LinearLayout llBookerror;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final ListView lvBook;
   @NonNull
   public final RelativeLayout rlPlay;
   @NonNull
   public final View topLine;
   @NonNull
   public final View tranBgBlack;
   @NonNull
   public final TextView tvBookerrormsg;
   @NonNull
   public final TextView tvErrormsg;

   protected FragmentDeepreadStudyBinding(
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
      RelativeLayout var11,
      LinearLayout var12,
      LinearLayout var13,
      ListView var14,
      RelativeLayout var15,
      View var16,
      View var17,
      TextView var18,
      TextView var19
   ) {
      super(var1, var2, var3);
      this.drFragmentIvVolumeEnd = var4;
      this.drFragmentIvVolumeStart = var5;
      this.ivEnd = var6;
      this.ivFavorite = var7;
      this.ivNetError = var8;
      this.ivStart = var9;
      this.ivVolume = var10;
      this.layoutAddLabel = var11;
      this.llBookerror = var12;
      this.llError = var13;
      this.lvBook = var14;
      this.rlPlay = var15;
      this.topLine = var16;
      this.tranBgBlack = var17;
      this.tvBookerrormsg = var18;
      this.tvErrormsg = var19;
   }

   public static FragmentDeepreadStudyBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static FragmentDeepreadStudyBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (FragmentDeepreadStudyBinding)ViewDataBinding.bind(var1, var0, R.layout.fragment_deepread_study);
   }

   @NonNull
   public static FragmentDeepreadStudyBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static FragmentDeepreadStudyBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static FragmentDeepreadStudyBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (FragmentDeepreadStudyBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_deepread_study, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static FragmentDeepreadStudyBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (FragmentDeepreadStudyBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_deepread_study, null, false, var1);
   }
}
