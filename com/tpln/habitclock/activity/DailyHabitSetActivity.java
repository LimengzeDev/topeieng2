package com.tpln.habitclock.activity

import android.widget.ImageView
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModelLazy
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelProvider.Factory
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.android.deskclock.provider.Ringtone
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.crossprocess.ClockProvider
import com.tpln.habitclock.R.drawable
import com.tpln.habitclock.R.layout
import com.tpln.habitclock.R.string
import com.tpln.habitclock.bean.HabitClockBean
import com.tpln.habitclock.bean.HabitFrequencyModel
import com.tpln.habitclock.bean.HabitListModel
import com.tpln.habitclock.bean.HabitSetVOS
import com.tpln.habitclock.bean.Later
import com.tpln.habitclock.bean.Target
import com.tpln.habitclock.databinding.ActivityDailyHabitSetBinding
import com.tpln.habitclock.databinding.HabitClockTitleLayoutBinding
import com.tpln.habitclock.dialog.FrequencyDialogFragment
import com.tpln.habitclock.dialog.HabitNameDialogFragment
import com.tpln.habitclock.dialog.LaterDialogFragment
import com.tpln.habitclock.dialog.RelativeDialogFragment
import com.tpln.habitclock.dialog.RingtoneDialogFragment
import com.tpln.habitclock.dialog.TargetDialogFragment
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
import java.util.Arrays
import java.util.regex.Pattern
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.jvm.internal.StringCompanionObject
import kotlin.random.Random
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(name = "日常习惯设置", path = "/habitclock/alarm_daily")
class DailyHabitSetActivity : HabitClockBaseActivity<ActivityDailyHabitSetBinding> {
   @JvmStatic
   public DailyHabitSetActivity.Companion Companion = new DailyHabitSetActivity.Companion(null);
   @JvmStatic
   public java.lang.String HABIT_ID = "habit_id";

   public final val frequency: MutableLiveData<String>
   private final val frequencyModels: ArrayList<HabitFrequencyModel>
   public final var habit: HabitClockBean?
      internal set
   public final var habitId: Long
      internal set
   private final val habitNames: ArrayList<HabitSetVOS>
   private final val habits: ArrayList<HabitClockBean>
   public final var isFirst: Boolean
      internal set
   public final val later: MutableLiveData<Later>
   private final var mProvider: ClockProvider = ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider
   public final val name: MutableLiveData<HabitClockBean>
   public final val relative: MutableLiveData<HabitClockBean>
   public final val ringtone: MutableLiveData<Ringtone>
   public final val target: MutableLiveData<Target>
   private final val targets: ArrayList<Target>
   public final val time: MutableLiveData<String>
   public final val tips: MutableLiveData<String>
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



   private fun compileExChar(str: String): Boolean {
      if (Pattern.compile("[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@#￥%……&*（）——+|{}【】‘；：”“’。，、？]").matcher(var1).find()) {
         UIExtsKt.toast(this, string.habit_name_edit);
         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: DailyHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var2: java.util.List = (var1 as Success).getData() as java.util.List;
         if (var2 != null) {
            var0.frequencyModels.addAll(var2);
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-10`(var0: DailyHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var2: java.util.List = (var1 as Success).getData() as java.util.List;
         if (var2 != null && var2.isEmpty() xor true) {
            (var2.get(0) as HabitClockBean).setSelected(true);
            var0.habits.addAll(var2);
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-12`(var0: DailyHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var2: HabitClockBean = (var1 as Success).getData() as HabitClockBean;
         if (var2 != null) {
            var0.getViewModel().getHabitById(var2.getHabitId());
         }
      } else if (var1 is Error) {
         UIExtsKt.toast$default(var0, (var1 as Error).getMessage(), 0, 2, null);
         var0.restoreComplete();
      }
   }

   @JvmStatic
   fun `initObserve$lambda-13`(var0: DailyHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var0.getViewModel().getHabitById(var0.habitId);
      } else if (var1 is Error) {
         UIExtsKt.toast$default(var0, (var1 as Error).getMessage(), 0, 2, null);
         var0.restoreComplete();
      }
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: DailyHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var2: java.util.List = (var1 as Success).getData() as java.util.List;
         if (var2 != null) {
            var0.tips.setValue(var2.get(Random.Default.nextInt(var2.size() - 1)));
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-20`(var0: DailyHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         if (var0.isFirst) {
            var var5: HabitClockBean = (var1 as Success).getData() as HabitClockBean;
            if (var5 != null) {
               var0.habit = var5;
               var0.name.setValue(var5);
               var0.target.setValue(new Target(var5.getHabitDay()));
               var var6: MutableLiveData = var0.later;
               var var7: java.util.Iterator = HabitUtils.INSTANCE.getLaterList().iterator();

               var var2: Boolean;
               var var4: Any;
               do {
                  var var3: Boolean = var7.hasNext();
                  var4 = null;
                  if (!var3) {
                     var8 = null;
                     break;
                  }

                  var8 = var7.next();
                  if ((var8 as Later).getValue() == var5.getRemindLateTime()) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }
               } while (!var2);

               var6.setValue(var8);
               var0.time.setValue(var5.getRemindTime());
               var0.frequency.setValue(var5.getFrequency());
               var6 = var0.ringtone;
               var7 = var0.mProvider.getRingtone().iterator();

               do {
                  var9 = var4;
                  if (!var7.hasNext()) {
                     break;
                  }

                  var9 = var7.next();
                  if ((var9 as Ringtone).a() == var5.getHabitRingId()) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }
               } while (!var2);

               var6.setValue(var9);
               var0.tips.setValue(var5.getHabitContent());
               var0.relative
                  .setValue(
                     new HabitClockBean(
                        null,
                        null,
                        null,
                        0,
                        null,
                        0L,
                        null,
                        null,
                        0,
                        0,
                        0,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        var5.getRelativeHabitId(),
                        null,
                        null,
                        null,
                        0,
                        null,
                        null,
                        false,
                        0,
                        0,
                        0,
                        false,
                        var5.getRelativeHabitName(),
                        false,
                        null,
                        false,
                        -33554433,
                        479,
                        null
                     )
                  );
            }

            var0.isFirst = false;
         } else {
            var var11: HabitClockBean = (var1 as Success).getData() as HabitClockBean;
            if (var11 != null) {
               var var16: HabitUtils = HabitUtils.INSTANCE;
               var var15: ClockProvider = var0.mProvider;
               Intrinsics.f(var0.mProvider, "mProvider");
               var var13: Boolean;
               if (var0.habitId != -1L) {
                  var13 = true;
               } else {
                  var13 = false;
               }

               HabitUtils.addClock$default(var16, var15, var11, false, var13, null, 16, null);
               var0.showSuccessDialog();
            }
         }
      }

      var0.restoreComplete();
   }

   @JvmStatic
   fun `initObserve$lambda-21`(var0: DailyHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var0.habitId != -1L) {
         var0.mProvider.deleteAlarm(var0.habitId, null);
         var0.finish();
      }
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: DailyHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var5: HabitListModel = (var1 as Success).getData() as HabitListModel;
         if (var5 != null) {
            var var3: java.util.List = var5.getHabitSetVOS();
            if (var3 != null) {
               for (HabitSetVOS var2 : var3) {
                  var var4: java.util.List = var2.getHabitSets();
                  if (var4 != null) {
                     var var7: java.util.Iterator = var4.iterator();

                     while (var7.hasNext()) {
                        (var7.next() as HabitClockBean).setHabitIcon(var2.getHabitIcon());
                     }
                  }
               }

               var0.habitNames.addAll(var3);
            }
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: DailyHabitSetActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var2: java.util.List = (var1 as Success).getData() as java.util.List;
         if (var2 != null) {
            var0.targets.addAll(var2);
         }
      }
   }

   private fun restoreComplete() {
      BuildersKt.d(GlobalScope.a, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         int label;
         final DailyHabitSetActivity this$0;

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

   private fun showConfirmDialog() {
      var var3: com.tpln.habitclock.dialog.TipsDialogFragment.Companion = TipsDialogFragment.Companion;
      var var4: java.lang.String = this.getString(string.habit_daily_stop);
      var var1: java.lang.String = null;
      if (var4 != null) {
         var var6: StringCompanionObject = StringCompanionObject.a;
         var1 = null;
         if (this.habit != null) {
            var1 = this.habit.getHabitName();
         }

         var1 = java.lang.String.format(var4, Arrays.copyOf(new Object[]{var1}, 1));
         Intrinsics.f(var1, "format(format, *args)");
      }

      var3.newInstance("", var1, this.getString(string.cancel), this.getString(string.sure), new Function0<Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke() {
         }
      }).show(this.getSupportFragmentManager(), "ClockDialog");
   }

   private fun showSuccessDialog() {
      var var1: Int;
      if (this.habitId == -1L) {
         var1 = string.habit_set_success;
      } else {
         var1 = string.habit_daily_update_com;
      }

      TipsDialogFragment.Companion.newInstance("", this.getString(var1), null, this.getString(string.dr_I_know), new Function0<Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke() {
         }
      }).show(this.getSupportFragmentManager(), "ClockDialog");
   }

   public fun addAlarm() {
      if (NetworkUtilsKt.isNetConnected()) {
         var var8: HabitClockBean = this.name.getValue() as HabitClockBean;
         var var23: java.lang.String;
         if (var8 != null) {
            var23 = var8.getHabitName();
         } else {
            var23 = null;
         }

         var var5: Int = 0;
         var var1: Boolean;
         if (var23 != null && !StringsKt.x(var23)) {
            var1 = 0;
         } else {
            var1 = 1;
         }

         if (var1) {
            UIExtsKt.toast(this, string.toast_habit_daily_name);
         } else if (!this.compileExChar(var23)) {
            if (AppManagerKt.isInternationChannel()) {
               if (var23.length() > 18) {
                  UIExtsKt.toast(this, string.toast_habit_daily_text_length);
                  return;
               }
            } else if (var23.length() > 8) {
               UIExtsKt.toast(this, string.toast_habit_daily_text_length);
               return;
            }

            if (this.target.getValue() == null) {
               UIExtsKt.toast(this, string.toast_habit_daily_target);
            } else {
               var var10: java.util.Iterator = this.frequencyModels.iterator();

               var var9: Any;
               do {
                  if (!var10.hasNext()) {
                     var9 = null;
                     break;
                  }

                  var9 = (HabitFrequencyModel)var10.next();
               } while (!Intrinsics.b(var9.getFrequency(), this.frequency.getValue()));

               var9 = var9;
               var var25: java.lang.String;
               if (var9 != null) {
                  var25 = var9.getFrequencyId();
               } else {
                  var25 = null;
               }

               if (var25 == null) {
                  UIExtsKt.toast(this, string.toast_habit_daily_frequency);
               } else {
                  var var26: java.lang.CharSequence = this.time.getValue() as java.lang.CharSequence;
                  var1 = (boolean)1;
                  if (var26 != null) {
                     if (StringsKt.x(var26)) {
                        var1 = (boolean)1;
                     } else {
                        var1 = (boolean)0;
                     }
                  }

                  if (var1) {
                     UIExtsKt.toast(this, string.toast_habit_daily_time);
                  } else if (this.ringtone.getValue() == null) {
                     UIExtsKt.toast(this, string.toast_habit_daily_bell);
                  } else {
                     if (this.habitId != -1L) {
                        var var13: HabitClockViewModel = this.getViewModel();
                        var var27: Target = this.target.getValue() as Target;
                        if (var27 != null) {
                           var1 = var27.getHabitDay();
                        } else {
                           var1 = 0;
                        }

                        var var28: HabitClockBean = this.relative.getValue() as HabitClockBean;
                        var var29: java.lang.Long;
                        if (var28 != null) {
                           var29 = var28.getHabitId();
                        } else {
                           var29 = null;
                        }

                        var var14: java.lang.String = java.lang.String.valueOf(var29);
                        var var6: Long = this.habitId;
                        var var20: Int;
                        if (this.habit != null) {
                           var20 = this.habit.isRemindLate();
                        } else {
                           var20 = 0;
                        }

                        var var15: java.lang.String = TPSKV.INSTANCE.getEngStudentId();
                        var var46: HabitClockBean = this.name.getValue() as HabitClockBean;
                        var var31: Int = null;
                        if (var46 != null) {
                           var31 = var46.getHabitSetId();
                        }

                        var var16: java.lang.String = java.lang.String.valueOf(var31);
                        var var3: Int;
                        if (this.habit != null) {
                           var3 = this.habit.isRemindLate();
                        } else {
                           var3 = 0;
                        }

                        var var33: java.lang.String = this.time.getValue() as java.lang.String;
                        if (var33 == null) {
                           var33 = "";
                        }

                        var var39: Later = this.later.getValue() as Later;
                        var var4: Int;
                        if (var39 != null) {
                           var4 = var39.getValue();
                        } else {
                           var4 = 0;
                        }

                        var var40: Ringtone = this.ringtone.getValue() as Ringtone;
                        if (var40 != null) {
                           var5 = var40.a();
                        }

                        var var41: java.lang.String = this.tips.getValue() as java.lang.String;
                        if (var41 == null) {
                           var41 = "";
                        }

                        label143: {
                           var46 = this.name.getValue() as HabitClockBean;
                           if (var46 != null) {
                              var48 = var46.getHabitIcon();
                              if (var48 != null) {
                                 break label143;
                              }
                           }

                           var48 = "";
                        }

                        var13.updateDailyHabit(
                           var1, var14, var23, java.lang.String.valueOf(var6), var25, var20, var15, var16, var3, var33, var4, var5, var41, var48
                        );
                     } else {
                        var var51: HabitClockViewModel = this.getViewModel();
                        var var34: Target = this.target.getValue() as Target;
                        if (var34 != null) {
                           var1 = var34.getHabitDay();
                        } else {
                           var1 = 0;
                        }

                        var var35: HabitClockBean = this.relative.getValue() as HabitClockBean;
                        var var36: java.lang.Long;
                        if (var35 != null) {
                           var36 = var35.getHabitId();
                        } else {
                           var36 = null;
                        }

                        var var52: java.lang.String = java.lang.String.valueOf(var36);
                        var var42: HabitClockBean = this.name.getValue() as HabitClockBean;
                        var var37: Int = null;
                        if (var42 != null) {
                           var37 = var42.getHabitSetId();
                        }

                        var var53: java.lang.String = java.lang.String.valueOf(var37);
                        var var38: java.lang.String = this.time.getValue() as java.lang.String;
                        if (var38 == null) {
                           var38 = "";
                        }

                        var var43: Later = this.later.getValue() as Later;
                        var var21: Int;
                        if (var43 != null) {
                           var21 = var43.getValue();
                        } else {
                           var21 = 0;
                        }

                        var var44: Ringtone = this.ringtone.getValue() as Ringtone;
                        var var22: Int;
                        if (var44 != null) {
                           var22 = var44.a();
                        } else {
                           var22 = 0;
                        }

                        var var45: java.lang.String = this.tips.getValue() as java.lang.String;
                        if (var45 == null) {
                           var45 = "";
                        }

                        var var50: java.lang.String;
                        label134: {
                           var var49: HabitClockBean = this.name.getValue() as HabitClockBean;
                           if (var49 != null) {
                              var50 = var49.getHabitIcon();
                              if (var50 != null) {
                                 break label134;
                              }
                           }

                           var50 = "";
                        }

                        var51.saveDailyHabit(var1, var52, var23, var25, 0, var53, var38, var21, var22, var45, var50);
                        (this.getBinding() as ActivityDailyHabitSetBinding).habitDailyToComplete.setEnabled(false);
                     }
                  }
               }
            }
         }
      }
   }

   public open fun bindAction() {
      this.setVolumeControlStream(4);
      this.habitId = this.getIntent().getLongExtra("habit_id", -1L);
   }

   public open fun bindVm(): BaseViewModel? {
      return this.getViewModel();
   }

   public open fun getLayoutId(): Int {
      return layout.activity_daily_habit_set;
   }

   public open fun initData() {
      this.getViewModel().requestFrequency();
      this.getViewModel().requestHabitName();
      this.getViewModel().requestTarget();
      this.getViewModel().requestRelativeHabit();
      this.getViewModel().requestHabitContent();
      if (this.habitId != -1L) {
         this.getViewModel().getHabitById(this.habitId);
      } else {
         this.isFirst = false;
      }
   }

   public open fun initObserve() {
      this.getViewModel().getFrequency().observe(this, new e(this));
      this.getViewModel().getHabitName().observe(this, new h(this));
      this.getViewModel().getTarget().observe(this, new d(this));
      this.getViewModel().getRelativeHabit().observe(this, new g(this));
      this.getViewModel().saveDailyHabit().observe(this, new com.tpln.habitclock.activity.a(this));
      this.getViewModel().updateDailyHabit().observe(this, new i(this));
      this.getViewModel().getHabitContent().observe(this, new f(this));
      this.getViewModel().getHabitById().observe(this, new b(this));
      this.getViewModel().endDailyHabit().observe(this, new c(this));
   }

   public open fun initView() {
      ExtsKt.fullScreen(this);
      var var2: ActivityDailyHabitSetBinding = this.getBinding() as ActivityDailyHabitSetBinding;
      var2.setActivity(this);
      var var3: HabitClockTitleLayoutBinding = var2.titleBar;
      ViewKt.clickDelay$default(var2.titleBar.ivBack, new Function1<ImageView, Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      var var1: Int;
      if (this.habitId == -1L) {
         var1 = string.habit_daily_set;
      } else {
         var1 = string.habit_daily_update;
      }

      var3.title.setText(this.getString(var1));
      var var7: ImageView = var3.ivRight;
      Intrinsics.f(var3.ivRight, "");
      ViewKt.visible(var7);
      if (this.habitId != -1L) {
         var7.setImageResource(drawable.icon_habit_stop);
         ViewKt.clickDelay$default(var7, new Function1<ImageView, Unit>(this) {
            final DailyHabitSetActivity this$0;

            public final void invoke(@NotNull ImageView var1) {
            }
         }, 0, 0, false, 14, null);
      } else {
         var7.setImageResource(drawable.icon_alarm_list);
         ViewKt.clickDelay$default(var7, <unrepresentable>.INSTANCE, 0, 0, false, 14, null);
      }

      ViewKt.clickDelay$default(var2.habitDailyToComplete, new Function1<TextView, Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke(@NotNull TextView var1) {
         }
      }, 0, 0, false, 14, null);
      var var5: Byte;
      if (AppManagerKt.isInternationChannel()) {
         var5 = 64;
      } else {
         var5 = 20;
      }

      var2.setLength(Integer.valueOf(var5));
      if (AppManagerKt.isInternationChannel()) {
         var5 = 36;
      } else {
         var5 = 16;
      }

      var2.setHabitLength(Integer.valueOf(var5));
   }

   protected open fun onResume() {
      super.onResume();
      this.mProvider.bind(this, null);
   }

   public fun showFrequencyDialog() {
      FrequencyDialogFragment.Companion.newInstance(this.frequencyModels, new Function1<HabitFrequencyModel, Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke(@NotNull HabitFrequencyModel var1) {
         }
      }).show(this.getSupportFragmentManager(), "FrequencyDialogFragment");
   }

   public fun showHabitNameDialog() {
      HabitNameDialogFragment.Companion.newInstance(this.habitNames, new Function1<HabitClockBean, Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke(@NotNull HabitClockBean var1) {
         }
      }).show(this.getSupportFragmentManager(), "HabitNameDialogFragment");
   }

   public fun showLaterDialog() {
      new LaterDialogFragment(new Function1<Later, Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke(@NotNull Later var1) {
         }
      }).show(this.getSupportFragmentManager(), "TargetDialogFragment");
   }

   public fun showRelativeHabit() {
      RelativeDialogFragment.Companion.newInstance(this.habitId, this.habits, new Function1<HabitClockBean, Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke(@NotNull HabitClockBean var1) {
         }
      }).show(this.getSupportFragmentManager(), "RelativeDialogFragment");
   }

   public fun showRingtoneDialog() {
      RingtoneDialogFragment.Companion.newInstance(new ArrayList(this.mProvider.getRingtone()), new Function1<Ringtone, Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke(@NotNull Ringtone var1) {
         }
      }).show(this.getSupportFragmentManager(), "RingtoneDialogFragment");
   }

   public fun showTargetDialog() {
      TargetDialogFragment.Companion.newInstance(this.targets, new Function1<Target, Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke(@NotNull Target var1) {
         }
      }).show(this.getSupportFragmentManager(), "TargetDialogFragment");
   }

   public fun showTimePicker() {
      TimePickerDialogFragment.Companion.newInstance(null, new Function1<java.lang.String, Unit>(this) {
         final DailyHabitSetActivity this$0;

         public final void invoke(@NotNull java.lang.String var1) {
         }
      }).show(this.getSupportFragmentManager(), "TimePickerDialogFragment");
   }

   companion object Companion private constructor() {
      public const val HABIT_ID: String

   }
}
