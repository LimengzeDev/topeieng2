package com.tpln.module.passbook.etp

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.tope365.readapp.maincomponent.model.bean.Etp2PkDetailRecordItem
import com.tpln.core.exts.UtilExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.HeaderController
import com.tpln.mvvm.activity.PageSourceBarActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.R.drawable
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityEtp2DetailBinding
import com.tpln.refactor.databinding.ItemEtp2CunzheDetailBinding
import com.tpln.refactor.databinding.ItemTitleBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

@Route(name = "ETP2存折详情", path = "/maincomponent/etp2_detail")
class ETP2DetailActivity : PageSourceBarActivity<ActivityEtp2DetailBinding, Etp2PkDetailRecordItem>, HeaderController {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var createTime: String?
   private final val mAdapter: BaseRVSimpleAdapter<Etp2PkDetailRecordItem, ItemEtp2CunzheDetailBinding>
      private final get() {
         return this.mAdapter$delegate.getValue() as BaseRVSimpleAdapter<Etp2PkDetailRecordItem, ItemEtp2CunzheDetailBinding>;
      }

   private final val viewModel: ETP2DetailViewModel
      private final get() {
         return this.viewModel$delegate.getValue() as ETP2DetailViewModel;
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
      return this.getViewModel();
   }

   public open fun bindXRecyclerView(): XRecyclerView {
      var var1: XRecyclerView = (this.getBinding() as ActivityEtp2DetailBinding).xrvList;
      Intrinsics.f(var1, "binding.xrvList");
      return var1;
   }

   public open fun getEmptyImage(): Int {
      return drawable.icon_empty_normal_square;
   }

   public open fun getEmptyText(): Int {
      return string.empty_data;
   }

   public open fun getHeaderLayoutBinding(headerContent: FrameLayout): ViewDataBinding? {
      Intrinsics.g(var1, "headerContent");
      var var2: ItemTitleBinding = DataBindingUtil.i(this.getLayoutInflater(), layout.item_title, var1, false) as ItemTitleBinding;
      var2.tvTitle.setText(this.getString(string.personal_title_etp2_passbook));
      ViewKt.clickDelay$default(var2.ivBack, new Function1<ImageView, Unit>(this) {
         final ETP2DetailActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      return var2;
   }

   public open fun getHeaderView(headerContent: ViewGroup): View? {
      Intrinsics.g(var1, "headerContent");
      return null;
   }

   public open fun getLayoutId(): Int {
      return layout.activity_etp2_detail;
   }

   public open fun initArgus() {
      super.initArgus();
      var var1: Bundle = this.getIntent().getExtras();
      var var2: java.lang.String;
      if (var1 != null) {
         var2 = var1.getString("key_bean");
      } else {
         var2 = null;
      }

      this.createTime = var2;
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      super.initView();
      ARouter.getInstance().inject(this);
      var var1: java.lang.String = this.createTime;
      if (this.createTime != null) {
         this.getViewModel().addParams(new Pair[]{new Pair("date", var1), new Pair("studentID", TPSKV.INSTANCE.getStudentId())});
      }

      UtilExtsKt.nullTo((this.getBinding() as ActivityEtp2DetailBinding).xrvList.getAdapter(), new Function0<Unit>(this) {
         final ETP2DetailActivity this$0;

         public final void invoke() {
         }
      });
   }
}
