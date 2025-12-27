package com.tpln.deepread.utilsremote

import com.tpln.core.base.constants.ConstantsKt

object AppConstant private constructor() {
   @JvmStatic
   public AppConstant INSTANCE;

   public const val ACTION_MAIN_LOGOUT: String = "action.main_logout"
   public const val ACTION_SILENT_INSTALL_EYE: String = "com.tpln.protection.INSTALL"
   public const val ACTION_SILENT_UNINSTALL_EYE: String = "com.tpln.protection"
   public const val APP_HTTP_TYPE_HTTP: Int = 1
   public const val APP_HTTP_TYPE_HTTPS: Int = 2
   public const val APP_HTTP_TYPE_OTHER: Int = 3
   public const val CHANNAL_TPPDDZ: String = "tppddz000000"
   public const val CLOSE_COLLECTION_RESULT_PAGE: String = "close_collection_result_page"
   public const val CONTACT_US_KEFU_PHONE: String = "(010)-86391726"
   public const val Clock_Msg: String = "Plock_Msg"
   public final var ControlPopup: Int = 0
      internal set
   public const val Control_Cancel: String = "controlcancel"
   public const val Fd_Finish_flag: String = "fdFinishFlag"
   public const val From_Booklist: String = "fromBooklist"
   public const val From_SilentRead: String = "fromSilentRead"
   public const val From_Spokenlist: String = "fromSpokenlist"
   public const val GAME_HTTP_TYPE: Int = 2
   public const val GAME_HTTP_TYPE_HTTP: Int = 0
   public const val GAME_HTTP_TYPE_HTTPS: Int = 1
   public final var GLocalAPKDirPath: String
      internal set
   public final var GLocalDataDirKnowledgePath: String
      internal set
   public final var GLocalDataDirPath: String
      internal set
   public final var GLocalDataDirQIMVideoPath: String
      internal set
   public final var GLocalDataMP3Time: String
      internal set
   public final var GLocalDataMix: String
      internal set
   public final var GLocalGoodMP3path: String
      internal set
   public final var GLocalH5DATAPATH: String
      internal set
   public final var GLocalIHearOf_DownLoadPath: String
      internal set
   public final var GLocalIHearOf_DownLoadPathS: String
      internal set
   public final var GLocalMP3path: String
      internal set
   public final var GLocalReadDataDownLoadPath: String
      internal set
   public final var GLocalReadDataPath: String
      internal set
   public final var GLocalReadDataPathTo: String
      internal set
   public final var GLocalReadMp3DataPath: String
      internal set
   public final var GLocalReadStoryMp3DataPath: String
      internal set
   public final var GLocalSpokenReadDataDownLoadPath: String
      internal set
   public final var GSEP: String = "/"
      internal set
   public const val Get_New_HomeWork: String = "getNewHomeWork"
   public const val Get_New_HomeWork_1: String = "getNewHomeWork1"
   public const val Get_New_HomeWork_Cancel: String = "getNewHomeWorkCancel"
   public const val Get_New_HomeWork_Show: String = "getNewHomeWorkShow"
   public const val Get_Read_centent: String = "Get_Read_centent"
   public final var GlocalETP: String
      internal set
   public final var GlocalIts: String
      internal set
   public final var GlocalQIM: String
      internal set
   public final var GlocalSpokenIpeiyin: String
      internal set
   public final var GlocalXsEngResultPath: String
      internal set
   public final var H5BASE_VERSION: Int = 0
      internal set
   public const val I3_TYPE: Int = 2
   public const val KEFU_PHONE: String = "010-86391726"
   public const val KEY_TYPE_PAGE: String = "type_page"
   public const val KEmptyValue: String = ""
   public final var MUSICCOMMENDMP4: String
      internal set
   public const val Mail_Msg: String = "mailmsg"
   public const val PERMISSION_CODE_INIT: Int = 4010
   public const val Personal_Msg: String = "personalmsg"
   public const val REG_NAME: String = "^[a-zA-Z0-9]+$"
   public const val REG_PASSWORD: String = "^[\\w`~!@#$%^&*()+-_=|{}:;'\",?\\[\\].<>/]{6,16}$"
   public const val REG_PASSWORD1: String = "^[a-zA-Z0-9]{6,16}$"
   public const val REG_PHONENUM: String = "^[0-9]{6,20}$"
   public const val REQUERY_TYPE_STR: String = ""
   public const val Rank_Msg: String = "rankmsg"
   public final var SPOKENCOMPOUNDIDUB: String
      internal set
   public final var SPOKENIDUBPATH: String
      internal set
   public const val TCL_TYPE: Int = 1
   public const val Teac_Msg: String = "teachermsg"
   public const val USERLOCALTESTDATA: Boolean = false
   public const val USE_GENDU3: Boolean = true
   public final val channelName: String
      public final get() {
         return null;
      }

   public final var countryCode: String
      internal set
   public final val gameEnv: Int
      public final get() {
         return 0;
      }

   public final var gateway: String
      internal set
   public final val httpType: Int
      public final get() {
         return 0;
      }

   public final val isTest: Int
      public final get() {
         return 0;
      }

   public final var languageSetType: String
      internal set
   public final var languageType: String
      internal set
   public final val mdmType: Int
      public final get() {
         return 0;
      }

   public const val openChinese: Int = 0
   public const val openPersonalHomepage: Int = 1
   public final var timeZoneId: String
      internal set
   public final var toLanguageSetType: String
      internal set

   @JvmStatic
   fun {
      var var1: AppConstant = new AppConstant();
      INSTANCE = var1;
      var var2: StringBuilder = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/");
      GLocalDataDirPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/book/");
      GLocalReadDataPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/mp3/");
      GLocalReadMp3DataPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/knowledge/");
      GLocalDataDirKnowledgePath = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/QIM/");
      GLocalDataDirQIMVideoPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/story_mp3/");
      GLocalReadStoryMp3DataPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/book");
      GLocalReadDataPathTo = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/h5/");
      GLocalH5DATAPATH = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/bookzip/");
      GLocalReadDataDownLoadPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/download/");
      GLocalIHearOf_DownLoadPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/download/");
      GLocalIHearOf_DownLoadPathS = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/spokenbookzip/");
      GLocalSpokenReadDataDownLoadPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/time_txt/");
      GLocalDataMP3Time = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/i_mix/");
      GLocalDataMix = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/studymp3");
      GLocalMP3path = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/goodmp3");
      GLocalGoodMP3path = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/dubmusic/");
      SPOKENIDUBPATH = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/compoundidub/");
      SPOKENCOMPOUNDIDUB = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/compoundmp4/");
      MUSICCOMMENDMP4 = var2.toString();
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/apk/");
      GLocalAPKDirPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(GLocalDataDirPath);
      var2.append("xsResult/");
      GlocalXsEngResultPath = var2.toString();
      var2 = new StringBuilder();
      var2.append(GLocalDataDirPath);
      var2.append("spokenpeiyin/");
      GlocalSpokenIpeiyin = var2.toString();
      var2 = new StringBuilder();
      var2.append(GLocalDataDirPath);
      var2.append("its/");
      GlocalIts = var2.toString();
      var2 = new StringBuilder();
      var2.append(GLocalDataDirPath);
      var2.append("etp/");
      GlocalETP = var2.toString();
      var2 = new StringBuilder();
      var2.append(GLocalDataDirPath);
      var2.append("initiation/");
      GlocalQIM = var2.toString();
      var var0: Byte;
      if (var1.isTest() == 1) {
         var0 = 11;
      } else {
         var0 = 57;
      }

      H5BASE_VERSION = var0;
      timeZoneId = "timeZoneId";
      countryCode = "countryCode";
      gateway = "gateway";
      toLanguageSetType = "toLanguageSetType";
      languageSetType = "languageSetType";
      languageType = "languageType";
   }


   public fun getMetaDataBoolean(key: String?, defaultValue: Boolean): Boolean {
      return false;
   }
}
