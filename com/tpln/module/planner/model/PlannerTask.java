package com.tpln.module.planner.model

import kotlin.jvm.internal.Intrinsics

data class PlannerTask(status: TaskStatus,
   chineseWord: String?,
   englishWord: String?,
   author: String?,
   copywritingPrompt: String?,
   recommendMode: Int,
   completedAll: Int,
   planModelVoList: List<PlannerItemBean>,
   planStatus: Int,
   isRead: Boolean,
   planId: String?,
   size: Int
) {
   public final val author: String?
   public final val chineseWord: String?
   public final val completedAll: Int
   public final val copywritingPrompt: String?
   public final val englishWord: String?
   public final val isRead: Boolean
   public final val planId: String?
   public final val planModelVoList: List<PlannerItemBean>
   public final val planStatus: Int
   public final val recommendMode: Int
   public final val size: Int
   public final val status: TaskStatus

   init {
      Intrinsics.g(var1, "status");
      Intrinsics.g(var8, "planModelVoList");
      super();
      this.status = var1;
      this.chineseWord = var2;
      this.englishWord = var3;
      this.author = var4;
      this.copywritingPrompt = var5;
      this.recommendMode = var6;
      this.completedAll = var7;
      this.planModelVoList = var8;
      this.planStatus = var9;
      this.isRead = var10;
      this.planId = var11;
      this.size = var12;
   }

   public operator fun component1(): TaskStatus {
      return this.status;
   }

   public operator fun component10(): Boolean {
      return this.isRead;
   }

   public operator fun component11(): String? {
      return this.planId;
   }

   public operator fun component12(): Int {
      return this.size;
   }

   public operator fun component2(): String? {
      return this.chineseWord;
   }

   public operator fun component3(): String? {
      return this.englishWord;
   }

   public operator fun component4(): String? {
      return this.author;
   }

   public operator fun component5(): String? {
      return this.copywritingPrompt;
   }

   public operator fun component6(): Int {
      return this.recommendMode;
   }

   public operator fun component7(): Int {
      return this.completedAll;
   }

   public operator fun component8(): List<PlannerItemBean> {
      return this.planModelVoList;
   }

   public operator fun component9(): Int {
      return this.planStatus;
   }

   public fun copy(
      status: TaskStatus,
      chineseWord: String?,
      englishWord: String?,
      author: String?,
      copywritingPrompt: String?,
      recommendMode: Int,
      completedAll: Int,
      planModelVoList: List<PlannerItemBean>,
      planStatus: Int,
      isRead: Boolean,
      planId: String?,
      size: Int
   ): PlannerTask {
      Intrinsics.g(var1, "status");
      Intrinsics.g(var8, "planModelVoList");
      return new PlannerTask(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is PlannerTask) {
         return false;
      } else {
         var1 = var1;
         if (this.status != var1.status) {
            return false;
         } else if (!Intrinsics.b(this.chineseWord, var1.chineseWord)) {
            return false;
         } else if (!Intrinsics.b(this.englishWord, var1.englishWord)) {
            return false;
         } else if (!Intrinsics.b(this.author, var1.author)) {
            return false;
         } else if (!Intrinsics.b(this.copywritingPrompt, var1.copywritingPrompt)) {
            return false;
         } else if (this.recommendMode != var1.recommendMode) {
            return false;
         } else if (this.completedAll != var1.completedAll) {
            return false;
         } else if (!Intrinsics.b(this.planModelVoList, var1.planModelVoList)) {
            return false;
         } else if (this.planStatus != var1.planStatus) {
            return false;
         } else if (this.isRead != var1.isRead) {
            return false;
         } else if (!Intrinsics.b(this.planId, var1.planId)) {
            return false;
         } else {
            return this.size == var1.size;
         }
      }
   }

   public override fun hashCode(): Int {
      var var8: Int = this.status.hashCode();
      var var6: Int = 0;
      var var1: Int;
      if (this.chineseWord == null) {
         var1 = 0;
      } else {
         var1 = this.chineseWord.hashCode();
      }

      var var2: Int;
      if (this.englishWord == null) {
         var2 = 0;
      } else {
         var2 = this.englishWord.hashCode();
      }

      var var3: Int;
      if (this.author == null) {
         var3 = 0;
      } else {
         var3 = this.author.hashCode();
      }

      var var4: Int;
      if (this.copywritingPrompt == null) {
         var4 = 0;
      } else {
         var4 = this.copywritingPrompt.hashCode();
      }

      var var12: Int = this.recommendMode;
      var var9: Int = this.completedAll;
      var var10: Int = this.planModelVoList.hashCode();
      var var5: Byte = this.isRead;
      if (this.isRead != 0) {
         var5 = 1;
      }

      if (this.planId != null) {
         var6 = this.planId.hashCode();
      }

      return (
               (((((((((var8 * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var12) * 31 + var9) * 31 + var10) * 31 + this.planStatus) * 31 + var5)
                     * 31
                  + var6
            )
            * 31
         + this.size;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("PlannerTask(status=");
      var1.append(this.status);
      var1.append(", chineseWord=");
      var1.append(this.chineseWord);
      var1.append(", englishWord=");
      var1.append(this.englishWord);
      var1.append(", author=");
      var1.append(this.author);
      var1.append(", copywritingPrompt=");
      var1.append(this.copywritingPrompt);
      var1.append(", recommendMode=");
      var1.append(this.recommendMode);
      var1.append(", completedAll=");
      var1.append(this.completedAll);
      var1.append(", planModelVoList=");
      var1.append(this.planModelVoList);
      var1.append(", planStatus=");
      var1.append(this.planStatus);
      var1.append(", isRead=");
      var1.append(this.isRead);
      var1.append(", planId=");
      var1.append(this.planId);
      var1.append(", size=");
      var1.append(this.size);
      var1.append(')');
      return var1.toString();
   }
}
