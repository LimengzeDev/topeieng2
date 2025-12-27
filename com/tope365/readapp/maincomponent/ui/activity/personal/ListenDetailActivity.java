package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View.OnClickListener;
import android.widget.ImageView;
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
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ui.adapter.ListenDetailAdapter;
import com.tope365.readapp.maincomponent.ui.view.ExamWordDialog;
import com.tope365.readapp.maincomponent.ui.view.ListenCommonTipDialog;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.sensors.SensorUtilsKt;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

@Route(
   name = "听力或单词存折详情",
   path = "/maincomponent/Listen_detail"
)
public class ListenDetailActivity extends BaseMvcActivity {
   private static final String TAG = ListenDetailActivity.class.getSimpleName();
   ExamWordDialog examWordDialog;
   private boolean hasMore;
   private Boolean isWord;
   private ImageView ivBack;
   private int lastVisibleItem;
   ListenCommonTipDialog listenCommonTipDialog;
   private ListenDetailAdapter listenDetailAdapter;
   private final OnClickListener mClickListener;
   private int mCurrentPage = 1;
   ListenDetailActivity.MHandler mHandler;
   private OnScrollListener mOnScrollListener;
   private RelativeLayout netError;
   private TextView noData;
   private OnServerResponseListener onServerResponseListener;
   private String readDay;
   private RecyclerView recyclerView;
   private TextView tvTitle;

   public ListenDetailActivity() {
      this.lastVisibleItem = 0;
      this.readDay = "";
      this.isWord = Boolean.FALSE;
      this.mHandler = new ListenDetailActivity.MHandler(this);
      this.mClickListener = new b(this);
      this.mOnScrollListener = new OnScrollListener(this) {
         final ListenDetailActivity this$0;

         public void onScrollStateChanged(RecyclerView var1, int var2) {
         }

         public void onScrolled(RecyclerView var1, int var2, int var3) {
         }
      };
      this.hasMore = false;
      this.onServerResponseListener = new OnServerResponseListener<GrammarPassbookDetailModel>(this) {
         final ListenDetailActivity this$0;

         public void error(int var1, Throwable var2) {
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, BaseModel<GrammarPassbookDetailModel> var3) {
         }
      };
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void loadPage() {
      this.showProgressDialog(this.getString(string.data_isdoing));
      HashMap var2 = new HashMap();
      var2.put("pageNo", this.mCurrentPage);
      var2.put("pageSize", Integer.parseInt("20"));

      Exception var10000;
      label28: {
         boolean var1;
         try {
            var1 = this.isWord;
         } catch (Exception var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label28;
         }

         if (var1) {
            try {
               var2.put("readDay", this.readDay);
               var2.put("flag", 1);
               var2.put("module", "1");
               GrammarHttpRequestUtil.getInstance().getListWordRecordInfo(this, JsonUtil.INSTANCE.toJson(var2), this.onServerResponseListener);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               boolean var9 = false;
            }
         } else {
            try {
               StringBuilder var3 = new StringBuilder();
               var3.append("readDay:");
               var3.append(this.readDay);
               L.d(var3.toString());
               SimpleDateFormat var8 = new SimpleDateFormat("yyyy-MM-dd");
               var2.put("readDay", var8.parse(this.readDay).getTime());
               GrammarHttpRequestUtil.getInstance().getListenDetailList(this, JsonUtil.INSTANCE.toJson(var2), this.onServerResponseListener);
               return;
            } catch (Exception var5) {
               var10000 = var5;
               boolean var10 = false;
            }
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
   }

   public void initBefore() {
   }

   public void initView() {
      this.recyclerView = (RecyclerView)this.findViewById(id.recycler_view);
      this.netError = (RelativeLayout)this.findViewById(id.net_error);
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.netError.setOnClickListener(this.mClickListener);
      this.ivBack.setOnClickListener(this.mClickListener);
      this.noData = (TextView)this.findViewById(id.tv_no_data);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
   }

   public void initdata() {
      if (this.getIntent().getExtras() != null && !TextUtils.isEmpty(this.getIntent().getExtras().getString("key_bean"))) {
         this.readDay = this.getIntent().getExtras().getString("key_bean");
         this.isWord = this.getIntent().getExtras().getBoolean("key_is_word");
      }

      if (this.isWord) {
         this.tvTitle.setText(string.person_info_word);
      }

      this.listenDetailAdapter = new ListenDetailAdapter(this, this.isWord);
      this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
      this.recyclerView.setAdapter(this.listenDetailAdapter);
      this.tvTitle.setOnClickListener(this.mClickListener);
      this.findViewById(id.btn_description).setOnClickListener(this.mClickListener);
      this.recyclerView.addOnScrollListener(this.mOnScrollListener);
   }

   public void onDestroy() {
      super.onDestroy();
      this.mHandler.removeCallbacksAndMessages(null);
   }

   public void reflash() {
      if (this.isWord) {
         SensorUtilsKt.bindTrack("1438235049229582922", new HashMap());
      } else {
         SensorUtilsKt.bindTrack("1438213911991019207", new HashMap());
      }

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
      return layout.activity_listen_detail;
   }

   public void showExamWordDialog() {
      ExamWordDialog var1 = this.examWordDialog;
      if (var1 != null) {
         var1.dismiss();
         this.examWordDialog = null;
      }

      new ExamWordDialog(this, new Function0(this) {
         final ListenDetailActivity this$0;

         public Object invoke() {
            return null;
         }
      }).show();
   }

   public void showGrammarEffectiveTimeDialog() {
      ListenCommonTipDialog var1 = this.listenCommonTipDialog;
      if (var1 != null) {
         var1.dismiss();
         this.listenCommonTipDialog = null;
      }

      new ListenCommonTipDialog(this, new Function0(this) {
         final ListenDetailActivity this$0;

         public Object invoke() {
            return null;
         }
      }).show();
   }

   private static class MHandler extends Handler {
      private final WeakReference<ListenDetailActivity> weakReference;

      public MHandler(ListenDetailActivity var1) {
      }

      public void handleMessage(Message var1) {
      }
   }
}
