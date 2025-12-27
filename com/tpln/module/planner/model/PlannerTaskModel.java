package com.tpln.module.planner.model

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class PlannerTaskModel(chineseWord: String?,
      englishWord: String?,
      author: String?,
      copywritingPrompt: String?,
      completedAll: Int?,
      recommendMode: Int,
      planModelVoList: List<PlanModelVo>?,
      planId: String?,
      id: String?,
      planStatus: Int?,
      isRead: Boolean?
   ) :
   Serializable {
   public final val author: String?
   public final val chineseWord: String?
   public final val completedAll: Int?
   public final val copywritingPrompt: String?
   public final val effectiveId: String?
      public final get() {
         var var1: java.lang.String = this.planId;
         if (this.planId == null) {
            var1 = this.id;
         }

         return var1;
      }

   public final val englishWord: String?
   public final val id: String?
   public final val isRead: Boolean?
   public final val planId: String?
   public final val planModelVoList: List<PlanModelVo>?
   public final val planStatus: Int?
   public final val recommendMode: Int

   init {
      this.chineseWord = var1;
      this.englishWord = var2;
      this.author = var3;
      this.copywritingPrompt = var4;
      this.completedAll = var5;
      this.recommendMode = var6;
      this.planModelVoList = var7;
      this.planId = var8;
      this.id = var9;
      this.planStatus = var10;
      this.isRead = var11;
   }

   public operator fun component1(): String? {
      return this.chineseWord;
   }

   public operator fun component10(): Int? {
      return this.planStatus;
   }

   public operator fun component11(): Boolean? {
      return this.isRead;
   }

   public operator fun component2(): String? {
      return this.englishWord;
   }

   public operator fun component3(): String? {
      return this.author;
   }

   public operator fun component4(): String? {
      return this.copywritingPrompt;
   }

   public operator fun component5(): Int? {
      return this.completedAll;
   }

   public operator fun component6(): Int {
      return this.recommendMode;
   }

   public operator fun component7(): List<PlanModelVo>? {
      return this.planModelVoList;
   }

   public operator fun component8(): String? {
      return this.planId;
   }

   public operator fun component9(): String? {
      return this.id;
   }

   public fun copy(
      chineseWord: String?,
      englishWord: String?,
      author: String?,
      copywritingPrompt: String?,
      completedAll: Int?,
      recommendMode: Int,
      planModelVoList: List<PlanModelVo>?,
      planId: String?,
      id: String?,
      planStatus: Int?,
      isRead: Boolean?
   ): PlannerTaskModel {
      return new PlannerTaskModel(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is PlannerTaskModel) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.chineseWord, var1.chineseWord)) {
            return false;
         } else if (!Intrinsics.b(this.englishWord, var1.englishWord)) {
            return false;
         } else if (!Intrinsics.b(this.author, var1.author)) {
            return false;
         } else if (!Intrinsics.b(this.copywritingPrompt, var1.copywritingPrompt)) {
            return false;
         } else if (!Intrinsics.b(this.completedAll, var1.completedAll)) {
            return false;
         } else if (this.recommendMode != var1.recommendMode) {
            return false;
         } else if (!Intrinsics.b(this.planModelVoList, var1.planModelVoList)) {
            return false;
         } else if (!Intrinsics.b(this.planId, var1.planId)) {
            return false;
         } else if (!Intrinsics.b(this.id, var1.id)) {
            return false;
         } else if (!Intrinsics.b(this.planStatus, var1.planStatus)) {
            return false;
         } else {
            return Intrinsics.b(this.isRead, var1.isRead);
         }
      }
   }

   public override fun hashCode(): Int {
      var var10: Int = 0;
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

      var var5: Int;
      if (this.completedAll == null) {
         var5 = 0;
      } else {
         var5 = this.completedAll.hashCode();
      }

      var var6: Int;
      if (this.planModelVoList == null) {
         var6 = 0;
      } else {
         var6 = this.planModelVoList.hashCode();
      }

      var var7: Int;
      if (this.planId == null) {
         var7 = 0;
      } else {
         var7 = this.planId.hashCode();
      }

      var var8: Int;
      if (this.id == null) {
         var8 = 0;
      } else {
         var8 = this.id.hashCode();
      }

      var var9: Int;
      if (this.planStatus == null) {
         var9 = 0;
      } else {
         var9 = this.planStatus.hashCode();
      }

      if (this.isRead != null) {
         var10 = this.isRead.hashCode();
      }

      return (((((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + this.recommendMode) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9)
            * 31
         + var10;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("PlannerTaskModel(chineseWord=");
      var1.append(this.chineseWord);
      var1.append(", englishWord=");
      var1.append(this.englishWord);
      var1.append(", author=");
      var1.append(this.author);
      var1.append(", copywritingPrompt=");
      var1.append(this.copywritingPrompt);
      var1.append(", completedAll=");
      var1.append(this.completedAll);
      var1.append(", recommendMode=");
      var1.append(this.recommendMode);
      var1.append(", planModelVoList=");
      var1.append(this.planModelVoList);
      var1.append(", planId=");
      var1.append(this.planId);
      var1.append(", id=");
      var1.append(this.id);
      var1.append(", planStatus=");
      var1.append(this.planStatus);
      var1.append(", isRead=");
      var1.append(this.isRead);
      var1.append(')');
      return var1.toString();
   }
}
