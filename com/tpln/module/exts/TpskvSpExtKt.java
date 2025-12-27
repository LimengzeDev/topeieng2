package com.tpln.module.exts

import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.DateUtil
import com.tpln.core.utils.ResourceUtils
import com.tpln.refactor.R.string
import kotlin.jvm.internal.Intrinsics

public const val TALENT_GUIDE_DIALOG: String = "talent_guide_dialog"
public const val app_info_from_other_app: String = "app_info_from_other_app"
public const val competition_date: String = "competition_date"
public const val etp2_auto: String = "ETP2_AUTO"
public const val etp_game_tip_index: String = "etp_game_tip_index"
public const val is_select_recommend: String = "is_select_recommend"
public const val is_select_season: String = "is_select_season"
public const val is_select_studycenter: String = "is_select_studycenter"
public const val open_book_type: String = "open_book_type"
public const val open_peiyin_type: String = "open_peiyin_type"
public const val question_choice_next_question_enable: String = "question_choice_next_question_enable"
public const val question_title_choice_enable: String = "question_title_choice_enable"
public const val question_title_iseditable_error_question_enable: String = "question_title_iseditable_error_question_enable"
public const val question_title_istext_choice_translate_enable: String = "question_title_istext_choice_translate_enable"
public const val question_title_istext_content_translate_enable: String = "question_title_istext_content_translate_enable"
public const val question_title_istext_title_translate_enable: String = "question_title_istext_title_translate_enable"
public const val question_title_mark_enable: String = "question_title_mark_enable"
public const val select_app: String = "select_app"
public const val select_version_type: String = "select_version_type"
public const val sim_card_number: String = "sim_card_number"
public const val smart_push_recommend_mode: String = "smart_push_recommend_mode"
public const val smart_push_record: String = "smart_push_record"
public const val smart_push_shield: String = "smart_push_shield"
public const val smart_push_time: String = "smart_push_time"
public const val smart_push_time_shield: String = "smart_push_time_shield"
public const val smart_push_times: String = "smart_push_times"
public const val smart_push_type: String = "smart_push_type"
public const val token_from_other_app: String = "token_from_other_app"

public fun TPSKV.getAccountInvalidTime(): String? {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append(var0.getStudentId());
   var2.append("invalidTime");
   return var1.get(var2.toString(), "") as java.lang.String;
}

public fun TPSKV.getAppInfoFromOtherApp(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("app_info_from_other_app", "") as java.lang.String;
}

public fun TPSKV.getClickCloseCurrentDay(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var1: StringBuilder = new StringBuilder();
   var1.append(DateUtil.INSTANCE.getCurrentDate("yyy-MM-dd"));
   var1.append(var0.getStudentId());
   return var2.get(var1.toString(), java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getCurrentPushType(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("smart_push_type", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getCurrentRecommendMode(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("smart_push_recommend_mode", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getEtp2Auto(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("ETP2_AUTO", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getEtpGameTip(titleList: MutableList<String>?): String? {
   Intrinsics.g(var0, "<this>");
   var var4: TPS = TPS.INSTANCE;
   var var2: Int = 0;
   var var3: Int = (TPS.INSTANCE.get("etp_game_tip_index", 0) as java.lang.Number).intValue();
   if (var1 == null || var1.isEmpty()) {
      var2 = 1;
   }

   if (!var2) {
      var2 = var1.size();
      var4.set("etp_game_tip_index", (var3 + 1) % var1.size());
      return var1.get(var3 % var2) as java.lang.String;
   } else {
      var var5: java.lang.String;
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               var5 = ResourceUtils.getString(string.etp_game_tip_0);
            } else {
               var5 = ResourceUtils.getString(string.etp_game_tip_3);
            }
         } else {
            var5 = ResourceUtils.getString(string.etp_game_tip_2);
         }
      } else {
         var5 = ResourceUtils.getString(string.etp_game_tip_1);
      }

      var4.set("etp_game_tip_index", (var3 + 1) % 4);
      return var5;
   }
}

public fun TPSKV.getHasClearBookLog(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("clear_book_log_v2407", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getIsRaceJumpBook(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var1: StringBuilder = new StringBuilder();
   var1.append("is_race_jump_book");
   var1.append(var0.getStudentId());
   return var2.get(var1.toString(), java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getIsRaceJumpVideo(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var1: StringBuilder = new StringBuilder();
   var1.append("is_race_jump_video");
   var1.append(var0.getStudentId());
   return var2.get(var1.toString(), java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getJumpBookType(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("open_book_type", "") as java.lang.String;
}

public fun TPSKV.getJumpPeiyinType(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("open_peiyin_type", "") as java.lang.String;
}

public fun TPSKV.getRaceId(): Long {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("race_id", 0L) as java.lang.Number).longValue();
}

public fun TPSKV.getSelectRecommend(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("is_select_recommend", java.lang.Boolean.TRUE) as java.lang.Boolean;
}

public fun TPSKV.getSelectSeason(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("is_select_season", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getSelectStudyCenter(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("is_select_studycenter", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getSelectVersionType(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("select_version_type", "") as java.lang.String;
}

public fun TPSKV.getSimCardNum(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("sim_card_number", "") as java.lang.String;
}

public fun TPSKV.getSmartFinishCount(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("smart_push_times", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getSmartPushMaxCount(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("smart_push_shield", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getSmartPushMaxTime(): Long {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("smart_push_time_shield", 0L) as java.lang.Number).longValue();
}

public fun TPSKV.getSmartPushRecord(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("smart_push_record", "") as java.lang.String;
}

public fun TPSKV.getSmartUseTime(): Long {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("smart_push_time", 0L) as java.lang.Number).longValue();
}

public fun TPSKV.getTalentGuideShow(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append(var0.getStudentId());
   var2.append("talent_guide_dialog");
   var2.append(getRaceId(var0));
   return var1.get(var2.toString(), java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getTokenFromOtherApp(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("token_from_other_app", "") as java.lang.String;
}

public fun homeIsInRecommend(): Boolean {
   var var1: TPSKV = TPSKV.INSTANCE;
   var var0: Boolean;
   if (getSelectRecommend(TPSKV.INSTANCE) && getSelectStudyCenter(var1)) {
      var0 = true;
   } else {
      var0 = false;
   }

   return var0;
}

public fun TPSKV.removeEtp2Auto() {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.remove("ETP2_AUTO");
}

public fun TPSKV.setAccountInvalidTime(invalidTime: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "invalidTime");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append(var0.getStudentId());
   var3.append("invalidTime");
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setAppInfoFromOtherApp(appInfo: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "appInfo");
   TPS.INSTANCE.set("app_info_from_other_app", var1);
}

public fun TPSKV.setChoiceNextQuestionEnable(enable: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("question_choice_next_question_enable_");
   var2.append(TPSKV.INSTANCE.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun setClickCloseCurrentDay(close: Boolean?) {
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append(DateUtil.INSTANCE.getCurrentDate("yyy-MM-dd"));
   var3.append(TPSKV.INSTANCE.getStudentId());
   var var4: java.lang.String = var3.toString();
   var var1: Boolean;
   if (var0 != null) {
      var1 = var0;
   } else {
      var1 = true;
   }

   var2.set(var4, var1);
}

@JvmSynthetic
fun `setClickCloseCurrentDay$default`(var0: java.lang.Boolean, var1: Int, var2: Any) {
   if ((var1 and 1) != 0) {
      var0 = java.lang.Boolean.TRUE;
   }

   setClickCloseCurrentDay(var0);
}

public fun TPSKV.setCurrentPushType(type: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("smart_push_type", var1);
}

public fun TPSKV.setCurrentRecommendMode(type: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("smart_push_recommend_mode", var1);
}

public fun TPSKV.setETP2Auto(etp2Auto: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("ETP2_AUTO", var1);
}

public fun TPSKV.setETPHeadsetListenSwitch(isHeadsetLimit: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("headsetListenerSwitch");
   var2.append(var0.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setETPHeadsetVolume(volume: Float) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("headsetListenVolume");
   var2.append(var0.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setETPSpeakerVolume(volume: Float) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("speakerVolume");
   var2.append(var0.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setHasClearBookLog() {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("clear_book_log_v2407", java.lang.Boolean.TRUE);
}

public fun TPSKV.setIsEditableErrorQuestionEnable(enable: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("question_title_iseditable_error_question_enable_");
   var3.append(TPSKV.INSTANCE.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setIsRaceJumpBook(isRaceJumpBook: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("is_race_jump_book");
   var2.append(var0.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setIsRaceJumpVideo(isRaceJumpVideo: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("is_race_jump_video");
   var3.append(var0.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setIsTextChoiceTranslateEnable(enable: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("question_title_istext_choice_translate_enable_");
   var2.append(TPSKV.INSTANCE.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setIsTextContentTranslateEnable(enable: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("question_title_istext_content_translate_enable_");
   var3.append(TPSKV.INSTANCE.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setIsTextTitleTranslateEnable(enable: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("question_title_istext_title_translate_enable_");
   var2.append(TPSKV.INSTANCE.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setJumpBookType(type: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "type");
   TPS.INSTANCE.set("open_book_type", var1);
}

public fun TPSKV.setJumpPeiyinType(type: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "type");
   TPS.INSTANCE.set("open_peiyin_type", var1);
}

public fun TPSKV.setQuestionChoiceMarkEnable(enable: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("question_title_choice_enable_");
   var3.append(TPSKV.INSTANCE.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setQuestionTitleMarkEnable(enable: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("question_title_mark_enable_");
   var3.append(TPSKV.INSTANCE.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setRaceId(raceId: Long) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("race_id", var1);
}

public fun TPSKV.setSelectRecommend(isSelect: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("is_select_recommend", var1);
}

public fun TPSKV.setSelectSeason(isSelect: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("is_select_season", var1);
}

public fun TPSKV.setSelectStudyCenter(isSelect: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("is_select_studycenter", var1);
}

public fun TPSKV.setSelectVersionType(versionType: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "versionType");
   TPS.INSTANCE.set("select_version_type", var1);
}

public fun TPSKV.setSimCardNum(simCardNumber: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "simCardNumber");
   TPS.INSTANCE.set("sim_card_number", var1);
}

public fun TPSKV.setSmartFinishCount(count: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("smart_push_times", var1);
}

public fun TPSKV.setSmartPushMaxCount(count: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("smart_push_shield", var1);
}

public fun TPSKV.setSmartPushMaxTime(count: Long) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("smart_push_time_shield", var1);
}

public fun TPSKV.setSmartPushRecord(info: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "info");
   TPS.INSTANCE.set("smart_push_record", var1);
}

public fun TPSKV.setSmartUseTime(time: Long) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("smart_push_time", var1);
}

public fun TPSKV.setTalentGuideShow() {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append(var0.getStudentId());
   var2.append("talent_guide_dialog");
   var2.append(getRaceId(var0));
   var1.set(var2.toString(), java.lang.Boolean.TRUE);
}

public fun TPSKV.setTextContentMarkEnable(enable: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("text_content_mark_enable_");
   var2.append(TPSKV.INSTANCE.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setTokenFromOtherApp(token: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "token");
   TPS.INSTANCE.set("token_from_other_app", var1);
}

