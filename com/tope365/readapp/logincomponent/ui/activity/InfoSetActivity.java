package com.tope365.readapp.logincomponent.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.CommonUtils;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.widget.SureToSetDialog;
import com.readapp.basecommon.widget.SureToSetExamTimeDialog;
import com.readapp.basecommon.widget.SureToSetZeroDialog;
import com.readapp.basecommon.widget.SureToSetDialog.onClickListener;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.bean.LoginModel;
import com.readapp.common.mvvm.adapter.PagerFragmentAdapterKt;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.componentservice.login.bean.ExamDateModel;
import com.tope365.readapp.componentservice.login.bean.GradeInfo;
import com.tope365.readapp.logincomponent.listener.OnNextClickListener;
import com.tope365.readapp.logincomponent.model.bean.ZeroInfoBean;
import com.tope365.readapp.logincomponent.model.bean.ZeroInfoItem;
import com.tope365.readapp.logincomponent.ui.fragment.AddressSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.BasicsSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.BirthSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.ExamDateFragment;
import com.tope365.readapp.logincomponent.ui.fragment.GenderInfoSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.GradeSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.TimeZoneSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.ZeroLevelSetFragment;
import com.tope365.readapp.logincomponent.ui.fragment.ZeroScoreSetFragment;
import com.tope365.readapp.logincomponent.utils.FunctionsExtKt;
import com.tope365.readapp.logincomponent.utils.http.InfoSetRequest;
import com.tope365.readapp.logincomponent.utils.http.ReviewRequest;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ToastUtils;
import com.tpln.core.utils.function.FunctionsKt;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.string;
import com.tpln.refactor.databinding.LoginActivityUserInfoSetBinding;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.theme.ThemeResourceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import s.h.e.l.l.C;

@Route(
   name = "完善个人信息",
   path = "/logincomponent/infoset"
)
public class InfoSetActivity extends BaseBlueTitleActivity implements OnNextClickListener {
   private GradeSetFragment A;
   private ExamDateFragment B;
   private ZeroScoreSetFragment C;
   private ZeroLevelSetFragment D;
   private LoginActivityUserInfoSetBinding a;
   private PagerFragmentAdapterKt b;
   private SureToSetDialog c;
   private SureToSetZeroDialog d;
   private SureToSetExamTimeDialog e;
   private int f = 100;
   private String g = "";
   private int h;
   public int i = 0;
   public int j = 0;
   public int k = 0;
   private BasicsSetFragment k0;
   private boolean l;
   private String m;
   private int n = -1;
   private GradeInfo o;
   private int p = -1;
   private final ArrayList<Fragment> p0;
   private LoginModel q;
   private int r;
   private boolean s = false;
   private TimeZoneSetFragment t;
   private String u = "";
   private int u0;
   private String v = "";
   private ZeroInfoBean v0;
   private String w = "";
   private ZeroInfoItem w0;
   private String x = "";
   private onClickListener x0;
   private String y = "";
   private OnClickListener y0;
   private Map<String, ExamDateModel> z;
   private OnServerResponseListener z0;

   static {
      s.h.e.l.l.C.i(167772173);
   }

   public InfoSetActivity() {
      this.p0 = new ArrayList<>();
      this.u0 = 3;
      this.w0 = new ZeroInfoItem(null, null, null, null, null);
      this.x0 = new onClickListener(this) {
         final InfoSetActivity a;

         public void cancel() {
         }

         public void sure() {
         }
      };
      this.y0 = new OnClickListener(this) {
         final InfoSetActivity a;

         @SensorsDataInstrumented
         public void onClick(View var1) {
         }
      };
      this.z0 = new OnServerResponseListener(this) {
         final InfoSetActivity a;

         private void a(Intent var1) {
         }

         public void error(int var1, Throwable var2) {
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, BaseModel var3) {
         }
      };
   }

   private void C() {
      Drawable var1 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_common_icon_common_infoset");
      if (var1 != null) {
         LayoutParams var2 = (LayoutParams)this.a.topBg.getLayoutParams();
         var2.height = -1;
         this.a.topBg.setLayoutParams(var2);
         this.a.topBg.setBackground(var1);
      }

      ThemeExpandKt.setViewThemeIcon(this.a.ivTitlebarBack, "theme_login_icon_ic_back", false, false);
      ThemeExpandKt.setViewThemeIcon(this.a.viewPrevious, "theme_login_icon_ic_back_blue", false, false);
   }

   private String D() {
      String var1 = this.z.get(this.w).getExamTime();
      if (!TextUtils.isEmpty(var1) && var1 != null) {
         var1 = String.format("%s日", var1.replaceFirst("-", "年").replaceFirst("-", "月"));
      } else {
         var1 = "";
      }

      return var1;
   }

   private String E() {
      String var1 = this.z.get(this.w).getExamTime();
      if (!TextUtils.isEmpty(var1) && var1 != null) {
         var1 = String.format("%s日", var1.replaceFirst("-", "年").replaceFirst("-", "月"));
      } else {
         var1 = "";
      }

      return var1;
   }

   private Pair<String, String> F(ExamDateModel var1) {
      String var2 = var1.getExamTimeStr();
      this.x = var1.getExamTime();
      TPSKV var3 = TPSKV.INSTANCE;
      if (var3.isEnglish4Level()) {
         return new Pair(ResourceUtils.getString(string.personal_info_msg_u_4_date), var2);
      } else if (var3.isEnglish6Level()) {
         return new Pair(ResourceUtils.getString(string.personal_info_msg_u_6_date), var2);
      } else if (var3.isPostgraduate()) {
         return new Pair(ResourceUtils.getString(string.personal_info_msg_u_exam_date), var2);
      } else {
         return var3.isMBA()
            ? new Pair(ResourceUtils.getString(string.personal_info_msg_u_mba_date), var2)
            : new Pair(ResourceUtils.getString(string.personal_info_msg_u_exam_date2), var2);
      }
   }

   private int H() {
      int var4 = this.b.getItemCount();
      PagerFragmentAdapterKt var5 = this.b;
      byte var3 = -1;
      if (var5 != null && var4 != 0) {
         int var2 = this.u0;
         int var1 = 0;
         if (var2 == 3) {
            var2 = 0;

            while (true) {
               var6 = var3;
               if (var2 >= var4) {
                  break;
               }

               Fragment var9 = this.b.createFragment(var2);
               if (var9 instanceof ZeroLevelSetFragment) {
                  Boolean var10 = ((ZeroLevelSetFragment)var9).q();
                  if (var10 == null) {
                     var6 = var3;
                  } else if (var10) {
                     var6 = 0;
                  } else {
                     var6 = 1;
                  }
                  break;
               }

               var2++;
            }

            return var6;
         }

         while (var1 < var4) {
            Fragment var8 = this.b.createFragment(var1);
            if (var8 instanceof BasicsSetFragment) {
               return ((BasicsSetFragment)var8).q();
            }

            var1++;
         }
      }

      return -1;
   }

   private void I() {
      SureToSetDialog var1 = new SureToSetDialog();
      this.c = var1;
      var1.createDialog(this);
   }

   private void J(List<GradeInfo> var1) {
      if (TPSKVExtKt.isChinaFrow(TPSKV.INSTANCE) && this.q.getIsChooseBasic() == 1) {
         if (this.q.getProvinceId() == 0) {
            AddressSetFragment var4 = new AddressSetFragment();
            var4.setOnNextClickListener(this);
            this.p0.add(var4);
         }

         if (FunctionsExtKt.p()) {
            if (this.B == null) {
               this.B = new ExamDateFragment();
            }

            this.B.setOnNextClickListener(this);
            this.p0.add(this.B);
         }

         if (this.K()) {
            this.G(this.q.getIsChild(), this.m, new b0(this));
         }
      } else if (this.l) {
         GenderInfoSetFragment var2 = new GenderInfoSetFragment();
         var2.setOnNextClickListener(this);
         this.p0.add(var2);
         AddressSetFragment var6 = new AddressSetFragment();
         var6.setOnNextClickListener(this);
         this.p0.add(var6);
         if (CommonUtils.isHwChannel() && InternationalConfig.getStatus("timeZone")) {
            TimeZoneSetFragment var7 = new TimeZoneSetFragment();
            var7.setOnNextClickListener(this);
            this.p0.add(var7);
         }

         BirthSetFragment var8 = new BirthSetFragment();
         var8.setOnNextClickListener(this);
         this.p0.add(var8);
         if (FunctionsExtKt.p()) {
            this.A = GradeSetFragment.p(true);
         } else {
            this.A = GradeSetFragment.p(false);
         }

         this.A.q(var1);
         this.A.setOnNextClickListener(this);
         this.p0.add(this.A);
      } else if (AppManagerKt.isSupportDeskTop()) {
         if (FunctionsExtKt.p()) {
            if (this.B == null) {
               this.B = new ExamDateFragment();
            }

            this.B.setOnNextClickListener(this);
            this.p0.add(this.B);
         }

         if (this.K()) {
            this.G(this.q.getIsChild(), this.m, new d0(this));
         }
      } else {
         if (this.q.getProvinceId() == 0) {
            AddressSetFragment var9 = new AddressSetFragment();
            Bundle var3 = new Bundle();
            var3.putBoolean("extra_only_address", true);
            var9.setArguments(var3);
            var9.setOnNextClickListener(this);
            this.p0.add(var9);
         }

         if (FunctionsExtKt.p()) {
            if (this.B == null) {
               this.B = new ExamDateFragment();
            }

            this.B.setOnNextClickListener(this);
            this.p0.add(this.B);
         }

         if (this.K()) {
            this.G(this.q.getIsChild(), this.m, new c0(this));
         }
      }

      PagerFragmentAdapterKt var5 = new PagerFragmentAdapterKt(this.getSupportFragmentManager(), this.p0, this.getLifecycle());
      this.b = var5;
      this.a.viewPager.setAdapter(var5);
      this.a.viewPager.setUserInputEnabled(false);
   }

   private boolean K() {
      return FunctionsExtKt.o();
   }

   private void R() {
      Intent var1 = new Intent();
      var1.putExtra("login_model_key", this.q);
      this.setResult(-1, var1);
      this.finish();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void S(boolean var1) {
      Exception var10000;
      label58: {
         int var2;
         try {
            var2 = this.a.viewPager.getCurrentItem();
         } catch (Exception var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label58;
         }

         int var3;
         if (var1) {
            var3 = var2 - 1;
         } else {
            var3 = var2 + 1;
         }

         var2 = var3;
         if (var3 < 0) {
            var2 = 0;
         }

         var3 = var2;

         try {
            if (var2 > this.b.getItemCount() - 1) {
               var3 = this.b.getItemCount() - 1;
            }
         } catch (Exception var8) {
            var10000 = var8;
            boolean var12 = false;
            break label58;
         }

         if (var3 == 0) {
            try {
               this.a.viewPrevious.setVisibility(8);
            } catch (Exception var7) {
               var10000 = var7;
               boolean var13 = false;
               break label58;
            }
         } else {
            try {
               this.a.viewPrevious.setVisibility(0);
            } catch (Exception var6) {
               var10000 = var6;
               boolean var14 = false;
               break label58;
            }
         }

         try {
            this.a.viewPager.setCurrentItem(var3);
            return;
         } catch (Exception var5) {
            var10000 = var5;
            boolean var15 = false;
         }
      }

      Exception var4 = var10000;
      var4.printStackTrace();
   }

   private void U(String var1, String var2, String var3) {
      if (this.c == null) {
         this.I();
      }

      this.c.setBtnDesc(var1, var2);
      this.c.setContent(var3);
      this.c.setOnClickListener(this.x0);
      this.c.show();
   }

   private void V(String var1, String var2, String var3) {
      if (this.c == null) {
         this.I();
      }

      this.c.setBtnDesc(var1, var2);
      this.c.setContent(var3);
      this.c.setOnClickListener(new onClickListener(this) {
         public void cancel() {
         }

         public void sure() {
         }
      });
      this.c.show();
   }

   private void W(String var1, String var2, String var3, String var4, String var5) {
      if (this.e == null) {
         SureToSetExamTimeDialog var6 = new SureToSetExamTimeDialog();
         this.e = var6;
         var6.createDialog(this);
      }

      this.e.setBtnDesc(var1, var2);
      Map var7 = this.z;
      if (var7 != null && var7.containsKey(this.w)) {
         var1 = this.z.get(this.w).getDescription();
      } else {
         var1 = "";
      }

      if ("9".equals(TPSKV.INSTANCE.getStudentType())) {
         this.e.setContent(var4, "", var1);
      } else {
         this.e.setContent(var4, var5, var1);
      }

      this.e.setLab1Txt(var3);
      this.e.setOnClickListener(this.x0);
      this.e.show();
   }

   private void X(String var1, String var2, String var3) {
      if (this.d == null) {
         SureToSetZeroDialog var4 = new SureToSetZeroDialog();
         this.d = var4;
         var4.createDialog(this);
      }

      this.d.setContent(var3);
      this.d.setTitle(var1, var2);
      this.d.setOnClickListener(this.x0);
      this.d.show();
   }

   private void Y(ZeroInfoBean var1) {
      StringBuilder var5 = new StringBuilder();
      var5.append("测评：零基础信息:");
      var5.append(JsonUtil.INSTANCE.toJson(var1));
      L.e(var5.toString());
      if (var1 != null) {
         this.v0 = var1;
         int var2;
         if (var1.getShowType() == null) {
            var2 = 1;
         } else {
            var2 = var1.getShowType();
         }

         this.u0 = var2;
         if (var1.getShowList() != null) {
            Iterator var8 = var1.getShowList().iterator();

            while (var8.hasNext()) {
               ((ZeroInfoItem)var8.next()).setShowType(this.u0);
            }
         }

         var2 = this.u0;
         if (var2 == 1) {
            if (this.k0 == null) {
               this.k0 = new BasicsSetFragment();
            }

            this.k0.setOnNextClickListener(this);
            this.p0.add(this.k0);
            this.b.notifyDataSetChanged();
            this.T("submit");
         } else if (var2 == 2) {
            if (this.k0 == null) {
               this.k0 = new BasicsSetFragment();
            }

            this.k0.setOnNextClickListener(this);
            this.p0.add(this.k0);
            if (this.C == null) {
               this.C = ZeroScoreSetFragment.s();
               if (var1.getShowList() == null) {
                  var1.setShowList(new ArrayList());
               }

               this.C.t(var1.getShowList());
               this.C.setOnNextClickListener(this);
               byte var4 = -1;
               var2 = 0;

               int var3;
               while (true) {
                  var3 = var4;
                  if (var2 >= this.p0.size()) {
                     break;
                  }

                  if (this.p0.get(var2) instanceof BasicsSetFragment) {
                     var3 = var2;
                     break;
                  }

                  var2++;
               }

               this.p0.add(var3 + 1, this.C);
               this.b.notifyDataSetChanged();
            }

            this.T("next");
         } else if (var2 == 3 && this.D == null) {
            this.D = ZeroLevelSetFragment.t();
            if (var1.getShowList() == null) {
               var1.setShowList(new ArrayList());
            }

            this.D.u(var1.getShowList());
            this.D.setOnNextClickListener(this);
            this.D.v(true);
            this.p0.add(this.D);
            this.b.notifyDataSetChanged();
         }
      }
   }

   public void G(int var1, String var2, InfoSetActivity.ZeroInfoCallback var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("测评：获取零基础信息--isChild：");
      var4.append(var1);
      var4.append("--realGradeID：");
      var4.append(var2);
      L.e(var4.toString());
      ReviewRequest.a().b(this, var1, var2, new OnServerResponseListener<ZeroInfoBean>(this, var3) {
         final InfoSetActivity.ZeroInfoCallback a;
         final InfoSetActivity b;

         public void error(int var1, Throwable var2) {
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, BaseModel<ZeroInfoBean> var3) {
         }
      });
   }

   public void T(String var1) {
      Context var3 = this.getApplicationContext();
      Intent var2 = new Intent();
      var2.setAction("CHANGETEXT");
      var2.putExtra("type", var1);
      var3.sendBroadcast(var2);
   }

   public void init() {
      this.showLoadFragment(id.rel_parent, this.getString(string.data_isdoing));
      InfoSetRequest.b().c(this, this.z0);
      this.I();
   }

   public void onBackPressed() {
      this.f = 100;
      this.V(this.getResources().getString(string.cancel), this.getResources().getString(string.exit), this.getResources().getString(string.Login_info_exit));
   }

   protected native void onCreate(Bundle var1);

   protected void onDestroy() {
      super.onDestroy();
      SureToSetDialog var1 = this.c;
      if (var1 != null) {
         var1.dismiss();
      }
   }

   public void onNextClick(TextView var1, Fragment var2) {
      StringBuilder var11 = new StringBuilder();
      var11.append("InfoSetActivity onNextClick current fragment is ");
      var11.append(var2.getClass().getSimpleName());
      L.e(var11.toString());
      if (var2 instanceof GenderInfoSetFragment) {
         this.h = ((GenderInfoSetFragment)var2).r();
      }

      if (var2 instanceof AddressSetFragment) {
         AddressSetFragment var12 = (AddressSetFragment)var2;
         this.i = var12.n;
         this.j = var12.o;
         this.k = var12.p;
         StringBuilder var13 = new StringBuilder();
         var13.append("InfoSetActivity onNextClick current fragment is AddressSetFragment provinceID is ");
         var13.append(this.i);
         L.e(var13.toString());
         if (this.i <= 0) {
            this.showToast(ResourceUtils.getString(string.spoken_fast_click));
            return;
         }

         if (!this.l && this.q.getIsChooseBasic() == 0) {
            this.f = 102;
            this.U(
               this.getResources().getString(string.cancel), this.getResources().getString(string.sure), this.getResources().getString(string.Login_info_sumit)
            );
            return;
         }
      }

      if (CommonUtils.isHwChannel() && InternationalConfig.getStatus("timeZone") && var2 instanceof TimeZoneSetFragment) {
         this.t = (TimeZoneSetFragment)var2;
      }

      boolean var6 = var2 instanceof BirthSetFragment;
      String var7 = "";
      if (var6) {
         BirthSetFragment var14 = (BirthSetFragment)var2;
         this.g = var14.u();
         this.r = var14.t();
         TPS var8 = TPS.INSTANCE;
         TPSKV var15 = TPSKV.INSTANCE;
         String var9 = var15.getStudentId();
         StringBuilder var10 = new StringBuilder();
         var10.append(this.r);
         var10.append("");
         var8.set(var9, var10.toString());
         if (TPSKVExtKt.getIsInsure(var15)) {
            this.p = 1;
            this.T("submit");
         } else {
            this.T("submit");
         }
      }

      if (var2 instanceof GradeSetFragment) {
         if (NoFastClickUtils.isFastClick()) {
            return;
         }

         GradeInfo var16 = ((GradeSetFragment)var2).o();
         this.o = var16;
         if (var16 == null) {
            this.showToast(this.getResources().getString(string.Login_info_data_error));
            return;
         }

         this.m = var16.getRealGradeID();
         this.n = this.o.getStudySection();
         TPSKV var17 = TPSKV.INSTANCE;
         var17.setRealGradeId(var17, this.m);
         TPSKVExtKt.setStudySection(var17, this.n);
         int var3 = this.o.getEndAge();
         int var5 = this.o.getStartAge();
         int var4 = this.r;
         if (var4 == 0) {
            if (var4 != var5 - 1) {
               this.f = 101;
               this.U(
                  this.getResources().getString(string.Login_info_change),
                  this.getResources().getString(string.sure),
                  this.getResources().getString(string.Login_info_submit_birthday)
               );
               return;
            }
         } else if (var4 < var5 || var4 > var3) {
            this.f = 101;
            this.U(
               this.getResources().getString(string.Login_info_change),
               this.getResources().getString(string.sure),
               this.getResources().getString(string.Login_info_submit_birthday)
            );
            return;
         }

         this.T("submit");
         this.f = 102;
         this.U(
            this.getResources().getString(string.cancel), this.getResources().getString(string.sure), this.getResources().getString(string.Login_info_sumit)
         );
      } else if (var2 instanceof ExamDateFragment) {
         ExamDateFragment var18 = (ExamDateFragment)var2;
         String var30 = var18.G();
         this.w = var30;
         if (TextUtils.isEmpty(var30)) {
            this.w = "";
         }

         String var31 = var18.E();
         this.x = var31;
         if (TextUtils.isEmpty(var31)) {
            this.x = "";
         }

         this.y = this.B.F();
         this.z = this.B.C();
         if (FunctionsExtKt.j()) {
            ExamDateModel var19 = var18.D();
            if (var19 != null && var19.getExamTimeStr() != null) {
               this.f = 103;
               Pair var20 = this.F(var19);
               this.W(
                  this.getResources().getString(string.Login_info_change),
                  this.getResources().getString(string.personal_info_bt_sure_sure),
                  (String)var20.a,
                  (String)var20.b,
                  ""
               );
            } else {
               ToastUtils.show(this, ResourceUtils.getString(string.login_select_exam_date));
            }
         } else if (TextUtils.isEmpty(this.w)) {
            ToastUtils.show(AppManagerKt.getApplication(), ResourceUtils.getString(string.login_select_middle_exam_year));
         } else {
            this.f = 103;
            if (!AppManagerKt.isInternationChannel()) {
               if (!FunctionsKt.isMiddleSchoolAgeStage()) {
                  TPSKV var21 = TPSKV.INSTANCE;
                  if (!var21.isEngSprintMiddleGradeUser()) {
                     if (FunctionsKt.isHighSchoolAgeStage() || var21.isEngSprintHighGradeUser()) {
                        var7 = this.getResources().getString(string.Login_info_change);
                        String var33 = ResourceUtils.getString(string.personal_info_bt_sure_sure);
                        String var23 = ResourceUtils.getString(string.personal_info_msg_u_hig_date);
                        StringBuilder var46 = new StringBuilder();
                        var46.append(this.w);
                        var46.append(ResourceUtils.getString(string.Login_info_year));
                        this.W(var7, var33, var23, var46.toString(), this.D());
                        return;
                     } else {
                        if (TPSKVExtKt.isSmartClassMiddleGradeUser(var21) || FunctionsExtKt.f(this.m)) {
                           this.W(
                              this.getResources().getString(string.Login_info_change),
                              ResourceUtils.getString(string.personal_info_bt_sure_sure),
                              ResourceUtils.getString(string.personal_info_msg_u_mid_date),
                              this.y,
                              ""
                           );
                        } else if (TPSKVExtKt.isSmartClassHighGradeUser(var21) || FunctionsExtKt.e(this.m)) {
                           String var32 = this.getResources().getString(string.Login_info_change);
                           String var22 = ResourceUtils.getString(string.personal_info_bt_sure_sure);
                           String var45 = ResourceUtils.getString(string.personal_info_msg_u_hig_date);
                           StringBuilder var40 = new StringBuilder();
                           var40.append(this.w);
                           var40.append(ResourceUtils.getString(string.Login_info_year));
                           this.W(var32, var22, var45, var40.toString(), "");
                           return;
                        }

                        return;
                     }
                  }
               }

               this.W(
                  this.getResources().getString(string.Login_info_change),
                  ResourceUtils.getString(string.personal_info_bt_sure_sure),
                  ResourceUtils.getString(string.personal_info_msg_u_mid_date),
                  this.y,
                  this.E()
               );
            }
         }
      } else if (var2 instanceof BasicsSetFragment) {
         StringBuilder var24 = new StringBuilder();
         var24.append("生日");
         var24.append(this.g);
         var24.append("年级");
         var24.append(this.m);
         var24.append("基础");
         var24.append(this.p);
         var24.append("性别");
         var24.append(this.h);
         L.el("infoSet", var24.toString());
         this.q.setBirthday(this.g);
         BasicsSetFragment var25 = (BasicsSetFragment)var2;
         this.p = var25.q();
         var7 = var25.r();
         String var26 = this.getResources().getString(string.Login_info_sumit);
         ZeroInfoBean var47 = this.v0;
         if (var47 != null) {
            int var38 = this.p;
            String var34;
            if (var38 == 0) {
               var34 = ResourceUtils.getString(string.Login_info_0_basic1);
               var26 = this.v0.getChooseBaseUploadInfo();
            } else {
               var34 = var7;
               if (var38 == 1) {
                  var26 = var47.getChooseUploadInfo();
                  var34 = var7;
               }
            }

            if (this.u0 != 1 && this.p != 0) {
               this.T("submit");
               var38 = this.u0;
               if (var38 == 2) {
                  this.f = 104;
                  this.S(false);
               } else if (var38 == 3) {
                  this.f = 105;
                  this.S(false);
               }
            } else {
               this.f = 102;
               if (this.v0.getShowList() != null && !this.v0.getShowList().isEmpty()) {
                  this.w0 = (ZeroInfoItem)this.v0.getShowList().get(0);
               }

               String var48 = this.getResources().getString(string.change_grade_basic_title_left);
               StringBuilder var43 = new StringBuilder();
               var43.append("【");
               var43.append(var34);
               var43.append("】");
               this.X(var48, var43.toString(), var26);
            }
         } else {
            this.f = 102;
            String var35 = this.getResources().getString(string.change_grade_basic_title_left);
            StringBuilder var49 = new StringBuilder();
            var49.append("【");
            var49.append(var7);
            var49.append("】");
            this.X(var35, var49.toString(), var26);
         }
      } else if (var2 instanceof ZeroScoreSetFragment) {
         ZeroInfoItem var44 = ((ZeroScoreSetFragment)var2).o();
         if (var44 != null) {
            this.w0 = var44;
         }

         this.f = 102;
         String var27 = this.getResources().getString(string.change_grade_basic_title_left);
         StringBuilder var36 = new StringBuilder();
         var36.append("【");
         var36.append(var44.getShowInfo());
         var36.append("】");
         this.X(var27, var36.toString(), this.v0.getChooseUploadInfo());
      } else if (var2 instanceof ZeroLevelSetFragment) {
         ZeroLevelSetFragment var28 = (ZeroLevelSetFragment)var2;
         ZeroInfoItem var50 = var28.o();
         String var29;
         if (var50 != null && var50.getLevel() != null && !var28.q()) {
            var29 = this.v0.getChooseUploadInfo();
         } else {
            this.p = 0;
            TPSKVExtKt.setIsBasicsSet(TPSKV.INSTANCE, 0);
            this.q.setIsChild(0);
            var29 = this.v0.getChooseBaseUploadInfo();
         }

         String var37 = var7;
         if (var50 != null) {
            this.w0 = var50;
            var37 = var50.getShowInfo();
         }

         this.f = 102;
         this.X(this.getResources().getString(string.change_grade_basic_title_left2), var37, var29);
      } else {
         this.S(false);
      }
   }

   protected void onPause() {
      super.onPause();
   }

   protected void onResume() {
      super.onResume();
   }

   @FunctionalInterface
   public interface ZeroInfoCallback {
      void apply(ZeroInfoBean var1);
   }
}
