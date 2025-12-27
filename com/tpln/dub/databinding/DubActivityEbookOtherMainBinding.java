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
import com.tpln.dub.R;
import com.tpln.dub.view.AchievementLayoutView;
import com.tpln.dub.widget.NoScrollViewPager;
import com.tpln.dub.widget.PagerSlidingTabStrip;

public abstract class DubActivityEbookOtherMainBinding extends ViewDataBinding {
   @NonNull
   public final PagerSlidingTabStrip PagerSlidingTab;
   @NonNull
   public final AchievementLayoutView achView;
   @NonNull
   public final ImageView ivBack;
   @NonNull
   public final ImageView ivNetError;
   @NonNull
   public final ImageView ivPhoto;
   @NonNull
   public final LinearLayout llError;
   @NonNull
   public final LinearLayout llFans;
   @NonNull
   public final LinearLayout llFollow;
   @NonNull
   public final RelativeLayout llNameArea;
   @NonNull
   public final RelativeLayout rlTitle1;
   @NonNull
   public final TextView tvAddress;
   @NonNull
   public final TextView tvAddressMatch;
   @NonNull
   public final TextView tvErrormsg;
   @NonNull
   public final TextView tvFollow;
   @NonNull
   public final TextView tvFollowContent;
   @NonNull
   public final TextView tvFollowMe;
   @NonNull
   public final TextView tvFollowMeContent;
   @NonNull
   public final TextView tvGuanzhu;
   @NonNull
   public final TextView tvName;
   @NonNull
   public final NoScrollViewPager viewpager;

   protected DubActivityEbookOtherMainBinding(
      Object var1,
      View var2,
      int var3,
      PagerSlidingTabStrip var4,
      AchievementLayoutView var5,
      ImageView var6,
      ImageView var7,
      ImageView var8,
      LinearLayout var9,
      LinearLayout var10,
      LinearLayout var11,
      RelativeLayout var12,
      RelativeLayout var13,
      TextView var14,
      TextView var15,
      TextView var16,
      TextView var17,
      TextView var18,
      TextView var19,
      TextView var20,
      TextView var21,
      TextView var22,
      NoScrollViewPager var23
   ) {
      super(var1, var2, var3);
      this.PagerSlidingTab = var4;
      this.achView = var5;
      this.ivBack = var6;
      this.ivNetError = var7;
      this.ivPhoto = var8;
      this.llError = var9;
      this.llFans = var10;
      this.llFollow = var11;
      this.llNameArea = var12;
      this.rlTitle1 = var13;
      this.tvAddress = var14;
      this.tvAddressMatch = var15;
      this.tvErrormsg = var16;
      this.tvFollow = var17;
      this.tvFollowContent = var18;
      this.tvFollowMe = var19;
      this.tvFollowMeContent = var20;
      this.tvGuanzhu = var21;
      this.tvName = var22;
      this.viewpager = var23;
   }

   public static DubActivityEbookOtherMainBinding bind(@NonNull View var0) {
      return bind(var0, DataBindingUtil.h());
   }

   @Deprecated
   public static DubActivityEbookOtherMainBinding bind(@NonNull View var0, @Nullable Object var1) {
      return (DubActivityEbookOtherMainBinding)ViewDataBinding.bind(var1, var0, R.layout.dub_activity_ebook_other_main);
   }

   @NonNull
   public static DubActivityEbookOtherMainBinding inflate(@NonNull LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.h());
   }

   @NonNull
   public static DubActivityEbookOtherMainBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.h());
   }

   @Deprecated
   @NonNull
   public static DubActivityEbookOtherMainBinding inflate(@NonNull LayoutInflater var0, @Nullable ViewGroup var1, boolean var2, @Nullable Object var3) {
      return (DubActivityEbookOtherMainBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_ebook_other_main, var1, var2, var3);
   }

   @Deprecated
   @NonNull
   public static DubActivityEbookOtherMainBinding inflate(@NonNull LayoutInflater var0, @Nullable Object var1) {
      return (DubActivityEbookOtherMainBinding)ViewDataBinding.inflateInternal(var0, R.layout.dub_activity_ebook_other_main, null, false, var1);
   }
}
