package com.tpln.core.utils.tts;

public interface UtteranceProgressListener {
   void onDone(String var1);

   void onError(String var1);

   void onStart(String var1);
}
