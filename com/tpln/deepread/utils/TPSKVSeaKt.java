package com.tpln.deepread.utils

import com.tpln.core.storage.TPSKV

public const val LDbus_DrMainBottomReadLayout: String = "LDbus_DrMainBottomReadLayout"
public const val LDbus_DrTranDialogStatusChange: String = "LDbus_DrTranDialogStatusChange"
public const val LDbus_DrTranslateContent: String = "LDbus_DrTranslateContent"
public const val is_select_recommend: String = "is_select_recommend"
public const val is_select_studycenter: String = "is_select_studycenter"
public const val point_e_eng_book_home_play_mc_topic: String = "1432608803483947008"
public const val point_e_eng_jingdu_before_reading_play_mc_topic: String = "1432646036555436032"
public const val point_e_eng_jingdu_lets_read_follow_pass_mc_topic: String = "1432647949397135360"
public const val point_e_eng_jingdu_lets_read_silent_next_mc_topic: String = "1432648297595670528"
public const val point_e_eng_jingdu_like_mc_topic: String = "1432645806149734400"
public const val point_e_eng_jingdu_quiz_score_again_mc_topic: String = "1432650922428862464"
public const val point_e_eng_jingdu_quiz_score_later_mc_topic: String = "1432651398251679744"
public const val point_e_eng_jingdu_quiz_score_ubc_topic: String = "1432650712583639040"
public const val point_engBookIntensiveReadingResultNoPass_topic: String = "1407952323430453248"
public const val point_engBookIntensiveReadingResultPass_topic: String = "1407894533638852608"
public const val point_p_eng_jingdu_pd_topic: String = "1432644714078801920"
public const val point_p_eng_jingdu_pv_topic: String = "1432644350193569792"
public const val point_p_eng_jingdu_quiz_pd_topic: String = "1432650494039429120"
public const val point_p_eng_jingdu_quiz_pv_topic: String = "1432650259112267776"

public fun TPSKV.getSelectRecommend(): Boolean {
   return false;
}

public fun TPSKV.getSelectStudyCenter(): Boolean {
   return false;
}

public fun getSensorMap(type: Int): Map<String, String> {
   return null;
}

public fun getSensorMap(key: String, value: String): Map<String, String> {
   return null;
}

public fun homeIsInRecommend(): Boolean {
   return false;
}

public fun TPSKV.setSelectRecommend(isSelect: Boolean) {
}

public fun TPSKV.setSelectStudyCenter(isSelect: Boolean) {
}

