package com.tope365.readapp.maincomponent.ui.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.crash.EnCrashUtils;
import com.crash.EnBaseCrash.AppBookCrash;
import com.google.gson.Gson;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.readapp.basecommon.AppConstant;
import com.readapp.basecommon.commonutils.AppUtils;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.commonutils.Utils;
import com.readapp.basecommon.commonutils.File.BaseFileUtils;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommon.utils.SilentExamCacheUtils;
import com.readapp.basecommon.widget.CountdownTimeView;
import com.readapp.basecommon.widget.SilentTab;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.bean.SilentExamModel;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.ExamSilentTestFragmentAdapter;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.model.bean.SilentReadExamTestModel;
import com.tope365.readapp.maincomponent.model.bean.SilentReadITemModel;
import com.tope365.readapp.maincomponent.model.bean.SilentReadExamTestModel.ExerciseListBean;
import com.tope365.readapp.maincomponent.model.response.SilentExamTestUpdateResponse;
import com.tope365.readapp.maincomponent.model.response.TestBookResponse;
import com.tope365.readapp.maincomponent.model.response.SilentExamTestUpdateResponse.SilentExamTestUpdateModel;
import com.tope365.readapp.maincomponent.model.response.TestBookResponse.TestBookModel;
import com.tope365.readapp.maincomponent.ui.adapter.SilentExamArticleAdapter;
import com.tope365.readapp.maincomponent.ui.fragment.ExamSilentTestTabFragment;
import com.tope365.readapp.maincomponent.ui.view.ExamVDHLayout;
import com.tope365.readapp.maincomponent.utils.FormatBookUtil;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.module.exts.TpskvSpExtKt;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.sensors.SensorUtilsKt;
import com.tpln.view.dialog.BaseLoadingDialog;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;

@Route(
   path = "/enread/silentexam"
)
public class ExamSilentReadActivity extends BaseMvcActivity {
   private SilentReadExamTestModel SilentReadExamTestModel;
   private List<String> analysisAnswer;
   private String answer;
   private LinearLayout backLayout;
   private String bookBranch;
   private List<HashMap<String, String>> bookContentList;
   private String bookID;
   private ArrayList<String> bookList;
   private String bookPath;
   private String cacheAnswer;
   private ArrayList<Integer> choiseList;
   private RelativeLayout collectionLayout;
   private CountdownTimeView ctv;
   private SilentTab currentTab;
   private List<Map<String, Object>> displayContentList;
   private int errorCount;
   private RelativeLayout examLayout;
   private SilentExamModel examModel;
   private ExamVDHLayout examVDHlayout;
   private int exerciseKind;
   private List<ExerciseListBean> exerciseList;
   private FrameLayout flGrayBack;
   private ArrayList<ExamSilentTestTabFragment> fragments;
   private Handler handler;
   private View headerView;
   private String imageType;
   private Integer isCollect;
   private boolean isNeedCache;
   private int isOptional;
   private boolean isPass;
   private boolean isPauseTimer;
   private boolean isShowAnalyze;
   private boolean isUpdateLoading;
   private ImageView ivCollection;
   private LinearLayout llBottom;
   private LinearLayout llError;
   private LinearLayout llTest;
   private SilentExamArticleAdapter mAdapter;
   private String next;
   private final long oneMinute = 60000L;
   private ExamSilentTestFragmentAdapter personalFragmentAdapter;
   private String pkId;
   private int pkStudentSource;
   private BroadcastReceiver receiver;
   private ArrayList<Integer> rightAnswers;
   private RelativeLayout rlBottomSheet;
   private RelativeLayout rlExamContent;
   private RelativeLayout rlGrayLayout;
   private RecyclerView rvTest;
   private Boolean saveData;
   private Boolean showTranslateDialog;
   private List<SilentTab> tabList;
   private LinearLayout tabsLayout;
   private TimerTask task;
   private String testID;
   private long time = 300000L;
   private Timer timer;
   private long totalCastTime;
   private long totalTime = 300000L;
   private TextView tvCollect;
   private TextView tvFinish;
   private TextView tvTestContentAnalyze;
   private TextView tvTitle;
   private TextView tvUpdate;
   private ViewPager viewpager;
   private final int what_1;
   private final int what_2;

   public ExamSilentReadActivity() {
      this.totalCastTime = 300000L;
      this.exerciseKind = 0;
      this.isOptional = -1;
      this.isShowAnalyze = false;
      this.rightAnswers = new ArrayList<>();
      this.fragments = new ArrayList<>();
      this.exerciseList = new ArrayList<>();
      this.pkStudentSource = 1;
      this.errorCount = 0;
      this.isPauseTimer = false;
      this.isNeedCache = true;
      this.isCollect = 0;
      this.isUpdateLoading = false;
      Boolean var1 = Boolean.FALSE;
      this.saveData = var1;
      this.what_1 = 1;
      this.what_2 = 2;
      this.handler = new Handler(this, Looper.getMainLooper()) {
         final ExamSilentReadActivity this$0;

         public void handleMessage(@NonNull Message var1) {
         }
      };
      this.displayContentList = new ArrayList<>();
      this.bookContentList = new ArrayList<>();
      this.bookList = new ArrayList<>();
      this.choiseList = new ArrayList<>();
      this.showTranslateDialog = var1;
      this.receiver = new BroadcastReceiver(this) {
         final ExamSilentReadActivity this$0;

         public void onReceive(Context var1, Intent var2) {
         }
      };
   }

   private List<SilentReadITemModel> AnalyzeAnswer() {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = this.fragments;
      if (var4 != null && var4.size() != 0) {
         var4 = this.rightAnswers;
         if (var4 != null && var4.size() != 0) {
            int var2 = Math.min(this.choiseList.size(), this.rightAnswers.size());

            for (int var1 = 0; var1 < var2; var1++) {
               SilentReadITemModel var7 = new SilentReadITemModel(null, null, null, 0);
               List var5 = this.exerciseList;
               if (var5 != null && var5.size() >= var1) {
                  var7.setMaterialExerciseId(String.valueOf(this.exerciseList.get(var1).getMaterialExerciseID()));
                  var7.setSequence(String.valueOf(this.exerciseList.get(var1).getSequence()));
                  if (this.choiseList.get(var1) == this.rightAnswers.get(var1)) {
                     var7.setIsRight(1);
                  } else {
                     var7.setIsRight(0);
                  }

                  var7.setStudentAnswer(String.valueOf(this.choiseList.get(var1)));
                  var3.add(var7);
               }
            }
         }
      }

      return var3;
   }

   private void assignViews() {
      this.getCacheProgress();
      this.examVDHlayout = (ExamVDHLayout)this.findViewById(id.exam_vdh);
      this.tvFinish = (TextView)this.findViewById(id.tvFinish);
      this.tvUpdate = (TextView)this.findViewById(id.tv_update);
      this.llTest = (LinearLayout)this.findViewById(id.ll_test);
      this.rvTest = (RecyclerView)this.findViewById(id.sv_test);
      this.llError = (LinearLayout)this.findViewById(id.ll_error);
      this.rlExamContent = (RelativeLayout)this.findViewById(id.rl_exam_content);
      this.rlBottomSheet = (RelativeLayout)this.findViewById(id.rl_bottom_sheet);
      this.rlGrayLayout = (RelativeLayout)this.findViewById(id.rl_gray_back);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.llBottom = (LinearLayout)this.findViewById(id.ll_bottom);
      this.tabsLayout = (LinearLayout)this.findViewById(id.tabLayout);
      this.viewpager = (ViewPager)this.findViewById(id.viewpager);
      this.flGrayBack = (FrameLayout)this.findViewById(id.fl_gray_back);
      this.ctv = (CountdownTimeView)this.findViewById(id.tv_count_down);
      this.backLayout = (LinearLayout)this.findViewById(id.linear_titlebar_left);
      this.collectionLayout = (RelativeLayout)this.findViewById(id.collection_layout);
      this.ivCollection = (ImageView)this.findViewById(id.iv_collection_icon);
      this.tvCollect = (TextView)this.findViewById(id.tv_collect);
      this.examLayout = (RelativeLayout)this.findViewById(id.ac_exam_rl_testBottonBar);
      this.initListener();
      this.requestMeasure();
      IntentFilter var1 = new IntentFilter();
      var1.addAction("com.dict.touchWord");
      this.registerReceiver(this.receiver, var1);
   }

   private void bindKnowledgeData(SilentReadExamTestModel var1) {
      this.SilentReadExamTestModel = var1;
      this.testID = var1.getMaterialPaperID();
      int var2 = var1.getTimeLimit();
      if (this.errorCount > 0) {
         var2 = var1.getExerciseList().size() * 60;
      }

      int var3 = var2;
      if (var2 >= 5999) {
         var3 = 5999;
      }

      this.SilentReadExamTestModel.setTimeLimit(var3);
      if (!this.isShowAnalyze) {
         SilentExamModel var4 = this.examModel;
         if (var4 != null) {
            this.time = var4.getRemainTime();
            this.pkId = this.examModel.getPkId();
            this.pkStudentSource = this.examModel.getPkStudentSource();
         } else {
            this.time = (long)(var3 * 1000);
         }
      }

      this.totalTime = (long)(var3 * 1000);
      this.exerciseList.clear();
      this.exerciseList.addAll(var1.getExerciseList());
      if (this.exerciseList.size() == 0) {
         this.showError();
      }

      this.initKnowledgeHeader(var1);
      this.initAnswerAndQuestion(var1);
      this.rlBottomSheet.setVisibility(0);
   }

   private void closePage() {
      if (!this.saveData) {
         this.saveData = Boolean.TRUE;
         this.recordTimeAndAnswer();
         this.finish();
      } else {
         this.showToast(ResourceUtils.getString(string.silent_back_hint));
      }
   }

   private void collectOrUncollectBook() {
      HashMap var1 = new HashMap();
      var1.put("bookId", this.bookID);
      this.toNetWorkNew(NetUrl.SETFAVORITE_URL, JsonUtil.INSTANCE.toJson(var1), BaseResponse.class, ResourceUtils.getString(string.book_downloading));
   }

   private void downloadBook(String var1, String var2, String var3, int var4, String var5, String var6) {
      FileDownLoaderUtils var8 = new FileDownLoaderUtils();
      StringBuilder var7 = new StringBuilder();
      var7.append(AppConstant.GLocalReadDataDownLoadPath);
      var7.append(var2);
      var7.append("-");
      var7.append(var3);
      var7.append(".zip");
      var8.ienglishDownLoad(var1, var7.toString());
      var8.setOnDownLoadListener(new OnDownLoadListener(this, var6, var2, var3) {
         final ExamSilentReadActivity this$0;
         final String val$bookId;
         final String val$bookKey;
         final String val$bookVersion;

         public void completed() {
         }

         public void error(Throwable var1) {
         }

         public void onPause() {
         }

         public void progress(int var1) {
         }
      });
   }

   private void getCacheProgress() {
      if (this.exerciseKind != 3 && !this.isShowAnalyze) {
         TPSKV var2 = TPSKV.INSTANCE;
         String var1 = SilentExamCacheUtils.getSilentExamAnswer(var2.getStudentId(), this.bookID);
         this.cacheAnswer = var1;
         if (TextUtils.isEmpty(var1)) {
            this.cacheAnswer = TPSKVExtKt.getSilentAnswerData(var2);
         }

         if (!TextUtils.isEmpty(this.cacheAnswer)) {
            this.examModel = (SilentExamModel)JsonUtil.INSTANCE.fromJson(this.cacheAnswer, SilentExamModel.class);
         }
      }
   }

   private String getReadBookPath(TestBookModel var1) {
      if (!TextUtils.isEmpty(BaseFileUtils.isBookZipExists(AppConstant.GLocalReadDataDownLoadPath, var1.getBookId(), var1.getBookVersion()))) {
         String var3 = var1.getPwd();
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.getBookId());
         var2.append("");
         this.bookPath = BaseFileUtils.unZipBook(var3, var2.toString(), var1.getBookVersion());
         String var4 = BaseFileUtils.isBookExists(AppConstant.GLocalReadDataPath, var1.getBookId(), var1.getBookVersion());
         this.bookPath = var4;
         if (!TextUtils.isEmpty(var4)) {
            return this.bookPath;
         }
      }

      String var5 = var1.getDownloadPath();
      StringBuilder var6 = new StringBuilder();
      var6.append(var1.getBookId());
      var6.append("");
      this.downloadBook(var5, var6.toString(), var1.getBookVersion(), Integer.parseInt(var1.getBookLevel()), var1.getBookName(), var1.getPwd());
      return null;
   }

   private void initAnswerAndQuestion(SilentReadExamTestModel var1) {
      List var5 = var1.getExerciseList();
      this.rightAnswers.clear();
      this.choiseList.clear();
      if (var5 != null && var5.size() > 0) {
         for (ExerciseListBean var3 : var5) {
            this.rightAnswers.add(var3.getExerciseAnswer());
         }

         this.initCacheAnswer(var5);

         for (int var2 = 0; var2 < var5.size(); var2++) {
            if (this.examModel == null && this.choiseList.size() <= var2) {
               this.choiseList.add(-1);
            }

            ExamSilentTestTabFragment var7 = new ExamSilentTestTabFragment();
            var7.setPosition(var2);
            var7.setChoise(this.choiseList.get(var2));
            var7.addInfo((ExerciseListBean)var5.get(var2));
            var7.setShowAnalyze(this.isShowAnalyze);
            var7.setListener(new d(this));
            this.fragments.add(var7);
         }
      }

      this.initQuestionNumInfo();
      ExamSilentTestFragmentAdapter var6 = new ExamSilentTestFragmentAdapter(this.getSupportFragmentManager(), this.fragments);
      this.personalFragmentAdapter = var6;
      this.viewpager.setAdapter(var6);
      this.viewpager.addOnPageChangeListener(new OnPageChangeListener(this) {
         final ExamSilentReadActivity this$0;

         public void onPageScrollStateChanged(int var1) {
         }

         public void onPageScrolled(int var1, float var2, int var3) {
         }

         public void onPageSelected(int var1) {
         }
      });
   }

   private void initCacheAnswer(List<ExerciseListBean> var1) {
      int var5 = this.isOptional;
      int var3 = 0;
      int var2 = 0;
      int var4 = 0;
      if (var5 == 4) {
         List var6 = this.analysisAnswer;
         if (var6 != null) {
            var3 = Math.min(var6.size(), var1.size());

            for (int var7 = var4; var7 < var3; var7++) {
               this.choiseList.add(Integer.parseInt(this.analysisAnswer.get(var7)));
            }
         }
      } else if (!this.isShowAnalyze) {
         SilentExamModel var12 = this.examModel;
         if (var12 != null && !TextUtils.isEmpty(var12.getAnswer())) {
            String[] var13 = this.examModel.getAnswer().split(",");
            if (var13 != null) {
               var4 = Math.min(var13.length, var1.size());

               for (int var8 = var3; var8 < var4; var8++) {
                  this.choiseList.add(Integer.parseInt(var13[var8]));
               }
            }
         }
      } else {
         String var14 = this.answer;
         if (var14 != null) {
            List var15 = JsonUtil.INSTANCE.fromJsonList(var14, String.class);
            if (var15 != null) {
               for (int var10 = Math.min(var15.size(), var1.size()); var2 < var10; var2++) {
                  this.choiseList.add(Integer.parseInt((String)var15.get(var2)));
               }
            }
         }
      }
   }

   private void initKnowledgeHeader(SilentReadExamTestModel var1) {
      View var2 = View.inflate(this, layout.view_exam_silent_header, null);
      this.headerView = var2;
      TextView var7 = (TextView)var2.findViewById(id.tv_knowledge_Genre_content);
      TextView var6 = (TextView)this.headerView.findViewById(id.tv_knowledge_lexile_content);
      TextView var3 = (TextView)this.headerView.findViewById(id.tv_knowledge_word_content);
      TextView var5 = (TextView)this.headerView.findViewById(id.tv_knowledge_word);
      TextView var8 = (TextView)this.headerView.findViewById(id.tv_knowledge_topic_content);
      TextView var4 = (TextView)this.headerView.findViewById(id.tv_knowledge_topic);
      this.tvTestContentAnalyze = (TextView)this.headerView.findViewById(id.tv_test_content_analyze);
      var7.setText(var1.getGenre());
      var8.setText(var1.getExamTopic());
      StringBuilder var11 = new StringBuilder();
      var11.append(var1.getWordNum());
      var11.append("");
      var3.setText(var11.toString());
      var6.setText(var1.getLexile());
      var6 = this.tvTestContentAnalyze;
      StringBuilder var12 = new StringBuilder();
      var12.append(MyUtils.getString(string.exam_analyze));
      var12.append("\n");
      var12.append(var1.getPaperAnalyze());
      var6.setText(var12.toString());
      this.tvTestContentAnalyze.setVisibility(8);
      if (AppManagerKt.isInternationChannel()) {
         var5.setVisibility(8);
         var3.setVisibility(8);
         var4.setText(ResourceUtils.getString(string.word));
         StringBuilder var9 = new StringBuilder();
         var9.append(var1.getWordNum());
         var9.append("");
         var8.setText(var9.toString());
      }
   }

   private void initListener() {
      this.backLayout.setOnClickListener(this);
      this.tvFinish.setOnClickListener(this);
      this.llError.setOnClickListener(this);
      this.tvUpdate.setOnClickListener(this);
      this.ivCollection.setOnClickListener(this);
   }

   private void initQuestionNumInfo() {
      List var4 = this.tabList;
      if (var4 == null) {
         this.tabList = new ArrayList<>();
      } else {
         var4.clear();
      }

      for (int var1 = 0; var1 < this.fragments.size(); var1++) {
         int var2 = this.choiseList.get(var1);
         SilentTab var7 = new SilentTab(this);
         if (!this.isShowAnalyze) {
            if (var2 != -1) {
               this.setTabAnswer(var2, var7);
            }

            var7.setSelect(false);
         } else {
            this.setTabAnswer(var2, var7);
            boolean var3;
            if (var2 == this.rightAnswers.get(var1)) {
               var3 = true;
            } else {
               var3 = false;
            }

            var7.setAnalysis(false, var3);
         }

         var7.setTvNum(var1);
         var7.setOnClickListener(new e(this, var1, var7));
         LayoutParams var5 = new LayoutParams(-2, -2);
         if (var1 != 0) {
            var5.leftMargin = (int)this.getResources().getDimension(dimen.x20);
         } else {
            if (!this.isShowAnalyze) {
               var7.setSelect(true);
            } else {
               boolean var6;
               if (this.rightAnswers.get(0) == this.choiseList.get(0)) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               var7.setAnalysis(true, var6);
            }

            this.currentTab = var7;
         }

         var7.setLayoutParams(var5);
         this.tabsLayout.addView(var7);
         this.tabList.add(var7);
      }
   }

   private void loadBook(TestBookModel var1) {
      ThreadManager.Companion.getINSTANCE().setExecutors(new Runnable(this, var1) {
         final ExamSilentReadActivity this$0;
         final TestBookModel val$model;

         @Override
         public void run() {
         }
      });
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void readUserAgreementFromAsset(String var1, String var2, int var3) {
      Exception var10000;
      label36: {
         try {
            this.displayContentList = (List<Map<String, Object>>)FormatBookUtil.a(
                  this.bookContentList, this.bookList, this.displayContentList, false, var1, var2
               )
               .get("displayContentList");
         } catch (Exception var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label36;
         }

         try {
            var10 = Typeface.createFromAsset(this.getAssets(), "font/times.ttf");
         } catch (Exception var7) {
            Exception var4 = var7;

            try {
               var10 = Typeface.DEFAULT;
               var4.printStackTrace();
            } catch (Exception var6) {
               var10000 = var6;
               boolean var14 = false;
               break label36;
            }
         }

         try {
            SilentExamArticleAdapter var12 = new SilentExamArticleAdapter(layout.item_exam_test, this.displayContentList);
            this.mAdapter = var12;
            var12.setTypeface(var10, this.imageType);
            this.mAdapter.addHeaderView(this.headerView);
            this.rvTest.setAdapter(this.mAdapter);
            RecyclerView var13 = this.rvTest;
            LinearLayoutManager var11 = new LinearLayoutManager(this);
            var13.setLayoutManager(var11);
            FileUtilKt.deleteFileByPath(var1);
            if (!this.isShowAnalyze) {
               this.timeCast();
            }

            return;
         } catch (Exception var5) {
            var10000 = var5;
            boolean var15 = false;
         }
      }

      Exception var9 = var10000;
      var9.printStackTrace();
      this.disPross();
      this.bookPath = null;
   }

   private void recordTimeAndAnswer() {
      if (!this.isShowAnalyze && this.choiseList.size() != 0 && this.isNeedCache) {
         this.stopTimer();
         StringBuilder var2 = new StringBuilder();

         for (int var1 = 0; var1 < this.choiseList.size(); var1++) {
            if (var1 == this.choiseList.size() - 1) {
               var2.append(this.choiseList.get(var1));
            } else {
               var2.append(this.choiseList.get(var1));
               var2.append(",");
            }
         }

         L.e("------------");
         SilentExamCacheUtils.saveSilentExamAnswer(
            TPSKVExtKt.getUserId(TPSKV.INSTANCE), this.time, var2.toString(), this.pkId, this.pkStudentSource, this.bookID
         );
      }
   }

   private int removeReadedBook(String var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         StringBuilder var3 = new StringBuilder();
         var3.append(AppConstant.GLocalReadDataPath);
         var3.append(AppConstant.GSEP);
         var3.append(this.bookID);
         var3.append("-");
         var3.append(var1);
         var3.append("-");
         var3.append(var2);
         File var5 = new File(var3.toString());
         if (!this.bookID.equals("0")) {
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

   private int removeReadedBookZIP(String var1) {
      try {
         StringBuilder var11 = new StringBuilder();
         var11.append(AppConstant.GLocalReadDataDownLoadPath);
         var11.append(AppConstant.GSEP);
         var11.append(this.bookID);
         var11.append("-");
         var11.append(var1);
         var11.append(".zip");
         String var17 = var11.toString();
         File var12 = new File(var17);
         if (!this.bookID.equals("0")) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var12.getAbsolutePath());
            var4.append(AppUtils.getSystemTime());
            File var18 = new File(var4.toString());
            var12.renameTo(var18);
            if (var18.exists()) {
               BaseFileUtils.deleteDir(var18);
            }
         }

         var11 = new StringBuilder();
         var11.append(AppConstant.GLocalReadDataDownLoadPath);
         var11.append(AppConstant.GSEP);
         var11.append(this.bookID);
         var11.append("-");
         var11.append(var1);
         var11.append(".zip.temp");
         String var14 = var11.toString();
         File var10 = new File(var14);
         if (!this.bookID.equals("0")) {
            StringBuilder var19 = new StringBuilder();
            var19.append(var10.getAbsolutePath());
            var19.append(AppUtils.getSystemTime());
            File var15 = new File(var19.toString());
            var10.renameTo(var15);
            if (var15.exists()) {
               BaseFileUtils.deleteDir(var15);
            }
         }

         return -1;
      } catch (Exception var7) {
         EnCrashUtils var9 = EnCrashUtils.a;
         StringBuilder var3 = new StringBuilder();
         var3.append("zip error :");
         var3.append(var7.getMessage());
         String var2 = var3.toString();
         AppBookCrash var16 = new AppBookCrash();
         var9.c("DTE003", var2, var16);
      } finally {
         return -1;
      }

      return -1;
   }

   private void requestMeasure() {
      int var2 = ScreenUtils.getHeight();
      int var1 = var2 * 2 - Utils.getApp().getResources().getDimensionPixelOffset(dimen.y281);
      android.view.ViewGroup.LayoutParams var3 = this.examVDHlayout.getLayoutParams();
      var3.height = var1;
      this.examVDHlayout.setLayoutParams(var3);
      android.widget.RelativeLayout.LayoutParams var4 = (android.widget.RelativeLayout.LayoutParams)this.rlBottomSheet.getLayoutParams();
      var4.height = var2;
      this.rlBottomSheet.setLayoutParams(var4);
      android.widget.RelativeLayout.LayoutParams var5 = (android.widget.RelativeLayout.LayoutParams)this.rlExamContent.getLayoutParams();
      var5.height = var2;
      this.rlExamContent.setLayoutParams(var5);
      android.widget.RelativeLayout.LayoutParams var6 = (android.widget.RelativeLayout.LayoutParams)this.rlGrayLayout.getLayoutParams();
      var6.height = var2;
      this.rlGrayLayout.setLayoutParams(var6);
      android.widget.RelativeLayout.LayoutParams var7 = (android.widget.RelativeLayout.LayoutParams)this.llBottom.getLayoutParams();
      var7.bottomMargin = var1 - var2 + ScreenUtils.getStatusHeight(this);
      this.llBottom.setLayoutParams(var7);
   }

   private void setTabAnswer(int var1, SilentTab var2) {
      switch (var1) {
         case 0:
            var2.setAnswer("A");
            break;
         case 1:
            var2.setAnswer("B");
            break;
         case 2:
            var2.setAnswer("C");
            break;
         case 3:
            var2.setAnswer("D");
            break;
         case 4:
            var2.setAnswer("E");
            break;
         case 5:
            var2.setAnswer("F");
            break;
         case 6:
            var2.setAnswer("G");
            break;
         default:
            var2.setAnswer("");
      }
   }

   private void showError() {
      this.llTest.setVisibility(8);
      this.llError.setVisibility(0);
      this.llBottom.setVisibility(8);
      this.rlBottomSheet.setVisibility(8);
   }

   private void showKnowledgeData(String var1) {
      SilentReadExamTestModel var2 = (SilentReadExamTestModel)JsonUtil.INSTANCE.fromJson(var1, SilentReadExamTestModel.class);
      if (var2 != null) {
         this.bindKnowledgeData(var2);
      }

      this.llTest.setVisibility(0);
      this.llError.setVisibility(8);
      this.llBottom.setVisibility(0);
      this.tvUpdate.setVisibility(0);
      this.ctv.setVisibility(0);
      if (this.isShowAnalyze) {
         this.examLayout.setVisibility(8);
         this.collectionLayout.setVisibility(0);
         if (this.exerciseKind == 3) {
            this.tvFinish.setText(ResourceUtils.getString(string.book_finish));
         } else {
            this.tvFinish.setText(this.next);
         }

         Integer var3 = this.isCollect;
         if (var3 != null && var3 != 0) {
            this.ivCollection.setImageResource(drawable.icon_sr_collection);
            this.tvCollect.setText(ResourceUtils.getString(string.collection));
         } else {
            this.ivCollection.setImageResource(drawable.icon_sr_uncollect);
            this.tvCollect.setText(ResourceUtils.getString(string.not_collection));
         }
      }
   }

   private void showNone() {
      this.llTest.setVisibility(8);
      this.llError.setVisibility(8);
      this.llBottom.setVisibility(8);
      this.rlBottomSheet.setVisibility(8);
   }

   private void stopTimer() {
      TimerTask var1 = this.task;
      if (var1 != null) {
         var1.cancel();
         this.task = null;
      }

      Timer var2 = this.timer;
      if (var2 != null) {
         var2.cancel();
         this.timer = null;
      }
   }

   private void timeCast() {
      this.timer = new Timer();
      TimerTask var1 = new TimerTask(this) {
         final ExamSilentReadActivity this$0;

         @Override
         public void run() {
         }
      };
      this.task = var1;
      this.timer.schedule(var1, 0L, 1000L);
   }

   private void toGetTestInfo() {
      HashMap var2 = new HashMap();
      var2.put("bookId", this.bookID);
      int var1 = this.exerciseKind;
      if (var1 != -1) {
         var2.put("testButtonKind", var1);
      }

      if (!this.bookBranch.equals("-1")) {
         var2.put("bookBranch", this.bookBranch);
      }

      var1 = this.isOptional;
      if (var1 != -1) {
         var2.put("testButtonKind", var1);
      }

      var2.put("isViewResolution", this.isShowAnalyze);
      var2.put("isPass", this.isPass);
      this.toNetWorkNew(NetUrl.GETTESTBOOK, new Gson().toJson(var2), TestBookResponse.class, null);
   }

   private void toUpdate() {
      if (!this.isUpdateLoading) {
         this.isUpdateLoading = true;
         this.stopTimer();
         SilentReadExamTestModel var7 = this.SilentReadExamTestModel;
         if (var7 != null) {
            long var1 = (long)(var7.getTimeLimit() * 1000) - this.time;
            this.totalCastTime = var1;
            if (var1 < 0L) {
               this.totalCastTime = (long)(this.SilentReadExamTestModel.getTimeLimit() * 1000);
            }
         }

         this.rlGrayLayout.setVisibility(0);
         this.flGrayBack.setOnClickListener(this);
         List var8 = this.AnalyzeAnswer();
         HashMap var9 = new HashMap();
         var9.put("uploadNumber", UUID.randomUUID().toString());
         TPSKV var10 = TPSKV.INSTANCE;
         if (TPSKVExtKt.getIsInsure(var10)) {
            var9.put("isInsuranceUser", 1);
         } else {
            var9.put("isInsuranceUser", 0);
         }

         if (this.exerciseKind != -1) {
            var9.put("isSystemPush", 2);
         } else {
            var9.put("isSystemPush", 1);
            var9.put("pkStudentSource", this.pkStudentSource);
            var9.put("pkStudentId", this.pkId);
         }

         var9.put("bookId", this.bookID);
         var9.put("readSecond", this.totalCastTime / 1000L);
         var9.put("readDay", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(AppUtils.getSystemTime())));
         var9.put("materialPaperId", this.testID);
         var7 = this.SilentReadExamTestModel;
         if (var7 != null) {
            var9.put("timeLimit", var7.getTimeLimit());
         } else {
            var9.put("timeLimit", 0);
         }

         var9.put("answerList", var8);
         var9.put("hasPlannerTask", TPSKVExtKt.getHasPlannerTask(var10));
         var9.put("isRecommend", Integer.valueOf(TpskvSpExtKt.homeIsInRecommend()));
         long var3 = SilentExamCacheUtils.getScreenTime();
         long var5 = this.totalCastTime;
         long var11 = var3;
         if (var3 < var5 / 1000L) {
            var11 = var5 / 1000L;
         }

         var9.put("screenTime", var11);
         if (var10.getIsNewBook() == 1) {
            this.toNetWorkNew(
               NetUrl.UPLOADANSWER_NEW, new Gson().toJson(var9), SilentExamTestUpdateResponse.class, MyUtils.getString(string.exam_exercise_submitting)
            );
         } else {
            this.toNetWorkNew(
               NetUrl.UPLOADANSWER, new Gson().toJson(var9), SilentExamTestUpdateResponse.class, MyUtils.getString(string.exam_exercise_submitting)
            );
         }
      }
   }

   private void updateProgressDialog(int var1) {
      try {
         if (super.baseLoadingDialog.isShowing()) {
            BaseLoadingDialog var2 = super.baseLoadingDialog;
            StringBuilder var6 = new StringBuilder();
            var6.append(MyUtils.getString(string.book_downloading_dian));
            var6.append(var1);
            var6.append("%");
            var2.updateText(var6.toString());
         }
      } catch (Exception var5) {
         var5.printStackTrace();
         EnCrashUtils var3 = EnCrashUtils.a;
         StringBuilder var4 = new StringBuilder();
         var4.append(MyUtils.getString(string.book_downloading_update_error));
         var4.append(var5.getMessage());
         var3.c("VIW001", var4.toString(), new AppBookCrash());
      }
   }

   private void updateTabView(int var1, int var2) {
      if (this.tabList.size() >= var1) {
         this.currentTab.setSelect(false);
         SilentTab var3 = this.tabList.get(var1);
         this.setTabAnswer(var2, var3);
         var3.setSelect(true);
         this.currentTab = var3;
      }
   }

   private void updateTabViewBySelect(SilentTab var1) {
      if (!this.isShowAnalyze) {
         this.currentTab.setSelect(false);
         var1.setSelect(true);
      } else {
         this.currentTab.setAnalysisSelect(false);
         var1.setAnalysisSelect(true);
      }

      this.currentTab = var1;
   }

   public void initBefore() {
      Bundle var1 = this.getIntent().getExtras();
      this.bookID = var1.getString("bookID", "0");
      this.bookBranch = var1.getString("bookBranch", "-1");
      this.exerciseKind = var1.getInt("exerciseKind", -1);
      this.isOptional = var1.getInt("isOptional", -1);
      this.errorCount = var1.getInt("errorCount", 0);
      this.next = var1.getString("next", "");
      this.isShowAnalyze = var1.getBoolean("isShowAnalyze", false);
      this.answer = var1.getString("answer", null);
      this.pkId = var1.getString("pkId", null);
      this.pkStudentSource = Integer.parseInt(var1.getString("pkStudentSource", "1"));
      this.isPass = var1.getBoolean("isPass", false);
   }

   public void initView() {
      this.showProgressDialog(ResourceUtils.getString(string.book_downloading));
      this.assignViews();
   }

   public void initdata() {
      this.tvTitle.setText(MyUtils.getString(string.answer));
      this.showNone();
      if (!NetworkUtilsKt.isNetConnected()) {
         this.showError();
      } else {
         this.toGetTestInfo();
      }
   }

   public void onBackPressed() {
      if (this.isShowAnalyze) {
         this.finish();
      } else {
         this.closePage();
      }
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      if (NoFastClickUtils.isFastClick()) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         int var2 = var1.getId();
         if (var2 == id.linear_titlebar_left) {
            if (this.isShowAnalyze) {
               this.finish();
            } else {
               this.closePage();
            }
         } else if (var2 == id.ll_error) {
            this.initdata();
         } else if (var2 == id.tvFinish) {
            if (this.isShowAnalyze) {
               if (this.exerciseKind == 3) {
                  LiveEventBus.get("close_collection_result_page").post(1);
                  this.finish();
               } else {
                  this.toActivity("/maincomponent/main", true);
               }
            } else {
               this.closePage();
            }
         } else if (var2 == id.tv_update) {
            if (this.choiseList.contains(-1) && this.time > 0L) {
               this.showToast(MyUtils.getString(string.exam_continue_answer_hint));
               ViewPager var3 = this.viewpager;
               if (var3 != null) {
                  var3.setCurrentItem(this.choiseList.indexOf(-1), false);
               }
            } else if (this.time > this.totalTime - 60000L) {
               this.showToast(MyUtils.getString(string.exam_time_short));
            } else {
               this.toUpdate();
            }
         } else if (var2 == id.fl_gray_back) {
            this.showToast(MyUtils.getString(string.exam_time_end_answer_hint));
         } else if (var2 == id.iv_collection_icon) {
            this.collectOrUncollectBook();
         }

         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }
   }

   protected void onDestroy() {
      super.onDestroy();
      this.stopTimer();
      BroadcastReceiver var1 = this.receiver;
      if (var1 != null) {
         this.unregisterReceiver(var1);
      }

      this.handler.removeCallbacksAndMessages(null);
   }

   protected void onPause() {
      super.onPause();
      SilentExamCacheUtils.pauseCountScreenTime();
      if (!this.isShowAnalyze && !this.saveData) {
         this.recordTimeAndAnswer();
         this.isPauseTimer = true;
      }
   }

   protected void onResume() {
      super.onResume();
      SilentExamCacheUtils.startCountScreenTime();
      if (!this.isShowAnalyze && this.isPauseTimer && this.time > 0L) {
         this.timeCast();
         this.isPauseTimer = true;
      }

      this.isUpdateLoading = false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public <E> void onSuccess(int var1, String var2, E var3) {
      if (var1 != 53) {
         if (var1 == 210) {
            Exception var10000;
            label88: {
               label87: {
                  label86: {
                     label109: {
                        try {
                           var11 = (TestBookResponse)var3;
                           if (var11.code != 0) {
                              break label109;
                           }

                           if (var11.getData() == null) {
                              break label86;
                           }

                           var3 = var11.getData();
                           if (var3.getIsFavorite() == null) {
                              this.isCollect = 0;
                              break label87;
                           }
                        } catch (Exception var8) {
                           var10000 = var8;
                           boolean var10001 = false;
                           break label88;
                        }

                        try {
                           this.isCollect = var3.getIsFavorite();
                           break label87;
                        } catch (Exception var7) {
                           var10000 = var7;
                           boolean var16 = false;
                           break label88;
                        }
                     }

                     try {
                        this.showToast(var11.message);
                        this.showError();
                        return;
                     } catch (Exception var6) {
                        var10000 = var6;
                        boolean var19 = false;
                        break label88;
                     }
                  }

                  try {
                     this.showError();
                     return;
                  } catch (Exception var5) {
                     var10000 = var5;
                     boolean var18 = false;
                     break label88;
                  }
               }

               try {
                  this.errorCount = var3.getErrorCount();
                  this.imageType = var3.getImageType();
                  this.analysisAnswer = var3.getAnswers();
                  this.showKnowledgeData(var3.getExerciseContent());
                  this.loadBook(var11.getData());
                  return;
               } catch (Exception var4) {
                  var10000 = var4;
                  boolean var17 = false;
               }
            }

            Exception var12 = var10000;
            var12.printStackTrace();
            this.showError();
            return;
         }

         if (var1 == 922) {
            this.disPross();
            SilentExamTestUpdateResponse var9 = (SilentExamTestUpdateResponse)var3;
            if (var9.code == 0 && var9.getData() != null) {
               if (this.exerciseKind != 3) {
                  SilentExamCacheUtils.deleteSilentExamAnswer();
               }

               this.isNeedCache = false;
               SilentExamTestUpdateModel var14 = var9.getData();
               SensorUtilsKt.bindTrack(
                  "143924288544654143574",
                  SensorUtilsKt.createSensorMap(
                     new Pair[]{
                        TuplesKt.a("pass_rate", var14.getRightRate()),
                        TuplesKt.a("answer_duration", var14.getReadSecond()),
                        TuplesKt.a("is_pass", var14.getIsPass()),
                        TuplesKt.a("book_level", var14.getBookLevel()),
                        TuplesKt.a("second_level", var14.getBookLevel()),
                        TuplesKt.a("book_id", var14.getBookId())
                     }
                  )
               );
               Bundle var10 = new Bundle();
               var10.putString("examResult", JsonUtil.INSTANCE.toJson(var14));
               if (var14.getIsShowAnswer() == -1 || var14.getIsShowAnswer() == -2 || var14.getIsShowAnswer() == -3) {
                  this.toActivity("/maincomponent/main", true);
                  return;
               } else if (var14.getIsSystemPush() == 1) {
                  if (var14.getReadTimes() == 1) {
                     if (var14.getIsPass() == 1) {
                        this.toActivity("/silentread/firstresultsuccess", var10, true);
                     } else {
                        var10.putInt("isFavorite", this.isCollect);
                        var10.putBoolean("isLow", true);
                        this.toActivity("/silentread/firstresultfailed", var10, true);
                     }

                     return;
                  } else {
                     var10.putInt("isFavorite", this.isCollect);
                     this.toActivity("/silentread/retryresult", var10, true);
                     return;
                  }
               } else {
                  this.toActivity("/silentread/collectionresult", var10, true);
                  return;
               }
            } else {
               this.showToast(var9.message);
               this.isUpdateLoading = false;
               return;
            }
         }
      } else {
         this.disPross();
         BaseResponse var13 = (BaseResponse)var3;
         if (var13.code == 0) {
            if (this.isCollect == 0) {
               this.ivCollection.setImageResource(drawable.icon_sr_collection);
               this.tvCollect.setText(this.getResources().getString(string.collection));
               this.isCollect = 1;
            } else {
               this.ivCollection.setImageResource(drawable.icon_sr_uncollect);
               this.tvCollect.setText(this.getResources().getString(string.not_collection));
               this.isCollect = 0;
            }
         }

         this.showToast(var13.message);
      }

      this.disPross();
   }

   public boolean onTouchEvent(MotionEvent var1) {
      this.setStartWL();
      return super.onTouchEvent(var1);
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(var2);
      if (var1 != 210) {
         if (var1 == 922) {
            this.isUpdateLoading = false;
         }
      } else {
         this.showError();
      }
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return true;
   }

   public String setTag() {
      return MyUtils.getString(string.exam_practice);
   }

   public int setXMLView() {
      return layout.activity_exam_silent_read;
   }
}
