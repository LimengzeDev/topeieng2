package com.tope365.readapp.maincomponent.ui.activity;

import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.AbsListView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.crash.EnCrashUtils;
import com.crash.EnBaseCrash.AppFormatCrash;
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.Utils;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.ZanHistoryDetailAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.ZanHistoryDetailAdapter.onClickZanListener;
import com.tope365.readapp.maincomponent.model.bean.ZanHistoryModel;
import com.tope365.readapp.maincomponent.model.response.RankZanResponse;
import com.tope365.readapp.maincomponent.model.response.ZanHistoryResponse;
import com.tope365.readapp.maincomponent.utils.DataUtils;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ToastUtils;
import com.tpln.refactor.R.color;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.ArrayList;
import java.util.HashMap;

@Route(
   name = "排行榜赞列表",
   path = "/maincomponent/rankzanhistorydetail"
)
public class ZanHistoryDetailActivity extends BaseMvcActivity implements OnClickListener, onClickZanListener {
   private int currentIndex;
   private int currentPageNum = 1;
   private ImageView currentZanIv;
   private TextView currentZanTv;
   private boolean hasMore;
   private ImageView ivBack;
   private ImageView ivBackLine;
   private LinearLayout llEmpty;
   private LinearLayout llError;
   private LinearLayout llToday;
   private ListView lvHistory;
   private int pageSize = 20;
   private int rankType;
   private RelativeLayout rlTitle;
   private TextView tvEmptymsg;
   private TextView tvErrormsg;
   private TextView tvTitle;
   private TextView tvToday;
   private ZanHistoryDetailAdapter zanHistoryDetailAdapter;

   public ZanHistoryDetailActivity() {
      this.hasMore = false;
   }

   private void assignViews() {
      this.lvHistory = (ListView)this.findViewById(id.lv_history);
      this.llEmpty = (LinearLayout)this.findViewById(id.ll_empty);
      this.tvEmptymsg = (TextView)this.findViewById(id.tv_emptymsg);
      this.llError = (LinearLayout)this.findViewById(id.ll_error);
      this.llToday = (LinearLayout)this.findViewById(id.ll_totay_date);
      this.tvErrormsg = (TextView)this.findViewById(id.tv_errormsg);
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.ivBackLine = (ImageView)this.findViewById(id.iv_back_line);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.tvToday = (TextView)this.findViewById(id.tv_today);
      this.rlTitle.setOnClickListener(this);
      this.llError.setOnClickListener(this);
      this.lvHistory.setOnScrollListener(new OnScrollListener(this) {
         final ZanHistoryDetailActivity this$0;

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
         }
      });
   }

   private void initAdapter(ArrayList<ZanHistoryModel> var1) {
      this.zanHistoryDetailAdapter.b();
      this.zanHistoryDetailAdapter.a(var1);
      this.lvHistory.setAdapter(this.zanHistoryDetailAdapter);
      this.lvHistory.setVisibility(0);
      this.zanHistoryDetailAdapter.notifyDataSetChanged();
   }

   private void loadMore() {
      if (this.hasMore) {
         this.currentPageNum++;
         this.toGetZanHistory();
      }

      this.hasMore = false;
   }

   private void showEmpty() {
      this.lvHistory.setVisibility(8);
      this.llToday.setVisibility(8);
      this.llError.setVisibility(8);
      this.llEmpty.setVisibility(0);
   }

   private void showError() {
      this.lvHistory.setVisibility(8);
      this.llToday.setVisibility(8);
      this.llError.setVisibility(0);
      this.llEmpty.setVisibility(8);
   }

   private void showList() {
      this.lvHistory.setVisibility(0);
      this.llToday.setVisibility(0);
      this.llError.setVisibility(8);
      this.llEmpty.setVisibility(8);
   }

   private void showNone() {
      this.lvHistory.setVisibility(8);
      this.llToday.setVisibility(8);
      this.llError.setVisibility(8);
      this.llEmpty.setVisibility(8);
   }

   private void toGetZanHistory() {
      HashMap var1 = new HashMap();
      StringBuilder var2 = new StringBuilder();
      var2.append(this.rankType);
      var2.append("");
      var1.put("type", var2.toString());
      var1.put("selectCount", Boolean.TRUE);
      var2 = new StringBuilder();
      var2.append(this.pageSize);
      var2.append("");
      var1.put("pageSize", var2.toString());
      var2 = new StringBuilder();
      var2.append(this.currentPageNum);
      var2.append("");
      var1.put("pageNo", var2.toString());
      this.toNetWorkNew(NetUrl.ZANHISTORY_URL, new Gson().toJson(var1), ZanHistoryResponse.class, this.getResources().getString(string.rank_thumbs_get_list));
   }

   private void toZan(String var1) {
      HashMap var2 = new HashMap();
      var2.put("rankId", var1);
      var2.put("type", this.rankType);
      this.toNetWorkNew(NetUrl.SETRANKUP, new Gson().toJson(var2), RankZanResponse.class, MyUtils.getString(string.rank_upload_data));
   }

   public void initBefore() {
      this.rankType = this.getIntent().getExtras().getInt("rankType", 1);
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      this.tvTitle.setText(MyUtils.getString(string.rank_thumbs_me));
      ZanHistoryDetailAdapter var1 = new ZanHistoryDetailAdapter(this, null);
      this.zanHistoryDetailAdapter = var1;
      var1.g(this.pageSize);
      this.zanHistoryDetailAdapter.j(this);
      this.showNone();
      this.currentPageNum = 1;
      this.hasMore = false;
      this.toGetZanHistory();
      this.zanHistoryDetailAdapter.b();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.finish();
      } else if (var2 == id.ll_error) {
         this.showNone();
         this.currentPageNum = 1;
         this.hasMore = false;
         this.toGetZanHistory();
         this.zanHistoryDetailAdapter.b();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void onClick(TextView var1, ImageView var2, String var3, boolean var4, int var5) {
      this.toZan(var3);
      this.currentZanIv = var2;
      this.currentZanTv = var1;
      this.currentIndex = var5;
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      byte var5 = 0;
      boolean var6 = true;
      if (var1 != 205) {
         if (var1 == 206) {
            this.disPross();
            ZanHistoryResponse var11 = (ZanHistoryResponse)var3;
            if (var11.isSuccess()) {
               var3 = var11.getData();
               if (var3 != null) {
                  if (this.currentPageNum == 1) {
                     ArrayList var12 = var3.getRecords();
                     if (var12 != null && !var12.isEmpty()) {
                        this.initAdapter(var12);
                        if (var3.getTotal() > this.pageSize) {
                           this.hasMore = true;
                           this.zanHistoryDetailAdapter.e(true);
                        }

                        this.tvToday.setText(DataUtils.a());
                        this.showList();
                     } else {
                        this.showEmpty();
                     }
                  } else if (this.lvHistory != null) {
                     if (var3.getTotal() <= this.lvHistory.getCount() - 1) {
                        var6 = false;
                     }

                     this.hasMore = var6;
                     this.zanHistoryDetailAdapter.e(var6);
                     if (!this.hasMore) {
                        this.showToast(this.getResources().getString(string.rank_no_more_data));
                     }

                     if (var3 != null && var3.getRecords().size() != 0) {
                        this.zanHistoryDetailAdapter.a(var3.getRecords());
                        this.zanHistoryDetailAdapter.notifyDataSetChanged();
                        this.showList();
                     } else {
                        this.zanHistoryDetailAdapter.e(false);
                        this.zanHistoryDetailAdapter.notifyDataSetChanged();
                     }
                  }
               } else {
                  this.showError();
               }
            } else {
               this.showToast(var11.message);
               this.showEmpty();
            }
         }
      } else {
         this.disPross();
         RankZanResponse var13 = (RankZanResponse)var3;
         if (var13.isSuccess() && this.currentZanIv != null && this.currentZanTv != null && !TextUtils.isEmpty(var13.getData())) {
            int var4;
            try {
               var4 = Integer.parseInt(this.currentZanTv.getText().toString());
            } catch (Exception var9) {
               EnCrashUtils var8 = EnCrashUtils.a;
               StringBuilder var15 = new StringBuilder();
               var15.append(this.getResources().getString(string.rank_num_error));
               var15.append(var9.getMessage());
               var8.c("DTE003", var15.toString(), new AppFormatCrash());
               var4 = 0;
            }

            label87: {
               String var16 = var13.getData();
               var16.hashCode();
               switch (var16.hashCode()) {
                  case 48:
                     var10 = var5;
                     if (var16.equals("0")) {
                        break label87;
                     }
                     break;
                  case 49:
                     if (var16.equals("1")) {
                        var10 = 1;
                        break label87;
                     }
                  case 50:
                  default:
                     break;
                  case 51:
                     if (var16.equals("3")) {
                        var10 = 2;
                        break label87;
                     }
               }

               var10 = -1;
            }

            switch (var10) {
               case 0:
                  ZanHistoryDetailAdapter var20 = this.zanHistoryDetailAdapter;
                  if (var20 != null) {
                     ZanHistoryModel var21 = (ZanHistoryModel)var20.getItem(this.currentIndex);
                     if (var21 != null) {
                        var21.setUp(var13.getData());
                        StringBuilder var25 = new StringBuilder();
                        var25.append(var4 - 1);
                        var25.append("");
                        var21.setRankUpNum(var25.toString());
                     }
                  }

                  this.currentZanIv.setImageResource(drawable.icon_no_thumbs_up);
                  TextView var26 = this.currentZanTv;
                  StringBuilder var22 = new StringBuilder();
                  var22.append(var4 - 1);
                  var22.append("");
                  var26.setText(var22.toString());
                  this.currentZanTv.setTextColor(Utils.getApp().getResources().getColor(color.text_personal_1));
                  break;
               case 1:
                  ZanHistoryDetailAdapter var17 = this.zanHistoryDetailAdapter;
                  if (var17 != null) {
                     ZanHistoryModel var7 = (ZanHistoryModel)var17.getItem(this.currentIndex);
                     if (var7 != null) {
                        var7.setUp(var13.getData());
                        StringBuilder var18 = new StringBuilder();
                        var18.append(var4 + 1);
                        var18.append("");
                        var7.setRankUpNum(var18.toString());
                     }
                  }

                  this.currentZanIv.setImageResource(drawable.icon_thumbs_up);
                  TextView var24 = this.currentZanTv;
                  StringBuilder var19 = new StringBuilder();
                  var19.append(var4 + 1);
                  var19.append("");
                  var24.setText(var19.toString());
                  this.currentZanTv.setTextColor(Utils.getApp().getResources().getColor(color.title_color_orange));
                  break;
               case 2:
                  ToastUtils.show(AppManagerKt.getApplication(), var13.getMessage());
            }
         }

         StringBuilder var23 = new StringBuilder();
         var23.append(var13.message);
         var23.append("");
         this.showToast(var23.toString());
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      if (this.currentPageNum == 1 && var1 == 206) {
         this.showError();
      }
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getResources().getString(string.rank_thumbs_history);
   }

   public int setXMLView() {
      return layout.activity_zan_history_detail;
   }
}
