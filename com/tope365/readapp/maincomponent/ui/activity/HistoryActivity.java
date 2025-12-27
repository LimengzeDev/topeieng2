package com.tope365.readapp.maincomponent.ui.activity;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AbsListView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.AbsListView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.HistoryAdapter;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.HistoryInfoModel.HistoryInfoListBean;
import com.tope365.readapp.maincomponent.model.response.HistoryInfoResponse;
import com.tpln.core.storage.TPSKV;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.List;

@Route(
   name = "i小测历史成绩",
   path = "/maincomponent/itesthistory"
)
public class HistoryActivity extends BaseMvcActivity implements OnClickListener {
   private int KTypeOne = 1;
   private int currentPageNum = 1;
   private GridView gridView;
   private boolean hasMore;
   private ImageView ivBack;
   List<HistoryInfoListBean> list;
   private LinearLayout llError;
   private int mType;
   private Context mcontext;
   private HistoryAdapter oldHistory_adapter;
   private int pageSize = 20;
   private TextView tvTitle;

   public HistoryActivity() {
      this.hasMore = false;
   }

   private void assignViews() {
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.gridView = (GridView)this.findViewById(id.gridview_view);
      LinearLayout var1 = (LinearLayout)this.findViewById(id.ll_error);
      this.llError = var1;
      var1.setOnClickListener(this);
      this.ivBack.setOnClickListener(this);
      this.gridView.setOnScrollListener(new OnScrollListener(this) {
         final HistoryActivity this$0;

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
         }
      });
   }

   private void getHistoryList() {
      PostParams var1 = new PostParams();
      StringBuilder var2 = new StringBuilder();
      var2.append(this.pageSize);
      var2.append("");
      var1.addParams("pageSize", var2.toString());
      var2 = new StringBuilder();
      var2.append(this.currentPageNum);
      var2.append("");
      var1.addParams("pageNo", var2.toString());
      if (this.mType == this.KTypeOne) {
         this.toNetWorkNew(NetUrl.LOOKHISTORYORAL, new Gson().toJson(var1), HistoryInfoResponse.class, MyUtils.getString(string.obtaining_historical_results));
      } else {
         this.toNetWorkNew(NetUrl.LOOKHISTORY, new Gson().toJson(var1), HistoryInfoResponse.class, MyUtils.getString(string.obtaining_historical_results));
      }
   }

   private void initAdapter(List<HistoryInfoListBean> var1) {
      this.oldHistory_adapter.b();
      this.oldHistory_adapter.a(var1);
      this.gridView.setAdapter(this.oldHistory_adapter);
      this.gridView.setVisibility(0);
      this.oldHistory_adapter.notifyDataSetChanged();
   }

   private void loadMore() {
      if (this.hasMore) {
         this.currentPageNum++;
         this.getHistoryList();
      }

      this.hasMore = false;
   }

   private void showError() {
      this.gridView.setVisibility(8);
      this.llError.setVisibility(0);
   }

   private void showList() {
      this.gridView.setVisibility(0);
      this.llError.setVisibility(8);
   }

   private void showNone() {
      this.gridView.setVisibility(8);
      this.llError.setVisibility(8);
   }

   public void initBefore() {
   }

   public void initView() {
      this.mcontext = this;
      this.assignViews();
   }

   public void initdata() {
      this.mType = this.getIntent().getIntExtra("testType", 0);
      this.tvTitle.setText(MyUtils.getString(string.history_result));
      if (TPSKVExtKt.getStudySection(TPSKV.INSTANCE) <= 2) {
         this.oldHistory_adapter = new HistoryAdapter(this.mcontext, this.list);
      } else {
         this.oldHistory_adapter = new HistoryAdapter(this.mcontext, this.list);
      }

      this.oldHistory_adapter.g(this.pageSize);
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.ll_error) {
         this.reflash();
      } else if (var2 == id.iv_back) {
         this.finish();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      this.disPross();
      if (var1 != 100) {
         if (var1 == 143) {
            this.setListData((HistoryInfoResponse)var3);
         }
      } else {
         this.setListData((HistoryInfoResponse)var3);
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      if (this.currentPageNum == 1) {
         this.showError();
      }
   }

   public void reflash() {
      this.showNone();
      this.currentPageNum = 1;
      this.hasMore = false;
      this.getHistoryList();
      this.oldHistory_adapter.b();
   }

   public boolean setHasWL() {
      return false;
   }

   public void setListData(HistoryInfoResponse var1) {
      if (var1.code == 200) {
         if (var1.getData() != null) {
            if (this.currentPageNum == 1) {
               List var2 = var1.getData().getList();
               this.list = var2;
               if (var2 != null && !var2.isEmpty()) {
                  this.initAdapter(this.list);
                  if (var1.getData().getEndRow() > this.pageSize) {
                     this.hasMore = true;
                     this.oldHistory_adapter.e(true);
                  }

                  this.showList();
               } else {
                  this.showError();
               }
            } else if (this.gridView != null) {
               this.oldHistory_adapter.e(this.hasMore);
               if (!this.hasMore) {
                  this.showToast(MyUtils.getString(string.menu_nomore_data));
               }

               if (var1.getData() != null && var1.getData() != null && !var1.getData().equals("")) {
                  this.oldHistory_adapter.a(var1.getData().getList());
                  this.oldHistory_adapter.notifyDataSetChanged();
                  this.showList();
               } else {
                  this.hasMore = false;
                  this.oldHistory_adapter.e(false);
                  this.oldHistory_adapter.notifyDataSetChanged();
               }
            }
         } else {
            this.showError();
         }
      } else {
         this.showError();
      }
   }

   public String setTag() {
      return "";
   }

   public int setXMLView() {
      return layout.activity_history_layout;
   }
}
