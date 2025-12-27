package com.tpln.deepread.activity

import android.content.Intent
import android.graphics.Typeface
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.DrListAdapter
import com.tpln.deepread.bean.DrOptionBookDetail
import com.tpln.deepread.bean.IntensiveMessageVo
import com.tpln.deepread.databinding.DrActivityListBinding
import com.tpln.deepread.dialog.SelectLevelDialog
import com.tpln.deepread.model.DrListViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import java.util.ArrayList

@Route(name = "精读自选入口列表", path = "/deepread/option_list")
class DrOptionalListActivity : UiStateActivity<DrActivityListBinding> {
   private final var bookId: String
   private final var bookname: String?
   public final var isRefresh: Boolean
      private set
   private final var isSelectBook: Boolean
   public final var linearLayoutManager: LinearLayoutManager?
      internal set
   private final var listBgType: Int
   public final var mAdapter: DrListAdapter?
      private set
   private final var mCurrentBookRightRate: Int
   public final val mViewModel: DrListViewModel
      public final get() {
         return null;
      }

   private final var selectLevel: Int
   private final var selectLevelDialog: SelectLevelDialog?
   public final var typeface: Typeface?
      internal set


   private fun aboutListData(it: ArrayList<IntensiveMessageVo>) {
   }

   private fun getBookDetailById(detailreadBookId: String, rightRate: Int) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-6$lambda-1`(var0: DrOptionalListActivity, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-6$lambda-2`(var0: View) {
   }

   @JvmStatic
   fun `initView$lambda-6$lambda-5$lambda-4$lambda-3`(var0: DrOptionalListActivity, var1: IntensiveMessageVo) {
   }

   private fun initViewBefore() {
   }

   private fun toPageMain(detail: DrOptionBookDetail?) {
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }

   protected open fun onDestroy() {
   }

   public open fun sensorsExposure() {
   }

   public fun showDrRankPage() {
   }
}
