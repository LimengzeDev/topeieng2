package com.tpln.module.errorsub.bean

import java.io.Serializable

data class Record(createTime: String,
      questionTemplet: String,
      questionType: Int,
      remarks: Any,
      secondQuestion: List<Any>,
      secondQuestionExample: List<Any>,
      secondType: Int,
      sequence: Int,
      studentFeedbackFirstQuestionId: String,
      content: String
   ) :
   Serializable {
   public final val content: String
   public final val createTime: String
   public final val questionTemplet: String
   public final val questionType: Int
   public final val remarks: Any
   public final val secondQuestion: List<Any>
   public final val secondQuestionExample: List<Any>
   public final val secondType: Int
   public final val sequence: Int
   public final val studentFeedbackFirstQuestionId: String


   public operator fun component1(): String {
      return null;
   }

   public operator fun component10(): String {
      return null;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Any {
      return null;
   }

   public operator fun component5(): List<Any> {
      return null;
   }

   public operator fun component6(): List<Any> {
      return null;
   }

   public operator fun component7(): Int {
      return 0;
   }

   public operator fun component8(): Int {
      return 0;
   }

   public operator fun component9(): String {
      return null;
   }

   public fun copy(
      createTime: String,
      questionTemplet: String,
      questionType: Int,
      remarks: Any,
      secondQuestion: List<Any>,
      secondQuestionExample: List<Any>,
      secondType: Int,
      sequence: Int,
      studentFeedbackFirstQuestionId: String,
      content: String
   ): Record {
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
