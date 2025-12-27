package com.tpln.passbook

object PassBookConstant private constructor() {
   @JvmStatic
   public PassBookConstant INSTANCE = new PassBookConstant();

   public const val ACTION_HOME_REFRESH_ETP2_CONFIG: String = "action.home_refresh_etp2config"
   public const val ACTION_HOME_REFRESH_PERSON: String = "action.home_refresh_person"
   public const val KType: String = "type"
   public const val MAIN_PERSONAL_ENTRANCE: String = "/maincomponent/cunzhe_entance_new"
   public const val MAIN_PERSONAL_ENTRANCE_DESC: String = "新存折详情入口"
   public const val MAIN_PERSONAL_ENTRANCE_NEW: String = "/passbook/cunzhe_entance_new"
   public const val MAIN_PERSONAL_ETP2_DETAIL: String = "/maincomponent/etp2_detail"
   public const val MAIN_PERSONAL_ETP2_DETAIL_DESC: String = "ETP2存折详情"
   public const val MAIN_PERSONAL_ETP_DETAIL: String = "/maincomponent/etp_detail"
   public const val MAIN_PERSONAL_ETP_DETAIL_DESC: String = "ETP存折详情"
   public const val MAIN_PERSONAL_FLASH_CARD_DETAIL: String = "/maincomponent/flash_card_detail"
   public const val MAIN_PERSONAL_FLASH_CARD_DETAIL_DESC: String = "闪卡存折详情"
   public const val MAIN_PERSONAL_GRAMMAR_DETAIL: String = "/maincomponent/grammar_detail"
   public const val MAIN_PERSONAL_GRAMMAR_DETAIL_DESC: String = "语法训练存折详情"
   public const val MAIN_PERSONAL_ISPRINT_DETAIL: String = "/maincomponent/isprint_detail"
   public const val MAIN_PERSONAL_ISPRINT_DETAIL_DESC: String = "突破或冲刺存折详情"
   public const val MAIN_PERSONAL_LISTEN_DETAIL: String = "/maincomponent/Listen_detail"
   public const val MAIN_PERSONAL_LISTEN_DETAIL_DESC: String = "听力或单词存折详情"
   public const val MAIN_PERSONAL_PASSBOOK: String = "/maincomponent/passbook"
   public const val MAIN_PERSONAL_PASSBOOK_LIST: String = "存折列表"
   public const val MAIN_PERSONAL_PASSBOOK_NEW: String = "/passbook/day_and_month"
   public const val MAIN_PERSONAL_SENTENCE_DETAIL: String = "/maincomponent/sentence_detail"
   public const val MAIN_PERSONAL_SENTENCE_DETAIL_DESC: String = "习题存折详情"
   public const val MAIN_PERSONAL_SHARPEN_EAR_DETAIL: String = "/maincomponent/sharpen_ear_detail"
   public const val MAIN_PERSONAL_SHARPEN_EAR_DETAIL_DESC: String = "磨耳朵存折详情"
   public const val TYPE_ALL_TOTAL_PASSBOOK: Int = 0
   public const val TYPE_AUDIOVISUAL_TOTAL_PASSBOOK: Int = 2
   public const val TYPE_BOOK_QUICKEST: Int = 26
   public const val TYPE_BOOK_TOTAL_PASSBOOK: Int = 3
   public const val TYPE_ETP2_PASSBOOK: Int = 11
   public const val TYPE_ETP3_PASSBOOK: Int = 22
   public const val TYPE_ETP4_PASSBOOK: Int = 23
   public const val TYPE_ETP5_PASSBOOK: Int = 24
   public const val TYPE_ETP_LISTEN: Int = 25
   public const val TYPE_ETP_TOTAL_PASSBOOK: Int = 1
   public const val TYPE_EXERCISE_TOTAL_PASSBOOK: Int = 5
   public const val TYPE_FLASH_CARD_TOTAL_PASSBOOK: Int = 12
   public const val TYPE_GRAMMAR_TOTAL_PASSBOOK: Int = 6
   public const val TYPE_I_SPRINT: Int = 8
   public const val TYPE_I_SPRINT4LEVEL: Int = 13
   public const val TYPE_I_SPRINT6LEVEL: Int = 14
   public const val TYPE_I_SPRINTMBA: Int = 16
   public const val TYPE_I_SPRINTPOSTGRADUATE: Int = 15
   public const val TYPE_I_SPRINT_SCHOOL: Int = 7
   public const val TYPE_I_SPRINT_iEnSprint_IELTSl: Int = 21
   public const val TYPE_I_SPRINT_iEnSprint_TOEFL: Int = 20
   public const val TYPE_LISTEN_TRAIN_TOTAL_PASSBOOK: Int = 9
   public const val TYPE_NSEFC_TOTAL_PASSBOOK: Int = 17
   public const val TYPE_REALEXAM: Int = 18
   public const val TYPE_SHARPEN_EAR: Int = 19
   public const val TYPE_VIDEO_TOTAL_PASSBOOK: Int = 4
   public const val TYPE_WORD_TRAIN_TOTAL_PASSBOOK: Int = 10
   public final var enSprintDefaultIndex: Int = 0
      internal set
   public final var enSprintDefaultStudySection: Int = 0
      internal set
   public const val point_en_my_info_collect_button_mv_topic: String = "143810589674699680"
   public const val point_en_my_info_grammar_passbook_pv_topic: String = "1438385048430649292"
   public const val point_en_my_info_hear_mc_topic: String = "1438183887069447191"
   public const val point_en_my_info_word_mc_topic: String = "1438262049121077561"
   public const val point_engBookKnowledge_topic: String = "1407893451999154176"
   public const val point_engBookLevelUpdate_topic: String = "143924288544670068422"
   public const val point_engUserInfoAudiovisual_topic: String = "1407899974385143808"
   public const val point_engUserInfoBook_topic: String = "1407900119881355264"
   public const val point_engUserInfoETP_topic: String = "1407899831149662208"
   public const val point_engUserInfoExercise_topic: String = "1407900443748732928"
   public const val point_engUserInfoGrammar_topic: String = "1407900578335559680"
   public const val point_engUserInfoPassbookAudiovisual_topic: String = "1407946422963277824"
   public const val point_engUserInfoPassbookBook_topic: String = "1407946577305276416"
   public const val point_engUserInfoPassbookETP_topic: String = "1407946227303190528"
   public const val point_engUserInfoPassbookExercise_topic: String = "1407946904737812480"
   public const val point_engUserInfoPassbookVideo_topic: String = "1407946744846749696"
   public const val point_engUserInfoSeeDetails_topic: String = "1407899333663264768"
   public const val point_engUserInfoVideo_topic: String = "1407900310403420160"
   public const val pre_bankbook_pv: String = "143984496337579400443"


   public fun isLowerVersionPad(): Boolean {
      return false;
   }

   enum class ISprintVersionType {
      @JvmStatic
      I_SPRINT4LEVEL(18, "i冲刺4级 SprintVersionType类型"),
      @JvmStatic
      I_SPRINT6LEVEL(19, "i冲刺6级 SprintVersionType类型"),
      @JvmStatic
      I_SPRINTMBA(23, "i冲刺MBA SprintVersionType类型"),
      @JvmStatic
      I_SPRINTPOSTGRADUATE(20, "i冲刺考研 SprintVersionType类型"),
      @JvmStatic
      I_SPRINT_iEnSprint_IELTSl(29, "i冲刺雅思 SprintVersionType类型"),
      @JvmStatic
      I_SPRINT_iEnSprint_TOEFL(28, "i冲刺托福 SprintVersionType类型");

      @JvmStatic
      private PassBookConstant.ISprintVersionType[] $VALUES = $values();

      public final val aliasName: String
      public final val index: Int

      init {
         this.index = var3;
         this.aliasName = var4;
      }
   }
}
