package com.tpln.speech

enum class TPSpeechEngineType {
   @JvmStatic
   ERROR,
   @JvmStatic
   FIRST_VOICE_FLOW_TIMEOUT,
   @JvmStatic
   NEXT_VOICE_FLOW_TIMEOUT,
   @JvmStatic
   RESULT,
   @JvmStatic
   START_RECORD,
   @JvmStatic
   STOP_RECORD,
   @JvmStatic
   UPLOAD_MP3,
   @JvmStatic
   VOLUME;
   @JvmStatic
   private TPSpeechEngineType[] $VALUES = $values();

}
