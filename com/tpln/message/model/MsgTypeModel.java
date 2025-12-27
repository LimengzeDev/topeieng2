package com.tpln.message.model

import java.io.Serializable

data class MsgTypeModel(systemMessage: Int, goldMessage: Int, activityMessage: Int) : Serializable {
   public final var activityMessage: Int
      internal set
   public final var goldMessage: Int
      internal set
   public final var systemMessage: Int
      internal set

   fun MsgTypeModel() {
      this(0, 0, 0, 7, null);
   }

   init {
      this.systemMessage = var1;
      this.goldMessage = var2;
      this.activityMessage = var3;
   }

   public operator fun component1(): Int {
      return this.systemMessage;
   }

   public operator fun component2(): Int {
      return this.goldMessage;
   }

   public operator fun component3(): Int {
      return this.activityMessage;
   }

   public fun copy(systemMessage: Int, goldMessage: Int, activityMessage: Int): MsgTypeModel {
      return new MsgTypeModel(var1, var2, var3);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is MsgTypeModel) {
         return false;
      } else {
         var1 = var1;
         if (this.systemMessage != var1.systemMessage) {
            return false;
         } else if (this.goldMessage != var1.goldMessage) {
            return false;
         } else {
            return this.activityMessage == var1.activityMessage;
         }
      }
   }

   public override fun hashCode(): Int {
      return (this.systemMessage * 31 + this.goldMessage) * 31 + this.activityMessage;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("MsgTypeModel(systemMessage=");
      var1.append(this.systemMessage);
      var1.append(", goldMessage=");
      var1.append(this.goldMessage);
      var1.append(", activityMessage=");
      var1.append(this.activityMessage);
      var1.append(')');
      return var1.toString();
   }
}
