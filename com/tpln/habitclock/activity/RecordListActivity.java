package com.tpln.habitclock.activity

import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModelLazy
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelProvider.Factory
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.OnScrollListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.exts.ViewKt
import com.tpln.habitclock.R.layout
import com.tpln.habitclock.R.string
import com.tpln.habitclock.adapter.RecordGroupAdapter
import com.tpln.habitclock.bean.HabitRecordList
import com.tpln.habitclock.bean.HabitRewordModels
import com.tpln.habitclock.databinding.ActivityRecordListBinding
import com.tpln.habitclock.viewmodel.HabitClockViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Success
import java.util.ArrayList
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import org.jetbrains.annotations.NotNull

@Route(name = "打卡日志", path = "/habitclock/reword")
class RecordListActivity : HabitClockBaseActivity<ActivityRecordListBinding> {
   private final val adapter: RecordGroupAdapter
   public final val isEmpty: MutableLiveData<Boolean>
   private final var mCurrentPage: Int
   private final var mMaxPage: Int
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
   fun `initObserve$lambda-4`(var0: RecordListActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var7: HabitRewordModels = (var1 as Success).getData() as HabitRewordModels;
         if (var7 != null) {
            var var4: Int = var7.getPages();
            var var2: Int;
            if (var4 != null) {
               var2 = var4;
            } else {
               var2 = 1;
            }

            var0.mMaxPage = var2;
            var var11: java.util.List = var7.getRecords();
            var var10: Boolean = true;
            if (var11 != null) {
               if (var11.isEmpty()) {
                  var10 = true;
               } else {
                  var10 = false;
               }
            }

            if (!var10) {
               if ((var0.getBinding() as ActivityRecordListBinding).recyclerView.getAdapter() == null) {
                  var0.adapter.getData().addAll(var7.getRecords());
                  (var0.getBinding() as ActivityRecordListBinding).recyclerView.setAdapter(var0.adapter);
               } else {
                  var var12: HabitRecordList = CollectionsKt.t0(var0.adapter.getData()) as HabitRecordList;
                  if (var12 != null) {
                     for (HabitRecordList var8 : var7.getRecords()) {
                        if (Intrinsics.b(var8.getHabitFinishDay(), var12.getHabitFinishDay())) {
                           var var6: java.util.List = var12.getHabitRecords();
                           if (var6 != null) {
                              var var9: Any = var8.getHabitRecords();
                              if (var9 == null) {
                                 var9 = new ArrayList();
                              }

                              var6.addAll((java.util.Collection)var9);
                           }
                        } else {
                           var0.adapter.getData().add(var8);
                        }
                     }
                  } else {
                     var0.adapter.getData().addAll(var7.getRecords());
                  }

                  var0.adapter.notifyDataSetChanged();
               }

               var0.isEmpty.setValue(java.lang.Boolean.FALSE);
            }
         }
      }
   }

   public open fun bindVm(): BaseViewModel? {
      return this.getViewModel();
   }

   public open fun getLayoutId(): Int {
      return layout.activity_record_list;
   }

   public fun getPageDat() {
      if (this.mCurrentPage < this.mMaxPage) {
         this.mCurrentPage++;
         this.getViewModel().requestListClockReword(this.mCurrentPage);
      }
   }

   public open fun initData() {
      this.getPageDat();
   }

   public open fun initObserve() {
      this.getViewModel().listClockReword().observe(this, new z(this));
      (this.getBinding() as ActivityRecordListBinding).recyclerView.addOnScrollListener(new OnScrollListener(this) {
         final RecordListActivity this$0;

         public void onScrollStateChanged(@NotNull RecyclerView var1, int var2) {
         }
      });
   }

   public open fun initView() {
      ViewKt.clickDelay$default((this.getBinding() as ActivityRecordListBinding).layoutTitle.ivBack, new Function1<ImageView, Unit>(this) {
         final RecordListActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      (this.getBinding() as ActivityRecordListBinding).layoutTitle.title.setText(this.getString(string.habit_log));
   }
}
