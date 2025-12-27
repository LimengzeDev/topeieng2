package com.tpln.deepread.utilsremote.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale

class SystemTextToSeechModel(context: Context?) : ITextToSpeech {
   @JvmStatic
   public SystemTextToSeechModel.Companion Companion = new SystemTextToSeechModel.Companion(null);
   @JvmStatic
   private java.lang.String TAG = "TextToSpeech";

   private final var textToSpeech: TextToSpeech?
   private final var ttsCanPlay: Boolean


   @JvmStatic
   fun `_init_$lambda-0`(var0: SystemTextToSeechModel, var1: Int) {
   }

   public override fun readText(text: String?, loc: Locale?): String {
      return null;
   }

   public override fun readText(text: String?, loc: Locale?, utteranceProgressListener: UtteranceProgressListener?): String {
      return null;
   }

   public fun setLanguage(text: String?, loc: Locale?): Int {
      return 0;
   }

   public override fun stop() {
   }

   public fun stopRead() {
   }

   public fun textToSpeech(text: String?, loc: Locale?, utteranceProgressListener: UtteranceProgressListener?): String {
      return null;
   }

   companion object Companion private constructor() {
      private const val TAG: String

   }
}
