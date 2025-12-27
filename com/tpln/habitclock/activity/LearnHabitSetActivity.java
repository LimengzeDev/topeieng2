package com.tpln.habitclock.activity

import android.view.View
import android.view.Window
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModelLazy
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelProvider.Factory
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.android.deskclock.provider.Ringtone
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.function.FunctionsKt
import com.tpln.crossprocess.ClockProvider
import com.tpln.habitclock.R.drawable
import com.tpln.habitclock.R.layout
import com.tpln.habitclock.R.string
import com.tpln.habitclock.adapter.LearnHabitAdapter
import com.tpln.habitclock.bean.DefaultHabitModel
import com.tpln.habitclock.bean.HabitClockAllDataBean
import com.tpln.habitclock.bean.HabitClockBean
import com.tpln.habitclock.bean.Later
import com.tpln.habitclock.bean.ListDefaultHabitTimeModel
import com.tpln.habitclock.bean.Subjects
import com.tpln.habitclock.databinding.ActivityLearnHabitSetBinding
import com.tpln.habitclock.databinding.HabitClockTitleLayoutBinding
import com.tpln.habitclock.dialog.CustomTaskDialog
import com.tpln.habitclock.dialog.LaterDialogFragment
import com.tpln.habitclock.dialog.RingtoneDialogFragment
import com.tpln.habitclock.dialog.TimePickerDialogFragment
import com.tpln.habitclock.dialog.TipsDialogFragment
import com.tpln.habitclock.util.ExtsKt
import com.tpln.habitclock.util.HabitUtils
import com.tpln.habitclock.viewmodel.HabitClockViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.Success
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(name = "学习习惯设置", path = "/habitclock/alarm_learning")
class LearnHabitSetActivity : HabitClockBaseActivity<ActivityLearnHabitSetBinding> {
   @JvmStatic
   public LearnHabitSetActivity.Companion Companion = new LearnHabitSetActivity.Companion(null);
   @JvmStatic
   public java.lang.String EXTRA_HABIT = "habit";

   private final var adapter: LearnHabitAdapter
   private final var customPosition: Int
   private final var defaultHabitModel: DefaultHabitModel?
   public final val endTime: MutableLiveData<String>
   public final var habit: HabitClockBean?
      internal set
   public final val later: MutableLiveData<Later>
   private final var mProvider: ClockProvider = ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider
   public final val ringtone: MutableLiveData<Ringtone>
   public final val startTime: MutableLiveData<String>
   public final val viewModel: HabitClockViewModel by new ViewModelLazy(Reflection.b(HabitClockViewModel.class), new Function0<ViewModelStore>(this) {
      final ComponentActivity $this_viewModels;

      @NotNull
      public final ViewModelStore invoke() {
         return null;
      }
   }, new Function0<Factory>(this) {
      final ComponentActivity $this_viewModels;

      @NotNull
      public final Factory invoke() {
         return null;
      }
   })
      public final get() {
         return this.viewModel$delegate.getValue() as HabitClockViewModel;
      }



   @JvmStatic
   fun `initObserve$lambda-11`(var0: LearnHabitSetActivity, var1: HabitClockAllDataBean) {
      Intrinsics.g(var0, "this$0");
      var var4: ArrayList = var1.getLearnHabits();
      var var2: Boolean;
      if (var4 != null && !var4.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         var var8: HabitUtils = HabitUtils.INSTANCE;
         var var5: ClockProvider = var0.mProvider;
         Intrinsics.f(var0.mProvider, "mProvider");
         var var6: Any = var1.getLearnHabits().get(0);
         Intrinsics.f(var6, "it.learnHabits[0]");
         var6 = var6 as HabitClockBean;
         var var3: Boolean;
         if (var0.habit != null) {
            var3 = true;
         } else {
            var3 = false;
         }

         HabitUtils.addClock$default(var8, var5, (HabitClockBean)var6, true, var3, null, 16, null);
         var0.showSuccessDialog();
         ExtsKt.setLearnHabitId(TPSKV.INSTANCE, (var1.getLearnHabits().get(0) as HabitClockBean).getHabitId());
      }

      var0.restoreComplete();
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: LearnHabitSetActivity, var1: ListDefaultHabitTimeModel) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.f(var1, "result");
      var var2: CustomTaskDialog = new CustomTaskDialog(var0, var1, new Function0<Unit>(var0, var1) {
         final ListDefaultHabitTimeModel $result;
         final LearnHabitSetActivity this$0;

         public final void invoke() {
         }
      });
      var var3: Window = var2.getWindow();
      if (var3 != null) {
         var3.setGravity(80);
      }

      var2.show();
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: LearnHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var3: Success = var1 as Success;
         var var7: java.util.List = (var1 as Success).getData() as java.util.List;
         if (var7 != null) {
            for (DefaultHabitModel var4 : var7) {
               var var8: java.util.List = var4.getSubjects();
               if (var8 != null) {
                  var var6: Subjects = var8.get(0) as Subjects;
                  if (var6 != null) {
                     var var9: java.lang.String = var6.getLearnTime();
                     var var10: java.lang.String;
                     if (var9 != null) {
                        var10 = var9.toString();
                     } else {
                        var10 = null;
                     }

                     var6.setLearnTime(var10);
                     if (StringsKt.u("iEnglish", var6.getSubjectName(), true) && FunctionsKt.isChildAgeStage()) {
                        var var2: java.lang.String = ResourceUtils.getString(string.habit_ienglish_learning_name_child);
                        var var11: java.lang.String = var2;
                        if (var2 == null) {
                           var11 = "";
                        }

                        var6.setSubjectName(var11);
                     }
                  }
               }

               if (var4.isDefault() == 1) {
                  var0.defaultHabitModel = var4;
                  if (var0.habit == null) {
                     var0.startTime.setValue(var4.getStartRemindTime());
                     var0.endTime.setValue(var4.getEndRemindTime());
                  }
               }
            }
         }

         var var12: java.util.List = var3.getData() as java.util.List;
         if (var12 != null) {
            var0.adapter.addData(var12);
         }
      } else if (var1 is Error) {
         UIExtsKt.toast$default(var0, (var1 as Error).getMessage(), 0, 2, null);
      }
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: LearnHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var0.getViewModel().requestAllUnFinishedHabits();
      } else if (var1 is Error) {
         UIExtsKt.toast$default(var0, (var1 as Error).getMessage(), 0, 2, null);
         var0.restoreComplete();
      }
   }

   @JvmStatic
   fun `initObserve$lambda-9`(var0: LearnHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var0.getViewModel().requestAllUnFinishedHabits();
      } else if (var1 is Error) {
         UIExtsKt.toast$default(var0, (var1 as Error).getMessage(), 0, 2, null);
         var0.restoreComplete();
      }
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-16$lambda-15$lambda-13`(var0: LearnHabitSetActivity, var1: View) {
      Intrinsics.g(var0, "this$0");
      var0.finish();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private fun restoreComplete() {
      BuildersKt.d(GlobalScope.a, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         int label;
         final LearnHabitSetActivity this$0;

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return null;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return null;
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            return null;
         }
      }, 2, null);
   }

   private fun showSuccessDialog() {
      var var1: Int;
      if (this.habit == null) {
         var1 = string.habit_set_success;
      } else {
         var1 = string.habit_daily_update_com_tomorrow;
      }

      TipsDialogFragment.Companion.newInstance("", this.getString(var1), null, this.getString(string.dr_I_know), new Function0<Unit>(this) {
         final LearnHabitSetActivity this$0;

         public final void invoke() {
         }
      }).show(this.getSupportFragmentManager(), "ClockDialog");
   }

   public open fun bindAction() {
      this.setVolumeControlStream(4);
   }

   public open fun bindVm(): BaseViewModel {
      return this.getViewModel();
   }

   public open fun getLayoutId(): Int {
      return layout.activity_learn_habit_set;
   }

   public open fun initData() {
      var var4: HabitClockViewModel = this.getViewModel();
      var var3: TPSKV = TPSKV.INSTANCE;
      var4.defaultHabit(TPSKV.INSTANCE.getBirthday(), var3.getPowerApp());
      var var5: HabitClockBean = this.getIntent().getParcelableExtra("habit") as HabitClockBean;
      this.habit = var5;
      if (var5 != null) {
         this.startTime.setValue(var5.getStartRemindTime());
         this.endTime.setValue(var5.getEndRemindTime());
         var var6: MutableLiveData = this.later;
         var var7: java.util.Iterator = HabitUtils.INSTANCE.getLaterList().iterator();

         var var1: Boolean;
         do {
            var var2: Boolean = var7.hasNext();
            var11 = null;
            if (!var2) {
               var3 = null;
               break;
            }

            var3 = (TPSKV)var7.next();
            if ((var3 as Later).getValue() == var5.getRemindLateTime()) {
               var1 = true;
            } else {
               var1 = false;
            }
         } while (!var1);

         var6.setValue(var3);
         var6 = this.ringtone;
         var7 = this.mProvider.getRingtone().iterator();

         do {
            var3 = (TPSKV)var11;
            if (!var7.hasNext()) {
               break;
            }

            var3 = (TPSKV)var7.next();
            if ((var3 as Ringtone).a() == var5.getHabitRingId()) {
               var1 = true;
            } else {
               var1 = false;
            }
         } while (!var1);

         var6.setValue(var3);
      }
   }

   public open fun initObserve() {
      LDBus.INSTANCE.observer("habit_custom_click", new Function1<Object, Unit>(this) {
         final LearnHabitSetActivity this$0;

         public final void invoke(@NotNull Object var1) {
         }
      });
      this.getViewModel().listDefaultHabitTime().observe(this, new t(this));
      this.getViewModel().defaultHabit().observe(this, new u(this));
      this.getViewModel().saveLearnHabit().observe(this, new r(this));
      this.getViewModel().updateLearnHabit().observe(this, new w(this));
      this.getViewModel().getAllUnFinishedHabits().observe(this, new v(this));
   }

   public open fun initView() {
      ExtsKt.fullScreen(this);
      var var1: ActivityLearnHabitSetBinding = this.getBinding() as ActivityLearnHabitSetBinding;
      var var2: RecyclerView = var1.rvAlarmLearning;
      var1.rvAlarmLearning.setLayoutManager(new LinearLayoutManager(this, 0, false));
      var2.setAdapter(this.adapter);
      var1.setActivity(this);
      var var3: HabitClockTitleLayoutBinding = var1.titleBar;
      var1.titleBar.ivBack.setOnClickListener(new s(this));
      var3.title.setText(this.getString(string.habit_learning_set));
      var var4: ImageView = var3.ivRight;
      Intrinsics.f(var3.ivRight, "");
      ViewKt.visible(var4);
      var4.setImageResource(drawable.icon_alarm_list);
      ViewKt.clickDelay$default(var4, <unrepresentable>.INSTANCE, 0, 0, false, 14, null);
   }

   protected open fun onResume() {
      super.onResume();
      this.mProvider.bind(this, null);
   }

   public fun showLaterDialog() {
      new LaterDialogFragment(new Function1<Later, Unit>(this) {
         final LearnHabitSetActivity this$0;

         public final void invoke(@NotNull Later var1) {
         }
      }).show(this.getSupportFragmentManager(), "TargetDialogFragment");
   }

   public fun showRingtoneDialog() {
      RingtoneDialogFragment.Companion.newInstance(new ArrayList(this.mProvider.getRingtone()), new Function1<Ringtone, Unit>(this) {
         final LearnHabitSetActivity this$0;

         public final void invoke(@NotNull Ringtone var1) {
         }
      }).show(this.getSupportFragmentManager(), "RingtoneDialogFragment");
   }

   public fun showTimePicker(title: CharSequence, isStart: Boolean) {
      Intrinsics.g(var1, "title");
      TimePickerDialogFragment.Companion.newInstance(var1.toString(), new Function1<java.lang.String, Unit>(var2, this) {
         final boolean $isStart;
         final LearnHabitSetActivity this$0;

         public final void invoke(@NotNull java.lang.String var1) {
         }
      }).show(this.getSupportFragmentManager(), "TimePickerDialogFragment");
   }

   public fun uploadAlarm() {
      if (this.ringtone.getValue() == null) {
         UIExtsKt.toast(this, string.toast_habit_daily_bell);
      } else {
         (this.getBinding() as ActivityLearnHabitSetBinding).habitLearningToComplete.setClickable(false);
         (this.getBinding() as ActivityLearnHabitSetBinding).habitLearningToComplete.setEnabled(false);
         if (this.habit != null) {
            var var26: HabitClockViewModel = this.getViewModel();
            var var4: Pair = new Pair("startRemindTime", this.startTime.getValue());
            var var13: Int;
            if (this.defaultHabitModel != null) {
               var13 = this.defaultHabitModel.isDefault();
            } else {
               var13 = null;
            }

            var var5: Pair = new Pair("isDefault", var13);
            var var6: Pair = new Pair("isRemindLate", 0);
            var var14: Later = this.later.getValue() as Later;
            if (var14 != null) {
               var13 = var14.getValue();
            } else {
               var13 = null;
            }

            var var7: Pair = new Pair("remindLateTime", var13);
            var var8: Pair = new Pair("endRemindTime", this.endTime.getValue());
            var var16: Ringtone = this.ringtone.getValue() as Ringtone;
            if (var16 != null) {
               var13 = var16.a();
            } else {
               var13 = null;
            }

            var var10: Pair = new Pair("habitRingId", var13);
            var var9: Pair = new Pair("power", TPSKV.INSTANCE.getPowerApp());
            var var18: java.util.List = null;
            if (this.defaultHabitModel != null) {
               var18 = this.defaultHabitModel.getSubjects();
            }

            var26.updateLearnHabit(MapsKt.l(new Pair[]{var4, var5, var6, var7, var8, var10, var9, new Pair("subjectsParam", var18)}));
         } else {
            var var27: HabitClockViewModel = this.getViewModel();
            var var28: Pair = new Pair("startRemindTime", this.startTime.getValue());
            var var20: Int;
            if (this.defaultHabitModel != null) {
               var20 = this.defaultHabitModel.isDefault();
            } else {
               var20 = null;
            }

            var var29: Pair = new Pair("isDefault", var20);
            var var30: Pair = new Pair("isRemindLate", 0);
            var var21: Later = this.later.getValue() as Later;
            if (var21 != null) {
               var20 = var21.getValue();
            } else {
               var20 = null;
            }

            var var31: Pair = new Pair("remindLateTime", var20);
            var var32: Pair = new Pair("endRemindTime", this.endTime.getValue());
            var var23: Ringtone = this.ringtone.getValue() as Ringtone;
            if (var23 != null) {
               var20 = var23.a();
            } else {
               var20 = null;
            }

            var var33: Pair = new Pair("habitRingId", var20);
            var var34: Pair = new Pair("power", TPSKV.INSTANCE.getPowerApp());
            var var25: java.util.List = null;
            if (this.defaultHabitModel != null) {
               var25 = this.defaultHabitModel.getSubjects();
            }

            var27.saveLearnHabit(MapsKt.l(new Pair[]{var28, var29, var30, var31, var32, var33, var34, new Pair("subjectsParam", var25)}));
         }
      }
   }

   companion object Companion private constructor() {
      public const val EXTRA_HABIT: String

   }
}
