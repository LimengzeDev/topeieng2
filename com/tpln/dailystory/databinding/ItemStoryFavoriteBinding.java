package com.tpln.dailystory.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dailystory.R;
import com.tpln.view.widget.swipe.SwipeLayout;

public abstract class ItemStoryFavoriteBinding extends ViewDataBinding {
   @NonNull
   public final AppCompatImageView ivStoryTitle;
   @NonNull
   public final RelativeLayout rlContent;
   @NonNull
   public final SwipeLayout slRoot;
   @NonNull
   public final TextView tvDelete;
   @NonNull
   public final TextView tvStoryTime;
   @NonNull
   public final TextView tvStoryTitle;

   protected ItemStoryFavoriteBinding(
      Object var1, View var2, int var3, AppCompatImageView var4, RelativeLayout var5, SwipeLayout var6, TextView var7, TextView var8, TextView var9
   ) {
      super(var1, var2, var3);
      this.ivStoryTitle = var4;
      this.rlContent = var5;
      this.slRoot = var6;
      this.tvDelete = var7;
      this.tvStoryTime = var8;
      this.tvStoryTitle = var9;
   }

   public static ItemStoryFavoriteBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static ItemStoryFavoriteBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (ItemStoryFavoriteBinding)ViewDataBinding.bind(var1, var0, R.layout.item_story_favorite);
   }

   @NonNull
   public static ItemStoryFavoriteBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static ItemStoryFavoriteBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static ItemStoryFavoriteBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (ItemStoryFavoriteBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_story_favorite, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static ItemStoryFavoriteBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (ItemStoryFavoriteBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_story_favorite, null, false, var1);
   }
}
