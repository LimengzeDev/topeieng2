package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.basecommonnet.retrofit.newModel.StudentSentenceTagModel.RecordsBean;
import com.readapp.common.mvvm.adapter.BaseAdapter.OnItemClickListener;
import com.readapp.common.mvvm.adapter.BaseAdapter.OnItemDeleteClickListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.maincomponent.ui.adapter.LableManagerAdapter;
import com.tope365.readapp.maincomponent.ui.view.SentenceLabelEditDialog;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.module.message.SplitRequest;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.string;
import com.tpln.refactor.databinding.ActivityLableManageBinding;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import s.h.e.l.l.C;

@Route(
   name = "标签管理",
   path = "/maincomponent/lable_manager"
)
public class LabelManageActivity extends BaseBlueTitleActivity {
   private ActivityLableManageBinding binding;
   private int lastVisibleItem;
   private List<RecordsBean> list;
   private boolean loadMore;
   private LableManagerAdapter mAdapter;
   private int mCurrentPage = 1;
   private Handler mHandler;
   private LinearLayoutManager mLayoutManager;
   private OnClickListener mOnClickListener;
   private OnItemClickListener<RecordsBean> mOnItemClickListener;
   private OnItemDeleteClickListener<RecordsBean> mOnItemDeleteClickListener;
   private OnScrollListener mOnScrollListener;
   private String name;
   private OnServerResponseListener onServerResponseListener;
   private SentenceLabelEditDialog sentenceLabelEditDialog;
   private List<RecordsBean> showList;

   static {
      C.i(167772180);
   }

   public LabelManageActivity() {
      this.lastVisibleItem = 0;
      this.loadMore = false;
      this.mHandler = new Handler(this, Looper.getMainLooper()) {
         final LabelManageActivity this$0;

         public void handleMessage(Message var1) {
         }
      };
      this.mOnScrollListener = new OnScrollListener(this) {
         final LabelManageActivity this$0;

         public void onScrollStateChanged(RecyclerView var1, int var2) {
         }

         public void onScrolled(RecyclerView var1, int var2, int var3) {
         }
      };
      this.mOnClickListener = new OnClickListener(this) {
         final LabelManageActivity this$0;

         @SensorsDataInstrumented
         public void onClick(View var1) {
         }
      };
      this.onServerResponseListener = new OnServerResponseListener(this) {
         final LabelManageActivity this$0;

         public void error(int var1, Throwable var2) {
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, BaseModel var3) {
         }
      };
      this.mOnItemClickListener = new OnItemClickListener<RecordsBean>(this) {
         final LabelManageActivity this$0;

         public void onItemClickListener(int var1, RecordsBean var2) {
         }
      };
      this.mOnItemDeleteClickListener = new OnItemDeleteClickListener<RecordsBean>(this) {
         final LabelManageActivity this$0;

         public void onItemDeleteClickListener(int var1, RecordsBean var2) {
         }
      };
   }

   private void deleteItem() {
      RecordsBean var2 = (RecordsBean)this.binding.recyclerView.getTag(id.bean);
      HashMap var1 = new HashMap();
      var1.put("studentSentenceTagId", var2.getStudentSentenceTagId());
      SplitRequest.getInstance().studentSentenceTagDelete(this, JsonUtil.INSTANCE.toJson(var1), this.onServerResponseListener);
   }

   private void etSearchTextChanged() {
      this.binding.labelManageEtSearch.addTextChangedListener(new TextWatcher(this) {
         final LabelManageActivity this$0;

         public void afterTextChanged(Editable var1) {
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }
      });
   }

   private void loadPage() {
      HashMap var1 = new HashMap();
      var1.put("pageSize", "20");
      var1.put("pageNo", String.valueOf(this.mCurrentPage));
      SplitRequest.getInstance().studentSentenceTagList(this, JsonUtil.INSTANCE.toJson(var1), this.onServerResponseListener);
   }

   private void request(String var1) {
      String var2 = var1.trim();
      JSONObject var4 = new JSONObject();

      try {
         var4.put("sentenceTag", var2);
      } catch (JSONException var3) {
         var3.printStackTrace();
      }

      SplitRequest.getInstance().sentenceTagEdit(this, "/english-book-web/studentSentenceTag/insert", var4.toString(), this.onServerResponseListener);
   }

   public void init() {
      this.binding.setListener(this.mOnClickListener);
      LinearLayoutManager var1 = new LinearLayoutManager(this);
      this.mLayoutManager = var1;
      this.binding.recyclerView.setLayoutManager(var1);
      LableManagerAdapter var2 = new LableManagerAdapter(this);
      this.mAdapter = var2;
      var2.setDeleteClickListener(this.mOnItemDeleteClickListener);
      this.mAdapter.setOnItemClickListener(this.mOnItemClickListener);
      this.binding.recyclerView.setAdapter(this.mAdapter);
      this.binding.recyclerView.addOnScrollListener(this.mOnScrollListener);
      this.showLoadDialog(ResourceUtils.getString(string.data_isdoing));
      this.etSearchTextChanged();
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
