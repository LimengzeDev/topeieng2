package com.tpln.mailbox.activity

import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.view.View.OnClickListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView.OnScrollListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.router.provider.SecurityProvider
import com.tpln.mailbox.adapter.LetterListAdapter
import com.tpln.mailbox.adapter.BaseAdapter.OnItemClickListener
import com.tpln.mailbox.adapter.BaseAdapter.OnItemDeleteClickListener
import com.tpln.mailbox.constant.LetterDataMode
import com.tpln.mailbox.databinding.LetterActivityListBinding
import com.tpln.mailbox.fragment.LetterCalendarFragment
import com.tpln.mailbox.fragment.LetterEmptyFragment
import com.tpln.mailbox.model.CalendarRequest
import com.tpln.mailbox.model.ContactBean
import com.tpln.mailbox.model.DiaryHistoryModel
import com.tpln.mailbox.viewmodel.MailBoxViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.Success

@Route(name = " 信列表，日有所思列表", path = "/letterbox/mail_list")
open class LetterListActivity : BaseLetterBoxActivity<LetterActivityListBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var addresseeType: String?
   private final var isOver: Boolean
   private final var isSearch: Boolean
   private final var isUpdate: Boolean
   private final var lastVisibleItem: Int
   private final val letterEmptyFragment: LetterEmptyFragment
      private final get() {
         return null;
      }

   private final var mAdapter: LetterListAdapter?
   private final var mCalendarFragment: LetterCalendarFragment?
   private final var mCurrentPage: Int
   private final val mGetParentListModel: ContactBean?
      private final get() {
         return null;
      }

   private final val mLayoutManager: LinearLayoutManager
      private final get() {
         return null;
      }

   private final var mLetterDataMode: LetterDataMode
   private final val mOnCalendarSelectListener: <unrepresentable>
   private final val mOnClickListener: OnClickListener
   private final val mOnItemClickListener: OnItemClickListener<DiaryHistoryModel>
   private final val mOnItemDeleteClickListener: OnItemDeleteClickListener<DiaryHistoryModel>
   private final val mOnScrollListener: OnScrollListener
   private final var mTalkDay: String?
   private final val pageType: Int
      private final get() {
         return 0;
      }

   private final var searchTime: String?
   private final val securityProvider: SecurityProvider?
      private final get() {
         return null;
      }

   private final val viewModel: MailBoxViewModel
      private final get() {
         return null;
      }



   @JvmStatic
   fun `initObserve$lambda-0`(var0: LetterListActivity, var1: Success) {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: LetterListActivity, var1: Error) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: LetterListActivity, var1: Success) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: LetterListActivity, var1: Error) {
   }

   private fun loadPage(currentPage: Int, talkDay: String?) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-7`(var0: LetterListActivity, var1: View) {
   }

   private fun refreshData() {
   }

   private fun showCalendarFragment(mCalendarRequest: CalendarRequest) {
   }

   private fun showEmpty() {
   }

   private fun showEmpty(emptyDesc: String?, showMore: Boolean?, moreBtnDesc: String?, moreBtnListener: OnClickListener) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `showEmpty$lambda-5`(var0: LetterListActivity, var1: View) {
   }

   open fun `_$_clearFindViewByIdCache`() {
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun hide() {
   }

   public fun init() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
      return false;
   }

   protected open fun onResume() {
   }
}
