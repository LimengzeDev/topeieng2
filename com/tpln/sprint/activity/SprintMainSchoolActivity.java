package com.tpln.sprint.activity

import android.annotation.SuppressLint
import android.content.res.Resources
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.text.TextUtils
import android.view.KeyEvent
import android.view.View
import android.view.Window
import android.view.ViewGroup.LayoutParams
import android.view.ViewGroup.MarginLayoutParams
import android.webkit.WebView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.MutableLiveData
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.core.exts.UtilExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.router.provider.LexiconProvider
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.ScreenStatusListener
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.crossprocess.ClockProvider
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.Success
import com.tpln.sprint.R.color
import com.tpln.sprint.R.dimen
import com.tpln.sprint.R.drawable
import com.tpln.sprint.R.id
import com.tpln.sprint.R.layout
import com.tpln.sprint.R.string
import com.tpln.sprint.bean.CompList
import com.tpln.sprint.bean.CurrentStageBean
import com.tpln.sprint.bean.FunctionList
import com.tpln.sprint.bean.GrammarInfo
import com.tpln.sprint.bean.GrammarStatusBean
import com.tpln.sprint.bean.PeriodBeanInfo
import com.tpln.sprint.bean.SprintMainListBean
import com.tpln.sprint.bean.SprintMainLockBean
import com.tpln.sprint.bean.SprintSelectStageBean
import com.tpln.sprint.bean.SprintTextbookInfo
import com.tpln.sprint.bean.SprintUpdateReturnBean
import com.tpln.sprint.bean.SprintnQuestionFeaturesListEntity
import com.tpln.sprint.bean.StudentLevelBean
import com.tpln.sprint.bean.TodayPushErrorInfo
import com.tpln.sprint.bean.TypesInfo
import com.tpln.sprint.bean.WordSetBean
import com.tpln.sprint.databinding.SprintItupoItemGrammarBinding
import com.tpln.sprint.databinding.SprintItupoItemReadWritingBinding
import com.tpln.sprint.databinding.SprintItupoItemTrainingBinding
import com.tpln.sprint.databinding.SprintMainActivityLayoutBinding
import com.tpln.sprint.databinding.SprintMainSchoolNewFragmentLayoutBinding
import com.tpln.sprint.global.GlobalVarKt
import com.tpln.sprint.global.SprintTpskvExtsKt
import com.tpln.sprint.utils.ListenWriteDialogUtils
import com.tpln.sprint.utils.SprintReadFileUtilsKt
import com.tpln.sprint.view.SprintExpirationReminderView
import com.tpln.sprint.view.dialog.SprintGrammarGameInfoDialog
import com.tpln.sprint.view.dialog.SprintLevelSelectionSchoolActivityDialog
import com.tpln.sprint.view.dialog.SprintMainSelectErrDialog
import com.tpln.sprint.view.dialog.SprintMainSelectTextBookDialog
import com.tpln.sprint.view.dialog.SprintQuestionIntroduceDialog
import com.tpln.sprint.view.dialog.SprintTrainingTipDialog
import com.tpln.sprint.view.dialog.SprintWordTargetDialog
import com.tpln.sprint.view.dialog.SprintWordTargetIncrementDialog
import com.tpln.sprint.viewmodel.SprintMainViewModel
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.dialog.LoadingDialog
import com.tpln.webview.listener.WebViewListener
import java.util.Calendar
import java.util.Objects
import java.util.TimeZone
import java.util.Map.Entry
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(name = "i突破内部主页", path = "/sprint/mainaschoolctivity")
class SprintMainSchoolActivity : UiStateActivity<SprintMainActivityLayoutBinding>, WebViewListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var SPRINT_COUNTDOWN_TIME_KEY: String
   private final var canCuse: Boolean
   private final var closeTypesInfo: String
   private final var compListSize: Int
   private final var currentStage: Int
   private final var currentUnitWordDataLearnAll: Boolean
   private final var dialogSpringGoalCount: String
   private final var firstSettingWord: Boolean
   private final var grammarGameInfoDialog: SprintGrammarGameInfoDialog?
   private final var highTarget: Int
   private final var indexAddresUrl: String
   private final var isListOpenProduceInfo: Boolean
   private final var isOpenRealQuestion: Boolean
   private final var isOwnTextBook: Boolean
   private final var isSprintTrainingHintShowed: Boolean
   private final var isTimePause: Boolean
   private final var level: Int
   private final var lexiconProvider: LexiconProvider?
   private final val loadingDialog: LoadingDialog
      private final get() {
         return this.loadingDialog$delegate.getValue() as LoadingDialog;
      }

   private final var lowTarget: Int
   private final var mPauseTime: Long
   private final var mTimeLimit: Long
   private final var mainSchoolDialog: SprintMainSelectTextBookDialog?
   private final var mainSchoolErrDialog: SprintMainSelectErrDialog?
   private final val mainViewModel: SprintMainViewModel
      private final get() {
         return this.mainViewModel$delegate.getValue() as SprintMainViewModel;
      }

   private final var minFinishSize: Long
   private final var mscreenStatusListener: ScreenStatusListener?
   private final var mselectUnit: Int
   private final var nextLink: Int
   private final var readWritingListSize: Int
   private final var reminder: Int
   private final val rlSprintMainFragmentGrammarAdapter: BaseRVSimpleAdapter<GrammarStatusBean, SprintItupoItemGrammarBinding>
      private final get() {
         return this.rlSprintMainFragmentGrammarAdapter$delegate.getValue() as BaseRVSimpleAdapter<GrammarStatusBean, SprintItupoItemGrammarBinding>;
      }

   private final var showLevelDialog: Boolean
   private final var showSettingWord: Boolean
   private final var springGoalCount: String
   private final var sprintIncrementTarget: String
   private final var sprintLevelSelectionDialog: SprintLevelSelectionSchoolActivityDialog?
   private final var sprintQuestionIntroduceDialog: SprintQuestionIntroduceDialog?
   private final val sprintReadWritingAdapter: BaseRVSimpleAdapter<FunctionList, SprintItupoItemReadWritingBinding>
      private final get() {
         return this.sprintReadWritingAdapter$delegate.getValue() as BaseRVSimpleAdapter<FunctionList, SprintItupoItemReadWritingBinding>;
      }

   private final var sprintSection: Int
   private final var sprintSelectStageBean: SprintSelectStageBean?
   private final val sprintTrainingAdapter: BaseRVSimpleAdapter<CompList, SprintItupoItemTrainingBinding>
      private final get() {
         return this.sprintTrainingAdapter$delegate.getValue() as BaseRVSimpleAdapter<CompList, SprintItupoItemTrainingBinding>;
      }

   private final var tagName: String
   private final var timingObserver: TimingObserver
   private final var todayPushErrorInfoFinishSize: Long
   private final var todayPushErrorInfoStatus: Int
   private final var todayPushErrorInfoTotal: Long
   private final var userTypeString: String
   private final var wordCtrlListen: Boolean
   private final var wordSetBean: WordSetBean?
   private final var writeCtrlListen: Boolean


   private fun addTimerObserver() {
      try {
         this.timingObserver.addObserver(this.SPRINT_COUNTDOWN_TIME_KEY, new Function0<Unit>(this) {
            final SprintMainSchoolActivity this$0;

            public final void invoke() {
            }
         });
      } catch (Exception var4) {
      }
   }

   private fun back() {
      GlobalVarKt.setSPRINT_TAG("000000");
      this.finish();
   }

   @SuppressLint(["SetTextI18n"])
   private fun getMainUiData(currentStageBean: CurrentStageBean, isEdit: Boolean) {
      var var4: LoadingDialog = this.getLoadingDialog();
      if (var4 != null) {
         var4.dismiss();
      }

      this.getMainViewModel().getMutableLiveData().postValue(new SprintMainLockBean(0, 0, 0, 0, 0, 0, 0, 127, null));
      GlobalVarKt.setSPRINT_CURRENT_MAX_UNIT((int)var1.getCurrentMaxUnit());
      var var7: SprintMainSchoolNewFragmentLayoutBinding = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome;
      this.currentStage = var1.getStage();
      this.sprintSection = var1.getSprintSection();
      GlobalVarKt.setCurrentUnitName(var1.getUnitName());
      if (!TextUtils.isEmpty(var1.getTag())) {
         GlobalVarKt.setSPRINT_TAG(var1.getTag());
      }

      GlobalVarKt.setSPRINT_UNIT(var1.getSprintUnit());
      GlobalVarKt.setMTagTeacherStatus(var1.getTagTeacherStatus());
      var var6: java.lang.String = var1.getTagTeacherStatusUrl();
      var var8: java.lang.String = var6;
      if (var6 == null) {
         var8 = "";
      }

      GlobalVarKt.setMTagTeacherStatusUrl(var8);
      var var9: java.lang.String = var1.getTagTeacherStatusTitle();
      if (var9 == null) {
         var9 = "";
      }

      GlobalVarKt.setMTagTeacherStatusTitle(var9);
      if (!var2) {
         SprintMainViewModel.getContentInfo$default(this.getMainViewModel(), 0, 1, null);
      }

      if (!var1.getListenStatus()) {
         this.writeCtrlListen = false;
      }

      this.initMainIsShow(var1.getUnitModelMark(), var2);
      var var10: RelativeLayout = var7.sprintMainFragmentRlReadWriting;
      Intrinsics.f(var7.sprintMainFragmentRlReadWriting, "sprintMainFragmentRlReadWriting");
      if (ViewKt.isVisible(var10)) {
         var var11: java.util.List = var1.getList();
         var var3: Boolean;
         if (var11 != null && !var11.isEmpty()) {
            var3 = false;
         } else {
            var3 = true;
         }

         if (!var3) {
            this.initReadWrite(var1);
         }
      }

      var var12: RelativeLayout = var7.sprintMainFragmentRlTraining;
      Intrinsics.f(var7.sprintMainFragmentRlTraining, "sprintMainFragmentRlTraining");
      if (ViewKt.isVisible(var12)) {
         var var13: TPSKV = TPSKV.INSTANCE;
         if (!SprintTpskvExtsKt.getSprintTrainingHintShowed(TPSKV.INSTANCE)) {
            SprintTPSKVExtKt.e(var13, true);
         }

         SprintTpskvExtsKt.setSprintTrainingHintShowed(var13, true);
         if (!SprintTPSKVExtKt.a(var13)) {
            SprintTPSKVExtKt.e(var13, true);
            new SprintTrainingTipDialog(this).show();
         }

         this.loadTrainingData(var1.getCompList());
      }

      this.getMainViewModel().getTodayPushErrorInfo();
      if (!SprintTpskvExtsKt.getSprintTrainingHintShowed(TPSKV.INSTANCE)) {
         this.isSprintTrainingHintShowed = true;
         this.showLevelDialog = true;
         SprintMainViewModel.getContentInfo$default(this.getMainViewModel(), 0, 1, null);
      }

      this.setLinkFinishStatus(var1.getModelStatus());
   }

   private fun getReadWritingStatus(isOpen: Boolean, status: Int): Drawable? {
      switch (var2) {
         case 1:
            if (var1) {
               return ResourceUtils.getDrawale(drawable.ensprint_itupo_listen_read_open_ic);
            }

            return ResourceUtils.getDrawale(drawable.ensprint_itupo_listen_read_colse_ic);
         case 2:
            if (var1) {
               return ResourceUtils.getDrawale(drawable.ensprint_itupo_read_writing_long_difficult_sentence_open_ic);
            }

            return ResourceUtils.getDrawale(drawable.ensprint_itupo_read_writing_long_difficult_sentence_close_ic);
         case 3:
            if (var1) {
               return ResourceUtils.getDrawale(drawable.ensprint_itupo_bs_open_ic);
            }

            return ResourceUtils.getDrawale(drawable.ensprint_itupo_bs_close_ic);
         case 4:
            if (var1) {
               return ResourceUtils.getDrawale(drawable.ensprint_itupo_listen_write_open_ic);
            }

            return ResourceUtils.getDrawale(drawable.ensprint_itupo_listen_write_close_ic);
         case 5:
            if (var1) {
               return ResourceUtils.getDrawale(drawable.ensprint_itupo_real_question_open_ic);
            }

            return ResourceUtils.getDrawale(drawable.ensprint_itupo_real_question_close_ic);
         case 6:
         default:
            return null;
         case 7:
            if (var1) {
               return ResourceUtils.getDrawale(drawable.ensprint_itupo_repeat_open_ic);
            }

            return ResourceUtils.getDrawale(drawable.ensprint_itupo_repeat_close_ic);
         case 8:
            return if (var1)
               ResourceUtils.getDrawale(drawable.ensprint_itupo_high_repeat_open_ic)
               else
               ResourceUtils.getDrawale(drawable.ensprint_itupo_high_repeat_close_ic);
      }
   }

   private fun getTimeOfTheDay(): Long {
      var var1: Calendar = Calendar.getInstance(TimeZone.getDefault());
      var1.set(11, 0);
      var1.set(12, 0);
      var1.set(13, 0);
      var1.set(14, 0);
      return var1.getTimeInMillis();
   }

   private fun goCatalogueList(name: String, id: Int, type: Int) {
      var var4: Bundle = new Bundle();
      var4.putInt("bigType", var3);
      var4.putString("SPRINTCOURSENAME", var1);
      var4.putInt("UNIT", GlobalVarKt.getSPRINT_UNIT());
      var4.putInt("SPRINTUNITID", var2);
      ARouter.getInstance().build("/sprint/catalogueList").with(var4).navigation();
   }

   private fun initGrammarStatus(grammarStatusBean: List<GrammarStatusBean>) {
      var var2: RecyclerView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentRvGrammarList;
      this.getRlSprintMainFragmentGrammarAdapter().setData(var1);
      var2.setLayoutManager(new LinearLayoutManager(this, 1, false));
      var var3: Adapter = UtilExtsKt.nullTo(var2.getAdapter(), new Function0<Adapter<?>>(var2, this) {
         final RecyclerView $this_run;
         final SprintMainSchoolActivity this$0;

         @Nullable
         public final Adapter<?> invoke() {
            return null;
         }
      }) as Adapter;
   }

   private fun initMainIsShow(munitModelMark: String, isUseusParameters: Boolean) {
      var var5: SprintMainSchoolNewFragmentLayoutBinding;
      var5 = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome;
      label161:
      if (!var2) {
         var var19: SprintSelectStageBean = this.sprintSelectStageBean;
         if (this.sprintSelectStageBean != null) {
            var var20: SprintMainListBean = CollectionsKt.i0(this.sprintSelectStageBean.getUnitList(), var19.getContentUnitIndex()) as SprintMainListBean;
            var var4: java.lang.String;
            if (var20 != null) {
               var4 = var20.getUnitModelMark();
            } else {
               var4 = null;
            }

            var1 = var4;
            if (var4 != null) {
               break label161;
            }
         }

         var1 = "00000";
      }

      label153: {
         label152: {
            var var28: RelativeLayout;
            label151: {
               label150: {
                  try {
                     var28 = var5.sprintMainFragmentRlWordBg;
                     Intrinsics.f(var5.sprintMainFragmentRlWordBg, "sprintMainFragmentRlWordBg");
                     if (var1.charAt(0) == '1') {
                        break label150;
                     }
                  } catch (Exception var18) {
                     break label152;
                  }

                  var2 = false;
                  break label151;
               }

               var2 = true;
            }

            try {
               this.visibleIf(var28, var2);
               break label153;
            } catch (Exception var17) {
            }
         }

         var var29: RelativeLayout = var5.sprintMainFragmentRlWordBg;
         Intrinsics.f(var5.sprintMainFragmentRlWordBg, "sprintMainFragmentRlWordBg");
         ViewKt.gone(var29);
      }

      label140: {
         label139: {
            var var30: RelativeLayout;
            label138: {
               label137: {
                  try {
                     var30 = var5.sprintMainFragmentRlReadWriting;
                     Intrinsics.f(var5.sprintMainFragmentRlReadWriting, "sprintMainFragmentRlReadWriting");
                     if (var1.charAt(1) == '1') {
                        break label137;
                     }
                  } catch (Exception var16) {
                     break label139;
                  }

                  var2 = false;
                  break label138;
               }

               var2 = true;
            }

            try {
               this.visibleIf(var30, var2);
               break label140;
            } catch (Exception var15) {
            }
         }

         var var31: RelativeLayout = var5.sprintMainFragmentRlReadWriting;
         Intrinsics.f(var5.sprintMainFragmentRlReadWriting, "sprintMainFragmentRlReadWriting");
         ViewKt.gone(var31);
      }

      label127: {
         label126: {
            var var32: RelativeLayout;
            label125: {
               label124: {
                  try {
                     var32 = var5.sprintMainFragmentRlListenTrain;
                     Intrinsics.f(var5.sprintMainFragmentRlListenTrain, "sprintMainFragmentRlListenTrain");
                     if (var1.charAt(2) == '1') {
                        break label124;
                     }
                  } catch (Exception var14) {
                     break label126;
                  }

                  var2 = false;
                  break label125;
               }

               var2 = true;
            }

            try {
               this.visibleIf(var32, var2);
               break label127;
            } catch (Exception var13) {
            }
         }

         var var33: RelativeLayout = var5.sprintMainFragmentRlListenTrain;
         Intrinsics.f(var5.sprintMainFragmentRlListenTrain, "sprintMainFragmentRlListenTrain");
         ViewKt.gone(var33);
      }

      label114: {
         label164: {
            var var34: RelativeLayout;
            try {
               var34 = var5.rlSprintMainFragmentWriting;
               Intrinsics.f(var5.rlSprintMainFragmentWriting, "rlSprintMainFragmentWriting");
            } catch (Exception var12) {
               break label164;
            }

            var2 = false;

            label108: {
               try {
                  if (var1.charAt(3) != '1') {
                     break label108;
                  }
               } catch (Exception var11) {
                  break label164;
               }

               var2 = true;
            }

            try {
               this.visibleIf(var34, var2);
               break label114;
            } catch (Exception var10) {
            }
         }

         var var35: RelativeLayout = var5.rlSprintMainFragmentWriting;
         Intrinsics.f(var5.rlSprintMainFragmentWriting, "rlSprintMainFragmentWriting");
         ViewKt.gone(var35);
      }

      label99: {
         label98: {
            try {
               if (var1.charAt(4) == '1') {
                  var var38: RelativeLayout = var5.rlSprintMainFragmentGrammar;
                  Intrinsics.f(var5.rlSprintMainFragmentGrammar, "rlSprintMainFragmentGrammar");
                  ViewKt.visible(var38);
                  this.getMainViewModel().getGrammarKnowledge(GlobalVarKt.getSPRINT_UNIT());
                  break label99;
               }
            } catch (Exception var9) {
               break label98;
            }

            try {
               var var37: RelativeLayout = var5.rlSprintMainFragmentGrammar;
               Intrinsics.f(var5.rlSprintMainFragmentGrammar, "rlSprintMainFragmentGrammar");
               ViewKt.gone(var37);
               break label99;
            } catch (Exception var8) {
            }
         }

         var var36: RelativeLayout = var5.rlSprintMainFragmentGrammar;
         Intrinsics.f(var5.rlSprintMainFragmentGrammar, "rlSprintMainFragmentGrammar");
         ViewKt.gone(var36);
      }

      label88: {
         label87: {
            try {
               if (var1.charAt(5) == '1') {
                  var var23: RelativeLayout = var5.sprintMainFragmentRlTraining;
                  Intrinsics.f(var5.sprintMainFragmentRlTraining, "sprintMainFragmentRlTraining");
                  ViewKt.visible(var23);
                  break label88;
               }
            } catch (Exception var7) {
               break label87;
            }

            try {
               var var22: RelativeLayout = var5.sprintMainFragmentRlTraining;
               Intrinsics.f(var5.sprintMainFragmentRlTraining, "sprintMainFragmentRlTraining");
               ViewKt.gone(var22);
               break label88;
            } catch (Exception var6) {
            }
         }

         var var21: RelativeLayout = var5.sprintMainFragmentRlTraining;
         Intrinsics.f(var5.sprintMainFragmentRlTraining, "sprintMainFragmentRlTraining");
         ViewKt.gone(var21);
      }

      this.getMainViewModel().getSpecialLockInfo(GlobalVarKt.getSPRINT_UNIT(), 1, new Function1<SprintMainLockBean, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull SprintMainLockBean var1) {
         }
      });
   }

   @JvmStatic
   fun `initObserve$lambda-0`(var0: SprintMainSchoolActivity, var1: TodayPushErrorInfo) {
      Intrinsics.g(var0, "this$0");
      var0.todayPushErrorInfoStatus = var1.getStatus();
      var0.todayPushErrorInfoTotal = var1.getTotal();
      var0.todayPushErrorInfoFinishSize = var1.getFinishSize();
      var0.minFinishSize = var1.getMinFinishSize();
      if (var0.todayPushErrorInfoStatus != 1 && var0.todayPushErrorInfoStatus != 2) {
         var var9: TextView = (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvError;
         var var5: Int = ResourceUtils.getColor(color.color_C4E0CB);
         Intrinsics.d(var5);
         var9.setTextColor(var5);
      } else {
         var var4: TextView = (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvError;
         var var3: Int = ResourceUtils.getColor(color.color_1D557D);
         Intrinsics.d(var3);
         var4.setTextColor(var3);
      }

      if (var0.todayPushErrorInfoStatus == 2) {
         var var6: RelativeLayout = (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentRlTraining;
         Intrinsics.f(var6, "binding.layoutHome.sprintMainFragmentRlTraining");
         if (ViewKt.isVisible(var6)) {
            var var7: TextView = (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintSchoolTrainingWrongHintTv;
            Intrinsics.f(var7, "binding.layoutHome.sprintSchoolTrainingWrongHintTv");
            ViewKt.visible(var7);
            var0.startCountDownTimer();
         }
      }

      if (var0.todayPushErrorInfoStatus != 0) {
         var var8: RelativeLayout = (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentRlTraining;
         Intrinsics.f(var8, "binding.layoutHome.sprintMainFragmentRlTraining");
         if (ViewKt.isVisible(var8)) {
            var0.getSprintTrainingAdapter().notifyDataSetChanged();
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: SprintMainSchoolActivity, var1: WordSetBean) {
      Intrinsics.g(var0, "this$0");
      new SprintWordTargetIncrementDialog(var0, var0.sprintIncrementTarget, var1.getMin(), var1.getMax(), false, new Function1<java.lang.String, Unit>(var0) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull java.lang.String var1) {
         }
      }, 16, null).show();
   }

   @JvmStatic
   fun `initObserve$lambda-10`(var0: SprintMainSchoolActivity, var1: CurrentStageBean) {
      Intrinsics.g(var0, "this$0");
      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvUnitLeft.setText(var1.getContentName());
      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvUnit.setText(var1.getUnitName());
      Intrinsics.f(var1, "it");
      var0.getMainUiData(var1, true);
   }

   @JvmStatic
   fun `initObserve$lambda-11`(var0: SprintMainSchoolActivity, var1: CurrentStageBean) {
      Intrinsics.g(var0, "this$0");
      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvUnitLeft.setText(var1.getContentName());
      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvUnit.setText(var1.getUnitName());
      if (!TextUtils.isEmpty(var1.getTagName())) {
         var0.tagName = var1.getTagName();
      }

      Intrinsics.f(var1, "it");
      var0.getMainUiData(var1, true);
      if (SprintReadFileUtilsKt.isNeedUploadData()) {
         var0.getMainViewModel().getSprintListenInsert();
      }

      var0.getMainViewModel().queryStudentSprintInfoFromSchool();
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: SprintMainSchoolActivity, var1: SprintSelectStageBean) {
      Intrinsics.g(var0, "this$0");
      var0.sprintSelectStageBean = var1;
      if (var1 != null) {
         if (!var0.isSprintTrainingHintShowed) {
            var0.showLevelSelectionDialog(var1);
         } else {
            var0.isSprintTrainingHintShowed = false;
            var var2: java.util.Iterator = var1.getUnitList().iterator();

            while (var2.hasNext()) {
               var var3: Int = (var2.next() as SprintMainListBean).getContentType();
               if (var3 != null && var3 == 5) {
                  var0.isSprintTrainingHintShowed = true;
               }
            }

            if (var0.isSprintTrainingHintShowed) {
               var0.isSprintTrainingHintShowed = false;
               SprintTpskvExtsKt.setSprintTrainingHintShowed(TPSKV.INSTANCE, true);
               var var4: Toast = Toast.makeText(var0, ResourceUtils.getString(string.sprint_training_new_add_hint), 1);
               var4.setGravity(80, 0, 300);
               var4.show();
               var0.showLevelSelectionDialog(var1);
            }
         }

         var0.isSprintTrainingHintShowed = false;
      }
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: SprintMainSchoolActivity, var1: java.lang.String) {
      Intrinsics.g(var0, "this$0");
      var0.isOwnTextBook = false;
      var0.getMainViewModel().getCurrentStageDemo(new Function1<java.lang.Long, Unit>(var0) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(long var1) {
         }
      });
   }

   @JvmStatic
   fun `initObserve$lambda-16`(var0: SprintMainSchoolActivity, var1: CurrentStageBean) {
      Intrinsics.g(var0, "this$0");
      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvUnitLeft.setText(var1.getContentName());
      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvUnit.setText(var1.getUnitName());
      Intrinsics.f(var1, "it");
      var0.getMainUiData(var1, true);
   }

   @JvmStatic
   fun `initObserve$lambda-18`(var0: SprintMainSchoolActivity, var1: SprintSelectStageBean) {
      Intrinsics.g(var0, "this$0");
      var var3: SprintSelectStageBean = var0.sprintSelectStageBean;
      if (var0.sprintSelectStageBean != null) {
         var0.sprintSelectStageBean.setUnitList(var1.getUnitList());
         var3.setContentUnitIndex(var1.getContentUnitIndex());
         if (var0.sprintLevelSelectionDialog == null) {
            var0.showLevelSelectionDialog(var3);
         } else {
            var var2: Boolean = true;
            if (var0.sprintLevelSelectionDialog == null || !var0.sprintLevelSelectionDialog.isShowing()) {
               var2 = false;
            }

            if (var2) {
               var3.setStatus(var0.todayPushErrorInfoStatus);
               if (var0.sprintLevelSelectionDialog != null) {
                  var0.sprintLevelSelectionDialog.refreshData(var3);
               }
            } else {
               var0.showLevelSelectionDialog(var3);
            }
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-19`(var0: SprintUpdateReturnBean) {
      SprintReadFileUtilsKt.sprintClearSKVReadLog();
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: SprintMainSchoolActivity, var1: Any) {
      Intrinsics.g(var0, "this$0");
      var0.getMainViewModel().queryStudentSprintInfoFromSchool();
   }

   @JvmStatic
   fun `initObserve$lambda-22`(var0: SprintMainSchoolActivity, var1: WordSetBean) {
      Intrinsics.g(var0, "this$0");
      var0.level = var1.getLevel();
      var0.springGoalCount = java.lang.String.valueOf(var1.getGoalCount());
      var0.dialogSpringGoalCount = java.lang.String.valueOf(var1.getEsTarget());
      var0.nextLink = var1.getCheckState();
      var0.reminder = var1.getReminder();
      var0.lowTarget = var1.getLowTarget();
      var0.highTarget = var1.getHighTarget();
      var0.sprintIncrementTarget = java.lang.String.valueOf(var1.getIncrementTarget());
      var0.wordSetBean = var1;
      if (var1.getGoalCount() == -1L) {
         var var22: SprintExpirationReminderView = (var0.getBinding() as SprintMainActivityLayoutBinding).SprintExpirationReminder;
         Intrinsics.f(var22, "binding.SprintExpirationReminder");
         if (!ViewKt.isVisible(var22)) {
            new SprintWordTargetDialog(var0, var1.getLowTarget(), var1.getHighTarget(), new Function1<java.lang.String, Unit>(var0) {
               final SprintMainSchoolActivity this$0;

               public final void invoke(@NotNull java.lang.String var1) {
               }
            }).show();
         }
      } else {
         var0.indexAddresUrl = var1.getIndexAddres();
         var var5: SprintMainSchoolNewFragmentLayoutBinding = (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome;
         (ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider).showLearnClockDialog(false);
         var var3: ConstraintLayout = var5.sprintMainFragmentScrollData;
         Intrinsics.f(var5.sprintMainFragmentScrollData, "sprintMainFragmentScrollData");
         ViewKt.visible(var3);
         var5.progressbar.setMax((int)var1.getTotalWordCount());
         var5.progressbar.setProgress((int)var1.getAlreadyLearn());
         if (!TextUtils.isEmpty(var0.tagName)) {
            var var6: java.lang.String = var0.tagName;
            var var37: MatchResult = Regex.find$default(new Regex("（(.*?)）"), var6, 0, 2, null);
            var var12: java.lang.String = null;
            if (var37 != null) {
               var var38: java.util.List = var37.getGroupValues();
               var12 = null;
               if (var38 != null) {
                  var12 = var38.get(1) as java.lang.String;
               }
            }

            if (!TextUtils.isEmpty(var12)) {
               var5.wordTotalTv.setText(var12);
            } else {
               var5.wordTotalTv.setText(var0.tagName);
            }
         }

         var var13: TextView = var5.wordTotalTv;
         var var23: StringBuilder = new StringBuilder();
         var23.append(": ");
         var23.append(var1.getAlreadyLearn());
         var23.append('/');
         var23.append(var1.getTotalWordCount());
         var13.append(var23.toString());
         if (var1.getReminder() == 4) {
            var var7: RelativeLayout = var5.reviewRL;
            Intrinsics.f(var5.reviewRL, "reviewRL");
            ViewKt.gone(var7);
            var var8: RelativeLayout = var5.needLearnRL;
            Intrinsics.f(var5.needLearnRL, "needLearnRL");
            ViewKt.gone(var8);
            var var9: RelativeLayout = var5.wordOptimizeIncrementGoRl;
            Intrinsics.f(var5.wordOptimizeIncrementGoRl, "wordOptimizeIncrementGoRl");
            ViewKt.gone(var9);
            var var10: TextView = var5.allFinishWordTv;
            Intrinsics.f(var5.allFinishWordTv, "allFinishWordTv");
            ViewKt.visible(var10);
            if (!SprintTPSKVExtKt.c(TPSKV.INSTANCE)) {
               ListenWriteDialogUtils.Companion.showWordAllFinishedDialog(var0, <unrepresentable>.INSTANCE);
            }
         } else {
            var var14: RelativeLayout = var5.wordOptimizeIncrementGoRl;
            Intrinsics.f(var5.wordOptimizeIncrementGoRl, "wordOptimizeIncrementGoRl");
            ViewKt.visible(var14);
            var var15: RelativeLayout = var5.reviewRL;
            Intrinsics.f(var5.reviewRL, "reviewRL");
            ViewKt.visible(var15);
            var var16: RelativeLayout = var5.needLearnRL;
            Intrinsics.f(var5.needLearnRL, "needLearnRL");
            ViewKt.visible(var16);
            var var17: TextView = var5.allFinishWordTv;
            Intrinsics.f(var5.allFinishWordTv, "allFinishWordTv");
            ViewKt.gone(var17);
            var var24: TextView = var5.needLearnWordTv;
            var var18: Resources = var0.getResources();
            var var2: Int = string.sprint_word_num;
            var24.setText(
               var18.getString(
                  string.sprint_word_num,
                  new Object[]{java.lang.String.valueOf(var1.getReviewWordCount()), java.lang.String.valueOf(var1.getReviewWordTotalCount())}
               )
            );
            var var19: TPSKV = TPSKV.INSTANCE;
            if (!TextUtils.isEmpty(TPSKV.INSTANCE.getProductType()) && Intrinsics.b(var19.getProductType(), "106")) {
               var5.needReviewWordTv.setText(var0.getResources().getString(string.sprint_word_num_total, new Object[]{var0.springGoalCount}));
            } else {
               var5.needReviewWordTv
                  .setText(var0.getResources().getString(var2, new Object[]{java.lang.String.valueOf(var1.getTodayLearnCount()), var0.springGoalCount}));
            }

            if (var1.getStageAlreadyLearn() >= var1.getStageTotalWordCount()
               && var1.getReviewWordCount() >= var1.getReviewWordTotalCount()
               && var1.getTodayLearnCount() >= var1.getGoalCount()) {
               var var25: TextView = var5.wordOptimizeIncrementGoTv;
               Intrinsics.f(var5.wordOptimizeIncrementGoTv, "wordOptimizeIncrementGoTv");
               ViewKt.visible(var25);
               var var26: ImageView = var5.wordOptimizeIncrementGoIv;
               Intrinsics.f(var5.wordOptimizeIncrementGoIv, "wordOptimizeIncrementGoIv");
               ViewKt.gone(var26);
            }

            if (var1.getStageAlreadyLearn() <= var1.getStageTotalWordCount()
               && var1.getReviewWordCount() >= var1.getReviewWordTotalCount()
               && var1.getTodayLearnCount() >= var1.getGoalCount()
               && var1.getTodayLearnCount() > 0L
               && var1.getGoalCount() > 0L) {
               var5.needLearnWordIncrementTv
                  .setText(
                     var0.getResources()
                        .getString(
                           var2, new Object[]{java.lang.String.valueOf(var1.getReviewWordCount()), java.lang.String.valueOf(var1.getReviewWordTotalCount())}
                        )
                  );
               var5.needReviewWordIncrementTv
                  .setText(
                     var0.getResources()
                        .getString(var2, new Object[]{java.lang.String.valueOf(var1.getTodayLearnCount()), java.lang.String.valueOf(var1.getGoalCount())})
                  );
               var var27: TextView = var5.sprintMainFragmentTvDailyPractice;
               Intrinsics.f(var5.sprintMainFragmentTvDailyPractice, "sprintMainFragmentTvDailyPractice");
               ViewKt.gone(var27);
               var var28: LinearLayout = var5.wordOptimizeLL;
               Intrinsics.f(var5.wordOptimizeLL, "wordOptimizeLL");
               ViewKt.gone(var28);
               var var29: LinearLayout = var5.wordOptimizeIncrementLL;
               Intrinsics.f(var5.wordOptimizeIncrementLL, "wordOptimizeIncrementLL");
               ViewKt.visible(var29);
               if (!SprintTpskvExtsKt.getIncrementGuideViewShowed(var19)) {
                  SprintTpskvExtsKt.setIncrementGuideViewShowed(var19, true);
                  var var30: ImageView = var5.ensprintIncrementTargetGuideIv;
                  Intrinsics.f(var5.ensprintIncrementTargetGuideIv, "ensprintIncrementTargetGuideIv");
                  ViewKt.visible(var30);
                  ViewKt.clickDelay$default(var5.ensprintIncrementTargetGuideIv, new Function1<ImageView, Unit>(var5) {
                     final SprintMainSchoolNewFragmentLayoutBinding $this_run;

                     public final void invoke(@NotNull ImageView var1) {
                     }
                  }, 0, 0, false, 14, null);
               }

               if (var1.getIncrementTarget() > 0) {
                  var var31: RelativeLayout = var5.wordOptimizeIncrementRl;
                  Intrinsics.f(var5.wordOptimizeIncrementRl, "wordOptimizeIncrementRl");
                  ViewKt.gone(var31);
                  var var32: RelativeLayout = var5.wordOptimizeIncrementFinishRl;
                  Intrinsics.f(var5.wordOptimizeIncrementFinishRl, "wordOptimizeIncrementFinishRl");
                  ViewKt.visible(var32);
                  if (var1.getTodayIncrementCount() >= var1.getIncrementTarget()) {
                     var var33: ImageView = var5.wordOptimizeIncrementFinishIv;
                     Intrinsics.f(var5.wordOptimizeIncrementFinishIv, "wordOptimizeIncrementFinishIv");
                     ViewKt.visible(var33);
                     if (var1.getIncrementTarget() >= 50) {
                        var var34: TextView = var5.wordOptimizeIncrementGoTv;
                        Intrinsics.f(var5.wordOptimizeIncrementGoTv, "wordOptimizeIncrementGoTv");
                        ViewKt.visible(var34);
                        var var35: ImageView = var5.wordOptimizeIncrementGoIv;
                        Intrinsics.f(var5.wordOptimizeIncrementGoIv, "wordOptimizeIncrementGoIv");
                        ViewKt.gone(var35);
                     }

                     SprintTPSKVExtKt.d(var19, java.lang.String.valueOf(var0.getTimeOfTheDay()));
                  } else {
                     var5.wordOptimizeIncrementFinishRl.setEnabled(true);
                     var var20: ImageView = var5.wordOptimizeIncrementFinishIv;
                     Intrinsics.f(var5.wordOptimizeIncrementFinishIv, "wordOptimizeIncrementFinishIv");
                     ViewKt.gone(var20);
                  }

                  var5.wordOptimizeIncrementFinishNumTv.setText(java.lang.String.valueOf(var1.getTodayIncrementCount()));
                  var var36: TextView = var5.wordOptimizeIncrementFinishSumTv;
                  var var21: StringBuilder = new StringBuilder();
                  var21.append('/');
                  var21.append(var1.getIncrementTarget());
                  var36.setText(var21.toString());
               }
            }

            if (var1.getStageAlreadyLearn() < var1.getStageTotalWordCount() && var1.getTotalWordCount() <= var1.getAlreadyLearn()) {
               var0.currentUnitWordDataLearnAll = true;
               var0.getMainViewModel().getTypesInfo();
            }
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-24`(var0: SprintMainSchoolActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var3: java.lang.Boolean = (var1 as Success).getData() as java.lang.Boolean;
         if (var3 != null) {
            var var2: Boolean = var3;
            var0.canCuse = var2;
            if (!var2) {
               var0.toastSchool(ResourceUtils.getString(string.tp_sprint_word_toast_no_check));
            } else {
               var var4: Bundle = new Bundle();
               var4.putInt("unit", GlobalVarKt.getSPRINT_CURRENT_MAX_UNIT());
               var4.putBoolean("music", SprintTpskvExtsKt.getWordMusicState(TPSKV.INSTANCE));
               var4.putInt("nextLink", var0.nextLink);
               var4.putString("tag", GlobalVarKt.getSPRINT_TAG());
               ARouter.getInstance().build("/exam/Word_Training_Loading").with(var4).navigation();
            }
         }
      } else if (var1 is Error) {
         var0.toastSchool((var1 as Error).getMessage());
      }
   }

   @JvmStatic
   fun `initObserve$lambda-25`(var0: SprintMainSchoolActivity, var1: StudentLevelBean) {
      Intrinsics.g(var0, "this$0");
      if (var0.showSettingWord) {
         var0.showSettingWord = false;
         if (var1 != null) {
            if (var0.firstSettingWord) {
               var0.firstSettingWord = false;
            } else {
               var0.toastSchool(ResourceUtils.getString(string.tp_sprint_set_sucess_tips));
            }
         }

         var0.getMainViewModel().getCurrentStage(1, new Function1<java.lang.Long, Unit>(var0) {
            final SprintMainSchoolActivity this$0;

            public final void invoke(@Nullable java.lang.Long var1) {
            }
         });
         var0.getMainViewModel().queryStudentSprintInfoFromSchool();
      }
   }

   @JvmStatic
   fun `initObserve$lambda-26`(var0: SprintMainSchoolActivity, var1: java.util.List) {
      Intrinsics.g(var0, "this$0");
      if (var0.isOpenRealQuestion) {
         var var2: Bundle = new Bundle();
         var2.putString("json", JsonUtil.INSTANCE.toJson(new PeriodBeanInfo(var1)));
         var2.putString("requestTag", "oldexam");
         var2.putString("title", ResourceUtils.getString(string.tp_sprint_title_real_question));
         var2.putString("showtitle", ResourceUtils.getString(string.tp_sprint_choose_topic_error4));
         ARouter.getInstance().build("/realexam/enter").with(var2).navigation();
         var0.isOpenRealQuestion = false;
      }
   }

   @JvmStatic
   fun `initObserve$lambda-28`(var0: SprintMainSchoolActivity, var1: SprintnQuestionFeaturesListEntity) {
      Intrinsics.g(var0, "this$0");
      var var3: java.util.List;
      if (var1 != null) {
         var3 = var1.getIntroduceList();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var var2: Boolean = true;
         if (var0.sprintQuestionIntroduceDialog == null || !var0.sprintQuestionIntroduceDialog.isShowing()) {
            var2 = false;
         }

         if (var2 && var0.sprintQuestionIntroduceDialog != null) {
            var0.sprintQuestionIntroduceDialog.dismiss();
         }

         var var4: SprintQuestionIntroduceDialog = new SprintQuestionIntroduceDialog(var0, var1.getIntroduceList());
         var0.sprintQuestionIntroduceDialog = var4;
         if (var0.isListOpenProduceInfo) {
            var4.setBtnClick(new Function0<Unit>(var0) {
               final SprintMainSchoolActivity this$0;

               public final void invoke() {
               }
            });
         }

         var4.show();
      }
   }

   @JvmStatic
   fun `initObserve$lambda-29`(var0: Any) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: SprintMainSchoolActivity, var1: Any) {
      Intrinsics.g(var0, "this$0");
      var1 = (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintSchoolNetErrorLl;
      Intrinsics.f(var1, "binding.layoutHome.sprintSchoolNetErrorLl");
      ViewKt.gone(var1);
      var0.getMainViewModel().getCurrentStage(1, new Function1<java.lang.Long, Unit>(var0) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@Nullable java.lang.Long var1) {
         }
      });
      if (var0.mainSchoolDialog != null) {
         var0.mainSchoolDialog.dismiss();
      }
   }

   @JvmStatic
   fun `initObserve$lambda-30`(var0: SprintMainSchoolActivity, var1: java.util.List) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.f(var1, "it");
      var0.initGrammarStatus(var1);
   }

   @JvmStatic
   fun `initObserve$lambda-32`(var0: SprintMainSchoolActivity, var1: GrammarInfo) {
      Intrinsics.g(var0, "this$0");
      var var2: Boolean = true;
      if (var0.grammarGameInfoDialog == null || !var0.grammarGameInfoDialog.isShowing()) {
         var2 = false;
      }

      if (var2 && var0.grammarGameInfoDialog != null) {
         var0.grammarGameInfoDialog.dismiss();
      }

      var var6: java.lang.String = ResourceUtils.getString(string.sprint_unit_grammar_explain);
      if (var6 != null) {
         var var4: SprintGrammarGameInfoDialog = new SprintGrammarGameInfoDialog(var0, var1.getKitsContentVOList(), var6, new Function0<Unit>(var1) {
            final GrammarInfo $it;

            public final void invoke() {
            }
         });
         var0.grammarGameInfoDialog = var4;
         var4.show();
      }
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: SprintMainSchoolActivity, var1: SprintTextbookInfo) {
      Intrinsics.g(var0, "this$0");
      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.errView.setVisibility(8);
      var var4: SprintExpirationReminderView = (var0.getBinding() as SprintMainActivityLayoutBinding).SprintExpirationReminder;
      Intrinsics.f(var4, "binding.SprintExpirationReminder");
      if (!ViewKt.isVisible(var4)) {
         var var2: Boolean;
         if (var0.mainSchoolDialog != null && var0.mainSchoolDialog.isShowing()) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         if (!var2) {
            var var12: java.util.List = var1.getTypesInfoList();
            var var13: SprintMainSelectTextBookDialog;
            if (var12 != null) {
               var12.add(0, new TypesInfo("-1", "请选择教材", null, 0, 0, null, null, 0, 0, false, 1020, null));
               var13 = new SprintMainSelectTextBookDialog(
                  var0, var12, var0.isOwnTextBook, var0.currentUnitWordDataLearnAll, new Function1<Integer, Unit>(var0, var12) {
                     final java.util.List<TypesInfo> $this_run;
                     final SprintMainSchoolActivity this$0;

                     public final void invoke(int var1) {
                     }
                  }
               );
            } else {
               var13 = null;
            }

            var0.mainSchoolDialog = var13;
            var0.currentUnitWordDataLearnAll = false;
         }

         var var6: java.util.List = var1.getTypesInfoList();
         if (var6 != null) {
            var2 = var6.size();
         } else {
            var2 = 0;
         }

         if (var2 > 0) {
            var var10: Boolean;
            if (var0.mainSchoolDialog != null && var0.mainSchoolDialog.isShowing()) {
               var10 = true;
            } else {
               var10 = false;
            }

            if (!var10) {
               var var8: SprintExpirationReminderView = (var0.getBinding() as SprintMainActivityLayoutBinding).SprintExpirationReminder;
               Intrinsics.f(var8, "binding.SprintExpirationReminder");
               if (!ViewKt.isVisible(var8) && var0.mainSchoolDialog != null) {
                  var0.mainSchoolDialog.show();
               }
            }
         } else {
            var0.getMainViewModel().queryStudentSprintInfoFromSchool();
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: SprintMainSchoolActivity, var1: java.lang.String) {
      Intrinsics.g(var0, "this$0");
      var var2: LoadingDialog = var0.getLoadingDialog();
      if (var2 != null) {
         var2.dismiss();
      }

      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.errView.setVisibility(8);
      if (Intrinsics.b(var1, "GETCONTEN_TUNIT_LIVEDATA")) {
         var0.toastSchool(ResourceUtils.getString(string.sprint_main_school_selection_no_data_dec));
      }
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: SprintMainSchoolActivity, var1: java.lang.String) {
      Intrinsics.g(var0, "this$0");
      var var2: SprintMainSelectErrDialog = (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.errView;
      Intrinsics.f(var1, "errMsg");
      var2.setErrCode(1081, var1);
      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.errView.setVisibility(0);
   }

   @JvmStatic
   fun `initObserve$lambda-9`(var0: SprintMainSchoolActivity, var1: java.lang.String) {
      Intrinsics.g(var0, "this$0");
      var var2: SprintMainSelectErrDialog = (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.errView;
      Intrinsics.f(var1, "errMsg");
      var2.setErrCode(1082, var1);
      (var0.getBinding() as SprintMainActivityLayoutBinding).layoutHome.errView.setVisibility(0);
   }

   private fun initReadWrite(currentStageBean: CurrentStageBean) {
      var var4: RecyclerView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentRvReadWritingList;
      var var3: java.util.List = var1.getList();
      var var2: Boolean;
      if (var3 != null && !var3.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         this.readWritingListSize = var1.getList().size() - 1;
         GlobalVarKt.setFunctionIdList(var1.getList());
         this.getSprintReadWritingAdapter().setData(GlobalVarKt.getFunctionIdList());
         var4.setLayoutManager(new LinearLayoutManager(this, 0, false));
         UtilExtsKt.nullTo(var4.getAdapter(), new Function0<Adapter<?>>(var4, this) {
            final RecyclerView $this_run;
            final SprintMainSchoolActivity this$0;

            @Nullable
            public final Adapter<?> invoke() {
               return null;
            }
         });
      }
   }

   private fun loadTrainingData(compList: List<CompList>) {
      var var2: Boolean;
      if (var1 != null && !var1.isEmpty()) {
         var2 = 0;
      } else {
         var2 = 1;
      }

      if (!var2) {
         var var3: RelativeLayout = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentRlReadWriting;
         Intrinsics.f(var3, "binding.layoutHome.sprintMainFragmentRlReadWriting");
         ViewKt.gone(var3);
         var3 = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentRlTraining;
         Intrinsics.f(var3, "binding.layoutHome.sprintMainFragmentRlTraining");
         ViewKt.visible(var3);
         var var13: RecyclerView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentRvTrainingData;
         Intrinsics.f(var13, "binding.layoutHome.sprin…ainFragmentRvTrainingData");
         ViewKt.visible(var13);
         var var14: RecyclerView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentRvTrainingData;
         var14.setLayoutManager(new LinearLayoutManager(this));
         var2 = var1.size();
         this.compListSize = var2;
         if (var2 > 3) {
            var var4: ImageView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentIvTrainingBg;
            Intrinsics.f(var4, "binding.layoutHome.sprintMainFragmentIvTrainingBg");
            ViewKt.gone(var4);
         } else {
            var var15: ImageView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentIvTrainingBg;
            Intrinsics.f(var15, "binding.layoutHome.sprintMainFragmentIvTrainingBg");
            ViewKt.visible(var15);
         }

         if (this.compListSize == 1) {
            var var16: LayoutParams = var14.getLayoutParams();
            Objects.requireNonNull(var16, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            var var5: MarginLayoutParams = var16 as MarginLayoutParams;
            var2 = (var16 as MarginLayoutParams).leftMargin;
            var var17: Int = ResourceUtils.getDimens(dimen.dp_15);
            Intrinsics.d(var17);
            var5.setMargins(var2, var17, var5.rightMargin, var5.bottomMargin);
            var14.setLayoutParams(var5);
         } else {
            var var18: LayoutParams = var14.getLayoutParams();
            Objects.requireNonNull(var18, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            var var19: MarginLayoutParams = var18 as MarginLayoutParams;
            var2 = (var18 as MarginLayoutParams).leftMargin;
            var var20: Int = ResourceUtils.getDimens(dimen.dp_10);
            Intrinsics.d(var20);
            var19.setMargins(var2, var20, var19.rightMargin, var19.bottomMargin);
            var14.setLayoutParams(var19);
         }

         this.getSprintTrainingAdapter().setData(var1);
         var var6: Adapter = UtilExtsKt.nullTo(var14.getAdapter(), new Function0<Adapter<?>>(var14, this) {
            final RecyclerView $this_run;
            final SprintMainSchoolActivity this$0;

            @Nullable
            public final Adapter<?> invoke() {
               return null;
            }
         }) as Adapter;
      } else {
         var var7: RecyclerView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentRvTrainingData;
         Intrinsics.f(var7, "binding.layoutHome.sprin…ainFragmentRvTrainingData");
         ViewKt.gone(var7);
         var var8: ImageView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentIvTrainingBg;
         Intrinsics.f(var8, "binding.layoutHome.sprintMainFragmentIvTrainingBg");
         ViewKt.visible(var8);
      }
   }

   private fun openWordMilestoneDetails(selectType: Int) {
      var var2: Bundle = new Bundle();
      var2.putLong("isFromEnSprintReadDay", this.getTimeOfTheDay());
      var2.putBoolean("isFromEnSprint", true);
      var2.putInt("isFromEnSprintType", var1);
      ARouter.getInstance().build("/exam/milestone_details").with(var2).navigation();
   }

   private fun setLinkFinishStatus(modelStatus: Map<String, Int>?) {
      if (var1 != null) {
         for (Entry var4 : var1.entrySet()) {
            var var5: java.lang.String = var4.getKey() as java.lang.String;
            switch (var5.hashCode()) {
               case 50:
                  if (var5.equals("2")) {
                     var var22: Int = (var4.getValue() as java.lang.Number).intValue();
                     if (var22 != 1) {
                        if (var22 != 2) {
                           if (var22 != 3) {
                              if (var22 == 4) {
                                 var22 = id.tv_read_finish_status;
                                 (this._$_findCachedViewById(id.tv_read_finish_status) as TextView).setVisibility(0);
                                 (this._$_findCachedViewById(var22) as TextView)
                                    .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_learning_status));
                                 (this._$_findCachedViewById(var22) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_no));
                              }
                           } else {
                              (this._$_findCachedViewById(id.tv_read_finish_status) as TextView).setVisibility(4);
                           }
                        } else {
                           var22 = id.tv_read_finish_status;
                           (this._$_findCachedViewById(id.tv_read_finish_status) as TextView).setVisibility(0);
                           (this._$_findCachedViewById(var22) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_doing));
                           (this._$_findCachedViewById(var22) as TextView)
                              .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_learning_status));
                        }
                     } else {
                        var22 = id.tv_read_finish_status;
                        (this._$_findCachedViewById(id.tv_read_finish_status) as TextView).setVisibility(0);
                        (this._$_findCachedViewById(var22) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_ok));
                        (this._$_findCachedViewById(var22) as TextView).setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_finish_status));
                     }
                  }
                  break;
               case 51:
                  if (var5.equals("3")) {
                     var var18: Int = (var4.getValue() as java.lang.Number).intValue();
                     if (var18 != 1) {
                        if (var18 != 2) {
                           if (var18 != 3) {
                              if (var18 == 4) {
                                 var18 = id.tv_listen_finish_status;
                                 (this._$_findCachedViewById(id.tv_listen_finish_status) as TextView).setVisibility(0);
                                 (this._$_findCachedViewById(var18) as TextView)
                                    .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_learning_status));
                                 (this._$_findCachedViewById(var18) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_no));
                              }
                           } else {
                              (this._$_findCachedViewById(id.tv_listen_finish_status) as TextView).setVisibility(4);
                           }
                        } else {
                           var18 = id.tv_listen_finish_status;
                           (this._$_findCachedViewById(id.tv_listen_finish_status) as TextView).setVisibility(0);
                           (this._$_findCachedViewById(var18) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_doing));
                           (this._$_findCachedViewById(var18) as TextView)
                              .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_learning_status));
                        }
                     } else {
                        var18 = id.tv_listen_finish_status;
                        (this._$_findCachedViewById(id.tv_listen_finish_status) as TextView).setVisibility(0);
                        (this._$_findCachedViewById(var18) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_ok));
                        (this._$_findCachedViewById(var18) as TextView).setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_finish_status));
                     }
                  }
                  break;
               case 52:
                  if (var5.equals("4")) {
                     var var14: Int = (var4.getValue() as java.lang.Number).intValue();
                     if (var14 != 1) {
                        if (var14 != 2) {
                           if (var14 != 3) {
                              if (var14 == 4) {
                                 var14 = id.tv_skill_finish_status;
                                 (this._$_findCachedViewById(id.tv_skill_finish_status) as TextView).setVisibility(0);
                                 (this._$_findCachedViewById(var14) as TextView)
                                    .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_no_learn_status));
                                 (this._$_findCachedViewById(var14) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_no));
                              }
                           } else {
                              (this._$_findCachedViewById(id.tv_skill_finish_status) as TextView).setVisibility(4);
                           }
                        } else {
                           var14 = id.tv_skill_finish_status;
                           (this._$_findCachedViewById(id.tv_skill_finish_status) as TextView).setVisibility(0);
                           (this._$_findCachedViewById(var14) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_doing));
                           (this._$_findCachedViewById(var14) as TextView)
                              .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_learning_status));
                        }
                     } else {
                        var14 = id.tv_skill_finish_status;
                        (this._$_findCachedViewById(id.tv_skill_finish_status) as TextView).setVisibility(0);
                        (this._$_findCachedViewById(var14) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_ok));
                        (this._$_findCachedViewById(var14) as TextView).setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_finish_status));
                     }
                  }
                  break;
               case 53:
                  if (var5.equals("5")) {
                     var var10: Int = (var4.getValue() as java.lang.Number).intValue();
                     if (var10 != 1) {
                        if (var10 != 2) {
                           if (var10 != 3) {
                              if (var10 == 4) {
                                 var10 = id.tv_listen_finish_write_status;
                                 (this._$_findCachedViewById(id.tv_listen_finish_write_status) as TextView).setVisibility(0);
                                 (this._$_findCachedViewById(var10) as TextView)
                                    .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_no_learn_status));
                                 (this._$_findCachedViewById(var10) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_no));
                              }
                           } else {
                              (this._$_findCachedViewById(id.tv_listen_finish_write_status) as TextView).setVisibility(4);
                           }
                        } else {
                           var10 = id.tv_listen_finish_write_status;
                           (this._$_findCachedViewById(id.tv_listen_finish_write_status) as TextView).setVisibility(0);
                           (this._$_findCachedViewById(var10) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_doing));
                           (this._$_findCachedViewById(var10) as TextView)
                              .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_learning_status));
                        }
                     } else {
                        var10 = id.tv_listen_finish_write_status;
                        (this._$_findCachedViewById(id.tv_listen_finish_write_status) as TextView).setVisibility(0);
                        (this._$_findCachedViewById(var10) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_ok));
                        (this._$_findCachedViewById(var10) as TextView).setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_finish_status));
                     }
                  }
                  break;
               case 54:
                  if (var5.equals("6")) {
                     var var6: Int = (var4.getValue() as java.lang.Number).intValue();
                     if (var6 != 1) {
                        if (var6 != 2) {
                           if (var6 != 3) {
                              if (var6 == 4) {
                                 var6 = id.tv_listen_finish_grammar_status;
                                 (this._$_findCachedViewById(id.tv_listen_finish_grammar_status) as TextView).setVisibility(0);
                                 (this._$_findCachedViewById(var6) as TextView)
                                    .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_no_learn_status));
                                 (this._$_findCachedViewById(var6) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_no));
                              }
                           } else {
                              (this._$_findCachedViewById(id.tv_listen_finish_grammar_status) as TextView).setVisibility(4);
                           }
                        } else {
                           var6 = id.tv_listen_finish_grammar_status;
                           (this._$_findCachedViewById(id.tv_listen_finish_grammar_status) as TextView).setVisibility(0);
                           (this._$_findCachedViewById(var6) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_doing));
                           (this._$_findCachedViewById(var6) as TextView)
                              .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_learning_status));
                        }
                     } else {
                        var6 = id.tv_listen_finish_grammar_status;
                        (this._$_findCachedViewById(id.tv_listen_finish_grammar_status) as TextView).setVisibility(0);
                        (this._$_findCachedViewById(var6) as TextView).setText(ResourceUtils.getString(string.sprint_main_status_ok));
                        (this._$_findCachedViewById(var6) as TextView).setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_finish_status));
                     }
                  }
                  break;
               case 55:
                  if (var5.equals("7")) {
                     var var2: Int = (var4.getValue() as java.lang.Number).intValue();
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3) {
                              if (var2 == 4) {
                                 (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvTrainingStatus.setVisibility(0);
                                 (this.getBinding() as SprintMainActivityLayoutBinding)
                                    .layoutHome
                                    .sprintMainFragmentTvTrainingStatus
                                    .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_no_learn_status));
                                 (this.getBinding() as SprintMainActivityLayoutBinding)
                                    .layoutHome
                                    .sprintMainFragmentTvTrainingStatus
                                    .setText(ResourceUtils.getString(string.sprint_main_status_no));
                              }
                           } else {
                              (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvTrainingStatus.setVisibility(4);
                           }
                        } else {
                           (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvTrainingStatus.setVisibility(0);
                           (this.getBinding() as SprintMainActivityLayoutBinding)
                              .layoutHome
                              .sprintMainFragmentTvTrainingStatus
                              .setText(ResourceUtils.getString(string.sprint_main_status_doing));
                           (this.getBinding() as SprintMainActivityLayoutBinding)
                              .layoutHome
                              .sprintMainFragmentTvTrainingStatus
                              .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_learning_status));
                        }
                     } else {
                        (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvTrainingStatus.setVisibility(0);
                        (this.getBinding() as SprintMainActivityLayoutBinding)
                           .layoutHome
                           .sprintMainFragmentTvTrainingStatus
                           .setText(ResourceUtils.getString(string.sprint_main_status_ok));
                        (this.getBinding() as SprintMainActivityLayoutBinding)
                           .layoutHome
                           .sprintMainFragmentTvTrainingStatus
                           .setBackground(ResourceUtils.getDrawale(drawable.bg_radius_6_new_home_finish_status));
                     }
                  }
               default:
            }
         }
      }
   }

   private fun showDialogRenewal(code: Long?) {
      if (var1 != null && var1 == 30001L || var1 != null && var1 == 30002L) {
         var var2: SprintExpirationReminderView = (this.getBinding() as SprintMainActivityLayoutBinding).SprintExpirationReminder;
         var2.bindData(<unrepresentable>.INSTANCE);
         Intrinsics.f(var2, "");
         ViewKt.visible(var2);
         if (this.mainSchoolDialog != null) {
            this.mainSchoolDialog.dismiss();
         }

         if (this.sprintLevelSelectionDialog != null) {
            this.sprintLevelSelectionDialog.dismiss();
         }
      }
   }

   private fun showLevelSelectionDialog(msprintSelectStageBean: SprintSelectStageBean) {
      var var2: SprintExpirationReminderView = (this.getBinding() as SprintMainActivityLayoutBinding).SprintExpirationReminder;
      Intrinsics.f(var2, "binding.SprintExpirationReminder");
      if (!ViewKt.isVisible(var2)) {
         var1.setStatus(this.todayPushErrorInfoStatus);
         var1.setTotal(this.todayPushErrorInfoTotal);
         var1.setFinishSize(this.todayPushErrorInfoFinishSize);
         var1.setMinFinishSize(this.minFinishSize);
         if (this.sprintLevelSelectionDialog != null) {
            this.sprintLevelSelectionDialog.dismiss();
         }

         var var3: SprintLevelSelectionSchoolActivityDialog = new SprintLevelSelectionSchoolActivityDialog(
            this, var1, new Function1<SprintSelectStageBean, Unit>(this) {
               final SprintMainSchoolActivity this$0;

               public final void invoke(@Nullable SprintSelectStageBean var1) {
               }
            }, new Function2<Integer, SprintSelectStageBean, Unit>(this) {
               final SprintMainSchoolActivity this$0;

               public final void invoke(int var1, @NotNull SprintSelectStageBean var2) {
               }
            }
         );
         this.sprintLevelSelectionDialog = var3;
         if (var3 != null) {
            var3.setCancelable(false);
         }

         var var5: Window;
         if (this.sprintLevelSelectionDialog != null) {
            var5 = this.sprintLevelSelectionDialog.getWindow();
         } else {
            var5 = null;
         }

         if (var5 != null) {
            var5.setGravity(80);
         }

         var var6: SprintExpirationReminderView = (this.getBinding() as SprintMainActivityLayoutBinding).SprintExpirationReminder;
         Intrinsics.f(var6, "binding.SprintExpirationReminder");
         if (!ViewKt.isVisible(var6) && this.sprintLevelSelectionDialog != null) {
            this.sprintLevelSelectionDialog.show();
         }
      }
   }

   private fun startCountDownTimer() {
      this.mTimeLimit = 3000L;
      this.mPauseTime = 0L;
      this.startTiming();
   }

   private fun startTiming() {
      try {
         this.timingObserver.spaceTime(1000L);
         if (!this.timingRunning()) {
            this.addTimerObserver();
         }
      } catch (Exception var2) {
      }
   }

   private fun stopTiming() {
      try {
         var var1: TextView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintSchoolTrainingWrongHintTv;
         Intrinsics.f(var1, "binding.layoutHome.sprintSchoolTrainingWrongHintTv");
         ViewKt.gone(var1);
         this.timingObserver.removeObserver(this.SPRINT_COUNTDOWN_TIME_KEY);
      } catch (Exception var2) {
      }
   }

   private fun timingRunning(): Boolean {
      return this.timingObserver != null && this.timingObserver.isRunning(this.SPRINT_COUNTDOWN_TIME_KEY);
   }

   private fun View.visibleIf(condition: Boolean) {
      var var3: Byte;
      if (var2) {
         var3 = 0;
      } else {
         var3 = 8;
      }

      var1.setVisibility(var3);
   }

   fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public open fun bindVm(): BaseViewModel {
      return this.getMainViewModel();
   }

   public open fun callJSMethod(method: String?) {
   }

   public open fun callJSMethod(method: String?, params: String?) {
   }

   public open fun closeWin() {
   }

   public open fun getLayoutId(): Int {
      return layout.sprint_main_activity_layout;
   }

   public open fun initArgus() {
      GlobalVarKt.setSPRINT_TAG("000000");
      this.getWindow().setStatusBarColor(Color.parseColor("#f7fcff"));
      var var1: WindowInsetsControllerCompat = WindowCompat.a(this.getWindow(), this.getWindow().getDecorView());
      if (var1 != null) {
         var1.c(true);
      }
   }

   public open fun initData() {
      try {
         var var1: TPSKV = TPSKV.INSTANCE;
         TPSKV.INSTANCE.setIEnSprintSchool(true);
         var1.setWordModule("3");
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public open fun initObserve() {
      GlobalVarKt.setTabTupo(false);
      GlobalVarKt.setItupo(true);
      this.getMainViewModel().getTodayPushErrorInfoData().removeObservers(this);
      this.getMainViewModel().getTodayPushErrorInfoData().observe(this, new b1(this));
      this.getMainViewModel().queryIncrementRangeData().removeObservers(this);
      this.getMainViewModel().queryIncrementRangeData().observe(this, new f1(this));
      this.getMainViewModel().updateIncrementTargetData().removeObservers(this);
      this.getMainViewModel().updateIncrementTargetData().observe(this, new c1(this));
      this.getMainViewModel().closeTypesInfoLivedata().removeObservers(this);
      this.getMainViewModel().closeTypesInfoLivedata().observe(this, new g1(this));
      this.getMainViewModel().getTypesInfoLivedata().removeObservers(this);
      this.getMainViewModel().getTypesInfoLivedata().observe(this, new d1(this));
      this.getMainViewModel().sprintLivedataError().removeObservers(this);
      this.getMainViewModel().sprintLivedataError().observe(this, new q1(this));
      this.getMainViewModel().sprintLivedataError1().removeObservers(this);
      this.getMainViewModel().sprintLivedataError1().observe(this, new t1(this));
      this.getMainViewModel().sprintLivedataError2().removeObservers(this);
      this.getMainViewModel().sprintLivedataError2().observe(this, new e1(this));
      var var2: SprintMainViewModel = this.getMainViewModel();
      if (var2.getMData().get("QUERRY_CURRENT_STAGE_DEMO") != null) {
         var2.getMData().remove("QUERRY_CURRENT_STAGE_DEMO");
      }

      var var1: MutableLiveData = new MutableLiveData();
      var2.getMData().put("QUERRY_CURRENT_STAGE_DEMO", var1);
      var1.removeObservers(this);
      var var3: SprintMainViewModel = this.getMainViewModel();
      if (var3.getMData().get("QUERRY_CURRENT_STAGE_DEMO") != null) {
         var3.getMData().remove("QUERRY_CURRENT_STAGE_DEMO");
      }

      var var7: MutableLiveData = new MutableLiveData();
      var3.getMData().put("QUERRY_CURRENT_STAGE_DEMO", var7);
      var7.observe(this, new j1(this));
      this.getMainViewModel().getCurrentStageData().removeObservers(this);
      this.getMainViewModel().getCurrentStageData().observe(this, new k1(this));
      this.getMainViewModel().getContentInfoLivedata().removeObservers(this);
      this.getMainViewModel().getContentInfoLivedata().observe(this, new n1(this));
      var var4: SprintMainViewModel = this.getMainViewModel();
      if (var4.getMData().get("GET_CURRENT_STAGE_DATA_ERROR") != null) {
         var4.getMData().remove("GET_CURRENT_STAGE_DATA_ERROR");
      }

      var var8: MutableLiveData = new MutableLiveData();
      var4.getMData().put("GET_CURRENT_STAGE_DATA_ERROR", var8);
      var8.removeObservers(this);
      var var5: SprintMainViewModel = this.getMainViewModel();
      if (var5.getMData().get("GET_CURRENT_STAGE_DATA_ERROR") != null) {
         var5.getMData().remove("GET_CURRENT_STAGE_DATA_ERROR");
      }

      var var9: MutableLiveData = new MutableLiveData();
      var5.getMData().put("GET_CURRENT_STAGE_DATA_ERROR", var9);
      var9.observe(this, new v1(this));
      this.getMainViewModel().getCurrentUnitData().removeObservers(this);
      this.getMainViewModel().getCurrentUnitData().observe(this, new r1(this));
      this.getMainViewModel().getContentUnitLivedata().removeObservers(this);
      this.getMainViewModel().getContentUnitLivedata().observe(this, new o1(this));
      this.getMainViewModel().getSprintListenInsertData().removeObservers(this);
      this.getMainViewModel().getSprintListenInsertData().observe(this, h1.a);
      this.getMainViewModel().queryStudentSprintInfoData().removeObservers(this);
      this.getMainViewModel().queryStudentSprintInfoData().observe(this, new m1(this));
      this.getMainViewModel().queryIsCanUseData().removeObservers(this);
      this.getMainViewModel().queryIsCanUseData().observe(this, new x1(this));
      this.getMainViewModel().updateStudentSprintGoalCountData().removeObservers(this);
      this.getMainViewModel().updateStudentSprintGoalCountData().observe(this, new s1(this));
      this.getMainViewModel().queryListStudySectionLiveData().removeObservers(this);
      this.getMainViewModel().queryListStudySectionLiveData().observe(this, new p1(this));
      this.getMainViewModel().getProduceInfoLiveData().removeObservers(this);
      this.getMainViewModel().getProduceInfoLiveData().observe(this, new w1(this));
      this.getMainViewModel().htmlCloseLiveData().removeObservers(this);
      this.getMainViewModel().htmlCloseLiveData().observe(this, l1.a);
      this.getMainViewModel().getGrammarKnowledgeData().removeObservers(this);
      this.getMainViewModel().getGrammarKnowledgeData().observe(this, new u1(this));
      this.getMainViewModel().getGrammarGameInfoLiveData().removeObservers(this);
      this.getMainViewModel().getGrammarGameInfoLiveData().observe(this, new i1(this));
      var var6: ScreenStatusListener = UtilExtsKt.nullTo(this.mscreenStatusListener, new Function0<ScreenStatusListener>(this) {
         final SprintMainSchoolActivity this$0;

         @Nullable
         public final ScreenStatusListener invoke() {
            return null;
         }
      }) as ScreenStatusListener;
      if (var6 != null) {
         var6.startListener();
      }
   }

   public open fun initView() {
      TPSKV.INSTANCE.setIEnSprintSchool(true);
      ViewKt.clickDelay$default((this.getBinding() as SprintMainActivityLayoutBinding).backImg, new Function1<ImageView, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      var var1: SprintMainSchoolNewFragmentLayoutBinding = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome;
      var1.setLifecycleOwner(this);
      var1.setLoadViewModel(this.getMainViewModel());
      ViewKt.clickDelay$default(var1.sprintIvRank, <unrepresentable>.INSTANCE, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintSchoolNetErrorLl, <unrepresentable>.INSTANCE, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintSchoolNetErrorTv, new Function1<TextView, Unit>(this, var1) {
         final SprintMainSchoolNewFragmentLayoutBinding $this_run;
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull TextView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintMainFragmentIvReadWritingLock, new Function1<ImageView, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintMainFragmentIvListenTrainLock, new Function1<ImageView, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintMainFragmentIvRule, new Function1<ImageView, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.constraintLayout4, new Function1<ConstraintLayout, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull ConstraintLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintMainFragmentTvFormulateWord, new Function1<TextView, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull TextView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintMainFragmentIvWordTargetSet, new Function1<ImageView, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintMainFragmentRlListenTrain, new Function1<RelativeLayout, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull RelativeLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.rlSprintMainFragmentWriting, new Function1<RelativeLayout, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull RelativeLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.wordOptimizeIncrementGoRl, new Function1<RelativeLayout, Unit>(this, var1) {
         final SprintMainSchoolNewFragmentLayoutBinding $this_run;
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull RelativeLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.reviewRL, new Function1<RelativeLayout, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull RelativeLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.needLearnRL, new Function1<RelativeLayout, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull RelativeLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.reviewWordTotalIncrementRl, new Function1<RelativeLayout, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull RelativeLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.learnWordTotalIncrementRl, new Function1<RelativeLayout, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull RelativeLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.wordOptimizeIncrementRl, new Function1<RelativeLayout, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull RelativeLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.wordOptimizeIncrementFinishRl, new Function1<RelativeLayout, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull RelativeLayout var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintMainFragmentTvError, new Function1<TextView, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull TextView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintMainFragmentIvTrainingTip, new Function1<ImageView, Unit>(this) {
         final SprintMainSchoolActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintSchoolTrainingWrongHintTv, new Function1<TextView, Unit>(var1) {
         final SprintMainSchoolNewFragmentLayoutBinding $this_run;

         public final void invoke(@NotNull TextView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.sprintMainSchoolFragmentLayout, new Function1<ConstraintLayout, Unit>(var1) {
         final SprintMainSchoolNewFragmentLayoutBinding $this_run;

         public final void invoke(@NotNull ConstraintLayout var1) {
         }
      }, 0, 0, false, 14, null);
   }

   public open fun isCanClose(isCanClose: Boolean) {
   }

   protected open fun onDestroy() {
      label58: {
         var var2: SprintQuestionIntroduceDialog;
         try {
            this.timingObserver.removeObserver(this.SPRINT_COUNTDOWN_TIME_KEY);
            var2 = this.sprintQuestionIntroduceDialog;
         } catch (Exception var8) {
            break label58;
         }

         var var1: Boolean;
         label51: {
            var1 = true;
            if (var2 != null) {
               try {
                  if (var2.isShowing()) {
                     break label51;
                  }
               } catch (Exception var7) {
                  break label58;
               }
            }

            var1 = false;
         }

         if (var1) {
            try {
               var2 = this.sprintQuestionIntroduceDialog;
            } catch (Exception var6) {
               break label58;
            }

            if (var2 != null) {
               try {
                  var2.dismiss();
               } catch (Exception var5) {
                  break label58;
               }
            }
         }

         try {
            var10 = this.mscreenStatusListener;
         } catch (Exception var4) {
            break label58;
         }

         if (var10 != null) {
            try {
               var10.stopListener();
            } catch (Exception var3) {
            }
         }
      }

      super.onDestroy();
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      if (var1 == 4) {
         this.back();
      }

      return super.onKeyDown(var1, var2);
   }

   public open fun onPageLoadErrorPage(url: String?) {
   }

   public open fun onPageLoadFinished(url: String?) {
      var var2: TextView = (this.getBinding() as SprintMainActivityLayoutBinding).layoutHome.sprintMainFragmentTvFormulateWord;
      Intrinsics.f(var2, "binding.layoutHome.sprin…inFragmentTvFormulateWord");
      ViewKt.visible(var2);
   }

   public open fun onPageStarted(url: String?) {
   }

   protected open fun onPause() {
      super.onPause();
   }

   protected open fun onResume() {
      TPSKV.INSTANCE.setIEnSprintSchool(true);
      GlobalVarKt.setBreakWriting(false);
      if (this.lexiconProvider != null) {
         this.lexiconProvider.uploadLexiconData();
      }

      (ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider).showLearnClockDialog(false);
      if (!NetworkUtilsKt.isNetConnected()) {
         this.toastSchool(ResourceUtils.getString(string.net_error_check_network_connection));
      } else {
         this.getMainViewModel().getPullWordVersionAndStage(3, new Function1<java.lang.Boolean, Unit>(this) {
            final SprintMainSchoolActivity this$0;

            public final void invoke(boolean var1) {
            }
         });
      }

      super.onResume();
   }

   public open fun shouldOverrideUrlLoading(webView: WebView?, url: String?): Boolean {
      return false;
   }

   public open fun showError(code: Long, message: String?) {
      if (var1 != -1001L) {
         super.showError(var1, var3);
      } else {
         this.showNoNet(true);
      }
   }

   public fun toastSchool(message: String?) {
      if (var1 != null) {
         Toast.makeText(this, var1, 0).show();
      }
   }
}
