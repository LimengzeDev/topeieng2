package com.tope365.readapp.maincomponent.ui.activity.learn_circle;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.widget.PagerSlidingTabStrip;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.mvc.fragment.BaseMvcFragment;
import com.tope365.readapp.maincomponent.controller.adapter.PersonalRankFragmentAdapter;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.ArrayList;

@Route(
   name = "排行榜主页",
   path = "/maincomponent/personalrank"
)
public class PersonalRankActivity extends BaseMvcActivity implements OnClickListener {
   private PagerSlidingTabStrip PagerSlidingTab;
   private int currentPosition = 0;
   private boolean isFirst = true;
   private ImageView ivBack;
   private ImageView ivBackLine;
   private PersonalRankFragmentAdapter personalRankFragmentAdapter;
   private RelativeLayout rlTitle;
   private TextView tvTitle;
   private ViewPager viewpager;

   private void assignViews() {
      this.PagerSlidingTab = (PagerSlidingTabStrip)this.findViewById(id.PagerSlidingTab);
      this.viewpager = (ViewPager)this.findViewById(id.viewpager);
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.ivBackLine = (ImageView)this.findViewById(id.iv_back_line);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.rlTitle.setOnClickListener(this);
      this.ivBack.setOnClickListener(this);
      this.ivBackLine.setOnClickListener(this);
   }

   public int eyeProtectionShow() {
      return 1;
   }

   public void initBefore() {
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      this.tvTitle.setText(this.getResources().getString(string.rank_title));
      PersonalRankFragmentAdapter var1 = new PersonalRankFragmentAdapter(this.getSupportFragmentManager());
      this.personalRankFragmentAdapter = var1;
      this.viewpager.setAdapter(var1);
      this.PagerSlidingTab.setViewPager(this.viewpager);
      this.PagerSlidingTab.setOnPageChangeListener(new OnPageChangeListener(this) {
         final PersonalRankActivity this$0;

         public void onPageScrollStateChanged(int var1) {
         }

         public void onPageScrolled(int var1, float var2, int var3) {
         }

         public void onPageSelected(int var1) {
         }
      });
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.iv_back || var2 == id.iv_back_line || var2 == id.rl_title) {
         this.finish();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
   }

   public void onfail(int var1, String var2) {
   }

   public void reflash() {
      if (!this.isFirst) {
         ArrayList var3 = this.personalRankFragmentAdapter.b;
         if (var3 != null && !var3.isEmpty()) {
            int var1 = this.personalRankFragmentAdapter.b.size();
            int var2 = this.currentPosition;
            if (var1 > var2) {
               ((BaseMvcFragment)this.personalRankFragmentAdapter.b.get(var2)).loadData();
            }
         }
      } else {
         this.isFirst = false;
      }
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getResources().getString(string.rank_title);
   }

   public int setXMLView() {
      return layout.activity_personal_rank;
   }
}
