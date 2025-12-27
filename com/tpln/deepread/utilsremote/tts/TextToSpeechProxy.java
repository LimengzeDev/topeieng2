package com.tpln.deepread.utilsremote.tts

import android.content.Context
import android.speech.tts.UtteranceProgressListener
import java.util.Locale

class TextToSpeechProxy : ITextToSpeech {
   private final var iTextToSpeech: ITextToSpeech?


   public fun init(context: Context?): TextToSpeechProxy {
      return null;
   }

   public fun init(iTextToSpeechi: ITextToSpeech?): TextToSpeechProxy {
      return null;
   }

   public override fun readText(text: String?, loc: Locale?): String? {
      return null;
   }

   public override fun readText(text: String?, loc: Locale?, utteranceProgressListener: UtteranceProgressListener?): String? {
      return null;
   }

   public override fun stop() {
   }
}
