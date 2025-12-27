package com.tpln.passbook.net.api

import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import com.tpln.passbook.net.bean.DayInfoModel
import com.tpln.passbook.net.bean.PassBookBean
import com.tpln.passbook.net.bean.StudentTotalListBean
import com.tpln.passbook.net.bean.UpdateLevelModel
import okhttp3.RequestBody

class PassBookRepository : BaseRepository<PassBookApiService> {
   public suspend fun editBookLevel(requestBody: RequestBody): Result<UpdateLevelModel> {
      return null;
   }

   public suspend fun editBookLevelConfirm(requestBody: RequestBody): Result<UpdateLevelModel> {
      return null;
   }

   public suspend fun editSpokenLevel(requestBody: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun getAudioVisualDayListOld(requestBody: RequestBody): Result<MutableList<PassBookBean>> {
      return null;
   }

   public suspend fun getAudioVisualDayListV41(requestBody: RequestBody): Result<MutableList<PassBookBean>> {
      return null;
   }

   public suspend fun getAudioVisualMonthListOld(requestBody: RequestBody): Result<MutableList<PassBookBean>> {
      return null;
   }

   public suspend fun getAudioVisualMonthListV41(requestBody: RequestBody): Result<MutableList<PassBookBean>> {
      return null;
   }

   public suspend fun getDayReadList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getEarDayInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getEarMonthInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getEtp2DayInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getEtp2MonthInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getEtp345DayMonthInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getEtpDayList(requestBody: MutableMap<String, String>): Result<MutableList<PassBookBean>> {
      return null;
   }

   public suspend fun getEtpListenDayList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getEtpListenMonthList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getEtpMonthList(requestBody: MutableMap<String, String>): Result<MutableList<PassBookBean>> {
      return null;
   }

   public suspend fun getExerciseDayList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getExerciseMonthList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getFlashCardDayInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getFlashCardMonthInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getGrammarDayList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getGrammarMonthList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getISprintDayList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getISprintMonthList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getISprintStudentDay(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getISprintStudentMonth(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getListenDayList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getListenMonthList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getMonthReadList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getNewCourseDayInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getNewCourseMonthInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getQuickRead(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun getRealExamDayList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getRealExamMonthList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getSpokenDayList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getSpokenMonthList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getStudentTotalList(body: RequestBody): Result<StudentTotalListBean> {
      return null;
   }

   public suspend fun getTotalDayList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getTotalMonthList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun getTotalRead(stdId: String): Result<PassBookBean> {
      return null;
   }

   public suspend fun getWordDayOrMonthList(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun requestAudioVisualInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestBookDayInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun requestBookInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestBookMonthInfo(requestBody: RequestBody): Result<DayInfoModel> {
      return null;
   }

   public suspend fun requestETP2Info(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestETP345Info(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestETPInfo(): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestEtpListenTrainInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestExerciseInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestFlashCardInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestGrammarInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestGrindingEarInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestISprintOrSchoolInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestListenTrainInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestNsefcInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestOralVideoInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestRealExamInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestRlStudentReadGetByStudentId(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestTotalInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun requestUpdateStudentLevel(requestBody: RequestBody): Result<UpdateLevelModel> {
      return null;
   }

   public suspend fun requestWordTrainInfo(requestBody: RequestBody): Result<PassBookBean> {
      return null;
   }

   public suspend fun updateStudentLevel(requestBody: RequestBody): Result<UpdateLevelModel> {
      return null;
   }
}
