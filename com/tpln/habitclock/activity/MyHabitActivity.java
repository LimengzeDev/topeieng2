package com.tpln.habitclock.activity

import android.view.View
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModelLazy
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelProvider.Factory
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alibaba.android.arouter.facade.annotation.Route
import com.haibin.calendarview.Calendar
import com.haibin.calendarview.CalendarView.OnCalendarSelectListener
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.DateUtil
import com.tpln.habitclock.R.color
import com.tpln.habitclock.R.drawable
import com.tpln.habitclock.R.layout
import com.tpln.habitclock.R.string
import com.tpln.habitclock.adapter.MyHabitAdapter
import com.tpln.habitclock.bean.HabitClockBean
import com.tpln.habitclock.bean.MyHabitModel
import com.tpln.habitclock.bean.Status
import com.tpln.habitclock.databinding.ActivityMyHabitBinding
import com.tpln.habitclock.databinding.HabitClockTitleLayoutBinding
import com.tpln.habitclock.util.ExtsKt
import com.tpln.habitclock.viewmodel.HabitClockViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Success
import java.util.ArrayList
import java.util.Date
import java.util.HashMap
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import org.jetbrains.annotations.NotNull

@Route(name = "我的习惯", path = "/habitclock/my_habit")
class MyHabitActivity : HabitClockBaseActivity<ActivityMyHabitBinding> {
   private final val adapter: MyHabitAdapter
   public final var format: String
      internal set
   public final val isEmpty: MutableLiveData<Boolean>
   private final var isExpand: Boolean
   private final val mData: ArrayList<HabitClockBean>
   private final val mOnCalendarSelectListener: OnCalendarSelectListener
   private final lateinit var schemeCalendar: Calendar
   private final val viewModel: HabitClockViewModel by new ViewModelLazy(Reflection.b(HabitClockViewModel.class), new Function0<ViewModelStore>(this) {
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
      private final get() {
         return this.viewModel$delegate.getValue() as HabitClockViewModel;
      }



   private fun getSchemeCalendar(year: Int, month: Int, day: Int, color: Int, textColor: Int): Calendar {
      var var6: Calendar = new Calendar();
      var6.setYear(var1);
      var6.setMonth(var2);
      var6.setDay(var3);
      var6.setSchemeColor(var4);
      var6.setLeapMonth(var5);
      return var6;
   }

   @JvmStatic
   fun `initObserve$lambda-10`(var0: MyHabitActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      AppInstallUtilsKt.registerTPPackageReceiver();
      if (var1 is Success) {
         var0.mData.clear();
         var var4: MyHabitModel = (var1 as Success).getData() as MyHabitModel;
         if (var4 != null) {
            var var2: java.util.List = var4.getFinishedHabits();
            if (var2 != null) {
               for (HabitClockBean var3 : var2) {
                  if (AppManagerKt.isSupportDeskTop() && !ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE)) {
                     if (var3.getHabitType() == 1) {
                        var3.setFinished(1);
                        var0.mData.add(var3);
                     }
                  } else {
                     var3.setFinished(1);
                     var0.mData.add(var3);
                  }
               }
            }

            var var5: java.util.List = var4.getUnFinishedHabits();
            if (var5 != null) {
               if (AppManagerKt.isSupportDeskTop() && !ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE)) {
                  for (HabitClockBean var8 : var5) {
                     if (var8.getHabitType() == 1) {
                        var0.mData.add(var8);
                     }
                  }
               } else {
                  var0.mData.addAll(var5);
               }
            }

            var0.adapter.addData(var0.mData);
         }

         var0.isEmpty.setValue(var0.mData.isEmpty());
      }
   }

   @JvmStatic
   fun `initObserve$lambda-5`(var0: MyHabitActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      AppInstallUtilsKt.registerTPPackageReceiver();
      if (var1 is Success) {
         var var4: MyHabitModel = (var1 as Success).getData() as MyHabitModel;
         if (var4 != null) {
            var0.mData.clear();
            var var7: java.util.List = var4.getFinishedHabits();
            if (var7 != null) {
               for (HabitClockBean var8 : var7) {
                  if (AppManagerKt.isSupportDeskTop() && !ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE)) {
                     if (var8.getHabitType() == 1) {
                        var8.setFinished(1);
                        var0.mData.add(var8);
                     }
                  } else {
                     var8.setFinished(1);
                     var0.mData.add(var8);
                  }
               }
            }

            var var9: java.util.List = var4.getUnFinishedHabits();
            if (var9 != null) {
               if (AppManagerKt.isSupportDeskTop() && !ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE)) {
                  for (HabitClockBean var15 : var9) {
                     if (var15.getHabitType() == 1) {
                        var0.mData.add(var15);
                     }
                  }
               } else {
                  var0.mData.addAll(var9);
               }
            }

            var0.adapter.addData(var0.mData);
            var0.isEmpty.setValue(var0.mData.isEmpty());
            if (var4.getStatus() != null && var4.getStatus().isEmpty() xor true) {
               var var16: HashMap = new HashMap();
               var var3: Int = var4.getStatus().size();

               for (int var2 = 0; var2 < var3; var2++) {
                  var var11: IntArray = DateUtil.INSTANCE.covertTimeDetail((var4.getStatus().get(var2) as Status).getFinishDay());
                  if (var11 != null) {
                     var var12: Calendar;
                     if (StringsKt.v((var4.getStatus().get(var2) as Status).getStatus(), "1", false, 2, null)) {
                        var12 = var0.getSchemeCalendar(var11[0], var11[1], var11[2], var0.getResources().getColor(color.color_44B6FF), 0);
                     } else {
                        var12 = var0.getSchemeCalendar(var11[0], var11[1], var11[2], var0.getResources().getColor(color.color_f16240), 0);
                     }

                     var0.schemeCalendar = var12;
                  }

                  if (var0.schemeCalendar == null) {
                     Intrinsics.x("schemeCalendar");
                     throw null;
                  }

                  var var14: java.lang.String = var0.schemeCalendar.toString();
                  if (var0.schemeCalendar == null) {
                     Intrinsics.x("schemeCalendar");
                     throw null;
                  }

                  var16.put(var14, var0.schemeCalendar);
               }

               (var0.getBinding() as ActivityMyHabitBinding).calendarView.setSchemeDate(var16);
            }

            (var0.getBinding() as ActivityMyHabitBinding).setModel(var4);
         }
      }
   }

   public open fun bindVm(): BaseViewModel {
      return this.getViewModel();
   }

   public open fun getLayoutId(): Int {
      return layout.activity_my_habit;
   }

   public open fun initData() {
      this.getViewModel()
         .getByStudentIdAndHabitDay(TPSKV.INSTANCE.getStudentId(), DateUtil.getStringByFormat(DateUtil.INSTANCE.getDateAddDays(new Date(), -1), this.format));
   }

   public open fun initObserve() {
      this.getViewModel().getByStudentIdAndHabitDay().observe(this, new x(this));
      this.getViewModel().getHabitsByStudentIdAndHabitDay().observe(this, new y(this));
   }

   public open fun initView() {
      ExtsKt.fullScreen(this);
      var var1: ActivityMyHabitBinding = this.getBinding() as ActivityMyHabitBinding;
      var1.setIsEmpty(this.isEmpty);
      var var2: HabitClockTitleLayoutBinding = var1.titleBar;
      var1.titleBar.title.setText(this.getString(string.my_habit_title));
      ViewKt.clickDelay$default(var2.ivBack, new Function1<ImageView, Unit>(this) {
         final MyHabitActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      AppInstallUtilsKt.registerTPPackageReceiver();
      if (AppManagerKt.isSupportDeskTop() && !ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE)) {
         var var7: ImageView = var2.ivRight;
         Intrinsics.f(var2.ivRight, "");
         ViewKt.visible(var7);
         var7.setImageResource(drawable.icon_list);
         ViewKt.clickDelay$default(var7, new Function1<ImageView, Unit>(this) {
            final MyHabitActivity this$0;

            public final void invoke(@NotNull ImageView var1) {
            }
         }, 0, 0, false, 14, null);
         var var5: ImageView = var2.ivRight2;
         Intrinsics.f(var2.ivRight2, "ivRight2");
         ViewKt.gone(var5);
      } else {
         var var3: ImageView = var2.ivRight;
         Intrinsics.f(var2.ivRight, "");
         ViewKt.visible(var3);
         var3.setImageResource(drawable.icon_log);
         ViewKt.clickDelay$default(var3, new Function1<ImageView, Unit>(this) {
            final MyHabitActivity this$0;

            public final void invoke(@NotNull ImageView var1) {
            }
         }, 0, 0, false, 14, null);
         var var4: ImageView = var2.ivRight2;
         Intrinsics.f(var2.ivRight2, "");
         ViewKt.visible(var4);
         var4.setImageResource(drawable.icon_list);
         ViewKt.clickDelay$default(var4, new Function1<ImageView, Unit>(this) {
            final MyHabitActivity this$0;

            public final void invoke(@NotNull ImageView var1) {
            }
         }, 0, 0, false, 14, null);
      }

      var var6: RecyclerView = var1.recyclerView;
      var1.recyclerView.setLayoutManager(new LinearLayoutManager(this));
      var6.setAdapter(this.adapter);
      var1.calendarView.setOnCalendarSelectListener(this.mOnCalendarSelectListener);
      ViewKt.clickDelay$default(var1.calendarView.getExpandView(), new Function1<View, Unit>(this) {
         final MyHabitActivity this$0;

         public final void invoke(@NotNull View var1) {
         }
      }, 0, 0, false, 14, null);
   }
}
