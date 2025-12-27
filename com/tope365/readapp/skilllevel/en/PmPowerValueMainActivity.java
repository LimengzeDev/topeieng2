package com.tope365.readapp.skilllevel.en;

import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.AbsListView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.utils.MyUtils;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.skilllevel.PowerValueMainListLastModel;
import com.tope365.readapp.skilllevel.PowerValueMainListModel;
import com.tope365.readapp.skilllevel.PowerValueStudentDialog;
import com.tope365.readapp.skilllevel.cn.PowerValueChallengeDialog;
import com.tope365.readapp.skilllevel.cn.PowerValueDegreeModel;
import com.tope365.readapp.skilllevel.cn.PowerValueDegreeResponse;
import com.tope365.readapp.skilllevel.cn.PowerValueMainAdapter;
import com.tope365.readapp.skilllevel.cn.PowerValueMainListBySkillIDResponse;
import com.tope365.readapp.skilllevel.cn.PowerValueMainListLastResponse;
import com.tope365.readapp.skilllevel.cn.PowerValueMainListResponse;
import com.tope365.readapp.skilllevel.cn.PowerValueChallengeDialog.onClickListener;
import com.tope365.readapp.skilllevel.cn.PowerValueMainAdapter.OnItemClickListener;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

@Route(
   name = "美国功力值首页",
   path = "/maincomponent/pmpowervaluemain"
)
public class PmPowerValueMainActivity extends BaseMvcActivity {
   private ImageView a;
   private RelativeLayout b;
   private TextView c;
   private TextView d;
   private TextView e;
   private LinearLayout f;
   private ListView g;
   private LinearLayout h;
   private TextView i;
   private LinearLayout j;
   private LinearLayout k;
   private PowerValueMainAdapter l;
   private ArrayList<String> m = new ArrayList<>();
   private Timer n;
   private TimerTask o;
   private String p;
   private int q;
   private PowerValueDegreeModel r;
   private PowerValueChallengeDialog s;
   private LinearLayout t;
   private int u;
   private LinearLayout v;
   private int w;

   public PmPowerValueMainActivity() {
      new Handler();
      this.p = "";
      this.u = -1;
      this.w = 0;
   }

   private void A(int var1) {
   }

   private void B(String var1, String var2) {
   }

   private void C() {
   }

   private void assignViews() {
      RelativeLayout var1 = (RelativeLayout)this.findViewById(id.rl_title);
      this.a = (ImageView)this.findViewById(id.iv_back);
      this.b = (RelativeLayout)this.findViewById(id.rl_title1);
      this.c = (TextView)this.findViewById(id.tv_title_percent);
      this.d = (TextView)this.findViewById(id.tv_title_current);
      this.e = (TextView)this.findViewById(id.tv_title_info);
      this.f = (LinearLayout)this.findViewById(id.iv_rank);
      this.v = (LinearLayout)this.findViewById(id.iv_history);
      this.g = (ListView)this.findViewById(id.lv_test);
      this.h = (LinearLayout)this.findViewById(id.ll_show_tips);
      this.i = (TextView)this.findViewById(id.tv_show_tips);
      this.j = (LinearLayout)this.findViewById(id.ll_close_tips);
      this.k = (LinearLayout)this.findViewById(id.ll_error);
      TextView var2 = (TextView)this.findViewById(id.tv_errormsg);
      this.t = (LinearLayout)this.findViewById(id.fab_top);
      this.k.setOnClickListener(this);
      this.j.setOnClickListener(this);
      this.a.setOnClickListener(this);
      this.f.setOnClickListener(this);
      this.v.setOnClickListener(this);
      this.t.setOnClickListener(this);
      this.g.setOnScrollListener(new OnScrollListener(this) {
         final PmPowerValueMainActivity a;

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
         }
      });
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void s(ArrayList<PowerValueMainListModel> var1) {
      int var4 = var1.size() - 1;
      int var2 = 0;

      int var3;
      while (true) {
         var3 = var4;
         if (var2 >= var1.size()) {
            break;
         }

         if (((PowerValueMainListModel)var1.get(var2)).getSkillStatus() == 1L) {
            var3 = var2;
            break;
         }

         var2++;
      }

      this.l.a(var1);
      this.l.notifyDataSetChanged();
      this.showList();

      Exception var10000;
      label42: {
         try {
            this.u = var3;
            var2 = this.getResources().getDimensionPixelOffset(dimen.y400);
            var7 = this.g;
         } catch (Exception var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label42;
         }

         if (var7 == null) {
            return;
         }

         try {
            var7.setSelectionFromTop(this.u, var2);
            return;
         } catch (Exception var5) {
            var10000 = var5;
            boolean var10 = false;
         }
      }

      Exception var8 = var10000;
      var8.printStackTrace();
   }

   private void showError() {
      this.k.setVisibility(0);
      this.g.setVisibility(8);
      this.b.setVisibility(8);
      this.f.setVisibility(8);
      this.v.setVisibility(8);
      this.t.setVisibility(8);
   }

   private void showList() {
      this.g.setVisibility(0);
      this.t.setVisibility(0);
   }

   private void showNone() {
      this.k.setVisibility(8);
      this.g.setVisibility(8);
      this.b.setVisibility(8);
      this.f.setVisibility(8);
      this.v.setVisibility(8);
      this.t.setVisibility(8);
   }

   private void stopTimer() {
      Timer var1 = this.n;
      if (var1 != null) {
         var1.cancel();
      }

      TimerTask var2 = this.o;
      if (var2 != null) {
         var2.cancel();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void t() {
      int var1;
      ListView var2;
      try {
         if (this.u == -1) {
            return;
         }

         var1 = this.getResources().getDimensionPixelOffset(dimen.y400);
         var2 = this.g;
      } catch (Exception var4) {
         boolean var10001 = false;
         return;
      }

      if (var2 != null) {
         try {
            var2.setSelectionFromTop(this.u, var1);
         } catch (Exception var3) {
            boolean var5 = false;
         }
      }
   }

   private void u() {
      this.h.setVisibility(0);
   }

   private void v() {
      this.b.setVisibility(0);
      this.f.setVisibility(0);
      this.v.setVisibility(0);
   }

   private void w() {
      this.n = new Timer();
      TimerTask var1 = new TimerTask(this) {
         final PmPowerValueMainActivity a;

         @Override
         public void run() {
         }
      };
      this.o = var1;
      this.n.schedule(var1, 0L, 3000L);
   }

   private void x(String var1) {
   }

   private void y() {
   }

   private void z() {
   }

   public void initBefore() {
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      PowerValueMainAdapter var1 = new PowerValueMainAdapter(this, null, true);
      this.l = var1;
      var1.setListener(new OnItemClickListener(this) {
         final PmPowerValueMainActivity a;

         public void onChallenge(String var1) {
         }

         public void onStudentNameClick(String var1, String var2) {
         }
      });
      this.g.setAdapter(this.l);
      this.C();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.iv_back) {
         this.finish();
      } else if (var2 == id.iv_rank) {
         if (NoFastClickUtils.isFastClick()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         this.q = 1;
         this.A(1);
      } else if (var2 == id.iv_history) {
         if (NoFastClickUtils.isFastClick()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         this.toActivity("/maincomponent/eva_history", false);
      } else if (var2 == id.ll_close_tips) {
         this.stopTimer();
         this.h.setVisibility(8);
         this.m.clear();
      } else if (var2 == id.ll_error) {
         this.reflash();
      } else if (var2 == id.fab_top) {
         if (NoFastClickUtils.isFastClick()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         this.t();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onPause() {
      super.onPause();
      this.stopTimer();
      PowerValueChallengeDialog var1 = this.s;
      if (var1 != null) {
         var1.b();
      }
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      switch (var1) {
         case 246:
            this.disPross();
            PowerValueDegreeResponse var12 = (PowerValueDegreeResponse)var3;
            if (var12.code == 200) {
               PowerValueDegreeModel var13 = var12.getData();
               this.r = var13;
               if (var13 != null) {
                  if (!TextUtils.isEmpty(var13.getSkillUnlockPrompt())) {
                     this.e.setText(this.r.getSkillUnlockPrompt());
                     this.e.setVisibility(0);
                  } else {
                     this.e.setVisibility(8);
                  }

                  this.c.setText(this.r.getSkillDegree());
                  var3 = this.d;
                  StringBuilder var14 = new StringBuilder();
                  var14.append(MyUtils.getString(string.current_power_value));
                  var14.append(this.r.getCurrentSkill());
                  var3.setText(var14.toString());
                  this.v();
                  this.z();
               }
            } else {
               this.showToast(var12.message);
               this.showError();
            }
            break;
         case 247:
            this.disPross();
            PowerValueMainListResponse var20 = (PowerValueMainListResponse)var3;
            if (var20.code == 200) {
               ArrayList var11 = var20.getData();
               if (var11 != null && var11.size() != 0) {
                  this.s(var11);
               } else {
                  this.showToast(var20.message);
                  this.showError();
               }
            } else {
               this.showToast(var20.message);
               this.showError();
            }
            break;
         case 248:
            this.disPross();
            PowerValueMainListBySkillIDResponse var10 = (PowerValueMainListBySkillIDResponse)var3;
            if (var10.code == 200) {
               if (var10.getData() != null && var10.getData().size() != 0) {
                  PowerValueStudentDialog var19 = new PowerValueStudentDialog();
                  var19.a(this, this.p, var10.getData());
                  var19.c();
               } else {
                  this.showToast(var10.message);
               }
            } else {
               this.showToast(var10.message);
            }
            break;
         case 249:
            PowerValueMainListLastResponse var8 = (PowerValueMainListLastResponse)var3;
            if (var8.code == 200) {
               ArrayList var4 = var8.getData();
               if (var4 != null && var4.size() != 0) {
                  var2 = "";

                  for (int var6 = 0; var6 < var4.size(); var6++) {
                     PowerValueMainListLastModel var5 = (PowerValueMainListLastModel)var4.get(var6);
                     StringBuilder var17 = new StringBuilder();
                     var17.append(var2);
                     var17.append(var5.getSkillTime());
                     var17.append(" ");
                     var17.append(var5.getStudentName());
                     var17.append(" ".concat(MyUtils.getString(string.rise_to)));
                     var17.append(var5.getTermName());
                     var17.append(var5.getUnitName());
                     var17.append("\n");
                     String var18 = var17.toString();
                     if ((var6 == var4.size() - 1 || var6 % 2 == 0) && var6 != var4.size() - 1) {
                        var2 = var18;
                        if (var4.size() != 1) {
                           continue;
                        }
                     }

                     this.m.add(var18.substring(0, var18.length() - 1));
                     var2 = "";
                  }

                  this.w();
               }
            }
         case 250:
         default:
            break;
         case 251:
            this.disPross();
            PmPowerValueReviewResponse var7 = (PmPowerValueReviewResponse)var3;
            if (var7.code == 200) {
               if (var7.getData() != null) {
                  PowerValueChallengeDialog var15 = this.s;
                  if (var15 == null) {
                     PowerValueChallengeDialog var16 = new PowerValueChallengeDialog();
                     this.s = var16;
                     var16.a(this, var7.message);
                     this.s.e(var7.message, (float)this.getResources().getDimensionPixelSize(dimen.x30));
                  } else {
                     var15.e(var7.message, (float)this.getResources().getDimensionPixelSize(dimen.x30));
                  }

                  this.s.d(new onClickListener(this, var7) {
                     final PmPowerValueReviewResponse a;
                     final PmPowerValueMainActivity b;

                     public void accpet() {
                     }
                  });
                  this.s.f();
               } else {
                  this.showToast(var7.message);
               }
            } else {
               this.showToast(var7.message);
            }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      if (var1 == 246 || var1 == 247) {
         this.showError();
      }
   }

   public void reflash() {
      this.showNone();
      this.l.b();
      this.y();
      if (this.i != null) {
         ArrayList var1 = this.m;
         if (var1 != null && var1.size() != 0) {
            this.w();
         }
      }
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return "功力值主页";
   }

   public int setXMLView() {
      return layout.activity_pm_power_value_main;
   }
}
