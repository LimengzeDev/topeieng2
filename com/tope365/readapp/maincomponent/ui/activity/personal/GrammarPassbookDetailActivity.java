package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.basecommonnet.retrofit.GrammarHttpRequestUtil;
import com.readapp.basecommonnet.retrofit.newModel.GrammarPassbookDetailModel;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ui.adapter.GrammarPassbookDetailAdapter;
import com.tope365.readapp.maincomponent.ui.adapter.GrammarPassbookDetailAdapter.onCallbackListener;
import com.tope365.readapp.maincomponent.ui.view.GrammarEffectiveTimeDialog;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.HashMap;

@Route(
   name = "语法训练存折详情",
   path = "/maincomponent/grammar_detail"
)
public class GrammarPassbookDetailActivity extends BaseMvcActivity implements OnClickListener {
   private static final String TAG = GrammarPassbookDetailActivity.class.getSimpleName();
   private String createTime;
   private GrammarEffectiveTimeDialog grammarEffectiveTimeDialog;
   private GrammarPassbookDetailAdapter grammarPassbookDetailAdapter;
   private boolean hasMore;
   private int lastVisibleItem;
   private OnClickListener mClickListener;
   private int mCurrentPage = 1;
   private Handler mHandler;
   private OnScrollListener mOnScrollListener;
   private RelativeLayout netError;
   private String newCreateTime;
   private TextView noData;
   private OnServerResponseListener onServerResponseListener;
   private RecyclerView recyclerView;

   public GrammarPassbookDetailActivity() {
      this.lastVisibleItem = 0;
      this.mHandler = new Handler(this) {
         final GrammarPassbookDetailActivity this$0;

         public void handleMessage(Message var1) {
         }
      };
      this.createTime = "";
      this.newCreateTime = "";
      this.mClickListener = new OnClickListener(this) {
         final GrammarPassbookDetailActivity this$0;

         @SensorsDataInstrumented
         public void onClick(View var1) {
         }
      };
      this.mOnScrollListener = new OnScrollListener(this) {
         final GrammarPassbookDetailActivity this$0;

         public void onScrollStateChanged(RecyclerView var1, int var2) {
         }

         public void onScrolled(RecyclerView var1, int var2, int var3) {
         }
      };
      this.hasMore = false;
      this.onServerResponseListener = new OnServerResponseListener<GrammarPassbookDetailModel>(this) {
         final GrammarPassbookDetailActivity this$0;

         public void error(int var1, Throwable var2) {
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, BaseModel<GrammarPassbookDetailModel> var3) {
         }
      };
   }

   private void loadPage() {
      this.showProgressDialog(this.getString(string.data_isdoing));
      HashMap var1 = new HashMap();
      var1.put("pageNo", this.mCurrentPage);
      var1.put("pageSize", Integer.parseInt("20"));
      var1.put("readDay", Integer.parseInt(this.newCreateTime));
      GrammarHttpRequestUtil.getInstance().getGrammarPassbookDetailList(this, JsonUtil.INSTANCE.toJson(var1), this.onServerResponseListener);
   }

   public void initBefore() {
   }

   public void initView() {
      this.recyclerView = (RecyclerView)this.findViewById(id.recycler_view);
      RelativeLayout var1 = (RelativeLayout)this.findViewById(id.net_error);
      this.netError = var1;
      var1.setOnClickListener(this);
      this.noData = (TextView)this.findViewById(id.tv_no_data);
   }

   public void initdata() {
      if (this.getIntent().getExtras() != null && !TextUtils.isEmpty(this.getIntent().getExtras().getString("key_bean"))) {
         this.createTime = this.getIntent().getExtras().getString("key_bean");
      }

      if (!TextUtils.isEmpty(this.createTime)) {
         this.newCreateTime = this.createTime.replace("-", "");
      }

      GrammarPassbookDetailAdapter var1 = new GrammarPassbookDetailAdapter(this);
      this.grammarPassbookDetailAdapter = var1;
      var1.setOnClickValidListener(new onCallbackListener(this) {
         final GrammarPassbookDetailActivity this$0;

         public void onClickValid() {
         }
      });
      this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
      this.recyclerView.setAdapter(this.grammarPassbookDetailAdapter);
      this.findViewById(id.btn_back).setOnClickListener(this.mClickListener);
      this.findViewById(id.btn_description).setOnClickListener(this.mClickListener);
      this.recyclerView.addOnScrollListener(this.mOnScrollListener);
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      super.onClick(var1);
      if (var1.getId() == id.net_error) {
         this.netError.setVisibility(8);
         this.loadPage();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void onDestroy() {
      super.onDestroy();
      this.mHandler.removeCallbacksAndMessages(null);
   }

   public void reflash() {
      if (!NetworkUtilsKt.isNetConnected()) {
         this.mHandler.sendEmptyMessage(5100);
      } else {
         this.mCurrentPage = 1;
         this.loadPage();
      }
   }

   public boolean setHasWL() {
      return true;
   }

   public String setTag() {
      return MyUtils.getString(string.person_info_high_grammar);
   }

   public int setXMLView() {
      return layout.activity_grammar_passbook_detail;
   }

   public void showGrammarEffectiveTimeDialog() {
      GrammarEffectiveTimeDialog var1 = this.grammarEffectiveTimeDialog;
      if (var1 != null) {
         var1.dismiss();
         this.grammarEffectiveTimeDialog = null;
      }

      var1 = new GrammarEffectiveTimeDialog();
      this.grammarEffectiveTimeDialog = var1;
      var1.createDialog(this);
      this.grammarEffectiveTimeDialog.show();
   }
}
