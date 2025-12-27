package com.tpln.core.utils.tts

import android.content.Context
import java.util.Locale

class TextToSpeechProxy : ITextToSpeech {
   private final var mITextToSpeech: ITextToSpeech?


   public fun init(context: Context?): TextToSpeechProxy {
      return null;
   }

   public fun init(iTextToSpeech: ITextToSpeech?): TextToSpeechProxy {
      return null;
   }

   public override fun readText(text: String, loc: Locale): String {
      return null;
   }

   public override fun readText(text: String, loc: Locale, utteranceProgressListener: UtteranceProgressListener): String {
      return null;
   }

   public override fun stop() {
   }
}
