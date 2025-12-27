package com.tpln.deepread.utilsremote

object BaseObserver private constructor() {
   @JvmStatic
   public BaseObserver INSTANCE = new BaseObserver();

   public const val ACTION_CHOOSE_CHANGE: Int = 104
   public const val ACTION_DR_FAVORITE: Int = 8003
   public const val ACTION_DR_IMAGEREVIEW: Int = 8004
   public const val ACTION_EVA_GET_RESULT: Int = 8001
   public const val ACTION_EVA_STOP_UI: Int = 8002
   public const val ACTION_EVA_UPLOAD_RESULT: Int = 8000
   public const val ACTION_REFRESH_MESSAGE: Int = 100
   public const val ACTION_REFRESH_MESSAGE_DATA: Int = 101
   public const val ACTION_XS_END: Int = 103
   public const val ACTION_XS_START: Int = 102
   public const val PAGE_UNIQUE_SIMULATE: String = "simulate_exam"
   public const val PAGE_UNIQUE_TRAINING: String = "training_exam"
   public const val SYN_ACTION_ANSWER_FAIL: Int = 7005
   public const val SYN_ACTION_ANSWER_RIGHT: Int = 7004
   public const val SYN_ACTION_AUDIO: Int = 3200
   public const val SYN_ACTION_COUNT_TIMER: Int = 3100
   public const val SYN_ACTION_COUNT_TIMER_FINISH: Int = 3110
   public const val SYN_ACTION_DONLOAD_COMMON: Int = 4100
   public const val SYN_ACTION_DONLOAD_MP3: Int = 4110
   public const val SYN_ACTION_DONLOAD_PROGRESS: Int = 4000
   public const val SYN_ACTION_DONLOAD_WAIT: Int = 4010
   public const val SYN_ACTION_FAVORITE: Int = 7003
   public const val SYN_ACTION_GAME_RETRY: Int = 7006
   public const val SYN_ACTION_LOAD_WEB: Int = 4300
   public const val SYN_ACTION_MED_SELECT: Int = 7007
   public const val SYN_ACTION_MP3_PLAY_END: Int = 4111
   public const val SYN_ACTION_NET_CONNECTION: Int = 6000
   public const val SYN_ACTION_NET_FLOW: Int = 6111
   public const val SYN_ACTION_NET_WIFI: Int = 6110
   public const val SYN_ACTION_PERSONAL_DETAIL: Int = 7001
   public const val SYN_ACTION_PERSONAL_DETAIL_DATE: Int = 7002
   public const val SYN_ACTION_RECORD_FINISH: Int = 3202
   public const val SYN_ACTION_RECORD_ING: Int = 3201
   public const val SYN_ACTION_REFRESH_EXAM: Int = 5020
   public const val SYN_ACTION_REFRESH_PAPER: Int = 5000
   public const val SYN_ACTION_REFRESH_PAPER_DELETE: Int = 5010
   public const val SYN_ACTION_UNZIP: Int = 4200
   public const val SYN_ACTION_UPLOAD_ERROR: Int = 4121
   public const val SYN_ACTION_UPLOAD_SUCCESS: Int = 4120
   public const val SYN_ACTION_VOLUM: Int = 3000
   public const val SYN_ACTION_VOLUME_SPEED: Int = 3002
   public const val SYN_ACTION_VOLUM_CHANGE: Int = 3001
   public const val SYN_MAIN_MESSAGE: Int = 100
   public const val SYN_TYPE_DOWNLOAD: Int = 202
   public const val SYN_TYPE_DYNAMIC_TAB: Int = 204
   public const val SYN_TYPE_EVA_DETAIL: Int = 500
   public const val SYN_TYPE_EVA_DETAIL_CHOOSE: Int = 501
   public const val SYN_TYPE_EVA_RESULT_DETAIL: Int = 502
   public const val SYN_TYPE_EXAM: Int = 203
   public const val SYN_TYPE_EXAM_DETAIL: Int = 201
   public const val SYN_TYPE_ITS_SIMULATE: Int = 205
   public const val SYN_TYPE_MED_DETAIL: Int = 400
   public const val SYN_TYPE_PIC_GAME: Int = 300
   public const val SYN_TYPE_SECURITY_PWD: Int = 510
   public const val SYN_TYPE_VOLUM: Int = 200

}
