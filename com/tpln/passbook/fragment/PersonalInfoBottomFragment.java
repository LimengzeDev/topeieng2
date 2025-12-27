package com.tpln.passbook.fragment

import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.passbook.databinding.FragmentPersonalBottom2Binding
import com.tpln.passbook.net.api.PassBookModel
import com.tpln.passbook.net.bean.PassBookBean
import com.tpln.passbook.net.bean.PersonalTitleBean
import com.tpln.passbook.net.bean.StudentTotalListBean

class PersonalInfoBottomFragment : UiStateFragment<FragmentPersonalBottom2Binding> {
   private final var clickItemPosition: Int
   private final var isUpAndDownCanClick: Boolean
   private final val list: MutableList<PersonalTitleBean>
   private final var mAddSubtractClick: (() -> Unit)?
   private final var mOnclickId: Int
   public final val mViewModel: PassBookModel
      public final get() {
         return null;
      }

   private final var updown: Int


   private fun changeLevel() {
   }

   private fun changeOralLevel() {
   }

   private fun checkNetAndRequest(requestApi: () -> Unit) {
   }

   private fun click(typeId: Int) {
   }

   private fun editBookAndSpokenLevel(currentLevel: Int, isBookTab: Boolean, isSubtract: Boolean) {
   }

   private fun getStudentTotalListData(it: StudentTotalListBean?) {
   }

   @JvmStatic
   fun `initObserve$lambda-10`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-11`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-12`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-13`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-16`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-18`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-21`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-22`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-5`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-9`(var0: PersonalInfoBottomFragment, var1: Result) {
   }

   private fun jumpInfoPage() {
   }

   private fun onRefreshInfoAfterUpload() {
   }

   private fun setClickEvent() {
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

   private fun showExclusiveUI(type: Int) {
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

   private fun showListenTrainContent(data: PassBookBean?) {
   }

   private fun showListenTrainTitlesAndReq() {
   }

   private fun showNsefcContent(data: PassBookBean?) {
   }

   private fun showNsefcTitlesAndReq() {
   }

   private fun showOralVideoContent(data: PassBookBean?) {
   }

   private fun showOralVideoTitlesAndReq() {
   }

   private fun showRealExamContent(data: PassBookBean?) {
   }

   private fun showRealExamTitlesAndReq() {
   }

   private fun showStageLevelDialog() {
   }

   private fun showTotalContent(data: PassBookBean?) {
   }

   private fun showTotalTitlesAndReq() {
   }

   private fun showWordTrainContent(data: PassBookBean?) {
   }

   private fun showWordTrainTitlesAndReq() {
   }

   private fun updateLevel(currentLevel: Int, isBookTab: Boolean, flag: Int) {
   }

   public override fun bindVm(): BaseViewModel {
      return null;
   }

   public fun getCurrentLevel(): Int {
      return 0;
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

   public fun isCheckedTotal(): Boolean {
      return false;
   }

   public override fun onDestroyView() {
   }

   public fun onRefreshInfo() {
   }

   public fun onRefreshTabList() {
   }

   public open fun onResume() {
   }

   public open fun resumeRemoteData() {
   }

   public fun setSubtractClickListener(addSubtractClick: () -> Unit) {
   }
}
