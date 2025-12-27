package com.tope365.readapp.maincomponent.ui.activity;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.commonutils.Utils;
import com.readapp.basecommonnet.newretrofit.base.BaseListModel;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.VideoInfoModel;
import com.tope365.readapp.maincomponent.model.response.HotTypeItem;
import com.tope365.readapp.maincomponent.model.response.HotVideoTypeItem;
import com.tope365.readapp.maincomponent.model.response.VideoHotTypeInfoResponse;
import com.tope365.readapp.maincomponent.model.response.VideodeblockInfoResponse;
import com.tope365.readapp.maincomponent.ui.adapter.VideoTopBaseKindAdapter;
import com.tope365.readapp.maincomponent.ui.adapter.VideobottomBaseKindAdapter;
import com.tope365.readapp.maincomponent.ui.view.decoration.GridSectionAverageGapItemDecoration;
import com.tope365.readapp.maincomponent.ui.view.olddialog.MovieBuyGoldDialog;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Route(
   name = "电影主页",
   path = "/maincomponent/videobasekind"
)
public class VideoBaseKindActivity extends BaseMvcActivity implements OnClickListener {
   private List<HotTypeItem> hotTypeItems;
   private ArrayList<HotVideoTypeItem> hotVideoList;
   private LinearLayout llError;
   private LinearLayout ll_show_videokind;
   private long mFilmID = -1L;
   private LinearLayout mLayoutCalendar;
   private RelativeLayout rlTitle;
   private RecyclerView rv_video;
   private RecyclerView rv_video_top_type;
   @Autowired(
      name = "/security/provider_pwd_box"
   )
   SecurityProvider securityProvider;
   private TextView tvTitle;
   private VideoTopBaseKindAdapter videoTopBaseKindAdapter;
   private VideobottomBaseKindAdapter videobottomBaseKindAdapter;

   public VideoBaseKindActivity() {
      this.hotVideoList = new ArrayList<>();
      this.hotTypeItems = new ArrayList<>();
   }

   private void assignViews() {
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.rv_video = (RecyclerView)this.findViewById(id.rv_video);
      this.rv_video_top_type = (RecyclerView)this.findViewById(id.rv_video_top_type);
      this.llError = (LinearLayout)this.findViewById(id.ll_error);
      this.ll_show_videokind = (LinearLayout)this.findViewById(id.ll_show_videokind);
      this.mLayoutCalendar = (LinearLayout)this.findViewById(id.layout_calendar);
      RelativeLayout var1 = (RelativeLayout)this.findViewById(id.rl_title);
      this.rlTitle = var1;
      var1.setOnClickListener(this);
      this.ll_show_videokind.setOnClickListener(this);
      this.llError.setOnClickListener(this);
      this.mLayoutCalendar.setOnClickListener(this);
      this.rv_video.setLayoutManager(new GridLayoutManager(this, 2));
      LinearLayoutManager var2 = new LinearLayoutManager(this);
      var2.setOrientation(0);
      this.rv_video_top_type.setLayoutManager(var2);
      this.rv_video
         .addItemDecoration(
            new GridSectionAverageGapItemDecoration(
               (float)Utils.getApp().getResources().getDimensionPixelOffset(dimen.y5),
               (float)Utils.getApp().getResources().getDimensionPixelOffset(dimen.x5),
               0.0F,
               0.0F
            )
         );
      VideobottomBaseKindAdapter var3 = new VideobottomBaseKindAdapter(layout.item_video_card, layout.item_video_base_kind_head, this.hotVideoList);
      this.videobottomBaseKindAdapter = var3;
      this.rv_video.setAdapter(var3);
   }

   private void bindData(ArrayList<HotTypeItem> var1) {
      this.hotVideoList = new ArrayList<>();

      for (HotTypeItem var2 : var1) {
         this.hotVideoList.add(new HotVideoTypeItem(true, var2.getVideoCategoryName(), var2.getVideoCategoryId(), var2.getIconUrl()));

         for (VideoInfoModel var5 : var2.getSerialList()) {
            this.hotVideoList.add(new HotVideoTypeItem(var5));
         }
      }

      this.videobottomBaseKindAdapter.setNewData(this.hotVideoList);
      this.videobottomBaseKindAdapter.setOnItemClickListener(new OnItemClickListener(this) {
         final VideoBaseKindActivity this$0;

         public void onItemClick(BaseQuickAdapter var1, View var2, int var3) {
         }
      });
      this.showList();
   }

   private void getHotVideoInfo() {
      PostParams var1 = new PostParams();
      var1.put("filmKind", "1");
      this.toNetWorkNew(NetUrl.VIDEOHOT_URL, new Gson().toJson(var1), VideoHotTypeInfoResponse.class, this.getString(string.spoken_get_video_info));
   }

   private void showError() {
      this.llError.setVisibility(0);
   }

   private void showList() {
      this.llError.setVisibility(8);
   }

   private void showNone() {
      this.llError.setVisibility(8);
   }

   private void toGetVideoCategory() {
      this.toNetWorkNew(NetUrl.VIDEOCATEGORY_URL, "", BaseListModel.class, this.getString(string.vidio_take));
   }

   private void toUnLock(long var1) {
      if (!NoFastClickUtils.isFastClick()) {
         this.mFilmID = var1;
         HashMap var3 = new HashMap();
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("");
         var3.put("filmId", var4.toString());
         this.toNetWorkNew(NetUrl.VIDEOUNLOCK, new Gson().toJson(var3), VideodeblockInfoResponse.class, this.getString(string.vidio_unlock));
      }
   }

   public int eyeProtectionShow() {
      return 1;
   }

   public void initBefore() {
   }

   public void initView() {
      this.assignViews();
      ARouter.getInstance().inject(this);
   }

   public void initdata() {
      this.tvTitle.setText(this.getString(string.vidio_title));
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.finish();
      } else if (var2 == id.ll_error) {
         this.reflash();
      } else if (var2 == id.layout_calendar) {
         this.toActivity("/maincomponent/calendarwebview", false);
      } else if (var2 == id.ll_show_videokind) {
         this.toActivity("/maincomponent/videohistory", false);
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      if (var1 != 79) {
         if (var1 != 82) {
            if (var1 != 86) {
               if (var1 == 134) {
                  this.disPross();
                  BaseResponse var4 = (BaseResponse)var3;
                  this.showToast(var4.message);
                  if (var4.code == 0) {
                     Bundle var5 = new Bundle();
                     var5.putLong("filmId", this.mFilmID);
                     this.toActivity("/maincomponent/youkuvideo", var5, false);
                  }
               }
            } else {
               VideodeblockInfoResponse var6 = (VideodeblockInfoResponse)var3;
               if (var6.code == 0) {
                  if (var6.getData() == null) {
                     return;
                  }

                  if (NetworkUtilsKt.isWifi()) {
                     if (var6.getData().getIsLock() == 0) {
                        Bundle var7 = new Bundle();
                        var7.putLong("filmId", this.mFilmID);
                        this.toActivity("/maincomponent/youkuvideo", var7, false);
                     } else {
                        var3 = new MovieBuyGoldDialog(this);
                        var3.setData(var6.getData());
                        var3.setOnDialogClickListener(new OnMoreDialogClickListener(this, var6) {
                           final VideoBaseKindActivity this$0;
                           final VideodeblockInfoResponse val$baseResponse;

                           public void onDialogClick(TMoreDialogClickEvent var1, Object var2) {
                           }
                        });
                        var3.show();
                     }
                  } else if (NetworkUtilsKt.is4GWithUs()) {
                     this.showToast(this.getString(string.vidio_connect_wifi));
                  } else {
                     TPSKV var15 = TPSKV.INSTANCE;
                     if (TPSKVExtKt.isVideoBase(var15).equals("0")) {
                        this.showToast(this.getString(string.wifi_tip));
                        TPSKVExtKt.setVideoBase(var15, "1");
                     }

                     if (var6.getData().getIsLock() == 0) {
                        Bundle var8 = new Bundle();
                        var8.putLong("filmId", this.mFilmID);
                        this.toActivity("/maincomponent/youkuvideo", var8, false);
                     } else {
                        var3 = new MovieBuyGoldDialog(this);
                        var3.setData(var6.getData());
                        var3.setOnDialogClickListener(new OnMoreDialogClickListener(this, var6) {
                           final VideoBaseKindActivity this$0;
                           final VideodeblockInfoResponse val$baseResponse;

                           public void onDialogClick(TMoreDialogClickEvent var1, Object var2) {
                           }
                        });
                        var3.show();
                     }
                  }
               } else {
                  this.showToast(var6.message);
               }

               this.disPross();
            }
         } else {
            this.disPross();
            VideoHotTypeInfoResponse var9 = (VideoHotTypeInfoResponse)var3;
            if (var9.code == 0) {
               if (var9.getData() != null && var9.getData().size() != 0) {
                  this.bindData(var9.getData());
               } else {
                  this.showToast(var9.message);
                  this.showError();
               }
            } else {
               this.showToast(var9.message);
               this.showError();
            }
         }
      } else {
         this.disPross();
         BaseListModel var10 = (BaseListModel)var3;
         if (var10 != null && var10.getCode() == 0) {
            TPSKV var17 = TPSKV.INSTANCE;
            TPSKVExtKt.saveVideoCategory(var17, new Gson().toJson(var10.data));
            var2 = TPSKVExtKt.getVideoCategory(var17);
            List var12 = (List)new Gson().fromJson(var2, (new TypeToken<ArrayList<HotTypeItem>>(this) {
               final VideoBaseKindActivity this$0;
            }).getType());
            this.hotTypeItems = var12;
            VideoTopBaseKindAdapter var13 = new VideoTopBaseKindAdapter(this, var12);
            this.videoTopBaseKindAdapter = var13;
            var13.setOnItemClickListener(new com.tope365.readapp.maincomponent.ui.adapter.VideoTopBaseKindAdapter.OnItemClickListener(this) {
               final VideoBaseKindActivity this$0;

               public void onItemClick(HotTypeItem var1, int var2) {
               }
            });
            this.rv_video_top_type.setAdapter(this.videoTopBaseKindAdapter);
            this.getHotVideoInfo();
         } else {
            this.showToast(this.getString(string.vidio_connect_unusual));
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      if (var1 == 82) {
         this.showError();
      }

      if (var1 == 86) {
         this.mFilmID = -1L;
      }
   }

   public void reflash() {
      this.showNone();
      this.toGetVideoCategory();
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getString(string.vidio_homepage);
   }

   public int setXMLView() {
      return layout.activity_show_video_kind;
   }
}
