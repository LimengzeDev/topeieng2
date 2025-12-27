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
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.basecommonnet.retrofit.newModel.SentenceDetailModel;
import com.readapp.basecommonnet.retrofit.newModel.SentenceDetailModel.RecordsBean;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.maincomponent.ui.adapter.SentenceDetailAdapter;
import com.tope365.readapp.maincomponent.ui.adapter.SentenceDetailAdapter.OnRereadClickListener;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.module.message.SplitRequest;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.string;
import com.tpln.refactor.databinding.ActivitySentenceDetailBinding;
import java.util.HashMap;
import s.h.e.l.l.C;

@Route(
   name = "习题存折详情",
   path = "/maincomponent/sentence_detail"
)
public class SentenceDetailActivity extends BaseBlueTitleActivity {
   private ActivitySentenceDetailBinding binding;
   private String createTime;
   private int lastVisibleItem;
   private boolean loadMore;
   private SentenceDetailAdapter mAdapter;
   private int mCurrentPage = 1;
   private Handler mHandler;
   private LinearLayoutManager mLayoutManager;
   private OnRereadClickListener mOnRereadClickListener;
   private OnScrollListener mOnScrollListener;
   private OnServerResponseListener onServerResponseListener;

   static {
      C.i(167772184);
   }

   public SentenceDetailActivity() {
      this.loadMore = false;
      this.createTime = "";
      this.mHandler = new Handler(this) {
         final SentenceDetailActivity this$0;

         public void handleMessage(Message var1) {
         }
      };
      this.mOnScrollListener = new OnScrollListener(this) {
         final SentenceDetailActivity this$0;

         public void onScrollStateChanged(RecyclerView var1, int var2) {
         }

         public void onScrolled(RecyclerView var1, int var2, int var3) {
         }
      };
      this.onServerResponseListener = new OnServerResponseListener<SentenceDetailModel>(this) {
         final SentenceDetailActivity this$0;

         public void error(int var1, Throwable var2) {
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, BaseModel<SentenceDetailModel> var3) {
         }
      };
      this.mOnRereadClickListener = new OnRereadClickListener(this) {
         final SentenceDetailActivity this$0;

         public void onRereadClickListener(int var1, RecordsBean var2) {
         }
      };
   }

   private void loadPage() {
      HashMap var1 = new HashMap();
      var1.put("pageNo", this.mCurrentPage);
      var1.put("exerciseDate", this.createTime);
      SplitRequest.getInstance().studentAnswerPaperList(this, JsonUtil.INSTANCE.toJson(var1), this.onServerResponseListener);
   }

   public void init() {
      LinearLayoutManager var1 = new LinearLayoutManager(this);
      this.mLayoutManager = var1;
      this.binding.recyclerView.setLayoutManager(var1);
      SentenceDetailAdapter var2 = new SentenceDetailAdapter(this);
      this.mAdapter = var2;
      var2.setRereadClickListener(this.mOnRereadClickListener);
      this.findViewById(id.iv_back).setOnClickListener(new OnClickListener(this) {
         final SentenceDetailActivity this$0;

         @SensorsDataInstrumented
         public void onClick(View var1) {
         }
      });
      this.binding.recyclerView.setAdapter(this.mAdapter);
      this.showLoadDialog(this.getString(string.data_isdoing));
      this.binding.recyclerView.addOnScrollListener(this.mOnScrollListener);
      this.createTime = this.getIntent().getExtras().getString("key_bean");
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
