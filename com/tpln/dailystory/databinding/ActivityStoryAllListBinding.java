package com.tpln.dailystory.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dailystory.R;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public abstract class ActivityStoryAllListBinding extends ViewDataBinding {
   @NonNull
   public final AppCompatImageView ivNetError;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final TextView tvErrormsg;
   @NonNull
   public final AppCompatTextView tvFavorite;
   @NonNull
   public final TitleBarTopBinding vTitleBar;
   @NonNull
   public final XRecyclerView xrvRecyclerView;

   protected ActivityStoryAllListBinding(
      Object var1,
      View var2,
      int var3,
      AppCompatImageView var4,
      LinearLayout var5,
      TextView var6,
      AppCompatTextView var7,
      TitleBarTopBinding var8,
      XRecyclerView var9
   ) {
      super(var1, var2, var3);
      this.ivNetError = var4;
      this.llError = var5;
      this.tvErrormsg = var6;
      this.tvFavorite = var7;
      this.vTitleBar = var8;
      this.xrvRecyclerView = var9;
   }

   public static ActivityStoryAllListBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ActivityStoryAllListBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ActivityStoryAllListBinding)ViewDataBinding.bind(var1, var0, R.layout.activity_story_all_list);
   }

   @NonNull
   public static ActivityStoryAllListBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ActivityStoryAllListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ActivityStoryAllListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ActivityStoryAllListBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_story_all_list, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ActivityStoryAllListBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ActivityStoryAllListBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_story_all_list, null, false, var1);
   }
}
