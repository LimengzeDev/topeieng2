package com.tope365.readapp.maincomponent.ui.activity.personal

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.recyclerview.widget.LinearLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.readapp.basecommonnet.retrofit.newModel.GrammarPassbookDetailModel.RecordsBean
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.mvvm.activity.PageSourceActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityFlashCardDetailBinding
import com.tpln.refactor.databinding.ItemFlashCardDetailAdapterBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView
import java.util.HashMap
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

@Route(name = "闪卡存折详情", path = "/maincomponent/flash_card_detail")
class FlashCardDetailActivity : PageSourceActivity<ActivityFlashCardDetailBinding, RecordsBean> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val adapter: BaseRVSimpleAdapter<RecordsBean, ItemFlashCardDetailAdapterBinding>
      private final get() {
         return this.adapter$delegate.getValue() as BaseRVSimpleAdapter<RecordsBean, ItemFlashCardDetailAdapterBinding>;
      }

   private final val mViewModel: FlashCardDetailViewModel
      private final get() {
         return this.mViewModel$delegate.getValue() as FlashCardDetailViewModel;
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
      return this.getMViewModel();
   }

   public open fun bindXRecyclerView(): XRecyclerView {
      var var1: XRecyclerView = (this.getBinding() as ActivityFlashCardDetailBinding).recyclerView;
      Intrinsics.f(var1, "binding.recyclerView");
      return var1;
   }

   public open fun getEmptyImage(): Int {
      return 0;
   }

   public open fun getEmptyText(): Int {
      return string.empty_content;
   }

   public open fun getLayoutId(): Int {
      return layout.activity_flash_card_detail;
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      var var4: ActivityFlashCardDetailBinding;
      var var5: HashMap;
      var var7: java.lang.String;
      label21: {
         super.initView();
         ARouter.getInstance().inject(this);
         var4 = this.getBinding() as ActivityFlashCardDetailBinding;
         var5 = new HashMap();
         var var1: Intent = this.getIntent();
         if (var1 != null) {
            var var6: Bundle = var1.getExtras();
            if (var6 != null) {
               var var3: java.lang.String = var6.getString("flashCardType");
               var7 = var3;
               if (var3 != null) {
                  break label21;
               }
            }
         }

         var7 = "";
      }

      Intrinsics.f(var7, "intent?.extras?.getString(\"flashCardType\") ?: \"\"");
      var5.put("flashCardType", var7);
      var5.put("studentId", TPSKV.INSTANCE.getStudentId());
      var var9: Intent = this.getIntent();
      var7 = "";
      if (var9 != null) {
         var var10: Bundle = var9.getExtras();
         var7 = "";
         if (var10 != null) {
            var7 = var10.getString("date");
            if (var7 == null) {
               var7 = "";
            }
         }
      }

      Intrinsics.f(var7, "intent?.extras?.getString(\"date\") ?: \"\"");
      var5.put("date", var7);
      this.getMViewModel().addParams(new Pair[]{TuplesKt.a("dto", var5)});
      ViewKt.clickDelay$default(var4.ivBack, new Function1<ImageView, Unit>(this) {
         final FlashCardDetailActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      var4.setOperatingManager(new LinearLayoutManager(this, 1, false));
      var4.recyclerView.setAdapter(this.getAdapter());
   }

   public open fun resumeRemoteData() {
   }
}
