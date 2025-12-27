package com.tope365.readapp.silentread.ui;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.utils.SilentExamCacheUtils;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.silentread.adapter.PkFriendAdapter;
import com.tope365.readapp.silentread.entity.FriendPKResponse;
import com.tope365.readapp.silentread.entity.RandomPkResponse.RandomPkModel;
import com.tope365.readapp.silentread.listener.FriendItemClickListener;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ToastUtils;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.HashMap;

@Route(
   name = "默读好友列表页面",
   path = "/enread/friends"
)
public class PkFriendsActivity extends BaseMvcActivity implements OnClickListener, FriendItemClickListener {
   private String bookId;
   private RelativeLayout emptyLayout;
   private boolean hasEnterExamTest;
   private ImageView ivBack;
   private ImageView ivPlaceHolder;
   private PkFriendAdapter mAdapter;
   private RecyclerView mRecyclerView;
   private int pageNum = 1;
   private SmartRefreshLayout refreshLayout;
   private TextView tvPlaceHolder;
   private TextView tvRetry;

   public PkFriendsActivity() {
      this.hasEnterExamTest = false;
   }

   private void loadData() {
      if (!NetworkUtilsKt.isNetConnected()) {
         this.loadNetErrorPage();
      } else {
         this.getFriendList(this.getResources().getString(string.loading));
      }
   }

   private void loadNetErrorPage() {
      this.refreshLayout.setVisibility(8);
      this.emptyLayout.setVisibility(0);
      this.tvRetry.setVisibility(0);
      this.ivPlaceHolder.setBackgroundResource(drawable.icon_holder_net_error);
      this.tvPlaceHolder.setText(this.getResources().getString(string.net_error_click_retry));
   }

   private void loadServerErrorPage() {
      if (this.mAdapter.getData().size() == 0) {
         this.refreshLayout.setVisibility(8);
         this.emptyLayout.setVisibility(0);
         this.tvRetry.setVisibility(0);
         this.ivPlaceHolder.setBackgroundResource(drawable.icon_holder_empty);
         this.tvPlaceHolder.setText(this.getResources().getString(string.server_error_retry));
      }
   }

   private void showEmptyLayout() {
      if (this.mAdapter.getData().size() == 0) {
         this.refreshLayout.setVisibility(8);
         this.emptyLayout.setVisibility(0);
         this.tvRetry.setVisibility(8);
         this.ivPlaceHolder.setBackgroundResource(drawable.icon_holder_empty);
         this.tvPlaceHolder.setText(this.getResources().getString(string.no_friend_record));
      } else {
         this.refreshLayout.setVisibility(0);
         this.emptyLayout.setVisibility(8);
      }
   }

   public void getFriendList(String var1) {
      if (NetworkUtilsKt.isNetConnected()) {
         HashMap var2 = new HashMap();
         var2.put("bookId", this.bookId);
         var2.put("pageNo", this.pageNum);
         var2.put("pageSize", 20);
         this.toNetWorkNew(NetUrl.FRIENDMATCH, JsonUtil.INSTANCE.toJson(var2), FriendPKResponse.class, var1);
      } else {
         this.refreshLayout.finishLoadMore();
      }
   }

   public void initBefore() {
      this.bookId = this.getIntent().getExtras().getString("bookID");
   }

   public void initView() {
      this.mRecyclerView = (RecyclerView)this.findViewById(id.recyclerView);
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.emptyLayout = (RelativeLayout)this.findViewById(id.empty_layout);
      this.ivPlaceHolder = (ImageView)this.findViewById(id.iv_place_holder);
      this.tvPlaceHolder = (TextView)this.findViewById(id.tv_place_holder);
      this.tvRetry = (TextView)this.findViewById(id.tv_retry);
      this.refreshLayout = (SmartRefreshLayout)this.findViewById(id.refreshLayout);
      this.tvRetry.setOnClickListener(this);
      this.ivBack.setOnClickListener(this);
      this.refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener(this) {
         final PkFriendsActivity this$0;

         public void onLoadMore(@NonNull RefreshLayout var1) {
         }
      });
   }

   public void initdata() {
      PkFriendAdapter var1 = new PkFriendAdapter(layout.sr_friend_item, null);
      this.mAdapter = var1;
      var1.setMListener(this);
      this.mRecyclerView.setAdapter(this.mAdapter);
      this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
      this.loadData();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.iv_back) {
         if (NoFastClickUtils.isFastClick()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         this.finish();
      } else if (var2 == id.tv_retry) {
         if (NoFastClickUtils.isFastClick()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         this.refreshLayout.setVisibility(0);
         this.emptyLayout.setVisibility(8);
         this.loadData();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onDestroy() {
      super.onDestroy();
      if (this.hasEnterExamTest) {
         SilentExamCacheUtils.pauseCountScreenTime();
      } else {
         SilentExamCacheUtils.resetScreenTime();
      }
   }

   public void onItemClickListener(RandomPkModel var1) {
      if (!NoFastClickUtils.isFastClick()) {
         this.hasEnterExamTest = true;
         Bundle var2 = new Bundle();
         var2.putString("bookID", this.bookId);
         var2.putString("bookBranch", "8");
         var2.putString("pkId", var1.getPkStudentId());
         var2.putString("pkName", var1.getPkStudentName());
         var2.putString("pkHead", var1.getPkPortraitUrl());
         var2.putInt("challenge_type", 2);
         this.toActivity("/enread/randommatch", var2, true);
      }
   }

   protected void onPause() {
      super.onPause();
      SilentExamCacheUtils.pauseCountScreenTime();
   }

   protected void onResume() {
      super.onResume();
      SilentExamCacheUtils.startCountScreenTime();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public <E> void onSuccess(int var1, String var2, E var3) {
      Exception var10000;
      label36: {
         label35: {
            this.disPross();
            this.refreshLayout.finishLoadMore();
            var7 = (FriendPKResponse)var3;
            if (var7 != null) {
               try {
                  if (var7.getCode() == 0 && var7.getData() != null) {
                     this.pageNum++;
                     if (var7.getData().size() == 0) {
                        this.refreshLayout.setEnableLoadMore(false);
                     }
                     break label35;
                  }
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var10001 = false;
                  break label36;
               }
            }

            try {
               this.showEmptyLayout();
               this.showToast(var7.message);
               return;
            } catch (Exception var5) {
               var10000 = var5;
               boolean var9 = false;
               break label36;
            }
         }

         try {
            this.mAdapter.addData(var7.getData());
            this.showEmptyLayout();
            return;
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10 = false;
         }
      }

      Exception var8 = var10000;
      this.showEmptyLayout();
      this.showToast(var8.getMessage());
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.refreshLayout.finishLoadMore();
      this.loadServerErrorPage();
      ToastUtils.show(AppManagerKt.getApplication(), var2);
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return null;
   }

   public int setXMLView() {
      return layout.sr_activity_friends;
   }
}
