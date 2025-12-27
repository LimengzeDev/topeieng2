package com.tope365.readapp.maincomponent.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.Utils;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.mvc.controller.adapter.BasicListAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.FilmThemeAdapter;
import com.tope365.readapp.maincomponent.model.bean.video.VideoSelectKindDateModel;
import com.tope365.readapp.maincomponent.model.response.VideoSelectKindResponse;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ToastUtils;
import com.tpln.core.utils.ViewUtilsKt;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.ArrayList;
import java.util.HashMap;

@Route(
   name = "视频分类",
   path = "/maincomponent/selectvideokind"
)
public class SelectVideoKindActivity extends BaseMvcActivity implements OnClickListener {
   private ArrayList<BasicListAdapter> adapters = new ArrayList<>();
   private boolean isFromList = false;
   private ImageView ivBack;
   private ImageView ivBackLine;
   private LinearLayout llContainer;
   private RelativeLayout rlTitle;
   private String sectionID;
   private String themeID;
   private String themeName;
   private TextView tvAccpet;
   private TextView tvTitle;
   private long videoCategoryId;
   private String videoCategoryName;
   private ArrayList<VideoSelectKindDateModel> videoSelectKindDateModels;

   private void assignViews() {
      this.tvAccpet = (TextView)this.findViewById(id.tv_accpet);
      this.llContainer = (LinearLayout)this.findViewById(id.ll_container);
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.ivBackLine = (ImageView)this.findViewById(id.iv_back_line);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.tvAccpet.setOnClickListener(this);
      this.rlTitle.setOnClickListener(this);
   }

   private void loadData(ArrayList<VideoSelectKindDateModel> var1) {
      if (var1 != null && !var1.isEmpty()) {
         for (VideoSelectKindDateModel var3 : var1) {
            View var6 = View.inflate(this, layout.item_videosection, null);
            TextView var5 = (TextView)var6.findViewById(id.tv_section);
            GridView var4 = (GridView)var6.findViewById(id.gridview);
            if (!TextUtils.isEmpty(var3.getSectionName())) {
               var5.setText(var3.getSectionName());
            }

            if (var3.getVideoThemeList() != null) {
               FilmThemeAdapter var7 = new FilmThemeAdapter(this, null);
               var7.a(var3.getVideoThemeList());
               var4.setAdapter(var7);
               this.adapters.add(var7);
               ViewUtilsKt.setGridOrListViewHeightBasedOnChildren(var4, 3, Utils.getApp().getResources().getDimensionPixelOffset(dimen.y20));
               this.llContainer.addView(var6);
               var4.setOnItemClickListener(new OnItemClickListener(this, var7, var3) {
                  final SelectVideoKindActivity this$0;
                  final FilmThemeAdapter val$filmThemeAdapter;
                  final VideoSelectKindDateModel val$sectionBean;

                  @SensorsDataInstrumented
                  public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                  }
               });
            }
         }
      }
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      return var1.getAction() == 2 ? true : super.dispatchTouchEvent(var1);
   }

   public void initBefore() {
      Bundle var1 = this.getIntent().getExtras();
      this.videoCategoryId = var1.getLong("VIDEO_CATEGORY_ID", 0L);
      this.videoCategoryName = var1.getString("VIDEO_CATEGORY_NAME", "");
      this.isFromList = var1.getBoolean("isFromList", false);
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      this.tvTitle.setText(this.videoCategoryName.concat(MyUtils.getString(string.filter)));
      HashMap var1 = new HashMap();
      var1.put("videoCategoryId", this.videoCategoryId);
      this.toNetWorkNew(
         NetUrl.VIDEO_SECTION_URL, new Gson().toJson(var1), VideoSelectKindResponse.class, MyUtils.getString(string.video_classification_acquisition_tip)
      );
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.finish();
      } else if (var2 == id.tv_accpet) {
         if (TextUtils.isEmpty(this.themeName) || this.videoCategoryId < 0L || "-1".equals(this.sectionID)) {
            this.showToast(MyUtils.getString(string.selected_video_categories_tip));
         } else if (!this.isFromList) {
            Bundle var3 = new Bundle();
            var3.putString("themeID", this.themeID);
            var3.putString("sectionID", this.sectionID);
            var3.putString("themeName", this.themeName);
            var3.putLong("VIDEO_CATEGORY_ID", this.videoCategoryId);
            var3.putLong("filmKind", 1L);
            this.toActivity("/maincomponent/videokindlist", var3, false);
         } else {
            Bundle var5 = new Bundle();
            var5.putString("themeID", this.themeID);
            var5.putString("sectionID", this.sectionID);
            var5.putString("themeName", this.themeName);
            var5.putLong("videoCategoryId", this.videoCategoryId);
            var5.putLong("filmKind", 1L);
            Intent var4 = new Intent();
            var4.putExtras(var5);
            this.setResult(-1, var4);
            this.finish();
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onDestroy() {
      super.onDestroy();
      this.llContainer.removeAllViews();
      this.adapters.clear();
      this.adapters = null;
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      this.disPross();
      if (var1 == 79) {
         VideoSelectKindResponse var4 = (VideoSelectKindResponse)var3;
         if (var4.code == 0 && var4.getData() != null) {
            ArrayList var5 = var4.getData();
            this.videoSelectKindDateModels = var5;
            this.loadData(var5);
         } else {
            ToastUtils.show(AppManagerKt.getApplication(), MyUtils.getString(string.data_error));
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return "电影筛选";
   }

   public int setXMLView() {
      return layout.activity_select_videokind;
   }
}
