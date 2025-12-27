package com.tpln.core.utils.tts;

import java.util.Locale;

public interface ITextToSpeech {
   String readText(String var1, Locale var2);

   String readText(String var1, Locale var2, UtteranceProgressListener var3);

   void stop();
}
