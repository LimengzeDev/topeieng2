package com.tpln.enbook.base.utils

import android.text.TextUtils
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.DateUtil
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.ToastUtils
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.core.utils.logrecord.LogRecordUtil
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.enbook.R
import com.tpln.enbook.readBook.EnBookViewModel
import com.tpln.enbook.readBook.bean.ReadLogJson
import com.tpln.enbook.readBook.bean.YuSuModel
import com.tpln.network.constants.NetworkExtsKt
import com.tpln.network.detection.task.TaskCallBack
import com.tpln.network.detection.utils.NetDetectionUtilKt
import java.text.SimpleDateFormat
import java.util.ArrayList
import java.util.Date
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable
import org.json.JSONObject

public final var currentBookId: String = ""
   internal set
public final var mScreenStartTime: Long
   internal set
private final var mScreenTotalTime: Long

public fun clearInvalidReadLog(currentBookBranch: Int?) {
   L.e("处理泛读缓存数据，清除脏数据。");
   var var1: TPSKV = TPSKV.INSTANCE;
   var var2: java.lang.String = TPSKV.INSTANCE.getEnBookReadLog(TPSKV.INSTANCE);
   if (!TextUtils.isEmpty(var2)) {
      var var3: ReadLogJson = JsonUtil.INSTANCE.fromJson(var2, ReadLogJson.class) as ReadLogJson;
      if (var3 != null && !Intrinsics.b(java.lang.String.valueOf(var0), var3.getBookBranch())) {
         L.e("缓存的日志非当前阅读节点的数据，删除。处理上传时由于节点不一致导致接口异常");
         var1.setEnBookReadLog(var1, "");
      }
   }

   var2 = com.tpln.enbook.base.global.EnBookTPSKVKt.getEnBookBackupData(var1);
   if (!TextUtils.isEmpty(var2)) {
      var var5: ReadLogJson = JsonUtil.INSTANCE.fromJson(var2, ReadLogJson.class) as ReadLogJson;
      if (var5 != null && !Intrinsics.b(java.lang.String.valueOf(var0), var5.getBookBranch())) {
         L.e("缓存的备份日志非当前阅读节点的数据，删除。处理上传时由于节点不一致导致接口异常");
         com.tpln.enbook.base.global.EnBookTPSKVKt.setEnBookBackupData(var1, "");
      }
   }
}

public fun clearLocalReadLog() {
   L.e("clearLocalReadLog()");
   com.tpln.enbook.base.global.EnBookConstantsKt.setEnBookLogUploading(false);
   var var0: TPSKV = TPSKV.INSTANCE;
   com.tpln.enbook.base.global.EnBookTPSKVKt.setEnBookBackupData(TPSKV.INSTANCE, "");
   com.tpln.enbook.base.global.EnBookTPSKVKt.setEnBookVoiceScore(var0, "");
}

public fun getLocalReadLog(): String {
   var var0: Boolean = NetworkUtilsKt.isNetConnected();
   var var1: java.lang.String = "";
   if (!var0) {
      ToastUtils.show(AppManagerKt.getApplication(), ResourceUtils.getString(R.string.net_error));
      return "";
   } else {
      var var4: TPSKV = TPSKV.INSTANCE;
      LDBus.INSTANCE.sendSpecial("enbook_upload_lexicon_data", TPSKV.INSTANCE.getLexiconData());
      var4.setLexiconData("");
      var var8: java.lang.String = var4.getEnBookReadLog(var4);
      if (!TextUtils.isEmpty(var8)) {
         var var3: ReadLogJson = JsonUtil.INSTANCE.fromJson(var8, ReadLogJson.class) as ReadLogJson;
         com.tpln.enbook.base.global.EnBookTPSKVKt.setEnBookBackupData(var4, var8);
         var4.setEnBookReadLog(var4, "");
         if (var3 != null
            && !TextUtils.isEmpty(var3.getSentenceIndex())
            && !TextUtils.isEmpty(var3.getSentenceTime())
            && !TextUtils.isEmpty(var3.getSentenceModel())) {
            if (StringsKt.P(java.lang.String.valueOf(var3.getSentenceIndex()), ",", false, 2, null)) {
               var var15: java.lang.String = var3.getSentenceIndex();
               Intrinsics.d(var15);
               var var16: java.util.List = StringsKt.D0(var15, new java.lang.String[]{","}, false, 0, 6, null);
               var var5: java.lang.String = var3.getSentenceTime();
               Intrinsics.d(var5);
               var var18: java.util.List = StringsKt.D0(var5, new java.lang.String[]{","}, false, 0, 6, null);
               var var6: java.lang.String = var3.getSentenceModel();
               Intrinsics.d(var6);
               var var20: java.util.List = StringsKt.D0(var6, new java.lang.String[]{","}, false, 0, 6, null);
               if (var16.size() == var18.size() && var20.size() == var16.size()) {
                  getYuSuData(var16, var18, var20, var3);
               }
            } else {
               var var19: ArrayList = new ArrayList();
               var var17: YuSuModel = new YuSuModel(null, null, null, 7, null);
               var17.setSentenceIndex(var3.getSentenceIndex());
               var17.setReadSecond(var3.getSentenceTime());
               var17.setPassType(var3.getSentenceModel());
               var19.add(var17);
               setYuSuModels(var19, var3);
            }
         }

         try {
            var var12: JSONObject = new JSONObject(var8);
            var12.remove("sentenceTime");
            var12.remove("sentenceModel");
            var12.remove("sentenceIndex");
            var8 = var12.toString();
            Intrinsics.f(var8, "jsonObject.toString()");
            var var13: StringBuilder = new StringBuilder();
            var13.append("getReadLog:");
            var13.append(var8);
            L.e(var13.toString());
            var var14: StringBuilder = new StringBuilder();
            var14.append('[');
            var14.append(var8);
            var14.append(']');
            var8 = var14.toString();
         } catch (Exception var7) {
            var var11: StringBuilder = new StringBuilder();
            var11.append("getReadLog Exception:");
            var11.append(var7.getMessage());
            L.e(var11.toString());
            return "";
         }

         var1 = var8;
      }

      return var1;
   }
}

public fun getScreenTime(): Long {
   if (!com.tpln.enbook.base.global.EnBookTPSKVKt.homeIsInRecommend()) {
      return 0L;
   } else {
      if (mScreenStartTime == 0L) {
         mScreenStartTime = System.currentTimeMillis();
      }

      var var0: Long = mScreenTotalTime + (System.currentTimeMillis() - mScreenStartTime);
      mScreenTotalTime = var0;
      var0 = var0 / (long)1000;
      var var2: StringBuilder = new StringBuilder();
      var2.append("计时-getScreenTime-获取当前总时间:");
      var2.append(var0);
      var2.append("  秒");
      L.e(var2.toString());
      resetScreenTime();
      return var0;
   }
}

public fun getYuSuData(sentenceIndex: List<String>, sentenceTime: List<String>, sentenceModel: List<String>, readLogJson: ReadLogJson) {
   Intrinsics.g(var0, "sentenceIndex");
   Intrinsics.g(var1, "sentenceTime");
   Intrinsics.g(var2, "sentenceModel");
   Intrinsics.g(var3, "readLogJson");
   var var18: YuSuModel = new YuSuModel(null, null, null, 7, null);
   var var15: YuSuModel = new YuSuModel(null, null, null, 7, null);
   var var17: YuSuModel = new YuSuModel(null, null, null, 7, null);
   var var16: YuSuModel = new YuSuModel(null, null, null, 7, null);
   var var14: java.util.Iterator = var0.iterator();
   var var7: Boolean = false;
   var var12: Int = 0;
   var var6: Boolean = false;
   var var5: Boolean = false;
   var var4: Boolean = false;

   while (var14.hasNext()) {
      var var19: StringBuilder = (StringBuilder)var14.next();
      var var13: Int = var12 + 1;
      if (var12 < 0) {
         CollectionsKt.u();
         throw null;
      }

      var19 = var19 as java.lang.String;
      var var8: Boolean;
      var var9: Boolean;
      var var10: Boolean;
      var var11: Boolean;
      if (TextUtils.isEmpty(var1.get(var12) as java.lang.CharSequence)
         || Intrinsics.b(",", var1.get(var12))
         || Integer.parseInt(var1.get(var12) as java.lang.String) <= 0) {
         var11 = var4;
         var10 = var5;
         var9 = var6;
         var8 = var7;
      } else if (!Intrinsics.b("0", var2.get(var12)) && !Intrinsics.b("1", var2.get(var12))) {
         if (Intrinsics.b("3", var2.get(var12))) {
            if (!var6) {
               var15.setSentenceIndex(var0.get(var12) as java.lang.String);
               var15.setReadSecond(var1.get(var12) as java.lang.String);
               var15.setPassType("3");
            } else {
               var19 = new StringBuilder();
               var19.append(var15.getSentenceIndex());
               var19.append(',');
               var19.append(var0.get(var12) as java.lang.String);
               var15.setSentenceIndex(var19.toString());
               var var25: java.lang.String = var15.getReadSecond();
               Intrinsics.d(var25);
               var15.setReadSecond(java.lang.String.valueOf(java.lang.Long.parseLong(var25) + java.lang.Long.parseLong(var1.get(var12) as java.lang.String)));
            }

            var9 = true;
            var8 = var7;
            var10 = var5;
            var11 = var4;
         } else if (Intrinsics.b("4", var2.get(var12))) {
            if (!var5) {
               var17.setSentenceIndex(var0.get(var12) as java.lang.String);
               var17.setReadSecond(var1.get(var12) as java.lang.String);
               var17.setPassType("4");
            } else {
               var19 = new StringBuilder();
               var19.append(var17.getSentenceIndex());
               var19.append(',');
               var19.append(var0.get(var12) as java.lang.String);
               var17.setSentenceIndex(var19.toString());
               var var27: java.lang.String = var17.getReadSecond();
               Intrinsics.d(var27);
               var17.setReadSecond(java.lang.String.valueOf(java.lang.Long.parseLong(var27) + java.lang.Long.parseLong(var1.get(var12) as java.lang.String)));
            }

            var10 = true;
            var8 = var7;
            var9 = var6;
            var11 = var4;
         } else {
            var8 = var7;
            var9 = var6;
            var10 = var5;
            var11 = var4;
            if (Intrinsics.b("5", var2.get(var12))) {
               if (!var4) {
                  var16.setSentenceIndex(var0.get(var12) as java.lang.String);
                  var16.setReadSecond(var1.get(var12) as java.lang.String);
                  var16.setPassType("5");
               } else {
                  var19 = new StringBuilder();
                  var19.append(var16.getSentenceIndex());
                  var19.append(',');
                  var19.append(var0.get(var12) as java.lang.String);
                  var16.setSentenceIndex(var19.toString());
                  var var29: java.lang.String = var16.getReadSecond();
                  Intrinsics.d(var29);
                  var16.setReadSecond(java.lang.String.valueOf(java.lang.Long.parseLong(var29) + java.lang.Long.parseLong(var1.get(var12) as java.lang.String)));
               }

               var11 = true;
               var8 = var7;
               var9 = var6;
               var10 = var5;
            }
         }
      } else {
         if (!var7) {
            var18.setSentenceIndex(var0.get(var12) as java.lang.String);
            var18.setReadSecond(var1.get(var12) as java.lang.String);
            var18.setPassType("1");
         } else {
            var19 = new StringBuilder();
            var19.append(var18.getSentenceIndex());
            var19.append(',');
            var19.append(var0.get(var12) as java.lang.String);
            var18.setSentenceIndex(var19.toString());
            var var23: java.lang.String = var18.getReadSecond();
            Intrinsics.d(var23);
            var18.setReadSecond(java.lang.String.valueOf(java.lang.Long.parseLong(var23) + java.lang.Long.parseLong(var1.get(var12) as java.lang.String)));
         }

         var8 = true;
         var9 = var6;
         var10 = var5;
         var11 = var4;
      }

      var12 = var13;
      var7 = var8;
      var6 = var9;
      var5 = var10;
      var4 = var11;
   }

   var var20: ArrayList = new ArrayList();
   if (var7) {
      var20.add(var18);
   }

   if (var6) {
      var20.add(var15);
   }

   if (var5) {
      var20.add(var17);
   }

   if (var4) {
      var20.add(var16);
   }

   setYuSuModels(var20, var3);
}

public fun pauseCountScreenTime() {
   if (com.tpln.enbook.base.global.EnBookTPSKVKt.homeIsInRecommend()) {
      if (mScreenStartTime > 0L) {
         mScreenTotalTime = mScreenTotalTime + (System.currentTimeMillis() - mScreenStartTime);
      }

      var var0: StringBuilder = new StringBuilder();
      var0.append("计时-pauseCountScreenTime-当前总时间:");
      var0.append(mScreenTotalTime);
      var0.append("  毫秒");
      L.e(var0.toString());
      mScreenStartTime = 0L;
   }
}

public fun readIsWord(wordText: String): Boolean {
   Intrinsics.g(var0, "wordText");
   if (TextUtils.isEmpty(var0)) {
      return false;
   } else {
      if (StringsKt.P(StringsKt.Z0(var0).toString(), " ", false, 2, null) || StringsKt.P(StringsKt.Z0(var0).toString(), ",", false, 2, null)) {
         if (StringsKt.D0(var0, new java.lang.String[]{" "}, false, 0, 6, null).size() > 2) {
            return false;
         }

         var var1: Array<Any> = StringsKt.D0(var0, new java.lang.String[]{","}, false, 0, 6, null).toArray(new java.lang.String[0]);
         Intrinsics.e(var1, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         if ((var1 as java.lang.String[]).length > 2) {
            return false;
         }
      }

      return true;
   }
}

public fun resetScreenTime() {
   if (com.tpln.enbook.base.global.EnBookTPSKVKt.homeIsInRecommend()) {
      L.e("计时-resetScreenTime-重置计时");
      mScreenTotalTime = 0L;
      mScreenStartTime = 0L;
   }
}

public fun saveReadLog(readLogModel: ReadLogJson) {
   Intrinsics.g(var0, "readLogModel");
   if (var0.getReadSecond() > 120L) {
      var0.setReadSecond(120L);
   }

   label43:
   if (!TextUtils.isEmpty(var0.getSentenceTime())) {
      label47: {
         var var3: java.lang.String;
         try {
            var3 = var0.getSentenceTime();
         } catch (Exception var6) {
            break label47;
         }

         var var1: Long;
         if (var3 != null) {
            try {
               var1 = java.lang.Long.parseLong(var3);
            } catch (Exception var5) {
               break label47;
            }
         } else {
            var1 = 0L;
         }

         if (var1 <= 1000L) {
            break label43;
         }

         try {
            var0.setSentenceTime(java.lang.String.valueOf(var1 / (long)1000));
            break label43;
         } catch (Exception var4) {
         }
      }

      var0.setSentenceTime("0");
   }

   LogRecordUtil.INSTANCE.log("Enbook-saveReadLog", JsonUtil.INSTANCE.toJson(var0));
   if (!TextUtils.isEmpty(TPSKV.INSTANCE.getEnBookReadLog(TPSKV.INSTANCE))) {
      updateReadLogModel(var0);
   } else {
      setFirstReadLogData(var0);
   }
}

private fun setFirstReadLogData(readLogModel: ReadLogJson) {
   var var2: SimpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
   var var1: TPSKV = TPSKV.INSTANCE;
   var var4: java.lang.String = TPSKV.INSTANCE.getStudentId();
   var var3: java.lang.String = var0.getBookId();
   var var5: StringBuilder = new StringBuilder();
   var5.append(var1.getStudentId());
   var5.append(DateUtil.INSTANCE.systemCurrentTime());
   var1.setEnBookReadLog(
      var1,
      JsonUtil.INSTANCE
         .toJson(
            new ReadLogJson(
               var4,
               var3,
               var5.toString(),
               var0.getReadSentenceNum(),
               var0.getReadSecond(),
               var2.format(new Date()),
               "0",
               var0.getStudentTaskId(),
               var0.getStudentTaskBookId(),
               "0",
               var0.getTaskBookType(),
               var0.getStartReadSentenceIndex(),
               var0.getSkillId(),
               var0.getFunctionType(),
               var0.getTeacherTaskId(),
               var0.getBookBranch(),
               var0.getBookSource(),
               var0.getSentenceIndexs(),
               var0.getSentenceTime(),
               var0.getSentenceModel(),
               var0.getSentenceIndex(),
               com.tpln.enbook.base.global.EnBookTPSKVKt.getBookLevel(var1),
               var0.getFromDataType(),
               var1.getIsCrashCourse()
            )
         )
   );
   var var7: StringBuilder = new StringBuilder();
   var7.append("setFirstReadLogData getReadLog:");
   var7.append(var1.getEnBookReadLog(var1));
   L.e(var7.toString());
}

private fun setYuSuModels(yuSuModels: ArrayList<YuSuModel>, model: ReadLogJson) {
   var var2: Boolean;
   if (var0 != null && !var0.isEmpty()) {
      var2 = false;
   } else {
      var2 = true;
   }

   if (!var2 && !TextUtils.isEmpty(var1.getBookId())) {
      var var3: StringBuilder = new StringBuilder();
      var3.append("yuSuModels:");
      var3.append(JsonUtil.INSTANCE.toJson(var0));
      L.e(var3.toString());
      new EnBookViewModel(null, 1, null).getClassificationInsert(java.lang.String.valueOf(var1.getBookId()), var1.getFunctionType(), var0);
   }
}

public fun startCountScreenTime() {
   if (com.tpln.enbook.base.global.EnBookTPSKVKt.homeIsInRecommend()) {
      var var0: StringBuilder = new StringBuilder();
      var0.append("计时-startCountScreenTime:");
      var0.append(System.currentTimeMillis());
      L.e(var0.toString());
      mScreenStartTime = System.currentTimeMillis();
   }
}

public fun testNetwork(urlPath: String, callBack: ((String?, Int) -> Unit)?) {
   Intrinsics.g(var0, "urlPath");
   var var2: java.lang.String = var0;
   if (!StringsKt.K(var0, "http", false, 2, null)) {
      var var3: java.lang.String = NetworkExtsKt.getDomain$default(null, 1, null);
      var2 = var3;
      if (!StringsKt.t(var3, "/", false, 2, null)) {
         var var6: StringBuilder = new StringBuilder();
         var6.append(var3);
         var6.append('/');
         var2 = var6.toString();
      }

      var3 = var0;
      if (StringsKt.K(var0, "/", false, 2, null)) {
         var3 = var0.substring(1);
         Intrinsics.f(var3, "this as java.lang.String).substring(startIndex)");
      }

      NetDetectionUtilKt.isFinishUpload();
      var var4: StringBuilder = new StringBuilder();
      var4.append(var2);
      var4.append(var3);
      var2 = var4.toString();
   }

   NetDetectionUtilKt.netDetectionTask$default(var2, false, null, new TaskCallBack(var1) {
      final Function2<java.lang.String, Integer, Unit> $callBack;

      {
         this.$callBack = var1;
      }

      public void onFailed(@Nullable Exception var1) {
         if (this.$callBack != null) {
            this.$callBack.invoke(null, -1);
         }
      }

      public void onFinish(@Nullable java.lang.String var1) {
         if (this.$callBack != null) {
            this.$callBack.invoke(var1, 1);
         }
      }

      public void onGetOSSTokenStatus(@Nullable java.lang.Boolean var1) {
      }

      public void onUpdated(@Nullable java.lang.String var1) {
         if (this.$callBack != null) {
            this.$callBack.invoke(var1, 0);
         }
      }

      public void onUploadStatus(@Nullable java.lang.Boolean var1) {
      }
   }, 6, null);
}

@JvmSynthetic
fun `testNetwork$default`(var0: java.lang.String, var1: Function2, var2: Int, var3: Any) {
   if ((var2 and 2) != 0) {
      var1 = null;
   }

   testNetwork(var0, var1);
}

private fun updateReadLogModel(readLogJson: ReadLogJson) {
   var var6: JsonUtil = JsonUtil.INSTANCE;
   var var4: TPSKV = TPSKV.INSTANCE;
   var var5: ReadLogJson = JsonUtil.INSTANCE.fromJson(TPSKV.INSTANCE.getEnBookReadLog(TPSKV.INSTANCE), ReadLogJson.class) as ReadLogJson;
   if (var5 != null) {
      var5.setFunctionType(var0.getFunctionType());
      var5.setReadSentenceNum(var0.getReadSentenceNum());
      var5.setReadSecond(var5.getReadSecond() + var0.getReadSecond());
      var5.setReadTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
      var5.setTaskBookType(var0.getTaskBookType());
      if (!TextUtils.isEmpty(var0.getSentenceIndexs())) {
         var var2: StringBuilder = new StringBuilder();
         var2.append(var5.getSentenceIndexs());
         var2.append(var0.getSentenceIndexs());
         var5.setSentenceIndexs(var2.toString());
      }

      var var9: java.lang.String;
      if (TextUtils.isEmpty(var0.getSentenceTime())) {
         var9 = "";
      } else {
         var var10: StringBuilder = new StringBuilder();
         var10.append(var5.getSentenceTime());
         var10.append(',');
         var10.append(var0.getSentenceTime());
         var9 = var10.toString();
      }

      var5.setSentenceTime(var9);
      if (TextUtils.isEmpty(var0.getSentenceModel())) {
         var9 = "";
      } else {
         var var12: StringBuilder = new StringBuilder();
         var12.append(var5.getSentenceModel());
         var12.append(',');
         var12.append(var0.getSentenceModel());
         var9 = var12.toString();
      }

      var5.setSentenceModel(var9);
      var var7: java.lang.String;
      if (TextUtils.isEmpty(var0.getSentenceIndex())) {
         var7 = "";
      } else {
         var var13: StringBuilder = new StringBuilder();
         var13.append(var5.getSentenceIndex());
         var13.append(',');
         var13.append(var0.getSentenceIndex());
         var7 = var13.toString();
      }

      var5.setSentenceIndex(var7);
   }

   var4.setEnBookReadLog(var4, var6.toJson(var5));
   var var8: StringBuilder = new StringBuilder();
   var8.append("updateReadLogModel getReadLog: ");
   var8.append(var4.getEnBookReadLog(var4));
   L.e(var8.toString());
}

public fun uploadingDataFail() {
   com.tpln.enbook.base.global.EnBookConstantsKt.setEnBookLogUploading(false);
   var var0: TPSKV = TPSKV.INSTANCE;
   if (!TextUtils.isEmpty(TPSKV.INSTANCE.getEnBookReadLog(TPSKV.INSTANCE))) {
      var var1: ReadLogJson = JsonUtil.INSTANCE.fromJson(com.tpln.enbook.base.global.EnBookTPSKVKt.getEnBookBackupData(var0), ReadLogJson.class) as ReadLogJson;
      if (var1 != null) {
         updateReadLogModel(var1);
      }
   } else {
      var0.setEnBookReadLog(var0, com.tpln.enbook.base.global.EnBookTPSKVKt.getEnBookBackupData(var0));
   }
}

