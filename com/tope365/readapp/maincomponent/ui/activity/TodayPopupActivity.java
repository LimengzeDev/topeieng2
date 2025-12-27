package com.tope365.readapp.maincomponent.ui.activity;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.google.gson.Gson;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommon.utils.rxjava.RxTimer;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.model.bean.TodayPopupModel;
import com.tope365.readapp.maincomponent.utils.TodayPopupDialogUtilKt;
import com.tpln.core.storage.TPS;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.StringUtilsKt;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.view.theme.ThemeExpandKt;

@Route(
   name = "效果外化",
   path = "/maincomponent/todaypopup"
)
public class TodayPopupActivity extends BaseMvcActivity implements OnTouchListener {
   private static final long TIMER_MILLISECONDS = 2000L;
   private static final long TIMER_TODAYPOPUP = 500L;
   private static final String TIMER_TODAYPOPUPTYPE = "todayPopup";
   private static final String TIMER_TYPE = "ivLike";
   private int currentPosition;
   private TodayPopupModel data;
   private float downX = 0.0F;
   TextView tvContent;
   TextView xgnzPosition;
   TextView xgwhPosition;

   public TodayPopupActivity() {
      this.currentPosition = 0;
   }

   private void showTodaypopup() {
      TodayPopupDialogUtilKt.a(this, this.data.getHideETINotice());
      TPS.INSTANCE.set("intensiveBook", Boolean.FALSE);
      LDBus.INSTANCE.sendSpecial("LD_BUS_PRODUCT_POWER", "");
   }

   public void initBefore() {
      String var1 = this.getIntent().getStringExtra("todayJson");
      if (!TextUtils.isEmpty(var1)) {
         this.data = (TodayPopupModel)new Gson().fromJson(var1, TodayPopupModel.class);
      }
   }

   @SuppressLint({"UseCompatLoadingForDrawables"})
   public void initView() {
      ImageView var9 = (ImageView)this.findViewById(id.dialog_xgwhIv_close);
      ImageView var8 = (ImageView)this.findViewById(id.dialog_xgwhIv_like);
      ImageView var5 = (ImageView)this.findViewById(id.dialog_xgwhIv_likeGif);
      ImageView var10 = (ImageView)this.findViewById(id.dialog_xgwhIv_img);
      ImageView var2 = (ImageView)this.findViewById(id.dialog_xgwhIv_avatar);
      ImageView var4 = (ImageView)this.findViewById(id.dialog_fourlevel_sixlevel_sprint);
      TextView var7 = (TextView)this.findViewById(id.dialog_xgwhTv_name);
      this.tvContent = (TextView)this.findViewById(id.dialog_xgwhTv_content);
      this.xgwhPosition = (TextView)this.findViewById(id.dialog_xgwhTv_xgwhPosition);
      this.xgnzPosition = (TextView)this.findViewById(id.dialog_xgwhTv_xgnzPosition);
      RelativeLayout var3 = (RelativeLayout)this.findViewById(id.dialog_xgwhRl_likeGif);
      RelativeLayout var6 = (RelativeLayout)this.findViewById(id.xgwhRl_root);
      LinearLayout var11 = (LinearLayout)this.findViewById(id.dialog_xgwhLl_currentPosition);
      MyUtils.playGifImageView(var8, drawable.icon_xgwh_click_like_last, -1);
      if (this.data.getType() == 1) {
         var10.setImageDrawable(this.getResources().getDrawable(drawable.bg_xgwh_rankfirst));
         ThemeExpandKt.setViewThemeIcon(var10, "theme_xgwh_icon_bg_xgwh_rankfirst", true, false);
      } else if (this.data.getType() == 2) {
         var10.setImageDrawable(this.getResources().getDrawable(drawable.bg_xgwh_like));
         ThemeExpandKt.setViewThemeIcon(var10, "theme_xgwh_icon_bg_xgwh_like", true, false);
      } else if (this.data.getType() == 3) {
         var10.setImageDrawable(this.getResources().getDrawable(drawable.bg_xgwh_rank));
         ThemeExpandKt.setViewThemeIcon(var10, "theme_xgwh_icon_bg_xgwh_rank", true, false);
      } else if (this.data.getType() == 4) {
         var10.setImageDrawable(this.getResources().getDrawable(drawable.bg_xgwh_aircraft));
         ThemeExpandKt.setViewThemeIcon(var10, "theme_xgwh_icon_bg_xgwh_aircraft", true, false);
      } else if (this.data.getType() == 5) {
         var10.setImageDrawable(this.getResources().getDrawable(drawable.bg_xgwh_achievement_no));
         ThemeExpandKt.setViewThemeIcon(var10, "theme_xgwh_icon_bg_xgwh_achievement_no", true, false);
      }

      if (!TextUtils.isEmpty(this.data.getHabitContent())) {
         var11.setVisibility(0);
         this.tvContent.setOnTouchListener(this);
      }

      if (!TextUtils.isEmpty(this.data.getPortraitUrl())) {
         RequestBuilder var12 = Glide.G(this).load(this.data.getPortraitUrl());
         int var1 = drawable.common_icon_defult_photo;
         ((RequestBuilder)((RequestBuilder)((RequestBuilder)var12.error(var1)).placeholder(var1)).circleCrop()).into(var2);
      }

      if (!TextUtils.isEmpty(this.data.getStudentName())) {
         var7.setText(this.data.getStudentName());
      }

      if (!TextUtils.isEmpty(this.data.getViewContent())) {
         this.tvContent.setText(Html.fromHtml(this.data.getViewContent()));
      }

      var9.setOnClickListener(new s(this));
      var8.setOnClickListener(new t(this, var3, var8, var5));
      if (!AppManagerKt.isInternationChannel() && StringUtilsKt.isNotBlank(this.data.getHideETINotice())) {
         new Handler(this.getMainLooper()).postDelayed(new u(this), 500L);
      }

      ThemeExpandKt.setViewThemeIcon(var6, "theme_xgwh_icon_bg_xgwh", false, false);
      ThemeExpandKt.setViewThemeIcon(this.tvContent, "theme_xgwh_icon_bg_xgwh_tvcard", true, false);
      ThemeExpandKt.setViewThemeIcon(var4, "theme_xgwh_icon_xgwh_achievement_andsprint", true, false);
      ThemeExpandKt.setViewThemeIcon(var9, "theme_xgwh_icon_xgwh_close", true, false);
   }

   public void initdata() {
   }

   protected void onDestroy() {
      RxTimer.getInstance().cancel("ivLike");
      super.onDestroy();
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      return var1 == 4 ? true : super.onKeyDown(var1, var2);
   }

   public boolean onTouch(View var1, MotionEvent var2) {
      int var3 = var2.getAction();
      if (var3 != 0) {
         if (var3 == 1) {
            if (this.downX >= var2.getRawX()) {
               if (this.currentPosition != 0) {
                  return true;
               }

               this.currentPosition = 1;
               this.xgwhPosition.setBackgroundResource(drawable.shape_circle_white_black);
               this.xgnzPosition.setBackgroundResource(drawable.shape_circle_origin);
               if (!TextUtils.isEmpty(this.data.getHabitContent())) {
                  this.tvContent.setText(Html.fromHtml(this.data.getHabitContent()));
               }
            } else {
               if (this.currentPosition != 1) {
                  return true;
               }

               this.currentPosition = 0;
               this.xgwhPosition.setBackgroundResource(drawable.shape_circle_origin);
               this.xgnzPosition.setBackgroundResource(drawable.shape_circle_white_black);
               if (!TextUtils.isEmpty(this.data.getViewContent())) {
                  this.tvContent.setText(Html.fromHtml(this.data.getViewContent()));
               }
            }
         }
      } else {
         this.downX = var2.getRawX();
      }

      return true;
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return true;
   }

   public String setTag() {
      return MyUtils.getString(string.today_popup);
   }

   public int setXMLView() {
      return layout.activity_today_popup;
   }
}
