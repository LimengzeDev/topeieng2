package com.tpln.module.start.utils

import android.content.Context
import android.text.TextUtils
import com.readapp.basecommon.commonutils.cache.MMKVUtil
import com.readapp.bean.LoginModel
import com.tencent.mmkv.MMKV
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tpln.core.share.AppInfo
import com.tpln.core.share.ShareBean
import com.tpln.core.share.TplnShareUtils
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.L
import com.tpln.core.utils.MD5Utils
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.module.exts.TpskvSpExtKt
import kotlin.jvm.internal.Intrinsics
import org.json.JSONObject

public const val TEXTWIN: String = "textWin"

public fun clearShareToken() {
   TplnShareUtils.updateData$default(TplnShareUtils.INSTANCE, null, null, null, null, null, "", null, null, false, 479, null);
}

private fun convertMMKVValue(value: Any?, defaultMMKV: MMKV?, key: Any) {
   if (var0 is Integer) {
      if (var1 != null) {
         var1.encode(var2.toString(), (var0 as java.lang.Number).intValue());
      }
   } else if (var0 is java.lang.Long) {
      if (var1 != null) {
         var1.encode(var2.toString(), (var0 as java.lang.Number).longValue());
      }
   } else if (var0 is java.lang.Float) {
      if (var1 != null) {
         var1.encode(var2.toString(), (var0 as java.lang.Number).floatValue());
      }
   } else if (var0 is java.lang.Double) {
      if (var1 != null) {
         var1.encode(var2.toString(), (int)(var0 as java.lang.Number).doubleValue());
      }
   } else if (var0 is java.lang.Boolean) {
      if (var1 != null) {
         var1.encode(var2.toString(), var0 as java.lang.Boolean);
      }
   } else if (var0 is java.lang.String) {
      if (var1 != null) {
         var1.encode(var2.toString(), var0 as java.lang.String);
      }
   } else if (var0 is byte[] && var1 != null) {
      var1.encode(var2.toString(), var0 as byte[]);
   }
}

public fun getShareDesktopInit(): Boolean {
   var var2: ShareBean = TplnShareUtils.INSTANCE.queryData(false);
   if (var2 != null) {
      var var0: JSONObject = new JSONObject(var2.getExtraJson());
      var var1: StringBuilder = new StringBuilder();
      var1.append("getShareDesktopInit from content provider \n:");
      var1.append(var2.getExtraJson());
      L.d(var1.toString());
      if (var0.has("is_init")) {
         var1 = new StringBuilder();
         var1.append("getShareDesktopInit from content provider \n:");
         var1.append(var0.optBoolean("is_init"));
         L.d(var1.toString());
         return var0.optBoolean("is_init", false);
      }
   }

   return false;
}

public fun getShareExtraJsonMap(): Map<*, *>? {
   var var5: ShareBean = TplnShareUtils.INSTANCE.queryData(false);
   if (var5 != null) {
      var var4: java.lang.String = var5.getExtraJson();
      var var0: Boolean = false;
      if (var4 != null) {
         var var1: Boolean;
         if (var4.length() > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         var0 = false;
         if (var1) {
            var0 = true;
         }
      }

      if (var0) {
         var var7: StringBuilder = new StringBuilder();
         var7.append("getShareAppInfo from content provider \n:");
         var7.append(var5.getExtraJson());
         L.d(var7.toString());
         var var6: java.lang.String = var5.getExtraJson();
         if (var6 != null) {
            return JsonUtil.INSTANCE.fromJson(var6, java.util.Map.class) as java.util.Map<?, ?>;
         }
      }
   }

   return null;
}

public fun getShareLoginName(): String? {
   var var1: ShareBean = TplnShareUtils.INSTANCE.queryData(false);
   if (var1 != null) {
      var var0: StringBuilder = new StringBuilder();
      var0.append("getShareLoginName from content provider \n:");
      var0.append(var1.getLoginName());
      L.d(var0.toString());
      return var1.getLoginName();
   } else {
      return null;
   }
}

public fun getSharePwd(): String? {
   var var0: ShareBean = TplnShareUtils.INSTANCE.queryData(false);
   if (var0 != null) {
      var var1: StringBuilder = new StringBuilder();
      var1.append("getSharePwd from content provider \n:");
      var1.append(var0.getPwd());
      L.d(var1.toString());
      return var0.getPwd();
   } else {
      return null;
   }
}

public fun getShareSelectAppInfo(): String? {
   var var5: ShareBean = TplnShareUtils.INSTANCE.queryData(false);
   if (var5 != null) {
      var var4: java.lang.String = var5.getApplicationItem();
      var var0: Boolean = false;
      if (var4 != null) {
         var var1: Boolean;
         if (var4.length() > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         var0 = false;
         if (var1) {
            var0 = true;
         }
      }

      if (var0) {
         var var8: StringBuilder = new StringBuilder();
         var8.append("getShareAppInfo from content provider \n:");
         var8.append(var5.getApplicationItem());
         L.d(var8.toString());
         return var5.getApplicationItem();
      }
   }

   var var6: java.lang.String = TpskvSpExtKt.getAppInfoFromOtherApp(TPSKV.INSTANCE);
   var var7: StringBuilder = new StringBuilder();
   var7.append("getShareAppInfo from intent \n:");
   var7.append(var6);
   L.d(var7.toString());
   return var6;
}

public fun getShareToken(): String? {
   var var6: ShareBean = TplnShareUtils.INSTANCE.queryData(false);
   if (var6 != null) {
      var var4: Boolean;
      label29: {
         var var3: java.lang.String = var6.getToken();
         if (var3 != null) {
            if (var3.length() > 0) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               var4 = true;
               break label29;
            }
         }

         var4 = false;
      }

      if (var4) {
         var var9: StringBuilder = new StringBuilder();
         var9.append("getShareToken from content provider \n:");
         var9.append(var6.getToken());
         L.d(var9.toString());
         return var6.getToken();
      }
   }

   var var7: java.lang.String = TpskvSpExtKt.getTokenFromOtherApp(TPSKV.INSTANCE);
   var var8: StringBuilder = new StringBuilder();
   var8.append("getShareLoginInfo from intent \n:");
   var8.append(var7);
   L.d(var8.toString());
   var var5: Boolean = false;
   if (var7.length() == 0) {
      var5 = true;
   }

   if (var5) {
      var7 = null;
   }

   return var7;
}

public fun jumpFromChinese(): Boolean {
   var var1: ShareBean = TplnShareUtils.INSTANCE.queryData(false);
   if (var1 != null) {
      var var2: AppInfo = var1.getAppInfo();
      var var3: Int;
      if (var2 != null) {
         var3 = var2.getAppId();
      } else {
         var3 = null;
      }

      var var0: Boolean = Intrinsics.b(var3, 2);
      var var4: StringBuilder = new StringBuilder();
      var4.append("jumpFromChinese from content provider \n:");
      var4.append(var0);
      L.d(var4.toString());
      return var0;
   } else {
      return false;
   }
}

public fun ShareBean.printFormat() {
   Intrinsics.g(var0, "<this>");
   var var1: StringBuilder = new StringBuilder();
   var1.append("loginInfo:");
   var1.append(var0.getLoginInfo());
   L.e(var1.toString());
   var1 = new StringBuilder();
   var1.append("appInfo:");
   var1.append(var0.getAppInfo());
   L.e(var1.toString());
   var1 = new StringBuilder();
   var1.append("loginName:");
   var1.append(var0.getLoginName());
   L.e(var1.toString());
   var1 = new StringBuilder();
   var1.append("pwd:");
   var1.append(var0.getPwd());
   L.e(var1.toString());
   var1 = new StringBuilder();
   var1.append("token:");
   var1.append(var0.getToken());
   L.e(var1.toString());
   var1 = new StringBuilder();
   var1.append("imei:");
   var1.append(var0.getImei());
   L.e(var1.toString());
   var1 = new StringBuilder();
   var1.append("appInfo:");
   var1.append(var0.getAppInfo());
   L.e(var1.toString());
   var1 = new StringBuilder();
   var1.append("extraJson:");
   var1.append(var0.getExtraJson());
   L.e(var1.toString());
}

public fun setShareDesktopInit(desktopInit: Boolean) {
   var var4: TplnShareUtils = TplnShareUtils.INSTANCE;
   var var1: Boolean = false;
   var var2: ShareBean = TplnShareUtils.INSTANCE.queryData(false);
   if (var2 != null) {
      var var10000: Exception;
      label59: {
         var var3: java.lang.String;
         try {
            var3 = var2.getExtraJson();
         } catch (Exception var10) {
            var10000 = var10;
            break label59;
         }

         label51: {
            if (var3 != null) {
               try {
                  if (var3.length() != 0) {
                     break label51;
                  }
               } catch (Exception var9) {
                  var10000 = var9;
                  break label59;
               }
            }

            var1 = true;
         }

         var var11: java.lang.String;
         if (var1) {
            var11 = "{}";
         } else {
            try {
               var11 = var2.getExtraJson();
            } catch (Exception var8) {
               var10000 = var8;
               break label59;
            }
         }

         var var12: JSONObject;
         if (var11 != null) {
            try {
               var14 = new JSONObject(var11);
            } catch (Exception var7) {
               var10000 = var7;
               break label59;
            }

            var12 = var14;
         } else {
            try {
               var12 = new JSONObject();
            } catch (Exception var6) {
               var10000 = var6;
               break label59;
            }
         }

         try {
            var12.put("is_init", var0);
            TplnShareUtils.updateData$default(var4, null, null, null, null, null, null, null, var12.toString(), false, 383, null);
            return;
         } catch (Exception var5) {
            var10000 = var5;
         }
      }

      var10000.printStackTrace();
   }
}

public fun toIChinese(context: Context?, isLauncher: Boolean, isJump: Boolean, openPage: Int): Boolean {
   var var5: ShareBean = new ShareBean(0L, null, null, null, null, null, null, null, null, null, 1023, null);
   var var4: TPSKV = TPSKV.INSTANCE;
   var5.setLoginInfo(TPSKV.INSTANCE.getLoginInfo());
   var var6: AppInfo = new AppInfo(0, null, null, null, 15, null);
   var6.setAppId(1);
   var var7: JSONObject = new JSONObject();
   var7.put("token", var4.getToken());
   var7.put("path", "iChinese_Main");
   var7.put("studentId", MMKVUtil.get("userNewChineseStudentId", ""));
   var7.put("engStudentId", var4.getStudentId());
   var7.put("chiStudentId", MMKVUtil.get("userNewChineseStudentId", ""));
   var7.put("openPageEng", var3);
   var7.put("openPage", var3);
   var7.put("isChild", var4.getIsChild());
   var7.put("IMEI", var4.getImei());
   var7.put("birthday", var4.getBirthday());
   var7.put("username", var4.getLoginName());
   var7.put("loginPwd", MD5Utils.MD5(var4.getPassword()));
   var7.put("tps_password", var4.getPassword());
   var7.put("studentName", var4.getStudentName());
   var7.put("studentAvatar", var4.getPortraitUrl());
   var7.put("mobile", var4.getMobile());
   var7.put("region", var4.getArea());
   var7.put("gender", var4.getGender());
   var7.put("eClassId", var4.getClassId());
   var7.put("readModelEng", var4.getReadModel());
   var7.put("systemLoginName", var4.getSystemLoginName());
   if (var3 == 4) {
      var7.put("videoId", TPSKVExtKt.getVideId(var4));
   }

   if (var1) {
      var7.put("isLauncher", true);
   }

   var6.setExtraJson(var7.toString());
   var5.setAppInfo(var6);
   var5.setPwd(var4.getPassword());
   var5.setLoginName(var4.getLoginName());
   var5.setToken(var4.getToken());
   var5.setImei(var4.getImei());
   var5.setPadType(var5.getPadType());
   if (var0 != null) {
      var1 = toOtherApp(var0, "textWin", var5, var2);
   } else {
      var1 = false;
   }

   return var1;
}

@JvmOverloads
public fun toOtherApp(context: Context, appType: String, shareBean: ShareBean?, isJump: Boolean): Boolean {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: aload 0
   // 001: ldc_w "context"
   // 004: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 007: aload 1
   // 008: ldc_w "appType"
   // 00b: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 00e: bipush 0
   // 00f: istore 5
   // 011: aload 2
   // 012: ifnonnull 017
   // 015: bipush 0
   // 016: ireturn
   // 017: aload 1
   // 018: invokevirtual java/lang/String.hashCode ()I
   // 01b: lookupswitch 57 6 -1627612729 300 -1417845905 276 -1266394726 228 3143044 156 728017632 108 1080396390 60
   // 054: goto 18f
   // 057: aload 1
   // 058: ldc_w "readWin"
   // 05b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 05e: ifne 064
   // 061: goto 18f
   // 064: aload 0
   // 065: getstatic com/tpln/core/R$string.package_name_reading_win I
   // 068: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 06b: astore 1
   // 06c: aload 1
   // 06d: ldc_w "context.getString(R.stri…package_name_reading_win)"
   // 070: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 073: aload 0
   // 074: getstatic com/tpln/core/R$string.appbridge_readwin I
   // 077: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 07a: astore 6
   // 07c: aload 6
   // 07e: ldc_w "context.getString(R.string.appbridge_readwin)"
   // 081: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 084: goto 1c7
   // 087: aload 1
   // 088: ldc_w "iChongci"
   // 08b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 08e: ifne 094
   // 091: goto 18f
   // 094: aload 0
   // 095: getstatic com/tpln/core/R$string.package_name_ichongci I
   // 098: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 09b: astore 1
   // 09c: aload 1
   // 09d: ldc_w "context.getString(R.string.package_name_ichongci)"
   // 0a0: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 0a3: aload 0
   // 0a4: getstatic com/tpln/core/R$string.appbridge_ichongci I
   // 0a7: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 0aa: astore 6
   // 0ac: aload 6
   // 0ae: ldc_w "context.getString(R.string.appbridge_ichongci)"
   // 0b1: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 0b4: goto 1c7
   // 0b7: aload 1
   // 0b8: ldc_w "film"
   // 0bb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 0be: ifne 0c4
   // 0c1: goto 18f
   // 0c4: invokestatic com/tpln/core/utils/AppManagerKt.getDebugConfig ()Z
   // 0c7: ifeq 0dc
   // 0ca: aload 0
   // 0cb: getstatic com/tpln/core/R$string.package_name_filmtest_client I
   // 0ce: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 0d1: astore 1
   // 0d2: aload 1
   // 0d3: ldc_w "{\n                contex…est_client)\n            }"
   // 0d6: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 0d9: goto 0eb
   // 0dc: aload 0
   // 0dd: getstatic com/tpln/core/R$string.package_name_film_client I
   // 0e0: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 0e3: astore 1
   // 0e4: aload 1
   // 0e5: ldc_w "{\n                contex…ilm_client)\n            }"
   // 0e8: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 0eb: aload 0
   // 0ec: getstatic com/tpln/core/R$string.appbridge_film I
   // 0ef: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 0f2: astore 6
   // 0f4: aload 6
   // 0f6: ldc_w "context.getString(R.string.appbridge_film)"
   // 0f9: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 0fc: goto 1c7
   // 0ff: aload 1
   // 100: ldc_w "french"
   // 103: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 106: ifne 10c
   // 109: goto 18f
   // 10c: aload 0
   // 10d: getstatic com/tpln/core/R$string.package_name_readapp_client_french I
   // 110: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 113: astore 1
   // 114: aload 1
   // 115: ldc_w "context.getString(R.stri…me_readapp_client_french)"
   // 118: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 11b: aload 0
   // 11c: getstatic com/tpln/core/R$string.appbridge_eng I
   // 11f: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 122: astore 6
   // 124: aload 6
   // 126: ldc_w "context.getString(R.string.appbridge_eng)"
   // 129: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 12c: goto 1c7
   // 12f: aload 1
   // 130: ldc "textWin"
   // 132: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 135: ifne 13b
   // 138: goto 18f
   // 13b: ldc_w "com.tpln.ichinese"
   // 13e: astore 1
   // 13f: ldc_w "com.tpln.ichinese.WelcomeActivity"
   // 142: astore 6
   // 144: goto 1c7
   // 147: aload 1
   // 148: ldc_w "iEnglish"
   // 14b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 14e: ifne 154
   // 151: goto 18f
   // 154: invokestatic com/tpln/core/utils/AppManagerKt.getDebugConfig ()Z
   // 157: ifeq 16c
   // 15a: aload 0
   // 15b: getstatic com/tpln/core/R$string.package_name_readapptest_client I
   // 15e: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 161: astore 1
   // 162: aload 1
   // 163: ldc_w "{\n                contex…est_client)\n            }"
   // 166: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 169: goto 17b
   // 16c: aload 0
   // 16d: getstatic com/tpln/core/R$string.package_name_readapp_client I
   // 170: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 173: astore 1
   // 174: aload 1
   // 175: ldc_w "{\n                contex…app_client)\n            }"
   // 178: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 17b: aload 0
   // 17c: getstatic com/tpln/core/R$string.appbridge_eng I
   // 17f: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 182: astore 6
   // 184: aload 6
   // 186: ldc_w "context.getString(R.string.appbridge_eng)"
   // 189: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 18c: goto 1c7
   // 18f: invokestatic com/tpln/core/utils/AppManagerKt.getDebugConfig ()Z
   // 192: ifeq 1a7
   // 195: aload 0
   // 196: getstatic com/tpln/core/R$string.package_name_readapptest_client I
   // 199: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 19c: astore 1
   // 19d: aload 1
   // 19e: ldc_w "{\n                contex…est_client)\n            }"
   // 1a1: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 1a4: goto 1b6
   // 1a7: aload 0
   // 1a8: getstatic com/tpln/core/R$string.package_name_readapp_client I
   // 1ab: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 1ae: astore 1
   // 1af: aload 1
   // 1b0: ldc_w "{\n                contex…app_client)\n            }"
   // 1b3: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 1b6: aload 0
   // 1b7: getstatic com/tpln/core/R$string.appbridge_eng I
   // 1ba: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 1bd: astore 6
   // 1bf: aload 6
   // 1c1: ldc_w "context.getString(R.string.appbridge_eng)"
   // 1c4: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 1c7: getstatic com/tpln/core/share/TplnShareUtils.INSTANCE Lcom/tpln/core/share/TplnShareUtils;
   // 1ca: aload 2
   // 1cb: invokevirtual com/tpln/core/share/ShareBean.getLoginInfo ()Ljava/lang/String;
   // 1ce: aload 2
   // 1cf: invokevirtual com/tpln/core/share/ShareBean.getAppInfo ()Lcom/tpln/core/share/AppInfo;
   // 1d2: aconst_null
   // 1d3: aload 2
   // 1d4: invokevirtual com/tpln/core/share/ShareBean.getPwd ()Ljava/lang/String;
   // 1d7: aload 2
   // 1d8: invokevirtual com/tpln/core/share/ShareBean.getLoginName ()Ljava/lang/String;
   // 1db: aload 2
   // 1dc: invokevirtual com/tpln/core/share/ShareBean.getToken ()Ljava/lang/String;
   // 1df: aload 2
   // 1e0: invokevirtual com/tpln/core/share/ShareBean.getImei ()Ljava/lang/String;
   // 1e3: aconst_null
   // 1e4: bipush 0
   // 1e5: sipush 388
   // 1e8: aconst_null
   // 1e9: invokestatic com/tpln/core/share/TplnShareUtils.updateData$default (Lcom/tpln/core/share/TplnShareUtils;Ljava/lang/String;Lcom/tpln/core/share/AppInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)I
   // 1ec: pop
   // 1ed: getstatic android/os/Build$VERSION.SDK_INT I
   // 1f0: bipush 29
   // 1f2: if_icmpge 321
   // 1f5: new java/lang/StringBuilder
   // 1f8: astore 7
   // 1fa: aload 7
   // 1fc: invokespecial java/lang/StringBuilder.<init> ()V
   // 1ff: aload 7
   // 201: invokestatic com/tpln/core/base/constants/ConstantsKt.getEnvPath ()Ljava/lang/String;
   // 204: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 207: pop
   // 208: aload 7
   // 20a: ldc_w "appBridge/mmkv"
   // 20d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 210: pop
   // 211: aload 7
   // 213: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 216: astore 7
   // 218: new java/io/File
   // 21b: astore 8
   // 21d: aload 8
   // 21f: aload 7
   // 221: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 224: aload 8
   // 226: invokevirtual java/io/File.exists ()Z
   // 229: ifne 23e
   // 22c: new java/io/File
   // 22f: astore 8
   // 231: aload 8
   // 233: aload 7
   // 235: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 238: aload 8
   // 23a: invokevirtual java/io/File.mkdirs ()Z
   // 23d: pop
   // 23e: aload 7
   // 240: invokestatic com/tencent/mmkv/MMKV.initialize (Ljava/lang/String;)Ljava/lang/String;
   // 243: pop
   // 244: ldc_w "appBridge"
   // 247: bipush 2
   // 248: invokestatic com/tencent/mmkv/MMKV.mmkvWithID (Ljava/lang/String;I)Lcom/tencent/mmkv/MMKV;
   // 24b: astore 7
   // 24d: aload 2
   // 24e: invokevirtual com/tpln/core/share/ShareBean.getAppInfo ()Lcom/tpln/core/share/AppInfo;
   // 251: astore 8
   // 253: aload 8
   // 255: ifnull 2c3
   // 258: aload 8
   // 25a: invokevirtual com/tpln/core/share/AppInfo.getExtraJson ()Ljava/lang/String;
   // 25d: astore 8
   // 25f: aload 8
   // 261: ifnull 2c3
   // 264: getstatic com/tpln/core/utils/gson/JsonUtil.INSTANCE Lcom/tpln/core/utils/gson/JsonUtil;
   // 267: aload 8
   // 269: ldc_w java/util/HashMap
   // 26c: invokevirtual com/tpln/core/utils/gson/JsonUtil.fromJson (Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
   // 26f: checkcast java/util/HashMap
   // 272: astore 8
   // 274: aload 8
   // 276: ifnull 2c3
   // 279: aload 8
   // 27b: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
   // 280: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
   // 285: astore 8
   // 287: aload 8
   // 289: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 28e: ifeq 2c3
   // 291: aload 8
   // 293: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 298: checkcast java/util/Map$Entry
   // 29b: astore 10
   // 29d: aload 10
   // 29f: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
   // 2a4: astore 9
   // 2a6: aload 10
   // 2a8: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
   // 2ad: astore 10
   // 2af: aload 9
   // 2b1: ldc_w "key"
   // 2b4: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 2b7: aload 10
   // 2b9: aload 7
   // 2bb: aload 9
   // 2bd: invokestatic com/tpln/module/start/utils/TplnShareCompatKt.convertMMKVValue (Ljava/lang/Object;Lcom/tencent/mmkv/MMKV;Ljava/lang/Object;)V
   // 2c0: goto 287
   // 2c3: aload 7
   // 2c5: ldc_w "loginBean"
   // 2c8: aload 2
   // 2c9: invokevirtual com/tpln/core/share/ShareBean.getLoginInfo ()Ljava/lang/String;
   // 2cc: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 2cf: pop
   // 2d0: aload 7
   // 2d2: ldc_w "token"
   // 2d5: aload 2
   // 2d6: invokevirtual com/tpln/core/share/ShareBean.getToken ()Ljava/lang/String;
   // 2d9: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 2dc: pop
   // 2dd: aload 7
   // 2df: ldc_w "loginPwd"
   // 2e2: aload 2
   // 2e3: invokevirtual com/tpln/core/share/ShareBean.getPwd ()Ljava/lang/String;
   // 2e6: invokestatic com/tpln/core/utils/MD5Utils.MD5 (Ljava/lang/String;)Ljava/lang/String;
   // 2e9: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 2ec: pop
   // 2ed: aload 7
   // 2ef: ldc_w "tps_password"
   // 2f2: aload 2
   // 2f3: invokevirtual com/tpln/core/share/ShareBean.getPwd ()Ljava/lang/String;
   // 2f6: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 2f9: pop
   // 2fa: aload 7
   // 2fc: ldc_w "username"
   // 2ff: aload 2
   // 300: invokevirtual com/tpln/core/share/ShareBean.getLoginName ()Ljava/lang/String;
   // 303: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 306: pop
   // 307: aload 7
   // 309: ldc_w "studentName"
   // 30c: aload 2
   // 30d: invokevirtual com/tpln/core/share/ShareBean.getLoginName ()Ljava/lang/String;
   // 310: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 313: pop
   // 314: aload 7
   // 316: ldc_w "IMEI"
   // 319: aload 2
   // 31a: invokevirtual com/tpln/core/share/ShareBean.getImei ()Ljava/lang/String;
   // 31d: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 320: pop
   // 321: ldc_w "应用跳转出参:"
   // 324: invokestatic com/tpln/core/utils/L.e (Ljava/lang/String;)V
   // 327: aload 2
   // 328: invokestatic com/tpln/module/start/utils/TplnShareCompatKt.printFormat (Lcom/tpln/core/share/ShareBean;)V
   // 32b: iload 5
   // 32d: istore 4
   // 32f: aload 1
   // 330: aload 0
   // 331: invokestatic com/tpln/core/utils/AppInstallUtilsKt.isInstallApkByName (Ljava/lang/String;Landroid/content/Context;)Z
   // 334: ifeq 379
   // 337: iload 5
   // 339: istore 4
   // 33b: iload 3
   // 33c: ifeq 379
   // 33f: new android/content/Intent
   // 342: astore 2
   // 343: aload 2
   // 344: invokespecial android/content/Intent.<init> ()V
   // 347: aload 2
   // 348: ldc_w 268435456
   // 34b: invokevirtual android/content/Intent.setFlags (I)Landroid/content/Intent;
   // 34e: pop
   // 34f: new android/content/ComponentName
   // 352: astore 7
   // 354: aload 7
   // 356: aload 1
   // 357: aload 6
   // 359: invokespecial android/content/ComponentName.<init> (Ljava/lang/String;Ljava/lang/String;)V
   // 35c: aload 2
   // 35d: aload 7
   // 35f: invokevirtual android/content/Intent.setComponent (Landroid/content/ComponentName;)Landroid/content/Intent;
   // 362: pop
   // 363: aload 0
   // 364: aload 2
   // 365: invokevirtual android/content/Context.startActivity (Landroid/content/Intent;)V
   // 368: aload 0
   // 369: instanceof android/app/Activity
   // 36c: ifeq 376
   // 36f: aload 0
   // 370: checkcast android/app/Activity
   // 373: invokevirtual android/app/Activity.finish ()V
   // 376: bipush 1
   // 377: istore 4
   // 379: getstatic com/tpln/core/storage/TPS.INSTANCE Lcom/tpln/core/storage/TPS;
   // 37c: invokevirtual com/tpln/core/storage/TPS.initMMKV ()V
   // 37f: iload 4
   // 381: ireturn
   // 382: astore 0
   // 383: getstatic com/tpln/core/storage/TPS.INSTANCE Lcom/tpln/core/storage/TPS;
   // 386: invokevirtual com/tpln/core/storage/TPS.initMMKV ()V
   // 389: aload 0
   // 38a: athrow
   // 38b: astore 0
   // 38c: iload 5
   // 38e: istore 4
   // 390: goto 379
}

public fun updateShareLoginData(loginModel: LoginModel) {
   Intrinsics.g(var0, "loginModel");
   var var1: TplnShareUtils = TplnShareUtils.INSTANCE;
   if (TplnShareUtils.INSTANCE.queryData(false) != null) {
      TplnShareUtils.updateData$default(var1, JsonUtil.INSTANCE.toJson(var0), null, null, null, null, null, null, null, false, 510, null);
      L.d("updateShareLoginData from content provider ");
   }
}

public fun updateShareLoginName(userName: String) {
   Intrinsics.g(var0, "userName");
   if (TextUtils.isEmpty(var0)) {
      var var1: TplnShareUtils = TplnShareUtils.INSTANCE;
      if (TplnShareUtils.INSTANCE.queryData(false) != null) {
         TplnShareUtils.updateData$default(var1, null, null, null, null, var0, null, null, null, false, 495, null);
         L.d("updateShareLoginData from content provider ");
      }
   }
}

