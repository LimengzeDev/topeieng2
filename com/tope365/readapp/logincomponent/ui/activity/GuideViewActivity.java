package com.tope365.readapp.logincomponent.ui.activity;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.readapp.basecommon.utils.FileUtils;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.books.dialog.KnowledgeGuideDialog;
import com.tope365.readapp.logincomponent.ui.response.GuideIResponse;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.response.StageInfoResponse;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ToastUtils;
import com.tpln.core.utils.function.FunctionsKt;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.evaluation.provider.EvaluationProvider;
import com.tpln.evaluation.view.StageLevelDialog;
import com.tpln.module.login.LoginUtilsKt;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.view.dialog.DialogButtonType;
import com.tpln.view.dialog.DialogEnCommonInput;
import com.tpln.view.dialog.DialogEnCommonType;
import com.tpln.view.dialog.DialogStyles;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.widget.video.FullScreenVideoView;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

@Route(
   name = "引导页",
   path = "/logincomponent/guideview"
)
public class GuideViewActivity extends BaseMvcActivity {
   private KnowledgeGuideDialog a;
   private TextView b;
   private boolean c = false;
   private int d;
   private FullScreenVideoView e;
   @Autowired(
      name = "/enread/evaluation_impl"
   )
   @JvmField
   EvaluationProvider evaluationProvider;
   private RelativeLayout f;
   private Timer g;
   private boolean h = false;
   private int i;
   private boolean j = false;
   protected boolean k = false;
   protected boolean l = true;
   private String m = "";
   private TimerTask n;
   @SuppressLint({"HandlerLeak"})
   private Handler o = new Handler(this) {
      final GuideViewActivity a;

      public void handleMessage(Message var1) {
      }
   };

   private void D() {
      TPSKVExtKt.setSkipGuide(TPSKV.INSTANCE, true);
      LoginUtilsKt.navigateToMainOrClockGuide(this);
   }

   private void E() {
      this.o.removeCallbacksAndMessages(null);
      this.e.setVisibility(8);
      Timer var1 = this.g;
      if (var1 != null) {
         var1.cancel();
      }

      TimerTask var2 = this.n;
      if (var2 != null) {
         var2.cancel();
      }

      Handler var3 = this.o;
      if (var3 != null) {
         var3.removeMessages(1);
      }

      TPSKVExtKt.setInitGuide(TPSKV.INSTANCE, false);
      if (this.k) {
         this.C();
      } else if (this.j) {
         this.B();
      } else {
         this.D();
      }
   }

   private void initVideo() {
      FileUtils.INSTANCE.getGuideVideoPath(this.getApplication(), new x(this));
   }

   private void r() {
      ThemeExpandKt.setViewThemeIcon(this.findViewById(id.rl_bg), "theme_login_icon_guide_preivew", false, false);
      ThemeExpandKt.setViewThemeIcon(this.findViewById(id.tv_start), "theme_login_icon_guide_start", false, false);
   }

   public void B() {
      if (!this.isFinishing()) {
         KnowledgeGuideDialog var1 = new KnowledgeGuideDialog(this, new z(this));
         this.a = var1;
         var1.show();
      }
   }

   public void C() {
      DialogEnCommonInput var2 = new DialogEnCommonInput(
         DialogEnCommonType.LEVEL,
         this.m,
         String.format(ResourceUtils.getString(string.evaluation_stage_level_primary), this.m),
         DialogStyles.BLUE,
         ResourceUtils.getString(string.sure),
         ""
      );
      var2.setCanceledOnTouchOutside(false);
      var2.setCancelable(false);
      EvaluationProvider var1 = this.evaluationProvider;
      if (var1 != null) {
         var1.showStageDialog(this, var2, new Function2<StageLevelDialog, DialogButtonType, Unit>(this) {
            final GuideViewActivity a;

            public Unit a(StageLevelDialog var1, DialogButtonType var2) {
               return null;
            }
         });
         TPS var3 = TPS.INSTANCE;
         StringBuilder var4 = new StringBuilder();
         var4.append(TPSKV.INSTANCE.getStudentId());
         var4.append("stageDialog");
         var3.set(var4.toString(), Boolean.TRUE);
      }
   }

   public void initBefore() {
      ARouter.getInstance().inject(this);
      this.setDialogCanShow(false);
   }

   public void initView() {
      this.e = new FullScreenVideoView(AppManagerKt.getApplication());
      this.f = (RelativeLayout)this.findViewById(id.rl_bg);
      LayoutParams var1 = new LayoutParams(-1, -1);
      var1.addRule(13);
      this.f.addView(this.e, 0, var1);
      this.e.setVisibility(8);
      TextView var2 = (TextView)this.findViewById(id.tv_start);
      this.b = var2;
      var2.setOnClickListener(new OnClickListener(this) {
         final GuideViewActivity a;

         @SensorsDataInstrumented
         public void onClick(View var1) {
         }
      });
      this.r();
   }

   public void initdata() {
      this.s();
   }

   protected void onDestroy() {
      this.e.suspend();
      this.e.setOnErrorListener(null);
      this.e.setOnPreparedListener(null);
      this.e.setOnCompletionListener(null);
      this.e = null;
      this.f.removeAllViews();
      this.o.removeCallbacksAndMessages(null);
      super.onDestroy();
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      return var1 != 24 && var1 != 25;
   }

   protected void onPause() {
      super.onPause();
      FullScreenVideoView var1 = this.e;
      if (var1 != null && var1.isPlaying()) {
         this.h = true;
         this.i = this.e.getCurrentPosition();
         this.e.pause();
      }

      Timer var2 = this.g;
      if (var2 != null) {
         var2.cancel();
      }

      TimerTask var3 = this.n;
      if (var3 != null) {
         var3.cancel();
      }

      Handler var4 = this.o;
      if (var4 != null) {
         var4.removeMessages(1);
      }
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      if (var1 != 903) {
         if (var1 != 910) {
            if (var1 != 1709) {
               if (var1 == 1722) {
                  GuideIResponse var6 = (GuideIResponse)var3;
                  if (var6.code == 0) {
                     if (var6.isData()) {
                        this.initVideo();
                     } else {
                        this.l = false;
                        this.E();
                     }
                  } else {
                     ToastUtils.show(this, var6.message);
                  }
               }
            } else {
               StageInfoResponse var7 = (StageInfoResponse)var3;
               if (var7.code == 0 && var7.getData() != null) {
                  var3 = this.evaluationProvider;
                  if (var3 != null) {
                     var2 = var3.getStageVersion(var7.getData().getStageVersion());
                     if (!TextUtils.isEmpty(var2)) {
                        this.m = var2;
                        this.k = true;
                     }
                  }
               }
            }
         } else {
            try {
               JSONObject var12 = new JSONObject(var2);
               if (var12.optInt("code") == 0) {
                  JSONObject var9 = var12.getJSONObject("data");
                  var1 = var9.optInt("studySection");
                  this.d = var1;
                  TPSKVExtKt.setStudySection(TPSKV.INSTANCE, var1);
                  if (var9.optString("showGuidePage").equals("1")) {
                     this.j = true;
                  } else {
                     this.j = false;
                  }
               }
            } catch (Exception var4) {
               var4.printStackTrace();
            }
         }
      } else {
         if (!this.isFinishing()) {
            KnowledgeGuideDialog var10 = this.a;
            if (var10 != null && var10.isShowing()) {
               this.a.dismiss();
            }
         }

         this.D();
      }
   }

   public void onfail(int var1, String var2) {
      try {
         this.showToast(var2);
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      if (var1 == 1722) {
         this.initVideo();
      }
   }

   public void reflash() {
      Timer var1 = this.g;
      if (var1 != null) {
         var1.cancel();
      }

      TimerTask var2 = this.n;
      if (var2 != null) {
         var2.cancel();
      }

      if (!this.l) {
         this.E();
      } else {
         this.n = new TimerTask(this) {
            final GuideViewActivity a;

            @Override
            public void run() {
            }
         };
         var1 = new Timer();
         this.g = var1;
         var1.schedule(this.n, 0L, 100L);
         FullScreenVideoView var4 = this.e;
         if (var4 != null && !var4.isPlaying() && this.h) {
            this.h = false;
            this.e.start();
            this.e.seekTo(this.i);
         }
      }
   }

   protected void s() {
      TPSKV var1 = TPSKV.INSTANCE;
      if (TPSKVExtKt.isShowGuideItem(var1)) {
         this.B();
      } else if (InternationalConfig.getStatus("closeGuideVideo")) {
         this.initVideo();
         this.toNetWorkNew(NetUrl.GETKNOWLEDGEGUIDE, new Gson().toJson(new HashMap()), BaseResponse.class, null);
         if (!AppManagerKt.isInternationChannel()) {
            TPS var2 = TPS.INSTANCE;
            StringBuilder var3 = new StringBuilder();
            var3.append(var1.getStudentId());
            var3.append("stageDialog");
            if (!(Boolean)var2.get(var3.toString(), Boolean.FALSE) && FunctionsKt.isPrimarySchoolAgeStage() && TPSKVExtKt.isSelectEvaluationZero(var1)) {
               this.toNetWorkNew(NetUrl.STAGE_CHECK_VERSION, null, StageInfoResponse.class, null);
            }
         }
      } else {
         this.D();
      }
   }

   public boolean setHasWL() {
      return true;
   }

   public String setTag() {
      return this.getResources().getString(string.Login_guide_page);
   }

   public int setXMLView() {
      return layout.login_activity_guide_view;
   }
}
