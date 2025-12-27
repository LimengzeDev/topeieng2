package com.tpln.habitclock.activity

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alibaba.android.arouter.facade.Postcard
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.android.deskclock.Callback.Stub
import com.android.deskclock.provider.Alarm
import com.tpln.core.exts.ContextKt
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.router.provider.ConnectionCallback
import com.tpln.core.router.provider.IAppControlProvider
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.MyUtilsKt
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.function.FunctionsKt
import com.tpln.crossprocess.ClockProvider
import com.tpln.habitclock.R.anim
import com.tpln.habitclock.R.drawable
import com.tpln.habitclock.R.layout
import com.tpln.habitclock.R.string
import com.tpln.habitclock.adapter.HabitCardAdapter
import com.tpln.habitclock.bean.CheckControlModel
import com.tpln.habitclock.bean.EnterIReadingEntity
import com.tpln.habitclock.bean.HabitClockAllDataBean
import com.tpln.habitclock.bean.HabitClockBean
import com.tpln.habitclock.databinding.ActivityHabitClockBinding
import com.tpln.habitclock.databinding.HabitClockTitleLayoutBinding
import com.tpln.habitclock.dialog.ClockDialogFragment
import com.tpln.habitclock.dialog.ControlTipsDialog
import com.tpln.habitclock.dialog.HomeEnterEngErrorDialog
import com.tpln.habitclock.dialog.TipsDialogFragment
import com.tpln.habitclock.util.ExtsKt
import com.tpln.habitclock.util.HabitUtils
import com.tpln.habitclock.viewmodel.HabitClockViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.Success
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import java.util.ArrayList
import java.util.Date
import java.util.NoSuchElementException
import java.util.concurrent.TimeUnit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(name = "习惯闹钟", path = "/habitclock/home")
class HabitClockActivity : HabitClockBaseActivity<ActivityHabitClockBinding> {
   @JvmStatic
   public java.lang.String BROADCAST_KEY = "com.tope365.readapp.COMING_SOON_BRODCAST";
   @JvmStatic
   public java.lang.String BROADCAST_KEY_NEW_CHINESE = "com.tope365.readapp.COMING_SOON_BRODCAST_NEWCHINESE";
   @JvmStatic
   public HabitClockActivity.Companion Companion = new HabitClockActivity.Companion(null);
   @JvmStatic
   public java.lang.String KILL_APP_BRODCAST_KEY = "com.tope365.readapp.KILL_APP_BRODCAST";
   @JvmStatic
   public java.lang.String KILL_APP_BRODCAST_KEY_NEWCHINESE = "com.tope365.readapp.KILL_APP_BRODCAST_NEWCHINESE";
   @JvmStatic
   public java.lang.String TAG = "HabitClockActivity";

   private final val adapter: HabitCardAdapter
   private final var currentOpenPkg: String
   private final var englishHabit: HabitClockBean?
   private final var habit: HabitClockBean?
   private final var mCheckControlModel: CheckControlModel?
   private final val mKeyPayNotify: String
   private final val mKeySendPayNotify: String
   private final var mPayInfoNeedNotify: Boolean
   private final var mProvider: ClockProvider = ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider
   private final var openChinese: Boolean
   private final var scheduler: Disposable?
   public final val viewModel: HabitClockViewModel
      public final get() {
         return this.viewModel$delegate.getValue() as HabitClockViewModel;
      }



   private fun addDailyHabit() {
      ARouter.getInstance().build("/habitclock/alarm_daily").withTransition(anim.anim_enter, anim.anim_exit).navigation(this);
   }

   private fun canUseIChinese() {
      AppInstallUtilsKt.registerTPPackageReceiver();
      if (AppInstallUtilsKt.isInstallApkByName("com.tpln.ichinese", this)) {
         if (AppManagerKt.isInternationChannel()) {
            AppManagerKt.openPackageNameAPK("com.tpln.ichinese");
         } else {
            this.getViewModel().requestControl();
         }
      } else {
         TipsDialogFragment.Companion
            .newInstance(
               "",
               ResourceUtils.getString(string.habit_home_chinese_download_tip),
               null,
               ResourceUtils.getString(string.dialog_btn_tip_def),
               <unrepresentable>.INSTANCE
            )
            .show(this.getSupportFragmentManager(), "ClockDialog");
      }
   }

   private fun deposeTime() {
      if (this.scheduler != null) {
         this.scheduler.dispose();
      }

      this.scheduler = null;
      this.mCheckControlModel = null;
      this.openChinese = false;
   }

   @JvmStatic
   fun `initObserve$lambda-10`(var0: HabitClockActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var4: CheckControlModel = (var1 as Success).getData() as CheckControlModel;
         var0.mCheckControlModel = var4;
         if (var4 != null) {
            var var3: java.util.List = var4.getTimeSlot();
            var var2: Boolean;
            if (var3 != null && !var3.isEmpty()) {
               var2 = false;
            } else {
               var2 = true;
            }

            if (var2) {
               var0.openIChinese(var4);
            } else if (var4.checkInControl(new Date())) {
               new ControlTipsDialog(var0, var4.getTimeSlot(), false, null, 8, null).show();
            } else if (!var4.getShow()) {
               new ControlTipsDialog(var0, var4.getTimeSlot(), true, new Function0<Unit>(var0, var4) {
                  final CheckControlModel $checkControlModel;
                  final HabitClockActivity this$0;

                  public final void invoke() {
                  }
               }).show();
            } else {
               var0.openIChinese(var4);
            }
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: HabitClockActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         label69: {
            var var8: Success = var1 as Success;
            var var10: java.util.List = (var1 as Success).getData() as java.util.List;
            if (var10 != null) {
               var var9: java.util.Iterator = var10.iterator();
               var var11: Any = null;
               var var2: Boolean = false;

               while (var9.hasNext()) {
                  var var7: Any = var9.next();
                  if (Intrinsics.b("iChinese", (var7 as EnterIReadingEntity).getAppName())) {
                     if (var2) {
                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                     }

                     var11 = var7;
                     var2 = true;
                  }
               }

               if (!var2) {
                  throw new NoSuchElementException("Collection contains no element matching the predicate.");
               }

               var12 = var11 as EnterIReadingEntity;
               if (var11 as EnterIReadingEntity != null) {
                  break label69;
               }
            }

            var var17: java.util.List = var8.getData() as java.util.List;
            var12 = null;
            if (var17 != null) {
               var var16: java.util.Iterator = var17.iterator();
               var var13: Any = null;
               var var14: Boolean = false;

               while (var16.hasNext()) {
                  var var15: Any = var16.next();
                  if (Intrinsics.b("iReading", (var15 as EnterIReadingEntity).getAppName())) {
                     if (var14) {
                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                     }

                     var13 = var15;
                     var14 = true;
                  }
               }

               if (!var14) {
                  throw new NoSuchElementException("Collection contains no element matching the predicate.");
               }

               var12 = var13 as EnterIReadingEntity;
            }
         }

         if (var12 != null) {
            if (var12.isEnter() == 1) {
               var0.canUseIChinese();
            } else {
               TipsDialogFragment.Companion
                  .newInstance("", var12.getMessage(), null, ResourceUtils.getString(string.dialog_btn_tip_def), <unrepresentable>.INSTANCE)
                  .show(var0.getSupportFragmentManager(), "ClockDialog");
            }
         } else {
            UIExtsKt.toast(var0, string.data_error_call_customer_service);
         }
      } else if (var1 is Error) {
         UIExtsKt.toast$default(var0, (var1 as Error).getMessage(), 0, 2, null);
      }
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: HabitClockActivity, var1: Int) {
      Intrinsics.g(var0, "this$0");
      var var2: Boolean = true;
      if (var1 == null || var1 != 1) {
         var2 = false;
      }

      ExtsKt.setDailyHabitOpen(TPSKV.INSTANCE, var2);
      var0.setDailyVisible();
   }

   @JvmStatic
   fun `initObserve$lambda-17`(var0: HabitClockActivity, var1: java.lang.Boolean) {
      Intrinsics.g(var0, "this$0");
      if (!var1) {
         var var2: RelativeLayout = (var0.getBinding() as ActivityHabitClockBinding).rlNotice;
         Intrinsics.f(var2, "");
         ViewKt.visible(var2);
         ViewKt.clickDelay$default(var2, new Function1<RelativeLayout, Unit>(var2) {
            final RelativeLayout $this_apply;

            public final void invoke(@NotNull RelativeLayout var1) {
            }
         }, 0, 0, false, 14, null);
      }
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: HabitClockActivity, var1: HabitClockAllDataBean) {
      Intrinsics.g(var0, "this$0");
      if (ExtsKt.isEnglish()) {
         var var5: ArrayList = var1.getLearnHabits();
         if (var5 != null) {
            for (HabitClockBean var6 : var5) {
               if (var6.getNewHabitTime() > 0) {
                  var6.setNewHabitTime(true);
               }
            }
         }
      }

      var var13: ArrayList = var1.getLearnHabits();
      var var2: Boolean;
      if (var13 != null && !var13.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         ExtsKt.setLearnHabitId(TPSKV.INSTANCE, (var1.getLearnHabits().get(0) as HabitClockBean).getHabitId());
      }

      var13 = var1.getLearnHabits();
      if (var13 != null) {
         for (HabitClockBean var8 : var13) {
            if (var8.getHabitSubjectType() == 1 && FunctionsKt.isChildAgeStage()) {
               var var23: java.lang.String = ResourceUtils.getString(string.habit_ienglish_learning_name_child);
               var var16: java.lang.String = var23;
               if (var23 == null) {
                  var16 = "";
               }

               var8.setHabitName(var16);
            }
         }
      }

      var var17: TPSKV = TPSKV.INSTANCE;
      var var4: Boolean;
      if (var1.isLearnHabitOn() == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      ExtsKt.setLearnHabitOpen(var17, var4);
      var var24: java.util.Iterator = null;
      var0.habit = null;
      AppInstallUtilsKt.registerTPPackageReceiver();
      var var28: ArrayList = var1.getLearnHabits();
      if (var28 != null && !var28.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         var0.habit = var1.getLearnHabits().get(0) as HabitClockBean;
         var var29: java.util.Iterator = var1.getLearnHabits().iterator();

         do {
            var13 = var24;
            if (!var29.hasNext()) {
               break;
            }

            var13 = (ArrayList)var29.next();
            if ((var13 as HabitClockBean).getHabitSubjectType() == 2) {
               var2 = true;
            } else {
               var2 = false;
            }
         } while (!var2);

         var var19: HabitClockBean = var13 as HabitClockBean;
         if (var13 as HabitClockBean != null) {
            ExtsKt.setHabitChineseDuration(TPSKV.INSTANCE, (long)var19.getHabitTime() * 60L);
         }

         if ((var1.getLearnHabits().get(0) as HabitClockBean).isFinished() == 1) {
            var0.mProvider.skipAlarm((var1.getLearnHabits().get(0) as HabitClockBean).getHabitId());
            var0.mProvider.skipAlarm((var1.getLearnHabits().get(0) as HabitClockBean).getHabitId() * (long)2);
         } else {
            var24 = var1.getLearnHabits().iterator();
            var var20: java.lang.String = "";

            while (var24.hasNext()) {
               var var30: HabitClockBean = var24.next() as HabitClockBean;
               var var33: StringBuilder = new StringBuilder();
               var33.append(var20);
               var33.append(var30.getHabitName());
               var33.append(' ');
               var33.append(var30.getHabitTime());
               var33.append("min    ");
               var20 = var33.toString();
            }

            var var26: HabitUtils = HabitUtils.INSTANCE;
            var var31: ClockProvider = var0.mProvider;
            Intrinsics.f(var0.mProvider, "mProvider");
            var var34: Any = var1.getLearnHabits().get(0);
            Intrinsics.f(var34, "it.learnHabits[0]");
            var26.addClock(var31, var34 as HabitClockBean, true, false, var20);
         }
      } else if (AppManagerKt.isSupportDeskTop() && !ExtsKt.dailyHabitIsOpen(var17)) {
         var0.mProvider.deleteAlarmByType(Alarm.o, null);
         var0.mProvider.deleteAlarmByType(Alarm.p, null);
      }

      label89: {
         var13 = var1.getDailyHabits();
         if (var13 != null) {
            var2 = false;
            if (!var13.isEmpty()) {
               break label89;
            }
         }

         var2 = true;
      }

      if (!var2 && (!AppManagerKt.isSupportDeskTop() || ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE))) {
         for (HabitClockBean var27 : var1.getDailyHabits()) {
            if (var27.isFinished() == 1) {
               var0.mProvider.skipAlarm(var27.getHabitId());
            } else {
               var var32: HabitUtils = HabitUtils.INSTANCE;
               var var22: ClockProvider = var0.mProvider;
               Intrinsics.f(var0.mProvider, "mProvider");
               HabitUtils.addClock$default(var32, var22, var27, false, false, null, 16, null);
            }
         }
      }

      var0.adapter.addData(var1.getDailyHabits());
   }

   private fun openIChinese(checkControlModel: CheckControlModel) {
      var var2: IAppControlProvider = ARouter.getInstance().navigation(IAppControlProvider.class) as IAppControlProvider;
      if (var2 != null) {
         var2.openIChinese();
      }

      if (this.scheduler == null) {
         this.scheduler = Observable.r(1L, TimeUnit.SECONDS).t(AndroidSchedulers.a()).D(new m(var1, this));
      }
   }

   @JvmStatic
   fun `openIChinese$lambda-20$lambda-19`(var0: CheckControlModel, var1: HabitClockActivity, var2: java.lang.Long) {
      Intrinsics.g(var0, "$checkControlModel");
      Intrinsics.g(var1, "$this_run");
      var var3: Boolean = var0.checkKillApp(System.currentTimeMillis());
      var var4: StringBuilder = new StringBuilder();
      var4.append("checkKillApp:");
      var4.append(var3);
      L.d(var4.toString());
      if (var1.openChinese && var0.checkComingSoon(System.currentTimeMillis())) {
         var1.sendBroadcast(new Intent("com.tope365.readapp.COMING_SOON_BRODCAST_NEWCHINESE"));
      }

      if (var3) {
         var1.sendBroadcast(new Intent("com.tope365.readapp.KILL_APP_BRODCAST_NEWCHINESE"));
         var1.deposeTime();
      }
   }

   private fun refreshData() {
      AppInstallUtilsKt.registerTPPackageReceiver();
      if (AppManagerKt.isSupportDeskTop() && !ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE)) {
         this.getViewModel().requestAllUnFinishedHabits();
      } else {
         this.mProvider.deleteAlarms(new Stub(this) {
            final HabitClockActivity this$0;

            public void onFail() {
            }

            public void onSuccess() {
            }
         });
      }
   }

   private fun setDailyVisible() {
      AppInstallUtilsKt.registerTPPackageReceiver();
      if (AppManagerKt.isSupportDeskTop() && !ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE)) {
         var var3: TextView = (this.getBinding() as ActivityHabitClockBinding).tvDailyName;
         Intrinsics.f(var3, "binding.tvDailyName");
         ViewKt.gone(var3);
         var var4: RecyclerView = (this.getBinding() as ActivityHabitClockBinding).rvDaily;
         Intrinsics.f(var4, "binding.rvDaily");
         ViewKt.gone(var4);
      } else {
         var var1: TextView = (this.getBinding() as ActivityHabitClockBinding).tvDailyName;
         Intrinsics.f(var1, "binding.tvDailyName");
         ViewKt.visible(var1);
         var var2: RecyclerView = (this.getBinding() as ActivityHabitClockBinding).rvDaily;
         Intrinsics.f(var2, "binding.rvDaily");
         ViewKt.visible(var2);
      }
   }

   @SuppressLint(["StringFormatInvalid"])
   private fun showClockDialog(habit: HabitClockBean) {
      ClockDialogFragment.Companion.newInstance(var1, new Function1<HabitClockBean, Unit>(this) {
         final HabitClockActivity this$0;

         public final void invoke(@Nullable HabitClockBean var1) {
         }
      }).show(this.getSupportFragmentManager(), "ClockDialog");
   }

   public fun addLearnHabit() {
      var var1: Bundle = new Bundle();
      var1.putParcelable("habit", this.habit);
      ARouter.getInstance().build("/habitclock/alarm_learning").with(var1).navigation(this);
   }

   public open fun bindVm(): BaseViewModel {
      return this.getViewModel();
   }

   public open fun getLayoutId(): Int {
      return layout.activity_habit_clock;
   }

   public fun go(isEnglish: Boolean, supportToDeskTop: Boolean) {
      if (var1) {
         if (ExtsKt.isChinese()) {
            if (var2) {
               AppManagerKt.openPackageNameAPK("com.tpln.clauncher");
            } else {
               var var3: TPSKV = TPSKV.INSTANCE;
               if (StringsKt.P(TPSKV.INSTANCE.getPowerApp(), "1", false, 2, null)) {
                  if (var3.getEnglish102IsRenew()) {
                     var var6: java.lang.String = this.getString(string.home_english102_is_renew);
                     Intrinsics.f(var6, "getString(string.home_english102_is_renew)");
                     new HomeEnterEngErrorDialog(this, var6).show();
                  } else if (MyUtilsKt.isPastDate(var3.getEngInvalidTime())) {
                     var var7: java.lang.String = this.getString(string.home_english_is_out);
                     Intrinsics.f(var7, "getString(string.home_english_is_out)");
                     new HomeEnterEngErrorDialog(this, var7).show();
                  } else {
                     MyUtilsKt.toOtherApp$default("iEnglish_Main", this, true, "iEnglish", true, 0, 32, null);
                  }
               } else {
                  UIExtsKt.toast(this, string.personal_expired);
               }
            }
         } else {
            var var8: Postcard = ContextKt.navigation(this, "/maincomponent/main");
            if (var8 != null) {
               var8.navigation();
            }

            this.sendBroadcast(new Intent("Get_Read_centent"));
            this.finish();
         }
      } else if (ExtsKt.isChinese()) {
         for (Activity var5 : MyUtilsKt.getMActivityList()) {
            var var9: java.lang.String = var5.getComponentName().getClassName();
            Intrinsics.f(var9, "activity.componentName.className");
            if (!StringsKt.P(var9, "HomeActivity", false, 2, null)) {
               var5.finish();
            }
         }
      } else if (this.mPayInfoNeedNotify) {
         LDBus.INSTANCE.sendSpecial(this.mKeySendPayNotify, "");
      } else {
         this.getViewModel().requestEnterApp();
      }
   }

   public open fun initData() {
      var var1: Bundle = this.getIntent().getExtras();
      if (var1 != null) {
         this.mPayInfoNeedNotify = var1.getBoolean("payInfoNeedNotify", false);
      }

      this.mProvider.bind(this, new ConnectionCallback(this) {
         final HabitClockActivity this$0;

         public void onConnection() {
         }

         public void onDisConnection() {
         }
      });
   }

   public open fun initObserve() {
      this.getViewModel().getAllUnFinishedHabits().observe(this, new j(this));
      this.getViewModel().checkControl().observe(this, new l(this));
      var var1: LDBus = LDBus.INSTANCE;
      LDBus.INSTANCE.observer("send_open", new Function1<Object, Unit>(this) {
         final HabitClockActivity this$0;

         public final void invoke(@NotNull Object var1) {
         }
      });
      this.getViewModel().getEnterApp().observe(this, new k(this));
      this.getViewModel().getDailyHabitIsOpen().observe(this, new o(this));
      var var2: RelativeLayout = (this.getBinding() as ActivityHabitClockBinding).rlNotice;
      Intrinsics.f(var2, "binding.rlNotice");
      ViewKt.gone(var2);
      AppInstallUtilsKt.registerTPPackageReceiver();
      if (AppManagerKt.isSupportDeskTop()) {
         var var3: TPSKV = TPSKV.INSTANCE;
         if (!ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE) && ExtsKt.getShowOldUserHabitNotice(var3)) {
            this.getViewModel().isNewUser().observe(this, new n(this));
         }
      }

      var1.multiObservers(this, this.mKeyPayNotify, new Function1<Object, Unit>(this) {
         final HabitClockActivity this$0;

         public final void invoke(@NotNull Object var1) {
         }
      });
   }

   public open fun initView() {
      ExtsKt.fullScreen(this);
      var var1: ActivityHabitClockBinding = this.getBinding() as ActivityHabitClockBinding;
      var1.setActivity(this);
      var1.setViewModel(this.getViewModel());
      var var2: HabitClockTitleLayoutBinding = var1.titleBar;
      var1.titleBar.title.setText(this.getString(string.learning_circle_habit_clock));
      ViewKt.clickDelay$default(var2.ivBack, new Function1<ImageView, Unit>(this) {
         final HabitClockActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      var var4: ImageView = var2.ivRight;
      Intrinsics.f(var2.ivRight, "");
      ViewKt.visible(var4);
      var4.setImageResource(drawable.habit_home_edit_ic);
      ViewKt.clickDelay$default(var4, new Function1<ImageView, Unit>(this) {
         final HabitClockActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      var var3: RecyclerView = var1.rvDaily;
      var1.rvDaily.setLayoutManager(new GridLayoutManager(this, 3));
      var3.setAdapter(this.adapter);
      this.setDailyVisible();
   }

   protected open fun onResume() {
      super.onResume();
      this.deposeTime();
   }

   public open fun resumeRemoteData() {
      super.resumeRemoteData();
      this.refreshData();
   }

   companion object Companion private constructor() {
      public const val BROADCAST_KEY: String
      public const val BROADCAST_KEY_NEW_CHINESE: String
      public const val KILL_APP_BRODCAST_KEY: String
      public const val KILL_APP_BRODCAST_KEY_NEWCHINESE: String
      public const val TAG: String

   }
}
