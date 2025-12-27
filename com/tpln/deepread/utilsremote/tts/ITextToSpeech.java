package com.tpln.deepread.utilsremote.tts

import android.speech.tts.UtteranceProgressListener
import java.util.Locale

interface ITextToSpeech {
   public abstract fun readText(text: String?, loc: Locale?): String? {
   }

   public abstract fun readText(text: String?, loc: Locale?, utteranceProgressListener: UtteranceProgressListener?): String? {
   }

   public abstract fun stop() {
   }
}
