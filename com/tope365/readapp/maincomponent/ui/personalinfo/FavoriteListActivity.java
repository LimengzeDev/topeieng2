package com.tope365.readapp.maincomponent.ui.personalinfo;

import android.os.Bundle;
import android.view.View.OnClickListener;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout.Tab;
import com.readapp.basecommon.observer.SynObserver;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.maincomponent.ui.fragment.personal.FavoriteBVFragment;
import com.tope365.readapp.maincomponent.ui.fragment.personal.FavoriteETPFragment;
import com.tope365.readapp.maincomponent.ui.fragment.personal.FavoriteSentenceFragment;
import com.tpln.audiovisual.ui.fragment.AudioVisualLoadFavoriteFragment;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.module.personal.word.FavoriteWordFragment;
import com.tpln.module.quickest.fragment.FavoriteETPListenFragment;
import com.tpln.module.quickest.fragment.FavoriteQuickestFragment;
import com.tpln.refactor.R.string;
import com.tpln.refactor.databinding.ActivityFavoriteListBinding;
import com.tpln.sensors.SensorUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import s.h.e.l.l.C;

@Route(
   name = "收藏列表",
   path = "/maincomponent/favorite"
)
public class FavoriteListActivity extends BaseBlueTitleActivity {
   private final int SYNOBSERVER_BOOK_KEY;
   private final int SYNOBSERVER_ETP_KEY;
   private final int SYNOBSERVER_ETP_LISTEN_KEY;
   private final int SYNOBSERVER_INITIATION_KEY;
   private final int SYNOBSERVER_QUICKEST_KEY;
   private final int SYNOBSERVER_SENTENCE_KEY;
   private final int SYNOBSERVER_VIDEO_KEY;
   private final int SYNOBSERVER_WORD_KEY;
   private String TAG = "FavoriteListActivity";
   private ArrayList<String> arrayList;
   protected ActivityFavoriteListBinding binding;
   protected FavoriteBVFragment bvFragment;
   protected FavoriteETPFragment etpFragment;
   protected FavoriteETPListenFragment etpListenFragment;
   protected int finalCurrentPage = 0;
   protected ArrayList<Fragment> fragments;
   protected Fragment mAvFavoriteFragment;
   private boolean mIsInit4;
   protected OnClickListener mOnClickListener;
   private OnTabSelectedListener mOnTabSelectListener;
   Map<Integer, String> mPageIndexInfo;
   protected FavoriteQuickestFragment quickestFragment;
   protected FavoriteSentenceFragment sentenceFragment;
   protected FavoriteListActivity.SlidingPagerAdapter slidingPagerAdapter;
   protected FavoriteWordFragment wordFragment;

   static {
      C.i(167772185);
   }

   public FavoriteListActivity() {
      this.etpFragment = null;
      this.mAvFavoriteFragment = null;
      this.bvFragment = null;
      this.sentenceFragment = null;
      this.quickestFragment = null;
      this.etpListenFragment = null;
      this.wordFragment = null;
      this.arrayList = new ArrayList<>();
      this.SYNOBSERVER_ETP_KEY = 3;
      this.SYNOBSERVER_INITIATION_KEY = 4;
      this.SYNOBSERVER_BOOK_KEY = 0;
      this.SYNOBSERVER_VIDEO_KEY = 1;
      this.SYNOBSERVER_SENTENCE_KEY = 2;
      this.SYNOBSERVER_QUICKEST_KEY = 5;
      this.SYNOBSERVER_ETP_LISTEN_KEY = 6;
      this.mPageIndexInfo = new HashMap<>();
      this.SYNOBSERVER_WORD_KEY = 5;
      this.mOnTabSelectListener = new OnTabSelectedListener(this) {
         final FavoriteListActivity this$0;

         public void onTabReselected(Tab var1) {
         }

         @SensorsDataInstrumented
         public void onTabSelected(Tab var1) {
         }

         public void onTabUnselected(Tab var1) {
         }
      };
      this.mOnClickListener = new com.tope365.readapp.maincomponent.ui.personalinfo.a(this);
   }

   private void initCurrentAction(int var1) {
      if (var1 == 3) {
         SynObserver var3 = SynObserver.getInstance();
         StringBuilder var2 = new StringBuilder();
         var2.append("FavoriteETPFragment");
         var2.append(var1);
         var3.synEvent(7003, var1, new Object[]{var2.toString()});
      } else if (var1 == 4) {
         L.e("Fragment loadInternet");
         SynObserver var4 = SynObserver.getInstance();
         StringBuilder var7 = new StringBuilder();
         var7.append("FavoriteInitiationFragment");
         var7.append(var1);
         var4.synEvent(7003, var1, new Object[]{var7.toString()});
      } else if (var1 == 1) {
         SynObserver var5 = SynObserver.getInstance();
         StringBuilder var8 = new StringBuilder();
         var8.append("FavoriteSentenceFragment");
         var8.append(var1);
         var5.synEvent(7003, var1, new Object[]{var8.toString()});
      } else {
         SynObserver var9 = SynObserver.getInstance();
         StringBuilder var6 = new StringBuilder();
         var6.append("FavoriteBVFragment");
         var6.append(var1);
         var9.synEvent(7003, var1, new Object[]{var6.toString()});
      }
   }

   public void init() {
      int var3 = this.getIntent().getExtras().getInt("type");
      this.mPageIndexInfo.clear();
      this.mIsInit4 = InternationalConfig.getStatus("initiation4");
      this.fragments = new ArrayList<>();
      int var2;
      if (InternationalConfig.getStatus("ETP")) {
         if (var3 == 1) {
            this.finalCurrentPage = 0;
         }

         this.mPageIndexInfo.put(0, String.valueOf(3));
         FavoriteETPFragment var4 = new FavoriteETPFragment();
         this.etpFragment = var4;
         var4.setUnique(3);
         if (!this.etpFragment.isAdded()) {
            this.fragments.add(this.etpFragment);
            this.arrayList.add(ResourceUtils.getString(string.etp_collection));
         }

         var2 = 0;
      } else {
         var2 = -1;
      }

      int var1 = var2;
      if (InternationalConfig.getStatus("initiationPassbook")) {
         var2++;
         if (var3 == 2) {
            this.finalCurrentPage = var2;
         }

         this.mPageIndexInfo.put(var2, String.valueOf(4));
         AudioVisualLoadFavoriteFragment var16 = new AudioVisualLoadFavoriteFragment();
         this.mAvFavoriteFragment = var16;
         var1 = var2;
         if (!var16.isAdded()) {
            this.fragments.add(this.mAvFavoriteFragment);
            this.arrayList.add(ResourceUtils.getString(string.enlightenment_collection));
            var1 = var2;
         }
      }

      label100: {
         if (!AppManagerKt.isInternationChannel()) {
            var2 = var1;
            if (!InternationalConfig.getStatus("Books")) {
               break label100;
            }
         }

         var1++;
         if (var3 == 3) {
            this.finalCurrentPage = var1;
         }

         this.mPageIndexInfo.put(var1, String.valueOf(0));
         FavoriteBVFragment var17 = new FavoriteBVFragment();
         this.bvFragment = var17;
         var17.setUnique(0);
         var2 = var1;
         if (!this.bvFragment.isAdded()) {
            this.fragments.add(this.bvFragment);
            this.arrayList.add(ResourceUtils.getString(string.book_collection));
            var2 = var1;
         }
      }

      var1 = var2;
      if (InternationalConfig.getStatus("etplistening")) {
         var2++;
         if (var3 == 25) {
            this.finalCurrentPage = var2;
         }

         this.mPageIndexInfo.put(var2, String.valueOf(6));
         FavoriteETPListenFragment var18 = new FavoriteETPListenFragment();
         this.etpListenFragment = var18;
         var18.setUnique(6);
         var1 = var2;
         if (!this.etpListenFragment.isAdded()) {
            this.fragments.add(this.etpListenFragment);
            this.arrayList.add(ResourceUtils.getString(string.etplisten_collection));
            var1 = var2;
         }
      }

      var2 = var1;
      if (InternationalConfig.getStatus("speededUp")) {
         var1++;
         if (var3 == 26) {
            this.finalCurrentPage = var1;
         }

         this.mPageIndexInfo.put(var1, String.valueOf(5));
         FavoriteQuickestFragment var19 = new FavoriteQuickestFragment();
         this.quickestFragment = var19;
         var19.setUnique(1);
         var2 = var1;
         if (!this.quickestFragment.isAdded()) {
            this.fragments.add(this.quickestFragment);
            this.arrayList.add(ResourceUtils.getString(string.quickest_collection));
            var2 = var1;
         }
      }

      var1 = var2;
      if (InternationalConfig.getStatus("oral")) {
         var2++;
         if (var3 == 4) {
            this.finalCurrentPage = var2;
         }

         this.mPageIndexInfo.put(var2, String.valueOf(1));
         FavoriteBVFragment var20 = new FavoriteBVFragment();
         this.bvFragment = var20;
         var20.setUnique(1);
         var1 = var2;
         if (!this.bvFragment.isAdded()) {
            this.fragments.add(this.bvFragment);
            this.arrayList.add(ResourceUtils.getString(string.video_collection));
            var1 = var2;
         }
      }

      label86: {
         if (!AppManagerKt.isInternationChannel()) {
            var2 = var1;
            if (!InternationalConfig.getStatus("Books")) {
               break label86;
            }
         }

         this.mPageIndexInfo.put(++var1, String.valueOf(2));
         FavoriteSentenceFragment var21 = new FavoriteSentenceFragment();
         this.sentenceFragment = var21;
         var21.setUnique(2);
         var2 = var1;
         if (!this.sentenceFragment.isAdded()) {
            this.fragments.add(this.sentenceFragment);
            this.arrayList.add(ResourceUtils.getString(string.sentence_collection));
            var2 = var1;
         }
      }

      if (InternationalConfig.getStatus("ETP3") || InternationalConfig.getStatus("ETP4") || InternationalConfig.getStatus("ETP5")) {
         this.mPageIndexInfo.put(var2 + 1, String.valueOf(5));
         FavoriteWordFragment var22 = new FavoriteWordFragment();
         this.wordFragment = var22;
         if (!var22.isAdded()) {
            this.fragments.add(this.wordFragment);
            this.arrayList.add(ResourceUtils.getString(string.word_collection));
         }
      }

      FavoriteListActivity.SlidingPagerAdapter var23 = new FavoriteListActivity.SlidingPagerAdapter(this, this.getSupportFragmentManager());
      this.slidingPagerAdapter = var23;
      this.binding.relContent.setAdapter(var23);
      ActivityFavoriteListBinding var24 = this.binding;
      var24.tablayout.setupWithViewPager(var24.relContent);
      this.binding.tablayout.addOnTabSelectedListener(this.mOnTabSelectListener);
      this.binding.setListener(this.mOnClickListener);
      Tab var25 = this.binding.tablayout.getTabAt(this.finalCurrentPage);
      if (var25 != null) {
         var25.select();
      }
   }

   protected native void onCreate(Bundle var1);

   protected void onResume() {
      super.onResume();
      SensorUtilsKt.bindTrack("1438493653991682852", new HashMap());
   }

   public class SlidingPagerAdapter extends FragmentPagerAdapter {
      final FavoriteListActivity this$0;

      public SlidingPagerAdapter(FavoriteListActivity var1, FragmentManager var2) {
      }

      public int getCount() {
         return 0;
      }

      public Fragment getItem(int var1) {
         return null;
      }

      public CharSequence getPageTitle(int var1) {
         return null;
      }
   }
}
