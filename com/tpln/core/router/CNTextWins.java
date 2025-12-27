package com.tpln.core.router

object CNTextWins private constructor() {
   @JvmStatic
   public CNTextWins INSTANCE = new CNTextWins();


   class Article {
      @JvmStatic
      public java.lang.String ARTICLE_ARTICLE_LIST_PATH = "/articlecn/readingwin_article/article_list";
      @JvmStatic
      public java.lang.String ARTICLE_ARTICLE_TASK_PATH = "/articlecn/readingwin_article/article_task";
      @JvmStatic
      public java.lang.String ARTICLE_ROUTE_JUMP_PROVIDER_PATH = "/articlecn/provider/entry";
      @JvmStatic
      public CNTextWins.Article.Companion Companion = new CNTextWins.Article.Companion(null);
      @JvmStatic
      public java.lang.String MAIN_TASK = "/articlecn/main/task";
      @JvmStatic
      public java.lang.String MY_COLLECT_MARK_DETAIL = "/articlecn/personal/MCollectMarkDetailActivity";
      @JvmStatic
      public java.lang.String READINGWIN_PERSONAL_CENTER_SAVE = "/articlecn/readingwin/personal_center/collect";
      @JvmStatic
      public java.lang.String READINGWIN_PERSONAL_CENTER_SAVE_DESC = "分级阅读屋我的收藏";
      @JvmStatic
      public java.lang.String readingwin_article_detail = "/articlecn/readingwin_article/articleDetail";


      companion object Companion private constructor() {
         public const val ARTICLE_ARTICLE_LIST_PATH: String
         public const val ARTICLE_ARTICLE_TASK_PATH: String
         public const val ARTICLE_ROUTE_JUMP_PROVIDER_PATH: String
         public const val MAIN_TASK: String
         public const val MY_COLLECT_MARK_DETAIL: String
         public const val READINGWIN_PERSONAL_CENTER_SAVE: String
         public const val READINGWIN_PERSONAL_CENTER_SAVE_DESC: String
         public const val readingwin_article_detail: String

      }
   }

   class CNSprint {
      @JvmStatic
      public java.lang.String CNSPRINT_HOME_ACTIVITY_PATH = "/cnsprint/HomeActivity";
      @JvmStatic
      public java.lang.String CNSPRINT_HOME_ACTIVITY_PATH_NAME = "首页";
      @JvmStatic
      public java.lang.String CNSPRINT_REAL_QUESTION_PATH = "/cnsprint/real_question_task";
      @JvmStatic
      public CNTextWins.CNSprint.Companion Companion = new CNTextWins.CNSprint.Companion(null);
      @JvmStatic
      public java.lang.String DO_PRACTICE_ACTIVITY_PATH = "/cnsprint/CnsprintDoPracticeActivity";
      @JvmStatic
      public java.lang.String DO_PRACTICE_ACTIVITY_PATH_NAME = "关卡主页面";
      @JvmStatic
      public java.lang.String PERSONAL_CENTER_PATH = "/cnsprint/PersonalCenter";
      @JvmStatic
      public java.lang.String TRANSLATION_ACTIVITY_PATH = "/cnsprint/TranslationActivity";
      @JvmStatic
      public java.lang.String TRANSLATION_ACTIVITY_PATH_NAME = "古文译文";
      @JvmStatic
      public java.lang.String personal_center_name = "个人中心页面";


      companion object Companion private constructor() {
         public const val CNSPRINT_HOME_ACTIVITY_PATH: String
         public const val CNSPRINT_HOME_ACTIVITY_PATH_NAME: String
         public const val CNSPRINT_REAL_QUESTION_PATH: String
         public const val DO_PRACTICE_ACTIVITY_PATH: String
         public const val DO_PRACTICE_ACTIVITY_PATH_NAME: String
         public const val PERSONAL_CENTER_PATH: String
         public const val TRANSLATION_ACTIVITY_PATH: String
         public const val TRANSLATION_ACTIVITY_PATH_NAME: String
         public const val personal_center_name: String

      }
   }

   class Challenge {
      @JvmStatic
      public java.lang.String CHALLENGE_ENTRY_PROVIDER = "/challengecn/provider/entry";
      @JvmStatic
      public java.lang.String CHALLENGE_FIRST_RESULT = "/challengecn/challenge/firstResult";
      @JvmStatic
      public java.lang.String CHALLENGE_FRIEND = "/challengecn/challenge/friend";
      @JvmStatic
      public java.lang.String CHALLENGE_PK_RESULT = "/challengecn/challenge/pk/result";
      @JvmStatic
      public java.lang.String CHALLENGE_RANDOM = "/challengecn/challenge/random";
      @JvmStatic
      public java.lang.String CHALLENGE_RESULT = "/challengecn/challenge/tz/result";
      @JvmStatic
      public CNTextWins.Challenge.Companion Companion = new CNTextWins.Challenge.Companion(null);


      companion object Companion private constructor() {
         public const val CHALLENGE_ENTRY_PROVIDER: String
         public const val CHALLENGE_FIRST_RESULT: String
         public const val CHALLENGE_FRIEND: String
         public const val CHALLENGE_PK_RESULT: String
         public const val CHALLENGE_RANDOM: String
         public const val CHALLENGE_RESULT: String

      }
   }

   class ChallengeGK {
      @JvmStatic
      public java.lang.String COLLEGE_ANALYSIS = "/chellage_gk/question_analysis";
      @JvmStatic
      public java.lang.String COLLEGE_ESSAY_SCORE = "/chellage_gk/essay_score";
      @JvmStatic
      public java.lang.String COLLEGE_MOCKHOME = "/chellage_gk/mockSimHome";
      @JvmStatic
      public java.lang.String COLLEGE_MOCK_DISTINGUISH = "/chellage_gk/question_distinguish";
      @JvmStatic
      public java.lang.String COLLEGE_MOCK_LIST = "/chellage_gk/chellage_mocklist";
      @JvmStatic
      public java.lang.String COLLEGE_MOCK_SCORE = "/chellage_gk/question_score";
      @JvmStatic
      public java.lang.String COLLEGE_MOCK_TASK = "/chellage_gk/question_task";
      @JvmStatic
      public java.lang.String COLLEGE_PRACTICERECORD = "/chellage_gk/practice_record";
      @JvmStatic
      public java.lang.String COLLEGE_QUESTION_RESULT = "/chellage_gk/question_result";
      @JvmStatic
      public java.lang.String COLLEGE_SPECIAL_DISTINGUISH = "/chellage_gk/special_distinguish";
      @JvmStatic
      public java.lang.String COLLEGE_SPECIAL_EXTRACT_SENTENCE = "/chellage_gk/special_extract_sentence";
      @JvmStatic
      public java.lang.String COLLEGE_SPECIAL_NEXT_TASK = "/chellage_gk/special_next_task";
      @JvmStatic
      public java.lang.String COLLEGE_SPECIAL_SCORE = "/chellage_gk/special_score";
      @JvmStatic
      public java.lang.String COLLEGE_SPECIAL_TASK = "/chellage_gk/special_task";
      @JvmStatic
      public java.lang.String COLLEGE_TRANSFER_TASK = "/chellage_gk/transfer_task";
      @JvmStatic
      public CNTextWins.ChallengeGK.Companion Companion = new CNTextWins.ChallengeGK.Companion(null);


      companion object Companion private constructor() {
         public const val COLLEGE_ANALYSIS: String
         public const val COLLEGE_ESSAY_SCORE: String
         public const val COLLEGE_MOCKHOME: String
         public const val COLLEGE_MOCK_DISTINGUISH: String
         public const val COLLEGE_MOCK_LIST: String
         public const val COLLEGE_MOCK_SCORE: String
         public const val COLLEGE_MOCK_TASK: String
         public const val COLLEGE_PRACTICERECORD: String
         public const val COLLEGE_QUESTION_RESULT: String
         public const val COLLEGE_SPECIAL_DISTINGUISH: String
         public const val COLLEGE_SPECIAL_EXTRACT_SENTENCE: String
         public const val COLLEGE_SPECIAL_NEXT_TASK: String
         public const val COLLEGE_SPECIAL_SCORE: String
         public const val COLLEGE_SPECIAL_TASK: String
         public const val COLLEGE_TRANSFER_TASK: String

      }
   }

   class ETPListen {
      @JvmStatic
      public CNTextWins.ETPListen.Companion Companion = new CNTextWins.ETPListen.Companion(null);
      @JvmStatic
      public java.lang.String ETP_ADVANCED_RETELLING_PATH = "/ETPListen/advanced_retelling";
      @JvmStatic
      public java.lang.String ETP_LISTEN_PATH = "/ETPListen/main";


      companion object Companion private constructor() {
         public const val ETP_ADVANCED_RETELLING_PATH: String
         public const val ETP_LISTEN_PATH: String

      }
   }

   class Elementary {
      @JvmStatic
      public java.lang.String AUDIO_VISUAL_ACTIVITY = "/tphome/audiovisual_activity";
      @JvmStatic
      public CNTextWins.Elementary.Companion Companion = new CNTextWins.Elementary.Companion(null);
      @JvmStatic
      public java.lang.String ELEMENTARY_HOME_ACTIVITY_PATH = "/elementary/ElementaryHomeActivity";
      @JvmStatic
      public java.lang.String ELEMENTARY_HOME_ACTIVITY_PATH_NAME = "首页";
      @JvmStatic
      public java.lang.String PICTURE_BOOK_AUDIO_PATH = "/picture_book/audio";
      @JvmStatic
      public java.lang.String PICTURE_BOOK_AUDIO_PATH_DESC = "绘本音频播放页";
      @JvmStatic
      public java.lang.String PICTURE_BOOK_PLAYING_PATH = "/picture_book/player";
      @JvmStatic
      public java.lang.String PICTURE_BOOK_PLAYING_PATH_DESC = "绘本视频播放页";
      @JvmStatic
      public java.lang.String READINGWIN_PERSONAL_CENTER_SAVE = "/elementary/readingwin/personal_center/collect";
      @JvmStatic
      public java.lang.String ROUTE_JUMP_PROVIDER_PATH = "/real/question/jumpProvider";
      @JvmStatic
      public java.lang.String ROUTE_LESSON_PRACTICE = "/elementary/ElementaryLessonPracticeActivity";
      @JvmStatic
      public java.lang.String ROUTE_WRITING_PRACTICE = "/elementary/WritingPracticeActivity";
      @JvmStatic
      public java.lang.String TEXTWINS_ACTIVITY_KNOWLEDGE_PATH = "/textwins/activity_knowledge";


      companion object Companion private constructor() {
         public const val AUDIO_VISUAL_ACTIVITY: String
         public const val ELEMENTARY_HOME_ACTIVITY_PATH: String
         public const val ELEMENTARY_HOME_ACTIVITY_PATH_NAME: String
         public const val PICTURE_BOOK_AUDIO_PATH: String
         public const val PICTURE_BOOK_AUDIO_PATH_DESC: String
         public const val PICTURE_BOOK_PLAYING_PATH: String
         public const val PICTURE_BOOK_PLAYING_PATH_DESC: String
         public const val READINGWIN_PERSONAL_CENTER_SAVE: String
         public const val ROUTE_JUMP_PROVIDER_PATH: String
         public const val ROUTE_LESSON_PRACTICE: String
         public const val ROUTE_WRITING_PRACTICE: String
         public const val TEXTWINS_ACTIVITY_KNOWLEDGE_PATH: String

      }
   }

   class GoldComponent {
      @JvmStatic
      public CNTextWins.GoldComponent.Companion Companion = new CNTextWins.GoldComponent.Companion(null);
      @JvmStatic
      public java.lang.String GOLD_DETAIL_PATH = "/goldcomponent/golddetail";
      @JvmStatic
      public java.lang.String GOLD_HELP_PATH = "/goldcomponent/goldhelp";
      @JvmStatic
      public java.lang.String PERSONAL_GOLD_DETAIL_PATH = "/goldcomponent/personalgolddetail";
      @JvmStatic
      public java.lang.String STEAL_DETAIL_PATH = "/goldcomponent/stealdetail";
      @JvmStatic
      public java.lang.String STEAL_GOLD_PATH = "/goldcomponent/stealgold";


      companion object Companion private constructor() {
         public const val GOLD_DETAIL_PATH: String
         public const val GOLD_HELP_PATH: String
         public const val PERSONAL_GOLD_DETAIL_PATH: String
         public const val STEAL_DETAIL_PATH: String
         public const val STEAL_GOLD_PATH: String

      }
   }

   class HomeGK {
      @JvmStatic
      public java.lang.String COLLEGE_EXP_LEARN = "/gkhome/exp_learn";
      @JvmStatic
      public java.lang.String COLLEGE_MAIN = "/gkhome/main";
      @JvmStatic
      public java.lang.String COLLEGE_REAL_TASK_PATH = "/chellage_gk/real_question_task";
      @JvmStatic
      public java.lang.String COLLEGE_RECORD = "/gkhome/main_record";
      @JvmStatic
      public java.lang.String COLLEGE_SPLASH = "/gkhome/splash";
      @JvmStatic
      public java.lang.String CUSTOM_WEB = "/gkhome/customWeb";
      @JvmStatic
      public CNTextWins.HomeGK.Companion Companion = new CNTextWins.HomeGK.Companion(null);
      @JvmStatic
      public java.lang.String SETTING_UPDATE_PASSWORD_ACTIVITY = "/gkhome/updatePassword";


      companion object Companion private constructor() {
         public const val COLLEGE_EXP_LEARN: String
         public const val COLLEGE_MAIN: String
         public const val COLLEGE_REAL_TASK_PATH: String
         public const val COLLEGE_RECORD: String
         public const val COLLEGE_SPLASH: String
         public const val CUSTOM_WEB: String
         public const val SETTING_UPDATE_PASSWORD_ACTIVITY: String

      }
   }

   class InquiryLearn {
      @JvmStatic
      public CNTextWins.InquiryLearn.Companion Companion = new CNTextWins.InquiryLearn.Companion(null);
      @JvmStatic
      public java.lang.String INQUIRY_INFORMATION_DETAIL = "/inquirylearn/InformationDetailActivity";
      @JvmStatic
      public java.lang.String INQUIRY_INQUIRY_CENTER = "/inquirylearn/InquiryCenterActivity";
      @JvmStatic
      public java.lang.String INQUIRY_QUESTION_DETAIL = "/inquirylearn/InquiryQuestionDetailActivity";


      companion object Companion private constructor() {
         public const val INQUIRY_INFORMATION_DETAIL: String
         public const val INQUIRY_INQUIRY_CENTER: String
         public const val INQUIRY_QUESTION_DETAIL: String

      }
   }

   class LetterBoxComponent {
      @JvmStatic
      public CNTextWins.LetterBoxComponent.Companion Companion = new CNTextWins.LetterBoxComponent.Companion(null);
      @JvmStatic
      public java.lang.String LETTER_BOX = "/letterbox/mail/main";
      @JvmStatic
      public java.lang.String LETTER_BOX_DESC = "信箱";
      @JvmStatic
      public java.lang.String LETTER_BOX_DETAIL = "/letterbox/mail_detail";
      @JvmStatic
      public java.lang.String LETTER_BOX_DETAIL_DESC = "信的内容，日有所思内容详情";
      @JvmStatic
      public java.lang.String LETTER_BOX_IMAGE_PREVIEW = "/letterbox/mail/image_preview";
      @JvmStatic
      public java.lang.String LETTER_BOX_IMAGE_PREVIEW_DESC = "图片预览";
      @JvmStatic
      public java.lang.String LETTER_BOX_LIST = "/letterbox/mail_list";
      @JvmStatic
      public java.lang.String LETTER_BOX_LIST_DESC = " 信列表，日有所思列表";
      @JvmStatic
      public java.lang.String LETTER_BOX_WRITE = "/letterbox/mail_write";
      @JvmStatic
      public java.lang.String LETTER_BOX_WRITE_DESC = "写信,写日有所思，编辑日有所思";


      companion object Companion private constructor() {
         public const val LETTER_BOX: String
         public const val LETTER_BOX_DESC: String
         public const val LETTER_BOX_DETAIL: String
         public const val LETTER_BOX_DETAIL_DESC: String
         public const val LETTER_BOX_IMAGE_PREVIEW: String
         public const val LETTER_BOX_IMAGE_PREVIEW_DESC: String
         public const val LETTER_BOX_LIST: String
         public const val LETTER_BOX_LIST_DESC: String
         public const val LETTER_BOX_WRITE: String
         public const val LETTER_BOX_WRITE_DESC: String

      }
   }

   class Lexicon {
      @JvmStatic
      public CNTextWins.Lexicon.Companion Companion = new CNTextWins.Lexicon.Companion(null);
      @JvmStatic
      public java.lang.String LEXICON_MAIN_PATH = "/lexicon/main";


      companion object Companion private constructor() {
         public const val LEXICON_MAIN_PATH: String

      }
   }

   class ProviderPath {
      @JvmStatic
      public CNTextWins.ProviderPath.Companion Companion = new CNTextWins.ProviderPath.Companion(null);
      @JvmStatic
      public java.lang.String SECURITY_PROVIDER = "/security/provider_pwd_box";


      companion object Companion private constructor() {
         public const val SECURITY_PROVIDER: String

      }
   }

   class StoryComponent {
      @JvmStatic
      public CNTextWins.StoryComponent.Companion Companion = new CNTextWins.StoryComponent.Companion(null);
      @JvmStatic
      public java.lang.String STORY_ALL_LIST_PATH = "/daily_stories/story_all_list";
      @JvmStatic
      public java.lang.String STORY_FAVORITE_LIST_PATH = "/daily_stories/story_favorite_list";
      @JvmStatic
      public java.lang.String STORY_LISTEN_WEBVIEW_PATH = "/daily_stories/listen_story_webview";


      companion object Companion private constructor() {
         public const val STORY_ALL_LIST_PATH: String
         public const val STORY_FAVORITE_LIST_PATH: String
         public const val STORY_LISTEN_WEBVIEW_PATH: String

      }
   }

   class TextWins {
      @JvmStatic
      public CNTextWins.TextWins.Companion Companion = new CNTextWins.TextWins.Companion(null);
      @JvmStatic
      public java.lang.String HomeName = "课文赢首页";
      @JvmStatic
      public java.lang.String HomePath = "/textwins/HomeActivity";
      @JvmStatic
      public java.lang.String MSG_LIST_EXPLORATORY = "/textwins/MsgListExploratoryActivity";
      @JvmStatic
      public java.lang.String ROUTE_ABOUT_US = "/textwins/aboutus";
      @JvmStatic
      public java.lang.String ROUTE_AGREEMENT = "/textwins/agreement";
      @JvmStatic
      public java.lang.String ROUTE_CONTRACT_US = "/textwins/contractus";
      @JvmStatic
      public java.lang.String ROUTE_KNOWLEDGE_PATH = "/textwins/activity_knowledge";
      @JvmStatic
      public java.lang.String ROUTE_PRACTICE_RECORD_TIMES_PATH = "/textwins/activity_practice_record_times";
      @JvmStatic
      public java.lang.String ROUTE_PRESEE = "/textwins/presee";
      @JvmStatic
      public java.lang.String ROUTE_START = "/textwins/start";
      @JvmStatic
      public java.lang.String ROUTE_USER_AGREEMENT = "/textwins/UserAgreementActivity";
      @JvmStatic
      public java.lang.String TEXTWINS_ACTIVITY_PRACTICE_PATH = "/textwins/activity_practice";


      companion object Companion private constructor() {
         public const val HomeName: String
         public const val HomePath: String
         public const val MSG_LIST_EXPLORATORY: String
         public const val ROUTE_ABOUT_US: String
         public const val ROUTE_AGREEMENT: String
         public const val ROUTE_CONTRACT_US: String
         public const val ROUTE_KNOWLEDGE_PATH: String
         public const val ROUTE_PRACTICE_RECORD_TIMES_PATH: String
         public const val ROUTE_PRESEE: String
         public const val ROUTE_START: String
         public const val ROUTE_USER_AGREEMENT: String
         public const val TEXTWINS_ACTIVITY_PRACTICE_PATH: String

      }
   }
}
