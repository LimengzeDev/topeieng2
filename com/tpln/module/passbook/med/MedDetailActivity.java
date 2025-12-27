package com.tpln.module.passbook.med

import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import com.alibaba.android.arouter.facade.annotation.Route
import com.tope365.readapp.maincomponent.model.bean.MedRecords
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.module.passbook.isprint.ISprintDetailViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.R.layout
import com.tpln.refactor.databinding.ActivityMedDetailBinding
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(name = "磨耳朵存折详情", path = "/maincomponent/sharpen_ear_detail")
class MedDetailActivity : UiStateActivity<ActivityMedDetailBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mViewModel: ISprintDetailViewModel
      private final get() {
         return this.mViewModel$delegate.getValue() as ISprintDetailViewModel;
      }

   private final var medDetailAdapter: MedDetailAdapter?


   private fun isShowMedDetail(): Boolean {
      if (AppManagerKt.isInternationChannel()) {
         var var2: TPSKV = TPSKV.INSTANCE;
         if (Intrinsics.b(TPSKV.INSTANCE.getCountryCode(), "GJ") || Intrinsics.b(var2.getCountryCode(), "CN")) {
            return false;
         }
      }

      return true;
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

   public open fun bindVm(): BaseViewModel? {
      return this.getMViewModel();
   }

   public open fun getLayoutId(): Int {
      return layout.activity_med_detail;
   }

   public open fun initData() {
      if (this.isShowMedDetail()) {
         var var2: java.lang.String = this.getIntent().getStringExtra("key_bean");
         var var1: java.lang.String = var2;
         if (var2 == null) {
            var1 = "";
         }

         this.getMViewModel().getDetailDeposit(var1, new Function1<java.util.List<? extends MedRecords>, Unit>(this) {
            final MedDetailActivity this$0;

            public final void invoke(@Nullable java.util.List<MedRecords> var1) {
            }
         });
      } else {
         var var3: LinearLayout = (this.getBinding() as ActivityMedDetailBinding).noDataLl;
         Intrinsics.f(var3, "binding.noDataLl");
         ViewKt.visible(var3);
      }
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      var var1: ActivityMedDetailBinding = this.getBinding() as ActivityMedDetailBinding;
      ViewKt.clickDelay$default(var1.medDetailIvBack, new Function1<ImageView, Unit>(this) {
         final MedDetailActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      if (this.isShowMedDetail()) {
         var var2: ImageView = var1.medDetailIvRight;
         Intrinsics.f(var1.medDetailIvRight, "medDetailIvRight");
         ViewKt.visible(var2);
      } else {
         var var3: ImageView = var1.medDetailIvRight;
         Intrinsics.f(var1.medDetailIvRight, "medDetailIvRight");
         ViewKt.gone(var3);
      }

      ViewKt.clickDelay$default(var1.medDetailIvRight, new Function1<ImageView, Unit>(this) {
         final MedDetailActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
   }
}
