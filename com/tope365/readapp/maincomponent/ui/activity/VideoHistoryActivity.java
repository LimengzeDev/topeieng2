package com.tope365.readapp.maincomponent.ui.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.VideoHistoryAdapter;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.VideoHistoryModel;
import com.tope365.readapp.maincomponent.model.response.VideoHistoryResponse;
import com.tope365.readapp.maincomponent.model.response.VideodeblockInfoResponse;
import com.tope365.readapp.maincomponent.ui.view.olddialog.MovieBuyGoldDialog;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.HashMap;
import java.util.List;

@Route(
   name = "电影观看历史",
   path = "/maincomponent/videohistory"
)
public class VideoHistoryActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
   private int KCurrentPageNum;
   private int KPageSize = 20;
   private VideoHistoryAdapter mAdapter;
   private long mFilmID;
   private boolean mHasMore;
   private LinearLayout mLayoutEmpty;
   private LinearLayout mLayoutError;
   private RelativeLayout mLayoutTitle;
   private ListView mListview;
   private TextView mTvTitle;
   @Autowired(
      name = "/security/provider_pwd_box"
   )
   SecurityProvider securityProvider;

   public VideoHistoryActivity() {
      this.KCurrentPageNum = 1;
      this.mFilmID = -1L;
      this.mHasMore = false;
   }

   private void findViews() {
      this.mTvTitle = (TextView)this.findViewById(id.tv_title);
      this.mListview = (ListView)this.findViewById(id.listview);
      this.mLayoutError = (LinearLayout)this.findViewById(id.ll_error);
      this.mLayoutEmpty = (LinearLayout)this.findViewById(id.ll_empty);
      RelativeLayout var1 = (RelativeLayout)this.findViewById(id.rl_title);
      this.mLayoutTitle = var1;
      var1.setOnClickListener(this);
      this.mLayoutError.setOnClickListener(this);
      this.mListview.setOnItemClickListener(this);
      this.mListview.setOnScrollListener(new OnScrollListener(this) {
         final VideoHistoryActivity this$0;

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
         }
      });
   }

   private void initAdapter(List<VideoHistoryModel> var1) {
      this.showList();
      this.mAdapter.b();
      this.mAdapter.a(var1);
      this.mListview.setAdapter(this.mAdapter);
      this.mAdapter.notifyDataSetChanged();
   }

   private void loadMore() {
      if (this.mHasMore) {
         this.KCurrentPageNum++;
         this.toGetData();
      }

      this.mHasMore = false;
   }

   private void showEmpty() {
      this.mLayoutEmpty.setVisibility(0);
      this.mLayoutError.setVisibility(8);
      this.mListview.setVisibility(8);
   }

   private void showError() {
      this.mLayoutEmpty.setVisibility(8);
      this.mLayoutError.setVisibility(0);
      this.mListview.setVisibility(8);
   }

   private void showList() {
      this.mLayoutEmpty.setVisibility(8);
      this.mLayoutError.setVisibility(8);
      this.mListview.setVisibility(0);
   }

   private void showNone() {
      this.mLayoutEmpty.setVisibility(8);
      this.mLayoutError.setVisibility(8);
      this.mListview.setVisibility(8);
   }

   private void toGetData() {
      HashMap var1 = new HashMap();
      var1.put("pageSize", this.KPageSize);
      var1.put("pageNo", this.KCurrentPageNum);
      var1.put("filmKind", 1);
      this.toNetWorkNew(
         NetUrl.GETFILMHISTORY, new Gson().toJson(var1), VideoHistoryResponse.class, MyUtils.getString(string.maincomponent_help_data_acquisition)
      );
   }

   private void toUnLock(int var1) {
      if (!NoFastClickUtils.isFastClick()) {
         this.mFilmID = (long)var1;
         PostParams var2 = new PostParams();
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append("");
         var2.addParams("filmId", var3.toString());
         this.toNetWorkNew(NetUrl.VIDEOUNLOCK, new Gson().toJson(var2), VideodeblockInfoResponse.class, this.getResources().getString(string.vidio_unlock));
      }
   }

   public void initBefore() {
   }

   public void initDataNet() {
      this.showNone();
      this.KCurrentPageNum = 1;
      this.mHasMore = false;
      if (this.mAdapter == null) {
         VideoHistoryAdapter var1 = new VideoHistoryAdapter(this, null);
         this.mAdapter = var1;
         var1.g(this.KPageSize);
      }

      this.mAdapter.b();
      this.toGetData();
   }

   public void initView() {
      this.findViews();
      ARouter.getInstance().inject(this);
   }

   public void initdata() {
      this.mTvTitle.setText(MyUtils.getString(string.recently_watched));
      this.initDataNet();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.finish();
      } else if (var2 == id.ll_error) {
         this.initDataNet();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   @SensorsDataInstrumented
   public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
      VideoHistoryAdapter var6 = this.mAdapter;
      if (var6 != null) {
         VideoHistoryModel var7 = (VideoHistoryModel)var6.getItem(var3);
         if (var7.getIsLock() == 0) {
            Bundle var8 = new Bundle();
            var8.putLong("filmId", (long)var7.getFilmID());
            this.toActivity("/maincomponent/youkuvideo", var8, false);
         } else {
            this.toUnLock(var7.getFilmID());
         }
      } else {
         this.showError();
      }

      SensorsDataAutoTrackHelper.trackListView(var1, var2, var3);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      this.disPross();
      if (var1 != 86) {
         if (var1 != 134) {
            if (var1 == 138) {
               this.disPross();
               VideoHistoryResponse var8 = (VideoHistoryResponse)var3;
               if (var8.code == 0 && var8.getData() != null) {
                  long var4 = -1L;
                  var3 = new StringBuilder();
                  var3.append(var8.getData().getTotal());
                  var3.append("");
                  if (!TextUtils.isEmpty(var3.toString())) {
                     var4 = var8.getData().getTotal();
                  }

                  var1 = this.KCurrentPageNum;
                  boolean var6 = true;
                  if (var1 == 1) {
                     List var9 = var8.getData().getRecords();
                     if (var9 != null && !var9.isEmpty()) {
                        this.initAdapter(var9);
                        if (var4 > (long)this.KPageSize) {
                           this.mHasMore = true;
                           this.mAdapter.e(true);
                        }
                     } else {
                        this.showEmpty();
                     }
                  } else {
                     ListView var18 = this.mListview;
                     if (var18 != null) {
                        if (var4 <= (long)(var18.getCount() - 1)) {
                           var6 = false;
                        }

                        this.mHasMore = var6;
                        this.mAdapter.e(var6);
                        if (!this.mHasMore) {
                           this.showToast(MyUtils.getString(string.menu_nomore_data));
                        }

                        List var10 = var8.getData().getRecords();
                        if (var10 != null && !var10.isEmpty()) {
                           this.mAdapter.a(var10);
                           this.mAdapter.notifyDataSetChanged();
                           this.showList();
                        } else {
                           this.mHasMore = false;
                           this.mAdapter.e(false);
                           this.mAdapter.notifyDataSetChanged();
                        }
                     }
                  }
               } else {
                  this.showToast(var8.message);
                  this.showError();
               }
            }
         } else {
            BaseResponse var11 = (BaseResponse)var3;
            this.showToast(var11.message);
            if (var11.code == 0) {
               Bundle var12 = new Bundle();
               var12.putLong("filmId", this.mFilmID);
               this.toActivity("/maincomponent/youkuvideo", var12, false);
            }
         }
      } else {
         VideodeblockInfoResponse var13 = (VideodeblockInfoResponse)var3;
         if (var13.code == 0) {
            if (var13.getData() == null) {
               return;
            }

            if (NetworkUtilsKt.isWifi()) {
               if (var13.getData().getIsLock() == 0) {
                  Bundle var14 = new Bundle();
                  var14.putLong("filmId", this.mFilmID);
                  this.toActivity("/maincomponent/youkuvideo", var14, false);
               } else {
                  MovieBuyGoldDialog var19 = new MovieBuyGoldDialog(this);
                  var19.setData(var13.getData());
                  var19.setOnDialogClickListener(new OnMoreDialogClickListener(this, var13) {
                     final VideoHistoryActivity this$0;
                     final VideodeblockInfoResponse val$baseResponse;

                     public void onDialogClick(TMoreDialogClickEvent var1, Object var2) {
                     }
                  });
                  var19.show();
               }
            } else if (NetworkUtilsKt.is4GWithUs()) {
               TPSKV var15 = TPSKV.INSTANCE;
               if (TPSKVExtKt.isVideoHistory(var15).equals("0")) {
                  this.showToast(MyUtils.getString(string.vidio_connect_wifi));
                  TPSKVExtKt.setVideoHistory(var15, "1");
               }
            } else if (var13.getData().getIsLock() == 0) {
               Bundle var16 = new Bundle();
               var16.putLong("filmId", this.mFilmID);
               this.toActivity("/maincomponent/youkuvideo", var16, false);
            } else {
               MovieBuyGoldDialog var20 = new MovieBuyGoldDialog(this);
               var20.setData(var13.getData());
               var20.setOnDialogClickListener(new OnMoreDialogClickListener(this, var13) {
                  final VideoHistoryActivity this$0;
                  final VideodeblockInfoResponse val$baseResponse;

                  public void onDialogClick(TMoreDialogClickEvent var1, Object var2) {
                  }
               });
               var20.show();
            }
         } else {
            this.showToast(var13.message);
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      this.showError();
      this.mFilmID = -1L;
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return "观看记录";
   }

   public int setXMLView() {
      return layout.activity_video_history;
   }
}
