package com.tpln.module.home

import kotlin.jvm.internal.Intrinsics

data class StudentConfigModel(isGrindEar: Int,
   isMessageUnread: Int,
   campaignMsg: Int,
   isPhoto: Int,
   attentionNum: Int,
   ebookNum: Int,
   fansNum: Int,
   goldNum: Long,
   isAntiAddiction: Int,
   isExcitation: Int,
   isExperimental: Int,
   isKnowledgePush: Int,
   isSteal: Int,
   isTeacher: Int,
   isThrough: Int,
   maxDuration: Int,
   personalCoverUrl: String?,
   portraitUrl: String?,
   studentId: String?,
   controlMap: EtiControl?,
   phoneNumber: String?,
   email: String?,
   areaCode: String?,
   isShowPowerWarn: Int
) {
   public final val areaCode: String?
   public final val attentionNum: Int
   public final val campaignMsg: Int
   public final val controlMap: EtiControl?
   public final val ebookNum: Int
   public final val email: String?
   public final val fansNum: Int
   public final val goldNum: Long
   public final val isAntiAddiction: Int
   public final val isExcitation: Int
   public final val isExperimental: Int
   public final val isGrindEar: Int
   public final val isKnowledgePush: Int
   public final val isMessageUnread: Int
   public final val isPhoto: Int
   public final val isShowPowerWarn: Int
   public final val isSteal: Int
   public final val isTeacher: Int
   public final val isThrough: Int
   public final val maxDuration: Int
   public final val personalCoverUrl: String?
   public final val phoneNumber: String?
   public final val portraitUrl: String?
   public final val studentId: String?

   fun StudentConfigModel() {
      this(0, 0, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, 0, 16777215, null);
   }

   init {
      this.isGrindEar = var1;
      this.isMessageUnread = var2;
      this.campaignMsg = var3;
      this.isPhoto = var4;
      this.attentionNum = var5;
      this.ebookNum = var6;
      this.fansNum = var7;
      this.goldNum = var8;
      this.isAntiAddiction = var10;
      this.isExcitation = var11;
      this.isExperimental = var12;
      this.isKnowledgePush = var13;
      this.isSteal = var14;
      this.isTeacher = var15;
      this.isThrough = var16;
      this.maxDuration = var17;
      this.personalCoverUrl = var18;
      this.portraitUrl = var19;
      this.studentId = var20;
      this.controlMap = var21;
      this.phoneNumber = var22;
      this.email = var23;
      this.areaCode = var24;
      this.isShowPowerWarn = var25;
   }

   public operator fun component1(): Int {
      return this.isGrindEar;
   }

   public operator fun component10(): Int {
      return this.isExcitation;
   }

   public operator fun component11(): Int {
      return this.isExperimental;
   }

   public operator fun component12(): Int {
      return this.isKnowledgePush;
   }

   public operator fun component13(): Int {
      return this.isSteal;
   }

   public operator fun component14(): Int {
      return this.isTeacher;
   }

   public operator fun component15(): Int {
      return this.isThrough;
   }

   public operator fun component16(): Int {
      return this.maxDuration;
   }

   public operator fun component17(): String? {
      return this.personalCoverUrl;
   }

   public operator fun component18(): String? {
      return this.portraitUrl;
   }

   public operator fun component19(): String? {
      return this.studentId;
   }

   public operator fun component2(): Int {
      return this.isMessageUnread;
   }

   public operator fun component20(): EtiControl? {
      return this.controlMap;
   }

   public operator fun component21(): String? {
      return this.phoneNumber;
   }

   public operator fun component22(): String? {
      return this.email;
   }

   public operator fun component23(): String? {
      return this.areaCode;
   }

   public operator fun component24(): Int {
      return this.isShowPowerWarn;
   }

   public operator fun component3(): Int {
      return this.campaignMsg;
   }

   public operator fun component4(): Int {
      return this.isPhoto;
   }

   public operator fun component5(): Int {
      return this.attentionNum;
   }

   public operator fun component6(): Int {
      return this.ebookNum;
   }

   public operator fun component7(): Int {
      return this.fansNum;
   }

   public operator fun component8(): Long {
      return this.goldNum;
   }

   public operator fun component9(): Int {
      return this.isAntiAddiction;
   }

   public fun copy(
      isGrindEar: Int,
      isMessageUnread: Int,
      campaignMsg: Int,
      isPhoto: Int,
      attentionNum: Int,
      ebookNum: Int,
      fansNum: Int,
      goldNum: Long,
      isAntiAddiction: Int,
      isExcitation: Int,
      isExperimental: Int,
      isKnowledgePush: Int,
      isSteal: Int,
      isTeacher: Int,
      isThrough: Int,
      maxDuration: Int,
      personalCoverUrl: String?,
      portraitUrl: String?,
      studentId: String?,
      controlMap: EtiControl?,
      phoneNumber: String?,
      email: String?,
      areaCode: String?,
      isShowPowerWarn: Int
   ): StudentConfigModel {
      return new StudentConfigModel(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23,
         var24,
         var25
      );
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is StudentConfigModel) {
         return false;
      } else {
         var1 = var1;
         if (this.isGrindEar != var1.isGrindEar) {
            return false;
         } else if (this.isMessageUnread != var1.isMessageUnread) {
            return false;
         } else if (this.campaignMsg != var1.campaignMsg) {
            return false;
         } else if (this.isPhoto != var1.isPhoto) {
            return false;
         } else if (this.attentionNum != var1.attentionNum) {
            return false;
         } else if (this.ebookNum != var1.ebookNum) {
            return false;
         } else if (this.fansNum != var1.fansNum) {
            return false;
         } else if (this.goldNum != var1.goldNum) {
            return false;
         } else if (this.isAntiAddiction != var1.isAntiAddiction) {
            return false;
         } else if (this.isExcitation != var1.isExcitation) {
            return false;
         } else if (this.isExperimental != var1.isExperimental) {
            return false;
         } else if (this.isKnowledgePush != var1.isKnowledgePush) {
            return false;
         } else if (this.isSteal != var1.isSteal) {
            return false;
         } else if (this.isTeacher != var1.isTeacher) {
            return false;
         } else if (this.isThrough != var1.isThrough) {
            return false;
         } else if (this.maxDuration != var1.maxDuration) {
            return false;
         } else if (!Intrinsics.b(this.personalCoverUrl, var1.personalCoverUrl)) {
            return false;
         } else if (!Intrinsics.b(this.portraitUrl, var1.portraitUrl)) {
            return false;
         } else if (!Intrinsics.b(this.studentId, var1.studentId)) {
            return false;
         } else if (!Intrinsics.b(this.controlMap, var1.controlMap)) {
            return false;
         } else if (!Intrinsics.b(this.phoneNumber, var1.phoneNumber)) {
            return false;
         } else if (!Intrinsics.b(this.email, var1.email)) {
            return false;
         } else if (!Intrinsics.b(this.areaCode, var1.areaCode)) {
            return false;
         } else {
            return this.isShowPowerWarn == var1.isShowPowerWarn;
         }
      }
   }

   public override fun hashCode(): Int {
      var var8: Int = this.isGrindEar;
      var var18: Int = this.isMessageUnread;
      var var14: Int = this.campaignMsg;
      var var23: Int = this.isPhoto;
      var var11: Int = this.attentionNum;
      var var10: Int = this.ebookNum;
      var var20: Int = this.fansNum;
      var var15: Int = c.a(this.goldNum);
      var var7: Int = 0;
      var var1: Int;
      if (this.personalCoverUrl == null) {
         var1 = 0;
      } else {
         var1 = this.personalCoverUrl.hashCode();
      }

      var var2: Int;
      if (this.portraitUrl == null) {
         var2 = 0;
      } else {
         var2 = this.portraitUrl.hashCode();
      }

      var var3: Int;
      if (this.studentId == null) {
         var3 = 0;
      } else {
         var3 = this.studentId.hashCode();
      }

      var var4: Int;
      if (this.controlMap == null) {
         var4 = 0;
      } else {
         var4 = this.controlMap.hashCode();
      }

      var var5: Int;
      if (this.phoneNumber == null) {
         var5 = 0;
      } else {
         var5 = this.phoneNumber.hashCode();
      }

      var var6: Int;
      if (this.email == null) {
         var6 = 0;
      } else {
         var6 = this.email.hashCode();
      }

      if (this.areaCode != null) {
         var7 = this.areaCode.hashCode();
      }

      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     (
                                                                              (
                                                                                       (
                                                                                                (
                                                                                                         (
                                                                                                                  (
                                                                                                                           (
                                                                                                                                    (
                                                                                                                                             (
                                                                                                                                                      (
                                                                                                                                                               (
                                                                                                                                                                        (
                                                                                                                                                                                 (
                                                                                                                                                                                          (
                                                                                                                                                                                                   (
                                                                                                                                                                                                            var8
                                                                                                                                                                                                                  * 31
                                                                                                                                                                                                               + var18
                                                                                                                                                                                                         )
                                                                                                                                                                                                         * 31
                                                                                                                                                                                                      + var14
                                                                                                                                                                                                )
                                                                                                                                                                                                * 31
                                                                                                                                                                                             + var23
                                                                                                                                                                                       )
                                                                                                                                                                                       * 31
                                                                                                                                                                                    + var11
                                                                                                                                                                              )
                                                                                                                                                                              * 31
                                                                                                                                                                           + var10
                                                                                                                                                                     )
                                                                                                                                                                     * 31
                                                                                                                                                                  + var20
                                                                                                                                                            )
                                                                                                                                                            * 31
                                                                                                                                                         + var15
                                                                                                                                                   )
                                                                                                                                                   * 31
                                                                                                                                                + this.isAntiAddiction
                                                                                                                                          )
                                                                                                                                          * 31
                                                                                                                                       + this.isExcitation
                                                                                                                                 )
                                                                                                                                 * 31
                                                                                                                              + this.isExperimental
                                                                                                                        )
                                                                                                                        * 31
                                                                                                                     + this.isKnowledgePush
                                                                                                               )
                                                                                                               * 31
                                                                                                            + this.isSteal
                                                                                                      )
                                                                                                      * 31
                                                                                                   + this.isTeacher
                                                                                             )
                                                                                             * 31
                                                                                          + this.isThrough
                                                                                    )
                                                                                    * 31
                                                                                 + this.maxDuration
                                                                           )
                                                                           * 31
                                                                        + var1
                                                                  )
                                                                  * 31
                                                               + var2
                                                         )
                                                         * 31
                                                      + var3
                                                )
                                                * 31
                                             + var4
                                       )
                                       * 31
                                    + var5
                              )
                              * 31
                           + var6
                     )
                     * 31
                  + var7
            )
            * 31
         + this.isShowPowerWarn;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("StudentConfigModel(isGrindEar=");
      var1.append(this.isGrindEar);
      var1.append(", isMessageUnread=");
      var1.append(this.isMessageUnread);
      var1.append(", campaignMsg=");
      var1.append(this.campaignMsg);
      var1.append(", isPhoto=");
      var1.append(this.isPhoto);
      var1.append(", attentionNum=");
      var1.append(this.attentionNum);
      var1.append(", ebookNum=");
      var1.append(this.ebookNum);
      var1.append(", fansNum=");
      var1.append(this.fansNum);
      var1.append(", goldNum=");
      var1.append(this.goldNum);
      var1.append(", isAntiAddiction=");
      var1.append(this.isAntiAddiction);
      var1.append(", isExcitation=");
      var1.append(this.isExcitation);
      var1.append(", isExperimental=");
      var1.append(this.isExperimental);
      var1.append(", isKnowledgePush=");
      var1.append(this.isKnowledgePush);
      var1.append(", isSteal=");
      var1.append(this.isSteal);
      var1.append(", isTeacher=");
      var1.append(this.isTeacher);
      var1.append(", isThrough=");
      var1.append(this.isThrough);
      var1.append(", maxDuration=");
      var1.append(this.maxDuration);
      var1.append(", personalCoverUrl=");
      var1.append(this.personalCoverUrl);
      var1.append(", portraitUrl=");
      var1.append(this.portraitUrl);
      var1.append(", studentId=");
      var1.append(this.studentId);
      var1.append(", controlMap=");
      var1.append(this.controlMap);
      var1.append(", phoneNumber=");
      var1.append(this.phoneNumber);
      var1.append(", email=");
      var1.append(this.email);
      var1.append(", areaCode=");
      var1.append(this.areaCode);
      var1.append(", isShowPowerWarn=");
      var1.append(this.isShowPowerWarn);
      var1.append(')');
      return var1.toString();
   }
}
