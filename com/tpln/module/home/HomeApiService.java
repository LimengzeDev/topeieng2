package com.tpln.module.home

import com.readapp.basecommonnet.okhttputils.request.GetVersionInfoModel
import com.tope365.readapp.books.bean.UpLoadInsert
import com.tope365.readapp.logincomponent.model.bean.GameModel
import com.tope365.readapp.logincomponent.model.bean.PowerEntity
import com.tope365.readapp.maincomponent.model.bean.ExitAppModel
import com.tope365.readapp.maincomponent.model.bean.OtherPlaceLoginModel
import com.tope365.readapp.maincomponent.model.bean.RegistrationTimeTalentsShowModel
import com.tope365.readapp.maincomponent.model.bean.StudentRewardModel
import com.tope365.readapp.maincomponent.model.bean.StudentTaskModel
import com.tope365.readapp.maincomponent.model.bean.TodayPopupModel
import com.tope365.readapp.maincomponent.model.bean.etp.CompetitionData
import com.tope365.readapp.maincomponent.model.bean.video.OpenVideoMode
import com.tope365.readapp.maincomponent.model.response.DisorderlyPriceModel
import com.tope365.readapp.maincomponent.model.response.IsCloseSkillModel
import com.tope365.readapp.maincomponent.response.BossIsShowModel
import com.tope365.readapp.maincomponent.response.HoverViewIsShowInfo
import com.tope365.readapp.offlin.model.AutomaticOfflineResponse.AutomaticOfflineData
import com.tpln.classwork.entities.StuWorkBean
import com.tpln.module.home.etp.ETPHeadSetData
import com.tpln.module.home.input.SougouVersion
import com.tpln.module.home.lotterydraw.LotteryDrawInfo
import com.tpln.module.planner.model.PlannerTaskModel
import com.tpln.network.entity.BaseModel
import com.tpln.plugin_load.bean.PluginBean
import java.util.ArrayList
import okhttp3.RequestBody
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST

interface HomeApiService {
   @POST("/english-ipetspark-web/studentInfo/bossIsShow")
   public abstract suspend fun bossIsShow(body: RequestBody): BaseModel<BossIsShowModel> {
   }

   @POST("/english-book-web/studentSkill/checkStudentSkill")
   public abstract suspend fun checkStudentSkill(body: RequestBody): BaseModel<IsCloseSkillModel> {
   }

   @POST("/english-operation-activity-web/oaUserActivity/closeFloatFrame")
   public abstract suspend fun closeHoverView(body: RequestBody): BaseModel<Any> {
   }

   @POST("/common-business-web/student/dayTotalRead/v2/view")
   public abstract suspend fun dayTotalRead(body: RequestBody): BaseModel<ExitAppModel> {
   }

   @POST("/english-student-web/disturbPriceList/getByStudentId")
   public abstract suspend fun disturbPriceList(body: RequestBody): BaseModel<DisorderlyPriceModel> {
   }

   @POST("/english-data-openapi/openapi/wordInfo/appearWordSync")
   public abstract suspend fun getAppearWordSync(body: RequestBody): BaseModel<Any> {
   }

   @POST("/english-operation-activity-web/oaUserActivity/getAuthority")
   public abstract suspend fun getAuthority(body: RequestBody): BaseModel<HoverViewIsShowInfo> {
   }

   @POST("tope-student-web/studentBusiness/getByStudentId")
   public abstract suspend fun getByStudentId(requestBody: RequestBody): BaseModel<StudentConfigModel> {
   }

   @POST("/login/power/getPower")
   public abstract suspend fun getCNPower(body: RequestBody): BaseModel<PowerEntity> {
   }

   @POST("/english-book-web/studentTask/popup")
   public abstract suspend fun getDialogHomework(body: RequestBody): BaseModel<List<StuWorkBean>> {
   }

   @POST("/english-etp-web/headphone/getHeadphoneStatusAndVolume")
   public abstract suspend fun getEtpHeadsetConfig(body: RequestBody): BaseModel<ETPHeadSetData> {
   }

   @POST("/tope-student-web/student/getIndividuationByStudentId")
   public abstract suspend fun getIndividuationByStudentId(body: RequestBody): BaseModel<OpenVideoMode> {
   }

   @POST("/english-lottery-web/renewCashStudent/getStudentReWardByStudentId")
   public abstract suspend fun getLotteryDrawInfo(body: RequestBody): BaseModel<LotteryDrawInfo> {
   }

   @POST("/tope-student-web/studentRemoteLog/getNewProtocolByStudentId")
   public abstract suspend fun getNewProtocolByStudentId(body: RequestBody): BaseModel<OtherPlaceLoginModel> {
   }

   @Headers(["apiServiceBusName:offline"])
   @POST("/tope-common-business-web/offline/info")
   public abstract suspend fun getOfflineInfo(requestBody: RequestBody): BaseModel<AutomaticOfflineData> {
   }

   @POST("/tope-student-web/appHostPlugin/dependentVersionUpgrade")
   public abstract suspend fun getPluginByPackage(body: RequestBody): BaseModel<PluginBean> {
   }

   @POST("/english-race-web/race/getRaceInfo")
   public abstract suspend fun getRaceInfo(body: RequestBody): BaseModel<GameModel> {
   }

   @GET("/english-race-web/race/getRaceStartMessage/3")
   public abstract suspend fun getRaceStartMessage(): BaseModel<CompetitionData> {
   }

   @POST("/english-race-web/style/getRegistrationTime")
   public abstract suspend fun getRegistrationTime(body: RequestBody): BaseModel<RegistrationTimeTalentsShowModel> {
   }

   @Headers(["apiServiceBusName:chinese"])
   @POST("/tope-common-business-web/api/ime/app/version/info")
   public abstract suspend fun getSouGouVersion(): BaseModel<SougouVersion> {
   }

   @POST("/english-gold-web/goldRewardDetail/getStuReadDayAndBirReward")
   public abstract suspend fun getStuReadDayAndBirReward(body: RequestBody): BaseModel<ArrayList<StudentRewardModel>> {
   }

   @POST("/english-teacher-web/studentPlan/getStudentPlanDetailH5v2")
   public abstract suspend fun getStudentPlanDetail(body: RequestBody): BaseModel<List<PlannerTaskModel>> {
   }

   @POST("/tope-student-web/studentRemoteLog/getStudentRemote")
   public abstract suspend fun getStudentRemote(body: RequestBody): BaseModel<OtherPlaceLoginModel> {
   }

   @POST("/tope-student-web/studentDayLocationRecord/insertLocationRecord")
   public abstract suspend fun insertLocationRecord(body: RequestBody): BaseModel<Any> {
   }

   @POST("/english-oral-web/uploadOralLog/insert")
   public abstract suspend fun insertOralLog(body: RequestBody): BaseModel<Any> {
   }

   @POST("/english-book-web/uploadReadLog/insert")
   public abstract suspend fun insertReadLog(body: RequestBody): BaseModel<UpLoadInsert> {
   }

   @POST("/tope-student-web/logoutNew")
   public abstract suspend fun loginOut(body: RequestBody): BaseModel<Any> {
   }

   @POST("/english-teacher-web/studentPlan/getStudentPlanDetail")
   public abstract suspend fun plannerTask(body: RequestBody): BaseModel<List<PlannerTaskModel>> {
   }

   @GET("/tope-student-web/studentDayLocationRecord/isRecord")
   public abstract suspend fun studentDayLocationRecord(): BaseModel<Boolean> {
   }

   @POST("/english-book-web/studentTask/check")
   public abstract suspend fun studentTask(body: RequestBody): BaseModel<StudentTaskModel> {
   }

   @POST("/common-business-web/studentView/view")
   public abstract suspend fun studentView(body: RequestBody): BaseModel<TodayPopupModel> {
   }

   @POST("/english-teacher-web/studentPlan/updatePlanReadStatus")
   public abstract suspend fun updatePlanReadStatus(body: RequestBody): BaseModel<Any> {
   }

   @POST("/tope-student-web/studentRemote/updateProtocolState")
   public abstract suspend fun updateProtocolState(body: RequestBody): BaseModel<Any> {
   }

   @POST("/english-teacher-web/studentPlan/updateStudentPlaning")
   public abstract suspend fun updateStudentPlaning(body: RequestBody): BaseModel<Any> {
   }

   @POST("/english-teacher-web/studentPlan/saveStudentPlanModule")
   public abstract suspend fun userSelectPlannerTask(body: RequestBody): BaseModel<Any> {
   }

   @POST("/tope-student-web/version/get")
   public abstract suspend fun versionGet(body: RequestBody): BaseModel<GetVersionInfoModel> {
   }
}
