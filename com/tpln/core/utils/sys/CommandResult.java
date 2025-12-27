package com.tpln.core.utils.sys

class CommandResult(result: Int, successMsg: String?, errorMsg: String?) {
   public final val errorMsg: String?
   public final val result: Int
   public final val successMsg: String?

   fun CommandResult() {
      this(0, null, null, 7, null);
   }

   init {
      this.result = var1;
      this.successMsg = var2;
      this.errorMsg = var3;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("\n                 result: ");
      var1.append(this.result);
      var1.append("\n                 successMsg: ");
      var1.append(this.successMsg);
      var1.append("\n                 errorMsg: ");
      var1.append(this.errorMsg);
      var1.append("\n                 ");
      return StringsKt.f(var1.toString());
   }
}
