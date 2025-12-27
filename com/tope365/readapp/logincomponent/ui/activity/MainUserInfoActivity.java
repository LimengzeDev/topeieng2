package com.tope365.readapp.logincomponent.ui.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.CommonUtils;
import com.readapp.basecommon.commonutils.image.ImageLoaderUtil;
import com.readapp.basecommon.commonutils.image.IImageLoader.Options;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.componentservice.login.bean.UserInfoModel;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.sensors.SensorUtilsKt;
import java.util.HashMap;

@Route(
   name = "个人信息",
   path = "/logincomponent/userinfo"
)
public class MainUserInfoActivity extends BaseMvcActivity {
   private RelativeLayout a;
   private RelativeLayout b;
   private TextView c;
   private ImageView d;
   private TextView e;
   private ImageView f;
   private TextView g;
   private TextView h;
   private TextView i;
   private TextView j;
   private LinearLayout k;
   private String l = "";
   private UserInfoModel m;
   private LinearLayout n;
   private TextView o;
   private LinearLayout p;

   private void assignViews() {
      this.b = (RelativeLayout)this.findViewById(id.rl_title);
      ImageView var1 = (ImageView)this.findViewById(id.iv_back);
      this.c = (TextView)this.findViewById(id.tv_title);
      LinearLayout var2 = (LinearLayout)this.findViewById(id.ll_photo);
      this.k = (LinearLayout)this.findViewById(id.ll_grade);
      this.d = (ImageView)this.findViewById(id.iv_photo);
      this.e = (TextView)this.findViewById(id.tv_user_name);
      this.f = (ImageView)this.findViewById(id.iv_sex);
      this.g = (TextView)this.findViewById(id.tv_sex);
      this.h = (TextView)this.findViewById(id.tv_birthday);
      this.i = (TextView)this.findViewById(id.tv_grade);
      var1 = (ImageView)this.findViewById(id.iv_grade_arrow);
      this.j = (TextView)this.findViewById(id.tv_school);
      this.a = (RelativeLayout)this.findViewById(id.rl_date);
      this.b.setOnClickListener(this);
      this.a.setOnClickListener(this);
      this.n = (LinearLayout)this.findViewById(id.time_zone);
      this.o = (TextView)this.findViewById(id.tv_time_zone);
      this.p = (LinearLayout)this.findViewById(id.ll_school);
      if (CommonUtils.isHwChannel() && InternationalConfig.getStatus("timeZone")) {
         this.n.setVisibility(0);
         this.o.setText(this.m.getPageShow());
      } else {
         this.n.setVisibility(8);
      }

      if (CommonUtils.isHwChannel()) {
         this.p.setVisibility(8);
      } else {
         this.p.setVisibility(0);
      }
   }

   public void initBefore() {
      Bundle var1 = this.getIntent().getExtras();
      if (var1 != null) {
         this.m = (UserInfoModel)var1.getSerializable("data");
      }
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      this.c.setText(this.getResources().getString(string.Login_personal_info));
      UserInfoModel var1 = this.m;
      if (var1 != null) {
         if (!TextUtils.isEmpty(var1.getBirthday())) {
            try {
               String var3 = this.m.getBirthday().split(" ")[0];
               this.h.setText(DateUtil.INSTANCE.timeTransformation(var3, 1));
            } catch (Exception var2) {
               var2.printStackTrace();
               this.h.setText(DateUtil.INSTANCE.timeTransformation(TPSKVExtKt.getBirthDay(TPSKV.INSTANCE), 1));
            }
         }

         if (TextUtils.equals(this.m.getGender(), "1")) {
            this.g.setText("boy");
            this.f.setBackgroundResource(drawable.icon_sex_boy_1);
         } else {
            this.g.setText("girl");
            this.f.setBackgroundResource(drawable.icon_sex_girl_1);
         }

         this.i.setText(this.m.getRealGradeName());
         this.k.setOnClickListener(this);
         this.j.setText(this.m.getRealSchoolName());
         String var4 = TPSKVExtKt.getStudentAvatar(TPSKV.INSTANCE);
         if (var4 != null && !var4.equals("")) {
            ImageLoaderUtil.getInstance().loadCircle(this, var4, this.d, Options.defaultOptions());
         }

         this.e.setText(this.m.getStudentName());
      } else {
         this.finish();
      }
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      if (var1.getId() == id.rl_title) {
         this.finish();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onStop() {
      super.onStop();
      SensorUtilsKt.bindTrack("1438156946630785799", new HashMap());
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      if (var1 == 261) {
         this.disPross();
         BaseResponse var4 = (BaseResponse)var3;
         if (var4.code == 0) {
            this.i.setText(this.l);
         }

         this.showToast(var4.message);
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
   }

   public void reflash() {
      SensorUtilsKt.bindTrack("1438124884900858347", new HashMap());
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getResources().getString(string.Login_personal_info);
   }

   public int setXMLView() {
      return layout.login_activity_user_info;
   }
}
