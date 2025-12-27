package com.tpln.passbook.net.api

import com.tpln.network.entity.BaseModel
import com.tpln.passbook.net.bean.DayInfoModel
import com.tpln.passbook.net.bean.PassBookBean
import com.tpln.passbook.net.bean.StudentTotalListBean
import com.tpln.passbook.net.bean.UpdateLevelModel
import okhttp3.RequestBody
import retrofit2.http.GET
import retrofit2.http.POST

interface PassBookApiService {
   @POST("/english-book-web/studentRead/updateStudentLevel")
   public abstract suspend fun editBookLevel(requestBody: RequestBody): BaseModel<UpdateLevelModel> {
   }

   @POST("/english-book-web/studentRead/updateStudentLevelDownByConfirm")
   public abstract suspend fun editBookLevelConfirm(requestBody: RequestBody): BaseModel<UpdateLevelModel> {
   }

   @POST("/english-oral-web/studentOral/adjustLevel")
   public abstract suspend fun editSpokenLevel(requestBody: RequestBody): BaseModel<Any> {
   }

   @POST("/english-ee-server/eeRecordController/listDayRead")
   public abstract suspend fun getAudioVisualDayListOld(requestBody: RequestBody): BaseModel<MutableList<PassBookBean>> {
   }

   @POST("/english-audio-visual-web/dayAudioVisual/listByPage")
   public abstract suspend fun getAudioVisualDayListV41(requestBody: RequestBody): BaseModel<MutableList<PassBookBean>> {
   }

   @POST("/english-ee-server/eeRecordController/listMonthRead")
   public abstract suspend fun getAudioVisualMonthListOld(requestBody: RequestBody): BaseModel<MutableList<PassBookBean>> {
   }

   @POST("/english-audio-visual-web/monthAudioVisual/listByPage")
   public abstract suspend fun getAudioVisualMonthListV41(requestBody: RequestBody): BaseModel<MutableList<PassBookBean>> {
   }

   @POST("/english-book-web/scDayRead/list")
   public abstract suspend fun getDayReadList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-video-web/videoDeposit/dayDeposit")
   public abstract suspend fun getEarDayInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-video-web/videoDeposit/monthDeposit")
   public abstract suspend fun getEarMonthInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-poker-web/pokerDay/list")
   public abstract suspend fun getEtp2DayInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-poker-web/pokerMonth/list")
   public abstract suspend fun getEtp2MonthInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-etp-word-web/passbook/listByPage")
   public abstract suspend fun getEtp345DayMonthInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @GET("english-etp-web/initiation_read/day_read_list")
   public abstract suspend fun getEtpDayList(requestBody: MutableMap<String, String>): BaseModel<MutableList<PassBookBean>> {
   }

   @POST("/english-new-listen-web/day/selectPage")
   public abstract suspend fun getEtpListenDayList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-new-listen-web/month/selectPage")
   public abstract suspend fun getEtpListenMonthList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @GET("english-etp-web/initiation_read/month_read_list")
   public abstract suspend fun getEtpMonthList(requestBody: MutableMap<String, String>): BaseModel<MutableList<PassBookBean>> {
   }

   @POST("/english-book-web/dayExercise/list")
   public abstract suspend fun getExerciseDayList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-book-web/monthExercise/list")
   public abstract suspend fun getExerciseMonthList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-flash-card-web/passbook/listPassbookByDay")
   public abstract suspend fun getFlashCardDayInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-flash-card-web/passbook/listPassbookByMonth")
   public abstract suspend fun getFlashCardMonthInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-grammar-web/dayGrammer/list")
   public abstract suspend fun getGrammarDayList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-grammar-web/monthGrammer/list")
   public abstract suspend fun getGrammarMonthList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-sprint-web/studentDaySprint/selectPage")
   public abstract suspend fun getISprintDayList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-sprint-web/studentMonthSprint/selectPage")
   public abstract suspend fun getISprintMonthList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-sprint-web/studentDay/selectPage")
   public abstract suspend fun getISprintStudentDay(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-sprint-web/studentMonth/selectPage")
   public abstract suspend fun getISprintStudentMonth(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-listen-web/dayListen/listByStudentId")
   public abstract suspend fun getListenDayList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-listen-web/monthListen/listByStudentId")
   public abstract suspend fun getListenMonthList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-book-web/scMonthRead/list")
   public abstract suspend fun getMonthReadList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-course-web/studentDayCourse/listByStudentId")
   public abstract suspend fun getNewCourseDayInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-course-web/studentMonthCourse/listByStudentId")
   public abstract suspend fun getNewCourseMonthInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-book-web/scStudentRead/getByStudentId")
   public abstract suspend fun getQuickRead(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-book-web/dayItem/getDayItem")
   public abstract suspend fun getRealExamDayList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-book-web/monthItem/getMonthItem")
   public abstract suspend fun getRealExamMonthList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-oral-web/dayOral/list")
   public abstract suspend fun getSpokenDayList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-oral-web/monthOral/list")
   public abstract suspend fun getSpokenMonthList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-sprint-web/studentTotal/list")
   public abstract suspend fun getStudentTotalList(requestBody: RequestBody): BaseModel<StudentTotalListBean> {
   }

   @POST("/common-business-web/student/dayTotalRead/list")
   public abstract suspend fun getTotalDayList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/common-business-web/student/monthTotalRead/list")
   public abstract suspend fun getTotalMonthList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("eeRecordController/getTotalRead/{studentID}")
   public abstract suspend fun getTotalRead(studentID: String): BaseModel<PassBookBean> {
   }

   @POST("/data-unify-word-new/unify/record/listWordRecordByDayOrMonth")
   public abstract suspend fun getWordDayOrMonthList(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/data-unify-word-new/unify/record/listWordRecordByDayOrMonth")
   public abstract suspend fun getWordDayOrMonthListTest(productPower: Int, channel: String, versionCode: Int, requestBody: RequestBody): BaseModel<
         DayInfoModel
      > {
   }

   @POST("/english-audio-visual-web/studentAudioVisual/getBankbookByStudentId")
   public abstract suspend fun requestAudioVisualInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-book-web/dayRead/list")
   public abstract suspend fun requestBookDayInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-student-web/studentRead/getByStudentId")
   public abstract suspend fun requestBookInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-book-web/monthRead/list")
   public abstract suspend fun requestBookMonthInfo(requestBody: RequestBody): BaseModel<DayInfoModel> {
   }

   @POST("/english-poker-web/studentPoker/getByStudentId")
   public abstract suspend fun requestETP2Info(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-etp-word-web/passbook/total")
   public abstract suspend fun requestETP345Info(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @GET("/english-etp-web/initiation_read/get_student_read/{studentId}")
   public abstract suspend fun requestETPInfo(studentID: String): BaseModel<PassBookBean> {
   }

   @POST("/english-new-listen-web/total/get")
   public abstract suspend fun requestEtpListenTrainInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-student-web/studentExercise/getByStudentId")
   public abstract suspend fun requestExerciseInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-flash-card-web/passbook/getPassbookSummary")
   public abstract suspend fun requestFlashCardInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-grammar-web/totalGrammer/get")
   public abstract suspend fun requestGrammarInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-video-web/videoDeposit/totalDeposit")
   public abstract suspend fun requestGrindingEarInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-sprint-web/studentTotalSprint/get")
   public abstract suspend fun requestISprintOrSchoolInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-listen-web/totalListen/getByStudentId")
   public abstract suspend fun requestListenTrainInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-course-web/studentTotalCourse/getByStudentId")
   public abstract suspend fun requestNsefcInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-oral-web/studentOral/getByStudentId")
   public abstract suspend fun requestOralVideoInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-book-web/studentItem/getStudentItem")
   public abstract suspend fun requestRealExamInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-book-web/rlStudentRead/getByStudentId")
   public abstract suspend fun requestRlStudentReadGetByStudentId(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/common-business-web/student/studentTotalRead/getByStudentId")
   public abstract suspend fun requestTotalInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-book-web/rlStudentRead/updateStudentLevel")
   public abstract suspend fun requestUpdateStudentLevel(requestBody: RequestBody): BaseModel<UpdateLevelModel> {
   }

   @POST("/data-unify-word-new/unify/record/selectWordTotalRecordByStudentId")
   public abstract suspend fun requestWordTrainInfo(requestBody: RequestBody): BaseModel<PassBookBean> {
   }

   @POST("/english-book-web/scStudentRead/updateStudentLevel")
   public abstract suspend fun updateStudentLevel(requestBody: RequestBody): BaseModel<UpdateLevelModel> {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
