package com.tpln.dub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.R;

public abstract class DubActivityEbookFollowListBinding extends ViewDataBinding {
   @NonNull
   public final DubLayoutEbookOtherBgBinding bgOther;
   @NonNull
   public final DubLayoutEbookBgBinding bgSelf;
   @NonNull
   public final ImageView ivNetError;
   @NonNull
   public final DubLayoutTitleBinding layoutTitle;
   @NonNull
   public final ListView listview;
   @NonNull
   public final LinearLayout llEmpty;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final TextView tvEmptymsg;
   @NonNull
   public final TextView tvErrormsg;
   @NonNull
   public final TextView tvTotal;

   protected DubActivityEbookFollowListBinding(
      Object var1,
      View var2,
      int var3,
      DubLayoutEbookOtherBgBinding var4,
      DubLayoutEbookBgBinding var5,
      ImageView var6,
      DubLayoutTitleBinding var7,
      ListView var8,
      LinearLayout var9,
      LinearLayout var10,
      TextView var11,
      TextView var12,
      TextView var13
   ) {
      super(var1, var2, var3);
      this.bgOther = var4;
      this.bgSelf = var5;
      this.ivNetError = var6;
      this.layoutTitle = var7;
      this.listview = var8;
      this.llEmpty = var9;
      this.llError = var10;
      this.tvEmptymsg = var11;
      this.tvErrormsg = var12;
      this.tvTotal = var13;
   }

   public static DubActivityEbookFollowListBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityEbookFollowListBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityEbookFollowListBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_ebook_follow_list);
   }

   @NonNull
   public static DubActivityEbookFollowListBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityEbookFollowListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityEbookFollowListBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityEbookFollowListBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_ebook_follow_list, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityEbookFollowListBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityEbookFollowListBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_ebook_follow_list, null, false, var1);
   }
}
