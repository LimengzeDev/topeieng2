package com.tpln.deepread.bean

import java.io.Serializable

data class ProgressDataModel(mGarbage: Boolean, mKeys: List<Int>, mSize: Int, mValues: List<MValuesModel>?) : Serializable {
   public final val mGarbage: Boolean
   public final val mKeys: List<Int>
   public final val mSize: Int
   public final val mValues: List<MValuesModel>?


   public operator fun component1(): Boolean {
      return false;
   }

   public operator fun component2(): List<Int> {
      return null;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): List<MValuesModel>? {
      return null;
   }

   public fun copy(mGarbage: Boolean, mKeys: List<Int>, mSize: Int, mValues: List<MValuesModel>?): ProgressDataModel {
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
