package com.tpln.passbook.fragment

import android.view.View
import android.widget.ImageView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView.OnScrollListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.passbook.adapter.base.BaseAdapter
import com.tpln.passbook.databinding.FragmentPassbookBinding
import com.tpln.passbook.net.api.PassBookModel
import com.tpln.passbook.net.bean.PassBookBean
import com.tpln.passbook.net.bean.StudentTotalListBean

@Route(name = "新存折详情入口", path = "/passbook/cunzhe_entance_new")
class PassBookFragment : UiStateFragment<FragmentPassbookBinding> {
   private final var cursor: String?
   private final var isShowEarTotalSecond: Int
   private final var lastVisibleItem: Int
   public final val mCacheKeyEarPopShow: String
   private final var mCurrentPage: Int
   public final var mLayoutManager: LinearLayoutManager?
      internal set
   private final var mListPageNum: Int
   private final val mOnScrollListener: OnScrollListener
   private final val mPageSize: Int
   public final val mViewModel: PassBookModel
      public final get() {
         return null;
      }

   private final var personalAdapter: BaseAdapter<PassBookBean>?
   private final var sunMoonPosition: Int


   private fun addClickArrEvent(ivTitle2: ImageView) {
   }

   private fun getDayOrMonthApi() {
   }

   private fun getStudentTotalListData(it: StudentTotalListBean?) {
   }

   private fun initAdapter() {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-10`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-11`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-12`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-13`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-16`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-18`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-20`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-21`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-23`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-25`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-27`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-28`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-29`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-30`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-31`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-32`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-33`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-34`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-35`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-36`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-37`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-38`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-5`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: PassBookFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-9`(var0: PassBookFragment, var1: Result) {
   }

   private fun initTabLayoutSunMoon() {
   }

   private fun loadData() {
   }

   private fun loadPage() {
   }

   private fun requestHeader() {
   }

   private fun showAudioVisualContent(data: PassBookBean?) {
   }

   private fun showAudioVisualTitlesAndReq() {
   }

   private fun showBookContent(data: PassBookBean?) {
   }

   private fun showBookQuickestTitles() {
   }

   private fun showBookTitlesAndReq() {
   }

   private fun showETPContent(data: PassBookBean?) {
   }

   private fun showETPTitlesAndReq() {
   }

   private fun showEtpListenTrainContent(data: PassBookBean?) {
   }

   private fun showEtpListenTrainTitlesAndReq() {
   }

   private fun showExerciseContent(data: PassBookBean?) {
   }

   private fun showExerciseTitlesAndReq() {
   }

   private fun showFlashCardContent(data: PassBookBean?) {
   }

   private fun showFlashCardTitlesAndReq() {
   }

   private fun showGrammarContent(data: PassBookBean?) {
   }

   private fun showGrammarTitlesAndReq() {
   }

   private fun showGrindingEarContent(data: PassBookBean?) {
   }

   private fun showGrindingEarTitlesAndReq() {
   }

   private fun showISprintOrSchoolContent(data: PassBookBean?) {
   }

   private fun showISprintOrSchoolTitlesAndReq() {
   }

   private fun showListContent(da: MutableList<PassBookBean>?, isNoMore: Boolean) {
   }

   private fun showListenTrainContent(data: PassBookBean?) {
   }

   private fun showListenTrainTitlesAndReq() {
   }

   private fun showNoticeEarPop(view: View) {
   }

   @JvmStatic
   fun `showNoticeEarPop$lambda-45`(var0: View) {
   }

   private fun showNsefcContent(data: PassBookBean?) {
   }

   private fun showNsefcTitlesAndReq() {
   }

   private fun showOralVideoContent(data: PassBookBean?) {
   }

   private fun showOralVideoTitlesAndReq() {
   }

   private fun showPersonalBg(data: PassBookBean?) {
   }

   private fun showRealExamContent(data: PassBookBean?) {
   }

   private fun showRealExamTitlesAndReq() {
   }

   private fun showTotalContent(data: PassBookBean?) {
   }

   private fun showTotalTitlesAndReq() {
   }

   private fun showUIStyle(type: Int) {
   }

   private fun showWordTrainContent(data: PassBookBean?) {
   }

   private fun showWordTrainTitlesAndReq() {
   }

   private fun updateListTitle() {
   }

   @JvmStatic
   fun `updateListTitle$lambda-44$lambda-43`(var0: PassBookFragment, var1: FragmentPassbookBinding) {
   }

   public override fun bindVm(): BaseViewModel {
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

   public open fun onPause() {
   }

   public open fun onResume() {
   }

   public override fun showNoNet(isShowDialog: Boolean) {
   }
}
