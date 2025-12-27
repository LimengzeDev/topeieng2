package com.tope365.readapp.maincomponent.ui.activity;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.ExchangeReadDayListAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.ExchangeReadDayListAdapter.OnSelectListener;
import com.tope365.readapp.maincomponent.model.response.ExchangeReadDayResponse;
import com.tope365.readapp.maincomponent.ui.view.ExchangeReadDayDialog;
import com.tpln.core.router.provider.OnPwdListener;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.Map;

@Route(
   name = "兑换天数",
   path = "/maincomponent/exchangereaddays"
)
public class ExchangeReadDaysActivity extends BaseMvcActivity {
   private Map exchangeParams;
   private ExchangeReadDayDialog exchangeReadDayDialog;
   private ExchangeReadDayListAdapter exchangeReadDayListAdapter;
   private ImageView ivBack;
   private ListView listview;
   private LinearLayout llError;
   private LinearLayout llList;
   private String msg;
   private RelativeLayout rlTitle1;
   @Autowired(
      name = "/security/provider_pwd_box"
   )
   SecurityProvider securityProvider;
   private int totalGold = 0;
   private int totalNeedGoldNum = 0;
   private TextView tvExchangeDay;
   private TextView tvExchangeInfo;
   private TextView tvExchangeNum;
   private TextView tvTitle;
   private TextView tvTotalDay;

   public ExchangeReadDaysActivity() {
      StringBuilder var1 = new StringBuilder();
      var1.append(MyUtils.getString(string.exchange_read_days_tip));
      var1.append(MyUtils.getString(string.exchange_read_days_tip1));
      var1.append(MyUtils.getString(string.exchange_read_days_tip2));
      var1.append(MyUtils.getString(string.exchange_read_days_tip3));
      this.msg = var1.toString();
   }

   private void assignViews() {
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.rlTitle1 = (RelativeLayout)this.findViewById(id.rl_title_1);
      this.tvTotalDay = (TextView)this.findViewById(id.tv_total_day);
      this.tvExchangeNum = (TextView)this.findViewById(id.tv_exchange_num);
      this.tvExchangeInfo = (TextView)this.findViewById(id.tv_exchange_info);
      this.llList = (LinearLayout)this.findViewById(id.ll_list);
      this.llError = (LinearLayout)this.findViewById(id.ll_error);
      this.listview = (ListView)this.findViewById(id.listview);
      this.tvExchangeDay = (TextView)this.findViewById(id.tv_exchange_day);
      this.tvExchangeInfo.setOnClickListener(this);
      this.llError.setOnClickListener(this);
      this.tvExchangeDay.setOnClickListener(this);
      this.ivBack.setOnClickListener(this);
   }

   private void showData() {
      this.llError.setVisibility(8);
      this.rlTitle1.setVisibility(0);
      this.llList.setVisibility(0);
      this.tvExchangeDay.setVisibility(0);
   }

   private void showError() {
      this.llError.setVisibility(0);
      this.rlTitle1.setVisibility(8);
      this.llList.setVisibility(8);
      this.tvExchangeDay.setVisibility(8);
   }

   private void showNone() {
      this.llError.setVisibility(8);
      this.rlTitle1.setVisibility(8);
      this.llList.setVisibility(8);
      this.tvExchangeDay.setVisibility(8);
   }

   private void toExchange() {
      this.toNetWorkNew(NetUrl.EXCHANGEREADDAY, new Gson().toJson(this.exchangeParams), BaseResponse.class, MyUtils.getString(string.redeeming_tip));
   }

   private void toGetData() {
      this.toNetWorkNew(NetUrl.EXCHANGEREADDAYLIST, "", ExchangeReadDayResponse.class, MyUtils.getString(string.maincomponent_help_data_acquisition));
   }

   public void initBefore() {
   }

   public void initView() {
      this.assignViews();
      ARouter.getInstance().inject(this);
      this.exchangeReadDayListAdapter = new ExchangeReadDayListAdapter(this, null, new OnSelectListener(this) {
         final ExchangeReadDaysActivity this$0;

         public void onSelect(int var1, int var2) {
         }
      });
   }

   public void initdata() {
      this.tvTitle.setText(MyUtils.getString(string.person_info_exchange_time));
      this.showNone();
      this.tvExchangeDay.setEnabled(false);
      this.exchangeReadDayListAdapter.b();
      this.toGetData();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.iv_back) {
         this.finish();
      } else if (var2 == id.tv_exchange_info) {
         ExchangeReadDayDialog var3 = this.exchangeReadDayDialog;
         if (var3 == null) {
            var3 = new ExchangeReadDayDialog();
            this.exchangeReadDayDialog = var3;
            var3.createDialog(this, this.msg);
         } else {
            var3.setContent(this.msg);
         }

         this.exchangeReadDayDialog.show();
      } else if (var2 == id.ll_error) {
         this.initdata();
      } else if (var2 == id.tv_exchange_day) {
         if (this.totalGold < this.totalNeedGoldNum) {
            this.showToast(MyUtils.getString(string.gold_shortage_tip));
         } else {
            SecurityProvider var5 = this.securityProvider;
            if (var5 != null) {
               var5.openThePasswordBox(this, 2, 11, new OnPwdListener(this) {
                  final ExchangeReadDaysActivity this$0;

                  public void onPwdCheckSuccess(FragmentActivity var1, int var2) {
                  }
               });
            }
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onPause() {
      super.onPause();
      ExchangeReadDayDialog var1 = this.exchangeReadDayDialog;
      if (var1 != null) {
         var1.dismiss();
         this.exchangeReadDayDialog = null;
      }
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      this.disPross();
      if (var1 != 233) {
         if (var1 == 234) {
            BaseResponse var6 = (BaseResponse)var3;
            if (var6.code == 0) {
               this.showToast(var6.message);
               this.initdata();
            } else {
               this.showToast(var6.message);
            }
         }
      } else {
         ExchangeReadDayResponse var7 = (ExchangeReadDayResponse)var3;
         if (var7.code == 0) {
            if (var7.getData() != null) {
               var3 = var7.getData();
               StringBuilder var4 = new StringBuilder();
               var4.append(var3.getContinueReadDay());
               var4.append("");
               if (!TextUtils.isEmpty(var4.toString())) {
                  TextView var10 = this.tvTotalDay;
                  StringBuilder var5 = new StringBuilder();
                  var5.append(var3.getContinueReadDay());
                  var5.append(MyUtils.getString(string.day_tip));
                  var10.setText(var5.toString());
               }

               var4 = new StringBuilder();
               var4.append(var3.getExchangeNum());
               var4.append("");
               if (!TextUtils.isEmpty(var4.toString())) {
                  TextView var14 = this.tvExchangeNum;
                  var4 = new StringBuilder();
                  var4.append(var3.getExchangeNum());
                  var4.append("");
                  var14.setText(var4.toString());
               }

               var4 = new StringBuilder();
               var4.append(var3.getGoldNum());
               var4.append("");
               if (!TextUtils.isEmpty(var4.toString())) {
                  this.totalGold = var7.getData().getGoldNum();
               } else {
                  this.totalGold = -1;
               }

               this.showData();
               if (var7.getData().getList() != null && var7.getData().getList().size() != 0) {
                  ExchangeReadDayListAdapter var9 = this.exchangeReadDayListAdapter;
                  if (var9 != null) {
                     var9.a(var7.getData().getList());
                     this.listview.setAdapter(this.exchangeReadDayListAdapter);
                     this.exchangeReadDayListAdapter.notifyDataSetChanged();
                  }

                  this.listview.setVisibility(0);
               } else {
                  this.listview.setVisibility(8);
               }
            } else {
               this.listview.setVisibility(8);
            }
         } else {
            this.showError();
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      if (var1 == 233) {
         this.showError();
      }
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return "兑换连续天数";
   }

   public int setXMLView() {
      return layout.activity_exchange_readday;
   }
}
