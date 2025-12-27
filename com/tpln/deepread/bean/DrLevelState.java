package com.tpln.deepread.bean

import java.util.ArrayList

data class DrLevelState(level: String, levelList: ArrayList<Level>, levelValue: Int, unLockState: Int, chooseState: Int) {
   public final val chooseState: Int
   public final val level: String
   public final val levelList: ArrayList<Level>
   public final val levelValue: Int
   public final val unLockState: Int


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): ArrayList<Level> {
      return null;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public operator fun component5(): Int {
      return 0;
   }

   public fun copy(level: String, levelList: ArrayList<Level>, levelValue: Int, unLockState: Int, chooseState: Int): DrLevelState {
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
