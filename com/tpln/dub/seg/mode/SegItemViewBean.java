package com.tpln.dub.seg.mode

import java.io.Serializable

class SegItemViewBean(segSentenceBean: SegSentenceBean) : Serializable {
   public final val content: String
      public final get() {
         return null;
      }

   public final var curProgress: Int
      internal set
   public final val duration: String
      public final get() {
         return null;
      }

   public final val effectiveTime: Int
      public final get() {
         return 0;
      }

   public final val evaContent: String
      public final get() {
         return null;
      }

   public final val goalSentenceTime: Int
      public final get() {
         return 0;
      }

   public final val isPlayFinished: Boolean
      public final get() {
         return false;
      }

   public final val isTarget: Boolean
      public final get() {
         return false;
      }

   public final val playBean: com.tpln.dub.seg.mode.SegItemViewBean.PlayBean
      public final get() {
         return null;
      }

   public final var playTimes: Int
      internal set
   private final val segSentenceBean: SegSentenceBean
   public final var segStartPts: Long?
      internal set
   public final val sentenceIndex: Int?
      public final get() {
         return null;
      }

   public final val targetNo: Int
      public final get() {
         return 0;
      }

   public final var wordPhrase: String?
      internal set


   public fun getSpanContent(): CharSequence {
      return null;
   }

   public fun updatePlayTimes() {
   }

   data class PlayBean(playStart: Int, playEnd: Int, progress: Int, isTarget: Boolean) {
      public final val isTarget: Boolean
      public final val loopTime: Int
         public final get() {
            return 0;
         }

      public final val playEnd: Int
      public final val playStart: Int
      public final val playTime: Int
         public final get() {
            return 0;
         }

      public final val progress: Int
      public final val seekPos: Int
         public final get() {
            return 0;
         }



      public operator fun component1(): Int {
         return 0;
      }

      public operator fun component2(): Int {
         return 0;
      }

      public operator fun component3(): Int {
         return 0;
      }

      public operator fun component4(): Boolean {
         return false;
      }

      public fun copy(playStart: Int, playEnd: Int, progress: Int, isTarget: Boolean): com.tpln.dub.seg.mode.SegItemViewBean.PlayBean {
         return null;
      }

      public override operator fun equals(other: Any?): Boolean {
         return false;
      }

      public override fun hashCode(): Int {
         return 0;
      }

      public override fun toString(): String {
         return null;
      }
   }
}
