package com.tpln.habitclock.activity

import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelLazy
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelProvider.Factory
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.crossprocess.ClockProvider
import com.tpln.habitclock.R.layout
import com.tpln.habitclock.R.string
import com.tpln.habitclock.adapter.HabitCardAdapter
import com.tpln.habitclock.bean.HabitClockBean
import com.tpln.habitclock.bean.MyHabitModel
import com.tpln.habitclock.databinding.ActivityHabitListBinding
import com.tpln.habitclock.databinding.HabitBlueTitleLayoutBinding
import com.tpln.habitclock.dialog.TipsDialogFragment
import com.tpln.habitclock.dialog.TipsDialogFragment.Companion
import com.tpln.habitclock.util.ExtsKt
import com.tpln.habitclock.viewmodel.HabitClockViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.Success
import java.util.ArrayList
import java.util.Arrays
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.jvm.internal.StringCompanionObject
import org.jetbrains.annotations.NotNull

@Route(name = "习惯列表", path = "/habitclock/list")
class HabitListActivity : HabitClockBaseActivity<ActivityHabitListBinding> {
   private final var currentPosition: Int
   private final val finishAdapter: HabitCardAdapter
   private final var mHabitId: Long
   private final val mProvider: ClockProvider = ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider
   private final val unFinishAdapter: HabitCardAdapter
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



   @JvmStatic
   fun `initObserve$lambda-6`(var0: HabitListActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      AppInstallUtilsKt.registerTPPackageReceiver();
      if (var1 is Success) {
         var var2: MyHabitModel = (var1 as Success).getData() as MyHabitModel;
         if (var2 != null) {
            if (AppManagerKt.isSupportDeskTop() && !ExtsKt.dailyHabitIsOpen(TPSKV.INSTANCE)) {
               var var7: ArrayList = new ArrayList();
               var var3: java.util.List = var2.getFinishedHabits();
               if (var3 != null) {
                  for (HabitClockBean var4 : var3) {
                     if (var4.getHabitType() == 1) {
                        var4.setFinished(1);
                        var7.add(var4);
                     }
                  }
               }

               var0.finishAdapter.addData(var7);
               var var11: ArrayList = new ArrayList();
               var var8: java.util.List = var2.getUnFinishedHabits();
               if (var8 != null) {
                  for (HabitClockBean var12 : var8) {
                     if (var12.getHabitType() == 1) {
                        var11.add(var12);
                     }
                  }
               }

               var0.unFinishAdapter.addData(var11);
               var0.setView(var7, var11);
            } else {
               var var5: java.util.List = var2.getFinishedHabits();
               if (var5 != null) {
                  var var6: java.util.Iterator = var5.iterator();

                  while (var6.hasNext()) {
                     (var6.next() as HabitClockBean).setFinished(1);
                  }
               }

               var0.finishAdapter.addData(var2.getFinishedHabits());
               var0.unFinishAdapter.addData(var2.getUnFinishedHabits());
               var0.setView(var2.getFinishedHabits(), var2.getUnFinishedHabits());
            }
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: HabitListActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var0.unFinishAdapter.remove(var0.currentPosition);
         var0.mProvider.deleteAlarm(var0.mHabitId, null);
      } else if (var1 is Error) {
         UIExtsKt.toast$default(var0, (var1 as Error).getMessage(), 0, 2, null);
      }
   }

   private fun setView(finishedHabits: List<HabitClockBean>?, unFinishedHabits: List<HabitClockBean>?) {
      var var3: Boolean;
      if (var1 != null && !var1.isEmpty()) {
         var3 = 0;
      } else {
         var3 = 1;
      }

      if (var3) {
         var3 = 8;
      } else {
         var3 = 0;
      }

      (this.getBinding() as ActivityHabitListBinding).tvFinished.setVisibility(var3);
      var var8: Boolean;
      if (var2 != null && !var2.isEmpty()) {
         var8 = 0;
      } else {
         var8 = 1;
      }

      if (var8) {
         var8 = 8;
      } else {
         var8 = 0;
      }

      (this.getBinding() as ActivityHabitListBinding).tvUnfinished.setVisibility(var8);
      var var10: Boolean;
      if (var1 != null && !var1.isEmpty()) {
         var10 = 0;
      } else {
         var10 = 1;
      }

      label71: {
         if (var10) {
            var var11: Boolean;
            if (var2 != null && !var2.isEmpty()) {
               var11 = false;
            } else {
               var11 = true;
            }

            if (var11) {
               var10 = 8;
               break label71;
            }
         }

         var10 = 0;
      }

      (this.getBinding() as ActivityHabitListBinding).nsvList.setVisibility(var10);
      var var13: Boolean;
      if (var1 != null && !var1.isEmpty()) {
         var13 = 0;
      } else {
         var13 = 1;
      }

      label56: {
         if (var13) {
            var var14: Boolean = true;
            if (var2 != null) {
               if (var2.isEmpty()) {
                  var14 = true;
               } else {
                  var14 = false;
               }
            }

            if (var14) {
               var13 = 0;
               break label56;
            }
         }

         var13 = 8;
      }

      (this.getBinding() as ActivityHabitListBinding).llEmptyData.setVisibility(var13);
   }

   private fun showConfirmDialog(habitName: String, habitId: Long) {
      var var4: Companion = TipsDialogFragment.Companion;
      var var5: java.lang.String = this.getString(string.habit_daily_del);
      var var6: StringCompanionObject = StringCompanionObject.a;
      Intrinsics.f(var5, "it");
      var1 = java.lang.String.format(var5, Arrays.copyOf(new Object[]{var1}, 1));
      Intrinsics.f(var1, "format(format, *args)");
      var4.newInstance("", var1, this.getString(string.cancel), this.getString(string.sure), new Function0<Unit>(this, var2) {
         final long $habitId;
         final HabitListActivity this$0;

         public final void invoke() {
         }
      }).show(this.getSupportFragmentManager(), "ClockDialog");
   }

   public open fun bindAction() {
      super.bindAction();
      this.mProvider.bind(this, null);
   }

   public open fun bindVm(): BaseViewModel {
      return this.getViewModel();
   }

   public open fun getLayoutId(): Int {
      return layout.activity_habit_list;
   }

   public open fun initData() {
      this.getViewModel().requestAllHabits();
   }

   public open fun initObserve() {
      this.getViewModel().getAllHabits().observe(this, new p(this));
      this.getViewModel().deleteHabit().observe(this, new q(this));
   }

   public open fun initView() {
      var var1: ActivityHabitListBinding = this.getBinding() as ActivityHabitListBinding;
      var var2: HabitBlueTitleLayoutBinding = var1.titleBar;
      ViewKt.clickDelay$default(var1.titleBar.ivBack, new Function1<ImageView, Unit>(this) {
         final HabitListActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      var2.title.setText(this.getString(string.habit_list));
      var var3: RecyclerView = var1.rvUnfinished;
      var1.rvUnfinished.setLayoutManager(new GridLayoutManager(this, 3));
      var3.setAdapter(this.unFinishAdapter);
      var var4: RecyclerView = var1.rvFinished;
      var1.rvFinished.setLayoutManager(new GridLayoutManager(this, 3));
      var4.setAdapter(this.finishAdapter);
      ViewKt.clickDelay$default(var1.ivRight, <unrepresentable>.INSTANCE, 0, 0, false, 14, null);
   }

   public open fun resumeRemoteData() {
      super.resumeRemoteData();
      this.getViewModel().requestAllHabits();
   }
}
