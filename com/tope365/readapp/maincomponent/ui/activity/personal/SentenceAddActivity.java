package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.basecommonnet.retrofit.newModel.StudentSentenceTagModel.RecordsBean;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.maincomponent.ui.adapter.FavoriteSentenceAdapter;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.module.message.SplitRequest;
import com.tpln.refactor.R.color;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.string;
import com.tpln.refactor.databinding.ActivitySentenceAddBinding;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import org.json.JSONArray;
import org.json.JSONObject;
import s.h.e.l.l.C;

@Route(
   name = "句子添加",
   path = "/maincomponent/sentence_add"
)
public class SentenceAddActivity extends BaseBlueTitleActivity {
   private String TAG = "SentenceAddActivity";
   private ActivitySentenceAddBinding binding;
   private Intent intent;
   private FavoriteSentenceAdapter mAdapter;
   private Handler mHandler;
   private LinearLayoutManager mLayoutManager;
   private OnClickListener mOnClickListener;
   private OnServerResponseListener onServerResponseListener;
   private RecordsBean sentenceLable;
   private String sentenceTagID = "";

   static {
      C.i(167772183);
   }

   public SentenceAddActivity() {
      this.mHandler = new Handler(this) {
         final SentenceAddActivity this$0;

         public void handleMessage(Message var1) {
         }
      };
      this.mOnClickListener = new OnClickListener(this) {
         final SentenceAddActivity this$0;

         @SensorsDataInstrumented
         public void onClick(View var1) {
         }
      };
      this.onServerResponseListener = new OnServerResponseListener(this) {
         final SentenceAddActivity this$0;

         public void error(int var1, Throwable var2) {
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, BaseModel var3) {
         }
      };
   }

   private void requestSentenceAdd() {
      Map var1 = this.mAdapter.getSelectMap();
      if (var1.size() != 0) {
         if (!NetworkUtilsKt.isNetConnected()) {
            this.showToast(this.getString(string.net_error));
         } else {
            Iterator var2 = var1.entrySet().iterator();
            JSONArray var4 = new JSONArray();

            while (var2.hasNext()) {
               var4.put(
                  String.valueOf(
                     ((com.readapp.basecommonnet.retrofit.newModel.FavoriteSentenceModel.RecordsBean)((Entry)var2.next()).getValue()).getFavoriteSentenceId()
                  )
               );
            }

            try {
               JSONObject var5 = new JSONObject();
               var5.put("addSen", var4);
               var5.put("studentSentenceTagId", this.sentenceTagID);
               SplitRequest.getInstance().sentenceTagAdd(this, var5.toString(), this.onServerResponseListener);
            } catch (Exception var3) {
               var3.printStackTrace();
            }
         }
      }
   }

   public void init() {
      Intent var1 = this.getIntent();
      this.intent = var1;
      RecordsBean var2 = (RecordsBean)var1.getExtras().getSerializable("key_bean");
      this.sentenceLable = var2;
      if (var2 == null) {
         this.showEmpty(id.rel_content, color.transparent, this.getString(string.empty_data));
      } else {
         this.sentenceTagID = String.valueOf(var2.getStudentSentenceTagId());
         LinearLayoutManager var3 = new LinearLayoutManager(this);
         this.mLayoutManager = var3;
         this.binding.recyclerView.setLayoutManager(var3);
         FavoriteSentenceAdapter var4 = new FavoriteSentenceAdapter(this, 200, this.sentenceLable.getSentenceTag());
         this.mAdapter = var4;
         this.binding.recyclerView.setAdapter(var4);
         this.showLoadFragment(color.transparent, this.getString(string.data_isdoing));
         ThreadManager.Companion.getINSTANCE().setExecutors(new c(this));
      }
   }

   protected native void onCreate(Bundle var1);

   protected void onDestroy() {
      super.onDestroy();
      this.mHandler.removeCallbacksAndMessages(null);
   }
}
