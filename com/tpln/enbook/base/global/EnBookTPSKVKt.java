package com.tpln.enbook.base.global

import com.tpln.core.storage.SPType
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import java.util.Calendar
import kotlin.jvm.internal.Intrinsics

public const val is_select_recommend: String = "is_select_recommend"
public const val is_select_studycenter: String = "is_select_studycenter"

public fun TPSKV.getBookBranch(): String {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append(var0.getStudentId());
   var2.append("readBookBookBranch");
   return var1.get(var2.toString(), "0") as java.lang.String;
}

public fun TPSKV.getBookLevel(): String {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("BookLevel");
   var2.append(var0.getStudentId());
   return var1.get(var2.toString(), "0") as java.lang.String;
}

public fun TPSKV.getBookMark(): Int {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("readBookBookMark_");
   var2.append(var0.getStudentId());
   return (var1.get(var2.toString(), 1) as java.lang.Number).intValue();
}

public fun TPSKV.getChallengePowerTime(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("isChallengePowerTime", "") as java.lang.String;
}

public fun TPSKV.getClickPicGamePreContinueBtn(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var1: StringBuilder = new StringBuilder();
   var1.append("ClickPicGamePreContinueBtn_");
   var1.append(var0.getStudentId());
   return var2.get(var1.toString(), java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getEnBookBackupData(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("enBookBackupData", "") as java.lang.String;
}

public fun TPSKV.getEnBookVoiceScore(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("enBookVoiceScore", "") as java.lang.String;
}

public fun getEnStudentName(): String {
   var var1: TPS = TPS.INSTANCE;
   var var0: SPType = SPType.EM_LOGIN;
   var var2: StringBuilder = new StringBuilder();
   var2.append(getUserId());
   var2.append("_studentName");
   return var1.get(var0, var2.toString(), "") as java.lang.String;
}

public fun TPSKV.getHasExercise(): Int {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("readBookHasExercise_");
   var2.append(var0.getStudentId());
   return (var1.get(var2.toString(), 0) as java.lang.Number).intValue();
}

public fun TPSKV.getHasPlannerTask(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var4: Calendar = Calendar.getInstance();
   var var5: TPS = TPS.INSTANCE;
   var var6: StringBuilder = new StringBuilder();
   var6.append("hasPlannerTask");
   var6.append(var0.getStudentId());
   var var7: java.lang.String = var5.get(var6.toString(), "") as java.lang.String;
   var var9: Boolean;
   if (var7.length() == 0) {
      var9 = true;
   } else {
      var9 = false;
   }

   var var2: Boolean;
   if (var9) {
      var2 = false;
   } else {
      var var8: java.util.List = StringsKt.D0(var7, new java.lang.String[]{"-"}, false, 0, 6, null);
      var2 = false;
      if (!var8.isEmpty()) {
         if (var8.size() != 2) {
            var2 = false;
         } else {
            var var11: StringBuilder = new StringBuilder();
            var11.append(var4.get(2));
            var11.append('_');
            var11.append(var4.get(5));
            var var10: java.lang.String = var11.toString();
            var2 = false;
            if (Intrinsics.b(var8.get(0), var10)) {
               var2 = Intrinsics.b(var8.get(1), "1");
            }
         }
      }
   }

   return var2;
}

public fun TPSKV.getHomeClickTable(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("HomeClickTable", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getIsFromCollect(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("readBookFromCollect_");
   var2.append(var0.getStudentId());
   return var1.get(var2.toString(), java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getIsGongliBook(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("isGongliBook", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getIsLastSenNum(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("isLastSenNum", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getIsPlayNotification(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("isPlayNotification", java.lang.Boolean.TRUE) as java.lang.Boolean;
}

public fun TPSKV.getIsSettlement(): Int {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var1: StringBuilder = new StringBuilder();
   var1.append("readBookIsSettlement_");
   var1.append(var0.getStudentId());
   return (var2.get(var1.toString(), 1) as java.lang.Number).intValue();
}

public fun TPSKV.getListenBookIndex(bookId: String): Int {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "bookId");
   var var4: Calendar = Calendar.getInstance();
   var var5: TPS = TPS.INSTANCE;
   var var6: StringBuilder = new StringBuilder();
   var6.append("listenbook-ghs");
   var6.append(var0.getStudentId());
   var var7: java.lang.String = var5.get(var6.toString(), "") as java.lang.String;
   var var11: Boolean;
   if (var7.length() == 0) {
      var11 = 1;
   } else {
      var11 = 0;
   }

   if (!var11) {
      var var8: java.util.List = StringsKt.D0(var7, new java.lang.String[]{"-"}, false, 0, 6, null);
      if (!var8.isEmpty() && var8.size() == 2) {
         var var13: StringBuilder = new StringBuilder();
         var13.append(var1);
         var13.append(var4.get(2));
         var13.append('_');
         var13.append(var4.get(5));
         if (Intrinsics.b(var8.get(0), var13.toString())) {
            var var9: Int = StringsKt.k(var8.get(1) as java.lang.String);
            var11 = 0;
            if (var9 != null) {
               var11 = var9;
            }

            return var11;
         }
      }
   }

   return 1;
}

public fun TPSKV.getOpenEnglishPrimary(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("openEnglishPrimary_");
   var2.append(var0.getStudentId());
   return var1.get(var2.toString(), java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun getPowerValueReview(typeName: String?): String {
   var var1: TPS = TPS.INSTANCE;
   var var2: SPType = SPType.EM_LOGIN;
   var var3: StringBuilder = new StringBuilder();
   var3.append(var0);
   var3.append(getEnStudentName());
   return var1.get(var2, var3.toString(), "") as java.lang.String;
}

public fun TPSKV.getReadBookHelpType(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("readBookHelpType", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getReadBookId(): String {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("readBookId");
   var2.append(var0.getStudentId());
   return var1.get(var2.toString(), "0") as java.lang.String;
}

public fun TPSKV.getReadBookLastEndIndex(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("readBookLastEndIndex", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getReadBookLastTaskBookType(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("ReadBookLastTaskBookType", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getReadBookLastTimeModel(): Int {
   Intrinsics.g(var0, "<this>");
   return (TPS.INSTANCE.get("readBookLastTimeModel", 0) as java.lang.Number).intValue();
}

public fun TPSKV.getReadBookLevel(): Int {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("readBookLevel_");
   var2.append(var0.getStudentId());
   return (var1.get(var2.toString(), 0) as java.lang.Number).intValue();
}

public fun TPSKV.getReadBookTransId(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("readBookTransId", "0") as java.lang.String;
}

public fun TPSKV.getReadBookTransLang(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("readBookTransLang", "0") as java.lang.String;
}

public fun TPSKV.getSelectRecommend(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("is_select_recommend", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getSelectStudyCenter(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("is_select_studycenter", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getShowLogUi(): Int {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("showLogUi_");
   var2.append(var0.getStudentId());
   return (var1.get(var2.toString(), 0) as java.lang.Number).intValue();
}

public fun TPSKV.getSilentAnswerData(): String {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var1: StringBuilder = new StringBuilder();
   var1.append("silentAnswerData");
   var1.append(var0.getStudentId());
   return var2.get(var1.toString(), "") as java.lang.String;
}

public fun TPSKV.getStrTeacherTaskId(): String {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append(var0.getStudentId());
   var2.append("readBookStrTeacherTaskId");
   return var1.get(var2.toString(), "0") as java.lang.String;
}

public fun getUserId(): String {
   return TPS.INSTANCE.get(SPType.EM_LOGIN, "uid", "-1") as java.lang.String;
}

public fun homeIsInRecommend(): Boolean {
   var var1: TPSKV = TPSKV.INSTANCE;
   var var0: Boolean;
   if (getSelectRecommend(TPSKV.INSTANCE) && getSelectStudyCenter(var1)) {
      var0 = true;
   } else {
      var0 = false;
   }

   return var0;
}

public fun TPSKV.setBookBranch(bookBranch: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "bookBranch");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append(var0.getStudentId());
   var3.append("readBookBookBranch");
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setBookLevel(level: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "level");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("BookLevel");
   var2.append(var0.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setBookMark(bookMark: Int) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("readBookBookMark_");
   var3.append(var0.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setChallengePowerTime(isChallengePowerTime: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "isChallengePowerTime");
   TPS.INSTANCE.set("isChallengePowerTime", var1);
}

public fun TPSKV.setClickPicGamePreContinueBtn(b: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("ClickPicGamePreContinueBtn_");
   var2.append(var0.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setEnBookBackupData(enBookBackupData: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "enBookBackupData");
   TPS.INSTANCE.set("enBookBackupData", var1);
}

public fun TPSKV.setEnBookVoiceScore(enBookVoiceScore: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "enBookVoiceScore");
   TPS.INSTANCE.set("enBookVoiceScore", var1);
}

public fun TPSKV.setHasExercise(hasExercise: Int) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("readBookHasExercise_");
   var2.append(var0.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setHasPlannerTask(hasPlannerTask: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var3: Calendar = Calendar.getInstance();
   var var2: StringBuilder = new StringBuilder();
   var2.append(var3.get(2));
   var2.append('_');
   var2.append(var3.get(5));
   var var5: java.lang.String = var2.toString();
   var var7: TPS = TPS.INSTANCE;
   var var8: StringBuilder = new StringBuilder();
   var8.append("hasPlannerTask");
   var8.append(var0.getStudentId());
   var var4: java.lang.String = var8.toString();
   var var9: StringBuilder = new StringBuilder();
   var9.append(var5);
   var9.append('-');
   var var6: java.lang.String;
   if (var1) {
      var6 = "1";
   } else {
      var6 = "0";
   }

   var9.append(var6);
   var7.set(var4, var9.toString());
}

public fun TPSKV.setHomeClickTable(clickTable: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("HomeClickTable", var1);
}

public fun TPSKV.setIsFromCollect(taskBookType: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("readBookFromCollect_");
   var2.append(var0.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setIsGongliBook(isGongliBook: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("isGongliBook", var1);
}

public fun TPSKV.setIsLastSenNum(isGongliBook: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("isLastSenNum", var1);
}

public fun TPSKV.setIsPlayNotification(taskBookType: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("isPlayNotification", var1);
}

public fun TPSKV.setIsSettlement(isSettlement: Int) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("readBookIsSettlement_");
   var3.append(var0.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setListenBookIndex(bookId: String, index: Int) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "bookId");
   var var3: Calendar = Calendar.getInstance();
   var var4: StringBuilder = new StringBuilder();
   var4.append(var1);
   var4.append(var3.get(2));
   var4.append('_');
   var4.append(var3.get(5));
   var1 = var4.toString();
   var var7: TPS = TPS.INSTANCE;
   var4 = new StringBuilder();
   var4.append("listenbook-ghs");
   var4.append(var0.getStudentId());
   var var9: java.lang.String = var4.toString();
   var var5: StringBuilder = new StringBuilder();
   var5.append(var1);
   var5.append('-');
   var5.append(var2);
   var7.set(var9, var5.toString());
}

public fun TPSKV.setOpenEnglishPrimary(openEnglishPrimary: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("openEnglishPrimary_");
   var3.append(var0.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun setPowerValueReview(typeName: String?, value: String?) {
   var var2: TPS = TPS.INSTANCE;
   var var3: SPType = SPType.EM_LOGIN;
   var var4: StringBuilder = new StringBuilder();
   var4.append(var0);
   var4.append(getEnStudentName());
   var var6: java.lang.String = var4.toString();
   var0 = var1;
   if (var1 == null) {
      var0 = "";
   }

   var2.set(var3, var6, var0);
}

public fun TPSKV.setReadBookHelpType(readBookHelpType: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("readBookHelpType", var1);
}

public fun TPSKV.setReadBookId(readBookLevel: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "readBookLevel");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("readBookId");
   var3.append(var0.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setReadBookLastEndIndex(readBookLastEndIndex: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("readBookLastEndIndex", var1);
}

public fun TPSKV.setReadBookLastTaskBookType(readBookLastTaskBookType: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("ReadBookLastTaskBookType", var1);
}

public fun TPSKV.setReadBookLastTimeModel(readBookLastTimeModel: Int) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("readBookLastTimeModel", var1);
}

public fun TPSKV.setReadBookLevel(readBookLevel: Int) {
   Intrinsics.g(var0, "<this>");
   var var3: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("readBookLevel_");
   var2.append(var0.getStudentId());
   var3.set(var2.toString(), var1);
}

public fun TPSKV.setReadBookTransId(bookId: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "bookId");
   TPS.INSTANCE.set("readBookTransId", var1);
}

public fun TPSKV.setReadBookTransLang(language: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "language");
   TPS.INSTANCE.set("readBookTransLang", var1);
}

public fun TPSKV.setShowLogUi(showLogUi: Int) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("showLogUi_");
   var3.append(var0.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setSilentAnswerData(silentAnswerData: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "silentAnswerData");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("silentAnswerData");
   var3.append(var0.getStudentId());
   var2.set(var3.toString(), var1);
}

public fun TPSKV.setStrTeacherTaskId(strTeacherTaskId: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "strTeacherTaskId");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append(var0.getStudentId());
   var3.append("readBookStrTeacherTaskId");
   var2.set(var3.toString(), var1);
}

