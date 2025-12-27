package com.tpln.deepread.utils

import android.content.Context
import android.content.res.AssetFileDescriptor
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.bean.StateAnswer
import java.util.ArrayList

object DeepReadUtils private constructor() {
   @JvmStatic
   public DeepReadUtils INSTANCE = new DeepReadUtils();

   public final var deepReadMidAnswerTime: Int
      public final get() {
         return 0;
      }

      internal set
   public final var deepReadQuizAnswerTime: Int
      public final get() {
         return 0;
      }

      internal set
   private final var mediaPlayerUtil: MediaPlayerUtil?


   private fun startMediaPlayer(assetFileDescriptor: AssetFileDescriptor?) {
   }

   public fun covertFerruleStateAnswer(model: DeepReadData, listInputAns: ArrayList<String>): StateAnswer {
      return null;
   }

   public fun covertSelection(position: Int): String {
      return null;
   }

   public fun covertStateAnswer(model: DeepReadData, inputAns: String): StateAnswer {
      return null;
   }

   public fun covertStateAnswer(model: DeepReadData, listInputAns: ArrayList<String>): StateAnswer {
      return null;
   }

   public fun getOptionsNum(abc: String): Int {
      return 0;
   }

   public fun getTxStatusDesc(context: Context, isRight: Boolean): Int {
      return 0;
   }

   public fun getTxStatusDescForSea(context: Context, isRight: Boolean): String {
      return null;
   }
}
