package com.tope365.readapp.maincomponent.ui.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.text.TextUtils.TruncateAt;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.commonutils.Utils;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.VideoSerialTypeAdapter;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.VideoSerialListModel;
import com.tope365.readapp.maincomponent.model.response.VideoSerialInfoResponse;
import com.tope365.readapp.maincomponent.model.response.VideodeblockInfoResponse;
import com.tope365.readapp.maincomponent.ui.view.olddialog.MovieBuyGoldDialog;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.L;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.HashMap;
import java.util.List;

@Route(
   name = "电影系列列表",
   path = "/maincomponent/videolistbyserial"
)
public class VideoListBySerialActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
   private static int pageSize;
   private int currentPageNum;
   private GridView gvList;
   private boolean hasMore;
   private ImageView ivBack;
   private ImageView ivBackLine;
   private LinearLayout llEmpty;
   private LinearLayout llError;
   private long mFilmID;
   private RelativeLayout rlTitle;
   @Autowired(
      name = "/security/provider_pwd_box"
   )
   SecurityProvider securityProvider;
   private long serialID = -1L;
   private String serialName;
   private TextView tvEmptymsg;
   private TextView tvErrormsg;
   private TextView tvTitle;
   private VideoSerialTypeAdapter videoSerialTypeAdapter;

   public VideoListBySerialActivity() {
      this.currentPageNum = 1;
      this.hasMore = false;
      this.mFilmID = -1L;
   }

   private void assignViews() {
      this.gvList = (GridView)this.findViewById(id.gv_list);
      this.llError = (LinearLayout)this.findViewById(id.ll_error);
      this.tvErrormsg = (TextView)this.findViewById(id.tv_errormsg);
      this.llEmpty = (LinearLayout)this.findViewById(id.ll_empty);
      this.tvEmptymsg = (TextView)this.findViewById(id.tv_emptymsg);
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.ivBackLine = (ImageView)this.findViewById(id.iv_back_line);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.rlTitle.setOnClickListener(this);
      this.llError.setOnClickListener(this);
      this.gvList.setOnScrollListener(new OnScrollListener(this) {
         final VideoListBySerialActivity this$0;

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
         }
      });
      this.gvList.setOnItemClickListener(this);
   }

   private void getList() {
      HashMap var1 = new HashMap();
      StringBuilder var2 = new StringBuilder();
      var2.append(pageSize);
      var2.append("");
      var1.put("pageSize", var2.toString());
      var2 = new StringBuilder();
      var2.append(this.currentPageNum);
      var2.append("");
      var1.put("pageNo", var2.toString());
      var2 = new StringBuilder();
      var2.append(this.serialID);
      var2.append("");
      var1.put("videoSerialId", var2.toString());
      var1.put("filmKind", "1");
      this.toNetWorkNew(
         NetUrl.VIDEOSEARCHBYSERIAL_URL, new Gson().toJson(var1), VideoSerialInfoResponse.class, MyUtils.getString(string.getting_video_list_tip)
      );
   }

   private void initAdapter(List<VideoSerialListModel> var1) {
      this.videoSerialTypeAdapter.b();
      this.videoSerialTypeAdapter.a(var1);
      this.gvList.setAdapter(this.videoSerialTypeAdapter);
      this.gvList.setVisibility(0);
      this.videoSerialTypeAdapter.notifyDataSetChanged();
   }

   private void loadMore() {
      if (this.hasMore) {
         this.currentPageNum++;
         this.getList();
      }

      this.hasMore = false;
   }

   private void showEmpty() {
      this.gvList.setVisibility(8);
      this.llError.setVisibility(8);
      this.llEmpty.setVisibility(0);
   }

   private void showError() {
      this.gvList.setVisibility(8);
      this.llError.setVisibility(0);
      this.llEmpty.setVisibility(8);
   }

   private void showList() {
      this.gvList.setVisibility(0);
      this.llError.setVisibility(8);
      this.llEmpty.setVisibility(8);
   }

   private void showNone() {
      this.gvList.setVisibility(8);
      this.llError.setVisibility(8);
      this.llEmpty.setVisibility(8);
   }

   private void toUnLock(long var1) {
      if (!NoFastClickUtils.isFastClick()) {
         this.mFilmID = var1;
         PostParams var4 = new PostParams();
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append("");
         var4.addParams("filmId", var3.toString());
         this.toNetWorkNew(NetUrl.VIDEOUNLOCK, new Gson().toJson(var4), VideodeblockInfoResponse.class, MyUtils.getString(string.vidio_unlock));
      }
   }

   public void initBefore() {
      Bundle var1 = this.getIntent().getExtras();
      this.serialName = var1.getString("serialName", MyUtils.getString(string.video_series_title));
      this.serialID = var1.getLong("serialId", -1L);
   }

   public void initView() {
      this.assignViews();
      ARouter.getInstance().inject(this);
   }

   public void initdata() {
      this.tvTitle.setText(this.serialName);
      this.tvTitle.setSingleLine();
      this.tvTitle.setMaxWidth(Utils.getApp().getResources().getDimensionPixelOffset(dimen.x800) / 3 * 2);
      this.tvTitle.setEllipsize(TruncateAt.END);
      VideoSerialTypeAdapter var1 = new VideoSerialTypeAdapter(this, null);
      this.videoSerialTypeAdapter = var1;
      var1.g(pageSize);
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.finish();
      } else if (var2 == id.ll_error) {
         this.reflash();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   @SensorsDataInstrumented
   public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
      VideoSerialTypeAdapter var6 = this.videoSerialTypeAdapter;
      if (var6 != null) {
         VideoSerialListModel var7 = (VideoSerialListModel)var6.getItem(var3);
         if (var7.getSerialNum() < 2L) {
            if (var7.getIsLock() == 0L) {
               if (NetworkUtilsKt.isWifi()) {
                  if (NoFastClickUtils.isFastClick()) {
                     SensorsDataAutoTrackHelper.trackListView(var1, var2, var3);
                     return;
                  }

                  var4 = var7.getFilmId();
                  Bundle var10 = new Bundle();
                  var10.putLong("filmId", var4);
                  this.toActivity("/maincomponent/youkuvideo", var10, false);
               } else if (NetworkUtilsKt.is4GWithUs()) {
                  this.showToast(MyUtils.getString(string.vidio_connect_wifi));
               } else {
                  TPSKV var11 = TPSKV.INSTANCE;
                  if (TPSKVExtKt.getVideoListBy(var11).equals("0")) {
                     this.showToast(this.getString(string.wifi_tip));
                     TPSKVExtKt.setVideoListBy(var11, "1");
                  }

                  if (NoFastClickUtils.isFastClick()) {
                     SensorsDataAutoTrackHelper.trackListView(var1, var2, var3);
                     return;
                  }

                  var4 = var7.getFilmId();
                  Bundle var12 = new Bundle();
                  var12.putLong("filmId", var4);
                  this.toActivity("/maincomponent/youkuvideo", var12, false);
               }
            } else {
               this.toUnLock(var7.getFilmId());
            }
         } else {
            this.showToast(MyUtils.getString(string.error_no_corresponding_video));
         }
      }

      SensorsDataAutoTrackHelper.trackListView(var1, var2, var3);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      StringBuilder var7 = new StringBuilder();
      var7.append("type:");
      var7.append(var1);
      var7.append("\njson:");
      var7.append(var2);
      L.e(var7.toString());
      this.disPross();
      if (var1 != 80) {
         if (var1 != 86) {
            if (var1 == 134) {
               BaseResponse var9 = (BaseResponse)var3;
               this.showToast(var9.message);
               if (var9.code == 0) {
                  Bundle var10 = new Bundle();
                  var10.putLong("filmId", this.mFilmID);
                  this.toActivity("/maincomponent/youkuvideo", var10, false);
               }
            }
         } else {
            VideodeblockInfoResponse var11 = (VideodeblockInfoResponse)var3;
            if (var11.code == 0) {
               if (var11.getData() == null) {
                  return;
               }

               if (NetworkUtilsKt.isWifi()) {
                  if (var11.getData().getIsLock() == 0) {
                     Bundle var12 = new Bundle();
                     var12.putLong("filmId", this.mFilmID);
                     this.toActivity("/maincomponent/youkuvideo", var12, false);
                  } else {
                     var3 = new MovieBuyGoldDialog(this);
                     var3.setData(var11.getData());
                     var3.setOnDialogClickListener(new OnMoreDialogClickListener(this, var11) {
                        final VideoListBySerialActivity this$0;
                        final VideodeblockInfoResponse val$baseResponse;

                        public void onDialogClick(TMoreDialogClickEvent var1, Object var2) {
                        }
                     });
                     var3.show();
                  }
               } else if (NetworkUtilsKt.is4GWithUs()) {
                  TPSKV var13 = TPSKV.INSTANCE;
                  if (TPSKVExtKt.getVideoListBySerialActivity(var13).equals("0")) {
                     this.showToast(MyUtils.getString(string.vidio_connect_wifi));
                     TPSKVExtKt.setVideoListBySerialActivity(var13, "1");
                  }
               } else if (var11.getData().getIsLock() == 0) {
                  Bundle var14 = new Bundle();
                  var14.putLong("filmId", this.mFilmID);
                  this.toActivity("/maincomponent/youkuvideo", var14, false);
               } else {
                  var3 = new MovieBuyGoldDialog(this);
                  var3.setData(var11.getData());
                  var3.setOnDialogClickListener(new OnMoreDialogClickListener(this, var11) {
                     final VideoListBySerialActivity this$0;
                     final VideodeblockInfoResponse val$baseResponse;

                     public void onDialogClick(TMoreDialogClickEvent var1, Object var2) {
                     }
                  });
                  var3.show();
               }
            } else {
               this.showToast(var11.message);
            }
         }
      } else {
         VideoSerialInfoResponse var15 = (VideoSerialInfoResponse)var3;
         if (var15.code == 0) {
            if (var15.getData() != null) {
               long var5 = -1L;
               StringBuilder var19 = new StringBuilder();
               var19.append(var15.getData().getTotal());
               var19.append("");
               if (!TextUtils.isEmpty(var19.toString())) {
                  var5 = Long.valueOf(var15.getData().getTotal());
               }

               var1 = this.currentPageNum;
               boolean var4 = true;
               if (var1 == 1) {
                  List var16 = var15.getData().getRecords();
                  if (var16 != null && !var16.isEmpty()) {
                     this.initAdapter(var16);
                     if (var5 > (long)pageSize) {
                        this.hasMore = true;
                        this.videoSerialTypeAdapter.e(true);
                     }

                     this.showList();
                  } else {
                     this.showEmpty();
                  }
               } else {
                  GridView var20 = this.gvList;
                  if (var20 != null) {
                     if (var5 <= (long)(var20.getCount() - 1)) {
                        var4 = false;
                     }

                     this.hasMore = var4;
                     this.videoSerialTypeAdapter.e(var4);
                     if (!this.hasMore) {
                        this.showToast(MyUtils.getString(string.menu_nomore_data));
                     }

                     if (var15.getData() != null && var15.getData() != null && !var15.getData().getRecords().isEmpty()) {
                        this.videoSerialTypeAdapter.a(var15.getData().getRecords());
                        this.videoSerialTypeAdapter.notifyDataSetChanged();
                        this.showList();
                     } else {
                        this.hasMore = false;
                        this.videoSerialTypeAdapter.e(false);
                        this.videoSerialTypeAdapter.notifyDataSetChanged();
                     }
                  }
               }
            } else {
               this.showError();
            }
         } else {
            this.showToast(var15.message);
            this.showEmpty();
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      if (this.currentPageNum == 1 && var1 == 80) {
         this.showError();
      } else if (var1 == 80) {
         this.videoSerialTypeAdapter.e(this.hasMore);
         this.videoSerialTypeAdapter.notifyDataSetChanged();
      }

      if (var1 == 86) {
         this.mFilmID = -1L;
      }
   }

   public void reflash() {
      this.showNone();
      this.currentPageNum = 1;
      this.hasMore = false;
      this.getList();
      this.videoSerialTypeAdapter.b();
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return "视频系列列表";
   }

   public int setXMLView() {
      return layout.activity_seriallist;
   }
}
