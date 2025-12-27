package com.tope365.readapp.maincomponent.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.MenuAlreadyReadListAdapter;
import com.tope365.readapp.maincomponent.model.bean.GetLevelBookListModel;
import com.tope365.readapp.maincomponent.model.response.GetLevelBookListResponse;
import com.tpln.core.storage.TPSKV;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.ArrayList;

@Route(
   name = "已读书籍列表",
   path = "/maincomponent/menualreadyreadlist"
)
public class MenuAlreadyReadListActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
   private MenuAlreadyReadListAdapter adapter;
   private String bookKind;
   private int currentPageNum = 1;
   private boolean hasMore;
   private ImageView ivBack;
   private ImageView ivBackLine;
   private LinearLayout llEmpty;
   private LinearLayout llError;
   private ListView lvReadList;
   private int pageSize = 20;
   private int resultCode;
   private RelativeLayout rlTitle;
   private TextView tvEmptymsg;
   private TextView tvErrormsg;
   private TextView tvTitle;

   public MenuAlreadyReadListActivity() {
      this.hasMore = false;
      this.resultCode = 0;
   }

   private void assignViews() {
      this.lvReadList = (ListView)this.findViewById(id.read_listview);
      this.llEmpty = (LinearLayout)this.findViewById(id.ll_empty);
      this.tvEmptymsg = (TextView)this.findViewById(id.tv_emptymsg);
      this.llError = (LinearLayout)this.findViewById(id.ll_error);
      this.tvErrormsg = (TextView)this.findViewById(id.tv_errormsg);
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.ivBackLine = (ImageView)this.findViewById(id.iv_back_line);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.rlTitle.setOnClickListener(this);
      this.llError.setOnClickListener(this);
      this.lvReadList.setOnItemClickListener(this);
      this.lvReadList.setOnScrollListener(new OnScrollListener(this) {
         final MenuAlreadyReadListActivity this$0;

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
         }
      });
   }

   private void getMaterialList() {
      PostParams var1 = new PostParams();
      StringBuilder var2 = new StringBuilder();
      var2.append(this.pageSize);
      var2.append("");
      var1.addParams("pageSize", var2.toString());
      var2 = new StringBuilder();
      var2.append(this.currentPageNum);
      var2.append("");
      var1.addParams("pageNo", var2.toString());
      var1.addParams("bookKind", this.bookKind);
      this.toNetWorkNew(
         NetUrl.GETALREADYREADLIST_URL,
         new Gson().toJson(var1),
         GetLevelBookListResponse.class,
         this.getResources().getString(string.menu_get_readed_book_list)
      );
   }

   private void initAdapter(ArrayList<GetLevelBookListModel> var1) {
      this.adapter.b();
      this.adapter.a(var1);
      this.lvReadList.setAdapter(this.adapter);
      this.lvReadList.setVisibility(0);
      this.adapter.notifyDataSetChanged();
   }

   private void loadMore() {
      if (this.hasMore) {
         this.currentPageNum++;
         this.getMaterialList();
      }

      this.hasMore = false;
   }

   public void initBefore() {
      Bundle var1 = this.getIntent().getExtras();
      var1.getString("requestTag");
      this.bookKind = var1.getString("type");
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      this.tvTitle.setText(this.getResources().getString(string.menu_readed_list));
      MenuAlreadyReadListAdapter var1 = new MenuAlreadyReadListAdapter(this, null);
      this.adapter = var1;
      var1.g(this.pageSize);
      this.tvEmptymsg.setText(this.getResources().getString(string.menu_no_readed_info));
      this.loadData();
   }

   public void loadData() {
      this.showNone();
      this.currentPageNum = 1;
      this.hasMore = false;
      this.getMaterialList();
      this.adapter.b();
   }

   public void onBackPressed() {
      Intent var1 = new Intent("fromBooklist");
      var1.putExtra("resultCode", "nofinish");
      this.setResult(this.resultCode, var1);
      this.finish();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.ll_error) {
         this.loadData();
      } else if (var2 == id.rl_title) {
         this.onBackPressed();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   @SensorsDataInstrumented
   public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
      String var7 = ((GetLevelBookListModel)this.adapter.getItem(var3)).getBookID();
      String var6 = var7;
      if (TextUtils.isEmpty(var7)) {
         var6 = "0";
      }

      TPSKV.INSTANCE.setStudentBookId(var6);
      Intent var8 = new Intent("fromBooklist");
      var8.putExtra("resultCode", "finish");
      this.setResult(this.resultCode, var8);
      this.sendBroadcast(var8);
      this.finish();
      SensorsDataAutoTrackHelper.trackListView(var1, var2, var3);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      if (var1 == 24) {
         this.disPross();
         GetLevelBookListResponse var7 = (GetLevelBookListResponse)var3;
         if (var7.isSuccess()) {
            if (var7.getData() != null && var7.getData().getRecords() != null) {
               var1 = this.currentPageNum;
               boolean var4 = true;
               boolean var5 = true;
               if (var1 == 1) {
                  ArrayList var8 = var7.getData().getRecords();
                  if (var8 != null && !var8.isEmpty()) {
                     this.initAdapter(var8);
                     if (var8.size() == this.pageSize) {
                        var4 = var5;
                     } else {
                        var4 = false;
                     }

                     this.hasMore = var4;
                     this.adapter.e(var4);
                     this.showList();
                  } else {
                     this.showEmpty();
                  }
               } else if (this.lvReadList != null) {
                  if (var7.getData() != null && var7.getData() != null && !var7.getData().getRecords().isEmpty()) {
                     if (var7.getData().getRecords().size() != this.pageSize) {
                        var4 = false;
                     }

                     this.hasMore = var4;
                     this.adapter.e(var4);
                     if (!this.hasMore) {
                        this.showToast(this.getResources().getString(string.menu_nomore_data));
                     }

                     this.adapter.a(var7.getData().getRecords());
                     this.adapter.notifyDataSetChanged();
                     this.showList();
                  } else {
                     this.hasMore = false;
                     this.adapter.e(false);
                     this.adapter.notifyDataSetChanged();
                  }
               }
            } else {
               this.showError();
            }
         } else {
            this.showToast(var7.message);
            this.showEmpty();
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      if (this.currentPageNum == 1 && var1 == 24) {
         this.showError();
      }
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getResources().getString(string.menu_readed_list);
   }

   public int setXMLView() {
      return layout.activity_haveread;
   }

   public void showEmpty() {
      this.lvReadList.setVisibility(8);
      this.llEmpty.setVisibility(0);
      this.llError.setVisibility(8);
   }

   public void showError() {
      this.lvReadList.setVisibility(8);
      this.llEmpty.setVisibility(8);
      this.llError.setVisibility(0);
   }

   public void showList() {
      this.lvReadList.setVisibility(0);
      this.llEmpty.setVisibility(8);
      this.llError.setVisibility(8);
   }

   public void showNone() {
      this.lvReadList.setVisibility(8);
      this.llEmpty.setVisibility(8);
      this.llError.setVisibility(8);
   }
}
