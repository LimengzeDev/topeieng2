package com.tope365.readapp.maincomponent.ui.activity.help;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.logincomponent.utils.UserUtil;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.PriceListModel.SendPaymentBean;
import com.tope365.readapp.maincomponent.model.response.PriceListResponse;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.module.exts.TpskvSpExtKt;
import com.tpln.module.pay.PayUtils;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.sensors.SensorUtilsKt;
import java.util.HashMap;

@Route(
   name = "账户信息",
   path = "/maincomponent/accountinfo"
)
public class AccountInfoActivity extends BaseMvcActivity implements OnClickListener {
   private int isExperimental;
   private ImageView ivDivide;
   private LinearLayout ll3G;
   private LinearLayout llPad;
   private LinearLayout llTitle;
   private int payKind = 0;
   private RelativeLayout rlFufei;
   private RelativeLayout rlTitle;
   private TextView tv3GFee;
   private TextView tvHistory;
   private TextView tvMianfei;
   private TextView tvPadFee;
   private TextView tvPay;
   private TextView tvTime;
   private TextView tvTitle;

   private void assignViews() {
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.tvMianfei = (TextView)this.findViewById(id.tv_mianfei);
      this.rlFufei = (RelativeLayout)this.findViewById(id.rl_fufei);
      this.tvTime = (TextView)this.findViewById(id.tv_time);
      this.llTitle = (LinearLayout)this.findViewById(id.ll_title);
      this.ivDivide = (ImageView)this.findViewById(id.iv_divide);
      this.llPad = (LinearLayout)this.findViewById(id.ll_pad);
      this.ll3G = (LinearLayout)this.findViewById(id.ll_3G);
      this.tvPadFee = (TextView)this.findViewById(id.tv_padfee);
      this.tv3GFee = (TextView)this.findViewById(id.tv_3gfee);
      this.tvPay = (TextView)this.findViewById(id.tv_pay);
      this.tvHistory = (TextView)this.findViewById(id.tv_history);
      this.rlTitle.setOnClickListener(this);
      this.tvPay.setOnClickListener(this);
      this.tvHistory.setOnClickListener(this);
   }

   private void getPayInfo() {
      this.toNetWorkNew(NetUrl.GETPRICELIST_URL, null, PriceListResponse.class, null);
   }

   private void toPay() {
      if (this.payKind == 1) {
         Bundle var1 = new Bundle();
         var1.putString("login_agreement_type_key", "no_pay_user_agreement");
         var1.putInt("backPersonalInfo", 1);
         this.toActivity("/logincomponent/agreementwebview", var1, true);
      }
   }

   public void initBefore() {
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      this.tvTitle.setText(string.tclsea_account_info_user);
      if (this.isExperimental == 1) {
         this.tvMianfei.setVisibility(0);
         this.tvTime.setVisibility(8);
      } else {
         this.tvMianfei.setVisibility(8);
         this.tvTime.setVisibility(0);
      }
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.finish();
      } else if (var2 == id.tv_pay) {
         PayUtils.Companion.getInstance().checkPayUrl(this, "iEnglish");
      } else if (var2 == id.tv_history) {
         PayUtils.Companion.getInstance().checkPayHistoryUrl(this, "iEnglish");
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onStop() {
      super.onStop();
      SensorUtilsKt.bindTrack("1438675849889198805", new HashMap());
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      if (var1 == 37) {
         PriceListResponse var4 = (PriceListResponse)var3;
         if (var4.code != 0) {
            this.showToast(var4.message);
         } else if (!var4.getData().getSendPriceList().isEmpty()) {
            if (InternationalConfig.getStatus("accountRenewal")) {
               this.tvPay.setVisibility(0);
            }

            SendPaymentBean var5 = var4.getData().getSendPayment();
            if (var5 != null) {
               var3 = TPSKV.INSTANCE;
               TPSKVExtKt.setSendPaymentID(var3, var5.getSendPaymentID());
               if (var5.getIsPadPay() == 0) {
                  this.payKind = 1;
               } else if (var5.getIsThirdGPay() == 0) {
                  TPSKVExtKt.setSendPriceID(var3, var5.getSendPriceID());
                  this.payKind = 2;
               } else {
                  this.tvPay.setVisibility(8);
               }
            }
         } else {
            this.tvPay.setVisibility(8);
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.showToast(MyUtils.getString(string.error_data));
   }

   public void reflash() {
      SensorUtilsKt.bindTrack("1438844519990762433", new HashMap());
      this.payKind = 0;
      if (this.isExperimental != 1) {
         String var2 = TpskvSpExtKt.getAccountInvalidTime(TPSKV.INSTANCE);
         String var1 = var2;
         if (TextUtils.isEmpty(var2)) {
            var1 = this.getString(string.account_info_user_day_default);
         }

         var2 = var1;
         if (var1.contains(" ")) {
            var2 = var1.split(" ")[0];
         }

         TextView var4 = this.tvTime;
         StringBuilder var3 = new StringBuilder();
         var3.append(this.getString(string.account_info_user_day));
         var3.append(DateUtil.INSTANCE.timeTransformation(var2, 1));
         var4.setText(var3.toString());
         if (InternationalConfig.getStatus("accountRenewal")) {
            this.tvPay.setVisibility(0);
            if (new UserUtil().d()) {
               this.tvHistory.setVisibility(0);
            }
         } else {
            this.tvPay.setVisibility(8);
            this.tvHistory.setVisibility(8);
         }
      }
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getString(string.tclsea_account_info_user);
   }

   public int setXMLView() {
      return layout.activity_account_info;
   }
}
