package com.tpln.core.utils.international

import com.tpln.core.storage.TPS

object InternationalConfig private constructor() {
   @JvmStatic
   public InternationalConfig INSTANCE = new InternationalConfig();

   public const val ACCOUNT_RENEWAL: String = "accountRenewal"
   public const val ACTIVITY_CENTER: String = "activityCenter"
   public const val ACTIVITY_MSG: String = "activityMsg"
   public const val ANSWER_PAPER: String = "answerPaper"
   public const val BOOKS: String = "Books"
   public const val BOOK_OPTIONAL: String = "bookOptional"
   public const val BOOK_PASSBOOK: String = "bookPassbook"
   public const val CALL: String = "call"
   public const val CLOSE_CHECK_MP3: String = "closeCheckMp3"
   public const val CLOSE_GUIDE_VIDEO: String = "closeGuideVideo"
   public const val CLOSE_TRANSLATION: String = "closeTranslation"
   public const val CONTACT_WITH_US: String = "contactWithUs"
   public const val CONTINUOUS_DAYS: String = "continuousDays"
   public const val COUNTRY_CODE: String = "countryCode"
   public const val DAILY_STORY: String = "dailyStory"
   public const val DETECTION: String = "detection"
   public const val EL: String = "elVideoDetail"
   public const val EN_FLASH_CARD: String = "englishFlashCard"
   public const val ERROR_CORRECTION: String = "errorCorrection"
   public const val ETI: String = "ETI"
   public const val ETP: String = "ETP"
   public const val ETP2: String = "ETP2"
   public const val ETP3: String = "ETP3"
   public const val ETP4: String = "ETP4"
   public const val ETP5: String = "ETP5"
   public const val ETPVIDEOANDAUDIO: String = "etpVideoAndAudio"
   public const val EXAM_LISTENING: String = "examListening"
   public const val EXAM_WORDS: String = "examWords"
   public const val GOLD_SYSTEM: String = "goldSystem"
   public const val GRAB_GOLD: String = "grabGold"
   public const val GRAMMAR: String = "grammar"
   public const val GROWTH_SPACE: String = "growthSpace"
   public const val GoogleTTS: String = "googleTTS"
   public const val HABIT_CLOCK: String = "habitClock"
   public const val IDUB: String = "IDUB"
   public const val INFOSETVOICE: String = "perfectInfoVoice"
   public const val INITIATION: String = "initiation"
   public const val INITIATION4: String = "initiation4"
   public const val INITIATIONVIDEOANDAUDIO: String = "initiationVideoAndAudio"
   public const val INITIATION_PASSBOOK: String = "initiationPassbook"
   public const val INTENSIVE_BOOK: String = "intensiveBook"
   public const val INTENSIVE_BOOK_MP3: String = "intensiveBookGuideMp3"
   public const val I_HEAR: String = "ihear"
   public const val KNOWLEDGE: String = "knowledge"
   public const val KNOWLEDGE_EXERCISE: String = "knowledgeExercise"
   public const val KNOWLEDGE_LISTEN_TRAIN: String = "knowledgeListen"
   public const val KNOWLEDGE_WORDS_TRAIN: String = "knowledgeListen"
   public const val LANGUAGESET: String = "languageSet"
   public const val LEARNING_SCHEDULES: String = "learningSchedules"
   public const val MAILBOX: String = "mailbox"
   public const val MATCH_READ: String = "matchRead"
   public const val MED_MODEL: String = "medModel"
   public const val MYDAILY: String = "dailyThink"
   public const val NOVICE_GUIDE: String = "noviceGuide"
   public const val ORAL: String = "oral"
   public const val OTHER_APPLICATION: String = "otherApplication"
   public const val PICTURESTREASUREAUDIO: String = "picturesTreasureAudio"
   public const val PLANNER: String = "planner"
   public const val QUESTION_GUIDE: String = "questionGuide"
   public const val READ_ACTIVITY: String = "readActivity"
   public const val READ_SILENTLY: String = "silenceRead"
   public const val REPAIR: String = "repair"
   public const val SELECT_ENG_LANGUAGE: String = "isSelectEngLanguage"
   public const val SELECT_HK_LANGUAGE: String = "isSelectHKLanguage"
   public const val SELECT_JP_LANGUAGE: String = "isSelectJPLanguage"
   public const val SELECT_TH_LANGUAGE: String = "isSelectTHLanguage"
   public const val SELECT_TW_LANGUAGE: String = "isSelectTWLanguage"
   public const val SKILL: String = "skill"
   public const val STUDENT_COMPOSITION: String = "studentComposition"
   public const val STUDENT_TASK: String = "studentTask"
   public const val STUDY_METHOD: String = "studyMethod"
   public const val STUDY_REPORT: String = "studyReport"
   public const val TEACHER_COMMENT: String = "teacherComment"
   public const val TEACHER_PLATFORM: String = "teacherPlatform"
   public const val TEACHING_MATERIAL: String = "teachingMaterial"
   public const val TIMEZONE: String = "timeZone"
   public const val TIME_ZONE_ID: String = "timeZoneId"
   public const val VIDEO: String = "video"
   public const val WEEKEND_CINEMA: String = "weekendCinema"
   public const val WORD_CLICK_TRANSLATION: String = "wordClickTranslation"
   public const val deepReadSpeed: String = "deepReadSpeed"
   public const val etpSchoolLevel: String = "etpSchoolLevel"
   public const val growParadise: String = "growParadise"
   public const val iComposition: String = "iComposition"
   public const val iEnSprint: String = "iEnSprint"
   public const val iEnSprint4Level: String = "iEnSprint4Level"
   public const val iEnSprint6Level: String = "iEnSprint6Level"
   public const val iEnSprintIELTSl: String = "iEnSprintIELTS"
   public const val iEnSprintMBA: String = "iEnSprintMBA"
   public const val iEnSprintPostgraduate: String = "iEnSprintPostgraduate"
   public const val iEnSprintSchool: String = "iEnSprintSchool"
   public const val iEnSprintTOEFL: String = "iEnSprintTOEFL"
   public const val iEtpListin: String = "etplistening"
   public const val initiationSchoolLevel: String = "initiationSchoolLevel"
   public const val listenerParsing: String = "listenerParsing"
   public const val mathEntrance: String = "mathEntrance"
   public const val rechargeEntry: String = "rechargeEntry"
   public const val showRegisterPhone: String = "showRegisterPhone"
   public const val speededUp: String = "speededUp"
   public const val swapOneSwap: String = "swapOneSwap"
   public const val useNettyOptimize: String = "useNettyOptimize"


   @JvmStatic
   public fun getStatus(key: String?): Boolean {
      return TPS.INSTANCE.get(var0, java.lang.Boolean.TRUE);
   }

   @JvmStatic
   public fun removeStatus() {
      var var0: TPS = TPS.INSTANCE;
      TPS.INSTANCE.remove("errorCorrection");
      var0.remove("repair");
      var0.remove("skill");
      var0.remove("video");
      var0.remove("readActivity");
      var0.remove("mailbox");
      var0.remove("dailyThink");
      var0.remove("studentTask");
      var0.remove("habitClock");
      var0.remove("call");
      var0.remove("otherApplication");
      var0.remove("ihear");
      var0.remove("noviceGuide");
      var0.remove("studyMethod");
      var0.remove("questionGuide");
      var0.remove("oral");
      var0.remove("knowledge");
      var0.remove("answerPaper");
      var0.remove("matchRead");
      var0.remove("teachingMaterial");
      var0.remove("grammar");
      var0.remove("activityMsg");
      var0.remove("knowledgeExercise");
      var0.remove("languageSet");
      var0.remove("etpVideoAndAudio");
      var0.remove("initiationVideoAndAudio");
      var0.remove("timeZone");
      var0.remove("perfectInfoVoice");
      var0.remove("accountRenewal");
      var0.remove("dailyStory");
      var0.remove("bookOptional");
      var0.remove("teacherComment");
      var0.remove("studentComposition");
      var0.remove("silenceRead");
      var0.remove("intensiveBook");
      var0.remove("growthSpace");
      var0.remove("elVideoDetail");
      var0.remove("picturesTreasureAudio");
      var0.remove("wordClickTranslation");
      var0.remove("isSelectEngLanguage");
      var0.remove("isSelectTHLanguage");
      var0.remove("isSelectTWLanguage");
      var0.remove("isSelectHKLanguage");
      var0.remove("isSelectJPLanguage");
      var0.remove("intensiveBookGuideMp3");
      var0.remove("closeTranslation");
      var0.remove("closeCheckMp3");
      var0.remove("closeGuideVideo");
      var0.remove("medModel");
      var0.remove("englishFlashCard");
      var0.remove("examWords");
      var0.remove("examListening");
      var0.remove("ETI");
      var0.remove("ETP2");
      var0.remove("ETP3");
      var0.remove("ETP4");
      var0.remove("ETP5");
      var0.remove("grabGold");
      var0.remove("studyReport");
      var0.remove("goldSystem");
      var0.remove("continuousDays");
      var0.remove("weekendCinema");
      var0.remove("ETP");
      var0.remove("initiation");
      var0.remove("iComposition");
      var0.remove("etpSchoolLevel");
      var0.remove("initiationSchoolLevel");
      var0.remove("iEnSprint");
      var0.remove("initiation4");
      var0.remove("activityCenter");
      var0.remove("iEnSprint4Level");
      var0.remove("iEnSprint6Level");
      var0.remove("iEnSprintPostgraduate");
      var0.remove("growParadise");
      var0.remove("mathEntrance");
      var0.remove("iEnSprintMBA");
      var0.remove("listenerParsing");
      var0.remove("swapOneSwap");
      var0.remove("iEnSprintSchool");
      var0.remove("planner");
      var0.remove("learningSchedules");
      var0.remove("initiationPassbook");
      var0.remove("bookPassbook");
      var0.remove("Books");
      var0.remove("contactWithUs");
      var0.remove("iEnSprintTOEFL");
      var0.remove("iEnSprintIELTS");
      var0.remove("useNettyOptimize");
      var0.remove("teacherPlatform");
      var0.remove("rechargeEntry");
      var0.remove("IDUB");
      var0.remove("deepReadSpeed");
      var0.remove("detection");
      var0.remove("etplistening");
      var0.remove("googleTTS");
      var0.remove("speededUp");
      var0.remove("showRegisterPhone");
   }
}
