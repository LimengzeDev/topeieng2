package com.tpln.module.home

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.Dialog
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Intent
import android.content.IntentFilter
import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.location.Address
import android.location.Location
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.text.SpannableStringBuilder
import android.text.TextPaint
import android.text.TextUtils
import android.text.style.ClickableSpan
import android.util.ArrayMap
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.Menu
import android.view.MotionEvent
import android.view.View
import android.view.Window
import android.view.WindowManager.LayoutParams
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.ImageView.ScaleType
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.LifecycleOwnerKt
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.airbnb.lottie.LottieAnimationView
import com.alibaba.android.arouter.launcher.ARouter
import com.crash.EnCrashUtils
import com.crash.EnBaseCrash.AppActivityCrash
import com.crash.EnBaseCrash.AppUndecidedCrash
import com.crash.EnBaseCrash.AppVersionCrash
import com.google.android.material.tabs.TabLayout.Tab
import com.qihoo360.loader2.PluginUtils
import com.readapp.basecommon.AppConstant
import com.readapp.basecommon.GlobalStaticVariables
import com.readapp.basecommon.commonutils.AppUtils
import com.readapp.basecommon.commonutils.LocationUtils
import com.readapp.basecommon.commonutils.Utils
import com.readapp.basecommon.commonutils.File.ZipUtils
import com.readapp.basecommon.commonutils.LocationUtils.OnLocationChangeListener
import com.readapp.basecommon.commonutils.image.ImageLoaderUtil
import com.readapp.basecommon.commonutils.router.ARouterUtils
import com.readapp.basecommon.utils.MyUtils
import com.readapp.basecommon.utils.UserLimitUtils
import com.readapp.basecommon.widget.BaseDialog
import com.readapp.basecommon.widget.DiaLogType
import com.readapp.basecommon.widget.DialogInterface
import com.readapp.basecommon.widget.DialogManger
import com.readapp.basecommon.widget.DialogTag
import com.readapp.basecommonnet.okhttputils.request.GetVersionInfoModel
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tencent.bugly.crashreport.CrashReport
import com.tope365.readapp.books.viewModel.BookViewModel
import com.tope365.readapp.componentservice.login.LoginService
import com.tope365.readapp.logincomponent.contactUtil.PhoneHelper
import com.tope365.readapp.logincomponent.contactUtil.UpdateProvider
import com.tope365.readapp.logincomponent.model.bean.GameModel
import com.tope365.readapp.logincomponent.utils.DeskTopOpenDialog
import com.tope365.readapp.maincomponent.ext.ActivityExtKt
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tope365.readapp.maincomponent.model.bean.ExitAppModel
import com.tope365.readapp.maincomponent.model.bean.JumpBookModel
import com.tope365.readapp.maincomponent.model.bean.OtherPlaceLoginModel
import com.tope365.readapp.maincomponent.model.bean.RegistrationTimeTalentsShowModel
import com.tope365.readapp.maincomponent.model.bean.StudentRewardModel
import com.tope365.readapp.maincomponent.model.bean.TodayPopupModel
import com.tope365.readapp.maincomponent.model.bean.JumpBookModel.SkipReasonListBean
import com.tope365.readapp.maincomponent.model.bean.etp.CompetitionData
import com.tope365.readapp.maincomponent.model.bean.video.OpenVideoMode
import com.tope365.readapp.maincomponent.model.response.DisorderlyPriceModel
import com.tope365.readapp.maincomponent.myreceiver.SimStateReceiver
import com.tope365.readapp.maincomponent.response.BossIsShowModel
import com.tope365.readapp.maincomponent.ui.activity.TabBottomMenuType
import com.tope365.readapp.maincomponent.ui.activity.TabClickUtil
import com.tope365.readapp.maincomponent.ui.dialog.CompetitionTransparentDialog
import com.tope365.readapp.maincomponent.ui.dialog.GrowthParadiseGuideTransparentDialog
import com.tope365.readapp.maincomponent.ui.dialog.GrowthParadiseHintTransparentDialog
import com.tope365.readapp.maincomponent.ui.fragment.HomeFragment
import com.tope365.readapp.maincomponent.ui.fragment.MainPersonalFragment
import com.tope365.readapp.maincomponent.ui.view.CampaignMsgDialog
import com.tope365.readapp.maincomponent.ui.view.ExitAppDialog
import com.tope365.readapp.maincomponent.ui.view.StudentRewardDialog
import com.tope365.readapp.maincomponent.ui.view.CampaignMsgDialog.onClickListener
import com.tope365.readapp.maincomponent.ui.view.ExitAppDialog.onExitCheckListener
import com.tope365.readapp.maincomponent.ui.view.olddialog.JumpBookDialog
import com.tope365.readapp.maincomponent.ui.view.olddialog.JumpBookDialog.OnSkipDialogClickListener
import com.tope365.readapp.maincomponent.utils.SIMUtilsKt
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil
import com.tope365.readapp.plugin.audiovisual.medPlusAv.ldbus.CommonLdBusUtils
import com.tope365.readapp.plugin.utils.HandlerDialogEntity
import com.tope365.readapp.provider.UserLanguageProviderUtil
import com.tpln.classwork.ClassWorkContsKt
import com.tpln.classwork.entities.ETIChildBean
import com.tpln.classwork.entities.StuWorkBean
import com.tpln.classwork.grindears.StuHomeworkDialog
import com.tpln.core.base.constants.HomeFunType
import com.tpln.core.exts.ActivityKt
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.exts.UtilExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.router.provider.DubProvider
import com.tpln.core.router.provider.HabitClockProvider
import com.tpln.core.router.provider.IAVPreloadingProvider
import com.tpln.core.router.provider.OnPwdListener
import com.tpln.core.router.provider.SecurityProvider
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.share.UriQueryUtils
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.DateUtil
import com.tpln.core.utils.FileUtilKt
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.MdmUtils
import com.tpln.core.utils.PadType
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.ScreenStatusListener
import com.tpln.core.utils.ThreadManager
import com.tpln.core.utils.ToastUtils
import com.tpln.core.utils.ViewUtilsKt
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.crashlib.bandage.utils.CrashPortrayHelper
import com.tpln.crossprocess.ClockProvider
import com.tpln.crossprocess.EyeAidlService
import com.tpln.dailystory.serivce.PlayStoryMP3Service
import com.tpln.dailystory.serivce.PlayStoryMP3Service.MyBinder
import com.tpln.enbook.base.global.EnBookConstantsKt
import com.tpln.exam.listening.ConstantsKt
import com.tpln.message.provider.MessageService
import com.tpln.message.util.ViewModelUtil
import com.tpln.message.viewmodel.MessageViewModel
import com.tpln.module.exts.TpskvSpExtKt
import com.tpln.module.home.etp.ETPHeadSetDataKt
import com.tpln.module.home.input.SougouoemVersionUpdateManagerKt
import com.tpln.module.home.lotterydraw.LotteryDrawDialog
import com.tpln.module.home.lotterydraw.LotteryDrawInfo
import com.tpln.module.home.sensors.CommonSensorsUtils
import com.tpln.module.login.LoginUtilsKt
import com.tpln.module.netty.EnNettyKt
import com.tpln.module.orx.RaceJumperKt
import com.tpln.module.pay.ProductPowerCheck
import com.tpln.module.planner.PlanHandler
import com.tpln.module.planner.PlanHandlerImpl
import com.tpln.module.start.utils.DeskTopUtil
import com.tpln.module.start.utils.TplnShareCompatKt
import com.tpln.module.story.StoryMp3Service
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.netty.TpNetty
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.NoData
import com.tpln.network.entity.Result.Success
import com.tpln.plugin_load.slient.SilentDownloadService
import com.tpln.preload.PreLoadManager
import com.tpln.refactor.R.color
import com.tpln.refactor.R.dimen
import com.tpln.refactor.R.drawable
import com.tpln.refactor.R.id
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityAppHomeRootBinding
import com.tpln.sensors.SensorType
import com.tpln.sensors.SensorUtilsKt
import com.tpln.tpetp.provider.EtpProvider
import com.tpln.view.theme.ThemeExpandKt
import com.tpln.view.theme.ThemeResourceManager
import com.tpln.view.widget.pager.HomePager
import com.tpln.view.widget.pager.HomePagerImageType
import com.tpln.view.widget.pager.HomePagerTabItemEntity
import com.tpln.view.widget.pager.HomeTabLayout
import com.tpln.webview.TPWebViewExtsKt
import java.io.File
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.Calendar
import java.util.HashMap
import java.util.Objects
import java.util.Timer
import java.util.TimerTask
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import me.jessyan.autosize.AutoSizeCompat
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@SuppressLint(["SimpleDateFormat"])
open class CMHomeActivity : UiStateActivity<ActivityAppHomeRootBinding>, PlanHandler {
   @JvmStatic
   public java.lang.String BACK_TO_I_ENGLISH_ACTION = "cocos_game_back_to_ienglish";
   @JvmStatic
   public CMHomeActivity.Companion Companion = new CMHomeActivity.Companion(null);
   @JvmStatic
   public java.lang.String LD_KEY_UPDATE_MSG_COUNT = "ld_key_update_msg_count";
   private PlanHandlerImpl $$delegate_0;
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var ETIBean: ETIChildBean?
   private final val EXIT_PERIOD: Int
   private final val MIN_REQUEST_BOSS_INTERFACE_TIME: Int
   private final val TIMING_ACTION: String
   private final var alarmManager: AlarmManager?
   private final var appDataObserver: <unrepresentable>
   private final val bookViewModel: BookViewModel
   public final var campaignMsgDialog: CampaignMsgDialog?
      internal set
   private final var competitionGuideDialog: CompetitionTransparentDialog?
   private final var controlStopTime: Long
   private final var deskTopOpenDialog: DeskTopOpenDialog?
   private final var disorderlyPriceDialog: BaseDialog?
   private final var etiType: String?
   private final var exitAppDialog: ExitAppDialog?
   private final var exitTime: Long
   private final val eyeProtectionReceiver: BroadcastReceiver
   private final var eyeProtectionRegisterStatus: Boolean
   public final var gameEnv: Int
      internal set
   private final var gameUrlPath: String?
   private final var gotoStudyCenter: Boolean
   private final var gotoStudycenter: Boolean
   private final val growthParadiseGameReceiver: <unrepresentable>
   private final var growthParadiseGuideDialog: GrowthParadiseGuideTransparentDialog?
   private final var growthParadiseHintDialog: GrowthParadiseHintTransparentDialog?
   private final var hasGrowthParadiseTab: Boolean
   private final var homeworkDialogShow: Boolean
   public final var isClickLoginOut: Boolean
      internal set
   private final var isOpenETPGame: Boolean
   private final var isRegisterGrowthParadiseReceiver: Boolean
   private final var isScreenLock: Boolean
   private final var isShowGrowthRedPoint: Boolean
   private final var isUploadLocation: Boolean
   private final var isfirst: Boolean
   private final var jumpStuCenterAuto: Boolean
   public final var lastTabId: Int
      internal final set(value) {
         this.lastTabId = var1;
         TPS.INSTANCE.putInt("lastTabId-readapp", var1);
      }

   private final val loginService: LoginService
   private final var lotteryDialog: LotteryDrawDialog?
   private final var mAvGameBackToHome: String?
   private final var mDisorderlyPriceRunnable: com.tpln.module.home.CMHomeActivity.DisorderlyPriceRunnable?
   private final var mGoldDialog: StudentRewardDialog?
   private final val mHabitClockProvider: HabitClockProvider
   private final val mHomeStateViewModel: HomeStateViewModel
      private final get() {
         return this.mHomeStateViewModel$delegate.getValue() as HomeStateViewModel;
      }

   protected final var mIsRealExit: Boolean
      internal set
   private final var mMedPlusAudiovisualUtils: CommonLdBusUtils?
   private final var mProtocolDialog: BaseDialog?
   private final var mScreenStatusController: ScreenStatusListener?
   private final var mStatisticService: StatisticService?
   private final var mStoryBindStatue: Boolean
   public final var mStoryMp3Service: StoryMp3Service?
      internal set
   protected final val mViewModel: HomeViewModel
      protected final get() {
         return this.mViewModel$delegate.getValue() as HomeViewModel;
      }

   private final var mcommonSensorsUtils: CommonSensorsUtils?
   private final val messageReceiver: <unrepresentable>
   protected final var netTypeChangeDialog: BaseDialog?
      internal set
   private final var pendingIntent: PendingIntent?
   private final var priceLeaveCount: Int
   private final var priceShowCount: Int
   private final var recommendHintDialog: BaseDialog?
   private final var rewardModels: ArrayList<StudentRewardModel>?
   private final var sLastRequestTime: Long
   private final val securityProvider: SecurityProvider
   private final val simStateReceiver: SimStateReceiver
   private final var smartPushTask: TimerTask?
   private final var smartPushTimer: Timer?
   private final var stuHomeworkDialog: StuHomeworkDialog?
   private final var tabList: MutableList<HomePagerTabItemEntity>
   private final var talentGuideDialog: CompetitionTransparentDialog?
   private final val taskReceiver: BroadcastReceiver
   private final val timingReceiver: BroadcastReceiver
   private final var unreadNotice: Int
   private final val updateProvider: UpdateProvider
   private final val userLimitUtils: UserLimitUtils


   private fun avGameToHome() {
      this.gotoStudycenter = true;

      var var1: HomeFragment;
      label102: {
         try {
            var1 = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getCurrentFragment() as HomeFragment;
            if (TextUtils.equals(this.mAvGameBackToHome, "home_study_recommend")) {
               break label102;
            }
         } catch (Exception var9) {
            return;
         }

         label103: {
            try {
               if (TextUtils.equals(this.mAvGameBackToHome, "home_study_initiation")) {
                  break label103;
               }
            } catch (Exception var8) {
               return;
            }

            label104: {
               try {
                  if (TextUtils.equals(this.mAvGameBackToHome, "home_study_child_to_recommend")) {
                     break label104;
                  }
               } catch (Exception var7) {
                  return;
               }

               try {
                  if (!TextUtils.equals(this.mAvGameBackToHome, "home_study_med")) {
                     return;
                  }
               } catch (Exception var6) {
                  return;
               }

               if (var1 != null) {
                  try {
                     var1.delayOpenMedHome();
                  } catch (Exception var5) {
                  }

                  return;
               }

               return;
            }

            if (var1 != null) {
               try {
                  var1.delayOpenAudioVisualList();
               } catch (Exception var4) {
               }

               return;
            }

            return;
         }

         if (var1 != null) {
            try {
               var1.delayOpenQIM();
            } catch (Exception var3) {
            }

            return;
         }

         return;
      }

      if (var1 != null) {
         try {
            var1.delayOpenRec();
         } catch (Exception var2) {
         }
      }
   }

   private fun bindStoryService() {
      (this.getBinding() as ActivityAppHomeRootBinding).rlStoryPlay.setVisibility(8);
      if (TPSKV.INSTANCE.getStudySection() <= 2) {
         var var1: Intent = new Intent(this, PlayStoryMP3Service::class.java);
         var var2: ConstraintLayout = (this.getBinding() as ActivityAppHomeRootBinding).rlStoryPlay;
         Intrinsics.f(var2, "binding.rlStoryPlay");
         var var3: StoryMp3Service = new StoryMp3Service(var2, new Function2<java.lang.String, Bundle, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(2);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull java.lang.String var1, @NotNull Bundle var2) {
               Intrinsics.g(var1, "path");
               Intrinsics.g(var2, "params");
               ActivityKt.openRouter$default(this.this$0, var1, var2, 0, 0, 0, false, 28, null);
            }
         });
         this.mStoryMp3Service = var3;
         if (var3 != null) {
            this.bindService(var1, var3, 1);
            this.mStoryBindStatue = true;
         }
      }
   }

   private fun changeDialogStatus(status: Int) {
      if (AppConstant.ControlPopup == 0 && !this.isFinishing()) {
         LDBus.INSTANCE.sendSpecial("ControlPopup", "");
         AppConstant.ControlPopup = var1;
         if (!AppManagerKt.isInternationChannel()) {
            this.getMViewModel().disturbPriceList(new Function1<DisorderlyPriceModel, Unit>(this) {
               final CMHomeActivity this$0;

               {
                  super(1);
                  this.this$0 = var1;
               }

               public final void invoke(@Nullable DisorderlyPriceModel var1) {
                  if (var1 != null) {
                     CMHomeActivity.access$startDisorderlyPrice(this.this$0);
                  }
               }
            });
         }

         if (var1 == 1) {
            DialogManger.INSTANCE.notifyDismiss(new DialogTag(DiaLogType.XGWH_POP));
         }
      }
   }

   private fun checkAndUploadLocation() {
      LocationUtils.Companion.register(this, 300000L, 0L, new OnLocationChangeListener(this) {
         final CMHomeActivity this$0;

         {
            this.this$0 = var1;
         }

         public void getLastKnownLocation(@Nullable Location var1) {
         }

         public void onLocationChanged(@Nullable Location var1) {
            var var4: Double = 0.0;
            var var2: Double;
            if (var1 != null) {
               var2 = var1.getLatitude();
            } else {
               var2 = 0.0;
            }

            if (var1 != null) {
               var4 = var1.getLongitude();
            }

            var var9: Address = LocationUtils.Companion.getAddress(this.this$0, var2, var4);
            if (var9 == null) {
               L.e("防窜货  address is null");
            } else {
               var var8: StringBuilder = new StringBuilder();
               var8.append(": ");
               var8.append(var9.getAdminArea());
               var8.append("   ");
               var8.append(var9.getLocality());
               var8.append("   ");
               var8.append(var9.getSubLocality());
               L.dl("onLocationChanged", var8.toString());
               this.this$0.getMViewModel().insertLocationRecord(var9, new Function0<Unit>(this.this$0) {
                  final CMHomeActivity this$0;

                  public final void invoke() {
                  }
               });
            }
         }

         public void onStatusChanged(@Nullable java.lang.String var1, int var2, @Nullable Bundle var3) {
         }
      });
   }

   private fun checkEyeProtection() {
      if (AppInstallUtilsKt.isInstallApkByName(MyUtils.getString(string.package_name_eye_protection), this)
         && AppManagerKt.getDeviceType() != PadType.QCH
         && AppManagerKt.getDeviceType() != PadType.P80) {
         this.initEyeReceiver();
      }
   }

   private fun checkNetType(): Boolean {
      var var4: Boolean;
      if (NetworkUtilsKt.isWifi()) {
         var4 = true;
      } else {
         if (NetworkUtilsKt.is4GWithUs()) {
            UIExtsKt.toast$default(this, this.getString(string.dr_not_4g_game_with_growth_paradise), 0, 2, null);
            if (this.netTypeChangeDialog == null) {
               this.netTypeChangeDialog = new BaseDialog()
                  .create(this)
                  .setIsCancelable(false)
                  .setIsCanceledOnTouchOutside(false)
                  .setTitle(this.getString(string.net_error_hint))
                  .setContent(ResourceUtils.getString(string.cannot_enter_growth_paradise_tip1))
                  .setAccept(this.getString(string.net_set), i.a)
                  .setCancel(this.getString(string.ok), u.a);
            }

            if (this.netTypeChangeDialog != null) {
               this.netTypeChangeDialog.show();
            }
         } else if (NetworkUtilsKt.isConnectedBy4G()) {
            var var5: TPSKV = TPSKV.INSTANCE;
            var4 = true;
            if (Intrinsics.b(TPSKVExtKt.getGroupGame(TPSKV.INSTANCE), "0")) {
               UIExtsKt.toast$default(this, this.getString(string.wifi_tip), 0, 2, null);
               TPSKVExtKt.setGroupGame(var5, "1");
               var4 = true;
            }

            return var4;
         }

         var4 = false;
      }

      return var4;
   }

   @JvmStatic
   fun `checkNetType$lambda-17`(var0: Any, var1: DialogInterface) {
      NetworkUtilsKt.openWifiSettings();
   }

   @JvmStatic
   fun `checkNetType$lambda-18`(var0: Any, var1: DialogInterface) {
      if (var1 != null) {
         var1.dismiss();
      }
   }

   private fun checkNewVersion() {
      this.getMViewModel().versionGet(new Function1<GetVersionInfoModel, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         private static final void invoke$lambda_1/* $VF was: invoke$lambda-1*/() {
            var var0: StringBuilder = new StringBuilder();
            var0.append(Environment.getExternalStorageDirectory().getAbsolutePath());
            var0.append("/IEng-");
            var0.append(AppManagerKt.getTPVersionCode());
            var0.append(".apk");
            FileUtilKt.deleteFileByPath(var0.toString());
         }

         public final void invoke(@Nullable GetVersionInfoModel var1) {
            if (var1 != null) {
               var var3: CMHomeActivity = this.this$0;
               if (var1.getVersionLevel() > AppManagerKt.getTPVersionCode()) {
                  var var2: UpdateProvider = CMHomeActivity.access$getUpdateProvider$p(var3);
                  if (var2 != null) {
                     var2.showUpdateDialog(var1, true, var3);
                  }
               } else {
                  var3.doNoUpgradeIEnglish();
               }
            }

            if (var1 == null) {
               try {
                  ThreadManager.Companion.getINSTANCE().setExecutors(m.a);
               } catch (Exception var4) {
                  var4.printStackTrace();
                  EnCrashUtils.a.c("SYS002", var4.getMessage(), new AppVersionCrash());
               }

               this.this$0.doNoUpgradeIEnglish();
            }
         }
      });
   }

   private fun checkOtherPlaceLogin() {
      this.getMViewModel().getStudentRemote(new Function1<OtherPlaceLoginModel, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable OtherPlaceLoginModel var1) {
            var var2: Boolean = true;
            if (var1 == null || !var1.isPopup()) {
               var2 = false;
            }

            if (var2) {
               CMHomeActivity.access$getUserLimitUtils$p(this.this$0).createLimitDialog(this.this$0, var1);
            }
         }
      });
   }

   private fun checkUserHasDeskTopPermission(tabId: String) {
      if (Intrinsics.b(var1, this.getString(string.personal_center)) && !this.isFinishing() && !GlobalStaticVariables.isChuangerxin) {
         DeskTopUtil.INSTANCE.getEngineStatus();
      }
   }

   private fun clearAvPreload() {
      var var1: IAVPreloadingProvider = ARouter.getInstance().navigation(IAVPreloadingProvider.class) as IAVPreloadingProvider;
      if (var1 != null) {
         var1.clearSDCard();
      }
   }

   private fun createAgreementDialog(url: String) {
      var var3: java.lang.String = ResourceUtils.getString(string.login_agreement_content_end);
      var var4: SpannableStringBuilder = new SpannableStringBuilder(ResourceUtils.getString(string.login_agreement_content_pre));
      var var5: SpannableStringBuilder = new SpannableStringBuilder(var3);
      var var6: ClickableSpan = new ClickableSpan(var1, this) {
         final java.lang.String $url;
         final CMHomeActivity this$0;

         {
            this.$url = var1;
            this.this$0 = var2;
         }

         @SensorsDataInstrumented
         public void onClick(@NotNull View var1) {
            Intrinsics.g(var1, "widget");
            var var2: Bundle = new Bundle();
            var2.putInt("backPersonalInfo", 1);
            var2.putString("login_agreement_type_key", "pay_user_agreement");
            var2.putBoolean("login_agreement_type_button", true);
            var2.putBoolean("agreement_is_show_url", true);
            var2.putString("agreement_show_url", this.$url);
            ActivityKt.openRouter$default(this.this$0, "/logincomponent/agreementwebview", var2, 0, 0, 0, false, 56, null);
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         }

         public void updateDrawState(@NotNull TextPaint var1) {
            Intrinsics.g(var1, "ds");
            super.updateDrawState(var1);
            var var3: Int = ResourceUtils.getColor(color.color_FF5A0A);
            var var2: Int;
            if (var3 != null) {
               var2 = var3;
            } else {
               var2 = 0;
            }

            var1.setColor(var2);
         }
      };
      var var2: Int;
      if (var3 != null) {
         var2 = var3.length();
      } else {
         var2 = 0;
      }

      var5.setSpan(var6, 0, var2, 33);
      this.runOnUiThread(new l(this, var4.append(var5)));
   }

   @JvmStatic
   fun `createAgreementDialog$lambda-42`(var0: CMHomeActivity, var1: SpannableStringBuilder) {
      Intrinsics.g(var0, "this$0");
      var var2: BaseDialog = new BaseDialog(layout.common_base_dialog6);
      var0.mProtocolDialog = var2;
      if (var2 != null) {
         var2.create(var0);
         var2.setIsCancelable(false);
         var2.setCloseShow(false);
         var2.setIsCanceledOnTouchOutside(false);
         var2.setContent(var1);
         var2.setTitle(ResourceUtils.getString(string.login_agreement_tips));
         var2.setAccept(ResourceUtils.getString(string.sure0), new b0(var0));
         var2.setCancel(ResourceUtils.getString(string.cancel), new d(var0));
      }

      if (var0.mProtocolDialog != null) {
         var0.mProtocolDialog.show();
      }
   }

   @JvmStatic
   fun `createAgreementDialog$lambda-42$lambda-41$lambda-39`(var0: CMHomeActivity, var1: Any, var2: DialogInterface) {
      Intrinsics.g(var0, "this$0");
      var var3: Boolean = true;
      if (var0.mProtocolDialog == null || !var0.mProtocolDialog.getCheckBoxStatus()) {
         var3 = false;
      }

      if (var3) {
         var0.getMViewModel().updateProtocolState(new Function0<Unit>(var0) {
            final CMHomeActivity this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final void invoke() {
               var var1: BaseDialog = CMHomeActivity.access$getMProtocolDialog$p(this.this$0);
               if (var1 != null) {
                  var1.dismiss();
               }

               var var3: DateUtil = DateUtil.INSTANCE;
               var var2: StringBuilder = new StringBuilder();
               var2.append("checkOtherPlaceLogin");
               var2.append(TPSKV.INSTANCE.getStudentId());
               if (!var3.isSameDay(var2.toString())) {
                  CMHomeActivity.access$checkOtherPlaceLogin(this.this$0);
               }
            }
         });
      } else {
         UIExtsKt.toast$default(var0, ResourceUtils.getString(string.login_agreement_ok_select), 0, 2, null);
      }
   }

   @JvmStatic
   fun `createAgreementDialog$lambda-42$lambda-41$lambda-40`(var0: CMHomeActivity, var1: Any, var2: DialogInterface) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var2, "dialog");
      if (var0.loginService != null) {
         var0.loginService.loginOut();
      }

      var2.dismiss();
   }

   private fun createHomeworkDialog(data: List<StuWorkBean>?) {
      var var3: DialogTag = new DialogTag(DiaLogType.HOME_WORK);
      if (!this.homeworkDialogShow) {
         var var2: StuHomeworkDialog = new StuHomeworkDialog();
         this.stuHomeworkDialog = var2;
         if (var2 != null) {
            var2.createDialog(this);
            var3.setShowAction(new Function0<Unit>(this, var2) {
               final StuHomeworkDialog $this_run;
               final CMHomeActivity this$0;

               {
                  super(0);
                  this.this$0 = var1;
                  this.$this_run = var2;
               }

               public final void invoke() {
                  if (!this.this$0.isDestroyed() && !this.this$0.isFinishing()) {
                     this.$this_run.show();
                  }

                  CMHomeActivity.access$setHomeworkDialogShow$p(this.this$0, true);
               }
            });
            var2.setOnDialogDismissListener(new c0(this, var3));
            DialogManger.INSTANCE.showDialog(var3);
         }
      }

      if (this.stuHomeworkDialog != null) {
         this.stuHomeworkDialog.setData(var1);
      }
   }

   @JvmStatic
   fun `createHomeworkDialog$lambda-7$lambda-6`(var0: CMHomeActivity, var1: DialogTag) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$homeWorkDialogTag");
      var0.homeworkDialogShow = false;
      DialogManger.INSTANCE.notifyDismiss(var1);
   }

   private fun createTabViews(): MutableList<HomePagerTabItemEntity> {
      var var4: Boolean = this.isHideCompetition();
      this.tabList = new ArrayList<>();
      var var6: Array<TabBottomMenuType> = TabBottomMenuType.values();
      var var2: Int = var6.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var var7: TabBottomMenuType = var6[var1];
         if (var6[var1] === TabBottomMenuType.STUDY_CENTER) {
            this.tabList
               .add(
                  new HomePagerTabItemEntity(
                     HomeFragment::class.java,
                     string.study_center,
                     null,
                     drawable.tabbar0,
                     11.0F,
                     null,
                     null,
                     null,
                     null,
                     0,
                     null,
                     false,
                     null,
                     false,
                     0.0F,
                     32740,
                     null
                  )
               );
         } else if (var7 === TabBottomMenuType.PERSON_CENTER) {
            this.tabList
               .add(
                  new HomePagerTabItemEntity(
                     MainPersonalFragment::class.java,
                     string.personal_center,
                     null,
                     drawable.tabbar1,
                     11.0F,
                     null,
                     null,
                     null,
                     null,
                     0,
                     null,
                     TPSKV.INSTANCE.getIsMatchJumpDub(),
                     new c(this),
                     false,
                     0.0F,
                     26596,
                     null
                  )
               );
         } else if (var7 === TabBottomMenuType.GROWTH && this.isShowGrowthTabMenu()) {
            this.tabList
               .add(
                  new HomePagerTabItemEntity(
                     null,
                     string.growing_paradise,
                     null,
                     0,
                     11.0F,
                     null,
                     HomePagerImageType.LOTTIE,
                     "tab/data.json",
                     "tab/images/",
                     -1,
                     null,
                     true,
                     new j(this),
                     false,
                     0.0F,
                     17453,
                     null
                  )
               );
         } else if (var7 === TabBottomMenuType.GAME && !var4) {
            this.tabList
               .add(
                  new HomePagerTabItemEntity(
                     null,
                     string.main_bottom_bar_game,
                     null,
                     drawable.tabbar4,
                     11.0F,
                     null,
                     null,
                     null,
                     null,
                     0,
                     null,
                     true,
                     new v(this),
                     false,
                     0.0F,
                     26597,
                     null
                  )
               );
         } else if (var7 === TabBottomMenuType.MESSAGE && var4) {
            var var10: Class = (ARouter.getInstance().navigation(MessageService.class) as MessageService).getEntranceClass();
            Objects.requireNonNull(var10, "null cannot be cast to non-null type java.lang.Class<out androidx.fragment.app.Fragment>");
            this.tabList
               .add(
                  new HomePagerTabItemEntity(
                     var10, string.message, null, drawable.tabbar2, 11.0F, null, null, null, null, 0, null, false, null, false, 0.0F, 32740, null
                  )
               );
         } else if (var7 === TabBottomMenuType.LOGOUT) {
            this.tabList
               .add(
                  new HomePagerTabItemEntity(
                     null, string.exit, null, drawable.tabbar3, 11.0F, null, null, null, null, 0, null, true, new f(this), false, 0.0F, 26597, null
                  )
               );
         }
      }

      return this.tabList;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `createTabViews$lambda-23$lambda-19`(var0: CMHomeActivity, var1: View) {
      Intrinsics.g(var0, "this$0");
      var var4: DubProvider = ARouter.getInstance().navigation(DubProvider.class) as DubProvider;
      var var3: java.lang.String = ResourceUtils.getString(string.study_center);
      var var2: java.lang.String = var3;
      if (var3 == null) {
         var2 = "";
      }

      var4.showMainDialog(var0, var2, new Function1<java.lang.String, Unit>(var0) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull java.lang.String var1) {
            Intrinsics.g(var1, "it");
            this.this$0.selectItem(1);
         }
      });
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `createTabViews$lambda-23$lambda-20`(var0: CMHomeActivity, var1: View) {
      Intrinsics.g(var0, "this$0");
      var0.openGrowthParadise();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `createTabViews$lambda-23$lambda-21`(var0: CMHomeActivity, var1: View) {
      Intrinsics.g(var0, "this$0");
      var0.getMViewModel().getETPStatus(new Function1<GameModel, Unit>(var0) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable GameModel var1) {
            CMHomeActivity.access$openETPGame(this.this$0, var1);
         }
      });
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `createTabViews$lambda-23$lambda-22`(var0: CMHomeActivity, var1: View) {
      Intrinsics.g(var0, "this$0");
      var0.exitClick();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private fun doEveryTimes() {
      this.checkNewVersion();
      this.bindStoryService();
      if (this.gotoStudycenter) {
         this.selectItem(0);
         this.gotoStudycenter = false;
      }

      this.refreshHabitConfig();
      this.checkEyeProtection();
      if (!AppManagerKt.isInternationChannel() && PadType.I4 === AppManagerKt.getDeviceType() && !AppManagerKt.isSupportDeskTop()) {
         SougouoemVersionUpdateManagerKt.updateSougouoem();
      }

      LDBus.INSTANCE.sendSpecial("LD_BUS_NETTY_CHECK_CONNECT", "");
   }

   private fun doOneTimeDay() {
      var var2: DateUtil = DateUtil.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("dau_day_sensor");
      var var1: TPSKV = TPSKV.INSTANCE;
      var3.append(TPSKV.INSTANCE.getStudentId());
      if (!var2.isSameDay(var3.toString())) {
         try {
            SensorUtilsKt.bindTrack$default(
               "1427555931545276416",
               SensorUtilsKt.createSensorMap(
                  new Pair[]{
                     TuplesKt.a("studentId", var1.getStudentId()),
                     TuplesKt.a("age", var1.getAge()),
                     TuplesKt.a("studentType", Integer.parseInt(var1.getStudentType()))
                  }
               ),
               SensorType.GENERAL,
               null,
               <unrepresentable>.INSTANCE,
               8,
               null
            );
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }

      HomeRequestUtilsKt.checkSameDayRequest(REQUEST.CONTROL_INDIVIDUATION, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            this.this$0.getCtrlRecommendSwitch();
         }
      });
      HomeRequestUtilsKt.checkSameDayRequest(REQUEST.CONTROL_RACE, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            CMHomeActivity.access$showRaceDialog(this.this$0);
         }
      });
      HomeRequestUtilsKt.checkSameDayRequest(REQUEST.CONTROL_LOTTERY_DRAW, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            CMHomeActivity.access$showLotteryDrawDialog(this.this$0);
         }
      });
      HomeRequestUtilsKt.checkSameDayRequest(REQUEST.CONTROL_HOVER_VIEW, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            this.this$0.getHoverViewIsShow();
         }
      });
      HomeRequestUtilsKt.checkSameDayRequest(REQUEST.CONTROL_EFFECT_OUT, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            CMHomeActivity.access$studentView(this.this$0);
         }
      });
      HomeRequestUtilsKt.checkSameDayRequest(REQUEST.CONTROL_COMMON_URL, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            TPSKVExtKt.setWebUrlConfig(TPSKV.INSTANCE, "");
            WebUrlConfigUtil.b(this.this$0.getApplication(), null);
         }
      });
      if (!AppManagerKt.isInternationChannel()) {
         HomeRequestUtilsKt.checkSameDayRequest(REQUEST.CONTROL_NEW_PROTOCOL, new Function0<Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final void invoke() {
               CMHomeActivity.access$getNewProtocolByStudentId(this.this$0);
            }
         });
      }

      HomeRequestUtilsKt.checkSameDayRequest(REQUEST.CONTROL_ETP_HEADSET, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            ETPHeadSetDataKt.getEtpHeadSet(this.this$0.getMViewModel());
         }
      });
      HomeRequestUtilsKt.checkSameDayRequest(REQUEST.CONTROL_UNREAD_COUNT, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            var var1: ViewModelUtil = ViewModelUtil.INSTANCE;
            var var2: ViewModel = new ViewModelProvider(this.this$0).get(MessageViewModel.class);
            Intrinsics.f(var2, "ViewModelProvider(owner)[T::class.java]");
            (var2 as MessageViewModel).fetchMsgCount();
         }
      });
   }

   private fun exitClick() {
      if (ViewUtilsKt.interceptFastClick$default(this, 0, 2, null)) {
         if (!NetworkUtilsKt.isNetConnected()) {
            UIExtsKt.toast(this, string.net_error);
         } else {
            this.mIsRealExit = true;
            this.showExitDialog();
         }
      }
   }

   private fun forceExit() {
      if (!AppManagerKt.isSupportDeskTop()) {
         if (this.exitAppDialog == null) {
            var var1: ExitAppDialog = new ExitAppDialog(this);
            this.exitAppDialog = var1;
            if (var1 != null) {
               var1.setOnExitCheckListener(new onExitCheckListener(this) {
                  final CMHomeActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void cancel() {
                  }

                  public void exit() {
                     var var1: LoginService = CMHomeActivity.access$getLoginService$p(this.this$0);
                     if (var1 != null) {
                        var1.loginOut();
                     }
                  }
               });
            }

            if (this.exitAppDialog != null) {
               this.exitAppDialog.updateExitDialog(null);
            }

            var var10000: Exception;
            label44: {
               try {
                  if (this.isFinishing()) {
                     return;
                  }

                  var1 = this.exitAppDialog;
               } catch (Exception var5) {
                  var10000 = var5;
                  break label44;
               }

               if (var1 == null) {
                  return;
               }

               try {
                  var1.show();
                  return;
               } catch (Exception var4) {
                  var10000 = var4;
               }
            }

            var var2: EnCrashUtils = EnCrashUtils.a;
            var var3: StringBuilder = new StringBuilder();
            var3.append("退出弹窗失败");
            var3.append(var10000.getMessage());
            var2.c("UNK003", var3.toString(), new AppUndecidedCrash());
            if (this.loginService != null) {
               this.loginService.loginOut();
            }
         } else {
            AppUtils.exitApp();
         }
      }
   }

   private fun getAvPreloadInfo() {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (!TPSKV.INSTANCE.getUsePreloadRes() && AppManagerKt.getDeviceType() === PadType.I4) {
         var1.setUsePreloadRes(true);
      }

      if (var1.getUsePreloadRes() && NetworkUtilsKt.isNetConnected()) {
         var var2: IAVPreloadingProvider = ARouter.getInstance().navigation(IAVPreloadingProvider.class) as IAVPreloadingProvider;
         if (var2 != null) {
            var2.getPreloadingInfo();
         }
      }
   }

   private fun getBossIsShow() {
      var var1: Long = DateUtil.INSTANCE.systemCurrentTime();
      if (var1 - this.sLastRequestTime > (long)this.MIN_REQUEST_BOSS_INTERFACE_TIME) {
         this.sLastRequestTime = var1;
         this.getMViewModel().bossIsShow(new Function1<BossIsShowModel, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@Nullable BossIsShowModel var1) {
               CMHomeActivity.access$showBoss(this.this$0, var1);
            }
         });
      }
   }

   private fun getCurrentPosition(): Int? {
      return (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getCurrentPosition();
   }

   private fun getIsSKillClose() {
      this.getMViewModel().checkStudentSkill(<unrepresentable>.INSTANCE);
   }

   private fun getNewProtocolByStudentId() {
      this.getMViewModel().getNewProtocolByStudentId(new Function1<OtherPlaceLoginModel, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable OtherPlaceLoginModel var1) {
            if (var1 != null) {
               var var3: CMHomeActivity = this.this$0;
               if (var1.isSign()) {
                  if (CMHomeActivity.access$getMProtocolDialog$p(var3) != null) {
                     var var5: BaseDialog = CMHomeActivity.access$getMProtocolDialog$p(var3);
                     var var2: Boolean = true;
                     if (var5 == null || !var5.isShowing()) {
                        var2 = false;
                     }

                     if (!var2) {
                        var var6: BaseDialog = CMHomeActivity.access$getMProtocolDialog$p(var3);
                        if (var6 != null) {
                           var6.show();
                        }
                     }
                  } else {
                     var var7: java.lang.String = var1.getProtocolUrl();
                     if (var7 != null) {
                        CMHomeActivity.access$createAgreementDialog(var3, var7);
                     }
                  }
               } else {
                  var var8: DateUtil = DateUtil.INSTANCE;
                  var var4: StringBuilder = new StringBuilder();
                  var4.append("checkOtherPlaceLogin");
                  var4.append(TPSKV.INSTANCE.getStudentId());
                  if (!var8.isSameDay(var4.toString())) {
                     CMHomeActivity.access$checkOtherPlaceLogin(var3);
                  }
               }
            }
         }
      });
   }

   private fun getStuReadDayAndBirReward() {
      L.e("获取是否有金币奖励信息");
      this.getMViewModel().getStuReadDayAndBirReward(new Function1<ArrayList<StudentRewardModel>, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable ArrayList<StudentRewardModel> var1) {
            if (var1 != null) {
               var var2: CMHomeActivity = this.this$0;
               CMHomeActivity.access$setRewardModels$p(this.this$0, var1);
               CMHomeActivity.access$showRewardDialog(var2);
            }
         }
      });
   }

   private fun hasHabitClock(): Boolean {
      var var1: Boolean;
      if (InternationalConfig.getStatus("habitClock")
         && (
            (AppManagerKt.getDeviceType() === PadType.I4 || AppManagerKt.getDeviceType() === PadType.I5 || AppManagerKt.getDeviceType() === PadType.I5NORMAL)
                  && AppInstallUtilsKt.isInstallApkByName(this.getResources().getString(string.package_name_eye_protection), this)
               || AppManagerKt.getDeviceType() === PadType.I3
         )
         && !AppManagerKt.isSchoolStudent()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private fun hideMedPlusAvLoaidng() {
      if (!this.isFinishing() && !this.isDestroyed()) {
         L.e("磨耳朵视听-插件跳转 hideMedPlusAvLoaidng");
         this.dismissLoading();
      }
   }

   private fun initAvPreloadListener() {
      LDBus.INSTANCE
         .multiObservers(
            this,
            "ld_bus_netty_av_preload_change",
            new Function1<Object, Unit>(this) {
               final CMHomeActivity this$0;

               {
                  super(1);
                  this.this$0 = var1;
               }

               public final void invoke(@NotNull Object var1) {
                  Intrinsics.g(var1, "it");
                  LifecycleOwnerKt.getLifecycleScope(this.this$0)
                     .launchWhenCreated(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                        int label;
                        final CMHomeActivity this$0;

                        {
                           super(2, var2);
                           this.this$0 = var1;
                        }

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                           return new <anonymous constructor>(this.this$0, var2);
                        }

                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                           return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object var1) {
                           IntrinsicsKt.d();
                           if (this.label == 0) {
                              ResultKt.b(var1);
                              CMHomeActivity.access$getAvPreloadInfo(this.this$0);
                              return Unit.a;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     });
               }
            }
         );
   }

   @JvmStatic
   fun `initData$lambda-0`(var0: CMHomeActivity) {
      Intrinsics.g(var0, "this$0");
      var0.startService(new Intent(var0, SilentDownloadService::class.java));
   }

   private fun initETP2Config() {
      var var1: EtpProvider = ARouter.getInstance().navigation(EtpProvider.class) as EtpProvider;
      if (var1 != null) {
         var1.initConfig();
      }
   }

   private fun initEyeReceiver() {
      if (!this.eyeProtectionRegisterStatus) {
         var var1: IntentFilter = new IntentFilter();
         var1.addAction("android.intent.action.PACKAGE_ADDED");
         var1.addAction("android.intent.action.PACKAGE_REPLACED");
         var1.addAction("android.intent.action.PACKAGE_REMOVED");
         var1.addDataScheme(MyUtils.getString(string.package_name_eye_protection));
         this.registerReceiver(this.eyeProtectionReceiver, var1);
         this.eyeProtectionRegisterStatus = true;
         L.e("护眼广播注册成功");
      }
   }

   private fun initMarkTranslateConfig() {
      var var1: TPSKV = TPSKV.INSTANCE;
      TpskvSpExtKt.setQuestionTitleMarkEnable(TPSKV.INSTANCE, false);
      TpskvSpExtKt.setTextContentMarkEnable(var1, false);
      TpskvSpExtKt.setQuestionChoiceMarkEnable(var1, false);
      TpskvSpExtKt.setIsEditableErrorQuestionEnable(var1, false);
      TpskvSpExtKt.setIsTextTitleTranslateEnable(var1, false);
      TpskvSpExtKt.setIsTextContentTranslateEnable(var1, false);
      TpskvSpExtKt.setIsTextChoiceTranslateEnable(var1, false);
      TpskvSpExtKt.setChoiceNextQuestionEnable(var1, false);
   }

   private fun initNetty() {
      BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         {
            super(2, var1);
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            IntrinsicsKt.d();
            if (this.label == 0) {
               ResultKt.b(var1);
               EnNettyKt.initEnNetty();
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }, 2, null);
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: CMHomeActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      var var3: DialogTag = new DialogTag(DiaLogType.HOME_WORK);
      if (var1 is Success) {
         var var6: java.util.List = (var1 as Success).getData() as java.util.List;
         var var2: Boolean;
         if (var6 != null && !var6.isEmpty()) {
            var2 = false;
         } else {
            var2 = true;
         }

         if (!var2 && var6.size() > 1) {
            var var4: StringBuilder = new StringBuilder();
            var4.append("UiStateActivity 首页弹框数据是:");
            var4.append(JsonUtil.INSTANCE.toJson(var6));
            L.d(var4.toString());
            var var7: StuWorkBean = var6.get(0) as StuWorkBean;
            if (ClassWorkContsKt.getClickCloseCurrentDay(TPSKV.INSTANCE)) {
               if (var7.getHasNewTask() == 1) {
                  var0.createHomeworkDialog(var6);
               } else {
                  DialogManger.INSTANCE.notifySkip(var3);
               }
            } else {
               var0.createHomeworkDialog(var6);
            }
         } else {
            if (!var0.isDestroyed() && !var0.isFinishing() && var0.stuHomeworkDialog != null) {
               var0.stuHomeworkDialog.dismiss();
            }

            DialogManger.INSTANCE.notifySkip(var3);
         }
      } else if (var1 is Error) {
         UIExtsKt.toast$default(var0, (var1 as Error).getMessage(), 0, 2, null);
         DialogManger.INSTANCE.notifySkip(var3);
      } else if (var1 is NoData) {
         DialogManger.INSTANCE.notifySkip(var3);
      }
   }

   private fun initTaskReceiver() {
      var var1: BroadcastReceiver = this.taskReceiver;
      var var2: IntentFilter = new IntentFilter();
      var2.addAction("com.tpln.plugin.grindingears.notify_task_finished");
      this.registerReceiver(var1, var2);
   }

   @JvmStatic
   fun `initView$lambda-11`(var0: Any, var1: DialogInterface) {
      LDBus.INSTANCE.sendSpecial("ld_bus_login_out", "");
   }

   private fun isForceWindow(): Boolean {
      var var1: View = this.getWindow().getDecorView();
      Intrinsics.f(var1, "this.window.decorView");
      return ViewKt.isVisible(var1);
   }

   private fun loginOut() {
      this.isClickLoginOut = true;
      this.getMViewModel().loginOut(new Function1<java.lang.Boolean, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         private static final void invoke$lambda_0/* $VF was: invoke$lambda-0*/(CMHomeActivity var0) {
            Intrinsics.g(var0, "this$0");
            if (!MdmUtils.Companion.isTCLOpenSilentAndPhone()) {
               L.il("TCL数据", "通话功能不可用");
            } else {
               try {
                  PhoneHelper.j().d(var0.getApplicationContext());
               } catch (Exception var3) {
                  var var2: StringBuilder = new StringBuilder();
                  var2.append("TCL数据登出删除通话记录出错");
                  var2.append(var3);
                  System.out.println(var2.toString());
               }
            }

            if (var0.getMIsRealExit()) {
               var var4: LoginService = CMHomeActivity.access$getLoginService$p(var0);
               if (var4 != null) {
                  var4.loginOut();
               }
            } else {
               LoginUtilsKt.logOut();
            }
         }

         public final void invoke(boolean var1) {
            if (var1) {
               ThreadManager.Companion.getINSTANCE().setExecutors(new t(this.this$0));
            } else {
               CMHomeActivity.access$forceExit(this.this$0);
            }
         }
      });
   }

   private fun modifySmartPushTimerStatus() {
      if (TpskvSpExtKt.homeIsInRecommend()) {
         if (this.mStatisticService == null) {
            this.mStatisticService = ARouter.getInstance().navigation(StatisticService.class) as StatisticService;
         }

         if (this.mStatisticService != null) {
            this.mStatisticService.endTime(0, TPSKVExtKt.getUserId(TPSKV.INSTANCE));
         }
      }
   }

   private fun observeMsgCount() {
      var var1: LDBus = LDBus.INSTANCE;
      LDBus.INSTANCE.multiObservers(this, "action.main_read", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "o");
            CMHomeActivity.access$setUnreadNotice$p(this.this$0, var1 as Integer);
            if (AppManagerKt.isInternationChannel()) {
               CMHomeActivity.access$updateMsgCount(this.this$0, TabBottomMenuType.MESSAGE);
            } else {
               CMHomeActivity.access$updateMsgCount(this.this$0, TabBottomMenuType.PERSON_CENTER);
            }
         }
      });
      var1.multiObservers(this, "ld_key_update_msg_count", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable Object var1) {
            if (var1 is TabBottomMenuType) {
               CMHomeActivity.access$updateMsgCount(this.this$0, var1 as TabBottomMenuType);
            }
         }
      });
   }

   @JvmStatic
   fun `onStart$lambda-44`(var0: CMHomeActivity) {
      Intrinsics.g(var0, "this$0");
      var0.setRequestedOrientation(1);
   }

   private fun openETPGame(game: GameModel?) {
      if (!NetworkUtilsKt.isNetConnected()) {
         UIExtsKt.toast$default(this, this.getString(string.net_error), 0, 2, null);
      } else {
         if (var1 != null && !this.isOpenETPGame) {
            RaceJumperKt.openRace(var1);
         }
      }
   }

   private fun querySimCardInfo() {
      var var1: java.lang.String = SIMUtilsKt.a();
      var var2: StringBuilder = new StringBuilder();
      var2.append("simNumber info is ");
      var2.append(var1);
      L.d(var2.toString());
      if (var1 != null) {
         TpskvSpExtKt.setSimCardNum(TPSKV.INSTANCE, var1);
      }
   }

   private fun refresh() {
      var var1: TPSKV = TPSKV.INSTANCE;
      TPSKV.INSTANCE.setFromExamWord(false);
      this.isOpenETPGame = false;
      if (!AppManagerKt.isInternationChannel()) {
         if (!this.userLimitUtils.isInitFun()) {
            this.userLimitUtils.obtainLocation(this);
         }
      } else {
         var1.setSprintVersionType(0);
      }

      this.getMHandler().post(new q(this));
      if (this.gotoStudyCenter) {
         if (this.mAvGameBackToHome != null) {
            this.mAvGameBackToHome = null;
         } else {
            selectItem$default(this, 0, 1, null);
         }

         this.gotoStudyCenter = false;
      }

      if (GlobalStaticVariables.isFrench) {
         var var2: java.lang.String = AppConstant.GlocalXsEngResultPath;
         Intrinsics.f(AppConstant.GlocalXsEngResultPath, "GlocalXsEngResultPath");
         FileUtilKt.deleteFileByPath(var2);
      } else {
         this.upLoadXsEngineResult();
      }

      if (this.lastTabId == 0) {
         TpskvSpExtKt.setSelectStudyCenter(var1, true);
      }

      this.doEveryTimes();
      this.doOneTimeDay();
      this.showORHideBottomBar(java.lang.Boolean.TRUE);
   }

   @JvmStatic
   fun `refresh$lambda-24`(var0: CMHomeActivity) {
      Intrinsics.g(var0, "this$0");
      PluginUtils.a.a(var0);
   }

   private fun refreshHabitConfig() {
      if (this.hasHabitClock()) {
         this.mHabitClockProvider.refreshConfig();
      }
   }

   private fun registerMessageReceiver() {
      var var1: IntentFilter = new IntentFilter();
      var1.addAction("getNewHomeWork1");
      var1.addAction("action_ld_bus_key_td_home");
      var1.addAction("Get_Read_centent");
      var1.addAction("fromBooklist");
      var1.addAction("fromSpokenlist");
      var1.addAction("personalmsg");
      var1.addAction("mailmsg");
      var1.addAction("teachermsg");
      var1.addAction("rankmsg");
      var1.addAction("controlcancel");
      var1.addAction("action.main_logout");
      var1.addAction("action.personal_society_pwd");
      var1.addAction("Plock_Msg");
      var1.addAction("ld_bus_key_to_change_home_fragment");
      var1.addAction("action.home_get_gold_data");
      var1.addAction("switch_tab_get_planner_task_msg");
      var1.addAction("refresh_tab_fragment");
      var1.addAction("refresh_tab_fragment_plugin_key");
      var1.addAction("com.tpln.buildPlugin.TurnActivity");
      this.registerReceiver(this.messageReceiver, var1);
   }

   private fun registerScreenState() {
      if (this.mScreenStatusController == null) {
         this.mScreenStatusController = new ScreenStatusListener(null, new Function0<Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            private static final void invoke$lambda_0/* $VF was: invoke$lambda-0*/(CMHomeActivity var0) {
               Intrinsics.g(var0, "this$0");
               if (CMHomeActivity.access$hasHabitClock(var0)) {
                  CMHomeActivity.access$getMHabitClockProvider$p(var0).refreshConfig();
                  if (TpskvSpExtKt.homeIsInRecommend()) {
                     if (CMHomeActivity.access$getMStatisticService$p(var0) == null) {
                        CMHomeActivity.access$setMStatisticService$p(var0, ARouter.getInstance().navigation(StatisticService.class) as StatisticService);
                     }

                     var var1: StatisticService = CMHomeActivity.access$getMStatisticService$p(var0);
                     if (var1 != null) {
                        var1.endTime(0, TPSKV.INSTANCE.getStudentId());
                     }
                  }
               }
            }

            public final void invoke() {
               CMHomeActivity.access$setScreenLock$p(this.this$0, true);
               if (!AppManagerKt.isInternationChannel()) {
                  SensorUtilsKt.uploadSensorData$default(null, null, 3, null);
               }

               ThreadManager.Companion.getINSTANCE().setExecutors(new w(this.this$0));
               if (ActivityExtKt.activityIsMain(this.this$0)) {
                  AppUtils.toClearSDCard();
               }
            }
         }, new Function0<Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final void invoke() {
               CMHomeActivity.access$setScreenLock$p(this.this$0, false);
               if (TpskvSpExtKt.homeIsInRecommend() && !ActivityExtKt.activityIsMain(this.this$0)) {
                  if (CMHomeActivity.access$getMStatisticService$p(this.this$0) == null) {
                     CMHomeActivity.access$setMStatisticService$p(this.this$0, ARouter.getInstance().navigation(StatisticService.class) as StatisticService);
                  }

                  var var1: StatisticService = CMHomeActivity.access$getMStatisticService$p(this.this$0);
                  if (var1 != null) {
                     var1.startTime(0, TPSKV.INSTANCE.getStudentId());
                  }
               }
            }
         }, 1, null);
      }

      if (this.mScreenStatusController != null) {
         this.mScreenStatusController.startListener();
      }
   }

   private fun registerSimState() {
      var var1: SimStateReceiver = this.simStateReceiver;
      var var3: IntentFilter = new IntentFilter();
      var3.addAction("android.intent.action.SIM_STATE_CHANGED");
      var3.setPriority(1000);
      this.registerReceiver(var1, var3);
   }

   private fun repeatLoadData() {
   }

   private fun saveSplashStatus() {
      try {
         TPSKVExtKt.setSkipGuide(TPSKV.INSTANCE, true);
      } catch (IllegalStateException var3) {
         var var1: java.lang.String = this.getClass().getSimpleName();
         Intrinsics.f(var1, "this.javaClass.simpleName");
         L.el(var1, var3.toString());
         TPSKVExtKt.setSkipGuide(TPSKV.INSTANCE, true);
      }
   }

   private fun setBottomTabIcon(selectedIndex: Int) {
      var var8: java.util.Iterator = this.tabList.iterator();

      for (int var2 = 0; var8.hasNext(); var2++) {
         var var4: ThemeResourceManager = (ThemeResourceManager)var8.next();
         if (var2 < 0) {
            CollectionsKt.u();
            throw null;
         }

         var var9: HomePagerTabItemEntity = var4 as HomePagerTabItemEntity;
         var var3: Int = (var4 as HomePagerTabItemEntity).getTabNameResId();
         var var5: Drawable;
         if (var3 == string.study_center) {
            var4 = ThemeResourceManager.INSTANCE;
            var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_study_normal");
            var4 = var4.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_study_selected");
         } else if (var3 == string.personal_center) {
            var4 = ThemeResourceManager.INSTANCE;
            var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_info_normal");
            var4 = var4.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_info_selected");
         } else if (var3 == string.growing_paradise) {
            var4 = ThemeResourceManager.INSTANCE;
            var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_eden_selected");
            var4 = var4.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_eden_selected");
         } else if (var3 == string.main_bottom_bar_game) {
            var4 = ThemeResourceManager.INSTANCE;
            var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_game_normal");
            var4 = var4.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_game_selected");
         } else if (var3 == string.message) {
            var4 = ThemeResourceManager.INSTANCE;
            var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_msg_normal");
            var4 = var4.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_msg_selected");
         } else if (var3 == string.exit) {
            var4 = ThemeResourceManager.INSTANCE;
            var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_logout_normal");
            var4 = var4.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_tab_logout_selected");
         } else {
            var4 = null;
            var5 = null;
         }

         label132:
         if (var4 != null && var9.getImageType() === HomePagerImageType.LOTTIE) {
            var var10000: Exception;
            label187: {
               var var6: HomeTabLayout;
               try {
                  var6 = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getTabLayout();
               } catch (Exception var16) {
                  var10000 = var16;
                  break label187;
               }

               label157: {
                  if (var6 != null) {
                     try {
                        var42 = var6.getTabAt(var2);
                     } catch (Exception var15) {
                        var10000 = var15;
                        break label187;
                     }

                     if (var42 != null) {
                        try {
                           var43 = var42.getCustomView();
                        } catch (Exception var14) {
                           var10000 = var14;
                           break label187;
                        }

                        if (var43 != null) {
                           try {
                              var44 = var43.findViewById(id.lav_item_home_pager_tab_icon) as LottieAnimationView;
                              break label157;
                           } catch (Exception var13) {
                              var10000 = var13;
                              break label187;
                           }
                        }
                     }
                  }

                  var44 = null;
               }

               if (var44 != null) {
                  try {
                     var44.h();
                  } catch (Exception var12) {
                     var10000 = var12;
                     break label187;
                  }
               }

               if (var44 != null) {
                  try {
                     var44.setScaleType(ScaleType.FIT_XY);
                  } catch (Exception var11) {
                     var10000 = var11;
                     break label187;
                  }
               }

               if (var44 == null) {
                  break label132;
               }

               try {
                  var44.setImageDrawable((Drawable)var4);
                  break label132;
               } catch (Exception var10) {
                  var10000 = var10;
               }
            }

            var10000.printStackTrace();
         }

         if (var5 != null && var4 != null && var9.getImageType() === HomePagerImageType.PICTURE) {
            if (var2 == var1) {
               label169: {
                  var var35: HomeTabLayout = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getTabLayout();
                  if (var35 != null) {
                     var var36: Tab = var35.getTabAt(var2);
                     if (var36 != null) {
                        var var37: View = var36.getCustomView();
                        if (var37 != null) {
                           var38 = var37.findViewById(id.lav_item_home_pager_tab_icon) as ImageView;
                           break label169;
                        }
                     }
                  }

                  var38 = null;
               }

               if (var38 != null) {
                  var38.setBackground((Drawable)var4);
               }
            } else {
               label175: {
                  var var25: HomeTabLayout = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getTabLayout();
                  if (var25 != null) {
                     var var26: Tab = var25.getTabAt(var2);
                     if (var26 != null) {
                        var var27: View = var26.getCustomView();
                        if (var27 != null) {
                           var28 = var27.findViewById(id.lav_item_home_pager_tab_icon) as ImageView;
                           break label175;
                        }
                     }
                  }

                  var28 = null;
               }

               if (var28 != null) {
                  var28.setBackground(var5);
               }
            }
         }

         var var29: HomeTabLayout = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getTabLayout();
         if (var29 != null) {
            var var30: Tab = var29.getTabAt(var2);
            if (var30 != null) {
               var var31: View = var30.getCustomView();
               if (var31 != null) {
                  var var32: View = var31.findViewById(id.tv_item_home_pager_tab_message_count);
                  if (var32 != null) {
                     Intrinsics.f(var32, "findViewById<View>(R.id.…_pager_tab_message_count)");
                     ThemeExpandKt.setViewThemeDrawableColor(var32, "theme_letter_color_msg_red", null, 0.0F);
                  }
               }
            }
         }

         var var33: Int = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_book_color_read_lab_collection_txt");
         if (var33 != null) {
            var3 = var33.intValue();
            var var39: HomeTabLayout = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getTabLayout();
            var var34: TextView = null;
            if (var39 != null) {
               var var40: Tab = var39.getTabAt(var2);
               var34 = null;
               if (var40 != null) {
                  var var41: View = var40.getCustomView();
                  var34 = null;
                  if (var41 != null) {
                     var34 = var41.findViewById(id.tv_item_home_pager_tab_name) as TextView;
                  }
               }
            }

            if (var2 == var1) {
               if (var34 != null) {
                  var34.setTextColor(var3);
               }

               if (var34 != null) {
                  var34.setTypeface(Typeface.DEFAULT_BOLD);
               }
            } else {
               if (var34 != null) {
                  ThemeExpandKt.setViewThemeColor(var34, "theme_planner_color_celebrity_en");
               }

               if (var34 != null) {
                  var34.setTypeface(Typeface.DEFAULT);
               }
            }
         }
      }
   }

   private fun showBoss(data: BossIsShowModel?) {
      this.hasGrowthParadiseTab = false;
      var var2: Boolean = false;
      if (var1 != null) {
         var2 = false;
         if (var1.getAuthor()) {
            var2 = true;
         }
      }

      if (var2 && this.hasHabitClock()) {
         this.hasGrowthParadiseTab = true;
      }

      var var4: DialogTag = new DialogTag(DiaLogType.GROWTH_GUIDE);
      if (this.isShowGrowthTabMenu()) {
         if (this.hasGrowthParadiseTab) {
            var var5: HomePager = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot;
            if (!var5.hasLottieNameFragment("tab/data.json")) {
               var5.addFragments(this.createTabViews());
               this.updateMsgCount(TabBottomMenuType.PERSON_CENTER);
               this.updateMsgCount(TabBottomMenuType.MESSAGE);
            }

            if (TPSKVExtKt.getIEnglishIChongFirstLoad(TPSKVExtKt.getUserId(TPSKV.INSTANCE))) {
               if (this.growthParadiseGuideDialog == null) {
                  this.growthParadiseGuideDialog = new GrowthParadiseGuideTransparentDialog(this);
               }

               var4.setShowAction(new Function0<Unit>(this) {
                  final CMHomeActivity this$0;

                  {
                     super(0);
                     this.this$0 = var1;
                  }

                  public final void invoke() {
                     var var1: GrowthParadiseGuideTransparentDialog = CMHomeActivity.access$getGrowthParadiseGuideDialog$p(this.this$0);
                     if (var1 != null) {
                        var1.showDialog();
                     }
                  }
               });
               if (this.growthParadiseGuideDialog != null) {
                  this.growthParadiseGuideDialog.setOnDismissListener(new a0(var4));
               }

               DialogManger.INSTANCE.showDialog(var4);
            } else {
               DialogManger.INSTANCE.notifySkip(var4);
            }

            this.showBossHintDialog(var1);
         } else {
            var var6: DialogManger = DialogManger.INSTANCE;
            DialogManger.INSTANCE.notifySkip(var4);
            var6.notifySkip(new DialogTag(DiaLogType.GROWTH_BOSS));
         }
      } else {
         var var7: DialogManger = DialogManger.INSTANCE;
         DialogManger.INSTANCE.notifySkip(var4);
         var7.notifySkip(new DialogTag(DiaLogType.GROWTH_BOSS));
      }
   }

   @JvmStatic
   fun `showBoss$lambda-31`(var0: DialogTag, var1: android.content.DialogInterface) {
      Intrinsics.g(var0, "$growthGuideDialogTag");
      DialogManger.INSTANCE.notifyDismiss(var0);
   }

   private fun showBossHintDialog(data: BossIsShowModel?) {
      var var3: DialogTag = new DialogTag(DiaLogType.GROWTH_BOSS);
      if (this.isShowGrowthTabMenu()) {
         var var2: Boolean = true;
         if (var1 == null || !var1.getShow()) {
            var2 = false;
         }

         if (var2) {
            if (this.growthParadiseHintDialog == null) {
               this.growthParadiseHintDialog = new GrowthParadiseHintTransparentDialog(this);
            }

            var3.setShowAction(new Function0<Unit>(this) {
               final CMHomeActivity this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final void invoke() {
                  var var1: GrowthParadiseHintTransparentDialog = CMHomeActivity.access$getGrowthParadiseHintDialog$p(this.this$0);
                  if (var1 != null) {
                     var1.showDialog();
                  }
               }
            });
            if (this.growthParadiseHintDialog != null) {
               this.growthParadiseHintDialog.setOnDismissListener(new o(this, var3));
            }

            DialogManger.INSTANCE.showDialog(var3);
         } else {
            DialogManger.INSTANCE.notifySkip(var3);
            this.isShowGrowthRedPoint = false;
            this.updateMsgCount(TabBottomMenuType.GROWTH);
         }
      } else {
         DialogManger.INSTANCE.notifySkip(var3);
      }
   }

   @JvmStatic
   fun `showBossHintDialog$lambda-32`(var0: CMHomeActivity, var1: DialogTag, var2: android.content.DialogInterface) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$bossDialogTag");
      var0.isShowGrowthRedPoint = true;
      var0.updateMsgCount(TabBottomMenuType.GROWTH);
      DialogManger.INSTANCE.notifyDismiss(var1);
   }

   private fun showCampaignMsgNoticeDialog(title: String, messageContent: String) {
      label124:
      if (this.isForceWindow()) {
         var var10000: Exception;
         label126: {
            var var5: Int;
            try {
               var5 = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getCurrentPosition();
            } catch (Exception var18) {
               var10000 = var18;
               break label126;
            }

            if (var5 != null) {
               var var3: Int;
               try {
                  var3 = var5;
               } catch (Exception var15) {
                  var10000 = var15;
                  break label126;
               }

               label116:
               if (var3 == 0) {
                  try {
                     var27 = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getCurrentFragment() as HomeFragment;
                  } catch (Exception var17) {
                     break label116;
                  }

                  if (var27 != null) {
                     try {
                        var27.setStartReading(false);
                     } catch (Exception var16) {
                     }
                  }
               }
            }

            try {
               if (this.isFinishing()) {
                  break label124;
               }

               var28 = this.campaignMsgDialog;
            } catch (Exception var14) {
               var10000 = var14;
               break label126;
            }

            label100:
            if (var28 != null) {
               try {
                  if (var28.isShowing()) {
                     break label100;
                  }

                  var19 = this.campaignMsgDialog;
               } catch (Exception var13) {
                  var10000 = var13;
                  break label126;
               }

               if (var19 != null) {
                  try {
                     var19.show();
                  } catch (Exception var12) {
                     var10000 = var12;
                     break label126;
                  }
               }
            } else {
               try {
                  var var29: CampaignMsgDialog = new CampaignMsgDialog();
                  this.campaignMsgDialog = var29;
                  var29.createDialog(this, var1, var2);
                  var24 = this.campaignMsgDialog;
               } catch (Exception var11) {
                  var10000 = var11;
                  break label126;
               }

               if (var24 != null) {
                  try {
                     var24.setOnClickListener(new onClickListener(this) {
                        final CMHomeActivity $this_run;

                        {
                           this.$this_run = var1;
                        }

                        public void accept() {
                           ActivityKt.openRouter$default(this.$this_run, "/maincomponent/campaignwebview", null, 0, 0, 0, false, 62, null);
                        }

                        public void cancel() {
                        }
                     });
                  } catch (Exception var10) {
                     var10000 = var10;
                     break label126;
                  }
               }
            }

            try {
               var21 = this.campaignMsgDialog;
            } catch (Exception var9) {
               var10000 = var9;
               break label126;
            }

            var var26: Boolean;
            var26 = false;
            label82:
            if (var21 != null) {
               var26 = false;

               try {
                  if (!var21.isShowing()) {
                     break label82;
                  }
               } catch (Exception var8) {
                  var10000 = var8;
                  break label126;
               }

               var26 = true;
            }

            if (var26) {
               break label124;
            }

            try {
               var22 = this.campaignMsgDialog;
            } catch (Exception var7) {
               var10000 = var7;
               break label126;
            }

            if (var22 == null) {
               break label124;
            }

            try {
               var22.show();
               break label124;
            } catch (Exception var6) {
               var10000 = var6;
            }
         }

         var var25: EnCrashUtils = EnCrashUtils.a;
         var var23: StringBuilder = new StringBuilder();
         var23.append("作业弹窗异常");
         var23.append(var10000.getMessage());
         var25.c("UNK001", var23.toString(), new AppActivityCrash());
      }

      TPSKVExtKt.setCampaignMsg(TPSKV.INSTANCE, true);
      this.updateMsgCount(TabBottomMenuType.PERSON_CENTER);
   }

   private fun showDisorderlyPrice() {
      if (!AppManagerKt.isInternationChannel()) {
         var var1: Boolean = true;
         if (this.disorderlyPriceDialog == null || !this.disorderlyPriceDialog.isShow()) {
            var1 = false;
         }

         if (var1 && this.disorderlyPriceDialog != null) {
            this.disorderlyPriceDialog.dismiss();
         }

         this.runOnUiThread(new g(this));
      }
   }

   @JvmStatic
   fun `showDisorderlyPrice$lambda-36`(var0: CMHomeActivity) {
      Intrinsics.g(var0, "this$0");
      var var1: BaseDialog = new BaseDialog(layout.common_base_dialog7);
      var0.disorderlyPriceDialog = var1;
      if (var1 != null) {
         var1.create(var0);
         var1.setIsCancelable(false);
         var1.setCloseShow(false);
         var1.setIsCanceledOnTouchOutside(false);
         var1.setContent(ResourceUtils.getString(string.disorderly_price_tip));
         var1.setTitle(MyUtils.getString(string.warn));
         var1.setAccept(MyUtils.getString(string.i_know), p.a);
      }

      if (var0.disorderlyPriceDialog != null) {
         var0.disorderlyPriceDialog.show();
      }
   }

   @JvmStatic
   fun `showDisorderlyPrice$lambda-36$lambda-35$lambda-34`(var0: Any, var1: DialogInterface) {
      if (var1 != null) {
         var1.dismiss();
      }
   }

   private fun showGotoDesktopDialog() {
      if (this.deskTopOpenDialog == null) {
         var var1: DeskTopOpenDialog = new DeskTopOpenDialog(this);
         this.deskTopOpenDialog = var1;
         if (var1 != null) {
            var1.c(new Function0<Unit>(this) {
               final CMHomeActivity this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final void invoke() {
                  this.this$0.startActivity(this.this$0.getPackageManager().getLaunchIntentForPackage("com.tpln.clauncher"));
               }
            });
         }
      }

      if (this.deskTopOpenDialog != null) {
         this.deskTopOpenDialog.show();
      }
   }

   private fun showLotteryDrawDialog() {
      var var2: DialogTag = new DialogTag(DiaLogType.LOTTERY_DRAW);
      if (!AppManagerKt.isInternationChannel()) {
         var var1: Boolean = true;
         if (this.lotteryDialog == null || !this.lotteryDialog.isShowing()) {
            var1 = false;
         }

         if (!var1) {
            this.getMViewModel().getLotteryDrawInfo(new Function1<LotteryDrawInfo, Unit>(this, var2) {
               final DialogTag $lotteryDialogTag;
               final CMHomeActivity this$0;

               {
                  super(1);
                  this.this$0 = var1;
                  this.$lotteryDialogTag = var2;
               }

               private static final void invoke$lambda_0/* $VF was: invoke$lambda-0*/(DialogTag var0, android.content.DialogInterface var1) {
                  Intrinsics.g(var0, "$lotteryDialogTag");
                  DialogManger.INSTANCE.notifyDismiss(var0);
               }

               public final void invoke(@Nullable LotteryDrawInfo var1) {
                  if (var1 != null && var1.isNeedDialog()) {
                     if (CMHomeActivity.access$getLotteryDialog$p(this.this$0) == null) {
                        CMHomeActivity.access$setLotteryDialog$p(this.this$0, new LotteryDrawDialog(this.this$0));
                     } else {
                        var var2: LotteryDrawDialog = CMHomeActivity.access$getLotteryDialog$p(this.this$0);
                        if (var2 != null) {
                           var2.toDismiss();
                        }
                     }

                     var var3: LotteryDrawDialog = CMHomeActivity.access$getLotteryDialog$p(this.this$0);
                     if (var3 != null) {
                        var3.setOnDismissListener(new x(this.$lotteryDialogTag));
                     }

                     this.$lotteryDialogTag.setShowAction(new Function0<Unit>(this.this$0, var1) {
                        final LotteryDrawInfo $it;
                        final CMHomeActivity this$0;

                        {
                           super(0);
                           this.this$0 = var1;
                           this.$it = var2;
                        }

                        public final void invoke() {
                           var var1: LotteryDrawDialog = CMHomeActivity.access$getLotteryDialog$p(this.this$0);
                           if (var1 != null) {
                              var1.showDialog(this.$it);
                           }
                        }
                     });
                     DialogManger.INSTANCE.showDialog(this.$lotteryDialogTag);
                  } else {
                     DialogManger.INSTANCE.notifySkip(this.$lotteryDialogTag);
                  }
               }
            });
            return;
         }
      }

      DialogManger.INSTANCE.notifySkip(var2);
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `showLowVersionDialog$lambda-16`(var0: Dialog, var1: View) {
      Intrinsics.g(var0, "$mLowVersionDialog");
      var0.dismiss();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private fun showMedPlusAvLoaidng() {
      if (!this.isFinishing() && !this.isDestroyed()) {
         this.showLoading(string.loading_resources, true);
         L.e("磨耳朵视听-插件跳转 展示磨耳朵视听加载框");
         var var1: Handler = this.getMHandler();
         if (var1 != null) {
            var1.postDelayed(new b(this), 20000L);
         }
      }
   }

   @JvmStatic
   fun `showMedPlusAvLoaidng$lambda-50`(var0: CMHomeActivity) {
      Intrinsics.g(var0, "this$0");
      L.e("磨耳朵视听-插件跳转 mHandler?.postDelayed关闭展示弹框");
      var0.hideMedPlusAvLoaidng();
   }

   private fun showORHideControllerBar(isShow: Boolean) {
      if (var1) {
         (this.getBinding() as ActivityAppHomeRootBinding).rlControl.setVisibility(0);
      } else {
         (this.getBinding() as ActivityAppHomeRootBinding).rlControl.setVisibility(8);
      }
   }

   private fun showRaceDialog() {
      var var2: DialogTag = new DialogTag(DiaLogType.RACE_GUIDE);
      if ((AppManagerKt.getDeviceType() === PadType.I4 || AppManagerKt.getDeviceType() === PadType.I5 || AppManagerKt.getDeviceType() === PadType.I5NORMAL)
         && !this.isHideCompetition()) {
         if (!AppManagerKt.isInternationChannel()) {
            var var1: Boolean = true;
            if (this.competitionGuideDialog == null || !this.competitionGuideDialog.isShowing()) {
               var1 = false;
            }

            if (!var1) {
               this.getMViewModel().getRaceStartMessage(new Function1<CompetitionData, Unit>(this, var2) {
                  final DialogTag $raceGuideDialogTag;
                  final CMHomeActivity this$0;

                  {
                     super(1);
                     this.this$0 = var1;
                     this.$raceGuideDialogTag = var2;
                  }

                  private static final void invoke$lambda_0/* $VF was: invoke$lambda-0*/(DialogTag var0, android.content.DialogInterface var1) {
                     Intrinsics.g(var0, "$raceGuideDialogTag");
                     DialogManger.INSTANCE.notifyDismiss(var0);
                  }

                  public final void invoke(@Nullable CompetitionData var1) {
                     if (var1 != null && !TextUtils.isEmpty(var1.getType()) && !Intrinsics.b("0", var1.getType())) {
                        if (CMHomeActivity.access$getCompetitionGuideDialog$p(this.this$0) == null) {
                           CMHomeActivity.access$setCompetitionGuideDialog$p(this.this$0, new CompetitionTransparentDialog(this.this$0));
                        }

                        var var2: CompetitionTransparentDialog = CMHomeActivity.access$getCompetitionGuideDialog$p(this.this$0);
                        if (var2 != null) {
                           var2.setOnDismissListener(new y(this.$raceGuideDialogTag));
                        }

                        this.$raceGuideDialogTag.setShowAction(new Function0<Unit>(this.this$0, var1) {
                           final CompetitionData $it;
                           final CMHomeActivity this$0;

                           {
                              super(0);
                              this.this$0 = var1;
                              this.$it = var2;
                           }

                           public final void invoke() {
                              var var1: CompetitionTransparentDialog = CMHomeActivity.access$getCompetitionGuideDialog$p(this.this$0);
                              if (var1 != null) {
                                 var1.showGameDialog(this.$it);
                              }
                           }
                        });
                        DialogManger.INSTANCE.showDialog(this.$raceGuideDialogTag);
                     } else {
                        DialogManger.INSTANCE.notifySkip(this.$raceGuideDialogTag);
                     }
                  }
               });
               return;
            }
         }

         DialogManger.INSTANCE.notifySkip(var2);
      } else {
         DialogManger.INSTANCE.notifySkip(var2);
      }
   }

   private fun showRecommendHintDialog(title: String?, content: String?) {
      if (this.recommendHintDialog == null) {
         this.recommendHintDialog = new BaseDialog()
            .create(this)
            .setIsCancelable(false)
            .setIsCanceledOnTouchOutside(false)
            .setTitle(var1)
            .setContent(var2, (float)this.getResources().getDimensionPixelSize(dimen.x24), 8388611)
            .setAccept(this.getString(string.ok), s.a);
      } else {
         if (this.recommendHintDialog != null) {
            this.recommendHintDialog.setTitle(var1);
         }

         if (this.recommendHintDialog != null) {
            this.recommendHintDialog.setContent(var2);
         }
      }

      var var6: DialogTag = new DialogTag(DiaLogType.RECOMMEND_HINT);
      if (this.recommendHintDialog != null) {
         this.recommendHintDialog.setOnDimissListener(new e(var6));
      }

      var6.setShowAction(new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            var var1: BaseDialog = CMHomeActivity.access$getRecommendHintDialog$p(this.this$0);
            if (var1 != null) {
               var1.show();
            }
         }
      });
      DialogManger.INSTANCE.showDialog(var6);
   }

   @JvmStatic
   fun `showRecommendHintDialog$lambda-14`(var0: Any, var1: DialogInterface) {
      Intrinsics.g(var1, "dialog");
      var1.dismiss();
   }

   @JvmStatic
   fun `showRecommendHintDialog$lambda-15`(var0: DialogTag) {
      Intrinsics.g(var0, "$recommendDialogTag");
      DialogManger.INSTANCE.notifyDismiss(var0);
   }

   private fun showRewardDialog() {
      var var1: Boolean = false;
      if (this.mGoldDialog != null) {
         var1 = false;
         if (this.mGoldDialog.isShowing()) {
            var1 = true;
         }
      }

      if (!var1) {
         var var4: ArrayList = this.rewardModels;
         if (this.rewardModels != null && this.rewardModels.isEmpty() xor true) {
            var var5: Dialog = (Dialog)var4.get(var4.size() - 1);
            Intrinsics.f(var5, "get(size - 1)");
            var5 = new StudentRewardDialog(
               this,
               (var5 as StudentRewardModel).getRewardContent(),
               (var5 as StudentRewardModel).getGoldCount(),
               (var5 as StudentRewardModel).getRewardCover(),
               (var5 as StudentRewardModel).getTextColor(),
               new Function0<Unit>(this) {
                  final CMHomeActivity this$0;

                  {
                     super(0);
                     this.this$0 = var1;
                  }

                  public final void invoke() {
                     LDBus.INSTANCE.sendSpecial("action.home_get_gold_data", "");
                     var var1: ArrayList = CMHomeActivity.access$getRewardModels$p(this.this$0);
                     if (var1 != null && var1.isEmpty() xor true) {
                        var1.remove(var1.size() - 1);
                     }

                     CMHomeActivity.access$showRewardDialog(this.this$0);
                  }
               }
            );
            this.mGoldDialog = var5;
            var5.show();
         }
      }
   }

   private fun showTalentGuideDialog() {
      var var1: DialogTag = new DialogTag(DiaLogType.TALENT_GUIDE);
      if (!AppManagerKt.isInternationChannel()) {
         this.getMViewModel().getRegistrationTime(new Function1<RegistrationTimeTalentsShowModel, Unit>(this, var1) {
            final DialogTag $talentDialogTag;
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
               this.$talentDialogTag = var2;
            }

            private static final void invoke$lambda_2$lambda_1/* $VF was: invoke$lambda-2$lambda-1*/(DialogTag var0, android.content.DialogInterface var1) {
               Intrinsics.g(var0, "$talentDialogTag");
               DialogManger.INSTANCE.notifyDismiss(var0);
            }

            public final void invoke(@Nullable RegistrationTimeTalentsShowModel var1) {
               var var8: Unit;
               if (var1 != null) {
                  var var5: CMHomeActivity = this.this$0;
                  var var4: DialogTag = this.$talentDialogTag;
                  var var6: java.lang.Long = var1.getEventId();
                  if (var6 != null) {
                     Intrinsics.f(var6, "eventId");
                     TpskvSpExtKt.setRaceId(TPSKV.INSTANCE, var6.longValue());
                  }

                  var var10: TPSKV = TPSKV.INSTANCE;
                  if (!TpskvSpExtKt.getTalentGuideShow(TPSKV.INSTANCE) && var1.isCanSign()) {
                     if (CMHomeActivity.access$getTalentGuideDialog$p(var5) == null) {
                        CMHomeActivity.access$setTalentGuideDialog$p(var5, new CompetitionTransparentDialog(var5));
                     }

                     var4.setShowAction(new Function0<Unit>(var5) {
                        final CMHomeActivity this$0;

                        {
                           super(0);
                           this.this$0 = var1;
                        }

                        public final void invoke() {
                           var var1: CompetitionTransparentDialog = CMHomeActivity.access$getTalentGuideDialog$p(this.this$0);
                           if (var1 != null) {
                              var1.showTalentDialog();
                           }
                        }
                     });
                     var var7: CompetitionTransparentDialog = CMHomeActivity.access$getTalentGuideDialog$p(var5);
                     if (var7 != null) {
                        var7.setOnDismissListener(new z(var4));
                     }

                     DialogManger.INSTANCE.showDialog(var4);
                     TpskvSpExtKt.setTalentGuideShow(var10);
                  } else {
                     DialogManger.INSTANCE.notifySkip(var4);
                  }

                  var8 = Unit.a;
               } else {
                  var8 = null;
               }

               if (var8 == null) {
                  DialogManger.INSTANCE.notifySkip(this.$talentDialogTag);
               }
            }
         });
      } else {
         TpskvSpExtKt.setTalentGuideShow(TPSKV.INSTANCE);
         DialogManger.INSTANCE.notifySkip(var1);
      }
   }

   private fun startClock() {
      this.mHabitClockProvider.setHabitClockInitSwitchCallback(new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            CMHomeActivity.access$getBossIsShow(this.this$0);
         }
      });
      this.mHabitClockProvider.createViewModel(this, true);
      var var1: DialogTag = new DialogTag(DiaLogType.HABIT_GUIDE);
      if (!AppManagerKt.isInternationChannel()) {
         this.mHabitClockProvider.showGuide(this);
         DialogManger.INSTANCE.notifyDismiss(var1);
      } else {
         DialogManger.INSTANCE.notifySkip(var1);
      }
   }

   private fun startDisorderlyPrice() {
      if (this.mDisorderlyPriceRunnable == null) {
         this.mDisorderlyPriceRunnable = new CMHomeActivity.DisorderlyPriceRunnable(this);
      }

      var var1: CMHomeActivity.DisorderlyPriceRunnable = this.mDisorderlyPriceRunnable;
      if (this.mDisorderlyPriceRunnable != null) {
         this.getMHandler().postDelayed(var1, 1000L);
      }
   }

   private fun startEyeProtection() {
      UserLanguageProviderUtil.a.a();
      EyeAidlService.bindEyeService();
   }

   private fun startSmartPush() {
      if (!AppManagerKt.isIEnglish()) {
         this.smartPushTimer = new Timer();
         var var2: TimerTask = new TimerTask(this) {
            final CMHomeActivity this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               if (!CMHomeActivity.access$isScreenLock$p(this.this$0) && TpskvSpExtKt.homeIsInRecommend()) {
                  if (CMHomeActivity.access$getMStatisticService$p(this.this$0) == null) {
                     CMHomeActivity.access$setMStatisticService$p(this.this$0, ARouter.getInstance().navigation(StatisticService.class) as StatisticService);
                  }

                  var var1: StatisticService = CMHomeActivity.access$getMStatisticService$p(this.this$0);
                  if (var1 != null) {
                     var1.endTime(0, TPSKVExtKt.getUserId(TPSKV.INSTANCE));
                  }
               }
            }
         };
         this.smartPushTask = var2;
         if (this.smartPushTimer != null) {
            this.smartPushTimer.schedule(var2, 30000L, 30000L);
         }
      }
   }

   private fun stopDisorderlyPrice() {
      var var1: CMHomeActivity.DisorderlyPriceRunnable = this.mDisorderlyPriceRunnable;
      if (this.mDisorderlyPriceRunnable != null) {
         this.getMHandler().removeCallbacks(var1);
      }

      this.mDisorderlyPriceRunnable = null;
   }

   private fun stopPlay() {
      var var2: Fragment = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getCurrentFragment();
      var var1: Boolean;
      if (var2 == null) {
         var1 = true;
      } else {
         var1 = var2 is HomeFragment;
      }

      if (var1) {
         var var3: HomeFragment = var2 as HomeFragment;
         if (var2 as HomeFragment != null) {
            var3.stopPlay();
         }
      }
   }

   private fun studentView() {
      this.getMViewModel().studentView(new Function1<TodayPopupModel, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable TodayPopupModel var1) {
            if (var1 != null) {
               LDBus.INSTANCE.sendSpecial("action.book_show_new_book", var1.getRuleVersion());
               var var2: TPSKV = TPSKV.INSTANCE;
               TPSKVExtKt.setShowLogUi(TPSKV.INSTANCE, var1.getPanelStatus());
               TPSKVExtKt.setOpenEnglishPrimary(var2, var1.getOpenEnglishPrimary());
               if (var1.getIsStudentShow() == 0) {
                  var var5: CMHomeActivity = this.this$0;
                  var var3: Bundle = new Bundle();
                  var3.putString("todayJson", JsonUtil.INSTANCE.toJson(var1));
                  ActivityKt.openRouter$default(var5, "/maincomponent/todaypopup", var3, 0, 0, 0, false, 28, null);
                  DialogManger.INSTANCE.notifyDismiss(new DialogTag(DiaLogType.XGWH_POP));
               } else {
                  CMHomeActivity.access$changeDialogStatus(this.this$0, 1);
               }
            } else {
               CMHomeActivity.access$changeDialogStatus(this.this$0, 1);
            }
         }
      });
   }

   private fun timerTaskUpdateSmartPushCancel() {
      if (this.smartPushTask != null) {
         this.smartPushTask.cancel();
      }

      this.smartPushTask = null;
      if (this.smartPushTimer != null) {
         this.smartPushTimer.cancel();
      }

      this.smartPushTimer = null;
   }

   private fun timingUploadSensor() {
      this.registerReceiver(this.timingReceiver, new IntentFilter(this.TIMING_ACTION));
      var var1: Intent = (Intent)this.getSystemService("alarm");
      Objects.requireNonNull(var1, "null cannot be cast to non-null type android.app.AlarmManager");
      this.alarmManager = var1 as AlarmManager;
      var1 = new Intent();
      var1.setAction(this.TIMING_ACTION);
      this.pendingIntent = PendingIntent.getBroadcast(this, 0, var1, 201326592);
      var var2: Calendar = Calendar.getInstance();
      var2.set(11, 14);
      var2.set(12, 30);
      var2.set(13, 0);
      if (this.alarmManager != null) {
         this.alarmManager.setRepeating(0, var2.getTimeInMillis(), 86400000L, this.pendingIntent);
      }
   }

   private fun unRegisterGrowthParadiseReceiver() {
      if (this.isRegisterGrowthParadiseReceiver) {
         this.unregisterReceiver(this.growthParadiseGameReceiver);
         this.isRegisterGrowthParadiseReceiver = false;
      }
   }

   private fun upLoadXsEngineResult() {
      var var1: java.lang.String = AppConstant.GlocalXsEngResultPath;
      var var2: StringBuilder = new StringBuilder();
      var2.append(TPSKV.INSTANCE.getUserIdEng());
      var2.append(".txt");
      var var7: File = new File(var1, var2.toString());
      if (var7.exists()) {
         var1 = ZipUtils.zip(var7.getAbsolutePath());
         if (TextUtils.isEmpty(var1)) {
            var1 = AppConstant.GlocalXsEngResultPath;
            Intrinsics.f(AppConstant.GlocalXsEngResultPath, "GlocalXsEngResultPath");
            FileUtilKt.deleteFileByPath(var1);
            return;
         }

         if (new File(var1).exists()) {
            FileUtilKt.deleteFileByFile(var7);
         } else {
            var1 = AppConstant.GlocalXsEngResultPath;
            Intrinsics.f(AppConstant.GlocalXsEngResultPath, "GlocalXsEngResultPath");
            FileUtilKt.deleteFileByPath(var1);
         }
      } else {
         var1 = AppConstant.GlocalXsEngResultPath;
         Intrinsics.f(AppConstant.GlocalXsEngResultPath, "GlocalXsEngResultPath");
         FileUtilKt.deleteFileByPath(var1);
      }
   }

   private fun updateMsgCount(type: TabBottomMenuType) {
      var var3: StringBuilder = new StringBuilder();
      var3.append("");
      var3.append(var1);
      L.dl("updateMsgCount", var3.toString());
      if (var1 === TabBottomMenuType.PERSON_CENTER) {
         var var4: TPSKV = TPSKV.INSTANCE;
         if (TPSKVExtKt.getMailMsg(TPSKV.INSTANCE) || TPSKVExtKt.getTeacMsg(var4) || this.unreadNotice > 0 && !this.isHideCompetition()) {
            (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.updateMessageBubbleCount(1, -1);
         } else {
            (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.updateMessageBubbleCount(1, 0);
         }
      } else {
         var var2: Byte = 2;
         if (var1 === TabBottomMenuType.MESSAGE) {
            if (this.unreadNotice <= 0 && !TPSKVExtKt.getCampaignMsg(TPSKV.INSTANCE)) {
               if (this.hasGrowthParadiseTab) {
                  var2 = 3;
               }

               (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.updateMessageBubbleCount(var2, 0);
            } else {
               if (this.hasGrowthParadiseTab) {
                  var2 = 3;
               }

               (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.updateMessageBubbleCount(var2, -1);
            }
         } else if (var1 === TabBottomMenuType.GROWTH && this.isShowGrowthRedPoint) {
            (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.updateMessageBubbleCount(2, -1);
         }
      }
   }

   private fun uploadReadInfo(isShowLoading: Boolean) {
      this.getMViewModel().uploadReadInfo(var1, <unrepresentable>.INSTANCE);
   }

   open fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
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

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   protected open fun changeTabVisibleCount(isShowGameTab: Boolean) {
   }

   public fun checkGrowthParadiseEnv(): Boolean {
      if (AppManagerKt.getDeviceType() === PadType.I3) {
         this.showLowVersionDialog(MyUtils.getString(string.tip_growth_low_version));
         return false;
      } else if (AppManagerKt.isLowVersionPAD()) {
         UIExtsKt.toast$default(this, ResourceUtils.getString(string.cannot_enter_growing_paradise_tip), 0, 2, null);
         return false;
      } else if (!NetworkUtilsKt.isNetConnected()) {
         ToastUtils.show(this, string.net_error);
         return false;
      } else {
         return this.checkNetType();
      }
   }

   protected open fun childOnKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      var var4: java.lang.Boolean = java.lang.Boolean.TRUE;
      var1 = this.getMHomeStateViewModel().getMCurrentPage();
      var var3: Boolean = true;
      if (var1 == 14 && this.getMHomeStateViewModel().getBookFragmentVideoIsFull()) {
         LDBus.INSTANCE.sendSpecial(HomeStateViewModel.Companion.getCLICK_BACK(), var4);
         return true;
      } else {
         var var6: TPSKV = TPSKV.INSTANCE;
         if (TpskvSpExtKt.getSelectRecommend(TPSKV.INSTANCE)
            && TpskvSpExtKt.getCurrentPushType(var6) == 11
            && this.getMHomeStateViewModel().getBookFragmentVideoIsFull()) {
            LDBus.INSTANCE.sendSpecial(HomeStateViewModel.Companion.getCLICK_BACK(), var4);
            return true;
         } else {
            if (AppManagerKt.isSupportDeskTop()) {
               if (System.currentTimeMillis() - this.exitTime > (long)this.EXIT_PERIOD) {
                  UIExtsKt.toast(this, string.login_exit_title);
                  this.exitTime = System.currentTimeMillis();
               } else {
                  this.mIsRealExit = false;
                  this.showExitDialog();
               }

               var3 = false;
            }

            return var3;
         }
      }
   }

   public open fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
      var var3: Int;
      if (var1 != null) {
         var3 = var1.getAction();
      } else {
         var3 = null;
      }

      if (var3 != null && var3 == 0) {
         LDBus.INSTANCE.sendSpecial("touch_down", "");
      } else {
         var var2: Boolean = true;
         if ((var3 == null || var3 != 1) && (var3 == null || var3 != 3)) {
            var2 = false;
         }

         if (var2) {
            LDBus.INSTANCE.sendSpecial("touch_up", "");
         }
      }

      return super.dispatchTouchEvent(var1);
   }

   protected open fun doNoUpgradeIEnglish() {
      if (!this.isFinishing()) {
         var var2: DeskTopUtil = DeskTopUtil.INSTANCE;
         if (DeskTopUtil.INSTANCE.isNeedInstallDeskTop()) {
            var var1: TPSKV = TPSKV.INSTANCE;
            TplnShareCompatKt.updateShareLoginName(TPSKVExtKt.getEnLoginName(TPSKV.INSTANCE));
            if (AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", this)) {
               if (!TplnShareCompatKt.getShareDesktopInit()) {
                  var var4: DateUtil = DateUtil.INSTANCE;
                  var var3: StringBuilder = new StringBuilder();
                  var3.append("day_desktop_login_");
                  var3.append(var1.getStudentId());
                  if (!var4.isSameDay(var3.toString())) {
                     this.showGotoDesktopDialog();
                  }
               }
            } else {
               TplnShareCompatKt.setShareDesktopInit(false);
               DeskTopUtil.checkVersion$default(var2, this, null, null, 6, null);
            }
         } else if (var2.isUninstallDesktopUser() && AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", this)) {
            AppUtils.uninstallApp("com.tpln.clauncher");
         }
      }
   }

   public fun getControlStopTime(): Long {
      return this.controlStopTime;
   }

   public open fun getCtrlRecommendSwitch() {
      this.getMViewModel()
         .getIndividuationByStudentId(
            new Function1<OpenVideoMode, Unit>(this, new DialogTag(DiaLogType.RECOMMEND_HINT)) {
               final DialogTag $recommendDialogTag;
               final CMHomeActivity this$0;

               {
                  super(1);
                  this.this$0 = var1;
                  this.$recommendDialogTag = var2;
               }

               public final void invoke(@Nullable OpenVideoMode var1) {
                  var var6: Unit;
                  if (var1 != null) {
                     var var4: CMHomeActivity = this.this$0;
                     var var5: DialogTag = this.$recommendDialogTag;
                     var var2: Int = var1.getIsIndividuation();
                     var var3: Boolean = true;
                     if (var2 != 1) {
                        var3 = false;
                     }

                     AppConstant.isOpenRecommend = var3;
                     if (var3 && !TPSKVExtKt.getRecommendCtrlStatus()) {
                        CMHomeActivity.access$showRecommendHintDialog(
                           var4, ResourceUtils.getString(string.recommend), ResourceUtils.getString(string.recommend_hint_content)
                        );
                     } else {
                        DialogManger.INSTANCE.notifySkip(var5);
                     }

                     TPSKVExtKt.setRecommendCtrlStatus(AppConstant.isOpenRecommend);
                     var6 = Unit.a;
                  } else {
                     var6 = null;
                  }

                  if (var6 == null) {
                     DialogManger.INSTANCE.notifySkip(this.$recommendDialogTag);
                  }
               }
            }
         );
   }

   public fun getHomeworkDialogData() {
      L.e("获取首页作业弹框数据");
      if (InternationalConfig.getStatus("studentTask")) {
         if (TPSKV.INSTANCE.getIsPlannerUser()) {
            DialogManger.INSTANCE.notifySkip(new DialogTag(DiaLogType.HOME_WORK));
            return;
         }

         this.getMViewModel().getDialogHomework();
      } else {
         DialogManger.INSTANCE.notifySkip(new DialogTag(DiaLogType.HOME_WORK));
      }
   }

   public open fun getHoverViewIsShow() {
   }

   public open fun getLayoutId(): Int {
      return layout.activity_app_home_root;
   }

   public fun getPlayStoryMP3Service(): MyBinder? {
      var var2: MyBinder;
      if (this.mStoryMp3Service != null) {
         var2 = this.mStoryMp3Service.getService();
      } else {
         var2 = null;
      }

      return var2;
   }

   public open fun getResources(): Resources {
      AutoSizeCompat.autoConvertDensityOfGlobal(super.getResources());
      AutoSizeCompat.autoConvertDensity(super.getResources(), 600.0F, true);
      var var1: Resources = super.getResources();
      Intrinsics.f(var1, "super.getResources()");
      return var1;
   }

   public open fun gotoPlannerRecommendHome() {
      this.$$delegate_0.gotoPlannerRecommendHome();
   }

   public open fun initData() {
      this.getMHandler().postDelayed(new h(this), 2000L);
      ClassWorkContsKt.setClickCloseCurrentDay(java.lang.Boolean.FALSE);
      if (this.isfirst) {
         if (PadType.I4 === AppManagerKt.getDeviceType()) {
            var var3: TPSKV = TPSKV.INSTANCE;
            if (TPSKV.INSTANCE.getUsePreloadRes() && new File(Environment.getExternalStorageDirectory().getAbsolutePath(), "preload").exists()) {
               var var4: StringBuilder = new StringBuilder();
               var4.append("switch_tab_get_av_preload_info");
               var4.append(var3.getStudentId());
               var3.setLastDayTime(var4.toString(), "");
            }
         }

         this.initPlannerFirst();
         this.isfirst = false;
      }

      this.getHomeworkDialogData();
      AppConstant.ControlPopup = 0;
      var var2: Int = AppConstant.getHttpType();
      var var1: Byte = 2;
      if (var2 == 1) {
         var1 = 0;
      } else if (AppConstant.getHttpType() == 2) {
         var1 = 1;
      }

      this.gameEnv = var1;
      this.initGameData();
      this.registerSimState();
      this.registerScreenState();
      this.registerMessageReceiver();
      this.startClock();
      this.startEyeProtection();
      this.saveSplashStatus();
      this.showTalentGuideDialog();
      var var5: TPSKV = TPSKV.INSTANCE;
      TPSKVExtKt.delCampaignMsg(TPSKV.INSTANCE);
      TPSKVExtKt.delMailMsg(var5);
      TPSKVExtKt.delTeacMsg(var5);
      this.getIsSKillClose();
      this.initETP2Config();
      this.querySimCardInfo();
      this.initTaskReceiver();
      this.getContentResolver().registerContentObserver(UriQueryUtils.INSTANCE.getSelfUri(this), false, this.appDataObserver);
      this.initNetty();
      this.initMarkTranslateConfig();
      PreLoadManager.INSTANCE.init();
      UtilExtsKt.nullTo(this.mcommonSensorsUtils, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            CMHomeActivity.access$setMcommonSensorsUtils$p(this.this$0, new CommonSensorsUtils());
         }
      });
      var var7: Drawable = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_home_icon_readapp_bg_bottom");
      if (var7 != null) {
         (this.getBinding() as ActivityAppHomeRootBinding).container1.setBackground(null);
         (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.setBackground(null);
         var var6: HomeTabLayout = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getTabLayout();
         if (var6 != null) {
            var6.setBackground(var7);
         }
      }

      UtilExtsKt.nullTo(this.mMedPlusAudiovisualUtils, new Function0<Object>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         @Nullable
         public final Object invoke() {
            CMHomeActivity.access$setMMedPlusAudiovisualUtils$p(this.this$0, new CommonLdBusUtils());
            var var1: CommonLdBusUtils = CMHomeActivity.access$getMMedPlusAudiovisualUtils$p(this.this$0);
            var var2: Unit;
            if (var1 != null) {
               var1.registerMedPlusAvObserver(new WeakReference<>(this.this$0));
               var2 = Unit.a;
            } else {
               var2 = null;
            }

            return var2;
         }
      });
   }

   protected open fun initGameData() {
      this.changeTabVisibleCount(false);
   }

   protected fun initGrowthParadiseObserver() {
      if (this.hasHabitClock()) {
         var var1: LDBus = LDBus.INSTANCE;
         LDBus.INSTANCE.multiObservers(this, "ld_bus_refresh_growth_boss", new Function1<Object, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");
               CMHomeActivity.access$getBossIsShow(this.this$0);
            }
         });
         var1.multiObservers(this, "ld_bus_open_growth_boss", new Function1<Object, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");
               this.this$0.registerGrowthParadiseReceiver();
               this.this$0.openGrowthParadise();
            }
         });
      }
   }

   public open fun initObserve() {
      this.getMViewModel().getDialogHomeworkData().observe(this, new n(this));
      var var1: LDBus = LDBus.INSTANCE;
      LDBus.INSTANCE.multiObservers(this, "switch_tab_get_av_preload_info_msg", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "<anonymous parameter 0>");
            var var3: TPSKV = TPSKV.INSTANCE;
            if (TPSKV.INSTANCE.getUsePreloadRes() && NetworkUtilsKt.isNetConnected()) {
               var var2: DateUtil = DateUtil.INSTANCE;
               var1 = new StringBuilder();
               var1.append("switch_tab_get_av_preload_info");
               var1.append(var3.getStudentId());
               if (!var2.isSameDay(var1.toString())) {
                  CMHomeActivity.access$getAvPreloadInfo(this.this$0);
               }
            }
         }
      });
      var1.multiObservers(this, "LD_BUS_NETTY_CHECK_CONNECT", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(this.this$0), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               {
                  super(2, var1);
               }

               @NotNull
               public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                  return new <anonymous constructor>(var2);
               }

               @Nullable
               public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
               }

               @Nullable
               public final Object invokeSuspend(@NotNull Object var1) {
                  var var3: Any = IntrinsicsKt.d();
                  if (this.label != 0) {
                     if (this.label != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.b(var1);
                  } else {
                     ResultKt.b(var1);
                     this.label = 1;
                     if (DelayKt.a(2000L, this) === var3) {
                        return var3;
                     }
                  }

                  TpNetty.INSTANCE.checkAndReConnect();
                  return Unit.a;
               }
            }, 3, null);
         }
      });
      var1.multiObservers(this, "GET_HOMEWORK_DIALOG_DATA", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            this.this$0.getHomeworkDialogData();
         }
      });
      var1.multiObservers(this, "ALL_TAB_CHANGED", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            CMHomeActivity.access$doOneTimeDay(this.this$0);
         }
      });
      var1.multiObservers(this, "GET_HOMEWORK_DISMISS", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            if (!this.this$0.isDestroyed() && !this.this$0.isFinishing()) {
               var1 = CMHomeActivity.access$getStuHomeworkDialog$p(this.this$0);
               if (var1 != null) {
                  var1.dismiss();
               }
            }
         }
      });
      CrashReport.setUserId(Utils.getApp(), TPSKV.INSTANCE.getStudentId());
      var1.multiObservers(this, "action.main_show_or_hide_bottom_bar", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable Object var1) {
            this.this$0.showORHideBottomBar(var1 as java.lang.Boolean);
         }
      });
      var1.multiObservers(this, "change_home_control_bar", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable Object var1) {
            var1 = var1;
            var var2: Boolean;
            if (var1 != null) {
               var2 = var1;
            } else {
               var2 = false;
            }

            CMHomeActivity.access$showORHideControllerBar(this.this$0, var2);
         }
      });
      var1.multiObservers(this, "change_home_control_stop_time", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "o");
            CMHomeActivity.access$setControlStopTime$p(this.this$0, var1 as java.lang.Long);
         }
      });
      var1.multiObservers(this, "HOME_CLOSE_GAME", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            PluginUtils.a.a(this.this$0);
            this.this$0.finish();
         }
      });
      var1.multiObservers(this, "LD_BUS_NETTY_REQUEST_NOT_READ_MSG", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            var1 = ViewModelUtil.INSTANCE;
            var var3: ViewModel = new ViewModelProvider(this.this$0).get(MessageViewModel.class);
            Intrinsics.f(var3, "ViewModelProvider(owner)[T::class.java]");
            (var3 as MessageViewModel).fetchMsgCount();
         }
      });
      var1.multiObservers(this, "LD_BUS_NETTY_REQUEST_REWARD_GOLD", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            CMHomeActivity.access$getStuReadDayAndBirReward(this.this$0);
         }
      });
      var1.multiObservers(this, "LD_BUS_HOME_LOTTERY_DRAW_STATUS", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "data");
            if (var1 is LotteryDrawInfo) {
               if ((var1 as LotteryDrawInfo).isNeedDialog()) {
                  UtilExtsKt.todo(CMHomeActivity.access$getLotteryDialog$p(this.this$0), new Function0<Unit>(this.this$0, var1) {
                     final Object $data;
                     final CMHomeActivity this$0;

                     {
                        super(0);
                        this.this$0 = var1;
                        this.$data = var2;
                     }

                     @Nullable
                     public final Unit invoke() {
                        CMHomeActivity.access$setLotteryDialog$p(this.this$0, new LotteryDrawDialog(this.this$0));
                        var var1: LotteryDrawDialog = CMHomeActivity.access$getLotteryDialog$p(this.this$0);
                        var var2: Unit;
                        if (var1 != null) {
                           var1.showDialog(this.$data as LotteryDrawInfo);
                           var2 = Unit.a;
                        } else {
                           var2 = null;
                        }

                        return var2;
                     }
                  }, new Function0<Unit>(this.this$0, var1) {
                     final Object $data;
                     final CMHomeActivity this$0;

                     {
                        super(0);
                        this.this$0 = var1;
                        this.$data = var2;
                     }

                     @Nullable
                     public final Unit invoke() {
                        var var1: LotteryDrawDialog = CMHomeActivity.access$getLotteryDialog$p(this.this$0);
                        if (var1 != null) {
                           var1.toDismiss();
                        }

                        var1 = CMHomeActivity.access$getLotteryDialog$p(this.this$0);
                        var var3: Unit;
                        if (var1 != null) {
                           var1.showDialog(this.$data as LotteryDrawInfo);
                           var3 = Unit.a;
                        } else {
                           var3 = null;
                        }

                        return var3;
                     }
                  });
               } else {
                  var1 = CMHomeActivity.access$getLotteryDialog$p(this.this$0);
                  if (var1 != null) {
                     var1.toDismiss();
                  }
               }
            }
         }
      });
      var1.multiObservers(this, "ld_bus_key_to_change_home_fragment", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "o");
            var var2: Bundle = new Bundle();
            if (var1 === HomeFunType.RECOMMEND) {
               var1 = "home_study_recommend";
            } else if (var1 === HomeFunType.INITIATION) {
               if (this.this$0.getIntent().getBooleanExtra("medEnterAudiovisual", false)) {
                  L.e("磨耳朵进入视听，回磨耳朵首页");
                  var1 = "home_study_med";
               } else {
                  var1 = "home_study_initiation";
               }
            } else {
               if (var1 === HomeFunType.AUDIOVISUAL_CHILD_TO_RECOMMEND) {
                  try {
                     var1 = (this.this$0.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getCurrentFragment() as HomeFragment;
                  } catch (Exception var4) {
                     return;
                  }

                  if (var1 != null) {
                     try {
                        var1.delayOpenAudioVisualList();
                     } catch (Exception var3) {
                     }
                  }

                  return;
               }

               var1 = "";
            }

            var2.putString("ld_bus_key_to_change_home_fragment", var1);
            if (CMHomeActivity.access$getMAvGameBackToHome$p(this.this$0) == null) {
               CMHomeActivity.access$setMAvGameBackToHome$p(this.this$0, var1);
               ARouterUtils.toActivity(this.this$0, "/maincomponent/main", var2);
            }
         }
      });
      var1.multiObservers(
         this,
         "skipBookDialog",
         new Function1<Object, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");
               if (var1 is HandlerDialogEntity) {
                  var var7: HandlerDialogEntity = var1 as HandlerDialogEntity;

                  for (var1 : ((HandlerDialogEntity)var1).getSkipReasonListBean().keySet()) {
                     var var10: SkipReasonListBean = var7.getSkipReasonListBean().get(var1) as SkipReasonListBean;
                     if (var10 != null) {
                        var var13: TPSKV = TPSKV.INSTANCE;
                        var var4: Long = TPSKV.INSTANCE.getENGoldNum(TPSKV.INSTANCE);
                        var var8: JumpBookModel = var7.getJumpModel();
                        var var2: Int;
                        if (var8 != null) {
                           var2 = var8.getGoldNum();
                        } else {
                           var2 = 1;
                        }

                        if (var4 < (long)var2) {
                           ToastUtils.show(Utils.getTopActivity(), ResourceUtils.getString(string.newbook_gold_count_not_enough));
                           return;
                        }

                        var8 = var7.getJumpModel();
                        if (var8 != null) {
                           var2 = var8.getGoldNum();
                        } else {
                           var2 = 0;
                        }

                        var var15: JumpBookModel = var7.getJumpModel();
                        var var3: Int;
                        if (var15 != null) {
                           var3 = var15.getSkipNum();
                        } else {
                           var3 = 0;
                        }

                        var var16: BookViewModel = CMHomeActivity.access$getBookViewModel$p(this.this$0);
                        var1 = var10.getSkipReasonId();
                        Intrinsics.f(var1, "model1.skipReasonId");
                        var16.getSkipBookInsert(var1, com.tpln.enbook.base.global.EnBookTPSKVKt.getReadBookId(var13), var13.getStudentTaskBookId(), var2, var3);
                        break;
                     }
                  }
               } else {
                  var var14: ArrayMap = new ArrayMap();
                  var var17: TPSKV = TPSKV.INSTANCE;
                  var14.put("book_branch", com.tpln.enbook.base.global.EnBookTPSKVKt.getBookBranch(TPSKV.INSTANCE));
                  var14.put("default_type", java.lang.String.valueOf(var17.getTaskBookType()));
                  var14.put("book_level", com.tpln.enbook.base.global.EnBookTPSKVKt.getBookLevel(var17));
                  var14.put("book_id", com.tpln.enbook.base.global.EnBookTPSKVKt.getReadBookId(var17));
                  SensorUtilsKt.bindTrack$default("143924288544659982352", var14, null, null, null, 28, null);
                  BuildersKt.d(
                     LifecycleOwnerKt.getLifecycleScope(this.this$0),
                     Dispatchers.c(),
                     null,
                     new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this.this$0, null) {
                        final Object $it;
                        int label;
                        final CMHomeActivity this$0;

                        {
                           super(2, var3);
                           this.$it = var1;
                           this.this$0 = var2;
                        }

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                           return new <anonymous constructor>(this.$it, this.this$0, var2);
                        }

                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                           return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object var1) {
                           IntrinsicsKt.d();
                           if (this.label == 0) {
                              ResultKt.b(var1);
                              this.this$0.showSkipBookDialog(JsonUtil.INSTANCE.fromJson(this.$it.toString(), JumpBookModel.class) as JumpBookModel, 1);
                              return Unit.a;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     },
                     2,
                     null
                  );
               }
            }
         }
      );
      var1.observer(
         "EnBook_JumpBook",
         new Function1<Object, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");
               BuildersKt.d(
                  LifecycleOwnerKt.getLifecycleScope(this.this$0),
                  Dispatchers.c(),
                  null,
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this.this$0, null) {
                     final Object $it;
                     int label;
                     final CMHomeActivity this$0;

                     {
                        super(2, var3);
                        this.$it = var1;
                        this.this$0 = var2;
                     }

                     @NotNull
                     public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                        return new <anonymous constructor>(this.$it, this.this$0, var2);
                     }

                     @Nullable
                     public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                        return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                     }

                     @Nullable
                     public final Object invokeSuspend(@NotNull Object var1) {
                        IntrinsicsKt.d();
                        if (this.label == 0) {
                           ResultKt.b(var1);
                           this.this$0.showSkipBookDialog(JsonUtil.INSTANCE.fromJson(this.$it.toString(), JumpBookModel.class) as JumpBookModel, 2);
                           return Unit.a;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  },
                  2,
                  null
               );
            }
         }
      );
      var1.observer(
         "action.home_jump_book",
         new Function1<Object, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");
               BuildersKt.d(
                  LifecycleOwnerKt.getLifecycleScope(this.this$0),
                  Dispatchers.c(),
                  null,
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this.this$0, null) {
                     final Object $it;
                     int label;
                     final CMHomeActivity this$0;

                     {
                        super(2, var3);
                        this.$it = var1;
                        this.this$0 = var2;
                     }

                     @NotNull
                     public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                        return new <anonymous constructor>(this.$it, this.this$0, var2);
                     }

                     @Nullable
                     public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                        return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                     }

                     @Nullable
                     public final Object invokeSuspend(@NotNull Object var1) {
                        IntrinsicsKt.d();
                        if (this.label == 0) {
                           ResultKt.b(var1);
                           this.this$0.showSkipBookDialog(JsonUtil.INSTANCE.fromJson(this.$it.toString(), JumpBookModel.class) as JumpBookModel, 0);
                           return Unit.a;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  },
                  2,
                  null
               );
            }
         }
      );
      var1.multiObservers(this, ProductPowerCheck.Companion.getMKeySendPayNotify(), <unrepresentable>.INSTANCE);
      var1.multiObservers(this, "enbook_upload_lexicon_data", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            if (!TextUtils.isEmpty(var1.toString())) {
               this.this$0.getMViewModel().getAppearWordSync(var1.toString());
            }
         }
      });
      var1.multiObservers(this, "LD_BUS_NETTY_INDIVIDUATION_CHANGE", new Function1<Object, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            this.this$0.getCtrlRecommendSwitch();
         }
      });
      var1.multiObservers(
         this,
         "ld_bus_netty_etp_headset_change",
         new Function1<Object, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");
               LifecycleOwnerKt.getLifecycleScope(this.this$0)
                  .launchWhenResumed(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                     int label;
                     final CMHomeActivity this$0;

                     {
                        super(2, var2);
                        this.this$0 = var1;
                     }

                     @NotNull
                     public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                        return new <anonymous constructor>(this.this$0, var2);
                     }

                     @Nullable
                     public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                        return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                     }

                     @Nullable
                     public final Object invokeSuspend(@NotNull Object var1) {
                        IntrinsicsKt.d();
                        if (this.label == 0) {
                           ResultKt.b(var1);
                           ETPHeadSetDataKt.getEtpHeadSet(this.this$0.getMViewModel());
                           return Unit.a;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
            }
         }
      );
      var1.multiObservers(
         this,
         "home_show_med_jump_av_game_loading",
         new Function1<Object, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");

               try {
                  L.e("磨耳朵视听-插件跳转 通知展示弹框");
                  BuildersKt.d(
                     LifecycleOwnerKt.getLifecycleScope(this.this$0),
                     Dispatchers.c(),
                     null,
                     new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                        int label;
                        final CMHomeActivity this$0;

                        {
                           super(2, var2);
                           this.this$0 = var1;
                        }

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                           return new <anonymous constructor>(this.this$0, var2);
                        }

                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                           return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object var1) {
                           IntrinsicsKt.d();
                           if (this.label == 0) {
                              ResultKt.b(var1);
                              CMHomeActivity.access$showMedPlusAvLoaidng(this.this$0);
                              return Unit.a;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     },
                     2,
                     null
                  );
               } catch (Exception var4) {
               }
            }
         }
      );
      var1.multiObservers(
         this,
         "home_hide_med_jump_av_game_loading",
         new Function1<Object, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");

               try {
                  L.e("磨耳朵视听-插件跳转 通知关闭弹框");
                  BuildersKt.d(
                     LifecycleOwnerKt.getLifecycleScope(this.this$0),
                     Dispatchers.c(),
                     null,
                     new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                        int label;
                        final CMHomeActivity this$0;

                        {
                           super(2, var2);
                           this.this$0 = var1;
                        }

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                           return new <anonymous constructor>(this.this$0, var2);
                        }

                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                           return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object var1) {
                           IntrinsicsKt.d();
                           if (this.label == 0) {
                              ResultKt.b(var1);
                              CMHomeActivity.access$hideMedPlusAvLoaidng(this.this$0);
                              return Unit.a;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     },
                     2,
                     null
                  );
               } catch (Exception var4) {
               }
            }
         }
      );
      this.initGrowthParadiseObserver();
      this.getBossIsShow();
      this.initPlannerListener(this, new Function0<Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            CMHomeActivity.access$setMAvGameBackToHome$p(this.this$0, "home_study_recommend");
         }
      });
      this.initAvPreloadListener();
      (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.setMTabSelectChange(new Function1<Tab, Unit>(this) {
         final CMHomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable Tab var1) {
            if (var1 != null) {
               var var2: CMHomeActivity = this.this$0;
               if (var1.isSelected()) {
                  CMHomeActivity.access$setBottomTabIcon(var2, var1.getPosition());
               }
            }
         }
      });
   }

   public open fun initPlannerFirst() {
      this.$$delegate_0.initPlannerFirst();
   }

   public open fun initPlannerListener(target: AppCompatActivity?, callback: () -> Unit) {
      Intrinsics.g(var2, "callback");
      this.$$delegate_0.initPlannerListener(var1, var2);
   }

   public open fun initView() {
      var var2: TPSKV = TPSKV.INSTANCE;
      TPSKVExtKt.setIsCanOpenAudioVisual(TPSKV.INSTANCE, true);
      var var1: HomePager = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot;
      if (!TpskvSpExtKt.getHasClearBookLog(var2)) {
         var2.setEnBookReadLog(var2, "");
         com.tpln.enbook.base.global.EnBookTPSKVKt.setEnBookBackupData(var2, "");
         TpskvSpExtKt.setHasClearBookLog(var2);
      }

      TpskvSpExtKt.setSelectRecommend(var2, true);
      var1.init(this);
      var1.addFragments(this.createTabViews());
      var1.setSelectTab(
         new Function2<Integer, HomePagerTabItemEntity, Unit>(var1, this) {
            final HomePager $this_run;
            final CMHomeActivity this$0;

            {
               super(2);
               this.$this_run = var1;
               this.this$0 = var2;
            }

            public final void invoke(@Nullable Integer var1, @Nullable HomePagerTabItemEntity var2) {
               if (!NetworkUtilsKt.isNetConnected()) {
                  this.$this_run.selectItem(this.this$0.getLastTabId());
                  UIExtsKt.toast(this.this$0, string.net_error);
               } else {
                  var var3: Int;
                  if (var1 != null) {
                     var3 = var1;
                  } else {
                     var3 = 0;
                  }

                  this.this$0.setLastTabId(var3);
                  this.this$0.showORHideBottomBar(java.lang.Boolean.TRUE);
                  var var8: java.lang.String = (this.this$0.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getTabName(var2);
                  if (!Intrinsics.b(var8, ResourceUtils.getString(string.exit))
                     && !Intrinsics.b(var8, ResourceUtils.getString(string.growing_paradise))
                     && !Intrinsics.b(var8, ResourceUtils.getString(string.main_bottom_bar_game))) {
                     if (var1 != null) {
                        var3 = var1;
                     } else {
                        var3 = 0;
                     }

                     this.this$0.setLastTabId(var3);
                     if (var1 != null && var1 == 0) {
                        TpskvSpExtKt.setSelectStudyCenter(TPSKV.INSTANCE, true);
                     } else {
                        var var5: TPSKV = TPSKV.INSTANCE;
                        TPSKV.INSTANCE.setIsCrashCourse(0);
                        CMHomeActivity.access$modifySmartPushTimerStatus(this.this$0);
                        TpskvSpExtKt.setSelectStudyCenter(var5, false);
                     }

                     this.this$0.onTabChangedExt((this.this$0.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getTabName(var2));
                     CMHomeActivity.uploadReadInfo$default(this.this$0, false, 1, null);
                     TabClickUtil.INSTANCE.tabClick((this.this$0.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getTabName(var2));
                     CMHomeActivity.access$refreshHabitConfig(this.this$0);
                     CMHomeActivity.access$repeatLoadData(this.this$0);
                  }
               }
            }
         }
      );
      ViewKt.clickDelay$default(
         (this.getBinding() as ActivityAppHomeRootBinding).rlControl,
         new Function1<RelativeLayout, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull RelativeLayout param1) {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: parsing failure!
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
               //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
               //
               // Bytecode:
               // 000: aload 1
               // 001: ldc "it"
               // 003: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
               // 006: ldc ""
               // 008: astore 1
               // 009: aload 1
               // 00a: astore 2
               // 00b: new java/text/SimpleDateFormat
               // 00e: astore 4
               // 010: aload 1
               // 011: astore 2
               // 012: aload 4
               // 014: ldc "HH:mm"
               // 016: invokespecial java/text/SimpleDateFormat.<init> (Ljava/lang/String;)V
               // 019: aload 1
               // 01a: astore 2
               // 01b: aload 4
               // 01d: getstatic com/tpln/core/storage/TPSKV.INSTANCE Lcom/tpln/core/storage/TPSKV;
               // 020: invokevirtual com/tpln/core/storage/TPSKV.getTimeZone ()Ljava/lang/String;
               // 023: invokestatic java/util/TimeZone.getTimeZone (Ljava/lang/String;)Ljava/util/TimeZone;
               // 026: invokevirtual java/text/SimpleDateFormat.setTimeZone (Ljava/util/TimeZone;)V
               // 029: aload 1
               // 02a: astore 2
               // 02b: new java/util/Date
               // 02e: astore 3
               // 02f: aload 1
               // 030: astore 2
               // 031: aload 3
               // 032: aload 0
               // 033: getfield com/tpln/module/home/CMHomeActivity$initView$2.this$0 Lcom/tpln/module/home/CMHomeActivity;
               // 036: invokestatic com/tpln/module/home/CMHomeActivity.access$getControlStopTime$p (Lcom/tpln/module/home/CMHomeActivity;)J
               // 039: invokespecial java/util/Date.<init> (J)V
               // 03c: aload 1
               // 03d: astore 2
               // 03e: aload 4
               // 040: aload 3
               // 041: invokevirtual java/text/SimpleDateFormat.format (Ljava/util/Date;)Ljava/lang/String;
               // 044: astore 3
               // 045: aload 1
               // 046: astore 2
               // 047: aload 3
               // 048: ldc "simpleDateFormat.format(Date(controlStopTime))"
               // 04a: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
               // 04d: aload 0
               // 04e: getfield com/tpln/module/home/CMHomeActivity$initView$2.this$0 Lcom/tpln/module/home/CMHomeActivity;
               // 051: astore 2
               // 052: new java/lang/StringBuilder
               // 055: dup
               // 056: invokespecial java/lang/StringBuilder.<init> ()V
               // 059: astore 1
               // 05a: aload 1
               // 05b: getstatic com/tpln/refactor/R$string.teacher_control_tip I
               // 05e: invokestatic com/tpln/core/utils/ResourceUtils.getString (I)Ljava/lang/String;
               // 061: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 064: pop
               // 065: aload 1
               // 066: aload 3
               // 067: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 06a: pop
               // 06b: aload 2
               // 06c: aload 1
               // 06d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 070: bipush 0
               // 071: bipush 2
               // 072: aconst_null
               // 073: invokestatic com/tpln/core/exts/UIExtsKt.toast$default (Landroid/app/Activity;Ljava/lang/String;IILjava/lang/Object;)V
               // 076: goto 10c
               // 079: astore 3
               // 07a: goto 10d
               // 07d: astore 3
               // 07e: aload 1
               // 07f: astore 2
               // 080: getstatic com/tpln/refactor/R$string.spoken_please_waite I
               // 083: invokestatic com/tpln/core/utils/ResourceUtils.getString (I)Ljava/lang/String;
               // 086: astore 1
               // 087: aload 1
               // 088: ifnonnull 091
               // 08b: ldc "rlControl toast error"
               // 08d: astore 1
               // 08e: goto 091
               // 091: aload 1
               // 092: astore 2
               // 093: aload 3
               // 094: invokevirtual java/lang/Exception.printStackTrace ()V
               // 097: aload 1
               // 098: astore 2
               // 099: getstatic com/crash/EnCrashUtils.a Lcom/crash/EnCrashUtils;
               // 09c: astore 4
               // 09e: aload 1
               // 09f: astore 2
               // 0a0: new java/lang/StringBuilder
               // 0a3: astore 5
               // 0a5: aload 1
               // 0a6: astore 2
               // 0a7: aload 5
               // 0a9: invokespecial java/lang/StringBuilder.<init> ()V
               // 0ac: aload 1
               // 0ad: astore 2
               // 0ae: aload 5
               // 0b0: ldc "SimpleDateFormat error"
               // 0b2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 0b5: pop
               // 0b6: aload 1
               // 0b7: astore 2
               // 0b8: aload 5
               // 0ba: aload 3
               // 0bb: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
               // 0be: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 0c1: pop
               // 0c2: aload 1
               // 0c3: astore 2
               // 0c4: aload 5
               // 0c6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 0c9: astore 5
               // 0cb: aload 1
               // 0cc: astore 2
               // 0cd: new com/crash/EnBaseCrash$AppFormatCrash
               // 0d0: astore 3
               // 0d1: aload 1
               // 0d2: astore 2
               // 0d3: aload 3
               // 0d4: invokespecial com/crash/EnBaseCrash$AppFormatCrash.<init> ()V
               // 0d7: aload 1
               // 0d8: astore 2
               // 0d9: aload 4
               // 0db: ldc "DTE003"
               // 0dd: aload 5
               // 0df: aload 3
               // 0e0: invokevirtual com/crash/EnCrashUtils.c (Ljava/lang/String;Ljava/lang/String;Lcom/crash/EnBaseCrash;)V
               // 0e3: aload 0
               // 0e4: getfield com/tpln/module/home/CMHomeActivity$initView$2.this$0 Lcom/tpln/module/home/CMHomeActivity;
               // 0e7: astore 3
               // 0e8: new java/lang/StringBuilder
               // 0eb: dup
               // 0ec: invokespecial java/lang/StringBuilder.<init> ()V
               // 0ef: astore 2
               // 0f0: aload 2
               // 0f1: getstatic com/tpln/refactor/R$string.teacher_control_tip I
               // 0f4: invokestatic com/tpln/core/utils/ResourceUtils.getString (I)Ljava/lang/String;
               // 0f7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 0fa: pop
               // 0fb: aload 2
               // 0fc: aload 1
               // 0fd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 100: pop
               // 101: aload 3
               // 102: aload 2
               // 103: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 106: bipush 0
               // 107: bipush 2
               // 108: aconst_null
               // 109: invokestatic com/tpln/core/exts/UIExtsKt.toast$default (Landroid/app/Activity;Ljava/lang/String;IILjava/lang/Object;)V
               // 10c: return
               // 10d: aload 0
               // 10e: getfield com/tpln/module/home/CMHomeActivity$initView$2.this$0 Lcom/tpln/module/home/CMHomeActivity;
               // 111: astore 4
               // 113: new java/lang/StringBuilder
               // 116: dup
               // 117: invokespecial java/lang/StringBuilder.<init> ()V
               // 11a: astore 1
               // 11b: aload 1
               // 11c: getstatic com/tpln/refactor/R$string.teacher_control_tip I
               // 11f: invokestatic com/tpln/core/utils/ResourceUtils.getString (I)Ljava/lang/String;
               // 122: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 125: pop
               // 126: aload 1
               // 127: aload 2
               // 128: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 12b: pop
               // 12c: aload 4
               // 12e: aload 1
               // 12f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 132: bipush 0
               // 133: bipush 2
               // 134: aconst_null
               // 135: invokestatic com/tpln/core/exts/UIExtsKt.toast$default (Landroid/app/Activity;Ljava/lang/String;IILjava/lang/Object;)V
               // 138: aload 3
               // 139: athrow
            }
         },
         0,
         0,
         false,
         14,
         null
      );
      this.observeMsgCount();
      this.startSmartPush();
      if (!AppManagerKt.isInternationChannel()) {
         this.timingUploadSensor();
      }

      if (!NetworkUtilsKt.isNetConnected()) {
         new BaseDialog()
            .create(this)
            .setIsCancelable(false)
            .setIsCanceledOnTouchOutside(false)
            .setTitle(this.getString(string.net_error_hint))
            .setContent(this.getString(string.net_error_check_network_connection))
            .setAccept(this.getString(string.exit), k.a)
            .show();
      }

      DialogManger.INSTANCE.initMainDialogs();
      this.refresh();
   }

   public fun isFive(): Boolean {
      return (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.hasLottieNameFragment("tab/data.json");
   }

   protected fun isHideCompetition(): Boolean {
      var var2: TPSKV = TPSKV.INSTANCE;
      var var1: Boolean;
      if (!Intrinsics.b(TPSKV.INSTANCE.getStudentType(), "2")
         && !Intrinsics.b(var2.getStudentType(), "9")
         && !Intrinsics.b(var2.getStudentType(), "12")
         && !Intrinsics.b(var2.getStudentType(), "13")
         && InternationalConfig.getStatus("mathEntrance")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected fun isShowGrowthTabMenu(): Boolean {
      var var1: Boolean;
      if (this.hasHabitClock() && this.hasGrowthParadiseTab && InternationalConfig.getStatus("growParadise")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected open fun noGrowthTab() {
      this.hasGrowthParadiseTab = false;
      var var1: DialogTag = new DialogTag(DiaLogType.GROWTH_GUIDE);
      var var2: DialogManger = DialogManger.INSTANCE;
      DialogManger.INSTANCE.notifySkip(var1);
      var2.notifySkip(new DialogTag(DiaLogType.GROWTH_BOSS));
   }

   public open fun onConfigurationChanged(newConfig: Configuration) {
      Intrinsics.g(var1, "newConfig");
      super.onConfigurationChanged(var1);
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
      label16: {
         super.onCreate(var1);
         var var2: StringBuilder = new StringBuilder();
         var2.append("首页生命周期监听 onCreate----进入集通知---- ");
         var2.append(this);
         L.e(var2.toString());
         this.exitAppDialog = new ExitAppDialog(this);
         var var3: Intent = this.getIntent();
         if (var3 != null) {
            var1 = var3.getExtras();
            if (var1 != null) {
               var5 = var1.getString("ld_bus_key_to_change_home_fragment");
               break label16;
            }
         }

         var5 = null;
      }

      if (var5 != null) {
         this.avGameToHome();
      }
   }

   protected open fun onDestroy() {
      super.onDestroy();
      var var3: StringBuilder = new StringBuilder();
      var3.append("首页生命周期监听 onDestroy----进入集通知---- ");
      var3.append(this);
      L.e(var3.toString());
      (ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider).isLogin(false);
      this.isShowGrowthRedPoint = false;
      if (this.exitAppDialog != null) {
         this.exitAppDialog.dismiss();
      }

      this.exitAppDialog = null;

      var var10000: Exception;
      label243: {
         try {
            this.hideMedPlusAvLoaidng();
            EnNettyKt.destroyEnNetty();
            var37 = this.growthParadiseGuideDialog;
         } catch (Exception var34) {
            var10000 = var34;
            break label243;
         }

         if (var37 != null) {
            try {
               var37.onActivityDestroyed();
            } catch (Exception var33) {
               var10000 = var33;
               break label243;
            }
         }

         try {
            DialogManger.INSTANCE.onDestroy();
            LocationUtils.Companion.unregister();
            this.timerTaskUpdateSmartPushCancel();
            var38 = this.mScreenStatusController;
         } catch (Exception var32) {
            var10000 = var32;
            break label243;
         }

         if (var38 != null) {
            try {
               var38.stopListener();
            } catch (Exception var31) {
               var10000 = var31;
               break label243;
            }
         }

         try {
            var39 = this.competitionGuideDialog;
         } catch (Exception var30) {
            var10000 = var30;
            break label243;
         }

         if (var39 != null) {
            try {
               var39.toDismiss();
            } catch (Exception var29) {
               var10000 = var29;
               break label243;
            }
         }

         try {
            var40 = this.lotteryDialog;
         } catch (Exception var28) {
            var10000 = var28;
            break label243;
         }

         if (var40 != null) {
            try {
               var40.toDismiss();
            } catch (Exception var27) {
               var10000 = var27;
               break label243;
            }
         }

         try {
            var41 = this.talentGuideDialog;
         } catch (Exception var26) {
            var10000 = var26;
            break label243;
         }

         if (var41 != null) {
            try {
               var41.toDismiss();
            } catch (Exception var25) {
               var10000 = var25;
               break label243;
            }
         }

         try {
            var42 = this.growthParadiseGuideDialog;
         } catch (Exception var24) {
            var10000 = var24;
            break label243;
         }

         if (var42 != null) {
            try {
               var42.toDismiss();
            } catch (Exception var23) {
               var10000 = var23;
               break label243;
            }
         }

         try {
            var43 = this.growthParadiseHintDialog;
         } catch (Exception var22) {
            var10000 = var22;
            break label243;
         }

         if (var43 != null) {
            try {
               var43.toDismiss();
            } catch (Exception var21) {
               var10000 = var21;
               break label243;
            }
         }

         label186: {
            try {
               if (AppManagerKt.isInternationChannel()) {
                  break label186;
               }

               this.unregisterReceiver(this.timingReceiver);
               var44 = this.alarmManager;
            } catch (Exception var20) {
               var10000 = var20;
               break label243;
            }

            if (var44 != null) {
               try {
                  var44.cancel(this.pendingIntent);
               } catch (Exception var19) {
                  var10000 = var19;
                  break label243;
               }
            }
         }

         try {
            this.unregisterReceiver(this.messageReceiver);
            this.unregisterReceiver(this.simStateReceiver);
            this.unregisterReceiver(this.taskReceiver);
            var45 = this.stuHomeworkDialog;
         } catch (Exception var18) {
            var10000 = var18;
            break label243;
         }

         if (var45 != null) {
            try {
               var45.dismiss();
            } catch (Exception var17) {
               var10000 = var17;
               break label243;
            }
         }

         try {
            if (this.eyeProtectionRegisterStatus) {
               this.unregisterReceiver(this.eyeProtectionReceiver);
            }
         } catch (Exception var16) {
            var10000 = var16;
            break label243;
         }

         label167: {
            try {
               ImageLoaderUtil.getInstance().clearMemoryCache(this.getApplication());
               MyUtils.clearTime();
               if (!this.mStoryBindStatue) {
                  break label167;
               }

               var47 = this.mStoryMp3Service;
            } catch (Exception var15) {
               var10000 = var15;
               break label243;
            }

            if (var47 != null) {
               try {
                  this.unbindService(var47);
                  this.mStoryBindStatue = false;
               } catch (Exception var14) {
                  var10000 = var14;
                  break label243;
               }
            }
         }

         try {
            this.stopService(new Intent(this, SilentDownloadService::class.java));
            this.getContentResolver().unregisterContentObserver(this.appDataObserver);
            PreLoadManager.INSTANCE.release();
            var49 = this.mcommonSensorsUtils;
         } catch (Exception var13) {
            var10000 = var13;
            break label243;
         }

         if (var49 != null) {
            try {
               var49.releaseSensors();
            } catch (Exception var12) {
               var10000 = var12;
               break label243;
            }
         }

         try {
            var50 = this.mMedPlusAudiovisualUtils;
         } catch (Exception var11) {
            var10000 = var11;
            break label243;
         }

         if (var50 != null) {
            try {
               var50.releaseMedPlusAvLdBus();
            } catch (Exception var10) {
               var10000 = var10;
               break label243;
            }
         }

         try {
            var51 = this.deskTopOpenDialog;
         } catch (Exception var9) {
            var10000 = var9;
            break label243;
         }

         var var1: Boolean;
         var1 = false;
         label141:
         if (var51 != null) {
            var1 = false;

            try {
               if (!var51.isShowing()) {
                  break label141;
               }
            } catch (Exception var8) {
               var10000 = var8;
               break label243;
            }

            var1 = true;
         }

         if (!var1) {
            return;
         }

         try {
            if (this.isFinishing() || this.isDestroyed()) {
               return;
            }

            var52 = this.deskTopOpenDialog;
         } catch (Exception var7) {
            var10000 = var7;
            break label243;
         }

         if (var52 == null) {
            return;
         }

         try {
            var52.dismiss();
            return;
         } catch (Exception var6) {
            var10000 = var6;
         }
      }

      var var4: EnCrashUtils = EnCrashUtils.a;
      var var5: StringBuilder = new StringBuilder();
      var5.append("服务解绑error");
      var5.append(var10000.getMessage());
      var4.c("UNK003", var5.toString(), new AppUndecidedCrash());
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
      Intrinsics.g(var2, "event");
      var var3: Boolean;
      if (!GlobalStaticVariables.isChuangerxin && var1 == 4 && var2.getAction() == 0) {
         var3 = this.childOnKeyDown(var1, var2);
      } else {
         var3 = super.onKeyDown(var1, var2);
      }

      return var3;
   }

   protected open fun onNewIntent(intent: Intent?) {
      label16: {
         super.onNewIntent(var1);
         if (var1 != null) {
            var var2: Bundle = var1.getExtras();
            if (var2 != null) {
               var3 = var2.getString("ld_bus_key_to_change_home_fragment");
               break label16;
            }
         }

         var3 = null;
      }

      if (var3 != null) {
         this.avGameToHome();
         this.mAvGameBackToHome = null;
      }

      LDBus.INSTANCE.sendSpecial("action.home_refresh_power_warn", "");
   }

   public open fun onOptionsMenuClosed(menu: Menu?) {
      super.onOptionsMenuClosed(var1);
      this.stopPlay();
   }

   protected open fun onPause() {
      if (this.netTypeChangeDialog != null) {
         this.netTypeChangeDialog.dismiss();
      }

      super.onPause();
      this.stopDisorderlyPrice();
      this.priceShowCount = this.priceLeaveCount;
      this.refreshHabitConfig();
   }

   protected open fun onRestart() {
      super.onRestart();
      this.repeatLoadData();
      this.unRegisterGrowthParadiseReceiver();
   }

   protected open fun onRestoreInstanceState(savedInstanceState: Bundle) {
      Intrinsics.g(var1, "savedInstanceState");
      super.onRestoreInstanceState(var1);
      var var2: StringBuilder = new StringBuilder();
      var2.append("首页生命周期监听 onRestoreInstanceState----进入集通知---- ");
      var2.append(this);
      L.e(var2.toString());
   }

   protected open fun onResume() {
      super.onResume();
      if (!this.isfirst && AppManagerKt.isSupportDeskTop() && AppManagerKt.getDeviceType() === PadType.I5 && AppManagerKt.getDeviceType() === PadType.I5NORMAL) {
         DeskTopUtil.INSTANCE.initSelectVersionType();
      }

      EnBookConstantsKt.setEnBookLogUploading(false);
      var var1: TPSKV = TPSKV.INSTANCE;
      ConstantsKt.setLexiconStatus(TPSKV.INSTANCE, false);
      if (!AppManagerKt.isInternationChannel() && !this.isUploadLocation && !TPSKVExtKt.getEnginee(var1)) {
         this.getMViewModel().studentDayLocationRecord(new Function1<java.lang.Boolean, Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@Nullable java.lang.Boolean var1) {
               if (Intrinsics.b(var1, java.lang.Boolean.FALSE)) {
                  CMHomeActivity.access$checkAndUploadLocation(this.this$0);
               } else {
                  CMHomeActivity.access$setUploadLocation$p(this.this$0, true);
               }
            }
         });
      }

      this.onResumeLoadTask();
      CrashPortrayHelper.INSTANCE.getBandageList();
      this.hideMedPlusAvLoaidng();
   }

   public open fun onResumeLoadTask() {
      this.$$delegate_0.onResumeLoadTask();
   }

   protected open fun onSaveInstanceState(outState: Bundle) {
      Intrinsics.g(var1, "outState");
      super.onSaveInstanceState(var1);
      var var2: StringBuilder = new StringBuilder();
      var2.append("首页生命周期监听 onSaveInstanceState----进入集通知---- ");
      var2.append(this);
      L.e(var2.toString());
   }

   protected open fun onStart() {
      super.onStart();
      this.getMHandler().postDelayed(new r(this), 150L);
   }

   public open fun onTabChangedExt(tabId: String?) {
      if (!this.jumpStuCenterAuto) {
         if (InternationalConfig.getStatus("planner")) {
            LDBus.INSTANCE.sendSpecial("switch_tab_get_planner_task_msg", "");
         }

         var var2: TPSKV = TPSKV.INSTANCE;
         if (TPSKV.INSTANCE.getUsePreloadRes()) {
            LDBus.INSTANCE.sendSpecial("switch_tab_get_av_preload_info_msg", "");
         }

         L.e("获取首页作业弹框数据---使用netty优化，判断有没有收到需要请求的通知");
         if (TPSKVExtKt.needRequestTaskList(var2)) {
            LDBus.INSTANCE.sendSpecial("GET_HOMEWORK_DIALOG_DATA", java.lang.Boolean.TRUE);
            TPSKVExtKt.setNeedRequestTaskList(var2, false);
         }
      }

      var var3: LDBus = LDBus.INSTANCE;
      LDBus.INSTANCE.sendSpecial("LD_BUS_NETTY_CHECK_CONNECT", "");
      var3.sendSpecial("ld_bus_refresh_growth_boss", "");
      var3.sendSpecial("ALL_TAB_CHANGED", "");
      if (var1 != null) {
         this.checkUserHasDeskTopPermission(var1);
      }
   }

   public open fun onTouchEvent(event: MotionEvent?): Boolean {
      return super.onTouchEvent(var1);
   }

   protected open fun onUserLeaveHint() {
      super.onUserLeaveHint();
      this.stopPlay();
   }

   public fun openGrowthParadise() {
      if (this.checkGrowthParadiseEnv()) {
         this.isShowGrowthRedPoint = false;
         this.updateMsgCount(TabBottomMenuType.GROWTH);
         EyeAidlService.show(1);
         this.subOpenGrowthParadise();
      }
   }

   public fun registerGrowthParadiseReceiver() {
      if (this.hasHabitClock() && !this.isRegisterGrowthParadiseReceiver) {
         this.registerReceiver(this.growthParadiseGameReceiver, new IntentFilter("cocos_game_back_to_ienglish"));
         this.isRegisterGrowthParadiseReceiver = true;
      }
   }

   public open fun resumeRemoteData() {
      super.resumeRemoteData();
      this.refresh();
   }

   protected fun selectItem(position: Int) {
      var var2: Int = this.getCurrentPosition();
      if (var2 == null || var2 != var1) {
         (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.selectItem(var1);
      }
   }

   public open fun showExit(dataMode: ExitAppModel?) {
      if (var1 != null) {
         if (this.exitAppDialog != null) {
            this.exitAppDialog.updateExitDialog(var1);
         }

         if (this.exitAppDialog != null) {
            this.exitAppDialog.setOnExitCheckListener(new onExitCheckListener(this) {
               final CMHomeActivity this$0;

               {
                  this.this$0 = var1;
               }

               public void cancel() {
                  var var1: ExitAppDialog = CMHomeActivity.access$getExitAppDialog$p(this.this$0);
                  if (var1 != null) {
                     var1.dismiss();
                  }
               }

               public void exit() {
                  CMHomeActivity.access$modifySmartPushTimerStatus(this.this$0);
                  if (!NetworkUtilsKt.isNetConnected()) {
                     CMHomeActivity.access$forceExit(this.this$0);
                  } else {
                     if (this.this$0.getMIsRealExit()) {
                        CMHomeActivity.access$loginOut(this.this$0);
                     } else {
                        this.this$0.setClickLoginOut(true);
                        LoginUtilsKt.logOut();
                     }
                  }
               }
            });
         }

         if (this.exitAppDialog != null) {
            this.exitAppDialog.show();
         }
      }
   }

   protected fun showExitDialog() {
      var var2: Int = this.getCurrentPosition();
      if (var2 != null && var2 == 0) {
         var var3: Fragment = (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.getCurrentFragment();
         var var1: Boolean;
         if (var3 == null) {
            var1 = true;
         } else {
            var1 = var3 is HomeFragment;
         }

         if (var1) {
            var var4: HomeFragment = var3 as HomeFragment;
            if (var3 as HomeFragment != null) {
               var4.setStartReading(false);
            }

            if (var4 != null) {
               var4.setStopVideo();
            }
         }
      }

      if (!NetworkUtilsKt.isNetConnected()) {
         this.forceExit();
      } else {
         this.getMViewModel().uploadReadInfo(false, new Function0<Unit>(this) {
            final CMHomeActivity this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final void invoke() {
               this.this$0.getMViewModel().getDayTotalRead(new Function2<java.lang.Boolean, ExitAppModel, Unit>(this.this$0) {
                  final CMHomeActivity this$0;

                  public final void invoke(boolean var1, @Nullable ExitAppModel var2) {
                  }
               });
            }
         });
      }
   }

   public fun showLowVersionDialog(paramContent: String?) {
      if (!this.isFinishing()) {
         var var4: Dialog = new Dialog(this);
         var4.setCancelable(false);
         var var3: Window = var4.getWindow();
         if (var3 != null) {
            var3.setBackgroundDrawableResource(17170445);
         }

         var var6: View = LayoutInflater.from(this).inflate(layout.dialog_initiation_notickets, null, false);
         var var9: ImageView = var6.findViewById(id.initiation_icon_rules_bg) as ImageView;
         var var8: TextView = var6.findViewById(id.initiation_rules_tv) as TextView;
         var var13: ImageView = var6.findViewById(id.initiation_rules_know) as ImageView;
         var var7: TextView = var6.findViewById(id.initiation_know_tv) as TextView;
         if (ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_common_icon_bg_ticket_dialog") != null) {
            var13.setImageResource(drawable.initiation_rules_know_i5);
            Intrinsics.f(var8, "rules_tv_text");
            ThemeExpandKt.setViewThemeColor(var8, "theme_common_color_plugin_dialog_tip");
            Intrinsics.f(var7, "reStart_tv_text");
            ThemeExpandKt.setViewThemeColor(var7, "theme_common_color_plugin_dialog_btn_text_color");
         }

         var9.setBackgroundResource(drawable.initiation_ticket_bg);
         var8.setText(var1);
         var var14: Window = var4.getWindow();
         var var10: LayoutParams = null;
         if (var14 != null) {
            var10 = var14.getAttributes();
         }

         if (var10 != null) {
            var10.y = -100;
         }

         var3 = var4.getWindow();
         if (var3 != null) {
            var3.setAttributes(var10);
         }

         var4.setContentView(var6);
         var4.show();
         var13.setOnClickListener(new com.tpln.module.home.a(var4));
      }
   }

   public open fun showORHideBottomBar(isShow: Boolean?) {
      if (this.lastTabId != 0) {
         (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.showTabView();
         L.e("home activity showTabView true");
      } else {
         if (var1 != null && !Intrinsics.b(var1, java.lang.Boolean.TRUE)) {
            (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.hideTabView();
         } else {
            (this.getBinding() as ActivityAppHomeRootBinding).hpHomeRoot.showTabView();
         }
      }
   }

   public fun showSkipBookDialog(it: JumpBookModel?, type: Int) {
      var var3: FragmentActivity = Utils.getTopActivity();
      Intrinsics.f(var3, "getTopActivity()");
      var var4: JumpBookDialog = new JumpBookDialog(var3);
      var4.createDialog();
      if (var1 != null) {
         var4.setData(var1);
      }

      var4.setOnDialogClickListener(new OnSkipDialogClickListener(var1, this, var4, var2) {
         final JumpBookModel $it;
         final JumpBookDialog $jumpBookDialog;
         final int $type;
         final CMHomeActivity this$0;

         {
            this.$it = var1;
            this.this$0 = var2;
            this.$jumpBookDialog = var3;
            this.$type = var4;
         }

         public void spendGoldSkip(@NotNull HashMap<java.lang.String, SkipReasonListBean> var1) {
            Intrinsics.g(var1, "skipReasonListBean");
            var var2: SecurityProvider = CMHomeActivity.access$getSecurityProvider$p(this.this$0);
            if (var2 != null) {
               var2.openThePasswordBox(Utils.getTopActivity(), 2, 11, new OnPwdListener(var1, this.$it, this.this$0, this.$jumpBookDialog, this.$type) {
                  final JumpBookModel $it;
                  final JumpBookDialog $jumpBookDialog;
                  final HashMap<java.lang.String, SkipReasonListBean> $skipReasonListBean;
                  final int $type;
                  final CMHomeActivity this$0;

                  public void onPwdCheckSuccess(@Nullable FragmentActivity var1, int var2) {
                  }
               });
            }
         }

         public void toSkipRules() {
            var var2: java.lang.String;
            if (this.$it != null) {
               var2 = this.$it.getRuleUrl();
            } else {
               var2 = null;
            }

            TPWebViewExtsKt.openPortraitWeb$default(var2, null, 2, null);
         }
      });
      var4.onShow();
   }

   public fun stopStoryMp3() {
      if (this.mStoryMp3Service != null) {
         this.mStoryMp3Service.stopStoryMp3();
      }
   }

   public open fun subOpenGrowthParadise() {
   }

   public open fun switchTabNoticePlanner(intent: Intent) {
      Intrinsics.g(var1, "intent");
      this.$$delegate_0.switchTabNoticePlanner(var1);
   }

   companion object Companion private constructor() {
      public const val BACK_TO_I_ENGLISH_ACTION: String
      public const val LD_KEY_UPDATE_MSG_COUNT: String

   }

   private inner class DisorderlyPriceRunnable : Runnable {
      CMHomeActivity this$0;

      init {
         this.this$0 = var1;
      }

      public override fun run() {
         CMHomeActivity.access$setPriceShowCount$p(this.this$0, CMHomeActivity.access$getPriceShowCount$p(this.this$0) - 1);
         CMHomeActivity.access$setPriceLeaveCount$p(this.this$0, CMHomeActivity.access$getPriceShowCount$p(this.this$0));
         if (CMHomeActivity.access$getPriceShowCount$p(this.this$0) >= 0) {
            CMHomeActivity.access$showDisorderlyPrice(this.this$0);
            CMHomeActivity.access$getMHandler(this.this$0).postDelayed(this, 300000L);
         } else {
            CMHomeActivity.access$getMHandler(this.this$0).removeCallbacks(this);
         }
      }
   }
}
