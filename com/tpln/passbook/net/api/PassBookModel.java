package com.tpln.passbook.net.api

import androidx.lifecycle.MutableLiveData
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.passbook.net.bean.DayInfoModel
import com.tpln.passbook.net.bean.PassBookBean
import com.tpln.passbook.net.bean.StudentTotalListBean
import com.tpln.passbook.net.bean.UpdateLevelModel

class PassBookModel(repository: PassBookRepository) : BaseViewModel {
   @JvmStatic
   public PassBookModel.Companion Companion = new PassBookModel.Companion(null);
   @JvmStatic
   public java.lang.String GET_AUDIOVISUAL_PASSBOOK_INFO = "GET_AUDIOVISUAL_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_AUDIOVISUAL_PASSBOOK_INFO_OLD = "GET_AUDIOVISUAL_PASSBOOK_INFO_OLD";
   @JvmStatic
   public java.lang.String GET_BOOK_PASSBOOK_INFO = "GET_BOOK_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_ETP_LISTENTRAIN_PASSBOOK_INFO = "GET_ETP_LISTENTRAIN_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_ETP_PASSBOOK_INFO = "GET_ETP_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_EXERCISE_PASSBOOK_INFO = "GET_EXERCISE_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_FLASHCARD_PASSBOOK_INFO = "GET_FLASHCARD_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_GRAMMAR_PASSBOOK_INFO = "GET_GRAMMAR_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_GRINDINGEAR_PASSBOOK_INFO = "GET_GRINDINGEAR_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_ISPRINTORSCHOOL_PASSBOOK_INFO = "GET_ISPRINTORSCHOOL_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_LISTENTRAIN_PASSBOOK_INFO = "GET_LISTENTRAIN_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_NSEFC_PASSBOOK_INFO = "GET_NSEFC_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_ORALVIDEO_PASSBOOK_INFO = "GET_ORALVIDEO_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_EDIT_BOOK_CONFIRM_LEVEL_RESULT = "GET_PASSBOOK_EDIT_BOOK_CONFIRM_LEVEL_RESULT";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_EDIT_BOOK_LEVEL_RESULT = "GET_PASSBOOK_EDIT_BOOK_LEVEL_RESULT";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_EDIT_SPOKEN_LEVEL_RESULT = "GET_PASSBOOK_EDIT_SPOKEN_LEVEL_RESULT";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_AUDIOVISUAL = "GET_PASSBOOK_LIST_AUDIOVISUAL";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_BOOK = "GET_PASSBOOK_LIST_BOOK";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_ETP2 = "GET_PASSBOOK_LIST_ETP2";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_ETP345 = "GET_PASSBOOK_LIST_ETP345";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_ETP_DAY = "GET_PASSBOOK_LIST_ETP_DAY";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_ETP_LISTEN = "GET_PASSBOOK_LIST_ETP_LISTEN";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_ETP_MONTH = "GET_PASSBOOK_LIST_ETP_MONTH";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_EXERCISE = "GET_PASSBOOK_LIST_EXERCISE";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_FLASH_CARD = "GET_PASSBOOK_LIST_FLASH_CARD";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_FLASH_EAR = "GET_PASSBOOK_LIST_EAR";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_GRAMMAR = "GET_PASSBOOK_LIST_GRAMMAR";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_ISPRINT = "GET_PASSBOOK_LIST_ISPRINT";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_LISTEN = "GET_PASSBOOK_LIST_LISTEN";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_NEW_COURSE = "GET_PASSBOOK_LIST_NEW_COURSE";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_REALEXAM = "GET_PASSBOOK_LIST_REALEXAM";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_SPOKEN = "GET_PASSBOOK_LIST_SPOKEN";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_TOTAL = "GET_PASSBOOK_LIST_TOTAL";
   @JvmStatic
   public java.lang.String GET_PASSBOOK_LIST_WORD = "GET_PASSBOOK_LIST_WORD";
   @JvmStatic
   public java.lang.String GET_REALEXAM_PASSBOOK_INFO = "GET_REALEXAM_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_TOTAL_PASSBOOK_INFO = "GET_TOTAL_PASSBOOK_INFO";
   @JvmStatic
   public java.lang.String GET_WORDTRAIN_PASSBOOK_INFO = "GET_WORDTRAIN_PASSBOOK_INFO";

   private final val repository: PassBookRepository

   fun PassBookModel() {
   }


   public fun editBookLevel(map: MutableMap<String, String>, flag: Int) {
   }

   public fun editBookLevelConfirm(map: MutableMap<String, String>) {
   }

   public fun editSpokenLevel(map: MutableMap<String, String>, flag: Int) {
   }

   public fun getAudioVisualDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getAudioVisualDayDayListOld(map: MutableMap<String, String>) {
   }

   public fun getAudioVisualDayDayListV41(map: MutableMap<String, String>) {
   }

   public fun getAudioVisualListResult(): MutableLiveData<Result<MutableList<PassBookBean>?>> {
      return null;
   }

   public fun getAudioVisualMonthListOld(map: MutableMap<String, String>) {
   }

   public fun getAudioVisualMonthListV41(map: MutableMap<String, String>) {
   }

   public fun getBookDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getBookListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getDayReadList(map: Map<String, Any?>) {
   }

   public fun getETPDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getEarDayInfo(map: Map<String, Any?>) {
   }

   public fun getEarListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getEarMonthInfo(map: Map<String, Any?>) {
   }

   public fun getEditBookLevelConfirmResult(): MutableLiveData<Result<UpdateLevelModel>> {
      return null;
   }

   public fun getEditBookLevelResult(): MutableLiveData<Result<UpdateLevelModel>> {
      return null;
   }

   public fun getEditSpokenLevelResult(): MutableLiveData<Result<Any>> {
      return null;
   }

   public fun getEtp2DayInfo(map: Map<String, Any?>) {
   }

   public fun getEtp2ListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getEtp2MonthInfo(map: Map<String, Any?>) {
   }

   public fun getEtp345DayMonthInfo(map: Map<String, Any?>) {
   }

   public fun getEtp345ListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getEtpDayDayList(map: MutableMap<String, String>) {
   }

   public fun getEtpListDayResult(): MutableLiveData<Result<MutableList<PassBookBean>?>> {
      return null;
   }

   public fun getEtpListMonthResult(): MutableLiveData<Result<MutableList<PassBookBean>?>> {
      return null;
   }

   public fun getEtpListenDayList(map: MutableMap<String, String>) {
   }

   public fun getEtpListenMonthList(map: MutableMap<String, String>) {
   }

   public fun getEtpListenTrainDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getEtpMonthList(map: MutableMap<String, String>) {
   }

   public fun getExerciseDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getExerciseDayList(map: MutableMap<String, String>) {
   }

   public fun getExerciseListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getExerciseMonthList(map: MutableMap<String, String>) {
   }

   public fun getFlashCardDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getFlashCardDayInfo(map: Map<String, Any?>) {
   }

   public fun getFlashCardListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getFlashCardMonthInfo(map: Map<String, Any?>) {
   }

   public fun getGrammarDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getGrammarDayList(map: MutableMap<String, String>) {
   }

   public fun getGrammarListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getGrammarMonthList(map: MutableMap<String, String>) {
   }

   public fun getGrindingEarDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getISprintDayList(map: MutableMap<String, String>) {
   }

   public fun getISprintListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getISprintMonthList(map: MutableMap<String, String>) {
   }

   public fun getISprintOrSchoolDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getISprintStudentDay(map: MutableMap<String, String>) {
   }

   public fun getISprintStudentMonth(map: MutableMap<String, String>) {
   }

   public fun getListenDayList(map: MutableMap<String, String>) {
   }

   public fun getListenEtpListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getListenListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getListenMonthList(map: MutableMap<String, String>) {
   }

   public fun getListenTrainDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getMonthReadList(map: Map<String, Any?>) {
   }

   public fun getNewCourseDayInfo(map: Map<String, Any?>) {
   }

   public fun getNewCourseListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getNewCourseMonthInfo(map: Map<String, Any?>) {
   }

   public fun getNsefcDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getOralVideoDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getQuickRead(map: Map<String, Any?>, back: (PassBookBean?) -> Unit) {
   }

   public fun getRealExamDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getRealExamDayList(map: MutableMap<String, String>) {
   }

   public fun getRealExamListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getRealExamMonthList(map: MutableMap<String, String>) {
   }

   public fun getSpokenDayList(map: MutableMap<String, String>) {
   }

   public fun getSpokenListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getSpokenMonthList(map: MutableMap<String, String>) {
   }

   public fun getStudentReadGetByStudentId(back: (PassBookBean?) -> Unit) {
   }

   public fun getStudentTotalList(studySection: Int, back: (StudentTotalListBean?) -> Unit) {
   }

   public fun getTotalDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun getTotalDayDayList(map: MutableMap<String, String>) {
   }

   public fun getTotalListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getTotalMonthList(map: MutableMap<String, String>) {
   }

   public fun getTotalRead() {
   }

   public fun getWordDayOrMonthList(map: MutableMap<String, String>) {
   }

   public fun getWordListResult(): MutableLiveData<Result<DayInfoModel>> {
      return null;
   }

   public fun getWordTrainDataResult(): MutableLiveData<Result<PassBookBean>> {
      return null;
   }

   public fun requestAudioVisualInfo(map: Map<String, Any?>) {
   }

   public fun requestBookDayInfo(map: Map<String, Any?>) {
   }

   public fun requestBookInfo(map: Map<String, Any?>) {
   }

   public fun requestBookMonthInfo(map: Map<String, Any?>) {
   }

   public fun requestETPInfo(etpGameType: Int) {
   }

   public fun requestEtpListenTrainInfo(map: Map<String, Any?>) {
   }

   public fun requestExerciseInfo(map: Map<String, Any?>) {
   }

   public fun requestFlashCardInfo(map: Map<String, Any?>) {
   }

   public fun requestGrammarInfo(map: Map<String, Any?>) {
   }

   public fun requestGrindingEarInfo(map: Map<String, Any?>) {
   }

   public fun requestISprintOrSchoolInfo(map: Map<String, Any?>) {
   }

   public fun requestListenTrainInfo(map: Map<String, Any?>) {
   }

   public fun requestNsefcInfo(map: Map<String, Any?>) {
   }

   public fun requestOralVideoInfo(map: Map<String, Any?>) {
   }

   public fun requestRealExamInfo(map: Map<String, Any?>) {
   }

   public fun requestTotalInfo(map: Map<String, Any?>) {
   }

   public fun requestUpdateStudentLevel(params: MutableMap<String, String>, flag: Int) {
   }

   public fun requestWordTrainInfo(map: Map<String, Any?>) {
   }

   public fun updateStudentLevel(map: MutableMap<String, String>, flag: Int) {
   }

   companion object Companion private constructor() {
      public const val GET_AUDIOVISUAL_PASSBOOK_INFO: String
      public const val GET_AUDIOVISUAL_PASSBOOK_INFO_OLD: String
      public const val GET_BOOK_PASSBOOK_INFO: String
      public const val GET_ETP_LISTENTRAIN_PASSBOOK_INFO: String
      public const val GET_ETP_PASSBOOK_INFO: String
      public const val GET_EXERCISE_PASSBOOK_INFO: String
      public const val GET_FLASHCARD_PASSBOOK_INFO: String
      public const val GET_GRAMMAR_PASSBOOK_INFO: String
      public const val GET_GRINDINGEAR_PASSBOOK_INFO: String
      public const val GET_ISPRINTORSCHOOL_PASSBOOK_INFO: String
      public const val GET_LISTENTRAIN_PASSBOOK_INFO: String
      public const val GET_NSEFC_PASSBOOK_INFO: String
      public const val GET_ORALVIDEO_PASSBOOK_INFO: String
      public const val GET_PASSBOOK_EDIT_BOOK_CONFIRM_LEVEL_RESULT: String
      public const val GET_PASSBOOK_EDIT_BOOK_LEVEL_RESULT: String
      public const val GET_PASSBOOK_EDIT_SPOKEN_LEVEL_RESULT: String
      public const val GET_PASSBOOK_LIST_AUDIOVISUAL: String
      public const val GET_PASSBOOK_LIST_BOOK: String
      public const val GET_PASSBOOK_LIST_ETP2: String
      public const val GET_PASSBOOK_LIST_ETP345: String
      public const val GET_PASSBOOK_LIST_ETP_DAY: String
      public const val GET_PASSBOOK_LIST_ETP_LISTEN: String
      public const val GET_PASSBOOK_LIST_ETP_MONTH: String
      public const val GET_PASSBOOK_LIST_EXERCISE: String
      public const val GET_PASSBOOK_LIST_FLASH_CARD: String
      public const val GET_PASSBOOK_LIST_FLASH_EAR: String
      public const val GET_PASSBOOK_LIST_GRAMMAR: String
      public const val GET_PASSBOOK_LIST_ISPRINT: String
      public const val GET_PASSBOOK_LIST_LISTEN: String
      public const val GET_PASSBOOK_LIST_NEW_COURSE: String
      public const val GET_PASSBOOK_LIST_REALEXAM: String
      public const val GET_PASSBOOK_LIST_SPOKEN: String
      public const val GET_PASSBOOK_LIST_TOTAL: String
      public const val GET_PASSBOOK_LIST_WORD: String
      public const val GET_REALEXAM_PASSBOOK_INFO: String
      public const val GET_TOTAL_PASSBOOK_INFO: String
      public const val GET_WORDTRAIN_PASSBOOK_INFO: String

   }
}
