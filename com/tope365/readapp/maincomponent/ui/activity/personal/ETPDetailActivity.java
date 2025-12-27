package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.AppUtils;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.personal.ETPDetailModel;
import com.tope365.readapp.maincomponent.net.HttpRequestUtil;
import com.tope365.readapp.maincomponent.ui.adapter.ETPDetailAdapter;
import com.tpln.core.storage.TPSKV;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.string;
import com.tpln.refactor.databinding.ActivityEtpDetailBinding;
import java.util.HashMap;
import java.util.List;
import s.h.e.l.l.C;

@Route(
   name = "ETP存折详情",
   path = "/maincomponent/etp_detail"
)
public class ETPDetailActivity extends BaseBlueTitleActivity {
   private ActivityEtpDetailBinding binding;
   private String createTime;
   private int lastVisibleItem;
   private ETPDetailAdapter mAdapter;
   private int mCurrentPage = 1;
   private Handler mHandler;
   private LinearLayoutManager mLayoutManager;
   private OnScrollListener mOnScrollListener;
   private String newcreateTime;
   private OnServerResponseListener onServerResponseListener;

   static {
      C.i(167772179);
   }

   public ETPDetailActivity() {
      this.createTime = "";
      this.mHandler = new Handler(this) {
         final ETPDetailActivity this$0;

         public void handleMessage(Message var1) {
         }
      };
      this.mOnScrollListener = new OnScrollListener(this) {
         final ETPDetailActivity this$0;

         public void onScrollStateChanged(RecyclerView var1, int var2) {
         }

         public void onScrolled(RecyclerView var1, int var2, int var3) {
         }
      };
      this.onServerResponseListener = new OnServerResponseListener<List<ETPDetailModel>>(this) {
         final ETPDetailActivity this$0;

         public void error(int var1, Throwable var2) {
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, BaseModel<List<ETPDetailModel>> var3) {
         }
      };
   }

   private void loadPage() {
      HashMap var2 = new HashMap();
      var2.put("studentID", TPSKVExtKt.getUserId(TPSKV.INSTANCE));
      String var1 = this.createTime;
      if (var1 != null) {
         this.newcreateTime = var1.replace("-", "");
      }

      var2.put("readDay", this.newcreateTime);
      var2.put("pageSize", "20");
      var2.put("pageNo", String.valueOf(this.mCurrentPage));
      var2.put("_", String.valueOf(AppUtils.getSystemTime()));
      HttpRequestUtil.e().a(this, var2, this.onServerResponseListener);
   }

   public void init() {
      this.createTime = this.getIntent().getExtras().getString("key_bean");
      LinearLayoutManager var1 = new LinearLayoutManager(this);
      this.mLayoutManager = var1;
      this.binding.recyclerView.setLayoutManager(var1);
      this.mAdapter = new ETPDetailAdapter(this);
      this.findViewById(id.rl_title).setOnClickListener(new OnClickListener(this) {
         final ETPDetailActivity this$0;

         @SensorsDataInstrumented
         public void onClick(View var1) {
         }
      });
      this.binding.recyclerView.setAdapter(this.mAdapter);
      this.showLoadDialog(this.getString(string.data_isdoing));
      this.binding.recyclerView.addOnScrollListener(this.mOnScrollListener);
   }

   protected native void onCreate(Bundle var1);

   protected void onDestroy() {
      super.onDestroy();
      this.mHandler.removeCallbacksAndMessages(null);
   }

   protected void onResume() {
      super.onResume();
      this.mCurrentPage = 1;
      this.loadPage();
   }
}
