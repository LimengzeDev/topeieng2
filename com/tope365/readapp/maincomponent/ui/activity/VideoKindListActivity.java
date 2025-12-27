package com.tope365.readapp.maincomponent.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.VideoTypeAdapter;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.VideoInfoModel;
import com.tope365.readapp.maincomponent.model.response.VideoInfoListResponse;
import com.tope365.readapp.maincomponent.model.response.VideodeblockInfoResponse;
import com.tope365.readapp.maincomponent.ui.view.olddialog.MovieBuyGoldDialog;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.L;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.HashMap;
import java.util.List;

@Route(
   name = "视频分类详情列表",
   path = "/maincomponent/videokindlist"
)
public class VideoKindListActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
   private static int pageSize;
   private int currentPageNum = 1;
   private long filmKind;
   private GridView gvList;
   private boolean hasMore = false;
   private ImageView ivBack;
   private ImageView ivBackLine;
   private LinearLayout llEmpty;
   private LinearLayout llError;
   private LinearLayout llList;
   private long mFilmID = -1L;
   private RelativeLayout rlTitle;
   private String sectionID;
   @Autowired(
      name = "/security/provider_pwd_box"
   )
   SecurityProvider securityProvider;
   private String themeID;
   private String themeName;
   private TextView tvErrormsg;
   private TextView tvSelectkind;
   private TextView tvThemeName;
   private TextView tvTitle;
   private long videoCategoryId;
   private VideoTypeAdapter videoTypeAdapter;

   private void assignViews() {
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.ivBackLine = (ImageView)this.findViewById(id.iv_back_line);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.tvSelectkind = (TextView)this.findViewById(id.tv_selectkind);
      this.tvThemeName = (TextView)this.findViewById(id.tv_theme_name);
      this.llList = (LinearLayout)this.findViewById(id.ll_list);
      this.gvList = (GridView)this.findViewById(id.gv_list);
      this.llError = (LinearLayout)this.findViewById(id.ll_error);
      this.llEmpty = (LinearLayout)this.findViewById(id.ll_empty);
      this.tvErrormsg = (TextView)this.findViewById(id.tv_errormsg);
      this.tvSelectkind.setOnClickListener(this);
      this.rlTitle.setOnClickListener(this);
      this.llError.setOnClickListener(this);
      this.gvList.setOnScrollListener(new OnScrollListener(this) {
         final VideoKindListActivity this$0;

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
         }
      });
      this.gvList.setOnItemClickListener(this);
   }

   private void getThemeList() {
      HashMap var1 = new HashMap();
      var1.put("videoCategoryId", this.videoCategoryId);
      var1.put("filmKind", 1);
      var1.put("pageNo", this.currentPageNum);
      var1.put("pageSize", pageSize);
      var1.put("videoSectionId", this.sectionID);
      var1.put("videoThemeId", this.themeID);
      this.toNetWorkNew(NetUrl.VIDEOSEARCHBYTHEME_URL, new Gson().toJson(var1), VideoInfoListResponse.class, MyUtils.getString(string.getting_video_list_tip));
   }

   private void initAdapter(List<VideoInfoModel> var1) {
      this.videoTypeAdapter.b();
      this.videoTypeAdapter.a(var1);
      this.gvList.setAdapter(this.videoTypeAdapter);
      this.gvList.setVisibility(0);
      this.videoTypeAdapter.notifyDataSetChanged();
   }

   private void loadMore() {
      if (this.hasMore) {
         this.currentPageNum++;
         this.getThemeList();
      }

      this.hasMore = false;
   }

   private void showEmpty() {
      this.llList.setVisibility(8);
      this.llError.setVisibility(8);
      this.llEmpty.setVisibility(0);
   }

   private void showError() {
      this.llList.setVisibility(8);
      this.llError.setVisibility(0);
      this.llEmpty.setVisibility(8);
   }

   private void showList() {
      this.llList.setVisibility(0);
      this.llError.setVisibility(8);
      this.llEmpty.setVisibility(8);
   }

   private void showNone() {
      this.llList.setVisibility(8);
      this.llError.setVisibility(8);
      this.llEmpty.setVisibility(8);
   }

   private void toUnLock(long var1) {
      if (!NoFastClickUtils.isFastClick()) {
         this.mFilmID = var1;
         PostParams var3 = new PostParams();
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("");
         var3.addParams("filmId", var4.toString());
         this.toNetWorkNew(NetUrl.VIDEOUNLOCK, new Gson().toJson(var3), VideodeblockInfoResponse.class, MyUtils.getString(string.vidio_unlock));
      }
   }

   public void initBefore() {
      Bundle var1 = this.getIntent().getExtras();
      this.themeName = var1.getString("themeName", "ALL");
      this.themeID = var1.getString("themeID");
      this.filmKind = var1.getLong("filmKind");
      this.sectionID = var1.getString("sectionID");
      this.videoCategoryId = var1.getLong("VIDEO_CATEGORY_ID");
      this.videoCategoryId = var1.getLong("VIDEO_CATEGORY_ID", 0L);
   }

   public void initView() {
      this.assignViews();
      ARouter.getInstance().inject(this);
   }

   public void initdata() {
      this.tvTitle.setText(MyUtils.getString(string.vidio_title));
      VideoTypeAdapter var1 = new VideoTypeAdapter(this, null, this.filmKind);
      this.videoTypeAdapter = var1;
      var1.g(pageSize);
   }

   protected void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      if (var1 == 0 && var2 == -1) {
         Bundle var4 = var3.getExtras();
         this.themeName = var4.getString("themeName", "ALL");
         this.themeID = var4.getString("themeID");
         this.sectionID = var4.getString("sectionID");
         this.videoCategoryId = (long)var4.getInt("videoCategoryId");
      }
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.finish();
      } else if (var2 == id.ll_error) {
         this.reflash();
      } else if (var2 == id.tv_selectkind) {
         Bundle var3 = new Bundle();
         var3.putBoolean("isFromList", false);
         var3.putLong("VIDEO_CATEGORY_ID", this.videoCategoryId);
         this.toActivityForResult("/maincomponent/selectvideokind", var3, 0);
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   @SensorsDataInstrumented
   public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
      VideoTypeAdapter var6 = this.videoTypeAdapter;
      if (var6 != null) {
         VideoInfoModel var7 = (VideoInfoModel)var6.getItem(var3);
         if (this.filmKind != 1L || var7.getSerialNum() >= 2) {
            String var14 = var7.getSerialName();
            var4 = var7.getVideoSerialId();
            Bundle var15 = new Bundle();
            var15.putLong("serialId", var4);
            var15.putString("serialName", var14);
            this.toActivity("/maincomponent/videolistbyserial", var15, false);
         } else if (var7.getIsLock() == 0) {
            if (NetworkUtilsKt.isWifi()) {
               if (NoFastClickUtils.isFastClick()) {
                  SensorsDataAutoTrackHelper.trackListView(var1, var2, var3);
                  return;
               }

               var4 = var7.getFilmId();
               Bundle var11 = new Bundle();
               var11.putLong("filmId", var4);
               this.toActivity("/maincomponent/youkuvideo", var11, false);
            } else if (NetworkUtilsKt.is4GWithUs()) {
               this.showToast(MyUtils.getString(string.vidio_connect_wifi));
            } else {
               TPSKV var12 = TPSKV.INSTANCE;
               if (TPSKVExtKt.getVideoKind(var12).equals("0")) {
                  this.showToast(MyUtils.getString(string.wifi_tip));
                  TPSKVExtKt.setVideoKind(var12, "1");
               }

               if (NoFastClickUtils.isFastClick()) {
                  SensorsDataAutoTrackHelper.trackListView(var1, var2, var3);
                  return;
               }

               var4 = var7.getFilmId();
               Bundle var13 = new Bundle();
               var13.putLong("filmId", var4);
               this.toActivity("/maincomponent/youkuvideo", var13, false);
            }
         } else {
            this.toUnLock(var7.getFilmId());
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
      if (var1 != 77) {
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
                        final VideoKindListActivity this$0;
                        final VideodeblockInfoResponse val$baseResponse;

                        public void onDialogClick(TMoreDialogClickEvent var1, Object var2) {
                        }
                     });
                     var3.show();
                  }
               } else if (NetworkUtilsKt.is4GWithUs()) {
                  this.showToast(MyUtils.getString(string.vidio_connect_wifi));
               } else {
                  TPSKV var17 = TPSKV.INSTANCE;
                  if (TPSKVExtKt.getVideoKind(var17).equals("0")) {
                     this.showToast(MyUtils.getString(string.wifi_tip));
                     TPSKVExtKt.setVideoKind(var17, "1");
                  }

                  if (var11.getData().getIsLock() != 0) {
                     Bundle var13 = new Bundle();
                     var13.putLong("filmId", this.mFilmID);
                     this.toActivity("/maincomponent/youkuvideo", var13, false);
                  } else {
                     var3 = new MovieBuyGoldDialog(this);
                     var3.setData(var11.getData());
                     var3.setOnDialogClickListener(new OnMoreDialogClickListener(this, var11) {
                        final VideoKindListActivity this$0;
                        final VideodeblockInfoResponse val$baseResponse;

                        public void onDialogClick(TMoreDialogClickEvent var1, Object var2) {
                        }
                     });
                     var3.show();
                  }
               }
            } else {
               this.showToast(var11.message);
            }
         }
      } else {
         VideoInfoListResponse var14 = (VideoInfoListResponse)var3;
         if (var14.code == 0) {
            if (var14.getData() != null) {
               long var5 = -1L;
               StringBuilder var19 = new StringBuilder();
               var19.append(var14.getData().getTotal());
               var19.append("");
               if (!TextUtils.isEmpty(var19.toString())) {
                  var5 = Long.valueOf(var14.getData().getTotal());
               }

               var1 = this.currentPageNum;
               boolean var4 = true;
               if (var1 == 1) {
                  List var15 = var14.getData().getRecords();
                  if (var15 != null && !var15.isEmpty()) {
                     this.initAdapter(var15);
                     if (var5 > (long)pageSize) {
                        this.hasMore = true;
                        this.videoTypeAdapter.e(true);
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
                     this.videoTypeAdapter.e(var4);
                     if (!this.hasMore) {
                        this.showToast(MyUtils.getString(string.menu_nomore_data));
                     }

                     if (var14.getData() != null && var14.getData() != null && var14.getData() != null) {
                        this.videoTypeAdapter.a(var14.getData().getRecords());
                        this.videoTypeAdapter.notifyDataSetChanged();
                        this.showList();
                     } else {
                        this.hasMore = false;
                        this.videoTypeAdapter.e(false);
                        this.videoTypeAdapter.notifyDataSetChanged();
                     }
                  }
               }
            } else {
               this.showError();
            }
         } else {
            this.showToast(var14.message);
            this.showEmpty();
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(MyUtils.getString(string.error_data));
      if (this.currentPageNum == 1 && var1 == 77) {
         this.showError();
      } else if (var1 == 77) {
         this.videoTypeAdapter.e(this.hasMore);
         this.videoTypeAdapter.notifyDataSetChanged();
      }

      if (var1 == 86) {
         this.mFilmID = -1L;
      }
   }

   public void reflash() {
      this.showNone();
      this.tvThemeName.setText(this.themeName);
      this.currentPageNum = 1;
      this.hasMore = false;
      this.getThemeList();
      this.videoTypeAdapter.b();
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return "视频分类列表";
   }

   public int setXMLView() {
      return layout.activity_video_kind_list;
   }
}
