package com.tpln.dub.match.bean

import java.io.Serializable

data class VoiceResultModel(avaCode: Int,
      isCalculate: Int,
      activitySort: Int,
      auditionsStandardNum: Int,
      accuracy: Int?,
      fluency: Int?,
      integrity: Int?,
      dubTime: Long?,
      wordNums: Int,
      sentenceNums: Int,
      sentencePercentPass: Int,
      countEbook: Int?
   ) :
   Serializable {
   public final val accuracy: Int?
   public final val activitySort: Int
   public final val auditionsStandardNum: Int
   public final val avaCode: Int
   public final val countEbook: Int?
   public final val dubTime: Long?
   public final val fluency: Int?
   public final val integrity: Int?
   public final val isCalculate: Int
   public final val sentenceNums: Int
   public final val sentencePercentPass: Int
   public final val wordNums: Int


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component10(): Int {
      return 0;
   }

   public operator fun component11(): Int {
      return 0;
   }

   public operator fun component12(): Int? {
      return null;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public operator fun component5(): Int? {
      return null;
   }

   public operator fun component6(): Int? {
      return null;
   }

   public operator fun component7(): Int? {
      return null;
   }

   public operator fun component8(): Long? {
      return null;
   }

   public operator fun component9(): Int {
      return 0;
   }

   public fun copy(
      avaCode: Int,
      isCalculate: Int,
      activitySort: Int,
      auditionsStandardNum: Int,
      accuracy: Int?,
      fluency: Int?,
      integrity: Int?,
      dubTime: Long?,
      wordNums: Int,
      sentenceNums: Int,
      sentencePercentPass: Int,
      countEbook: Int?
   ): VoiceResultModel {
      return null;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public fun getScoreLevelFromAvaCode(): ScoreLevel {
      return null;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public fun isNoHaveDegreeData(): Boolean {
      return false;
   }

   public fun isRepeatVoice(): Boolean {
      return false;
   }

   public override fun toString(): String {
      return null;
   }
}
