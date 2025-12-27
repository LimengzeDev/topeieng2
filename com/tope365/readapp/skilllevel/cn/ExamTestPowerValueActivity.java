package com.tope365.readapp.skilllevel.cn;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.crash.EnCrashUtils;
import com.crash.EnBaseCrash.AppBookCrash;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout.Tab;
import com.google.android.material.tabs.TabLayout.ViewPagerOnTabSelectedListener;
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.commonutils.Utils;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommon.widget.SentenceHintDialog;
import com.readapp.basecommon.widget.SentenceHintDialog.OnDialogClickListener;
import com.readapp.basecommon.widget.SentenceHintDialog.TDialogClickEvent;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.ExamTestAdapter2;
import com.tope365.readapp.maincomponent.controller.adapter.ExamTestFragmentAdapter;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.ExamTestModel1;
import com.tope365.readapp.maincomponent.model.bean.ExamTestModel1.ExerciseListBean;
import com.tope365.readapp.maincomponent.model.response.ExamTestUpdateResponse;
import com.tope365.readapp.maincomponent.model.response.TestBookResponse;
import com.tope365.readapp.maincomponent.ui.fragment.ExamTestTabFragment;
import com.tope365.readapp.maincomponent.ui.fragment.ExamTestTabFragment.onCheckListener;
import com.tope365.readapp.maincomponent.ui.view.ExamVDHLayout;
import com.tope365.readapp.maincomponent.ui.view.TestResultDialog;
import com.tope365.readapp.maincomponent.ui.view.helper.DefaultItemTouchHelpCallback;
import com.tope365.readapp.maincomponent.ui.view.helper.DefaultItemTouchHelper;
import com.tope365.readapp.maincomponent.ui.view.helper.DefaultItemTouchHelpCallback.OnItemTouchCallbackListener;
import com.tope365.readapp.skilllevel.cn.PowerValueResultDialog.onClickListener;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;

@Route(
   name = "中国功力值习题",
   path = "/maincomponent/powervalueexamtest"
)
public class ExamTestPowerValueActivity extends BaseMvcActivity {
   private String A;
   private TextView A0;
   private int B;
   private TabLayout B0;
   private DefaultItemTouchHelper C;
   private TabLayout C0;
   private SentenceHintDialog D;
   private ViewPager D0;
   private ArrayList<ExamTestTabFragment> E0;
   private ExamTestFragmentAdapter F0;
   private LinearLayout G0;
   private RelativeLayout H0;
   private RelativeLayout I0;
   private int J0;
   private RelativeLayout K0;
   private TextView L0;
   private TextView M0;
   private RelativeLayout N0;
   private TextView O0;
   private TextView P0;
   private boolean Q0;
   private int R0;
   int S0;
   int T0;
   private ArrayList<Integer> U0;
   private TextView a;
   private TextView b;
   private TextView c;
   private LinearLayout d;
   private RecyclerView e;
   private LinearLayout f;
   private RelativeLayout g;
   private TextView h;
   private int i = 300000;
   private int j = 300000;
   private int k = 300000;
   private Handler k0;
   private Timer l;
   private TimerTask m;
   private SimpleDateFormat n;
   private TextView o;
   private String p;
   private ImageView p0;
   private ExamTestAdapter2 q;
   private ArrayList<Integer> r = new ArrayList<>();
   private ArrayList<Long> s = new ArrayList<>();
   private String t;
   private List<ExerciseListBean> u = new ArrayList<>();
   private FrameLayout u0;
   private View v;
   private ImageView v0;
   private String w;
   private LinearLayout w0;
   private String x;
   private RelativeLayout x0;
   private String y;
   private ExamVDHLayout y0;
   private int z;
   private ScrollView z0;

   public ExamTestPowerValueActivity() {
      this.B = 1;
      this.k0 = new Handler();
      this.E0 = new ArrayList<>();
      this.Q0 = false;
      this.U0 = new ArrayList<>();
   }

   private String AnalyzeAnswer() {
      int var2;
      StringBuilder var4;
      label101: {
         var4 = new StringBuilder();
         ArrayList var5 = this.E0;
         if (var5 != null && var5.size() != 0) {
            this.z = 0;
            var5 = this.r;
            if (var5 != null && var5.size() != 0) {
               var2 = 0;
               int var9 = 0;

               while (var2 < this.U0.size()) {
                  int var3 = var9;
                  if (this.U0.get(var2) != -1) {
                     var3 = var9 + 1;
                  }

                  if (this.U0.get(var2) == this.r.get(var2)) {
                     this.z++;
                  }

                  var2++;
                  var9 = var3;
               }

               int var13 = 0;

               while (true) {
                  var2 = var9;
                  if (var13 >= this.U0.size()) {
                     break label101;
                  }

                  StringBuilder var17 = new StringBuilder();
                  var17.append(this.s.get(var13));
                  var17.append(":");
                  var17.append(this.U0.get(var13));
                  var17.append(":");
                  var17.append(this.r.get(var13));
                  var17.append(",");
                  var4.append(var17.toString());
                  var13++;
               }
            }
         } else if (this.q != null) {
            this.z = 0;
            var5 = this.s;
            if (var5 != null && var5.size() != 0 && this.u != null) {
               for (int var1 = 0; var1 < this.u.size(); var1++) {
                  if (this.u.get(var1).getMaterialExerciseID() == this.s.get(var1)) {
                     this.z++;
                     this.u.get(var1).setRight(true);
                  } else {
                     this.u.get(var1).setRight(false);
                  }

                  this.u.get(var1).setChoise(var1);
               }

               for (int var8 = 0; var8 < this.u.size(); var8++) {
                  StringBuilder var15 = new StringBuilder();
                  var15.append(this.u.get(var8).getMaterialExerciseID());
                  var15.append(":");
                  var15.append(this.u.get(var8).getChoise());
                  var15.append(":");
                  var15.append(this.s.get(var8));
                  var15.append(",");
                  var4.append(var15.toString());
               }
            }
         }

         var2 = 0;
      }

      this.A = "";
      int var10 = this.j - this.i;
      this.k = var10;
      if (var10 < 0) {
         this.k = 1000;
      }

      try {
         SimpleDateFormat var6 = new SimpleDateFormat(MyUtils.getString(string.mm_minutes_ss_seconds));
         var6.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
         Date var18 = new Date((long)this.k);
         this.A = var6.format(var18);
      } catch (Exception var7) {
         var7.printStackTrace();
      }

      this.k /= 1000;
      var10 = this.B;
      if (var10 != 1 && var10 != 2) {
         this.t = String.format(MyUtils.getString(string.answer_time_and_rgihtnum1), this.A, this.z, this.s.size());
      } else {
         this.t = String.format(MyUtils.getString(string.answer_time_and_rgihtnum), this.A, var2, this.z, this.r.size());
      }

      return var4.toString();
   }

   private void C(PowerValueResultModel var1) {
      if (var1.getIsComplete() == 1L) {
         if (!this.Q0) {
            PowerValueResultDialog var3 = new PowerValueResultDialog();
            boolean var2;
            if (var1.getIsSuccess() == 1L) {
               var2 = true;
            } else {
               var2 = false;
            }

            var3.a(this, var2, var1.getMessage(), var1.getGoldNum());
            var3.d();
            var3.c(new onClickListener(this) {
               final ExamTestPowerValueActivity a;

               public void accpet(boolean var1, int var2) {
               }
            });
         } else if (InternationalConfig.getStatus("skill")) {
            this.J();
         }
      } else {
         this.showToast(MyUtils.getString(string.server_exception_tip));
      }
   }

   private void D(ExamTestModel1 var1) {
      this.p = var1.getMaterialPaperID();
      this.i = var1.getTimeLimit() * 1000;
      this.j = var1.getTimeLimit() * 1000;
      this.u.clear();
      this.u.addAll(var1.getExerciseList());
      this.S0 = var1.getWordNum();
      this.T0 = var1.getTimeLimit();
      if (this.u.size() == 0) {
         this.showError();
      }

      if (this.u.size() != 0 && this.u.get(0).getExerciseKind() == 3) {
         this.B = this.u.get(0).getExerciseKind();
         this.G(var1);
         this.F(var1);
      } else {
         this.B = this.u.get(0).getExerciseKind();
         this.G(var1);
         this.E(var1);
         this.x0.setVisibility(0);
      }
   }

   private void E(ExamTestModel1 var1) {
      List var4 = var1.getExerciseList();
      this.r.clear();
      this.s.clear();

      for (ExerciseListBean var6 : var4) {
         this.r.add(var6.getExerciseAnswer());
         this.s.add(var6.getMaterialExerciseID());
      }

      this.z0.addView(this.v);
      ScrollView var7 = this.z0;
      byte var3 = 0;
      var7.setVisibility(0);
      TextView var14 = this.A0;
      String var8;
      if (this.B == 1) {
         var8 = MyUtils.getString(string.exam_multiple_choice);
      } else {
         var8 = MyUtils.getString(string.exam_true_or_false);
      }

      var14.setText(var8);

      for (int var2 = 0; var2 < var4.size(); var2++) {
         this.U0.add(-1);
         ExamTestTabFragment var9 = new ExamTestTabFragment();
         var9.setPosition(var2);
         var9.addInfo((ExerciseListBean)var4.get(var2));
         var9.setListener(new onCheckListener(this) {
            final ExamTestPowerValueActivity a;

            public void onCheck(int var1, int var2) {
            }
         });
         this.E0.add(var9);
      }

      for (int var12 = 0; var12 < this.E0.size(); var12++) {
         TabLayout var10 = this.B0;
         var10.addTab(var10.newTab());
      }

      ExamTestFragmentAdapter var11 = new ExamTestFragmentAdapter(this.getSupportFragmentManager(), this.E0);
      this.F0 = var11;
      this.D0.setAdapter(var11);
      this.B0.setupWithViewPager(this.D0);
      this.B0.setOnTabSelectedListener(new ViewPagerOnTabSelectedListener(this, this.D0) {
         final ExamTestPowerValueActivity a;

         public void onTabSelected(Tab var1) {
         }
      });

      for (int var13 = var3; var13 < this.E0.size(); var13++) {
         this.B0.getTabAt(var13).setCustomView(this.makeTabView(var13));
      }

      this.D0.addOnPageChangeListener(new OnPageChangeListener(this) {
         final ExamTestPowerValueActivity a;

         public void onPageScrollStateChanged(int var1) {
         }

         public void onPageScrolled(int var1, float var2, int var3) {
         }

         public void onPageSelected(int var1) {
         }
      });
   }

   private void F(ExamTestModel1 var1) {
      List var3 = var1.getExerciseList();
      this.r.clear();
      this.s.clear();

      for (int var2 = 0; var2 < var3.size(); var2++) {
         this.s.add(((ExerciseListBean)var3.get(((ExerciseListBean)var3.get(var2)).getExerciseAnswer())).getMaterialExerciseID());
         this.r.add(((ExerciseListBean)var3.get(var2)).getExerciseAnswer());
      }

      this.e.setLayoutManager(new LinearLayoutManager(this, 1, false));
      DefaultItemTouchHelper var5 = new DefaultItemTouchHelper(new DefaultItemTouchHelpCallback(new OnItemTouchCallbackListener(this) {
         final ExamTestPowerValueActivity a;

         public void clearView(ViewHolder var1) {
         }

         public boolean onMove(ViewHolder var1, int var2, int var3) {
            return false;
         }

         public void onSelectedChanged(ViewHolder var1, int var2) {
         }

         public void onSwiped(int var1) {
         }
      }));
      this.C = var5;
      var5.attachToRecyclerView(this.e);
      this.C.setDragEnable(true);
      this.C.setSwipeEnable(false);
      ExamTestAdapter2 var4 = new ExamTestAdapter2(this, var1.getExerciseList());
      this.q = var4;
      this.e.setAdapter(var4);
      this.e.setItemAnimator(new DefaultItemAnimator());
      this.q.setHeaderView(this.v);
      this.e.setVisibility(0);
   }

   private void G(ExamTestModel1 var1) {
      View var4 = View.inflate(this, layout.view_exam_header1, null);
      this.v = var4;
      TextView var15 = (TextView)var4.findViewById(id.tv_title);
      TextView var8 = (TextView)this.v.findViewById(id.tv_title_content);
      TextView var16 = (TextView)this.v.findViewById(id.tv_star);
      LinearLayout var17 = (LinearLayout)this.v.findViewById(id.ll_star);
      TextView var5 = (TextView)this.v.findViewById(id.tv_type1);
      TextView var10 = (TextView)this.v.findViewById(id.tv_type1_content);
      var5 = (TextView)this.v.findViewById(id.tv_word_num);
      TextView var9 = (TextView)this.v.findViewById(id.tv_word_num_content);
      var5 = (TextView)this.v.findViewById(id.tv_type2);
      TextView var12 = (TextView)this.v.findViewById(id.tv_type2_content);
      var5 = (TextView)this.v.findViewById(id.tv_cast_time);
      TextView var11 = (TextView)this.v.findViewById(id.tv_cast_time_content);
      var5 = (TextView)this.v.findViewById(id.tv_content);
      this.o = (TextView)this.v.findViewById(id.tv_test_content_analyze);
      TextView var7 = (TextView)this.v.findViewById(id.tv_kind_title);
      LinearLayout var6 = (LinearLayout)this.v.findViewById(id.ll_test_kind_title);
      var8.setText(var1.getTopicLessonName());
      var10.setText(var1.getLiteraryStyle());
      var12.setText(var1.getExamTopic());
      StringBuilder var26 = new StringBuilder();
      var26.append(var1.getWordNum());
      var26.append("");
      var9.setText(var26.toString());

      try {
         SimpleDateFormat var28 = new SimpleDateFormat(MyUtils.getString(string.mm_minutes_ss_seconds));
         var28.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
         Date var31 = new Date((long)(var1.getTimeLimit() * 1000));
         var11.setText(var28.format(var31));
      } catch (Exception var14) {
         var14.printStackTrace();
         EnCrashUtils var30 = EnCrashUtils.a;
         StringBuilder var27 = new StringBuilder();
         var27.append("testExam 2:");
         var27.append(var14.getMessage());
         var30.c("DTE003", var27.toString(), new AppBookCrash());
      }

      for (int var2 = 0; var2 < var1.getDifficultyRatio(); var2++) {
         View var29 = View.inflate(this, layout.item_star, null);
         var17.addView(var29, var2);
         LayoutParams var33 = (LayoutParams)var29.getLayoutParams();
         Resources var32 = this.getResources();
         int var3 = dimen.x17;
         var33.width = var32.getDimensionPixelOffset(var3);
         var33.height = this.getResources().getDimensionPixelOffset(var3);
         var29.setLayoutParams(var33);
      }

      if (!TextUtils.isEmpty(var1.getPaperContent())) {
         try {
            var5.setTypeface(Typeface.createFromAsset(this.getAssets(), "font/times.ttf"), 0);
         } catch (Exception var13) {
            var13.printStackTrace();
            EnCrashUtils var25 = EnCrashUtils.a;
            StringBuilder var24 = new StringBuilder();
            var24.append("exam 9:");
            var24.append(var13.getMessage());
            var25.c("DTE003", var24.toString(), new AppBookCrash());
         }

         var5.setText(var1.getPaperContent());
         var5.setVisibility(0);
      } else {
         var5.setVisibility(8);
         var6.setVisibility(0);
         var7.setText(var1.getPaperTitle());
      }

      var5 = this.o;
      StringBuilder var18 = new StringBuilder();
      var18.append(MyUtils.getString(string.parsing_tip));
      var18.append(var1.getPaperAnalyze());
      var5.setText(var18.toString());
      this.o.setVisibility(8);
   }

   private void H(int var1) {
      TestResultDialog var3 = new TestResultDialog();
      boolean var2;
      if (var1 < 0) {
         var2 = false;
      } else {
         var2 = true;
      }

      var3.createDialog(this, var1, this.z, this.A, var2);
      var3.setOnClickListener(new com.tope365.readapp.maincomponent.ui.view.TestResultDialog.onClickListener(this) {
         final ExamTestPowerValueActivity a;

         public void showResult() {
         }
      });
      var3.show();
   }

   private void I() {
      HashMap var1 = new HashMap();
      var1.put("skillId", this.J0);
      this.toNetWorkNew(
         NetUrl.GETCHALLENGEPOWERVALUERESULT,
         new Gson().toJson(var1),
         PowerValueResultResponse.class,
         MyUtils.getString(string.maincomponent_help_data_acquisition)
      );
   }

   private void J() {
      HashMap var1 = new HashMap();
      this.toNetWorkNew(
         NetUrl.GETCHALLENGEPOWERVALUEREVIEW, new Gson().toJson(var1), PowerValueReviewResponse.class, MyUtils.getString(string.obtaining_evaluation_results)
      );
   }

   private void assignViews() {
      this.y0 = (ExamVDHLayout)this.findViewById(id.exam_vdh);
      this.a = (TextView)this.findViewById(id.tv_finish);
      this.b = (TextView)this.findViewById(id.tv_time_cast);
      this.c = (TextView)this.findViewById(id.tv_update);
      this.d = (LinearLayout)this.findViewById(id.ll_test);
      this.z0 = (ScrollView)this.findViewById(id.sv_test);
      this.e = (RecyclerView)this.findViewById(id.rv_test);
      this.f = (LinearLayout)this.findViewById(id.ll_error);
      this.g = (RelativeLayout)this.findViewById(id.rl_title);
      this.H0 = (RelativeLayout)this.findViewById(id.rl_exam_content);
      this.x0 = (RelativeLayout)this.findViewById(id.rl_bottom_sheet);
      this.I0 = (RelativeLayout)this.findViewById(id.rl_gray_back);
      this.p0 = (ImageView)this.findViewById(id.iv_back);
      this.h = (TextView)this.findViewById(id.tv_title);
      this.w0 = (LinearLayout)this.findViewById(id.ll_bottom);
      this.A0 = (TextView)this.findViewById(id.tv_examkind_title);
      LinearLayout var1 = (LinearLayout)this.findViewById(id.ll_btn_bottomsheet);
      var1 = (LinearLayout)this.findViewById(id.ll_content);
      this.G0 = (LinearLayout)this.findViewById(id.ll_paixu);
      this.B0 = (TabLayout)this.findViewById(id.tablayout);
      this.C0 = (TabLayout)this.findViewById(id.tablayout_1);
      this.D0 = (ViewPager)this.findViewById(id.viewpager);
      this.u0 = (FrameLayout)this.findViewById(id.fl_gray_back);
      this.v0 = (ImageView)this.findViewById(id.iv_clock);
      this.M0 = (TextView)this.findViewById(id.tv_test_msg);
      this.K0 = (RelativeLayout)this.findViewById(id.rl_start);
      this.L0 = (TextView)this.findViewById(id.tv_start);
      this.P0 = (TextView)this.findViewById(id.tv_test_msg1);
      this.N0 = (RelativeLayout)this.findViewById(id.rl_start1);
      this.O0 = (TextView)this.findViewById(id.tv_start1);
      this.L0.setOnClickListener(this);
      this.p0.setVisibility(0);
      this.g.setOnClickListener(this);
      this.a.setOnClickListener(this);
      this.f.setOnClickListener(this);
      this.c.setOnClickListener(this);
      this.requestMeasure();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private View makePaixuTabView(int var1) {
      int var2;
      label35: {
         label34: {
            ArrayList var3;
            try {
               var3 = this.r;
            } catch (Exception var8) {
               boolean var10001 = false;
               break label34;
            }

            if (var3 != null) {
               try {
                  var2 = (Integer)var3.get(var1);
                  break label35;
               } catch (Exception var7) {
                  boolean var11 = false;
               }
            }
         }

         var2 = -1;
      }

      View var4 = LayoutInflater.from(this).inflate(layout.tablayout_exam_tab, null);
      TextView var5 = (TextView)var4.findViewById(id.tab_text);
      TextView var9 = (TextView)var4.findViewById(id.tab_icon);
      StringBuilder var6 = new StringBuilder();
      var6.append(var1 + 1);
      var6.append("");
      var5.setText(var6.toString());
      if (var2 != -1) {
         StringBuilder var10 = new StringBuilder();
         var10.append(String.valueOf((char)(var2 + 65)));
         var10.append("");
         var9.setText(var10.toString());
      } else {
         var9.setText(" ");
      }

      var9.setBackgroundResource(drawable.icon_tablayout_exam_right);
      return var4;
   }

   private View makeTabView(int var1) {
      View var5 = LayoutInflater.from(this).inflate(layout.tablayout_exam_tab, null);
      TextView var2 = (TextView)var5.findViewById(id.tab_text);
      TextView var3 = (TextView)var5.findViewById(id.tab_icon);
      StringBuilder var4 = new StringBuilder();
      var4.append(var1 + 1);
      var4.append("");
      var2.setText(var4.toString());
      var3.setText(" ");
      return var5;
   }

   private void requestMeasure() {
      int var1;
      if (VERSION.SDK_INT >= 28) {
         var1 = ScreenUtils.getHeight();
      } else {
         var1 = ScreenUtils.getHeight() - ScreenUtils.getStatusHeight();
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(" measuredHeight ");
      var4.append(var1);
      L.el("examVDH", var4.toString());
      Resources var5 = Utils.getApp().getResources();
      int var2 = dimen.y270;
      int var3 = var5.getDimensionPixelOffset(var2);
      android.view.ViewGroup.LayoutParams var6 = this.y0.getLayoutParams();
      var6.height = var1 * 2 - var3;
      this.y0.setLayoutParams(var6);
      android.widget.RelativeLayout.LayoutParams var7 = (android.widget.RelativeLayout.LayoutParams)this.x0.getLayoutParams();
      var7.height = var1;
      this.x0.setLayoutParams(var7);
      android.widget.RelativeLayout.LayoutParams var8 = (android.widget.RelativeLayout.LayoutParams)this.H0.getLayoutParams();
      var8.height = var1;
      this.H0.setLayoutParams(var8);
      android.widget.RelativeLayout.LayoutParams var9 = (android.widget.RelativeLayout.LayoutParams)this.I0.getLayoutParams();
      var9.height = var1;
      this.I0.setLayoutParams(var9);
      android.widget.RelativeLayout.LayoutParams var10 = (android.widget.RelativeLayout.LayoutParams)this.w0.getLayoutParams();
      var10.bottomMargin = var1 - Utils.getApp().getResources().getDimensionPixelOffset(var2);
      this.w0.setLayoutParams(var10);
      android.widget.RelativeLayout.LayoutParams var11 = (android.widget.RelativeLayout.LayoutParams)this.K0.getLayoutParams();
      var11.height = var1;
      this.K0.setLayoutParams(var11);
      ((android.widget.RelativeLayout.LayoutParams)this.N0.getLayoutParams()).height = var1;
      this.N0.setLayoutParams(var11);
   }

   private void showAnalyzeResult() {
      ArrayList var2 = this.E0;
      if (var2 != null && var2.size() != 0) {
         for (int var1 = 0; var1 < this.E0.size(); var1++) {
            this.E0.get(var1).setShowAnalyze(true);
            this.updateTabView(this.B0.getTabAt(var1).getCustomView(), var1, this.E0.get(var1).getChoise(), true);
         }

         if (this.D0.getCurrentItem() != 0) {
            this.D0.setCurrentItem(0, false);
         } else {
            this.E0.get(0).loadData();
         }
      }

      ExamTestAdapter2 var4 = this.q;
      if (var4 != null) {
         var4.setShowAnalyze(true);
         this.q.notifyDataSetChanged();
         DefaultItemTouchHelper var5 = this.C;
         if (var5 != null) {
            var5.attachToRecyclerView(null);
         }

         this.k0.postDelayed(new Runnable(this) {
            final ExamTestPowerValueActivity a;

            @Override
            public void run() {
            }
         }, 300L);
         this.C0.setOnTabSelectedListener(new ViewPagerOnTabSelectedListener(this, this.D0) {
            final ExamTestPowerValueActivity a;

            public void onTabSelected(Tab var1) {
            }
         });

         for (int var3 = 0; var3 < this.q.getChoiseList().size(); var3++) {
            Tab var6 = this.C0.newTab();
            var6.setCustomView(this.makePaixuTabView(var3));
            this.C0.addTab(var6);
         }
      }

      TextView var7 = this.o;
      if (var7 != null && !TextUtils.isEmpty(var7.getText()) && !TextUtils.equals(this.o.getText(), MyUtils.getString(string.parsing_null))) {
         this.o.setVisibility(0);
      }

      TextView var8 = this.b;
      if (var8 != null) {
         var8.setTextSize(0, (float)Utils.getApp().getResources().getDimensionPixelSize(dimen.x24));
         this.b.setText(this.t);
      }

      this.f.setVisibility(8);
      this.c.setVisibility(8);
      this.v0.setVisibility(8);
      this.a.setVisibility(0);
      this.p0.setVisibility(4);
   }

   private void showData(String var1) {
      ExamTestModel1 var3 = (ExamTestModel1)JsonUtil.INSTANCE.fromJson(var1, ExamTestModel1.class);
      if (var3 != null) {
         this.D(var3);
      }

      this.d.setVisibility(0);
      this.f.setVisibility(8);
      this.w0.setVisibility(0);
      this.c.setVisibility(0);
      int var2 = this.B;
      if (var2 != 1 && var2 != 2) {
         this.c.setBackgroundColor(Color.parseColor("#FEA61F"));
      } else {
         this.c.setBackgroundColor(Color.parseColor("#535353"));
      }

      this.b.setVisibility(0);
      this.a.setVisibility(8);
      this.K0.setVisibility(0);
      if (this.Q0) {
         if (this.R0 == 0) {
            this.M0.setText(MyUtils.getString(string.retelling_test_completed));
         } else {
            this.M0.setText(MyUtils.getString(string.reading_test_completed));
         }
      }
   }

   private void showError() {
      this.d.setVisibility(8);
      this.f.setVisibility(0);
      this.w0.setVisibility(8);
      this.x0.setVisibility(8);
   }

   private void showExitDialog() {
      PowerValueDialog var1 = new PowerValueDialog();
      if (this.Q0) {
         var1.b(
            this,
            MyUtils.getString(string.quit_midway_not_save_progress),
            MyUtils.getString(string.exit_testing_title),
            MyUtils.getString(string.continue_testing_title)
         );
      } else {
         var1.b(
            this,
            MyUtils.getString(string.quit_midway_not_save_progress1),
            MyUtils.getString(string.exit_testing_title),
            MyUtils.getString(string.continue_testing_title)
         );
      }

      var1.f(MyUtils.getString(string.exit_reminder_title));
      var1.e(new com.tope365.readapp.skilllevel.cn.PowerValueDialog.onClickListener(this) {
         final ExamTestPowerValueActivity a;

         public void accpet() {
         }

         public void cancel() {
         }
      });
      var1.g();
   }

   private void showNone() {
      this.d.setVisibility(8);
      this.f.setVisibility(8);
      this.w0.setVisibility(8);
      this.x0.setVisibility(8);
   }

   private void stopTimer() {
      Timer var1 = this.l;
      if (var1 != null) {
         var1.cancel();
      }

      TimerTask var2 = this.m;
      if (var2 != null) {
         var2.cancel();
      }
   }

   private void timeCast() {
      this.l = new Timer();
      TimerTask var1 = new TimerTask(this) {
         final ExamTestPowerValueActivity a;

         @Override
         public void run() {
         }
      };
      this.m = var1;
      this.l.schedule(var1, 0L, 1000L);
   }

   private void toGetTestInfo() {
      PostParams var2 = new PostParams();
      StringBuilder var1 = new StringBuilder();
      var1.append(this.w);
      var1.append("");
      var2.addParams("bookId", var1.toString());
      this.toNetWorkNew(NetUrl.GETTESTBOOK, new Gson().toJson(var2), TestBookResponse.class, MyUtils.getString(string.exam_exercise_getting));
   }

   private void toUpdate() {
      this.stopTimer();
      this.I0.setVisibility(0);
      this.u0.setOnClickListener(this);
      String var2 = this.AnalyzeAnswer();
      PostParams var1 = new PostParams();
      StringBuilder var3 = new StringBuilder();
      var3.append(this.w);
      var3.append("");
      var1.addParams("bookId", var3.toString());
      if (!TextUtils.isEmpty(this.x)) {
         var1.addParams("studentTaskId", this.x);
      }

      if (!TextUtils.isEmpty(this.y)) {
         var1.addParams("studentTaskBookId", this.y);
      }

      var3 = new StringBuilder();
      var3.append(this.J0);
      var3.append("");
      var1.addParams("skillId", var3.toString());
      var3 = new StringBuilder();
      var3.append(this.k);
      var3.append("");
      var1.addParams("answerTime", var3.toString());
      var1.addParams("materialExerciseIds", var2);
      StringBuilder var4 = new StringBuilder();
      var4.append(this.p);
      var4.append("");
      var1.addParams("materialPaperId", var4.toString());
      StringBuilder var5 = new StringBuilder();
      var5.append(this.B);
      var5.append("");
      var1.addParams("exerciseKind", var5.toString());
      StringBuilder var6 = new StringBuilder();
      var6.append(this.S0);
      var6.append("");
      var1.addParams("wordNum", var6.toString());
      StringBuilder var7 = new StringBuilder();
      var7.append(this.T0);
      var7.append("");
      var1.addParams("timeLimit", var7.toString());
      this.toNetWorkNew(NetUrl.UPDATETESTBOOK, new Gson().toJson(var1), ExamTestUpdateResponse.class, MyUtils.getString(string.exam_exercise_submitting));
   }

   private void updateTabView(View var1, int var2, int var3, boolean var4) {
      TextView var5 = (TextView)var1.findViewById(id.tab_text);
      TextView var7 = (TextView)var1.findViewById(id.tab_icon);
      StringBuilder var6 = new StringBuilder();
      var6.append(var2 + 1);
      var6.append("");
      var5.setText(var6.toString());
      if (this.B == 2) {
         if (var3 != -1) {
            if (var3 != 0) {
               if (var3 != 1) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append(var3 + 1);
                  var8.append("");
                  var7.setText(var8.toString());
               } else {
                  var7.setText("F");
               }
            } else {
               var7.setText("T");
            }
         } else {
            var7.setText(" ");
         }
      } else {
         switch (var3) {
            case -1:
               var7.setText(" ");
               break;
            case 0:
               var7.setText("A");
               break;
            case 1:
               var7.setText("B");
               break;
            case 2:
               var7.setText("C");
               break;
            case 3:
               var7.setText("D");
               break;
            case 4:
               var7.setText("E");
               break;
            case 5:
               var7.setText("F");
               break;
            case 6:
               var7.setText("G");
               break;
            default:
               StringBuilder var9 = new StringBuilder();
               var9.append(var3 + 1);
               var9.append("");
               var7.setText(var9.toString());
         }
      }

      if (var4) {
         if (var3 == this.r.get(var2)) {
            var7.setBackgroundResource(drawable.icon_tablayout_exam_right);
         } else {
            var7.setBackgroundResource(drawable.icon_tablayout_exam_wrong);
         }
      } else {
         var7.setBackgroundResource(drawable.icon_tablayout_exam_normal);
      }
   }

   public void initBefore() {
      Bundle var1 = this.getIntent().getExtras();
      this.w = var1.getString("bookID", "0");
      this.x = var1.getString("studentTaskID", "-1");
      this.y = var1.getString("studentTaskBookID", "");
      this.Q0 = var1.getBoolean("isReview", false);
      this.R0 = var1.getInt("mode", 0);
      this.J0 = var1.getInt("skillID", 0);
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      this.h.setText(MyUtils.getString(string.exam_exercise));
      this.showNone();
      this.toGetTestInfo();
   }

   public void onBackPressed() {
      this.showExitDialog();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.showExitDialog();
      } else if (var2 == id.ll_error) {
         this.initdata();
      } else if (var2 == id.tv_finish) {
         if (!NoFastClickUtils.isFastClick()) {
            this.I();
         }
      } else if (var2 == id.tv_update) {
         if (NoFastClickUtils.isFastClick()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         var2 = this.B;
         if ((var2 == 1 || var2 == 2) && this.U0.contains(-1) && this.i > 0) {
            this.showToast(MyUtils.getString(string.exam_continue_answer_hint));
            ViewPager var3 = this.D0;
            if (var3 != null) {
               var3.setCurrentItem(this.U0.indexOf(-1), false);
            }
         } else {
            this.toUpdate();
         }
      } else if (var2 == id.fl_gray_back) {
         this.showToast(MyUtils.getString(string.exam_not_continue_answer_hint));
      } else if (var2 == id.tv_start && !NoFastClickUtils.isFastClick()) {
         try {
            this.K0.setVisibility(8);
            this.y0.removeView(this.K0);
         } catch (Exception var4) {
            var4.printStackTrace();
         }

         if (this.B == 3) {
            this.showDialogOne("exam_test_first_107", false);
         } else {
            this.showDialogTwo("exam_test_second_107", false);
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onDestroy() {
      super.onDestroy();
      this.stopTimer();
   }

   protected void onPause() {
      super.onPause();
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      this.disPross();
      if (var1 != 210) {
         if (var1 != 211) {
            if (var1 != 242) {
               if (var1 == 243) {
                  PowerValueResultResponse var5 = (PowerValueResultResponse)var3;
                  if (var5.code == 0 && var5.getData() != null) {
                     this.C(var5.getData());
                  } else {
                     this.showToast(var5.message);
                  }
               }
            } else {
               this.disPross();
               PowerValueReviewResponse var6 = (PowerValueReviewResponse)var3;
               if (var6.code == 0) {
                  if (var6.getData() != null) {
                     PowerValueReviewModel var7 = var6.getData();
                     if (var7.getIsComplete() == 0) {
                        this.N0.setVisibility(0);
                        this.P0.setText(var7.getMessage());
                        this.O0.setOnClickListener(new OnClickListener(this, var7) {
                           final PowerValueReviewModel a;
                           final ExamTestPowerValueActivity b;

                           @SensorsDataInstrumented
                           public void onClick(View var1) {
                           }
                        });
                     } else {
                        TPSKV.INSTANCE.setEnIsNeedReviewSkill(0);
                        var3 = new PowerValueResultDialog();
                        var3.a(this, true, var7.getMessage(), var7.getGoldNum());
                        var3.d();
                        var3.c(new onClickListener(this) {
                           final ExamTestPowerValueActivity a;

                           public void accpet(boolean var1, int var2) {
                           }
                        });
                     }
                  }
               } else {
                  this.showToast(var6.message);
               }
            }
         } else {
            ExamTestUpdateResponse var8 = (ExamTestUpdateResponse)var3;
            if (var8.code == 0) {
               if (var8.getData() != null) {
                  try {
                     this.I0.setVisibility(8);
                     this.y0.removeView(this.I0);
                  } catch (Exception var4) {
                     var4.printStackTrace();
                  }

                  this.H(var8.getData().getGoldNum());
               } else {
                  this.showToast(var8.message);
               }
            } else {
               this.showToast(var8.message);
            }
         }
      } else {
         TestBookResponse var9 = (TestBookResponse)var3;
         if (var9.code == 0) {
            if (!TextUtils.isEmpty(var9.getData().getExerciseContent())) {
               this.showData(var9.getData().getExerciseContent());
            } else {
               this.showError();
            }
         } else {
            this.showToast(var9.message);
            this.showError();
         }
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      this.setStartWL();
      return super.onTouchEvent(var1);
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      if (var1 == 210) {
         this.showError();
      }
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return true;
   }

   public String setTag() {
      return "习题练习";
   }

   public int setXMLView() {
      return layout.activity_exam_test_power_value;
   }

   public void showDialogOne(String var1, boolean var2) {
      if (TextUtils.isEmpty(TPSKVExtKt.getPowerValueReview(TPSKV.INSTANCE, var1))) {
         SentenceHintDialog var3 = this.D;
         if (var3 != null) {
            var3.dismiss();
            this.D = null;
         }

         var3 = new SentenceHintDialog();
         this.D = var3;
         var3.setImageId(drawable.exam_test_first_banner_1, var2, 1, var1);
         this.D.createExit(this);
         this.D.setOnDialogClickListener(new OnDialogClickListener(this) {
            final ExamTestPowerValueActivity a;

            public void onDialogClick(TDialogClickEvent var1) {
            }
         });
         this.D.show();
      } else {
         this.timeCast();
      }
   }

   public void showDialogTwo(String var1, boolean var2) {
      if (TextUtils.isEmpty(TPSKVExtKt.getPowerValueReview(TPSKV.INSTANCE, var1))) {
         SentenceHintDialog var3 = this.D;
         if (var3 != null) {
            var3.dismiss();
            this.D = null;
         }

         var3 = new SentenceHintDialog();
         this.D = var3;
         var3.setImageId(drawable.exam_test_second_banner_1, var2, 1, var1);
         this.D.createExit(this);
         this.D.setOnDialogClickListener(new OnDialogClickListener(this) {
            final ExamTestPowerValueActivity a;

            public void onDialogClick(TDialogClickEvent var1) {
            }
         });
         this.D.show();
      } else {
         this.timeCast();
      }
   }
}
