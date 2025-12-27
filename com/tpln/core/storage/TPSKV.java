package com.tpln.core.storage

import android.text.TextUtils
import com.tencent.mmkv.MMKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.MdmUtils
import com.tpln.core.utils.ResourceUtils
import kotlin.jvm.internal.Intrinsics

object TPSKV private constructor() {
   @JvmStatic
   public TPSKV INSTANCE = new TPSKV();


   private fun getDeskTopReservedInformation1(): String {
      var var1: java.lang.String = MMKV.mmkvWithID(SPType.SP_TYPE_USER.getKey(), 2).decodeString("reservedInformation", "");
      Intrinsics.f(var1, "mmkvWithID(SPType.SP_TYP…RESERVED_INFORMATION, \"\")");
      return var1;
   }

   private fun getDeskTopReservedInformation2(): String {
      var var1: java.lang.String = MMKV.mmkvWithID("desktop", 2).decodeString("reservedInformation", "");
      Intrinsics.f(var1, "mmkvWithID(DESKTOP_ID, M…RESERVED_INFORMATION, \"\")");
      return var1;
   }

   public fun clearLanguageType() {
      TPS.INSTANCE.remove("isHasStudent");
   }

   public fun clearTimeZoneAndCountryCode() {
      var var1: TPS = TPS.INSTANCE;
      TPS.INSTANCE.remove("timeZoneId");
      var1.remove("countryCode");
   }

   public fun get4GState(): String {
      return TPS.INSTANCE.get("is4gWithUs", "1");
   }

   public fun getAge(): Int {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("tps_age");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), 0).intValue();
   }

   public fun getArea(): String {
      return TPS.INSTANCE.get("tps_area", "");
   }

   public fun getAudioVisualAge(): Int {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("tps_audio_visual_age");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), 0).intValue();
   }

   public fun getAudioVisualVersion(): String {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("audiovisual_version ");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), "");
   }

   public fun getAutomaticOfflineBean(): String {
      return TPS.INSTANCE.get("automaticOffline", "");
   }

   public fun getAvLowDialogStatus(): Int {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("audiovisual_low_dialog_status ");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), 0).intValue();
   }

   public fun getBaseUrl(): String {
      return TPS.INSTANCE.get("tps_base_url", "");
   }

   public fun getBaseUrlExtra(): String {
      return TPS.INSTANCE.get("tps_base_url_extra", "");
   }

   public fun getBirthday(): String {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("birthday");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), "");
   }

   public fun getBookSource(): String {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("readBookBookSource_");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), "0");
   }

   public fun getChineseInvalidTime(): String {
      return TPS.INSTANCE.get("chineseInvalidTime", "");
   }

   public fun getCityName(): String {
      return TPS.INSTANCE.get("user_location_countyname", "");
   }

   public fun getClassId(): String {
      return TPS.INSTANCE.get("classId", "");
   }

   public fun getCountryCode(): String {
      return TPS.INSTANCE.get("countryCode", "");
   }

   public fun getCountryName(): String {
      return TPS.INSTANCE.get("user_location_countryname", "");
   }

   public fun getCrashCourseJson(): String {
      return TPS.INSTANCE.get("crash_course_json", "");
   }

   public fun getCurrPartInfoStr(): String {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append(this.getStudentId());
      var1.append("_currPartResInfo");
      return var2.get(var1.toString(), "");
   }

   public fun getCurrPreloadType(): String {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append(this.getStudentId());
      var1.append("_preload_clear_dir");
      return var2.get(var1.toString(), "");
   }

   public fun getDeskTopReservedInformation(): String {
      var var2: java.lang.String = this.getDeskTopReservedInformation2();
      var var1: Boolean;
      if (var2.length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         var2 = INSTANCE.getDeskTopReservedInformation1();
      }

      return var2;
   }

   public fun getDeviceId(): String {
      return TPS.INSTANCE.get("deviceId", "");
   }

   public fun TPSKV.getENGoldNum(): Long {
      Intrinsics.g(var1, "<this>");
      return TPS.INSTANCE.get("gold_num ", 0L).longValue();
   }

   public fun TPSKV.getEnBookReadLog(): String {
      Intrinsics.g(var1, "<this>");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("EnBookReadLog_ ");
      var3.append(var1.getStudentId());
      return var2.get(var3.toString(), "");
   }

   public fun getEngInvalidTime(): String {
      return TPS.INSTANCE.get("englishInvalidTime", "");
   }

   public fun getEngStudentId(): String {
      return TPS.INSTANCE.get(SPType.SP_TYPE_DEVICE, "tps_eng_studentId", "");
   }

   public fun getEnglish102IsRenew(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("english_102_is_renew");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.FALSE);
   }

   public fun getFFmpegVersion(): String {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("FFmpegVersion");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), "6");
   }

   public fun getFaceStatus(): Int {
      return TPS.INSTANCE.get("face_status", 2).intValue();
   }

   public fun getFirstExchange(): Boolean {
      return TextUtils.isEmpty(TPS.INSTANCE.get("first_exchange", ""));
   }

   public fun getFirstExchangeBook(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("first_exchange_book");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.TRUE);
   }

   public fun getGameVersion(moduleCode: String?): String {
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("newVersion");
      var2.append(this.getStudentId());
      var2.append(var1);
      return var3.get(var2.toString(), "0");
   }

   public fun getGateWay(): String {
      return TPS.INSTANCE.get("gateway", "");
   }

   public fun getGender(): String {
      return TPS.INSTANCE.get("tps_gender", "0");
   }

   public fun getGoodScope(): Int {
      return TPS.INSTANCE.get("goodScore", 70).intValue();
   }

   public fun getGradeId(): String {
      return TPS.INSTANCE.get("gradeId", "");
   }

   public fun getH5Intercept(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("H5InterceptThirdParty_");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.TRUE);
   }

   public fun getHasHomeGuide(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("home_guide");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.FALSE);
   }

   public fun getIReaderInfo(): String {
      return TPS.INSTANCE.get("iReader_info", "");
   }

   public fun getImei(): String {
      return TPS.INSTANCE.get("appImei", "");
   }

   public fun getIsBasic(): Int {
      return TPS.INSTANCE.get("is_basic", 0).intValue();
   }

   public fun getIsChild(): Int {
      return TPS.INSTANCE.get("isChild", 0).intValue();
   }

   public fun getIsCrashCourse(): Int {
      return TPS.INSTANCE.get("is_crash_course", 0).intValue();
   }

   public fun getIsDialogShowing(): Boolean {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("tps_isDialogShowing ");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), java.lang.Boolean.FALSE);
   }

   public fun getIsEyeProtection(): Boolean {
      return TPS.INSTANCE.get("isEyeProtection", java.lang.Boolean.FALSE);
   }

   public fun getIsGameOpen(): Int {
      return TPS.INSTANCE.get("isGameOpen", 0).intValue();
   }

   public fun getIsInsure(): Boolean {
      return TPS.INSTANCE.get("isInsure", java.lang.Boolean.FALSE);
   }

   public fun getIsMatchJumpDub(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("isMatchJumpDub");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.FALSE);
   }

   public fun getIsMedEnterAudiovisual(): Boolean {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("is_med_enter_audiovisual");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), java.lang.Boolean.FALSE);
   }

   public fun getIsNewBook(): Int {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("readBookIsNewBook_");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), 1).intValue();
   }

   public fun getIsOpenSensors(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("isOpenSensors");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.FALSE);
   }

   public fun getIsPlannerUser(): Boolean {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("tps_isPlannerUser ");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), java.lang.Boolean.FALSE);
   }

   public fun getIsTest(): Boolean {
      return TPS.INSTANCE.get("tps_isTest", java.lang.Boolean.FALSE);
   }

   public fun getIsToDub(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("isToDub");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.FALSE);
   }

   public fun getJumpRecommendType(): String {
      return TPS.INSTANCE.get("jump_into_recommend_type", "");
   }

   public fun getLanguage(): String {
      return TPS.INSTANCE.get("language_country", "zh_CN");
   }

   public fun getLanguageType(): Boolean {
      return TPS.INSTANCE.get("isHasStudent", java.lang.Boolean.FALSE);
   }

   public fun getLastDayTime(key: String): String {
      Intrinsics.g(var1, "key");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("lastDayTime");
      var3.append(var1);
      return var2.get(var3.toString(), "");
   }

   public fun getLatitude(): String {
      return TPS.INSTANCE.get("user_location_latitude", "");
   }

   public fun getLexiconData(): String {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("lexicon_data ");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), "");
   }

   public fun getLoginInfo(): String {
      return TPS.INSTANCE.get("EM_LOGIN_INFO", "");
   }

   public fun getLoginName(): String {
      return TPS.INSTANCE.get("loginName", "");
   }

   public fun getLongitude(): String {
      return TPS.INSTANCE.get("user_location_longitude", "");
   }

   public fun getMixBgVolume(): Float {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("MixBgVolume");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), 1.0F).floatValue();
   }

   public fun getMixFgVolume(): Float {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("MixFgVolume");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), 1.0F).floatValue();
   }

   public fun getMobile(): String {
      return TPS.INSTANCE.get("mobile", "");
   }

   public fun getNetDetectionUrl(): String {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append(this.getStudentId());
      var2.append("_net_detection_url");
      return var1.get(var2.toString(), "");
   }

   @Deprecated(message = "为了兼容之前的方法暂时保留", replaceWith = @ReplaceWith(expression = "getGameVersion(moduleCode)", imports = []))
   public fun getNewVersion(): String {
      return TPS.INSTANCE.get("newVersion", "0");
   }

   public fun getNextPartInfoStr(): String {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append(this.getStudentId());
      var2.append("_nextPartResInfo");
      return var1.get(var2.toString(), "");
   }

   public fun getOpenPage(): Int {
      return TPS.INSTANCE.get("openPage", 0).intValue();
   }

   public fun getPadType(): Int {
      return TPS.INSTANCE.get("tps_padType", 0).intValue();
   }

   public fun TPSKV.getPassBookList(): String {
      Intrinsics.g(var1, "<this>");
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("passbookList ");
      var2.append(var1.getStudentId());
      return var3.get(var2.toString(), "");
   }

   public fun getPassword(): String {
      return TPS.INSTANCE.get("tps_password", "");
   }

   public fun getPortraitUrl(): String {
      return TPS.INSTANCE.get("portraitUrl", " ");
   }

   public fun getPowerApp(): String {
      return TPS.INSTANCE.get("powerApp", "");
   }

   public fun getPreloadIds(): String {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append(this.getStudentId());
      var2.append("_preload_ids");
      return var1.get(var2.toString(), "");
   }

   public fun getPreloadResAvailable(audioVisualEpisodeId: String): Boolean {
      Intrinsics.g(var1, "audioVisualEpisodeId");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("_res_available_");
      var3.append(var1);
      return var2.get(var3.toString(), java.lang.Boolean.FALSE);
   }

   public fun getPrimaryApp(): Int {
      return TPS.INSTANCE.get("primaryApp", 1).intValue();
   }

   public fun getProductType(): String {
      return TPS.INSTANCE.get("product_type", AppManagerKt.getDefaultProductPower());
   }

   public fun getPullWordVersion(): String {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("pull_word_version ");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), "");
   }

   public fun getReadModel(): String {
      return TPS.INSTANCE.get("readModelEng", "-1");
   }

   public fun TPSKV.getRealGradeId(): String {
      Intrinsics.g(var1, "<this>");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("realGradeId ");
      var3.append(var1.getStudentId());
      return var2.get(var3.toString(), "");
   }

   public fun getRecommendJumpToModule(): String {
      return TPS.INSTANCE.get("recommend_jump_into_type", "");
   }

   public fun getRegisterSource(): Int {
      return TPS.INSTANCE.get("registerSource ", 1).intValue();
   }

   public fun getSchoolId(): String {
      return TPS.INSTANCE.get("tps_school", "");
   }

   public fun getSendPaymentId(): String {
      return TPS.INSTANCE.get("sendPaymentId", " ");
   }

   public fun getShowChangeLevelContent(): String {
      return TPS.INSTANCE.get("show_change_level_content", "");
   }

   public fun getShowHomeChange(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("homechange_");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.FALSE);
   }

   public fun getShowMedSkipGuide(): Boolean {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("show_med_skip_guide");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), java.lang.Boolean.FALSE);
   }

   public fun getSprintVersionType(): Int {
      return TPS.INSTANCE.get("tps_versionSprintType", -1).intValue();
   }

   public fun getStopGuide(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("tps_stop_guide");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.FALSE);
   }

   public fun getStudentBookId(): String {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("englishBookId_");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), "");
   }

   public fun getStudentId(): String {
      var var1: java.lang.String;
      if (AppManagerKt.isIEnglish()) {
         var1 = TPS.INSTANCE.get("tps_studentId", "");
      } else if (AppManagerKt.isIChinese()) {
         var1 = TPS.INSTANCE.get("tps_studentId", "");
      } else {
         var1 = TPS.INSTANCE.get("tps_studentId", "");
      }

      return var1;
   }

   public fun getStudentName(): String {
      return TPS.INSTANCE.get("studentName", " ");
   }

   public fun getStudentTaskBookId(): String {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("studentTaskBookId_");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), "");
   }

   public fun getStudentType(): String {
      return TPS.INSTANCE.get("tps_student_type", "");
   }

   public fun getStudySection(): Int {
      return TPS.INSTANCE.get("studySection", 0).intValue();
   }

   public fun getSystemLangSet(): Boolean {
      return TPS.INSTANCE.get("system_lang_set", java.lang.Boolean.FALSE);
   }

   public fun getSystemLoginName(): String {
      return TPS.INSTANCE.get("systemLoginName", "");
   }

   public fun getSystemRecycleType(): String {
      return TPS.INSTANCE.get("system_recycle_type", "");
   }

   public fun getTaskBookType(): Int {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("readBookTaskBookType_");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), 1).intValue();
   }

   public fun getTaskGuide(): Boolean {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("task_guide");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), java.lang.Boolean.FALSE);
   }

   public fun getTestNetworkSwitch(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("testNetworkSwitch_");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.TRUE);
   }

   public fun getTimeZone(): String {
      var var3: TPS = TPS.INSTANCE;
      var var1: java.lang.String;
      if (!AppManagerKt.isInternationChannel()) {
         var1 = "Asia/Shanghai";
      } else {
         var var2: java.lang.String = MdmUtils.Companion.getINSTANCE().getCurrentTimezone();
         var1 = var2;
         if (var2 == null) {
            var1 = "";
         }
      }

      return var3.get("timeZoneId", var1);
   }

   public fun getToLanguageSetType(): Int {
      return TPS.INSTANCE.get("languageSetType", 0).intValue();
   }

   public fun getToken(): String {
      return TPS.INSTANCE.get("tps_token", "-1");
   }

   public fun getTopLevel(): String {
      return TPS.INSTANCE.get("topLevel", "-1");
   }

   public fun getUpdateVersion(): String {
      return TPS.INSTANCE.get("appVersion", "0");
   }

   public fun getUsePreloadRes(): Boolean {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("use_preload_res_");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), java.lang.Boolean.FALSE);
   }

   public fun getUserChoiceLanguage(): String {
      return TPS.INSTANCE.get("userChoiceLanguage ", "");
   }

   public fun getUserIdEng(): String {
      return TPS.INSTANCE.get("tps_userId_eng", "");
   }

   public fun getUserRole(): String {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("user_role");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), "");
   }

   public fun getUserSetLanguage(userId: String?): Int {
      var var2: Int = 0;
      if (var1 != null) {
         var2 = TPS.INSTANCE.get(var1, 0).intValue();
      }

      return var2;
   }

   public fun getVersionType(): Int {
      try {
         return Integer.parseInt(this.getProductType());
      } catch (Exception var3) {
         var3.printStackTrace();
         return 1;
      }
   }

   public fun getVideoDuration(): Long {
      return TPS.INSTANCE.get("video_duration", 0L).longValue();
   }

   public fun getVideoId(): String {
      return TPS.INSTANCE.get("tps_video_id", "");
   }

   public fun getWordModule(): String {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("word_module ");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), "");
   }

   public fun getWordStage(): String {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("word_stage ");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), "");
   }

   public fun getXSEngineLogStatus(): Boolean {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("xsengine_log_status_");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), java.lang.Boolean.FALSE);
   }

   @Deprecated(message = "该方法已过时", replaceWith = @ReplaceWith(expression = "isSpecialVersionUser()", imports = []))
   public fun is46LevelOrPostgraduate(): Boolean {
      var var1: Boolean;
      if (!Intrinsics.b(this.getProductType(), "18") && !Intrinsics.b(this.getProductType(), "19") && !Intrinsics.b(this.getProductType(), "20")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public fun isAVCustomTips(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("av_custom_tips ");
      var1.append(this.getStudentId());
      return var2.get(var1.toString(), java.lang.Boolean.FALSE);
   }

   public fun isCloseSkill(): Boolean {
      return TPS.INSTANCE.get("isCloseSkill", java.lang.Boolean.TRUE);
   }

   public fun isEnCloseSkill(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("is_close_skill ");
      var3.append(this.getStudentId());
      var var4: java.lang.String = var3.toString();
      var var1: Boolean = true;
      if (var2.get(var4, 1).intValue() != 1) {
         var1 = false;
      }

      return var1;
   }

   public fun isEnNeedReviewSkill(): Boolean {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("is_need_review_skill ");
      var3.append(this.getStudentId());
      var var4: java.lang.String = var3.toString();
      var var1: Boolean = true;
      if (var2.get(var4, 1).intValue() != 1) {
         var1 = false;
      }

      return var1;
   }

   public fun isEngSprintHighGradeUser(): Boolean {
      return Intrinsics.b(this.getProductType(), "111");
   }

   public fun isEngSprintMiddleGradeUser(): Boolean {
      return Intrinsics.b(this.getProductType(), "110");
   }

   public fun isEnglish4Level(): Boolean {
      return Intrinsics.b(this.getProductType(), "18");
   }

   public fun isEnglish6Level(): Boolean {
      return Intrinsics.b(this.getProductType(), "19");
   }

   public fun isFrenchFutureClassroom(): Boolean {
      return Intrinsics.b(this.getProductType(), "3005");
   }

   public fun isFrenchSeaFutureClassroom(): Boolean {
      return Intrinsics.b(this.getProductType(), "3010");
   }

   public fun isFromExamWord(): Boolean {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("isFromExamWord");
      var2.append(this.getStudentId());
      return var1.get(var2.toString(), java.lang.Boolean.FALSE);
   }

   public fun isFutureBabyUser(): Boolean {
      return Intrinsics.b(this.getProductType(), "107");
   }

   public fun isFutureClassroom(): Boolean {
      return Intrinsics.b(this.getProductType(), "105");
   }

   public fun isIEnSprintSchool(): Boolean {
      return TPS.INSTANCE.get("isIEnSprintSchool", java.lang.Boolean.FALSE);
   }

   public fun isIeltsUser(): Boolean {
      return Intrinsics.b(this.getProductType(), "29");
   }

   public fun isLiveBuyUser(): Boolean {
      return Intrinsics.b(this.getProductType(), "109");
   }

   public fun isLiveUser(): Boolean {
      return Intrinsics.b(this.getProductType(), "108");
   }

   public fun isMBA(): Boolean {
      return Intrinsics.b(this.getProductType(), "23");
   }

   public fun isNeedBackToEnglish(): Boolean {
      return TPS.INSTANCE.get("isCanOpenReadWin", java.lang.Boolean.FALSE);
   }

   public fun isNeedReviewSkill(): Boolean {
      return TPS.INSTANCE.get("isNeedReviewSkill", java.lang.Boolean.TRUE);
   }

   public fun isPadPay(): Boolean {
      var var1: Boolean = false;
      if (TPS.INSTANCE.get("tps_login_is_pad_pay", 0).intValue() == 1) {
         var1 = true;
      }

      return var1;
   }

   public fun isPmCloseSkill(): Boolean {
      return TPS.INSTANCE.get("isPmCloseSkill", java.lang.Boolean.TRUE);
   }

   public fun isPmNeedReviewSkill(): Boolean {
      return TPS.INSTANCE.get("isPmNeedReviewSkill", java.lang.Boolean.TRUE);
   }

   public fun isPostgraduate(): Boolean {
      return Intrinsics.b(this.getProductType(), "20");
   }

   public fun isSchoolChannel(): Boolean {
      return TPS.INSTANCE.get("release_channel", "").equals("tpschool00");
   }

   public fun isSmartClassRoomUser(): Boolean {
      return Intrinsics.b(this.getProductType(), "106");
   }

   @Deprecated(message = "该方法已过时,业务测不再需要调用")
   public fun isSpecialVersionUser(): Boolean {
      var var1: Boolean;
      if (!this.isEnglish4Level()
         && !this.isEnglish6Level()
         && !this.isPostgraduate()
         && !this.isMBA()
         && !this.isFutureClassroom()
         && !this.isFrenchFutureClassroom()
         && !this.isFrenchSeaFutureClassroom()
         && !this.isToeflUser()
         && !this.isIeltsUser()
         && !this.isSmartClassRoomUser()
         && !this.isFutureBabyUser()
         && !this.isLiveUser()
         && !this.isLiveBuyUser()
         && !this.isEngSprintMiddleGradeUser()
         && !this.isEngSprintHighGradeUser()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public fun isToeflUser(): Boolean {
      return Intrinsics.b(this.getProductType(), "28");
   }

   public fun set4GState(type: String) {
      Intrinsics.g(var1, "type");
      TPS.INSTANCE.set("is4gWithUs", var1);
   }

   public fun setAVCustomTips(isCustomTips: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("av_custom_tips ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setAge(age: Int) {
      if (this.getAge() != 0 && this.getAge() <= 6 && var1 >= 7) {
         this.setShowHomeChange(true);
      }

      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("tps_age");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setArea(area: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("tps_area", var2);
   }

   public fun setAudioVisualAge(age: Int) {
      if (var1 > 0) {
         var var2: TPS = TPS.INSTANCE;
         var var3: StringBuilder = new StringBuilder();
         var3.append("tps_audio_visual_age");
         var3.append(this.getStudentId());
         var2.set(var3.toString(), var1);
      }
   }

   public fun setAudioVisualVersion(audioVisualVersion: String?) {
      if (var1 != null) {
         var var2: TPS = TPS.INSTANCE;
         var var3: StringBuilder = new StringBuilder();
         var3.append("audiovisual_version ");
         var3.append(INSTANCE.getStudentId());
         var2.set(var3.toString(), var1);
      }
   }

   public fun setAutomaticOfflineBean(automaticOfflineBean: String) {
      Intrinsics.g(var1, "automaticOfflineBean");
      TPS.INSTANCE.set("automaticOffline", var1);
   }

   public fun setAvLowDialogStatus(status: Int?) {
      if (var1 != null) {
         var var2: Int = var1.intValue();
         var var3: TPS = TPS.INSTANCE;
         var var4: StringBuilder = new StringBuilder();
         var4.append("audiovisual_low_dialog_status ");
         var4.append(INSTANCE.getStudentId());
         var3.set(var4.toString(), var2);
      }
   }

   public fun setBirthday(birthday: String?) {
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("birthday");
      var2.append(this.getStudentId());
      var var4: java.lang.String = var2.toString();
      var var5: java.lang.String = var1;
      if (var1 == null) {
         var5 = "";
      }

      var3.set(var4, var5);
   }

   public fun setBookSource(bookSource: String) {
      Intrinsics.g(var1, "bookSource");
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("readBookBookSource_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setChineseInvalidTime(invalidTime: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("chineseInvalidTime", var2);
   }

   public fun setCityName(regionName: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("user_location_countyname", var2);
   }

   public fun setClassId(eClassId: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("classId", var2);
   }

   public fun setCloseSkill(state: Boolean) {
      TPS.INSTANCE.set("isCloseSkill", var1);
   }

   public fun setCountryCode(code: String) {
      Intrinsics.g(var1, "code");
      TPS.INSTANCE.set("countryCode", var1);
   }

   public fun setCountryName(countryName: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("user_location_countryname", var2);
   }

   public fun setCrashCourseJson(crashCourseJson: String) {
      Intrinsics.g(var1, "crashCourseJson");
      TPS.INSTANCE.set("crash_course_json", var1);
   }

   public fun setCurrPartInfo(convertPartInfoStr: String?) {
      if (var1 != null) {
         var var3: TPS = TPS.INSTANCE;
         var var2: StringBuilder = new StringBuilder();
         var2.append(INSTANCE.getStudentId());
         var2.append("_currPartResInfo");
         var3.set(var2.toString(), var1);
      }
   }

   public fun setCurrPreloadType(resourceType: String) {
      Intrinsics.g(var1, "resourceType");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append(this.getStudentId());
      var3.append("_preload_clear_dir");
      var2.set(var3.toString(), var1);
   }

   public fun setDeskTopReservedInformation(reservedInformation: String) {
      Intrinsics.g(var1, "reservedInformation");
      TPS.INSTANCE.set(SPType.SP_TYPE_USER, "reservedInformation", var1);
   }

   public fun setDeviceId(imei: String) {
      Intrinsics.g(var1, "imei");
      TPS.INSTANCE.set("deviceId", var1);
   }

   public fun TPSKV.setENGoldNum(goldNum: Long) {
      Intrinsics.g(var1, "<this>");
      TPS.INSTANCE.set("gold_num ", var2);
   }

   public fun TPSKV.setEnBookReadLog(readLog: String) {
      Intrinsics.g(var1, "<this>");
      Intrinsics.g(var2, "readLog");
      var var4: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("EnBookReadLog_ ");
      var3.append(var1.getStudentId());
      var4.set(var3.toString(), var2);
   }

   public fun setEnIsCloseSkill(i: Int) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("is_close_skill ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setEnIsNeedReviewSkill(i: Int) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("is_need_review_skill ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setEngInvalidTime(invalidTime: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("englishInvalidTime", var2);
   }

   public fun setEngStudentId(studentId: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set(SPType.SP_TYPE_DEVICE, "tps_eng_studentId", var2);
   }

   public fun setEnglish102IsRenew(renew: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("english_102_is_renew");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setFFmpegVersion(version: String) {
      Intrinsics.g(var1, "version");
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("FFmpegVersion");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setFaceStatus(type: Int) {
      TPS.INSTANCE.set("face_status", var1);
   }

   public fun setFirstExchange() {
      TPS.INSTANCE.set("first_exchange", "first_exchange");
   }

   public fun setFirstExchangeBook(first: Boolean) {
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("first_exchange_book");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setFromExamWord(isFromExamWord: Boolean) {
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("isFromExamWord");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setGameVersion(moduleCode: String?, newVersion: String?): Unit? {
      var var6: Unit;
      if (var1 != null) {
         var var3: TPS = TPS.INSTANCE;
         var var4: StringBuilder = new StringBuilder();
         var4.append("newVersion");
         var4.append(INSTANCE.getStudentId());
         var4.append(var1);
         var var7: java.lang.String = var4.toString();
         var1 = var2;
         if (var2 == null) {
            var1 = "";
         }

         var3.set(var7, var1);
         var6 = Unit.a;
      } else {
         var6 = null;
      }

      return var6;
   }

   public fun setGateWay(url: String) {
      Intrinsics.g(var1, "url");
      TPS.INSTANCE.set("gateway", var1);
   }

   public fun setGender(gender: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("tps_gender", var2);
   }

   public fun setGoodScope(scope: Int) {
      TPS.INSTANCE.set("goodScore", var1);
   }

   public fun setGradeId(gradeId: String) {
      Intrinsics.g(var1, "gradeId");
      TPS.INSTANCE.set("gradeId", var1);
   }

   public fun setH5Intercept(isIntercept: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("H5InterceptThirdParty_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setHasHomeGuide() {
      var var1: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("home_guide");
      var2.append(this.getStudentId());
      var1.set(var2.toString(), java.lang.Boolean.TRUE);
   }

   public fun setIEnSprintSchool(iEnSprintSchool: Boolean) {
      TPS.INSTANCE.set("isIEnSprintSchool", var1);
   }

   public fun setIReaderInfo(info: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("iReader_info", var2);
   }

   public fun setImei(imei: String) {
      Intrinsics.g(var1, "imei");
      TPS.INSTANCE.set("appImei", var1);
   }

   public fun setIsBasic(type: Int) {
      TPS.INSTANCE.set("is_basic", var1);
   }

   public fun setIsChild(isChild: Int?) {
      var var2: Int;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = -1;
      }

      TPS.INSTANCE.set("isChild", var2);
   }

   public fun setIsCrashCourse(isCrashCourse: Int) {
      TPS.INSTANCE.set("is_crash_course", var1);
   }

   public fun setIsDialogShowing(isDialogShow: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("tps_isDialogShowing ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setIsEyeProtection(isEyeProtection: Boolean) {
      TPS.INSTANCE.set("isEyeProtection", var1);
   }

   public fun setIsGameOpen(isGameOpen: Int?) {
      var var2: Int;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = 0;
      }

      TPS.INSTANCE.set("isGameOpen", var2);
   }

   public fun setIsInsure(isInsure: Boolean) {
      TPS.INSTANCE.set("isInsure", var1);
   }

   public fun setIsMatchJumpDub(isMatchJumpDub: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("isMatchJumpDub");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setIsMedEnterAudiovisual(isMedEnterAudiovisual: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("is_med_enter_audiovisual");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setIsNewBook(isNewBook: Int) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("readBookIsNewBook_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setIsOpenSensors(isOpenSensors: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("isOpenSensors");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setIsPlannerUser(isPlannerUser: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("tps_isPlannerUser ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setIsTest(isTest: Boolean?) {
      var var2: Any = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("tps_isTest", var2);
   }

   public fun setIsToDub(isToDub: Boolean) {
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("isToDub");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setJumpRecommendType(type: String) {
      Intrinsics.g(var1, "type");
      TPS.INSTANCE.set("jump_into_recommend_type", var1);
   }

   public fun setLanguage(language: String) {
      Intrinsics.g(var1, "language");
      TPS.INSTANCE.set("language_country", var1);
      ResourceUtils.INSTANCE.setChange(true);
   }

   public fun setLanguageType(isHas: Boolean) {
      TPS.INSTANCE.set("isHasStudent", var1);
   }

   public fun setLastDayTime(key: String, time: String) {
      Intrinsics.g(var1, "key");
      Intrinsics.g(var2, "time");
      var var3: TPS = TPS.INSTANCE;
      var var4: StringBuilder = new StringBuilder();
      var4.append("lastDayTime");
      var4.append(var1);
      var3.set(var4.toString(), var2);
   }

   public fun setLatitude(latitude: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("user_location_latitude", var2);
   }

   public fun setLexiconData(data: String) {
      Intrinsics.g(var1, "data");
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("lexicon_data ");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setLoginInfo(info: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("EM_LOGIN_INFO", var2);
   }

   public fun setLoginName(loginName: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("loginName", var2);
   }

   public fun setLongitude(longitude: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("user_location_longitude", var2);
   }

   public fun setMixBgVolume(bgVolume: Float) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("MixBgVolume");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setMixFgVolume(fgVolume: Float) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("MixFgVolume");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setMobile(num: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("mobile", var2);
   }

   public fun setNeedBackToEnglish(state: Boolean) {
      TPS.INSTANCE.set("isCanOpenReadWin", var1);
   }

   public fun setNeedReviewSkill(state: Boolean) {
      TPS.INSTANCE.set("isNeedReviewSkill", var1);
   }

   public fun setNetDetectionUrl(url: String) {
      Intrinsics.g(var1, "url");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append(this.getStudentId());
      var3.append("_net_detection_url");
      var2.set(var3.toString(), var1);
   }

   @Deprecated(message = "为了兼容之前的方法暂时保留", replaceWith = @ReplaceWith(expression = "setGameVersion(moduleCode,newVersion)", imports = []))
   public fun setNewVersion(newVersion: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("newVersion", var2);
   }

   public fun setNextPartInfo(convertPartInfoStr: String?) {
      if (var1 != null) {
         var var3: TPS = TPS.INSTANCE;
         var var2: StringBuilder = new StringBuilder();
         var2.append(INSTANCE.getStudentId());
         var2.append("_nextPartResInfo");
         var3.set(var2.toString(), var1);
      }
   }

   public fun setOpenPage(openPage: Int) {
      TPS.INSTANCE.set("openPage", var1);
   }

   public fun setPadPay(isPadPay: Int) {
      TPS.INSTANCE.set("tps_login_is_pad_pay", var1);
   }

   public fun setPadType(padType: Int) {
      TPS.INSTANCE.set("tps_padType", var1);
   }

   public fun TPSKV.setPassBookList(passbookList: String) {
      Intrinsics.g(var1, "<this>");
      Intrinsics.g(var2, "passbookList");
      var var3: TPS = TPS.INSTANCE;
      var var4: StringBuilder = new StringBuilder();
      var4.append("passbookList ");
      var4.append(var1.getStudentId());
      var3.set(var4.toString(), var2);
   }

   public fun setPassword(password: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("tps_password", var2);
   }

   public fun setPmCloseSkill(state: Boolean) {
      TPS.INSTANCE.set("isPmCloseSkill", var1);
   }

   public fun setPmNeedReviewSkill(state: Boolean) {
      TPS.INSTANCE.set("isPmNeedReviewSkill", var1);
   }

   public fun setPortraitUrl(portraitUrl: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("portraitUrl", var2);
   }

   public fun setPowerApp(app: String) {
      Intrinsics.g(var1, "app");
      TPS.INSTANCE.set("powerApp", var1);
   }

   public fun setPreloadIds(audioVisualEpisodeIds: String) {
      Intrinsics.g(var1, "audioVisualEpisodeIds");
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append(this.getStudentId());
      var2.append("_preload_ids");
      var3.set(var2.toString(), var1);
   }

   public fun setPreloadResAvailable(audioVisualEpisodeId: String, available: Boolean) {
      Intrinsics.g(var1, "audioVisualEpisodeId");
      var var4: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("_res_available_");
      var3.append(var1);
      var4.set(var3.toString(), var2);
   }

   public fun setPrimaryApp(app: Int) {
      TPS.INSTANCE.set("primaryApp", var1);
   }

   public fun setProductType(type: String) {
      Intrinsics.g(var1, "type");
      TPS.INSTANCE.set("product_type", var1);
   }

   public fun setPullWordVersion(version: String) {
      Intrinsics.g(var1, "version");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("pull_word_version ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setReadModel(readModel: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "-1";
      }

      TPS.INSTANCE.set("readModelEng", var2);
   }

   public fun TPSKV.setRealGradeId(realGradeId: String) {
      Intrinsics.g(var1, "<this>");
      Intrinsics.g(var2, "realGradeId");
      var var3: TPS = TPS.INSTANCE;
      var var4: StringBuilder = new StringBuilder();
      var4.append("realGradeId ");
      var4.append(var1.getStudentId());
      var3.set(var4.toString(), var2);
   }

   public fun setRecommendJumpToModule(type: String) {
      Intrinsics.g(var1, "type");
      TPS.INSTANCE.set("recommend_jump_into_type", var1);
   }

   public fun setRegisterSource(mRegisterSource: Int?) {
      var var2: Int;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = 1;
      }

      TPS.INSTANCE.set("registerSource ", var2);
   }

   public fun setReleaseChannel(releaseChannel: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("release_channel", var2);
   }

   public fun setSchoolId(schoolId: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("tps_school", var2);
   }

   public fun setSendPaymentId(sendPaymentId: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "noSendPaymentId";
      }

      TPS.INSTANCE.set("sendPaymentId", var2);
   }

   public fun setShowChangeLevelContent(content: String) {
      Intrinsics.g(var1, "content");
      TPS.INSTANCE.set("show_change_level_content", var1);
   }

   public fun setShowHomeChange(boolean: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("homechange_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setShowMedSkipGuide(show: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("show_med_skip_guide");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setSprintVersionType(versionType: Int) {
      TPS.INSTANCE.set("tps_versionSprintType", var1);
   }

   public fun setStopGuide(isStop: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("tps_stop_guide");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setStudentBookId(name: String) {
      Intrinsics.g(var1, "name");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("englishBookId_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setStudentId(studentId: String?): Unit? {
      var var2: Boolean = AppManagerKt.isIEnglish();
      var var3: java.lang.String = "";
      var var6: Unit;
      if (var2 || AppManagerKt.isInternationChannel()) {
         if (var1 != null) {
            var3 = var1;
         }

         TPS.INSTANCE.set("tps_studentId", var3);
         var6 = null;
         if (var1 != null) {
            INSTANCE.setEngStudentId(var1);
            var6 = Unit.a;
         }
      } else if (AppManagerKt.isIChinese()) {
         if (var1 != null) {
            var3 = var1;
         }

         TPS.INSTANCE.set("tps_studentId", var3);
         var6 = null;
         if (var1 != null) {
            INSTANCE.setEngStudentId(var1);
            var6 = Unit.a;
         }
      } else {
         if (var1 != null) {
            var3 = var1;
         }

         TPS.INSTANCE.set("tps_studentId", var3);
         var6 = null;
         if (var1 != null) {
            INSTANCE.setEngStudentId(var1);
            var6 = Unit.a;
         }
      }

      return var6;
   }

   public fun setStudentName(name: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("studentName", var2);
   }

   public fun setStudentTaskBookId(name: String) {
      Intrinsics.g(var1, "name");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("studentTaskBookId_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setStudentType(studentType: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("tps_student_type", var2);
   }

   public fun setStudySection(studySection: Int?) {
      var var2: Any = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("studySection", var2);
   }

   public fun setSystemLangSet(set: Boolean) {
      TPS.INSTANCE.set("system_lang_set", var1);
   }

   public fun setSystemLoginName(name: String) {
      Intrinsics.g(var1, "name");
      TPS.INSTANCE.set("systemLoginName", var1);
   }

   public fun setSystemRecycleType(systemRecycleType: String) {
      Intrinsics.g(var1, "systemRecycleType");
      TPS.INSTANCE.set("system_recycle_type", var1);
   }

   public fun setTaskBookType(taskBookType: Int) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("readBookTaskBookType_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setTaskGuide(boolean: Boolean) {
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("task_guide");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setTestNetworkSwitch(isOpen: Boolean) {
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("testNetworkSwitch_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setTimeZone(timeZone: String) {
      Intrinsics.g(var1, "timeZone");
      TPS.INSTANCE.set("timeZoneId", var1);
   }

   public fun setToLanguageSetType(toType: Int) {
      TPS.INSTANCE.set("languageSetType", var1);
      ResourceUtils.INSTANCE.setChange(true);
   }

   public fun setToken(token: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("tps_token", var2);
   }

   public fun setTopLevel(level: String) {
      Intrinsics.g(var1, "level");
      TPS.INSTANCE.set("topLevel", var1);
   }

   public fun setUpdateVersion(updateVersion: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("appVersion", var2);
   }

   public fun setUsePreloadRes(isUse: Boolean) {
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("use_preload_res_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setUserChoiceLanguage(mUserChoiceLanguage: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("userChoiceLanguage ", var2);
   }

   public fun setUserIdEng(token: String?) {
      var var2: java.lang.String = var1;
      if (var1 == null) {
         var2 = "";
      }

      TPS.INSTANCE.set("tps_userId_eng", var2);
   }

   public fun setUserRole(role: String) {
      Intrinsics.g(var1, "role");
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("user_role");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setUserSetLanguage(userId: String?, lang: Int): Unit? {
      var var3: Unit;
      if (var1 != null) {
         TPS.INSTANCE.set(var1, var2);
         ResourceUtils.INSTANCE.setChange(true);
         var3 = Unit.a;
      } else {
         var3 = null;
      }

      return var3;
   }

   public fun setVersionType(versionType: Int) {
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("tps_versionType");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setVideoDuration(duration: Long) {
      TPS.INSTANCE.set("video_duration", var1);
   }

   public fun setVideoId(videoId: String) {
      Intrinsics.g(var1, "videoId");
      TPS.INSTANCE.set("tps_video_id", var1);
   }

   public fun setWordModule(type: String) {
      Intrinsics.g(var1, "type");
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("word_module ");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public fun setWordStage(stage: String) {
      Intrinsics.g(var1, "stage");
      var var2: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("word_stage ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public fun setXSEngineLogStatus(isOpen: Boolean) {
      var var3: TPS = TPS.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("xsengine_log_status_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }
}
