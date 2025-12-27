package com.tpln.module.passbook.isprint

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.tope365.readapp.maincomponent.model.bean.ISprintDetailBean
import com.tpln.core.exts.ViewKt
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityIsprintDetailBinding
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

@Route(name = "突破或冲刺存折详情", path = "/maincomponent/isprint_detail")
class ISprintDetailActivity : UiStateActivity<ActivityIsprintDetailBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mViewModel: ISprintDetailViewModel
      private final get() {
         return this.mViewModel$delegate.getValue() as ISprintDetailViewModel;
      }



   @JvmStatic
   fun `initObserve$lambda-1`(var0: ISprintDetailActivity, var1: ISprintDetailBean) {
      Intrinsics.g(var0, "this$0");
      (var0.getBinding() as ActivityIsprintDetailBinding).setDate(var0.getIntent().getStringExtra("key_bean"));
      (var0.getBinding() as ActivityIsprintDetailBinding).setBean(var1);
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
      return layout.activity_isprint_detail;
   }

   public open fun initData() {
      var var1: Int = this.getIntent().getIntExtra("key_type", -1);
      var var2: java.lang.String = "";
      if (var1 == -1) {
         var var4: ISprintDetailViewModel = this.getMViewModel();
         var var3: java.lang.String = this.getIntent().getStringExtra("key_bean");
         if (var3 != null) {
            var2 = var3;
         }

         var4.getStudentSprintDetail(var2, this.getIntent().getIntExtra("key_studySection", 0));
      } else {
         var var12: ISprintDetailViewModel = this.getMViewModel();
         var var9: java.lang.String = this.getIntent().getStringExtra("key_bean");
         if (var9 != null) {
            var2 = var9;
         }

         var12.getStudentDetail(var2, this.getIntent().getIntExtra("key_studySection", 0));
      }

      var var10: TextView = (this.getBinding() as ActivityIsprintDetailBinding).tvTitlew;
      var1 = this.getIntent().getIntExtra("key_type", 0);
      if (var1 != 7) {
         if (var1 != 8) {
            var2 = this.getString(string.personal_title_isprint_passbook);
         } else {
            var2 = this.getString(string.personal_title_isprint_passbook);
         }
      } else {
         var2 = this.getString(string.personal_title_isprint_passbookSchool);
      }

      var10.setText(var2);
      var10 = (this.getBinding() as ActivityIsprintDetailBinding).tvGramaresprintValue;
      var1 = this.getIntent().getIntExtra("key_type", 0);
      if (var1 != 7) {
         if (var1 != 8) {
            var2 = this.getString(string.isprint_grammar_sprint);
         } else {
            var2 = this.getString(string.isprint_grammar_sprint);
         }
      } else {
         var2 = this.getString(string.isprint_grammar_breakthrough);
      }

      var10.setText(var2);
   }

   public open fun initObserve() {
      this.getMViewModel().getStudentSprintDetailData().observe(this, new com.tpln.module.passbook.isprint.a(this));
   }

   public open fun initView() {
      ViewKt.clickDelay$default((this.getBinding() as ActivityIsprintDetailBinding).ivBack, new Function1<ImageView, Unit>(this) {
         final ISprintDetailActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
   }
}
