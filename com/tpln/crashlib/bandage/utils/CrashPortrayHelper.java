package com.tpln.crashlib.bandage.utils

import android.app.Application
import android.util.Log
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.ResourceUtils
import com.tpln.crashlib.bandage.CrashTPSKVExtKt
import com.tpln.crashlib.bandage.IApp
import com.tpln.crashlib.bandage.entity.CrashClassBean
import java.io.File
import java.text.SimpleDateFormat
import java.util.HashMap
import java.util.Locale
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable
import org.json.JSONObject

object CrashPortrayHelper private constructor() {
   @JvmStatic
   public CrashPortrayHelper INSTANCE = new CrashPortrayHelper();

   private final lateinit var actionImpl: IApp
   private final lateinit var application: Application
   private final var crashPortrayConfig: MutableMap<String, List<CrashClassBean>> = new HashMap()


   private fun getNthDotIndex(input: String, n: Int): Int {
      var var6: Int = var1.length();
      var var4: Int = 0;
      var var5: Int = 0;

      while (var4 < var6) {
         var var3: Int = var5;
         if (var1.charAt(var4) == '.') {
            var3 = ++var5;
            if (var5 == var2) {
               return var4;
            }
         }

         var4++;
         var5 = var3;
      }

      return -1;
   }

   private fun getTruncateIndex(track: String): Int {
      var var2: Byte;
      if (StringsKt.K(var1, "test.logan.dianping.com.logan", false, 2, null)) {
         var2 = 5;
      } else if (!StringsKt.K(var1, "com.article.top.praxis", false, 2, null)
         && !StringsKt.K(var1, "com.reading.win.challenge", false, 2, null)
         && !StringsKt.K(var1, "com.reading.win.main", false, 2, null)) {
         var2 = 3;
      } else {
         var2 = 4;
      }

      return this.getNthDotIndex(var1, var2);
   }

   private fun reportData() {
      BuildersKt.d(CoroutineScopeKt.a(Dispatchers.b()), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         {
            super(2, var1);
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            IntrinsicsKt.d();
            if (this.label == 0) {
               ResultKt.b(var1);

               var var10000: Exception;
               label48: {
                  var var5: TPSKV;
                  var var6: java.lang.String;
                  try {
                     var5 = TPSKV.INSTANCE;
                     var6 = CrashTPSKVExtKt.getLazyReportData(TPSKV.INSTANCE);
                  } catch (Exception var9) {
                     var10000 = var9;
                     break label48;
                  }

                  var var2: Boolean;
                  label37: {
                     label36: {
                        if (var6 != null) {
                           try {
                              if (var6.length() != 0) {
                                 break label36;
                              }
                           } catch (Exception var8) {
                              var10000 = var8;
                              break label48;
                           }
                        }

                        var2 = true;
                        break label37;
                     }

                     var2 = false;
                  }

                  if (var2) {
                     return Unit.a;
                  }

                  try {
                     var1 = new JSONObject(var6);
                     CrashNetUtilKt.uploadCrashLog(CrashTPSKVExtKt.getCrashFilepath(var5), AppManagerKt.getTPVersionCode(), var1.getLong("reportTime"));
                     CrashNetUtilKt.crashReport(var1);
                     CrashTPSKVExtKt.removeLazyReportData(var5);
                     CrashTPSKVExtKt.setCrashFilepath(var5, "");
                     return Unit.a;
                  } catch (Exception var7) {
                     var10000 = var7;
                  }
               }

               var10000.printStackTrace();
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }, 3, null);
   }

   public fun addBandageException(throwableName: String, classList: List<CrashClassBean>) {
      Intrinsics.g(var1, "throwableName");
      Intrinsics.g(var2, "classList");
      crashPortrayConfig.put(var1, var2);
   }

   public fun getBandageList() {
      CrashNetUtilKt.getBandageListFromNet();
   }

   public fun init(application: Application, actionImpl: IApp) {
      Intrinsics.g(var1, "application");
      Intrinsics.g(var2, "actionImpl");
      application = var1;
      actionImpl = var2;
      crashPortrayConfig = CrashTPSKVExtKt.getCrashData(TPSKV.INSTANCE);
      this.reportData();
   }

   public fun needBandage(throwable: Throwable, crashFilePath: String): Boolean {
      Intrinsics.g(var1, "throwable");
      Intrinsics.g(var2, "crashFilePath");
      var var19: java.lang.String = var1.getClass().getSimpleName();
      var var13: java.util.List;
      if (crashPortrayConfig.isEmpty() xor true) {
         var13 = crashPortrayConfig.get(var19);
      } else {
         var13 = null;
      }

      var var12: java.util.List = CollectionsKt.n(
         new java.lang.String[]{
            "com.tpln",
            "com.readapp",
            "com.tope365",
            "com.article",
            "com.bigkoo.pickerview",
            "com.tope.db",
            "com.qihoo360",
            "com.android.alarmclock",
            "test.logan.dianping",
            "com.reading.win"
         }
      );
      var var20: Array<StackTraceElement> = var1.getStackTrace();
      Intrinsics.f(var20, "throwable.stackTrace");
      var var7: Int = var20.length;
      var var15: java.lang.String = "";
      var var14: java.lang.String = "";
      var var4: Int = 0;
      var var3: Boolean = false;
      var var8: Boolean = false;

      var var5: Int;
      var var9: Boolean;
      var var16: java.lang.String;
      var var17: java.lang.String;
      while (true) {
         var5 = var3;
         var9 = var8;
         var16 = var15;
         var17 = var14;
         if (var4 >= var7) {
            break;
         }

         var var18: java.lang.String = var20[var4].toString();
         Intrinsics.f(var18, "element.toString()");
         if (!var3) {
            label153: {
               if (var12 is java.util.Collection && var12.isEmpty()) {
                  var36 = var12;
               } else {
                  var var39: java.util.Iterator = var12.iterator();

                  while (true) {
                     var36 = var12;
                     if (!var39.hasNext()) {
                        break;
                     }

                     if (StringsKt.K(var18, var39.next() as java.lang.String, false, 2, null)) {
                        var5 = (boolean)1;
                        var36 = var12;
                        break label153;
                     }
                  }
               }

               var5 = (boolean)0;
            }

            if (var5) {
               var5 = this.getTruncateIndex(var18);
               var12 = var36;
               if (var5 > 0) {
                  var14 = var18.substring(0, StringsKt.b0(var18, '.', var5, false, 4, null));
                  Intrinsics.f(var14, "this as java.lang.String…ing(startIndex, endIndex)");
                  var15 = var18;
                  var3 = true;
                  var12 = var36;
               }
            } else {
               var12 = var36;
            }
         }

         var var26: Boolean;
         if (var13 != null && !var13.isEmpty()) {
            var26 = 0;
         } else {
            var26 = 1;
         }

         if (!var26) {
            var26 = var13.size();

            for (int var6 = 0; var6 < var26; var6++) {
               var var38: CrashClassBean = var13.get(var6) as CrashClassBean;
               if (StringsKt.P(var18, var38.getClassName(), false, 2, null)) {
                  if (var38.getClearCache()) {
                     if (actionImpl == null) {
                        Intrinsics.x("actionImpl");
                        throw null;
                     }

                     if (application == null) {
                        Intrinsics.x("application");
                        throw null;
                     }

                     actionImpl.cleanCache(application, var38.getCachePath());
                  }

                  if (var38.getClosePage()) {
                     if (actionImpl == null) {
                        Intrinsics.x("actionImpl");
                        throw null;
                     }

                     actionImpl.finishCurrentPage();
                  }

                  var var28: Boolean;
                  if (var38.getToastContent().length() > 0) {
                     var28 = true;
                  } else {
                     var28 = false;
                  }

                  if (var28) {
                     if (actionImpl == null) {
                        Intrinsics.x("actionImpl");
                        throw null;
                     }

                     if (application == null) {
                        Intrinsics.x("application");
                        throw null;
                     }

                     actionImpl.showToast(application, var38.getToastContent());
                  }

                  var8 = true;
                  break;
               }
            }

            Log.e("shuju,match", java.lang.String.valueOf(var8));
            var9 = var8;
            if (var8) {
               var5 = var3;
               var9 = var8;
               var16 = var15;
               var17 = var14;
               break;
            }
         } else {
            var9 = var8;
         }

         var4++;
         var8 = var9;
      }

      var var30: TPSKV = TPSKV.INSTANCE;
      var var31: java.lang.String = TPSKV.INSTANCE.getProductType();
      var var10: Long = System.currentTimeMillis();
      var var46: SimpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
      var var32: SimpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.CHINA);
      if (application != null) {
         var15 = ResourceUtils.getString(application.getApplicationInfo().labelRes);
         var var21: StringBuilder = new StringBuilder();
         var21.append("https://tope-logan.tope365.com/crashLog/");
         if (application != null) {
            var21.append(application.getPackageName());
            var21.append('/');
            var21.append(AppManagerKt.getTPVersionCode());
            var21.append('/');
            var21.append(var30.getStudentId());
            var21.append('/');
            var21.append(var46.format(java.lang.Long.valueOf(var10)));
            var21.append('/');
            var21.append(var32.format(java.lang.Long.valueOf(var10)));
            var21.append('/');
            var21.append(new File(var2).getName());
            var14 = var21.toString();
            var var47: JSONObject = new JSONObject();
            if (var5) {
               var47.put("packageName", var17);
            } else {
               if (application == null) {
                  Intrinsics.x("application");
                  throw null;
               }

               var47.put("packageName", application.getPackageName());
            }

            var47.put("appId", CrashNetUtilKt.getAppId());
            var47.put("appName", var15);
            var47.put("exceptionName", var19);
            var47.put("className", var16);
            var47.put("channel", AppManagerKt.getChannel());
            var47.put("versionType", var31);
            var47.put("version", AppManagerKt.getTPVersionCode());
            var47.put("reportTime", var10);
            var var22: java.lang.String = var1.getMessage();
            if (var22 == null) {
               var22 = "";
            }

            var47.put("exceptionMsg", var22);
            var47.put("exceptionStack", var14);
            if (var9) {
               CrashNetUtilKt.uploadCrashLog(var2, AppManagerKt.getTPVersionCode(), var10);
               CrashNetUtilKt.crashReport(var47);
               return true;
            } else {
               var var23: java.lang.String = var47.toString();
               Intrinsics.f(var23, "jsonObj.toString()");
               CrashTPSKVExtKt.setLazyReportData(var30, var23);
               CrashTPSKVExtKt.setCrashFilepath(var30, var2);
               return false;
            }
         } else {
            Intrinsics.x("application");
            throw null;
         }
      } else {
         Intrinsics.x("application");
         throw null;
      }
   }

   public fun setBandageExceptions(crashPortrays: MutableMap<String, List<CrashClassBean>>) {
      Intrinsics.g(var1, "crashPortrays");
      crashPortrayConfig = var1;
   }
}
