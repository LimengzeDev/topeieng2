package com.tope365.readapp.skilllevel.cn;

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
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.skilllevel.PowerValueMainListLastModel;
import com.tope365.readapp.skilllevel.PowerValueMainListModel;
import com.tope365.readapp.skilllevel.PowerValueStudentDialog;
import com.tope365.readapp.skilllevel.cn.ListSkillRankResponse.DataBean;
import com.tope365.readapp.skilllevel.cn.PowerValueChallengeDialog.onClickListener;
import com.tope365.readapp.skilllevel.cn.PowerValueMainAdapter.OnItemClickListener;
import com.tope365.readapp.skilllevel.cn.PowerValueRankDialog.onStatusListener;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.L;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

@Route(
   name = "中国功力值主页",
   path = "/maincomponent/powervaluemain"
)
public class PowerValueMainActivity extends BaseMvcActivity {
   private ImageView a;
   private RelativeLayout b;
   private TextView c;
   private TextView d;
   private TextView e;
   private ImageView f;
   private ListView g;
   private LinearLayout h;
   private TextView i;
   private LinearLayout j;
   private LinearLayout k;
   private PowerValueMainAdapter l;
   private ArrayList<String> m = new ArrayList<>();
   private Timer n;
   private TimerTask o;
   private PowerValueRankDialog p;
   private int q = 20;
   private String r = "";
   private int s;
   private PowerValueDegreeModel t;
   private PowerValueChallengeDialog u;
   private LinearLayout v;
   private int w = -1;
   private int x = 0;

   private void A() {
      this.n = new Timer();
      TimerTask var1 = new TimerTask(this) {
         final PowerValueMainActivity a;

         @Override
         public void run() {
         }
      };
      this.o = var1;
      this.n.schedule(var1, 0L, 3000L);
   }

   private void B(String var1) {
      HashMap var2 = new HashMap();
      var2.put("skillId", Integer.parseInt(var1));
      this.toNetWorkNew(NetUrl.CHALLENGEPOWERVALUEBYID, new Gson().toJson(var2), PowerValueChallengeResponse.class, MyUtils.getString(string.data_loading_tip));
   }

   private void C() {
      HashMap var1 = new HashMap();
      this.toNetWorkNew(NetUrl.GETPOWERVALUEDEGREE, new Gson().toJson(var1), PowerValueDegreeResponse.class, MyUtils.getString(string.power_value_loading_tip));
   }

   private void D() {
      HashMap var1 = new HashMap();
      this.toNetWorkNew(
         NetUrl.GETPOWERVALUELIST, new Gson().toJson(var1), PowerValueMainListResponse.class, MyUtils.getString(string.power_value_list_loading_tip)
      );
   }

   private void E(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("pageNo:");
      var2.append(var1);
      L.e(var2.toString());
      HashMap var4 = new HashMap();
      StringBuilder var3 = new StringBuilder();
      var3.append("");
      var3.append(this.q);
      var4.put("pageSize", var3.toString());
      var3 = new StringBuilder();
      var3.append("");
      var3.append(var1);
      var4.put("pageNo", var3.toString());
      this.toNetWorkNew(NetUrl.GETPOWERVALUERANKLIST, new Gson().toJson(var4), ListSkillRankResponse.class, MyUtils.getString(string.leaderboard_loading_tip));
   }

   private void F(String var1, String var2) {
      this.r = var2;
      if (!var1.isEmpty()) {
         String[] var8 = var1.split(",");
         ArrayList var7 = new ArrayList();

         for (String var6 : var8) {
            PowerValueMainListBySkillIDModel var5 = new PowerValueMainListBySkillIDModel();
            var5.setStudentName(var6);
            var7.add(var5);
         }

         PowerValueStudentDialog var9 = new PowerValueStudentDialog();
         var9.a(this, this.r, var7);
         var9.c();
      }
   }

   private void G() {
      HashMap var1 = new HashMap();
      this.toNetWorkNew(NetUrl.GETPOWERVALUELISTTIPS, new Gson().toJson(var1), PowerValueMainListLastResponse.class, null);
   }

   private void assignViews() {
      RelativeLayout var1 = (RelativeLayout)this.findViewById(id.rl_title);
      this.a = (ImageView)this.findViewById(id.iv_back);
      this.b = (RelativeLayout)this.findViewById(id.rl_title1);
      this.c = (TextView)this.findViewById(id.tv_title_percent);
      this.d = (TextView)this.findViewById(id.tv_title_current);
      this.e = (TextView)this.findViewById(id.tv_title_info);
      this.f = (ImageView)this.findViewById(id.iv_rank);
      this.g = (ListView)this.findViewById(id.lv_test);
      this.h = (LinearLayout)this.findViewById(id.ll_show_tips);
      this.i = (TextView)this.findViewById(id.tv_show_tips);
      this.j = (LinearLayout)this.findViewById(id.ll_close_tips);
      this.k = (LinearLayout)this.findViewById(id.ll_error);
      TextView var2 = (TextView)this.findViewById(id.tv_errormsg);
      this.v = (LinearLayout)this.findViewById(id.fab_top);
      this.k.setOnClickListener(this);
      this.j.setOnClickListener(this);
      this.a.setOnClickListener(this);
      this.f.setOnClickListener(this);
      this.v.setOnClickListener(this);
      this.g.post(new f(this));
      this.g.setOnScrollListener(new OnScrollListener(this) {
         final PowerValueMainActivity a;

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
         }
      });
   }

   private void showError() {
      this.k.setVisibility(0);
      this.g.setVisibility(8);
      this.b.setVisibility(8);
      this.f.setVisibility(8);
      this.v.setVisibility(8);
   }

   private void showList() {
      this.g.setVisibility(0);
      this.v.setVisibility(0);
   }

   private void showNone() {
      this.k.setVisibility(8);
      this.g.setVisibility(8);
      this.b.setVisibility(8);
      this.f.setVisibility(8);
      this.v.setVisibility(8);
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
   private void u(ArrayList<PowerValueMainListModel> var1) {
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
            this.w = var3;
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
            var7.setSelectionFromTop(this.w, var2);
            return;
         } catch (Exception var5) {
            var10000 = var5;
            boolean var10 = false;
         }
      }

      Exception var8 = var10000;
      var8.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void v() {
      int var1;
      ListView var2;
      try {
         if (this.w == -1) {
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
            var2.setSelectionFromTop(this.w, var1);
         } catch (Exception var3) {
            boolean var5 = false;
         }
      }
   }

   private void y() {
      this.h.setVisibility(0);
   }

   private void z() {
      this.b.setVisibility(0);
      this.f.setVisibility(0);
   }

   public void initBefore() {
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      PowerValueMainAdapter var1 = new PowerValueMainAdapter(this, null);
      this.l = var1;
      var1.setListener(new OnItemClickListener(this) {
         final PowerValueMainActivity a;

         public void onChallenge(String var1) {
         }

         public void onStudentNameClick(String var1, String var2) {
         }
      });
      this.g.setAdapter(this.l);
      this.G();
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

         this.s = 1;
         this.E(1);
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

         this.v();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onPause() {
      super.onPause();
      this.stopTimer();
      PowerValueChallengeDialog var1 = this.u;
      if (var1 != null) {
         var1.b();
      }
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      switch (var1) {
         case 235:
            this.disPross();
            PowerValueDegreeResponse var14 = (PowerValueDegreeResponse)var3;
            if (var14.code == 0) {
               PowerValueDegreeModel var15 = var14.getData();
               this.t = var15;
               if (var15 != null) {
                  if (!TextUtils.isEmpty(var15.getSkillUnlockPrompt())) {
                     this.e.setText(this.t.getSkillUnlockPrompt());
                     this.e.setVisibility(0);
                  } else {
                     this.e.setVisibility(8);
                  }

                  this.c.setText(this.t.getSkillDegree());
                  var3 = this.d;
                  StringBuilder var16 = new StringBuilder();
                  var16.append(MyUtils.getString(string.current_power_value));
                  var16.append(this.t.getCurrentSkill());
                  var3.setText(var16.toString());
                  this.z();
                  this.D();
               }
            } else {
               this.showToast(var14.message);
               this.showError();
            }
            break;
         case 236:
            this.disPross();
            PowerValueMainListResponse var23 = (PowerValueMainListResponse)var3;
            if (var23.code == 0) {
               ArrayList var13 = var23.getData();
               if (var13 != null && var13.size() != 0) {
                  this.u(var13);
               } else {
                  this.showToast(var23.message);
                  this.showError();
               }
            } else {
               this.showToast(var23.message);
               this.showError();
            }
         case 237:
         default:
            break;
         case 238:
            PowerValueMainListLastResponse var11 = (PowerValueMainListLastResponse)var3;
            if (var11.code == 0) {
               ArrayList var4 = var11.getData();
               if (var4 != null && var4.size() != 0) {
                  var2 = "";

                  for (int var6 = 0; var6 < var4.size(); var6++) {
                     PowerValueMainListLastModel var5 = (PowerValueMainListLastModel)var4.get(var6);
                     StringBuilder var21 = new StringBuilder();
                     var21.append(var2);
                     var21.append(var5.getSkillTime());
                     var21.append(" ");
                     var21.append(var5.getStudentName());
                     var21.append(" ".concat(MyUtils.getString(string.rise_to)));
                     var21.append(var5.getTermName());
                     var21.append(var5.getUnitName());
                     var21.append("\n");
                     String var22 = var21.toString();
                     if ((var6 == var4.size() - 1 || var6 % 2 == 0) && var6 != var4.size() - 1) {
                        var2 = var22;
                        if (var4.size() != 1) {
                           continue;
                        }
                     }

                     this.m.add(var22.substring(0, var22.length() - 1));
                     var2 = "";
                  }

                  this.A();
               }
            }
            break;
         case 239:
            this.disPross();
            ListSkillRankResponse var8 = (ListSkillRankResponse)var3;
            if (var8.getCode() == 0) {
               if (var8.getData() != null && var8.getData().getStudentSkillClassRankList() != null && var8.getData().getStudentSkillClassRankList().size() > 0) {
                  DataBean var10 = var8.getData();
                  if (this.s == 1) {
                     this.s = -1;
                     PowerValueRankDialog var19 = new PowerValueRankDialog();
                     this.p = var19;
                     var19.c(this, TPSKVExtKt.getEnStudentName(TPSKV.INSTANCE), 1);
                     this.p.g(new onStatusListener(this) {
                        final PowerValueMainActivity a;

                        public void close() {
                        }

                        public void loadMore(int var1) {
                        }
                     });
                     this.p.h(var10.getRankNum(), var10.getPortraitUrl(), var10.getStudentName(), var10.getCurrentSkill());
                     this.p.f(true);
                     this.p.i();
                  }

                  PowerValueRankDialog var20 = this.p;
                  if (var20 != null) {
                     var20.b(var10.getStudentSkillClassRankList(), true);
                  }
               } else {
                  PowerValueRankDialog var9 = this.p;
                  if (var9 != null) {
                     if (this.s == 1) {
                        this.s = -1;
                        var9.f(false);
                     }

                     this.p.b(null, false);
                  }

                  this.showToast(MyUtils.getString(string.menu_nomore_data));
               }
            } else {
               this.showToast(var8.getMessage());
            }
            break;
         case 240:
            this.disPross();
            PowerValueChallengeResponse var7 = (PowerValueChallengeResponse)var3;
            if (var7.code == 0) {
               if (var7.getData() != null) {
                  PowerValueChallengeDialog var17 = this.u;
                  if (var17 == null) {
                     PowerValueChallengeDialog var18 = new PowerValueChallengeDialog();
                     this.u = var18;
                     var18.a(this, var7.message);
                  } else {
                     var17.c(var7.message);
                  }

                  this.u.d(new onClickListener(this, var7) {
                     final PowerValueChallengeResponse a;
                     final PowerValueMainActivity b;

                     public void accpet() {
                     }
                  });
                  this.u.f();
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
      this.showToast(MyUtils.getString(string.error_data));
      if (var1 == 235 || var1 == 236) {
         this.showError();
      }
   }

   public void reflash() {
      this.showNone();
      this.l.b();
      this.C();
      if (this.i != null) {
         ArrayList var1 = this.m;
         if (var1 != null && var1.size() != 0) {
            this.A();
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
      return layout.activity_power_value_main;
   }
}
