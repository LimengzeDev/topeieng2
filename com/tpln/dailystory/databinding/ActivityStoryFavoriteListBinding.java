package com.tpln.dailystory.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dailystory.R;
import com.tpln.view.widget.swipe.SwipeMenuRecyclerView;

public abstract class ActivityStoryFavoriteListBinding extends ViewDataBinding {
   @NonNull
   public final AppCompatImageView ivNetError;
   @NonNull
   public final SwipeMenuRecyclerView listview;
   @NonNull
   public final LinearLayout llEmpty;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final TextView tvEmptymsg;
   @NonNull
   public final TextView tvErrormsg;
   @NonNull
   public final TitleBarTopBinding vTitleBar;

   protected ActivityStoryFavoriteListBinding(
      Object var1,
      View var2,
      int var3,
      AppCompatImageView var4,
      SwipeMenuRecyclerView var5,
      LinearLayout var6,
      LinearLayout var7,
      TextView var8,
      TextView var9,
      TitleBarTopBinding var10
   ) {
      super(var1, var2, var3);
      this.ivNetError = var4;
      this.listview = var5;
      this.llEmpty = var6;
      this.llError = var7;
      this.tvEmptymsg = var8;
      this.tvErrormsg = var9;
      this.vTitleBar = var10;
   }

   public static ActivityStoryFavoriteListBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ActivityStoryFavoriteListBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ActivityStoryFavoriteListBinding)ViewDataBinding.bind(var1, var0, R.layout.activity_story_favorite_list);
   }

   @NonNull
   public static ActivityStoryFavoriteListBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ActivityStoryFavoriteListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ActivityStoryFavoriteListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ActivityStoryFavoriteListBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_story_favorite_list, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ActivityStoryFavoriteListBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ActivityStoryFavoriteListBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_story_favorite_list, null, false, var1);
   }
}
