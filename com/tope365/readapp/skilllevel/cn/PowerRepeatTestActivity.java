package com.tope365.readapp.skilllevel.cn;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnPreparedListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.TextView.BufferType;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.crash.EnCrashUtils;
import com.crash.EnBaseCrash.AppBookCrash;
import com.crash.EnBaseCrash.AppMediaPlayerCrash;
import com.google.gson.Gson;
import com.readapp.basecommon.AppConstant;
import com.readapp.basecommon.GlobalStaticVariables;
import com.readapp.basecommon.commonutils.AppUtils;
import com.readapp.basecommon.commonutils.CommonUtils;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.commonutils.Utils;
import com.readapp.basecommon.commonutils.File.BaseFileUtils;
import com.readapp.basecommon.commonutils.File.BaseFileUtils.OnFileZipListener;
import com.readapp.basecommon.commonutils.File.BaseFileUtils.UnZipListener;
import com.readapp.basecommon.commonutils.codec.MD5Utils;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener;
import com.readapp.basecommon.commonutils.image.ImageLoaderUtil;
import com.readapp.basecommon.database.PutReadStatusModel;
import com.readapp.basecommon.database.RealmUtil;
import com.readapp.basecommon.database.TpsSpokenCache;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommon.widget.BaseDialog;
import com.readapp.basecommon.widget.DialogInterface;
import com.readapp.basecommon.widget.SentenceHintDialog;
import com.readapp.basecommon.widget.DialogInterface.onDialogAccpetClickListener;
import com.readapp.basecommon.widget.DialogInterface.onDialogCancelClickListener;
import com.readapp.basecommon.widget.SentenceHintDialog.OnDialogClickListener;
import com.readapp.basecommon.widget.SentenceHintDialog.TDialogClickEvent;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.componentservice.main.bean.ReadStatusModel;
import com.tope365.readapp.maincomponent.controller.adapter.StudyCenterListViewNewAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.StudyCenterListViewNewAdapter.getLongClickListener;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.AddAndDeleLabelModel;
import com.tope365.readapp.maincomponent.model.bean.HomeMoreDataModel;
import com.tope365.readapp.maincomponent.model.bean.LookUpModel;
import com.tope365.readapp.maincomponent.model.bean.PicGameModel;
import com.tope365.readapp.maincomponent.model.bean.TranslateModel;
import com.tope365.readapp.maincomponent.model.bean.UnderlineWord;
import com.tope365.readapp.maincomponent.model.response.LabelListResponse;
import com.tope365.readapp.maincomponent.model.response.LookUpResponse;
import com.tope365.readapp.maincomponent.model.response.NewUpadtaResponse;
import com.tope365.readapp.maincomponent.model.response.ReadStatusResponse;
import com.tope365.readapp.maincomponent.model.response.UnderlineWordResponse;
import com.tope365.readapp.maincomponent.model.response.senTranResponse;
import com.tope365.readapp.maincomponent.ui.view.DictContentDialog;
import com.tope365.readapp.maincomponent.ui.view.UpdateLevelDialog;
import com.tope365.readapp.maincomponent.ui.view.DictContentDialog.onStatusChangeListener;
import com.tope365.readapp.maincomponent.ui.view.UpdateLevelDialog.OnDismissListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.LookUpDialog;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener;
import com.tope365.readapp.maincomponent.ui.view.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent;
import com.tope365.readapp.maincomponent.ui.view.popupwindow.CollectPopupWindow;
import com.tope365.readapp.maincomponent.utils.BookUtils;
import com.tope365.readapp.maincomponent.utils.FormatBookUtil;
import com.tope365.readapp.maincomponent.utils.UploadReadLogUtil;
import com.tope365.readapp.skilllevel.cn.PowerValueDialog.onClickListener;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.StringUtilsKt;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.core.utils.tts.TextToSpeechProxy;
import com.tpln.enbook.base.utils.EnBookLogUtilsKt;
import com.tpln.enbook.readBook.bean.ReadLogJson;
import com.tpln.refactor.R.color;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.view.dialog.BaseLoadingDialog;
import com.tpln.xsengine.TPXsEngine;
import com.tpln.xsengine.WordScoreModel;
import com.tpln.xsengine.interfaces.TPXsEngineInitListener;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import io.realm.RealmResults;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import org.jetbrains.annotations.NotNull;

@Route(
   name = "中国功力值读书",
   path = "/enread/powerrepeattest"
)
public class PowerRepeatTestActivity extends BaseMvcActivity implements OnClickListener, getLongClickListener {
   private static boolean j2;
   private static String k2;
   private String A;
   private boolean A0;
   private TextView A1;
   private String B;
   private boolean B0;
   private TextView B1;
   private String C;
   private boolean C0;
   private boolean C1;
   private String D;
   private boolean D0;
   private int D1;
   private boolean E0;
   private int E1;
   private boolean F0;
   private int F1;
   private boolean G0;
   private boolean G1;
   private boolean H0;
   private TextToSpeechProxy H1;
   private List<HashMap<String, String>> I0;
   private final PowerRepeatTestActivity.MyUpZipHandler I1;
   private List<Map<String, Object>> J0;
   private String J1;
   private ArrayList<Integer> K0;
   private TextView K1;
   private HashMap<Integer, Boolean> L0;
   private String L1;
   private AddAndDeleLabelModel M0;
   private SpannableStringBuilder M1;
   private File N0;
   private boolean N1;
   private FileInputStream O0;
   private boolean O1;
   private TextView P0;
   Runnable P1;
   private ImageView Q0;
   private Timer Q1;
   private ImageView R0;
   private String R1;
   private ImageView S0;
   private String S1;
   private ImageView T0;
   private String T1;
   private ImageView U0;
   private String U1;
   private ImageView V0;
   private String V1;
   private RelativeLayout W0;
   private String W1;
   private RelativeLayout X0;
   private TranslateModel X1;
   private LinearLayout Y0;
   private int Y1;
   private LinearLayout Z0;
   private String Z1;
   private int a = 3;
   private ListView a1;
   private String a2;
   private int b;
   private ReadStatusModel b1;
   private String b2;
   private int c;
   private StudyCenterListViewNewAdapter c1;
   private int c2;
   private int d;
   private MediaPlayer d1;
   public BroadcastReceiver d2;
   private int e;
   private LookUpDialog e1;
   private long e2;
   private int f;
   private DictContentDialog f1;
   private long f2;
   private int g;
   private UpdateLevelDialog g1;
   private int g2;
   private int h;
   private SentenceHintDialog h1;
   boolean h2;
   private String i;
   private boolean i1;
   private final TPXsEngineListener i2;
   private int j = 60;
   private CollectPopupWindow j1;
   private int k = 60;
   private String k0;
   private Handler k1;
   private int l;
   private String l1;
   private int m;
   private int m1;
   private int n = -1;
   private String n1;
   private int o = 0;
   private BaseDialog o1;
   private int p = 10000;
   private String p0;
   private boolean p1;
   private int q = 1;
   private String q1;
   private int r = 1;
   private TextView r1;
   private String s = "0";
   private RelativeLayout s1;
   private int t = 0;
   private PowerValueDialog t1;
   private int u = 4;
   private long u0;
   private String u1;
   private int v = 4;
   private long v0;
   private String v1;
   private int w = -1;
   private long w0;
   private int w1;
   private String x = "101";
   private boolean x0;
   private boolean x1;
   private String y = "";
   private boolean y0;
   private ImageView y1;
   private String z;
   private boolean z0;
   private RelativeLayout z1;

   public PowerRepeatTestActivity() {
      this.u0 = 0L;
      this.w0 = 0L;
      this.x0 = false;
      this.A0 = false;
      this.B0 = false;
      this.C0 = false;
      this.D0 = false;
      this.E0 = true;
      this.F0 = false;
      this.G0 = false;
      this.H0 = true;
      this.I0 = new ArrayList<>();
      this.J0 = new ArrayList<>();
      this.K0 = new ArrayList<>();
      this.L0 = new HashMap<>();
      this.M0 = new AddAndDeleLabelModel();
      this.i1 = false;
      this.k1 = new Handler();
      this.l1 = "";
      this.m1 = 0;
      this.n1 = "";
      this.p1 = false;
      this.x1 = false;
      this.C1 = true;
      this.F1 = 0;
      this.G1 = false;
      this.I1 = new PowerRepeatTestActivity.MyUpZipHandler(this);
      this.N1 = false;
      this.O1 = false;
      this.P1 = new Runnable(this) {
         final PowerRepeatTestActivity a;

         @Override
         public void run() {
         }
      };
      this.S1 = "";
      this.T1 = "6089273411ZDln0Mgwy";
      this.U1 = "data";
      this.V1 = "json";
      this.W1 = "20170614Tope@365#!HsTc-1101A";
      this.d2 = new BroadcastReceiver(this) {
         final PowerRepeatTestActivity a;

         public void onReceive(Context var1, Intent var2) {
         }
      };
      this.h2 = false;
      this.i2 = new TPXsEngineListener(this) {
         final PowerRepeatTestActivity a;

         public void onBegin() {
         }

         public void onError(int var1, @NotNull String var2) {
         }

         public void onPlayCompleted() {
         }

         public void onRecordLengthOut() {
         }

         public void onRecordStatus(boolean var1) {
         }

         public void onResult(WordScoreModel var1) {
         }

         public void onStop() {
         }

         public void onUpdateVolume(int var1) {
         }
      };
   }

   private void A1(ReadStatusModel var1, UnZipListener var2) {
      String var4;
      label21: {
         var4 = BaseFileUtils.isBookZipExists(AppConstant.GLocalReadDataDownLoadPath, var1.getBookId(), var1.getBookVersion());
         this.i = var1.getBookId();
         if (j2 && !k2.equals("0")) {
            if (!j2) {
               break label21;
            }

            String var5 = this.i;
            StringBuilder var3 = new StringBuilder();
            var3.append(k2);
            var3.append("");
            if (!var5.equals(var3.toString())) {
               break label21;
            }
         }

         this.b = var1.getSenNum() + 1;
      }

      this.k0 = var1.getImageType();
      if (!TextUtils.isEmpty(var4)) {
         L.el("PowerRepeatTest", "zip包存在!");
         var4 = var1.getPwd();
         StringBuilder var6 = new StringBuilder();
         var6.append(var1.getBookId());
         var6.append("");
         BaseFileUtils.unZipBookMethod(var4, var6.toString(), var1.getBookVersion(), new OnFileZipListener(this, var1, var2) {
            final ReadStatusModel a;
            final UnZipListener b;
            final PowerRepeatTestActivity c;

            public void zipPath(String var1) {
            }
         });
      } else {
         L.el("PowerRepeatTest", "zip包不存在!");
         this.C = var1.getPwd();
         var4 = var1.getDownloadPath();
         StringBuilder var7 = new StringBuilder();
         var7.append(var1.getBookId());
         var7.append("");
         var2.upZipPath("", var4, var7.toString(), var1.getBookVersion(), var1.getBookName(), var1.getBookLevel(), var1.getPwd());
      }
   }

   private void B1() {
      if (j2 && !k2.equals("0")) {
         this.y1(k2);
      } else {
         this.k();
      }
   }

   private void N1(int var1, double var2, int var4) {
      int var5 = (int)((double)var4 * var2);
      var4 = this.p;
      if (var5 >= var4) {
         var4 = var5 / var4 * var4 - this.getResources().getDimensionPixelOffset(dimen.y240);
         if (var4 != this.o) {
            this.a1.setSelection(var1);
            this.k1.postDelayed(new Runnable(this, var4) {
               final int a;
               final PowerRepeatTestActivity b;

               @Override
               public void run() {
               }
            }, 100L);
         }

         this.o = var4;
      } else {
         this.a1.setSelection(var1);
      }
   }

   private void O1() {
      this.D1 = this.b1.getFirstSubtractScore();
      this.E1 = this.b1.getSecondSubtractScore();
      String var3 = this.b1.getSkillId();
      boolean var2 = false;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = Integer.parseInt(this.b1.getSkillId());
      }

      if (var1 != 0) {
         this.C0 = true;
      } else {
         this.C0 = false;
      }

      TPSKV var4 = TPSKV.INSTANCE;
      TPSKVExtKt.setIsGongliBook(var4, this.C0);
      TPSKVExtKt.setIsLastSenNum(var4, false);
      this.B = this.b1.getBookVersion();
      this.l = this.b1.getBookLevel();
      this.A = this.b1.getBookName();
      this.m = this.b1.getIsFavorite();
      this.b1.getDownloadPath();
      this.b1.getPwd();
      if (this.b1.getIsCenter() == 1) {
         var2 = true;
      }

      this.G1 = var2;
      this.showProgressDialog(MyUtils.getString(string.book_search));
      ThreadManager.Companion.getINSTANCE().setExecutors(new Runnable(this) {
         final PowerRepeatTestActivity a;

         @Override
         public void run() {
         }
      });
   }

   private void P1(RealmResults<PutReadStatusModel> var1, boolean var2) {
      if (var1 != null && var1.size() != 0) {
         String var3 = BookUtils.f(1, var1, this.w1);
         String var4 = var3;
         if (var3.charAt(var3.length() - 1) == ',') {
            var4 = var3.substring(0, var3.length() - 1);
         }

         StringBuilder var6 = new StringBuilder();
         var6.append("[");
         var6.append(var4);
         var6.append("]");
         var3 = var6.toString();
         HashMap var5 = new HashMap();
         var5.put("cryptoStr", var3);
         var5.put("skillId", this.w1);
         if (var2) {
            this.toNetWorkNew(
               NetUrl.PUTREADSTATUS_URL,
               new Gson().toJson(var5),
               BaseResponse.class,
               this.getResources().getString(string.spoken_upload_listening_reading_records)
            );
         } else {
            this.toNetWorkNew(NetUrl.PUTREADSTATUS_URL, new Gson().toJson(var5), BaseResponse.class, null);
         }
      }
   }

   private void R1(int var1) {
      StringBuilder var4 = new StringBuilder();
      var4.append("ID_VOLUME=");
      var4.append(var1);
      L.il("xsEngine", var4.toString());
      if (var1 == 0) {
         this.S0.setVisibility(8);
         this.T0.setVisibility(8);
      } else if (var1 == 1) {
         this.S0.setVisibility(0);
         this.T0.setVisibility(0);
         ImageView var7 = this.S0;
         var1 = drawable.book_icon_record_1;
         var7.setImageResource(var1);
         this.T0.setImageResource(var1);
      } else {
         this.S0.setVisibility(0);
         this.T0.setVisibility(0);
         ImageView var8 = this.S0;
         var1 = drawable.book_icon_record_2;
         var8.setImageResource(var1);
         this.T0.setImageResource(var1);
      }

      long var2 = AppUtils.getSystemTime();
      var4 = new StringBuilder();
      var4.append("textNum=");
      var4.append(this.g2);
      L.il("xsEngine", var4.toString());
      var4 = new StringBuilder();
      var4.append("textTime=");
      var4.append(this.f2);
      L.il("xsEngine", var4.toString());
      if (this.B0 && var2 - this.e2 > this.f2) {
         this.e2 = var2;
         L.il("xsEngine", "out of time");
         this.G0 = false;
         this.R0.setVisibility(8);
         this.S0.setVisibility(8);
         this.T0.setVisibility(8);
         TPXsEngine.Companion.getInstance().stopNeedResult();
      }
   }

   private void S1() {
      Map var4 = null;
      int var3 = 0;
      int var1 = 1;

      while (var1 < this.I0.size()) {
         var4 = this.I0.get(var1);
         int var2 = var3;
         if (var4.get("text") != null) {
            var2 = ++var3;
            if (var3 == this.b) {
               break;
            }
         }

         var1++;
         var3 = var2;
      }

      var1 = Integer.parseInt((String)var4.get("indexInList"));
      String var7 = (String)var4.get("text");
      this.p1 = true;
      this.positionHide(var7, var1, this.g);
      this.a1.setSelection(var1 - 1);
   }

   private void W1(UnderlineWord var1) {
      ThreadManager.Companion.getINSTANCE().setExecutors(new Runnable(this, var1) {
         final UnderlineWord a;
         final PowerRepeatTestActivity b;

         @Override
         public void run() {
         }
      });
   }

   private void X1(int var1) {
      this.w1(var1);
      var1 = new Random().nextInt(12);
      StringBuilder var2 = new StringBuilder();
      var2.append("wav/");
      var2.append(var1 + 1);
      var2.append(".mp3");
      this.playNotification(var2.toString());
   }

   private void Y1() {
      HashMap var1 = new HashMap();
      var1.put("skillId", this.w1);
      this.toNetWorkNew(
         NetUrl.GETCHALLENGEPOWERVALUERESULT,
         new Gson().toJson(var1),
         PowerValueResultResponse.class,
         MyUtils.getString(string.maincomponent_help_data_acquisition)
      );
   }

   private void Z1() {
      HashMap var1 = new HashMap();
      this.toNetWorkNew(
         NetUrl.GETCHALLENGEPOWERVALUEREVIEW, new Gson().toJson(var1), PowerValueReviewResponse.class, MyUtils.getString(string.obtaining_evaluation_results)
      );
   }

   private void assignViews() {
      this.a1 = (ListView)this.findViewById(id.lv_book);
      this.W0 = (RelativeLayout)this.findViewById(id.rl_play);
      this.X0 = (RelativeLayout)this.findViewById(id.layout_add_label);
      this.R0 = (ImageView)this.findViewById(id.iv_volume);
      this.S0 = (ImageView)this.findViewById(id.ivVolumeStart);
      this.T0 = (ImageView)this.findViewById(id.ivVolumeEnd);
      this.Q0 = (ImageView)this.findViewById(id.iv_more);
      this.U0 = (ImageView)this.findViewById(id.iv_start);
      this.V0 = (ImageView)this.findViewById(id.iv_end);
      this.Y0 = (LinearLayout)this.findViewById(id.ll_error);
      this.Z0 = (LinearLayout)this.findViewById(id.ll_bookerror);
      TextView var1 = (TextView)this.findViewById(id.tv_bookerrormsg);
      this.P0 = var1;
      var1.setText(String.format(MyUtils.getString(string.tip_kefu_error_info2), "010-52527739"));
      this.r1 = (TextView)this.findViewById(id.tv_title);
      this.A1 = (TextView)this.findViewById(id.tv_review_msg);
      this.B1 = (TextView)this.findViewById(id.tv_start);
      this.s1 = (RelativeLayout)this.findViewById(id.rl_title);
      this.y1 = (ImageView)this.findViewById(id.iv_back);
      this.R0.setVisibility(8);
      this.S0.setVisibility(8);
      this.T0.setVisibility(8);
      this.a1.setVisibility(8);
      this.Y0.setOnClickListener(this);
      this.U0.setOnClickListener(this);
      this.V0.setOnClickListener(this);
      this.Q0.setOnClickListener(this);
      this.z1 = (RelativeLayout)this.findViewById(id.rl_start);
      this.y1.setVisibility(0);
      this.s1.setOnClickListener(this);
      this.X0.setOnClickListener(this);
   }

   private void f2() {
      BaseFileUtils.deleteBookFiles();
      this.Y0.setVisibility(8);
      this.Z0.setVisibility(8);
      TPSKV var1 = TPSKV.INSTANCE;
      if (!TextUtils.isEmpty(var1.getEnBookReadLog(var1))) {
         HashMap var2 = new HashMap();
         var2.put("cryptoStr", EnBookLogUtilsKt.getLocalReadLog());
         var2.put("skillId", this.w1);
         this.toNetWorkNew(
            NetUrl.PUTREADSTATUS_URL,
            new Gson().toJson(var2),
            BaseResponse.class,
            this.getResources().getString(string.spoken_upload_listening_reading_records)
         );
      } else {
         RealmResults var3 = RealmUtil.getInstance().checkReadStatus(var1.getStudentId());
         if (var3 != null && var3.size() != 0) {
            this.P1(var3, true);
         } else if (this.x0) {
            this.Y1();
         } else {
            this.B1();
         }
      }

      Map var4 = UploadReadLogUtil.b();
      if (var4 != null) {
         var4.put("oralLevel", this.z1());
         this.toNetWorkNew(
            NetUrl.PUTUPDATASPOKENDATAINSERT,
            new Gson().toJson(var4),
            BaseResponse.class,
            this.getResources().getString(string.spoken_upload_listening_reading_records)
         );
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private int getSentenceNum(String var1, int var2, String var3, String var4) {
      AppUtils.getSystemTime();
      this.q = 1;
      byte var9 = 0;
      int var8 = 1;
      int var5 = 0;

      int var6;
      while (true) {
         int var7 = var5;
         var6 = var5;

         label293: {
            Exception var10000;
            label301: {
               try {
                  if (var8 >= this.I0.size()) {
                     break;
                  }
               } catch (Exception var43) {
                  var10000 = var43;
                  boolean var10001 = false;
                  break label301;
               }

               var7 = var5;

               Map var11;
               try {
                  var11 = this.I0.get(var8);
               } catch (Exception var42) {
                  var10000 = var42;
                  boolean var58 = false;
                  break label301;
               }

               var6 = var5;
               var7 = var5;

               try {
                  if (TextUtils.isEmpty((CharSequence)var11.get("text"))) {
                     break label293;
                  }
               } catch (Exception var41) {
                  var10000 = var41;
                  boolean var59 = false;
                  break label301;
               }

               var7 = var5;

               String var13;
               try {
                  var13 = (String)var11.get("text");
               } catch (Exception var40) {
                  var10000 = var40;
                  boolean var60 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  this.y = var13;
               } catch (Exception var39) {
                  var10000 = var39;
                  boolean var61 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var3.substring(var2);
               } catch (Exception var38) {
                  var10000 = var38;
                  boolean var62 = false;
                  break label301;
               }

               var6 = var5;
               var7 = var5;

               try {
                  if (!var3.contains(var13)) {
                     break label293;
                  }
               } catch (Exception var37) {
                  var10000 = var37;
                  boolean var63 = false;
                  break label301;
               }

               var6 = var5;
               var7 = var5;

               try {
                  if (!var13.contains(var1)) {
                     break label293;
                  }
               } catch (Exception var36) {
                  var10000 = var36;
                  boolean var64 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var6 = var3.indexOf(var13, 0);
               } catch (Exception var34) {
                  var10000 = var34;
                  boolean var65 = false;
                  break label301;
               }

               while (true) {
                  var7 = var5;

                  try {
                     if (var13.length() + var6 >= var2) {
                        break;
                     }
                  } catch (Exception var35) {
                     var10000 = var35;
                     boolean var66 = false;
                     break label301;
                  }

                  if (var6 == -1) {
                     break;
                  }

                  var7 = var5;

                  try {
                     var6 = var3.indexOf(var13, var6 + 1);
                  } catch (Exception var33) {
                     var10000 = var33;
                     boolean var67 = false;
                     break label301;
                  }
               }

               if (var6 == -1) {
                  var6 = var5;
                  break label293;
               }

               label303: {
                  try {
                     var6 = Integer.parseInt((String)var11.get("sentenceNum"));
                  } catch (Exception var30) {
                     boolean var68 = false;
                     break label303;
                  }

                  var5 = var6;

                  String[] var12;
                  try {
                     var12 = var4.split(",");
                  } catch (Exception var29) {
                     boolean var69 = false;
                     break label303;
                  }

                  var5 = var6;

                  int var10;
                  try {
                     var10 = var12.length;
                  } catch (Exception var28) {
                     boolean var70 = false;
                     break label303;
                  }

                  var7 = 0;

                  while (true) {
                     if (var7 < var10) {
                        var5 = var6;

                        label236: {
                           try {
                              if (Integer.parseInt(var12[var7]) == var6) {
                                 break label236;
                              }
                           } catch (Exception var32) {
                              boolean var71 = false;
                              break label303;
                           }

                           var7++;
                           continue;
                        }

                        var52 = true;
                        break;
                     }

                     var52 = false;
                     break;
                  }

                  if (!var52) {
                     break label293;
                  }

                  var5 = var6;

                  try {
                     var2 -= var3.indexOf(var13);
                  } catch (Exception var27) {
                     boolean var72 = false;
                     break label303;
                  }

                  if (var2 <= 0) {
                     break;
                  }

                  var5 = var6;

                  try {
                     var3 = var13.substring(0, var2).split(" ");
                  } catch (Exception var26) {
                     boolean var73 = false;
                     break label303;
                  }

                  var5 = var6;

                  try {
                     var10 = var3.length;
                  } catch (Exception var25) {
                     boolean var74 = false;
                     break label303;
                  }

                  var7 = 1;
                  var8 = var9;

                  while (var8 < var10) {
                     var2 = var7;
                     var5 = var6;

                     label225: {
                        try {
                           if (!TextUtils.equals(var3[var8].replaceAll("\"", "").toLowerCase(), var1.toLowerCase())) {
                              break label225;
                           }
                        } catch (Exception var31) {
                           boolean var75 = false;
                           break label303;
                        }

                        var2 = var7 + 1;
                     }

                     var8++;
                     var7 = var2;
                  }

                  var5 = var6;

                  try {
                     this.q = var7;
                     break;
                  } catch (Exception var24) {
                     boolean var76 = false;
                  }
               }

               var7 = var5;

               try {
                  var44 = EnCrashUtils.a;
               } catch (Exception var23) {
                  var10000 = var23;
                  boolean var77 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var49 = new StringBuilder;
               } catch (Exception var22) {
                  var10000 = var22;
                  boolean var78 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var49./* $VF: Unable to resugar constructor */<init>();
               } catch (Exception var21) {
                  var10000 = var21;
                  boolean var79 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var49.append("查词INDEX ERROR=");
               } catch (Exception var20) {
                  var10000 = var20;
                  boolean var80 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var49.append((String)var11.get("text"));
               } catch (Exception var19) {
                  var10000 = var19;
                  boolean var81 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var4 = var49.toString();
               } catch (Exception var18) {
                  var10000 = var18;
                  boolean var82 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var50 = new AppBookCrash;
               } catch (Exception var17) {
                  var10000 = var17;
                  boolean var83 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var50./* $VF: Unable to resugar constructor */<init>();
               } catch (Exception var16) {
                  var10000 = var16;
                  boolean var84 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  var44.c("UNK003", var4, var50);
               } catch (Exception var15) {
                  var10000 = var15;
                  boolean var85 = false;
                  break label301;
               }

               var7 = var5;

               try {
                  this.q = 1;
               } catch (Exception var14) {
                  var10000 = var14;
                  boolean var86 = false;
                  break label301;
               }

               var6 = var5;
               break;
            }

            Exception var45 = var10000;
            var45.printStackTrace();
            var6 = var7;
            break;
         }

         var8++;
         var5 = var6;
      }

      AppUtils.getSystemTime();
      return var6;
   }

   private void j(String var1) {
      int var3 = 0;
      this.g2 = 0;
      this.f2 = 0L;
      char[] var8 = var1.toCharArray();

      for (int var4 = var8.length; var3 < var4; var3++) {
         char var2 = var8[var3];
         StringBuilder var7 = new StringBuilder();
         var7.append(var2);
         var7.append("");
         if (!TextUtils.equals(var7.toString(), " ")) {
            var7 = new StringBuilder();
            var7.append(var2);
            var7.append("");
            if (!TextUtils.equals(var7.toString(), "!")) {
               var7 = new StringBuilder();
               var7.append(var2);
               var7.append("");
               if (!TextUtils.equals(var7.toString(), ".")) {
                  var7 = new StringBuilder();
                  var7.append(var2);
                  var7.append("");
                  if (!TextUtils.equals(var7.toString(), ",")) {
                     continue;
                  }
               }
            }
         }

         this.g2++;
      }

      long var5 = (long)Math.ceil((double)this.g2 * 0.8) * 1000L;
      this.f2 = var5;
      if (var5 < 8000L) {
         this.f2 = 8000L;
      }
   }

   private void k() {
      this.E0 = true;
      this.i1 = false;
      HashMap var1 = new HashMap();
      GlobalStaticVariables var2 = GlobalStaticVariables.INSTANCE;
      if (var2.isTeachTaskId() == 1) {
         var1.put("teacherTaskId", null);
         var2.setTeachTaskId(0);
      } else {
         var1.put("teacherTaskId", this.z);
      }

      this.toNetWorkNew(NetUrl.GETREADSTASTUS_URL, new Gson().toJson(var1), ReadStatusResponse.class, MyUtils.getString(string.book_learning_status));
   }

   private void l() {
      if (this.h2) {
         this.S1 = "";
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append(this.b);
         var4.append(",");
         this.S1 = var4.toString();
         this.w0 = 0L;
      }

      String var5 = this.i;
      int var1 = this.b;
      long var2 = this.u0;
      String var16 = this.v1;
      String var6 = this.u1;
      StringBuilder var7 = new StringBuilder();
      var7.append(this.w1);
      var7.append("");
      String var9 = var7.toString();
      String var10 = this.z;
      String var17 = this.b1.getBookBranch();
      String var11 = this.b1.getBookSource();
      String var8 = this.S1;
      StringBuilder var12 = new StringBuilder();
      var12.append(this.w0);
      var12.append("");
      String var18 = var12.toString();
      StringBuilder var13 = new StringBuilder();
      var13.append(this.v);
      var13.append("");
      String var19 = var13.toString();
      StringBuilder var14 = new StringBuilder();
      var14.append(this.b);
      var14.append("");
      String var20 = var14.toString();
      StringBuilder var15 = new StringBuilder();
      var15.append(this.l);
      var15.append("");
      EnBookLogUtilsKt.saveReadLog(
         new ReadLogJson(
            "", var5, "", var1, var2, "", "0", var16, var6, "0", 3, var1, var9, 5, var10, var17, var11, var8, var18, var19, var20, var15.toString(), 0, 2
         )
      );
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void play() {
      this.R1 = "";
      this.z0 = true;
      this.R0.setVisibility(8);
      this.S0.setVisibility(8);
      this.T0.setVisibility(8);
      this.G0 = false;
      this.setStartWL();
      Boolean var9 = Boolean.FALSE;
      Map var7 = null;
      int var4 = 1;
      int var5 = 0;

      Boolean var8;
      while (true) {
         var8 = var9;
         if (var4 >= this.I0.size()) {
            break;
         }

         var7 = this.I0.get(var4);
         int var3 = var5;
         if (var7.get("text") != null) {
            var3 = ++var5;
            if (var5 == this.b) {
               var8 = Boolean.TRUE;
               break;
            }
         }

         var4++;
         var5 = var3;
      }

      if (!var8) {
         this.showToast(this.getString(string.book_speak_finish));
         this.a1.setVisibility(4);
         this.W0.setVisibility(4);
         this.e = 0;
         this.x0 = true;
         this.procReadOver();
         if (TPSKVExtKt.getIsUploadMp3(TPSKV.INSTANCE) == 1) {
            this.s = this.i;
            this.k1.sendEmptyMessageDelayed(2, 5000L);
         } else {
            this.s = "0";
         }
      } else {
         label723: {
            Exception var10000;
            label747: {
               try {
                  var5 = Integer.parseInt((String)var7.get("indexInList"));
                  var148 = (String)var7.get("text");
                  this.R1 = var148;
                  this.positionHide(var148, var5, this.g);
               } catch (Exception var141) {
                  var10000 = var141;
                  boolean var10001 = false;
                  break label747;
               }

               double var1 = 0.0;

               int var142;
               try {
                  View var152 = this.c1.getView(var5, null, this.a1);
                  var152.measure(0, 0);
                  var4 = var152.getMeasuredHeight();
                  var142 = this.a1.getMeasuredHeight();
                  this.p = var142;
               } catch (Exception var140) {
                  var10000 = var140;
                  boolean var184 = false;
                  break label747;
               }

               boolean var144;
               if (var4 > var142) {
                  try {
                     Map var153 = this.J0.get(var5);
                     var144 = ((String)var153.get("text")).length();
                     int var6 = var148.length();
                     var1 = (double)(((String)var153.get("text")).indexOf(var148) + var6) / (double)var144;
                  } catch (Exception var139) {
                     var10000 = var139;
                     boolean var185 = false;
                     break label747;
                  }

                  var144 = 1;
               } else {
                  var144 = 0;
               }

               label709: {
                  label739: {
                     try {
                        if (this.h != var5 && this.y0) {
                           break label739;
                        }
                     } catch (Exception var138) {
                        var10000 = var138;
                        boolean var186 = false;
                        break label747;
                     }

                     try {
                        if (!this.y0) {
                           break label709;
                        }
                     } catch (Exception var137) {
                        var10000 = var137;
                        boolean var187 = false;
                        break label747;
                     }

                     if (var144) {
                        try {
                           this.N1(var5, var1, var4);
                           break label709;
                        } catch (Exception var134) {
                           var10000 = var134;
                           boolean var188 = false;
                           break label747;
                        }
                     } else {
                        try {
                           this.a1.smoothScrollToPosition(var5);
                           break label709;
                        } catch (Exception var133) {
                           var10000 = var133;
                           boolean var189 = false;
                           break label747;
                        }
                     }
                  }

                  if (var144) {
                     try {
                        this.o = 0;
                        this.N1(var5, var1, var4);
                     } catch (Exception var136) {
                        var10000 = var136;
                        boolean var190 = false;
                        break label747;
                     }
                  } else {
                     try {
                        this.a1.smoothScrollToPosition(var5);
                     } catch (Exception var135) {
                        var10000 = var135;
                        boolean var191 = false;
                        break label747;
                     }
                  }
               }

               try {
                  this.y0 = false;
                  if (this.e == 0) {
                     this.e = 1;
                     this.h = var5;
                  }
               } catch (Exception var132) {
                  var10000 = var132;
                  boolean var192 = false;
                  break label747;
               }

               try {
                  var164 = this.getAssets();
                  var154 = FormatBookUtil.c(this.b, this.p0);
               } catch (Exception var131) {
                  var10000 = var131;
                  boolean var193 = false;
                  break label747;
               }

               if (var154 == null) {
                  try {
                     var159 = var164.openFd("wav/a1.wav");
                  } catch (Exception var124) {
                     var10000 = var124;
                     boolean var201 = false;
                     break label747;
                  }

                  label742: {
                     label660: {
                        try {
                           try {
                              StringBuilder var170 = new StringBuilder();
                              var170.append("file name = ");
                              var170.append(this.b);
                              L.dl("onCompletion", var170.toString());
                              MediaPlayer var171 = new MediaPlayer();
                              this.d1 = var171;
                              var171.setDataSource(var159.getFileDescriptor(), var159.getStartOffset(), var159.getLength());
                              this.d1.prepare();
                              break label742;
                           } catch (IOException var126) {
                              var168 = var126;
                           }
                        } catch (Throwable var127) {
                           var10000 = var127;
                           boolean var202 = false;
                           break label660;
                        }

                        label655:
                        try {
                           String var178 = this.getClass().getSimpleName();
                           StringBuilder var11 = new StringBuilder();
                           var11.append("mediaPlayer");
                           var11.append(var168.getMessage());
                           L.il(var178, var11.toString());
                           EnCrashUtils var179 = EnCrashUtils.a;
                           var11 = new StringBuilder();
                           var11.append("mediaPlayer");
                           var11.append(var168.getMessage());
                           String var181 = var11.toString();
                           AppMediaPlayerCrash var169 = new AppMediaPlayerCrash();
                           var179.c("UNK003", var181, var169);
                           this.showToast(String.format(MyUtils.getString(string.tip_kefu_error_info3), "010-52527739"));
                           this.showPassDialog();
                           break label742;
                        } catch (Throwable var125) {
                           var10000 = var125;
                           boolean var203 = false;
                           break label655;
                        }
                     }

                     Throwable var150 = var10000;

                     try {
                        var159.close();
                        throw var150;
                     } catch (Exception var117) {
                        var10000 = var117;
                        boolean var204 = false;
                        break label747;
                     }
                  }

                  try {
                     var159.close();
                  } catch (Exception var123) {
                     var10000 = var123;
                     boolean var205 = false;
                     break label747;
                  }
               } else {
                  try {
                     File var165 = new File(var154);
                     this.N0 = var165;
                  } catch (Exception var122) {
                     var10000 = var122;
                     boolean var194 = false;
                     break label747;
                  }

                  label675: {
                     label743: {
                        label744: {
                           try {
                              try {
                                 FileInputStream var157 = new FileInputStream(this.N0);
                                 this.O0 = var157;
                                 MediaPlayer var158 = new MediaPlayer();
                                 this.d1 = var158;
                                 var158.setDataSource(this.O0.getFD());
                                 this.d1.prepare();
                                 break label743;
                              } catch (IOException var129) {
                                 var155 = var129;
                              }
                           } catch (Throwable var130) {
                              var10000 = var130;
                              boolean var195 = false;
                              break label744;
                           }

                           try {
                              String var166 = this.getClass().getSimpleName();
                              StringBuilder var10 = new StringBuilder();
                              var10.append("mediaPlayer");
                              var10.append(var155.getMessage());
                              L.il(var166, var10.toString());
                              EnCrashUtils var167 = EnCrashUtils.a;
                              var10 = new StringBuilder();
                              var10.append("mediaPlayer");
                              var10.append(var155.getMessage());
                              String var156 = var10.toString();
                              AppMediaPlayerCrash var177 = new AppMediaPlayerCrash();
                              var167.c("UNK003", var156, var177);
                              this.showToast(String.format(MyUtils.getString(string.tip_kefu_error_info3), "010-52527739"));
                              this.showPassDialog();
                           } catch (Throwable var128) {
                              var10000 = var128;
                              boolean var196 = false;
                              break label744;
                           }

                           try {
                              this.O0.close();
                              break label675;
                           } catch (Exception var120) {
                              var10000 = var120;
                              boolean var198 = false;
                              break label747;
                           }
                        }

                        Throwable var149 = var10000;

                        try {
                           this.O0.close();
                           this.O0 = null;
                           throw var149;
                        } catch (Exception var116) {
                           var10000 = var116;
                           boolean var197 = false;
                           break label747;
                        }
                     }

                     try {
                        this.O0.close();
                     } catch (Exception var121) {
                        var10000 = var121;
                        boolean var199 = false;
                        break label747;
                     }
                  }

                  try {
                     this.O0 = null;
                  } catch (Exception var119) {
                     var10000 = var119;
                     boolean var200 = false;
                     break label747;
                  }
               }

               try {
                  this.C1 = true;
                  if (this.A0) {
                     MediaPlayer var161 = this.d1;
                     OnPreparedListener var173 = new OnPreparedListener(this) {
                        final PowerRepeatTestActivity a;

                        public void onPrepared(MediaPlayer var1) {
                        }
                     };
                     var161.setOnPreparedListener(var173);
                     MediaPlayer var174 = this.d1;
                     OnCompletionListener var162 = new OnCompletionListener(this, var148) {
                        final String a;
                        final PowerRepeatTestActivity b;

                        public void onCompletion(MediaPlayer var1) {
                        }
                     };
                     var174.setOnCompletionListener(var162);
                     MediaPlayer var163 = this.d1;
                     OnErrorListener var175 = new OnErrorListener(this, var148) {
                        final String a;
                        final PowerRepeatTestActivity b;

                        public boolean onError(MediaPlayer var1, int var2, int var3) {
                           return false;
                        }
                     };
                     var163.setOnErrorListener(var175);
                  }
                  break label723;
               } catch (Exception var118) {
                  var10000 = var118;
                  boolean var206 = false;
               }
            }

            Exception var151 = var10000;
            EnCrashUtils var172 = EnCrashUtils.a;
            StringBuilder var160 = new StringBuilder();
            var160.append("mediaPlayer");
            var160.append(var151.getMessage());
            var172.c("UNK003", var160.toString(), new AppMediaPlayerCrash());
            L.dl("MainStudyActivity", "Play里面暂停");
            var151.printStackTrace();
         }

         if (this.r == 0) {
            if (this.k1 == null) {
               this.k1 = new Handler();
            }

            this.k1.postDelayed(new Runnable(this) {
               final PowerRepeatTestActivity a;

               @Override
               public void run() {
               }
            }, 500L);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void playNotification(String var1) {
      Exception var10000;
      label119: {
         try {
            var26 = this.getAssets().openFd(var1);
         } catch (Exception var25) {
            var10000 = var25;
            boolean var10001 = false;
            break label119;
         }

         label120: {
            label111: {
               IOException var3;
               try {
                  try {
                     StringBuilder var33 = new StringBuilder();
                     var33.append("file name = ");
                     var33.append(this.b);
                     L.dl("onCompletion", var33.toString());
                     MediaPlayer var34 = new MediaPlayer();
                     this.d1 = var34;
                     var34.setDataSource(var26.getFileDescriptor(), var26.getStartOffset(), var26.getLength());
                     this.d1.prepare();
                     break label120;
                  } catch (IOException var23) {
                     var3 = var23;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var44 = false;
                  break label111;
               }

               label106:
               try {
                  String var31 = this.getClass().getSimpleName();
                  StringBuilder var4 = new StringBuilder();
                  var4.append("mediaPlayer");
                  var4.append(var3.getMessage());
                  L.il(var31, var4.toString());
                  EnCrashUtils var32 = EnCrashUtils.a;
                  var4 = new StringBuilder();
                  var4.append("mediaPlayer");
                  var4.append(var3.getMessage());
                  String var39 = var4.toString();
                  AppMediaPlayerCrash var42 = new AppMediaPlayerCrash();
                  var32.c("UNK003", var39, var42);
                  L.dl("MainStudyActivity", "media error");
                  break label120;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var45 = false;
                  break label106;
               }
            }

            Throwable var2 = var10000;

            try {
               var26.close();
               throw var2;
            } catch (Exception var19) {
               var10000 = var19;
               boolean var46 = false;
               break label119;
            }
         }

         try {
            var26.close();
         } catch (Exception var21) {
            var10000 = var21;
            boolean var47 = false;
            break label119;
         }

         try {
            MediaPlayer var36 = this.d1;
            OnPreparedListener var28 = new OnPreparedListener(this) {
               final PowerRepeatTestActivity a;

               public void onPrepared(MediaPlayer var1) {
               }
            };
            var36.setOnPreparedListener(var28);
            MediaPlayer var29 = this.d1;
            OnCompletionListener var37 = new OnCompletionListener(this) {
               final PowerRepeatTestActivity a;

               public void onCompletion(MediaPlayer var1) {
               }
            };
            var29.setOnCompletionListener(var37);
            MediaPlayer var30 = this.d1;
            OnErrorListener var38 = new OnErrorListener(this) {
               final PowerRepeatTestActivity a;

               public boolean onError(MediaPlayer var1, int var2, int var3) {
                  return false;
               }
            };
            var30.setOnErrorListener(var38);
            return;
         } catch (Exception var20) {
            var10000 = var20;
            boolean var48 = false;
         }
      }

      Exception var35 = var10000;
      EnCrashUtils var40 = EnCrashUtils.a;
      StringBuilder var27 = new StringBuilder();
      var27.append("mediaPlayer");
      var27.append(var35.getMessage());
      var40.c("UNK003", var27.toString(), new AppMediaPlayerCrash());
      L.dl("MainStudyActivity", "提示音error");
      var35.printStackTrace();
   }

   private void positionHide(String var1, int var2, int var3) {
      int var4 = this.d;
      byte var9 = -1;
      if (var2 != var4) {
         this.n = -1;
      }

      this.D = var1;
      this.d = var2;
      this.f = var3;
      StudyCenterListViewNewAdapter var11 = this.c1;
      if (var11 != null) {
         Map var23 = (Map)var11.getItem(var2);
         if (var23 != null && var23.size() > 0) {
            String var24 = (String)var23.get("text");
            if (!TextUtils.isEmpty(var24)) {
               int var5 = var24.indexOf(var1, this.n);
               var4 = var5;
               if (var5 < 0) {
                  var4 = var24.indexOf(var1);
               }

               int var6 = var1.length() + var4;
               if (this.y0 && var3 == -16777216) {
                  this.n = var6;
               }

               if (!this.G1) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("        ");
                  var12.append(var1);
                  var12.toString();
               }

               if (var3 == -16777216) {
                  var6 = var24.length();
                  var5 = 0;
               } else {
                  var5 = var4;
               }

               var4 = this.v;
               boolean var10;
               if (var4 == 3 && this.G0) {
                  var10 = false;
               } else {
                  var10 = true;
               }

               if ((var4 == 3 || var4 == 5) && var2 > 0 && !this.p1) {
                  int var8 = var2 - 1;
                  var4 = var2;

                  int var7;
                  while (true) {
                     var7 = var8;
                     if (var4 < 0) {
                        break;
                     }

                     Map var13 = (Map)this.c1.getItem(var4);
                     if (var13 != null && var13.size() > 0 && !TextUtils.isEmpty((String)var13.get("image"))) {
                        var7 = var4;
                        break;
                     }

                     var4--;
                  }

                  if (var7 - 2 > 0) {
                     var4 = var7 - 1;

                     while (true) {
                        var8 = var9;
                        if (var4 < 0) {
                           break;
                        }

                        Map var14 = (Map)this.c1.getItem(var4);
                        if (var14 != null && var14.size() > 0 && !TextUtils.isEmpty((String)var14.get("image"))) {
                           var8 = var4;
                           break;
                        }

                        var4--;
                     }

                     this.c1.o(true, var8, this.a1);
                  }

                  Map var15 = (Map)this.c1.getItem(var7);
                  if (var15 != null && var15.size() > 0 && !TextUtils.isEmpty((String)var15.get("image"))) {
                     var4 = this.v;
                     if (var4 == 3) {
                        if (!var10) {
                           this.c1.o(false, var7, this.a1);
                        } else {
                           this.c1.o(true, var7, this.a1);
                        }
                     } else if (var4 == 5) {
                        this.c1.o(false, var7, this.a1);
                     }
                  }
               }

               this.c1.n(var10, var5, var6, var2, var3, this.a1);
            }
         }
      }

      this.p1 = false;
   }

   private void procReadOver() {
      this.timerTaskUpdateCancel();
      this.D0 = true;
      TPSKVExtKt.setIsLastSenNum(TPSKV.INSTANCE, true);
      this.f2();
      this.setStartReading(false);
      this.removeReadedBook(this.B);
   }

   private void readUserAgreementFromAsset(String param1, String param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getstatic com/tpln/refactor/R$string.book_data_parsing I
      // 004: invokestatic com/readapp/basecommon/utils/MyUtils.getString (I)Ljava/lang/String;
      // 007: invokevirtual com/tope365/mvc/activity/BaseMvcActivity.showProgressDialog (Ljava/lang/String;)V
      // 00a: aload 0
      // 00b: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.I0 Ljava/util/List;
      // 00e: aconst_null
      // 00f: aload 0
      // 010: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.J0 Ljava/util/List;
      // 013: aload 0
      // 014: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.G1 Z
      // 017: aload 1
      // 018: aload 2
      // 019: invokestatic com/tope365/readapp/maincomponent/utils/FormatBookUtil.a (Ljava/util/List;Ljava/util/ArrayList;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)Ljava/util/LinkedHashMap;
      // 01c: astore 2
      // 01d: aload 0
      // 01e: aload 2
      // 01f: ldc_w "bookContentList"
      // 022: invokevirtual java/util/LinkedHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 025: checkcast java/util/List
      // 028: putfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.I0 Ljava/util/List;
      // 02b: aload 0
      // 02c: aload 2
      // 02d: ldc_w "displayContentList"
      // 030: invokevirtual java/util/LinkedHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 033: checkcast java/util/List
      // 036: putfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.J0 Ljava/util/List;
      // 039: aload 0
      // 03a: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c1 Lcom/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter;
      // 03d: ifnull 045
      // 040: aload 0
      // 041: aconst_null
      // 042: putfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c1 Lcom/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter;
      // 045: new com/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter
      // 048: astore 2
      // 049: aload 2
      // 04a: aload 0
      // 04b: aconst_null
      // 04c: aload 0
      // 04d: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.k0 Ljava/lang/String;
      // 050: aload 0
      // 051: invokespecial com/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter.<init> (Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Lcom/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter$getLongClickListener;)V
      // 054: aload 0
      // 055: aload 2
      // 056: putfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c1 Lcom/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter;
      // 059: aload 2
      // 05a: aload 0
      // 05b: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.G1 Z
      // 05e: invokevirtual com/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter.q (Z)V
      // 061: aload 0
      // 062: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c1 Lcom/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter;
      // 065: aload 0
      // 066: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.J0 Ljava/util/List;
      // 069: invokevirtual com/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter.a (Ljava/util/List;)V
      // 06c: aload 0
      // 06d: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.a1 Landroid/widget/ListView;
      // 070: aload 0
      // 071: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c1 Lcom/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter;
      // 074: invokevirtual android/widget/ListView.setAdapter (Landroid/widget/ListAdapter;)V
      // 077: aload 0
      // 078: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.v I
      // 07b: bipush 5
      // 07c: if_icmpne 08a
      // 07f: aload 0
      // 080: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c1 Lcom/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter;
      // 083: bipush 0
      // 084: invokevirtual com/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter.m (Z)V
      // 087: goto 092
      // 08a: aload 0
      // 08b: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c1 Lcom/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter;
      // 08e: bipush 1
      // 08f: invokevirtual com/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter.m (Z)V
      // 092: aload 0
      // 093: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c1 Lcom/tope365/readapp/maincomponent/controller/adapter/StudyCenterListViewNewAdapter;
      // 096: invokevirtual android/widget/BaseAdapter.notifyDataSetChanged ()V
      // 099: aload 0
      // 09a: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.a1 Landroid/widget/ListView;
      // 09d: bipush 0
      // 09e: invokevirtual android/widget/ListView.setVisibility (I)V
      // 0a1: aload 0
      // 0a2: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.W0 Landroid/widget/RelativeLayout;
      // 0a5: bipush 0
      // 0a6: invokevirtual android/widget/RelativeLayout.setVisibility (I)V
      // 0a9: aload 0
      // 0aa: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.Y0 Landroid/widget/LinearLayout;
      // 0ad: bipush 8
      // 0af: invokevirtual android/widget/LinearLayout.setVisibility (I)V
      // 0b2: aload 0
      // 0b3: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.Z0 Landroid/widget/LinearLayout;
      // 0b6: bipush 8
      // 0b8: invokevirtual android/widget/LinearLayout.setVisibility (I)V
      // 0bb: aload 0
      // 0bc: invokevirtual com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.T1 ()V
      // 0bf: aload 1
      // 0c0: invokestatic com/tpln/core/utils/FileUtilKt.deleteFileByPath (Ljava/lang/String;)V
      // 0c3: aload 0
      // 0c4: invokevirtual com/tope365/mvc/activity/BaseMvcActivity.disPross ()V
      // 0c7: aload 0
      // 0c8: invokespecial com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.S1 ()V
      // 0cb: aload 0
      // 0cc: invokevirtual com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.C1 ()V
      // 0cf: aload 0
      // 0d0: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.i1 Z
      // 0d3: ifeq 0e1
      // 0d6: aload 0
      // 0d7: aload 0
      // 0d8: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.I0 Ljava/util/List;
      // 0db: invokespecial com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.v1 (Ljava/util/List;)V
      // 0de: goto 0f0
      // 0e1: getstatic com/tpln/xsengine/TPXsEngine.Companion Lcom/tpln/xsengine/TPXsEngine$Companion;
      // 0e4: invokevirtual com/tpln/xsengine/TPXsEngine$Companion.getInstance ()Lcom/tpln/xsengine/TPXsEngine;
      // 0e7: bipush 2
      // 0e8: aload 0
      // 0e9: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.q1 Ljava/lang/String;
      // 0ec: invokevirtual com/tpln/xsengine/TPXsEngine.updateWavPath (ILjava/lang/String;)Lcom/tpln/xsengine/TPXsEngine;
      // 0ef: pop
      // 0f0: bipush 1
      // 0f1: putstatic com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.j2 Z
      // 0f4: goto 18b
      // 0f7: astore 1
      // 0f8: goto 18c
      // 0fb: astore 2
      // 0fc: getstatic com/crash/EnCrashUtils.a Lcom/crash/EnCrashUtils;
      // 0ff: astore 1
      // 100: new java/lang/StringBuilder
      // 103: astore 4
      // 105: aload 4
      // 107: invokespecial java/lang/StringBuilder.<init> ()V
      // 10a: aload 4
      // 10c: ldc_w "read="
      // 10f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 112: pop
      // 113: aload 4
      // 115: aload 2
      // 116: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 119: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11c: pop
      // 11d: aload 4
      // 11f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 122: astore 4
      // 124: new com/crash/EnBaseCrash$AppBookCrash
      // 127: astore 5
      // 129: aload 5
      // 12b: invokespecial com/crash/EnBaseCrash$AppBookCrash.<init> ()V
      // 12e: aload 1
      // 12f: ldc_w "DTE003"
      // 132: aload 4
      // 134: aload 5
      // 136: invokevirtual com/crash/EnCrashUtils.c (Ljava/lang/String;Ljava/lang/String;Lcom/crash/EnBaseCrash;)V
      // 139: aload 2
      // 13a: invokevirtual java/lang/Exception.printStackTrace ()V
      // 13d: aload 0
      // 13e: invokevirtual com/tope365/mvc/activity/BaseMvcActivity.disPross ()V
      // 141: aload 0
      // 142: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c I
      // 145: bipush 3
      // 146: if_icmpge 160
      // 149: aload 0
      // 14a: aload 3
      // 14b: invokespecial com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.removeReadedBook (Ljava/lang/String;)I
      // 14e: pop
      // 14f: aload 0
      // 150: invokespecial com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.B1 ()V
      // 153: aload 0
      // 154: aload 0
      // 155: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c I
      // 158: bipush 1
      // 159: iadd
      // 15a: putfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c I
      // 15d: goto 186
      // 160: aload 0
      // 161: bipush 0
      // 162: putfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.c I
      // 165: aload 0
      // 166: aload 2
      // 167: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 16a: invokevirtual com/tope365/mvc/activity/BaseMvcActivity.showToast (Ljava/lang/String;)V
      // 16d: aload 0
      // 16e: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.W0 Landroid/widget/RelativeLayout;
      // 171: bipush 4
      // 172: invokevirtual android/widget/RelativeLayout.setVisibility (I)V
      // 175: aload 0
      // 176: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.a1 Landroid/widget/ListView;
      // 179: bipush 8
      // 17b: invokevirtual android/widget/ListView.setVisibility (I)V
      // 17e: aload 0
      // 17f: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.Y0 Landroid/widget/LinearLayout;
      // 182: bipush 0
      // 183: invokevirtual android/widget/LinearLayout.setVisibility (I)V
      // 186: aload 0
      // 187: aconst_null
      // 188: putfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.p0 Ljava/lang/String;
      // 18b: return
      // 18c: aload 1
      // 18d: athrow
   }

   private int removeReadedBook(String var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         StringBuilder var3 = new StringBuilder();
         var3.append(AppConstant.GLocalReadDataPath);
         var3.append(AppConstant.GSEP);
         var3.append(this.i);
         var3.append("-");
         var3.append(var1);
         var3.append("-");
         var3.append(var2);
         File var5 = new File(var3.toString());
         if (var5.exists() && !this.i.equals("0")) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var5.getAbsolutePath());
            var4.append(AppUtils.getSystemTime());
            File var6 = new File(var4.toString());
            var5.renameTo(var6);
            if (var6.exists()) {
               BaseFileUtils.deleteDir(var6);
            }
         }
      }

      return -1;
   }

   private int removeReadedBookZIP(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/lang/StringBuilder
      // 003: astore 3
      // 004: aload 3
      // 005: invokespecial java/lang/StringBuilder.<init> ()V
      // 008: aload 3
      // 009: getstatic com/readapp/basecommon/AppConstant.GLocalReadDataDownLoadPath Ljava/lang/String;
      // 00c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 00f: pop
      // 010: aload 3
      // 011: getstatic com/readapp/basecommon/AppConstant.GSEP Ljava/lang/String;
      // 014: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 017: pop
      // 018: aload 3
      // 019: aload 0
      // 01a: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.i Ljava/lang/String;
      // 01d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 020: pop
      // 021: aload 3
      // 022: ldc_w "-"
      // 025: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 028: pop
      // 029: aload 3
      // 02a: aload 1
      // 02b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02e: pop
      // 02f: aload 3
      // 030: ldc_w ".zip"
      // 033: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 036: pop
      // 037: aload 3
      // 038: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 03b: astore 4
      // 03d: new java/io/File
      // 040: astore 3
      // 041: aload 3
      // 042: aload 4
      // 044: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 047: aload 3
      // 048: invokevirtual java/io/File.exists ()Z
      // 04b: istore 2
      // 04c: iload 2
      // 04d: ifeq 09d
      // 050: aload 0
      // 051: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.i Ljava/lang/String;
      // 054: ldc "0"
      // 056: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 059: ifne 09d
      // 05c: new java/io/File
      // 05f: astore 4
      // 061: new java/lang/StringBuilder
      // 064: astore 5
      // 066: aload 5
      // 068: invokespecial java/lang/StringBuilder.<init> ()V
      // 06b: aload 5
      // 06d: aload 3
      // 06e: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 071: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 074: pop
      // 075: aload 5
      // 077: invokestatic com/readapp/basecommon/commonutils/AppUtils.getSystemTime ()J
      // 07a: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 07d: pop
      // 07e: aload 4
      // 080: aload 5
      // 082: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 085: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 088: aload 3
      // 089: aload 4
      // 08b: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 08e: pop
      // 08f: aload 4
      // 091: invokevirtual java/io/File.exists ()Z
      // 094: ifeq 09d
      // 097: aload 4
      // 099: invokestatic com/readapp/basecommon/commonutils/File/BaseFileUtils.deleteDir (Ljava/io/File;)Z
      // 09c: pop
      // 09d: new java/lang/StringBuilder
      // 0a0: astore 3
      // 0a1: aload 3
      // 0a2: invokespecial java/lang/StringBuilder.<init> ()V
      // 0a5: aload 3
      // 0a6: getstatic com/readapp/basecommon/AppConstant.GLocalReadDataDownLoadPath Ljava/lang/String;
      // 0a9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ac: pop
      // 0ad: aload 3
      // 0ae: getstatic com/readapp/basecommon/AppConstant.GSEP Ljava/lang/String;
      // 0b1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b4: pop
      // 0b5: aload 3
      // 0b6: aload 0
      // 0b7: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.i Ljava/lang/String;
      // 0ba: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bd: pop
      // 0be: aload 3
      // 0bf: ldc_w "-"
      // 0c2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c5: pop
      // 0c6: aload 3
      // 0c7: aload 1
      // 0c8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0cb: pop
      // 0cc: aload 3
      // 0cd: ldc_w ".zip.temp"
      // 0d0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d3: pop
      // 0d4: aload 3
      // 0d5: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0d8: astore 3
      // 0d9: new java/io/File
      // 0dc: astore 1
      // 0dd: aload 1
      // 0de: aload 3
      // 0df: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 0e2: aload 1
      // 0e3: invokevirtual java/io/File.exists ()Z
      // 0e6: ifeq 131
      // 0e9: aload 0
      // 0ea: getfield com/tope365/readapp/skilllevel/cn/PowerRepeatTestActivity.i Ljava/lang/String;
      // 0ed: ldc "0"
      // 0ef: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0f2: ifne 131
      // 0f5: new java/io/File
      // 0f8: astore 3
      // 0f9: new java/lang/StringBuilder
      // 0fc: astore 4
      // 0fe: aload 4
      // 100: invokespecial java/lang/StringBuilder.<init> ()V
      // 103: aload 4
      // 105: aload 1
      // 106: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 109: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10c: pop
      // 10d: aload 4
      // 10f: invokestatic com/readapp/basecommon/commonutils/AppUtils.getSystemTime ()J
      // 112: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 115: pop
      // 116: aload 3
      // 117: aload 4
      // 119: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 11c: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 11f: aload 1
      // 120: aload 3
      // 121: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 124: pop
      // 125: aload 3
      // 126: invokevirtual java/io/File.exists ()Z
      // 129: ifeq 131
      // 12c: aload 3
      // 12d: invokestatic com/readapp/basecommon/commonutils/File/BaseFileUtils.deleteDir (Ljava/io/File;)Z
      // 130: pop
      // 131: bipush -1
      // 132: ireturn
      // 133: astore 3
      // 134: getstatic com/crash/EnCrashUtils.a Lcom/crash/EnCrashUtils;
      // 137: astore 1
      // 138: new java/lang/StringBuilder
      // 13b: astore 4
      // 13d: aload 4
      // 13f: invokespecial java/lang/StringBuilder.<init> ()V
      // 142: aload 4
      // 144: ldc_w "zip error :"
      // 147: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 14a: pop
      // 14b: aload 4
      // 14d: aload 3
      // 14e: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 151: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 154: pop
      // 155: aload 4
      // 157: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 15a: astore 4
      // 15c: new com/crash/EnBaseCrash$AppFileCrash
      // 15f: astore 3
      // 160: aload 3
      // 161: invokespecial com/crash/EnBaseCrash$AppFileCrash.<init> ()V
      // 164: aload 1
      // 165: ldc_w "CLI003"
      // 168: aload 4
      // 16a: aload 3
      // 16b: invokevirtual com/crash/EnCrashUtils.c (Ljava/lang/String;Ljava/lang/String;Lcom/crash/EnBaseCrash;)V
      // 16e: bipush -1
      // 16f: ireturn
      // 170: astore 1
      // 171: goto 16e
   }

   private void setFavoriteStatus() {
      HashMap var1 = new HashMap();
      var1.put("bookId", this.i);
      this.toNetWorkNew(NetUrl.SETFAVORITE_URL, new Gson().toJson(var1), BaseResponse.class, null);
      LDBus.INSTANCE.sendSpecial("action.home_favorite_is_can_click", Boolean.FALSE);
   }

   private void showExitDialog() {
      this.setStartReading(false);
      this.stopXsEngineOutResult();
      if (this.t1 == null) {
         PowerValueDialog var1 = new PowerValueDialog();
         this.t1 = var1;
         if (this.x1) {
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

         this.t1.f(MyUtils.getString(string.exit_reminder_title));
      }

      this.t1.e(new onClickListener(this) {
         final PowerRepeatTestActivity a;

         public void accpet() {
         }

         public void cancel() {
         }
      });
      this.t1.g();
   }

   private void showPassDialog() {
      this.u0 = 0L;
      this.setStartReading(false);
      this.stopXsEngineOutResult();
      this.t = 0;
      this.o1 = new BaseDialog()
         .create(this)
         .setIsCancelable(false)
         .setIsCanceledOnTouchOutside(false)
         .setTitle(this.getResources().getString(string.spoken_skip_point))
         .setContent(this.getResources().getString(string.spoken_skip_point_content))
         .setAccept(this.getResources().getString(string.spoken_try_again), new onDialogAccpetClickListener(this) {
            final PowerRepeatTestActivity a;

            public void accept(Object var1, DialogInterface var2) {
            }
         })
         .setCancel(this.getResources().getString(string.spoken_skip), new onDialogCancelClickListener(this) {
            final PowerRepeatTestActivity a;

            public void cancel(Object var1, DialogInterface var2) {
            }
         })
         .show();
   }

   private void showReportDialog() {
      Bundle var3 = new Bundle();
      var3.putString("kind", "1");
      var3.putString("type", "2");
      StringBuilder var4 = new StringBuilder();
      var4.append(this.i);
      var4.append("");
      var3.putString("objectID", var4.toString());
      var4 = new StringBuilder();
      var4.append(this.w);
      var4.append("");
      var3.putString("sentenceIndex", var4.toString());
      int var1 = this.b;
      int var2 = this.w;
      if (var1 > var2) {
         var1 = -1;
      } else if (var1 < var2) {
         var1 = -2;
      } else {
         var1 = this.m1;
      }

      var4 = new StringBuilder();
      var4.append("");
      var4.append(var1);
      var3.putString("status", var4.toString());
      var3.putString("sentenceContent", this.l1.trim());
      this.toActivity("/error/activity", var3, false);
   }

   private void startXS(String var1) {
      if (TPSKVExtKt.getIsPlayNotifycation(TPSKV.INSTANCE)) {
         this.playNotification("wav/start.mp3");
      }

      this.setStartWL();
      String var2 = var1.replaceAll("'", "‘");
      this.e2 = AppUtils.getSystemTime();
      this.j(var1);
      this.R0.setImageResource(drawable.book_icon_delay_btn);
      this.R0.setVisibility(0);
      this.G0 = true;
      this.positionHide(this.D, this.d, this.f);
      TPXsEngine.Companion.getInstance().start(var2, this.A0, this.i, this.b, this.f2);
   }

   private void stopXsEngineOutResult() {
      TPXsEngine.Companion.getInstance().stopNeedResult();
      this.G0 = false;
   }

   private void timerTaskUpdateCancel() {
      Timer var1 = this.Q1;
      if (var1 != null) {
         var1.cancel();
         this.Q1 = null;
      }
   }

   private void u1(PowerValueResultModel var1) {
      long var3 = var1.getIsComplete();
      boolean var2 = true;
      if (var3 == 1L) {
         if (!this.x1) {
            PowerValueResultDialog var5 = new PowerValueResultDialog();
            if (var1.getIsSuccess() != 1L) {
               var2 = false;
            }

            var5.a(this, var2, var1.getMessage(), var1.getGoldNum());
            var5.d();
            var5.c(new com.tope365.readapp.skilllevel.cn.PowerValueResultDialog.onClickListener(this) {
               final PowerRepeatTestActivity a;

               public void accpet(boolean var1, int var2) {
               }
            });
         } else if (InternationalConfig.getStatus("skill")) {
            this.Z1();
         }
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append(var1.getPaperId());
         var7.append("");
         String var6 = var7.toString();
         Bundle var8 = new Bundle();
         var8.putBoolean("isReview", this.x1);
         var8.putString("bookID", var6);
         var8.putInt("skillID", this.w1);
         var8.putInt("mode", this.F1);
         var8.putString("studentTaskID", this.v1);
         this.toActivity("/maincomponent/powervalueexamtest", var8, true);
      }
   }

   private void updateProgressDialog(int var1) {
      try {
         if (super.baseLoadingDialog.isShowing()) {
            BaseLoadingDialog var7 = super.baseLoadingDialog;
            StringBuilder var6 = new StringBuilder();
            var6.append(MyUtils.getString(string.book_downloading_dian));
            var6.append(var1);
            var6.append("%");
            var7.updateText(var6.toString());
         }
      } catch (Exception var5) {
         var5.printStackTrace();
         EnCrashUtils var2 = EnCrashUtils.a;
         StringBuilder var3 = new StringBuilder();
         var3.append("书籍进度更新error");
         var3.append(var5.getMessage());
         var2.c("VIW001", var3.toString(), new AppBookCrash());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void v1(List<HashMap<String, String>> var1) {
      Exception var10000;
      label90: {
         ArrayList var6;
         try {
            var6 = new ArrayList();
         } catch (Exception var18) {
            var10000 = var18;
            boolean var10001 = false;
            break label90;
         }

         String var5 = "";

         Iterator var7;
         try {
            var7 = var1.iterator();
         } catch (Exception var17) {
            var10000 = var17;
            boolean var26 = false;
            break label90;
         }

         int var3 = 1;
         int var2 = 1;
         String var19 = var5;

         label78:
         while (true) {
            while (true) {
               HashMap var9;
               try {
                  if (!var7.hasNext()) {
                     break label78;
                  }

                  var9 = (HashMap)var7.next();
                  if (var9.get("image") != null && ((String)var9.get("image")).equals("1")) {
                     StringBuilder var20 = new StringBuilder();
                     var20.append(this.p0);
                     var20.append("img");
                     var20.append(AppConstant.GSEP);
                     var20.append(var3);
                     var20.append(".jpg");
                     var19 = var20.toString();
                     break;
                  }
               } catch (Exception var16) {
                  var10000 = var16;
                  boolean var27 = false;
                  break label90;
               }

               ReadStatusModel var8;
               try {
                  var23 = new PicGameModel();
                  var23.setPicpath(var19);
                  var8 = this.b1;
               } catch (Exception var14) {
                  var10000 = var14;
                  boolean var28 = false;
                  break label90;
               }

               if (var8 != null) {
                  try {
                     var23.setBookLevel(var8.getBookLevel());
                  } catch (Exception var13) {
                     var10000 = var13;
                     boolean var29 = false;
                     break label90;
                  }
               } else {
                  try {
                     var23.setBookLevel(1);
                  } catch (Exception var12) {
                     var10000 = var12;
                     boolean var30 = false;
                     break label90;
                  }
               }

               byte var4;
               label65: {
                  label64: {
                     try {
                        if (j2) {
                           break label64;
                        }
                     } catch (Exception var15) {
                        var10000 = var15;
                        boolean var31 = false;
                        break label90;
                     }

                     var4 = 0;
                     break label65;
                  }

                  var4 = 1;
               }

               try {
                  var23.setIsFirst(var4);
                  var23.setSentence(((String)var9.get("text")).trim());
                  StringBuilder var25 = new StringBuilder();
                  var25.append(this.p0);
                  var25.append("wav");
                  var25.append(AppConstant.GSEP);
                  var25.append(var2);
                  var25.append(".mp3");
                  var23.setMp3Path(var25.toString());
                  var6.add(var23);
               } catch (Exception var11) {
                  var10000 = var11;
                  boolean var32 = false;
                  break label90;
               }

               var2++;
            }

            var3++;
         }

         try {
            this.n1 = JsonUtil.INSTANCE.toJson(var6);
            String var22 = this.getClass().getSimpleName();
            StringBuilder var24 = new StringBuilder();
            var24.append("picgameJson = ");
            var24.append(this.n1);
            L.el(var22, var24.toString());
            return;
         } catch (Exception var10) {
            var10000 = var10;
            boolean var33 = false;
         }
      }

      Exception var21 = var10000;
      var21.printStackTrace();
   }

   private void w1(int var1) {
      UpdateLevelDialog var2 = new UpdateLevelDialog();
      this.g1 = var2;
      var2.createDialog(this);
      this.g1.setContent(Integer.parseInt(TPSKV.INSTANCE.getTopLevel()));
      this.g1.setOnDismissListener(new OnDismissListener(this) {
         final PowerRepeatTestActivity a;

         public void onDismiss() {
         }
      });
      this.g1.setFlag(var1);
      this.g1.show();
   }

   private void x1(String var1, String var2, String var3, int var4, String var5) {
      this.showProgressDialog(MyUtils.getString(string.book_downloading));
      FileDownLoaderUtils var6 = new FileDownLoaderUtils();
      var6.setOnDownLoadListener(new OnDownLoadListener(this, var2, var3, var4, var5) {
         final String a;
         final String b;
         final int c;
         final String d;
         final PowerRepeatTestActivity e;

         public void completed() {
         }

         public void error(Throwable var1) {
         }

         public void onPause() {
         }

         public void progress(int var1) {
         }
      });
      StringBuilder var7 = new StringBuilder();
      var7.append(AppConstant.GLocalReadDataDownLoadPath);
      var7.append(var2);
      var7.append("-");
      var7.append(var3);
      var7.append(".zip");
      var6.ienglishDownLoad(var1, var7.toString());
   }

   private void y1(String var1) {
      this.E0 = false;
      this.i1 = false;
      HashMap var3 = new HashMap();
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("");
      var3.put("bookId", var2.toString());
      var3.put("studentTaskBookId", "0");
      this.toNetWorkNew(NetUrl.GETBOOKREADSTASTUS_URL, new Gson().toJson(var3), ReadStatusResponse.class, MyUtils.getString(string.book_status));
   }

   private int z1() {
      return (Integer)TPS.INSTANCE.get(TpsSpokenCache.INSTANCE.getCurrentSpokenLevelKey(), 0);
   }

   public void C1() {
      HashMap var1 = new HashMap();
      StringBuilder var2 = new StringBuilder();
      var2.append(this.i);
      var2.append("");
      var1.put("bookId", var2.toString());
      this.toNetWorkNew(NetUrl.GETSENTENCELABEL, new Gson().toJson(var1), LabelListResponse.class, null);
   }

   public TranslateModel D1(Bundle var1, int var2) {
      if (var1 != null) {
         String var5 = var1.getString("content");
         int var3 = var1.getInt("start");
         String var6 = var1.getString("text");
         String var7 = var1.getString("sentencesIndex");
         TranslateModel var4 = new TranslateModel();
         var4.setStrWord(var5);
         var4.setStart(var3);
         var4.setText(var6);
         var4.setSentencesIndex(var7);
         var4.setWordIndex(var1.getInt("wordIndex"));
         var3 = this.getSentenceNum(var5, var3, var6, var7);
         this.l1 = "";
         StringBuilder var8 = new StringBuilder();
         var8.append(this.l1);
         var8.append(this.y);
         this.l1 = var8.toString();
         this.w = var3;
         var4.setSentenceNum(var3);
         var4.setProcWordText(CommonUtils.procWord(var6));
         if (var2 == 1) {
            StringBuilder var9 = new StringBuilder();
            var9.append(TPSKVExtKt.getUserId(TPSKV.INSTANCE));
            var9.append(CommonUtils.procWord(var5).trim());
            var9.append(this.W1);
            this.J1 = var9.toString();
         } else {
            StringBuilder var10 = new StringBuilder();
            var10.append(TPSKVExtKt.getUserId(TPSKV.INSTANCE));
            var10.append(this.y.trim());
            var10.append(this.W1);
            this.J1 = var10.toString();
         }

         var4.setMd5base(this.J1);
         var4.setMd5(MD5Utils.MD5(this.J1.toLowerCase()).toLowerCase());
         return var4;
      } else {
         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void Q1() {
      this.setStartReading(false);
      this.stopXsEngineOutResult();
      this.f2();
      this.timerTaskUpdateCancel();
      this.W0.setVisibility(4);
      this.a1.setVisibility(8);

      label57: {
         IOException var10000;
         label61: {
            FileInputStream var1;
            try {
               var1 = this.O0;
            } catch (IOException var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label61;
            }

            if (var1 == null) {
               break label57;
            }

            try {
               var1.close();
               this.O0 = null;
               break label57;
            } catch (IOException var6) {
               var10000 = var6;
               boolean var11 = false;
            }
         }

         IOException var8 = var10000;
         var8.printStackTrace();
      }

      label62: {
         UpdateLevelDialog var9;
         try {
            var9 = this.g1;
         } catch (Exception var5) {
            boolean var12 = false;
            break label62;
         }

         if (var9 != null) {
            try {
               var9.dismiss();
            } catch (Exception var4) {
               boolean var13 = false;
               break label62;
            }
         }

         try {
            var10 = this.e1;
         } catch (Exception var3) {
            boolean var14 = false;
            break label62;
         }

         if (var10 == null) {
            return;
         }

         try {
            var10.dismiss();
            return;
         } catch (Exception var2) {
            boolean var15 = false;
         }
      }

      EnCrashUtils.a.c("VIW001", "dialog dismiss error", new AppBookCrash());
   }

   public void T1() {
      this.U0.setVisibility(0);
      this.V0.setVisibility(8);
      StudyCenterListViewNewAdapter var2 = this.c1;
      if (var2 != null) {
         var2.p(true);
         if (!this.x.equals("1000")) {
            int var1 = this.v;
            if (var1 == 5 || var1 == 3) {
               var2 = this.c1;
               var2.s = -1;
               var2.r = true;
               var2.notifyDataSetChanged();
            }
         }
      }
   }

   public void U1(String var1) {
      j2 = true;
      k2 = var1;
      this.b = 1;
   }

   public void V1() {
      this.U0.setVisibility(8);
      this.V0.setVisibility(0);
      StudyCenterListViewNewAdapter var4 = this.c1;
      if (var4 != null && this.v == 5) {
         var4.p(false);
         this.c1.r = false;
         int var1 = this.d;
         int var3 = var1 - 1;

         int var2;
         while (true) {
            var2 = var3;
            if (var1 < 0) {
               break;
            }

            Map var5 = (Map)this.c1.getItem(var1);
            if (var5 != null && var5.size() > 0 && !TextUtils.isEmpty((String)var5.get("image"))) {
               var2 = var1;
               break;
            }

            var1--;
         }

         var4 = this.c1;
         var4.s = var2;
         var4.notifyDataSetChanged();
      }
   }

   public void a2() {
      DictContentDialog var1 = new DictContentDialog();
      this.f1 = var1;
      var1.createDict(this);
      this.f1.setOnStatusChangeListener(new onStatusChangeListener(this) {
         final PowerRepeatTestActivity a;

         public void cancel() {
         }

         public void report() {
         }

         public void server(int var1) {
         }
      });
      this.f1.show();
      if (GlobalStaticVariables.isFrench) {
         this.f1.hideTab();
      }
   }

   public void allSentence(String var1, TextView var2, String var3, SpannableStringBuilder var4) {
      if (!TextUtils.isEmpty(var1)) {
         this.x = var1;
      }

      this.K1 = var2;
      this.L1 = var3;
      this.c2();
      this.M1 = var4;
   }

   public void b2(int var1) {
      if (this.X1 != null) {
         PostParams var2 = new PostParams();
         if (GlobalStaticVariables.isFrench) {
            var2.addParams("sen", this.y.trim());
         } else {
            var2.addParams("studentId", TPSKVExtKt.getUserId(TPSKV.INSTANCE));
            var2.addParams("key", this.T1);
            var2.addParams("type", this.U1);
            var2.addParams("doctype", this.V1);
            StringBuilder var3 = new StringBuilder();
            var3.append(this.i);
            var3.append("");
            var2.addParams("bookId", var3.toString());
            var3 = new StringBuilder();
            var3.append(this.X1.getSentenceNum());
            var3.append("");
            var2.addParams("sentenceIndex", var3.toString());
            var3 = new StringBuilder();
            var3.append(this.q);
            var3.append("");
            var2.addParams("wordFrequency", var3.toString());
            var2.addParams("isSen", "1");
            var2.addParams("senContent", this.y.trim());
            var2.addParams("md5", this.X1.getMd5());
            var3 = new StringBuilder();
            var3.append(var1);
            var3.append("");
            var2.addParams("transType", var3.toString());
         }

         this.toNetWorkNew(NetUrl.YOUDAODICT_URL, new Gson().toJson(var2), senTranResponse.class, null);
      }
   }

   public void c2() {
      this.setStartReading(false);
      this.stopXsEngineOutResult();
      this.n = -1;
   }

   public void d2() {
      DictContentDialog var1 = new DictContentDialog();
      this.f1 = var1;
      var1.createDict(this);
      this.f1.setOnStatusChangeListener(new onStatusChangeListener(this) {
         final PowerRepeatTestActivity a;

         public void cancel() {
         }

         public void report() {
         }

         public void server(int var1) {
         }
      });
      this.f1.show();
      if (GlobalStaticVariables.isFrench) {
         this.f1.hideTab();
      }
   }

   public void e2(int var1) {
      if (this.X1 != null && this.Z1 != null) {
         PostParams var2 = new PostParams();
         if (GlobalStaticVariables.isFrench) {
            var2.addParams("sen", this.Z1.trim());
         } else {
            var2.addParams("studentId", TPSKVExtKt.getUserId(TPSKV.INSTANCE));
            var2.addParams("key", this.T1);
            var2.addParams("type", this.U1);
            var2.addParams("doctype", this.V1);
            StringBuilder var3 = new StringBuilder();
            var3.append(this.i);
            var3.append("");
            var2.addParams("bookId", var3.toString());
            var3 = new StringBuilder();
            var3.append(this.X1.getSentenceNum());
            var3.append("");
            var2.addParams("sentenceIndex", var3.toString());
            var3 = new StringBuilder();
            var3.append(this.q);
            var3.append("");
            var2.addParams("wordFrequency", var3.toString());
            var2.addParams("isSen", "1");
            var2.addParams("senContent", this.Z1.trim());
            var2.addParams("md5", this.X1.getMd5());
            var3 = new StringBuilder();
            var3.append(var1);
            var3.append("");
            var2.addParams("transType", var3.toString());
         }

         this.toNetWorkNew(NetUrl.WORDSEARCH_NEW_URL, new Gson().toJson(var2), senTranResponse.class, null);
      }
   }

   public void initBefore() {
      Bundle var1 = this.getIntent().getExtras();
      if (var1 != null) {
         if (var1.getBoolean("isReview", false)) {
            this.x1 = true;
            PowerValueReviewModel var2 = (PowerValueReviewModel)JsonUtil.INSTANCE.fromJson(var1.getString("data"), PowerValueReviewModel.class);
            this.q1 = var2.getBookId();
            this.w1 = var2.getSkillId();
            this.v1 = var2.getStudentTaskId();
            var2.getMessage();
            this.F1 = var2.getReadMode();
         } else {
            this.x1 = false;
            this.q1 = var1.getString("bookID", "0");
            this.w1 = var1.getInt("skillID", 0);
            this.v1 = var1.getString("studentTaskID", "-1");
            this.F1 = var1.getInt("mode", 0);
         }

         this.U1(this.q1);
      } else {
         this.finish();
      }

      if (TPSKVExtKt.getReleaseChannel(TPSKV.INSTANCE).contains("tpschool")) {
         this.B0 = true;
      } else {
         this.B0 = false;
      }

      this.g = this.getResources().getColor(color.text_green);
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      LDBus var1 = LDBus.INSTANCE;
      var1.multiObservers(this, "action.home_set_from_book_list", new b(this));
      var1.multiObservers(this, "action.home_re_load", new com.tope365.readapp.skilllevel.cn.a(this));
      var1.multiObservers(this, "action.home_favorite_click_to_net_book", new e(this));
      var1.multiObservers(this, "action.home_reading_model_click_book", new c(this));
      if (this.F1 == 0) {
         this.r1.setText(MyUtils.getString(string.retelling_test_tip));
      } else {
         this.r1.setText(MyUtils.getString(string.reading_test_tip));
      }

      this.H1 = new TextToSpeechProxy().init(this);
      if (InternationalConfig.getStatus("closeTranslation")) {
         IntentFilter var2 = new IntentFilter();
         String var3 = this.x;
         if (var3 != null && !var3.equals("")) {
            var2.addAction("com.dict.touchWord");
         }

         this.registerReceiver(this.d2, var2);
      }

      this.W0.setVisibility(4);
      this.a1.setVisibility(8);
      this.X0.setVisibility(8);
      this.f2();
      StringBuilder var4 = new StringBuilder();
      var4.append("power_value_first_109");
      var4.append(this.F1);
      this.showDialogOne(var4.toString(), false);
   }

   public void onBackPressed() {
      this.showExitDialog();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      this.G0 = false;
      this.positionHide(this.D, this.d, this.g);
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.showExitDialog();
      } else if (var2 == id.ll_error) {
         if (NoFastClickUtils.isFastClick()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         if (!NetworkUtilsKt.isNetConnected()) {
            this.showToast(this.getResources().getString(string.net_error));
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         this.f2();
      } else if (var2 == id.iv_start) {
         this.e = 1;
         this.setStartReading(true);
      } else if (var2 == id.iv_end) {
         this.setStartReading(false);
         this.stopXsEngineOutResult();
      } else if (var2 == id.iv_more) {
         this.setStartReading(false);
         this.stopXsEngineOutResult();
         HomeMoreDataModel var3 = new HomeMoreDataModel();
         var3.setmHomeTabType(0);
         var2 = this.u;
         if (var2 == 0) {
            var3.setmReadingModel(this.v);
         } else {
            var3.setmReadingModel(var2);
         }

         var3.setmIsReadingModelCanClick(this.H0);
         if (this.m == 1) {
            var3.setmIsFavorite(true);
         } else {
            var3.setmIsFavorite(false);
         }

         var3.setTitle(this.A);
         LDBus.INSTANCE.sendSpecial("action.home_click_more", var3);
      } else if (var2 != id.rl_picgame && var2 == id.layout_add_label) {
         Bundle var6 = new Bundle();
         AddAndDeleLabelModel var4 = this.M0;
         if (var4 != null) {
            var6.putString("bookId", var4.getBookID());
            StringBuilder var7 = new StringBuilder();
            var7.append(this.M0.getSentenceIndex());
            var7.append("");
            var6.putString("sentenceIndex", var7.toString());
            var6.putString("type", "0");
         } else {
            var6.putString("bookId", this.i);
            StringBuilder var8 = new StringBuilder();
            var8.append(this.w);
            var8.append("");
            var6.putString("sentenceIndex", var8.toString());
            var6.putString("type", "0");
         }

         this.toActivity("/maincomponent/lable_edit", var6, false);
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void onDestroy() {
      super.onDestroy();
      if (InternationalConfig.getStatus("closeTranslation")) {
         this.unregisterReceiver(this.d2);
      }

      TextToSpeechProxy var1 = this.H1;
      if (var1 != null) {
         var1.stop();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void onPause() {
      super.onPause();
      CollectPopupWindow var1 = this.j1;
      if (var1 != null) {
         var1.dismiss();
         Handler var6 = this.k1;
         if (var6 != null) {
            var6.postDelayed(this.P1, 300L);
         }
      }

      LookUpDialog var7 = this.e1;
      if (var7 != null) {
         var7.dismiss();
      }

      DictContentDialog var8 = this.f1;
      if (var8 != null) {
         var8.dismiss();
      }

      BaseDialog var9 = this.o1;
      if (var9 != null) {
         var9.dismiss();
      }

      this.setStartReading(false);

      label57: {
         IOException var10000;
         label67: {
            try {
               var10 = this.O0;
            } catch (IOException var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label67;
            }

            if (var10 == null) {
               break label57;
            }

            try {
               var10.close();
               this.O0 = null;
               break label57;
            } catch (IOException var4) {
               var10000 = var4;
               boolean var13 = false;
            }
         }

         IOException var11 = var10000;
         var11.printStackTrace();
      }

      this.stopXsEngineOutResult();
      this.timerTaskUpdateCancel();
      this.F0 = true;
      ImageLoaderUtil.getInstance().clearMemoryCache(Utils.getApp());
      ThreadManager.Companion.getINSTANCE().setExecutors(com.tope365.readapp.skilllevel.cn.d.a);

      label46: {
         label68: {
            try {
               var12 = this.g1;
            } catch (Exception var3) {
               boolean var14 = false;
               break label68;
            }

            if (var12 == null) {
               break label46;
            }

            try {
               var12.dismiss();
               break label46;
            } catch (Exception var2) {
               boolean var15 = false;
            }
         }

         EnCrashUtils.a.c("VIW001", "dialog dismiss error", new AppBookCrash());
      }

      this.disPross();
      L.il("TAG", "====onPause====");
      this.X0.setVisibility(8);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      label249: {
         if (var1 != 23) {
            var2 = "";
            if (var1 == 31) {
               break label249;
            }

            if (var1 != 33) {
               if (var1 == 101) {
                  this.disPross();
                  NewUpadtaResponse var30 = (NewUpadtaResponse)var3;
                  if (var30.code != 0) {
                     this.showToast(var30.message);
                     RealmResults var31 = RealmUtil.getInstance().getUploadingReadStatus(TPSKVExtKt.getUserId(TPSKV.INSTANCE));
                     if (var31 != null && var31.size() != 0) {
                        BookUtils.f(2, var31, this.w1);
                     }

                     this.Y0.setVisibility(0);
                     this.W0.setVisibility(4);
                     this.a1.setVisibility(8);
                  } else {
                     BookUtils.k();
                     var3 = RealmUtil.getInstance();
                     TPSKV var32 = TPSKV.INSTANCE;
                     var3.delReadStatus(TPSKVExtKt.getUserId(var32));
                     TPSKVExtKt.delReadPass(var32);
                     if (TPSKVExtKt.getIsGongliBook(var32) && TPSKVExtKt.getIsLastSenNum(var32) && this.E0) {
                        this.X1(0);
                        this.D0 = false;
                        TPSKVExtKt.setIsLastSenNum(var32, false);
                        return;
                     }

                     this.D0 = false;
                     TPSKVExtKt.setIsLastSenNum(var32, false);
                     this.B1();
                  }

                  return;
               }

               if (var1 == 116) {
                  this.disPross();
                  BaseResponse var27 = (BaseResponse)var3;
                  if (var27.code != 0) {
                     this.showToast(var27.message);
                     RealmResults var28 = RealmUtil.getInstance().getUploadingOralStatus(TPSKVExtKt.getUserId(TPSKV.INSTANCE));
                     if (var28 != null && var28.size() != 0) {
                        BookUtils.e(2, var28);
                        return;
                     }
                  } else {
                     BookUtils.j();
                     RealmUtil var29 = RealmUtil.getInstance();
                     TPSKV var38 = TPSKV.INSTANCE;
                     var29.delReadSpokenStatus(TPSKVExtKt.getUserId(var38));
                     TPSKVExtKt.delReadSpokenPass(var38);
                  }

                  return;
               }

               if (var1 == 145) {
                  this.disPross();
                  UnderlineWordResponse var25 = (UnderlineWordResponse)var3;
                  if (var25.code != 0) {
                     if (!TextUtils.isEmpty(var25.message)) {
                        this.showToast(var25.message);
                        return;
                     }
                  } else if (this.c1 != null) {
                     UnderlineWord var26 = var25.getData();
                     if (var26.getIsShow() == 1) {
                        this.W1(var26);
                     }

                     return;
                  }

                  return;
               }

               if (var1 == 27) {
                  this.disPross();
                  BaseResponse var22 = (BaseResponse)var3;
                  if (var22.code != 0) {
                     this.showToast(var22.message);
                     RealmResults var23 = RealmUtil.getInstance().getUploadingReadStatus(TPSKVExtKt.getUserId(TPSKV.INSTANCE));
                     if (var23 != null && var23.size() != 0) {
                        BookUtils.f(2, var23, this.w1);
                     }

                     this.Y0.setVisibility(0);
                     this.W0.setVisibility(4);
                     this.a1.setVisibility(8);
                     return;
                  } else {
                     BookUtils.k();
                     RealmUtil var24 = RealmUtil.getInstance();
                     TPSKV var37 = TPSKV.INSTANCE;
                     var24.delReadStatus(TPSKVExtKt.getUserId(var37));
                     TPSKVExtKt.delReadPass(var37);
                     if (TPSKVExtKt.getIsGongliBook(var37) && TPSKVExtKt.getIsLastSenNum(var37) && this.E0) {
                        this.X1(0);
                        this.D0 = false;
                        TPSKVExtKt.setIsLastSenNum(var37, false);
                        return;
                     }

                     this.D0 = false;
                     TPSKVExtKt.setIsLastSenNum(var37, false);
                     if (!this.x0) {
                        this.B1();
                     } else {
                        this.Y1();
                     }

                     return;
                  }
               }

               if (var1 == 28) {
                  if (((BaseResponse)var3).code != 0) {
                     RealmResults var20 = RealmUtil.getInstance().getUploadingReadStatus(TPSKVExtKt.getUserId(TPSKV.INSTANCE));
                     if (var20 != null && var20.size() != 0) {
                        BookUtils.f(2, var20, this.w1);
                        return;
                     }
                  } else {
                     BookUtils.k();
                     RealmUtil var21 = RealmUtil.getInstance();
                     TPSKV var36 = TPSKV.INSTANCE;
                     var21.delReadStatus(TPSKVExtKt.getUserId(var36));
                     TPSKVExtKt.delReadPass(var36);
                  }

                  return;
               }

               if (var1 == 150) {
                  LookUpResponse var35 = (LookUpResponse)var3;
                  if (!this.x.equals("1000")) {
                     if (var35.code == 0) {
                        if (var35.getData() != null) {
                           if (this.e1 != null) {
                              LookUpModel var4 = var35.getData();
                              if (var4 == null || var4.getBase() == null) {
                                 this.e1.setError(var35.message);
                                 return;
                              }

                              if (!TextUtils.isEmpty(var4.getBase().getWord_name())) {
                                 var2 = var4.getBase().getWord_name().trim();
                              }

                              this.e1.setData(var4);
                              this.e1.setOnDialogClickListener(new OnMoreDialogClickListener(this, var2) {
                                 final String a;
                                 final PowerRepeatTestActivity b;

                                 public void onDialogClick(TMoreDialogClickEvent var1, Object var2) {
                                 }
                              });
                              this.H1.readText(var2, Locale.US);
                              return;
                           }
                        } else {
                           LookUpDialog var18 = this.e1;
                           if (var18 != null) {
                              var18.setError(var35.message);
                              return;
                           }
                        }

                        return;
                     } else {
                        LookUpDialog var19 = this.e1;
                        if (var19 != null) {
                           var19.setError(var35.message);
                           return;
                        }

                        return;
                     }
                  }

                  return;
               }

               if (var1 != 151) {
                  if (var1 != 242) {
                     if (var1 == 243) {
                        this.disPross();
                        PowerValueResultResponse var15 = (PowerValueResultResponse)var3;
                        if (var15.code == 0 && var15.getData() != null) {
                           this.u1(var15.getData());
                        } else {
                           this.showToast(var15.message);
                           this.Y0.setVisibility(0);
                           this.W0.setVisibility(4);
                           this.a1.setVisibility(8);
                        }

                        return;
                     }

                     return;
                  } else {
                     this.disPross();
                     PowerValueReviewResponse var16 = (PowerValueReviewResponse)var3;
                     if (var16.code == 0) {
                        if (var16.getData() != null) {
                           PowerValueReviewModel var34 = var16.getData();
                           if (var34.getIsComplete() == 0) {
                              this.z1.setVisibility(0);
                              this.A1.setText(var34.getMessage());
                              this.B1.setOnClickListener(new OnClickListener(this, var34) {
                                 final PowerValueReviewModel a;
                                 final PowerRepeatTestActivity b;

                                 @SensorsDataInstrumented
                                 public void onClick(View var1) {
                                 }
                              });
                           } else {
                              TPSKV.INSTANCE.setEnIsNeedReviewSkill(0);
                              PowerValueResultDialog var17 = new PowerValueResultDialog();
                              var17.a(this, true, var34.getMessage(), var34.getGoldNum());
                              var17.d();
                              var17.c(new com.tope365.readapp.skilllevel.cn.PowerValueResultDialog.onClickListener(this) {
                                 final PowerRepeatTestActivity a;

                                 public void accpet(boolean var1, int var2) {
                                 }
                              });
                           }

                           return;
                        }
                     } else {
                        this.showToast(var16.message);
                        this.Y0.setVisibility(0);
                        this.W0.setVisibility(4);
                        this.a1.setVisibility(8);
                     }

                     return;
                  }
               }
               break label249;
            }
         }

         TPXsEngine.Companion.getInstance(new TPXsEngineInitListener(this) {
            BaseLoadingDialog a;
            final PowerRepeatTestActivity b;

            public void end() {
            }

            public void start() {
            }
         }).setListener(this.i2);
         this.t = 0;
         this.m1 = 0;
         this.r = 1;
         this.K0.clear();
         this.L0.clear();
         ReadStatusResponse var9 = (ReadStatusResponse)var3;
         if (var9.code == 0 && var9.getData() != null) {
            BookUtils.k();
            ReadStatusModel var11 = var9.getData();
            this.b1 = var11;
            this.u1 = var11.getStudentTaskBookId();
            var1 = this.F1;
            if (var1 == 0) {
               this.u = 3;
            }

            if (this.u == 6) {
               this.disPross();
               Bundle var12 = new Bundle();
               var12.putString("bookID", this.b1.getBookId());
               var12.putString("studentTaskID", this.b1.getStudentTaskId());
               var12.putString("studentTaskBookID", this.b1.getStudentTaskBookId());
               this.toActivity("/enbook/examtest", var12, false);
            } else {
               if (var1 == 0) {
                  this.v = 3;
               }

               StudyCenterListViewNewAdapter var13 = this.c1;
               if (var13 != null && this.v != 5) {
                  var13.m(true);
               }

               var1 = this.u;
               if (var1 == 1) {
                  this.H0 = false;
                  this.j = this.b1.getScore();
                  this.k = this.b1.getScore();
               } else if (var1 == 4) {
                  this.r = 0;
                  this.H0 = false;
                  this.j = this.b1.getAloudScore();
                  this.k = this.b1.getAloudScore();
               } else if (var1 == 3) {
                  this.H0 = false;
                  this.j = this.b1.getRetellScore();
                  this.k = this.b1.getRetellScore();
               } else if (var1 == 5) {
                  StudyCenterListViewNewAdapter var14 = this.c1;
                  if (var14 != null) {
                     var14.m(false);
                  }

                  this.H0 = false;
                  this.j = this.b1.getSeniorScore();
                  this.k = this.b1.getSeniorScore();
               } else if (var1 == 2) {
                  this.H0 = false;
                  if (this.F1 == 0) {
                     this.u = 3;
                  }

                  this.j = this.b1.getAloudScore();
                  this.k = this.b1.getAloudScore();
               } else {
                  this.H0 = true;
                  this.v = 3;
                  this.j = this.b1.getRetellScore();
                  this.k = this.b1.getRetellScore();
               }

               try {
                  this.z = this.b1.getTeacherTaskId();
                  BookUtils.l(this.b1.getBookBranch());
                  BookUtils.m(this.b1.getBookSource());
                  BookUtils.o(this.z);
                  BookUtils.q(this.b1.getStudentTaskId());
                  BookUtils.p(this.b1.getStudentTaskBookId());
               } catch (Exception var5) {
                  var5.printStackTrace();
               }

               this.disPross();
               this.O1();
            }

            return;
         }

         this.disPross();
         this.showToast(var9.message);
         if (var9.code == 4006) {
            if (GlobalStaticVariables.isFrench) {
               return;
            }

            TPSKVExtKt.setIsChild(TPSKV.INSTANCE, Integer.parseInt(var9.getData().getEvaluationKind()));
            Bundle var10 = new Bundle();
            var10.putInt("evaluation_count", 1);
            this.toActivity("/route_path_evaluation/evaluation", var10, true);
         } else {
            this.Y0.setVisibility(0);
            this.W0.setVisibility(4);
            this.a1.setVisibility(8);
         }

         return;
      }

      SpannableString var33 = CommonUtils.AnalyzingOfJson(this, ((senTranResponse)var3).getData());
      if (this.f1 != null && var33 != null && !var33.equals("")) {
         this.f1.setContent(var33);
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      if (this.e1 != null && !TextUtils.isEmpty(var2)) {
         this.e1.setError(var2);
      }

      if (var1 != 31
         && var1 != 1
         && var1 != 28
         && var1 != 14
         && var1 != 41
         && var1 != 44
         && var1 != 53
         && var1 != 83
         && var1 != 87
         && var1 != 88
         && var1 != 89
         && var1 != 150
         && var1 != 145) {
         if (!var2.contains("close")) {
            this.showToast(var2);
         }

         EnCrashUtils var3 = EnCrashUtils.a;
         StringBuilder var4 = new StringBuilder();
         var4.append("student1=");
         var4.append(var1);
         var3.c("NET001", var4.toString(), new AppBookCrash());
         this.Y0.setVisibility(0);
         this.W0.setVisibility(4);
         this.a1.setVisibility(8);
      }

      if (var1 == 53 && !var2.contains("close")) {
         this.showToast(var2);
         LDBus.INSTANCE.sendSpecial("action.home_favorite_is_can_click", Boolean.TRUE);
      }

      if (var1 == 83) {
         this.showToast(var2);
      }

      if (var1 == 31 || var1 == 150) {
         this.x = "101";
         this.r1();
         this.X1 = null;
         this.M1 = null;
      }
   }

   public void r1() {
      if (this.N1 && this.K1 != null && !TextUtils.isEmpty(this.L1) && !TextUtils.isEmpty(this.L1)) {
         int var1 = this.y.length();
         int var2 = this.L1.indexOf(this.y);
         SpannableStringBuilder var3 = this.M1;
         if (var3 != null) {
            var3 = StringUtilsKt.getSpanBgColors(var3, this.L1, var2, var1 + var2, 0);
            this.M1 = var3;
            this.K1.setText(var3, BufferType.SPANNABLE);
            this.N1 = false;
            this.c1.notifyDataSetChanged();
            this.positionHide(this.D, this.d, this.g);
         }
      }
   }

   public void reflash() {
      this.F0 = false;
      this.setStartWL();
   }

   public void s1(TextView var1, String var2, SpannableStringBuilder var3) {
      if (!TextUtils.isEmpty(this.y) && !TextUtils.isEmpty(var2)) {
         int var5 = this.y.length();
         int var4 = var2.indexOf(this.y);
         if (var4 >= 0) {
            this.N1 = true;
            SpannableStringBuilder var6 = StringUtilsKt.getSpanBgColors(var3, var2, var4, var5 + var4, -16711936);
            this.M1 = var6;
            var1.setText(var6, BufferType.SPANNABLE);
         }
      }
   }

   public boolean setHasWL() {
      return true;
   }

   public void setStartReading(boolean var1) {
      this.o = 0;
      if (var1) {
         if (!this.A0) {
            this.A0 = true;
            this.y0 = true;
            MediaPlayer var2 = this.d1;
            if (var2 != null && var2.isPlaying()) {
               this.d1.stop();
               this.d1.release();
               this.d1 = null;
            } else {
               this.play();
            }

            this.V1();
         }
      } else {
         this.A0 = false;
         MediaPlayer var3 = this.d1;
         if (var3 != null && var3.isPlaying()) {
            this.d1.stop();
            this.d1.release();
            this.d1 = null;
         }

         this.T1();
         this.R0.setVisibility(8);
         this.S0.setVisibility(8);
         this.T0.setVisibility(8);
         this.G0 = false;
         this.t = 0;
         this.m1 = 0;
      }
   }

   public String setTag() {
      return "学习中心";
   }

   public int setXMLView() {
      return layout.activity_power_repeat_test;
   }

   public void showDialogOne(String var1, boolean var2) {
      if (TextUtils.isEmpty(TPSKVExtKt.getPowerValueReview(TPSKV.INSTANCE, var1))) {
         SentenceHintDialog var3 = this.h1;
         if (var3 != null) {
            var3.dismiss();
            this.h1 = null;
         }

         if (this.F1 == 0) {
            var3 = new SentenceHintDialog();
            this.h1 = var3;
            var3.setImageId(drawable.power_value_first_banner_one, var2, 1, var1);
            this.h1.createExit(this);
            this.h1.setOnDialogClickListener(new OnDialogClickListener(this, var1) {
               final String a;
               final PowerRepeatTestActivity b;

               public void onDialogClick(TDialogClickEvent var1) {
               }
            });
         } else {
            var3 = new SentenceHintDialog();
            this.h1 = var3;
            var3.setImageId(drawable.power_value_first_banner_one_1, var2, 1, var1);
            this.h1.createExit(this);
            this.h1.setOnDialogClickListener(new OnDialogClickListener(this, var1) {
               final String a;
               final PowerRepeatTestActivity b;

               public void onDialogClick(TDialogClickEvent var1) {
               }
            });
         }

         this.h1.show();
      }
   }

   public void t1() {
      if (this.K1 != null && !TextUtils.isEmpty(this.L1) && !TextUtils.isEmpty(this.L1)) {
         int var2 = this.Z1.length();
         int var1 = this.L1.indexOf(this.Z1);
         SpannableStringBuilder var3 = this.M1;
         if (var3 != null) {
            var3 = StringUtilsKt.getSpanBgColors(var3, this.L1, var1, var2 + var1, 0);
            this.M1 = var3;
            this.K1.setText(var3, BufferType.SPANNABLE);
            this.N1 = false;
            this.c1.notifyDataSetChanged();
            this.positionHide(this.D, this.d, this.g);
         }
      }
   }

   private static class MyUpZipHandler extends Handler {
      private final WeakReference<PowerRepeatTestActivity> a;

      public MyUpZipHandler(PowerRepeatTestActivity var1) {
      }

      public void handleMessage(Message var1) {
      }
   }
}
