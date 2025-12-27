package com.tpln.core.utils

import android.app.Activity
import android.app.ActivityManager
import android.app.Application
import android.app.ActivityManager.RunningAppProcessInfo
import android.content.Context
import android.content.Intent
import android.media.AudioRecord
import android.os.Environment
import android.os.Process
import android.text.TextUtils
import com.alibaba.android.arouter.facade.Postcard
import com.alibaba.android.arouter.facade.callback.NavigationCallback
import com.alibaba.android.arouter.launcher.ARouter
import com.tencent.mmkv.MMKV
import com.tpln.core.base.constants.ConstantsKt
import com.tpln.core.share.ShareBean
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.multilanguage.LanguageUtilKt
import java.io.File
import java.math.BigDecimal
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.LinkedHashMap
import java.util.LinkedList
import java.util.Objects
import java.util.regex.Pattern
import kotlin.jvm.internal.Intrinsics
import org.json.JSONObject

public const val FILM: String = "film"
public final var FORCE_LOGIN_ACTION: String = "force_login_in_english"
   internal set
public const val FRENCH: String = "french"
public const val ICHONGCI: String = "iChongci"
public const val IENGLISH: String = "iEnglish"
public const val IENGLISH_MAIN: String = "iEnglish_Main"
public final var MEMORY_DATE: MutableMap<String, String> = new LinkedHashMap()
   internal set
public final var MEMORY_TIME: MutableMap<String, Int> = new LinkedHashMap()
   internal set
private const val MIN_CLICK_DELAY_TIME: Int = 1000
public const val READWIN: String = "readWin"
public const val READWIN_DEFAULT: String = "readwin_default"
public final val SUPPORT_DESKTOP: String = "SUPPORT_DESKTOP"
public final var TPS_DATE: String
   internal set
public final var TPS_TIME: String
   internal set
private final var lastClickTime: Long
public final var mActivityList: LinkedList<Activity> = new LinkedList()
   internal set

public fun activityActive(activityClass: Class<*>): Boolean {
   Intrinsics.g(var0, "activityClass");
   if (!mActivityList.isEmpty()) {
      for (Activity var2 : mActivityList) {
         if (TextUtils.equals(var0.getSimpleName(), var2.getClass().getSimpleName())) {
            return true;
         }
      }
   }

   return false;
}

@Deprecated(message = "替换为 AudioUtil -> checkAudioRecordPermission")
public fun checkAudioRecordPermission(): Boolean {
   var var0: AudioRecord;
   label41: {
      var var1: IllegalStateException;
      label42: {
         label37: {
            try {
               Process.setThreadPriority(-19);
               var0 = new AudioRecord(1, 16000, 2, 2, 8192);
            } catch (IllegalArgumentException var4) {
               var6 = var4;
               var0 = null;
               break label37;
            } catch (IllegalStateException var5) {
               var1 = var5;
               var0 = null;
               break label42;
            }

            try {
               var0.startRecording();
               if (var0.read(new byte[8192], 0, 8192) <= 0) {
                  var0.stop();
                  var0.release();
                  return false;
               }
               break label41;
            } catch (IllegalArgumentException var2) {
               var6 = var2;
            } catch (IllegalStateException var3) {
               var1 = var3;
               break label42;
            }
         }

         if (var0 != null) {
            var0.release();
         }

         var6.printStackTrace();
         return false;
      }

      Intrinsics.d(var0);
      if (var0.getRecordingState() == 3) {
         var0.stop();
      }

      var0.release();
      var1.printStackTrace();
      return false;
   }

   var0.stop();
   var0.release();
   return true;
}

@Deprecated(message = "替换为 StringUtil ->  isUserName")
public fun checkName(name: String?): Boolean {
   return Pattern.compile("^[a-zA-Z0-9]+$").matcher(var0).matches();
}

@Deprecated(message = "替换为 StringUtil -> isPWD")
public fun checkPWD(pass: String?): Boolean {
   return Pattern.compile("^[a-zA-Z0-9]{6,16}$").matcher(var0).matches();
}

public fun clearToLogin(code: Long?, message: String?): Boolean {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: bipush 1
   // 001: istore 4
   // 003: aload 0
   // 004: ifnull 04d
   // 007: aload 0
   // 008: invokevirtual java/lang/Long.longValue ()J
   // 00b: ldc2_w 2010
   // 00e: lcmp
   // 00f: ifeq 04d
   // 012: aload 0
   // 013: invokevirtual java/lang/Long.longValue ()J
   // 016: ldc2_w 401
   // 019: lcmp
   // 01a: ifne 048
   // 01d: getstatic com/tpln/core/utils/MyUtilsKt.mActivityList Ljava/util/LinkedList;
   // 020: bipush 0
   // 021: invokevirtual java/util/LinkedList.get (I)Ljava/lang/Object;
   // 024: checkcast android/app/Activity
   // 027: invokevirtual android/app/Activity.getComponentName ()Landroid/content/ComponentName;
   // 02a: invokevirtual android/content/ComponentName.getClassName ()Ljava/lang/String;
   // 02d: astore 5
   // 02f: aload 5
   // 031: ldc_w "mActivityList[0].componentName.className"
   // 034: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 037: aload 5
   // 039: ldc_w "LoginActivity"
   // 03c: bipush 0
   // 03d: bipush 2
   // 03e: aconst_null
   // 03f: invokestatic kotlin/text/StringsKt.P (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 042: ifne 048
   // 045: goto 04d
   // 048: bipush 0
   // 049: istore 3
   // 04a: goto 141
   // 04d: aload 1
   // 04e: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
   // 051: ifne 072
   // 054: aload 1
   // 055: ldc_w "success"
   // 058: bipush 0
   // 059: bipush 2
   // 05a: aconst_null
   // 05b: invokestatic kotlin/text/StringsKt.v (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 05e: ifne 072
   // 061: getstatic com/tpln/core/utils/MyUtilsKt.mActivityList Ljava/util/LinkedList;
   // 064: bipush 0
   // 065: invokevirtual java/util/LinkedList.get (I)Ljava/lang/Object;
   // 068: checkcast android/app/Activity
   // 06b: aload 1
   // 06c: bipush 0
   // 06d: bipush 2
   // 06e: aconst_null
   // 06f: invokestatic com/tpln/core/exts/UIExtsKt.toast$default (Landroid/app/Activity;Ljava/lang/String;IILjava/lang/Object;)V
   // 072: aload 0
   // 073: invokestatic com/tpln/core/utils/MyUtilsKt.toLogin (Ljava/lang/Long;)Z
   // 076: pop
   // 077: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
   // 07a: astore 5
   // 07c: aload 5
   // 07e: ifnull 08b
   // 081: aload 5
   // 083: invokevirtual android/app/Application.getPackageName ()Ljava/lang/String;
   // 086: astore 5
   // 088: goto 08e
   // 08b: aconst_null
   // 08c: astore 5
   // 08e: aload 5
   // 090: ldc_w "com.tpln.clauncher"
   // 093: bipush 0
   // 094: bipush 2
   // 095: aconst_null
   // 096: invokestatic kotlin/text/StringsKt.v (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 099: ifne 13f
   // 09c: new java/util/ArrayList
   // 09f: astore 5
   // 0a1: aload 5
   // 0a3: invokespecial java/util/ArrayList.<init> ()V
   // 0a6: getstatic com/tpln/core/utils/MyUtilsKt.mActivityList Ljava/util/LinkedList;
   // 0a9: invokevirtual java/util/LinkedList.iterator ()Ljava/util/Iterator;
   // 0ac: astore 6
   // 0ae: aload 6
   // 0b0: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0b5: ifeq 0fd
   // 0b8: aload 6
   // 0ba: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0bf: checkcast android/app/Activity
   // 0c2: astore 7
   // 0c4: aload 7
   // 0c6: invokevirtual android/app/Activity.getComponentName ()Landroid/content/ComponentName;
   // 0c9: invokevirtual android/content/ComponentName.getClassName ()Ljava/lang/String;
   // 0cc: astore 8
   // 0ce: aload 8
   // 0d0: ldc_w "activity.componentName.className"
   // 0d3: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 0d6: aload 8
   // 0d8: ldc_w "LoginActivity"
   // 0db: bipush 0
   // 0dc: bipush 2
   // 0dd: aconst_null
   // 0de: invokestatic kotlin/text/StringsKt.P (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 0e1: ifne 0ae
   // 0e4: new java/lang/ref/WeakReference
   // 0e7: astore 8
   // 0e9: aload 8
   // 0eb: aload 7
   // 0ed: invokespecial java/lang/ref/WeakReference.<init> (Ljava/lang/Object;)V
   // 0f0: aload 5
   // 0f2: aload 8
   // 0f4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
   // 0f9: pop
   // 0fa: goto 0ae
   // 0fd: aload 5
   // 0ff: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 104: astore 7
   // 106: aload 7
   // 108: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 10d: ifeq 12f
   // 110: aload 7
   // 112: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 117: checkcast java/lang/ref/WeakReference
   // 11a: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
   // 11d: checkcast android/app/Activity
   // 120: astore 6
   // 122: aload 6
   // 124: ifnull 106
   // 127: aload 6
   // 129: invokevirtual android/app/Activity.finish ()V
   // 12c: goto 106
   // 12f: aload 5
   // 131: invokeinterface java/util/List.clear ()V 1
   // 136: invokestatic com/tpln/core/utils/MyUtilsKt.clearTrendData ()V
   // 139: goto 13f
   // 13c: astore 0
   // 13d: aload 0
   // 13e: athrow
   // 13f: bipush 1
   // 140: istore 3
   // 141: aload 0
   // 142: ifnonnull 148
   // 145: goto 2ac
   // 148: aload 0
   // 149: invokevirtual java/lang/Long.longValue ()J
   // 14c: ldc2_w 2040
   // 14f: lcmp
   // 150: ifne 2ac
   // 153: aload 1
   // 154: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
   // 157: ifne 178
   // 15a: aload 1
   // 15b: ldc_w "success"
   // 15e: bipush 0
   // 15f: bipush 2
   // 160: aconst_null
   // 161: invokestatic kotlin/text/StringsKt.v (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 164: ifne 178
   // 167: getstatic com/tpln/core/utils/MyUtilsKt.mActivityList Ljava/util/LinkedList;
   // 16a: bipush 0
   // 16b: invokevirtual java/util/LinkedList.get (I)Ljava/lang/Object;
   // 16e: checkcast android/app/Activity
   // 171: aload 1
   // 172: bipush 0
   // 173: bipush 2
   // 174: aconst_null
   // 175: invokestatic com/tpln/core/exts/UIExtsKt.toast$default (Landroid/app/Activity;Ljava/lang/String;IILjava/lang/Object;)V
   // 178: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
   // 17b: astore 1
   // 17c: aload 1
   // 17d: ifnull 188
   // 180: aload 1
   // 181: invokevirtual android/app/Application.getPackageName ()Ljava/lang/String;
   // 184: astore 1
   // 185: goto 18a
   // 188: aconst_null
   // 189: astore 1
   // 18a: aload 1
   // 18b: ldc_w "com.tpln.clauncher"
   // 18e: bipush 0
   // 18f: bipush 2
   // 190: aconst_null
   // 191: invokestatic kotlin/text/StringsKt.v (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 194: ifne 251
   // 197: new java/util/ArrayList
   // 19a: dup
   // 19b: invokespecial java/util/ArrayList.<init> ()V
   // 19e: astore 1
   // 19f: getstatic com/tpln/core/utils/MyUtilsKt.mActivityList Ljava/util/LinkedList;
   // 1a2: invokevirtual java/util/LinkedList.iterator ()Ljava/util/Iterator;
   // 1a5: astore 5
   // 1a7: aload 5
   // 1a9: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1ae: ifeq 210
   // 1b1: aload 5
   // 1b3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1b8: checkcast android/app/Activity
   // 1bb: astore 6
   // 1bd: aload 6
   // 1bf: invokevirtual android/app/Activity.getComponentName ()Landroid/content/ComponentName;
   // 1c2: invokevirtual android/content/ComponentName.getClassName ()Ljava/lang/String;
   // 1c5: astore 7
   // 1c7: aload 7
   // 1c9: ldc_w "ac.componentName.className"
   // 1cc: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 1cf: aload 7
   // 1d1: ldc_w "HomeActivity"
   // 1d4: bipush 0
   // 1d5: bipush 2
   // 1d6: aconst_null
   // 1d7: invokestatic kotlin/text/StringsKt.P (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 1da: ifne 1a7
   // 1dd: aload 6
   // 1df: invokevirtual android/app/Activity.getComponentName ()Landroid/content/ComponentName;
   // 1e2: invokevirtual android/content/ComponentName.getClassName ()Ljava/lang/String;
   // 1e5: astore 7
   // 1e7: aload 7
   // 1e9: ldc_w "ac.componentName.className"
   // 1ec: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 1ef: aload 7
   // 1f1: ldc_w "LoginActivity"
   // 1f4: bipush 0
   // 1f5: bipush 2
   // 1f6: aconst_null
   // 1f7: invokestatic kotlin/text/StringsKt.P (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 1fa: ifne 1a7
   // 1fd: aload 1
   // 1fe: new java/lang/ref/WeakReference
   // 201: dup
   // 202: aload 6
   // 204: invokespecial java/lang/ref/WeakReference.<init> (Ljava/lang/Object;)V
   // 207: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
   // 20c: pop
   // 20d: goto 1a7
   // 210: aload 1
   // 211: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 216: astore 6
   // 218: bipush 0
   // 219: istore 2
   // 21a: aload 6
   // 21c: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 221: ifeq 245
   // 224: aload 6
   // 226: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 22b: checkcast java/lang/ref/WeakReference
   // 22e: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
   // 231: checkcast android/app/Activity
   // 234: astore 5
   // 236: aload 5
   // 238: ifnull 21a
   // 23b: aload 5
   // 23d: invokevirtual android/app/Activity.finish ()V
   // 240: bipush 1
   // 241: istore 2
   // 242: goto 21a
   // 245: aload 1
   // 246: invokeinterface java/util/List.clear ()V 1
   // 24b: invokestatic com/tpln/core/utils/MyUtilsKt.clearTrendData ()V
   // 24e: goto 253
   // 251: bipush 0
   // 252: istore 2
   // 253: iload 2
   // 254: ifne 2ac
   // 257: getstatic com/tpln/core/utils/MyUtilsKt.mActivityList Ljava/util/LinkedList;
   // 25a: bipush 0
   // 25b: invokevirtual java/util/LinkedList.get (I)Ljava/lang/Object;
   // 25e: checkcast android/app/Activity
   // 261: invokevirtual android/app/Activity.getComponentName ()Landroid/content/ComponentName;
   // 264: invokevirtual android/content/ComponentName.getClassName ()Ljava/lang/String;
   // 267: astore 1
   // 268: aload 1
   // 269: ldc_w "mActivityList[0].componentName.className"
   // 26c: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 26f: aload 1
   // 270: ldc_w "LoginActivity"
   // 273: bipush 0
   // 274: bipush 2
   // 275: aconst_null
   // 276: invokestatic kotlin/text/StringsKt.P (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 279: ifne 2ac
   // 27c: getstatic com/tpln/core/utils/MyUtilsKt.mActivityList Ljava/util/LinkedList;
   // 27f: bipush 0
   // 280: invokevirtual java/util/LinkedList.get (I)Ljava/lang/Object;
   // 283: checkcast android/app/Activity
   // 286: invokevirtual android/app/Activity.getComponentName ()Landroid/content/ComponentName;
   // 289: invokevirtual android/content/ComponentName.getClassName ()Ljava/lang/String;
   // 28c: astore 1
   // 28d: aload 1
   // 28e: ldc_w "mActivityList[0].componentName.className"
   // 291: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 294: aload 1
   // 295: ldc_w "HomeActivity"
   // 298: bipush 0
   // 299: bipush 2
   // 29a: aconst_null
   // 29b: invokestatic kotlin/text/StringsKt.P (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 29e: ifne 2ac
   // 2a1: aload 0
   // 2a2: invokestatic com/tpln/core/utils/MyUtilsKt.toLogin (Ljava/lang/Long;)Z
   // 2a5: pop
   // 2a6: iload 4
   // 2a8: istore 3
   // 2a9: goto 2ac
   // 2ac: iload 3
   // 2ad: ireturn
   // 2ae: astore 5
   // 2b0: goto 13f
}

public fun clearTrendData() {
   var var2: TPS = TPS.INSTANCE;
   TPS.INSTANCE.set(TPS_DATE, "");
   var var1: java.lang.String = TPS_TIME;
   var var0: Int = 0;
   var2.set(var1, var0);
   MEMORY_DATE.put(TPS_DATE, "");
   MEMORY_TIME.put(TPS_TIME, var0);
}

public fun convertAssetsWord(number: String): String? {
   Intrinsics.g(var0, "number");
   var var1: Double = java.lang.Double.parseDouble(var0);
   if (var1 > 10000.0) {
      var1 = new BigDecimal(var1 / (double)10000).setScale(1, 0).doubleValue();
      var var3: StringBuilder = new StringBuilder();
      var3.append(var1);
      var3.append('w');
      var0 = var3.toString();
   }

   return var0;
}

public fun convertReadWord(number: String): String? {
   Intrinsics.g(var0, "number");
   var var1: Double = java.lang.Double.parseDouble(var0);
   if (var1 > 10000.0) {
      var1 = new BigDecimal(var1 / (double)10000).setScale(1, 0).doubleValue();
      var var3: StringBuilder = new StringBuilder();
      var3.append(var1);
      var3.append('万');
      var0 = var3.toString();
   }

   return var0;
}

public fun convertTime(time: Long): String? {
   var var2: Double = (double)var0 / 60.0;

   var var10000: Exception;
   label25: {
      var var4: Int;
      try {
         var4 = (int)Math.floor(var2);
      } catch (Exception var9) {
         var10000 = var9;
         break label25;
      }

      var var5: Long = (long)60;

      try {
         var var10: StringBuilder = new StringBuilder();
         var10.append(var4);
         var10.append("小时");
         var10.append(var0 % var5);
         var10.append('分');
         return var10.toString();
      } catch (Exception var8) {
         var10000 = var8;
      }
   }

   var10000.printStackTrace();
   return "";
}

@Deprecated(message = "替换为 DateUtil -> getAge")
public fun getAge(selectDate: Date?): Int {
   var var9: Calendar = Calendar.getInstance();
   var var8: Int = var9.get(1);
   var var5: Int = var9.get(2) + 1;
   var var6: Int = var9.get(5);
   var9 = Calendar.getInstance();
   var9.setTime(var0);
   var var1: Int = var9.get(1);
   var var4: Int = var9.get(2) + 1;
   var var7: Int = var9.get(5);
   var var3: Int = var8 - var1;
   if (var8 == var1 && var5 == var4 && var6 == var7) {
      return 0;
   } else {
      var1 = var3;
      label24:
      if (var5 <= var4) {
         if (var5 == var4) {
            var1 = var3;
            if (var6 >= var7) {
               break label24;
            }
         }

         var1 = var3 - 1;
      }

      if (var1 < 0) {
         var1 = 0;
      }

      return var1;
   }
}

public fun initData(activity: Activity, appId: Int, callback: NavigationCallback) {
   Intrinsics.g(var0, "activity");
   Intrinsics.g(var2, "callback");
   var var5: StringBuilder = new StringBuilder();
   var5.append(ConstantsKt.getEnvPath());
   var5.append("appBridge/mmkv");
   MMKV.initialize(var5.toString());
   var var18: MMKV = MMKV.mmkvWithID("appBridge", 2);
   var var11: java.lang.String = var18.decodeString("path", "");
   var var25: java.lang.String = var18.decodeString("token", "");
   var var19: java.lang.String = var18.decodeString("studentId", "");
   var var14: java.lang.String = var18.decodeString("birthday", "");
   var var12: java.lang.String = var18.decodeString("studentName", "");
   var var24: java.lang.String = var18.decodeString("studentAvatar", "");
   var var4: Boolean = var18.decodeBool("isLauncher", false);
   var var13: java.lang.String = var18.decodeString("IMEI", "");
   var var22: java.lang.String = var18.decodeString("username", "");
   var var15: java.lang.String = var18.decodeString("loginPwd", "");
   var var23: java.lang.String = var18.decodeString("tps_password", "");
   var var8: java.lang.String = var18.decodeString("engStudentId", "");
   var var9: java.lang.String = var18.decodeString("mobile", "");
   var var16: java.lang.String = var18.decodeString("region", "");
   var var6: java.lang.String = var18.decodeString("gender", "");
   var var10: java.lang.String = var18.decodeString("eClassId", "");
   var var17: java.lang.String = var18.decodeString("loginBean", "");
   var var3: Int = var18.decodeInt("openPage", 0);
   var var7: java.lang.String = var18.decodeString("userIdEng", "");
   var var20: java.lang.String = var18.decodeString("videoId");
   var var21: java.lang.String = var18.decodeString("systemLoginName", "");
   var18.clearAll();
   TPS.INSTANCE.initMMKV();
   setDataAndEnter(
      var11,
      var25,
      var19,
      var14,
      var12,
      var24,
      var4,
      var13,
      var22,
      var15,
      var23,
      var8,
      var9,
      var16,
      var6,
      var10,
      var17,
      var3,
      var7,
      var20,
      var21,
      var0,
      var1,
      var2
   );
}

@Deprecated(message = "为了兼容之前的方法暂时保留", replaceWith = @ReplaceWith(expression = "isSupportDeskTop()", imports = []))
public fun isDesktop(): Boolean {
   var var0: Application = AppManagerKt.getApplication();
   var var2: java.lang.String;
   if (var0 != null) {
      var2 = var0.getPackageName();
   } else {
      var2 = null;
   }

   if (StringsKt.v(var2, "com.tpln.clauncher", false, 2, null)) {
      return true;
   } else {
      var0 = AppManagerKt.getApplication();
      Intrinsics.d(var0);
      if (AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", var0) && AppManagerKt.getMetaDataByInt(SUPPORT_DESKTOP) != 0) {
         var var1: java.lang.String = Environment.getExternalStorageDirectory().getPath();
         var var4: StringBuilder = new StringBuilder();
         var4.append(var1);
         var4.append("/tpln/appBridge/mmkv");
         MMKV.initialize(var4.toString());
         return MMKV.mmkvWithID("desktop", 2).decodeBool("is_desktop");
      } else {
         return false;
      }
   }
}

@Deprecated(message = "替换为 ViewUtils -> interceptFastClick")
public fun isFastClick(): Boolean {
   var var1: Long = System.currentTimeMillis();
   var var0: Boolean;
   if (var1 - lastClickTime >= 1000L) {
      var0 = true;
   } else {
      var0 = false;
   }

   lastClickTime = var1;
   return var0;
}

@Deprecated(message = "替换为 String -> isAllNumBer")
public fun isNum(text: String?): Boolean {
   return Pattern.compile("[0-9]*").matcher(var0).matches();
}

public fun isPastDate(str: String?): Boolean {
   var var3: Date = new Date();
   if (!TextUtils.isEmpty(var0)) {
      try {
         return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(var0).before(var3);
      } catch (ParseException var4) {
      }
   }

   return true;
}

@Deprecated(message = "String 增加扩展方法")
public fun isPhoneNum(text: String?): Boolean {
   return Pattern.compile("^[0-9]{11}$").matcher(var0).matches();
}

public fun killSelf() {
   if (mActivityList.size() > 0) {
      var var0: java.util.Iterator = mActivityList.iterator();

      while (var0.hasNext()) {
         (var0.next() as Activity).finish();
      }

      var var2: Application = AppManagerKt.getApplication();
      if (var2 != null) {
         var0 = (java.util.Iterator)var2.getSystemService("activity");
      } else {
         var0 = null;
      }

      Objects.requireNonNull(var0, "null cannot be cast to non-null type android.app.ActivityManager");

      for (RunningAppProcessInfo var4 : ((ActivityManager)var0).getRunningAppProcesses()) {
         if (var4.pid != Process.myPid()) {
            Process.killProcess(var4.pid);
         }
      }

      Process.killProcess(Process.myPid());
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }
}

@JvmOverloads
fun openPath(var0: Activity) {
   Intrinsics.g(var0, "activity");
   openPath$default(var0, 0, 2, null);
}

@JvmOverloads
public fun openPath(activity: Activity, appId: Int) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: aload 0
   // 001: ldc_w "activity"
   // 004: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 007: new com/tpln/core/utils/MyUtilsKt$openPath$callback$1
   // 00a: dup
   // 00b: aload 0
   // 00c: invokespecial com/tpln/core/utils/MyUtilsKt$openPath$callback$1.<init> (Landroid/app/Activity;)V
   // 00f: astore 4
   // 011: getstatic com/tpln/core/share/TplnShareUtils.INSTANCE Lcom/tpln/core/share/TplnShareUtils;
   // 014: astore 24
   // 016: bipush 1
   // 017: istore 2
   // 018: aload 24
   // 01a: bipush 0
   // 01b: bipush 1
   // 01c: aconst_null
   // 01d: invokestatic com/tpln/core/share/TplnShareUtils.queryData$default (Lcom/tpln/core/share/TplnShareUtils;ZILjava/lang/Object;)Lcom/tpln/core/share/ShareBean;
   // 020: astore 7
   // 022: aload 7
   // 024: ifnonnull 031
   // 027: aload 0
   // 028: iload 1
   // 029: aload 4
   // 02b: invokestatic com/tpln/core/utils/MyUtilsKt.initData (Landroid/app/Activity;ILcom/alibaba/android/arouter/facade/callback/NavigationCallback;)V
   // 02e: goto 27d
   // 031: aload 7
   // 033: invokevirtual com/tpln/core/share/ShareBean.getLoginInfo ()Ljava/lang/String;
   // 036: astore 5
   // 038: aload 5
   // 03a: ifnull 252
   // 03d: aload 7
   // 03f: invokevirtual com/tpln/core/share/ShareBean.getToken ()Ljava/lang/String;
   // 042: astore 25
   // 044: getstatic com/tpln/core/utils/gson/JsonUtil.INSTANCE Lcom/tpln/core/utils/gson/JsonUtil;
   // 047: astore 8
   // 049: aload 7
   // 04b: invokevirtual com/tpln/core/share/ShareBean.getAppInfo ()Lcom/tpln/core/share/AppInfo;
   // 04e: astore 5
   // 050: aload 5
   // 052: ifnull 065
   // 055: aload 5
   // 057: invokevirtual com/tpln/core/share/AppInfo.getExtraJson ()Ljava/lang/String;
   // 05a: astore 6
   // 05c: aload 6
   // 05e: astore 5
   // 060: aload 6
   // 062: ifnonnull 06a
   // 065: ldc_w ""
   // 068: astore 5
   // 06a: aload 8
   // 06c: aload 5
   // 06e: ldc_w java/util/HashMap
   // 071: invokevirtual com/tpln/core/utils/gson/JsonUtil.fromJson (Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
   // 074: checkcast java/util/HashMap
   // 077: astore 20
   // 079: aload 20
   // 07b: ifnull 08f
   // 07e: aload 20
   // 080: ldc_w "path"
   // 083: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
   // 088: bipush 1
   // 089: if_icmpne 08f
   // 08c: goto 091
   // 08f: bipush 0
   // 090: istore 2
   // 091: iload 2
   // 092: ifeq 1d2
   // 095: aload 20
   // 097: ldc_w "studentId"
   // 09a: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 09f: checkcast java/lang/String
   // 0a2: astore 16
   // 0a4: aload 20
   // 0a6: ldc_w "birthday"
   // 0a9: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 0ae: checkcast java/lang/String
   // 0b1: astore 9
   // 0b3: aload 20
   // 0b5: ldc_w "studentName"
   // 0b8: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 0bd: checkcast java/lang/String
   // 0c0: astore 14
   // 0c2: aload 20
   // 0c4: ldc_w "studentAvatar"
   // 0c7: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 0cc: checkcast java/lang/String
   // 0cf: astore 15
   // 0d1: aload 7
   // 0d3: invokevirtual com/tpln/core/share/ShareBean.getImei ()Ljava/lang/String;
   // 0d6: astore 17
   // 0d8: aload 20
   // 0da: ldc_w "username"
   // 0dd: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 0e2: checkcast java/lang/String
   // 0e5: astore 19
   // 0e7: aload 7
   // 0e9: invokevirtual com/tpln/core/share/ShareBean.getPwd ()Ljava/lang/String;
   // 0ec: astore 21
   // 0ee: aload 20
   // 0f0: ldc_w "mobile"
   // 0f3: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 0f8: checkcast java/lang/String
   // 0fb: astore 12
   // 0fd: aload 20
   // 0ff: ldc_w "region"
   // 102: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 107: checkcast java/lang/String
   // 10a: astore 23
   // 10c: aload 20
   // 10e: ldc_w "gender"
   // 111: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 116: checkcast java/lang/String
   // 119: astore 22
   // 11b: aload 20
   // 11d: ldc_w "eClassId"
   // 120: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 125: checkcast java/lang/String
   // 128: astore 5
   // 12a: aload 7
   // 12c: invokevirtual com/tpln/core/share/ShareBean.getLoginInfo ()Ljava/lang/String;
   // 12f: astore 10
   // 131: aload 20
   // 133: ldc_w "openPage"
   // 136: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 13b: checkcast java/lang/Double
   // 13e: astore 5
   // 140: aload 5
   // 142: ifnull 153
   // 145: aload 5
   // 147: invokevirtual java/lang/Double.doubleValue ()D
   // 14a: d2i
   // 14b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 14e: astore 5
   // 150: goto 156
   // 153: aconst_null
   // 154: astore 5
   // 156: aload 20
   // 158: ldc_w "eClassId"
   // 15b: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 160: checkcast java/lang/String
   // 163: astore 13
   // 165: aload 20
   // 167: ldc_w "videoId"
   // 16a: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 16f: checkcast java/lang/String
   // 172: astore 7
   // 174: aload 20
   // 176: ldc_w "isLauncher"
   // 179: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 17e: checkcast java/lang/Boolean
   // 181: astore 8
   // 183: aload 8
   // 185: astore 6
   // 187: aload 8
   // 189: ifnonnull 191
   // 18c: getstatic java/lang/Boolean.FALSE Ljava/lang/Boolean;
   // 18f: astore 6
   // 191: aload 20
   // 193: ldc_w "path"
   // 196: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 19b: checkcast java/lang/String
   // 19e: astore 18
   // 1a0: aload 6
   // 1a2: astore 11
   // 1a4: aload 20
   // 1a6: ldc_w "systemLoginName"
   // 1a9: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 1ae: checkcast java/lang/String
   // 1b1: astore 6
   // 1b3: aload 5
   // 1b5: astore 8
   // 1b7: aload 18
   // 1b9: astore 5
   // 1bb: aload 9
   // 1bd: astore 20
   // 1bf: aload 11
   // 1c1: astore 18
   // 1c3: aload 19
   // 1c5: astore 9
   // 1c7: aload 23
   // 1c9: astore 19
   // 1cb: aload 22
   // 1cd: astore 11
   // 1cf: goto 205
   // 1d2: aconst_null
   // 1d3: astore 5
   // 1d5: aconst_null
   // 1d6: astore 16
   // 1d8: aconst_null
   // 1d9: astore 14
   // 1db: aconst_null
   // 1dc: astore 15
   // 1de: aconst_null
   // 1df: astore 17
   // 1e1: aconst_null
   // 1e2: astore 20
   // 1e4: aconst_null
   // 1e5: astore 18
   // 1e7: aconst_null
   // 1e8: astore 9
   // 1ea: aconst_null
   // 1eb: astore 21
   // 1ed: aconst_null
   // 1ee: astore 12
   // 1f0: aconst_null
   // 1f1: astore 19
   // 1f3: aconst_null
   // 1f4: astore 11
   // 1f6: aconst_null
   // 1f7: astore 13
   // 1f9: aconst_null
   // 1fa: astore 10
   // 1fc: aconst_null
   // 1fd: astore 8
   // 1ff: aconst_null
   // 200: astore 7
   // 202: aconst_null
   // 203: astore 6
   // 205: aload 24
   // 207: aconst_null
   // 208: aconst_null
   // 209: aconst_null
   // 20a: aconst_null
   // 20b: aconst_null
   // 20c: aconst_null
   // 20d: aconst_null
   // 20e: aconst_null
   // 20f: bipush 0
   // 210: sipush 509
   // 213: aconst_null
   // 214: invokestatic com/tpln/core/share/TplnShareUtils.updateData$default (Lcom/tpln/core/share/TplnShareUtils;Ljava/lang/String;Lcom/tpln/core/share/AppInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)I
   // 217: pop
   // 218: aload 5
   // 21a: aload 25
   // 21c: aload 16
   // 21e: aload 20
   // 220: aload 14
   // 222: aload 15
   // 224: aload 18
   // 226: aload 17
   // 228: aload 9
   // 22a: aconst_null
   // 22b: aload 21
   // 22d: aconst_null
   // 22e: aload 12
   // 230: aload 19
   // 232: aload 11
   // 234: aload 13
   // 236: aload 10
   // 238: aload 8
   // 23a: aconst_null
   // 23b: aload 7
   // 23d: aload 6
   // 23f: aload 0
   // 240: iload 1
   // 241: aload 4
   // 243: invokestatic com/tpln/core/utils/MyUtilsKt.setDataAndEnter (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;ILcom/alibaba/android/arouter/facade/callback/NavigationCallback;)V
   // 246: goto 255
   // 249: astore 5
   // 24b: aload 4
   // 24d: astore 6
   // 24f: goto 296
   // 252: aconst_null
   // 253: astore 5
   // 255: aload 5
   // 257: ifnull 272
   // 25a: aload 5
   // 25c: ldc "iEnglish_Main"
   // 25e: invokestatic kotlin/jvm/internal/Intrinsics.b (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 261: istore 3
   // 262: iload 3
   // 263: ifeq 27d
   // 266: goto 272
   // 269: astore 5
   // 26b: aload 4
   // 26d: astore 6
   // 26f: goto 296
   // 272: aload 4
   // 274: astore 5
   // 276: aload 0
   // 277: iload 1
   // 278: aload 5
   // 27a: invokestatic com/tpln/core/utils/MyUtilsKt.initData (Landroid/app/Activity;ILcom/alibaba/android/arouter/facade/callback/NavigationCallback;)V
   // 27d: getstatic com/tpln/core/storage/TPS.INSTANCE Lcom/tpln/core/storage/TPS;
   // 280: invokevirtual com/tpln/core/storage/TPS.initMMKV ()V
   // 283: goto 2bc
   // 286: astore 5
   // 288: goto 296
   // 28b: astore 4
   // 28d: goto 2bd
   // 290: astore 5
   // 292: aload 4
   // 294: astore 6
   // 296: aload 5
   // 298: invokevirtual java/lang/Exception.printStackTrace ()V
   // 29b: iload 1
   // 29c: bipush -1
   // 29d: if_icmpne 27d
   // 2a0: invokestatic com/alibaba/android/arouter/launcher/ARouter.getInstance ()Lcom/alibaba/android/arouter/launcher/ARouter;
   // 2a3: ldc_w "/tplogin/main"
   // 2a6: invokevirtual com/alibaba/android/arouter/launcher/ARouter.build (Ljava/lang/String;)Lcom/alibaba/android/arouter/facade/Postcard;
   // 2a9: astore 5
   // 2ab: aload 5
   // 2ad: ifnull 27d
   // 2b0: aload 5
   // 2b2: aload 0
   // 2b3: aload 4
   // 2b5: invokevirtual com/alibaba/android/arouter/facade/Postcard.navigation (Landroid/content/Context;Lcom/alibaba/android/arouter/facade/callback/NavigationCallback;)Ljava/lang/Object;
   // 2b8: pop
   // 2b9: goto 27d
   // 2bc: return
   // 2bd: getstatic com/tpln/core/storage/TPS.INSTANCE Lcom/tpln/core/storage/TPS;
   // 2c0: invokevirtual com/tpln/core/storage/TPS.initMMKV ()V
   // 2c3: aload 4
   // 2c5: athrow
   // 2c6: astore 0
   // 2c7: goto 2bc
   // 2ca: astore 0
   // 2cb: goto 2c3
}

@JvmSynthetic
fun `openPath$default`(var0: Activity, var1: Int, var2: Int, var3: Any) {
   if ((var2 and 2) != 0) {
      var1 = -1;
   }

   openPath(var0, var1);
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

public fun saveHabitLanguageData() {
   label24: {
      try {
         var var11: Any;
         try {
            var var7: StringBuilder = new StringBuilder();
            var7.append(Environment.getExternalStorageDirectory().getPath());
            var7.append("/tpln/appBridge/mmkv");
            var11 = var7.toString();
            if (!new File((java.lang.String)var11).exists()) {
               new File((java.lang.String)var11).mkdirs();
            }

            MMKV.initialize((java.lang.String)var11);
            var var10: MMKV = MMKV.mmkvWithID("habitLanguage", 2);
            var var2: TPSKV = TPSKV.INSTANCE;
            var10.encode("tps_studentId", TPSKV.INSTANCE.getStudentId());
            var11 = new StringBuilder();
            var11.append(var2.getStudentId());
            var11.append("languageType");
            var10.encode("languageType", var2.getUserSetLanguage(var11.toString()));
            var10.encode("currentLanguageType", LanguageUtilKt.getCurrentLanguageType());
         } catch (Exception var3) {
            var11.printStackTrace();
         }
      } catch (java.lang.Throwable var4) {
         TPS.INSTANCE.initMMKV();
      }

      TPS.INSTANCE.initMMKV();
   }
}

public fun secToTimeLong(time: Long): String? {
   if (var0 <= 0L) {
      return "0分0秒";
   } else {
      var var2: Long = (long)60;
      var var10: Long = var0 / (long)60;
      var var19: java.lang.String;
      if (var0 / (long)60 < 60L) {
         var var14: StringBuilder = new StringBuilder();
         var14.append(var10);
         var14.append('分');
         var14.append(var0 % var2);
         var14.append('秒');
         var19 = var14.toString();
      } else {
         var var8: Long = var10 / var2;
         if (var10 / var2 > 23L) {
            var var6: Long = (long)24;
            var var4: Long = var8 / (long)24;
            var8 = var8 % (long)24;
            var var12: Long = var10 % var2;
            var10 = (long)3600;
            var var20: StringBuilder = new StringBuilder();
            var20.append(var4);
            var20.append('天');
            var20.append(var8);
            var20.append('时');
            var20.append(var12);
            var20.append('分');
            var20.append(var0 - var6 * var4 * var10 - var10 * var8 - var2 * var12);
            var20.append('秒');
            var19 = var20.toString();
         } else {
            var var15: Long = var10 % var2;
            var var16: Long = (long)3600;
            var var21: StringBuilder = new StringBuilder();
            var21.append(var8);
            var21.append('时');
            var21.append(var15);
            var21.append('分');
            var21.append(var0 - var16 * var8 - var2 * var15);
            var21.append('秒');
            var19 = var21.toString();
         }
      }

      return var19;
   }
}

public fun setDataAndEnter(
   path: String?,
   token: String?,
   studentId: String?,
   birthday: String?,
   studentName: String?,
   studentAvatar: String?,
   isLauncher: Boolean?,
   imei: String?,
   username: String?,
   loginPwd: String?,
   pwd: String?,
   engStudentId: String?,
   mobile: String?,
   region: String?,
   gender: String?,
   eClassId: String?,
   loginBean: String?,
   openPage: Int?,
   userIdEng: String?,
   videoId: String?,
   systemLoginName: String?,
   activity: Activity,
   appId: Int,
   callback: NavigationCallback
) {
   Intrinsics.g(var21, "activity");
   Intrinsics.g(var23, "callback");
   if (Intrinsics.b(var6, java.lang.Boolean.TRUE)) {
      MdmUtils.Companion.getINSTANCE().isOnline();
   }

   var var26: StringBuilder = new StringBuilder();
   var26.append("英语跳语文入参:\n  path=");
   var26.append(var0);
   var26.append("\n  token=");
   var26.append(var1);
   var26.append("\n  studentId = ");
   var26.append(var2);
   var26.append("\n  birthday=");
   var26.append(var3);
   var26.append("\n  studentName=");
   var26.append(var4);
   var26.append("\n  studentAvatar=");
   var26.append(var5);
   var26.append("\n  IMEI=");
   var26.append(var7);
   var26.append("\n  isLauncher=");
   var26.append(var6);
   var26.append("\n  username=");
   var26.append(var8);
   var26.append("\n  engStudentId=");
   var26.append(var11);
   var26.append("\n  mobile=");
   var26.append(var12);
   var26.append("\n  region=");
   var26.append(var13);
   var26.append("\n  gender=");
   var26.append(var14);
   var26.append("\n  eClassId=");
   var26.append(var15);
   var26.append("\n  loginBean=");
   var26.append(var16);
   var26.append("\n   loginPwd=");
   var26.append(var9);
   var26.append("\n     pwd=");
   var26.append(var10);
   var26.append('\n');
   L.e(var26.toString());
   var var57: TPSKV = TPSKV.INSTANCE;
   TPSKV.INSTANCE.setUserIdEng(var18);
   if (!TextUtils.isEmpty(var1)) {
      var57.setToken(var1);
   }

   if (!TextUtils.isEmpty(var3)) {
      var57.setBirthday(var3);
      var57.setAge(getAge(new SimpleDateFormat("yyyy-MM-dd").parse(var3)));
   }

   if (!TextUtils.isEmpty(java.lang.String.valueOf(var2))) {
      var57.setStudentId(java.lang.String.valueOf(var2));
   }

   if (!TextUtils.isEmpty(var4)) {
      var57.setStudentName(var4);
   }

   if (!TextUtils.isEmpty(var5)) {
      var57.setPortraitUrl(var5);
   }

   if (var7 != null) {
      var57.setImei(var7);
   }

   if (!TextUtils.isEmpty(var8)) {
      var57.setLoginName(var8);
   }

   if (!TextUtils.isEmpty(var10)) {
      var57.setPassword(var10);
   }

   if (!TextUtils.isEmpty(var13)) {
      var57.setArea(var13);
   }

   if (!TextUtils.isEmpty(var14)) {
      var57.setGender(var14);
   }

   if (!TextUtils.isEmpty(var15)) {
      var57.setClassId(var15);
   }

   if (!TextUtils.isEmpty(var16)) {
      var57.setLoginInfo(var16);
   }

   if (var19 == null) {
      var2 = "";
   } else {
      var2 = var19;
   }

   var57.setVideoId(var2);
   if (var20 != null) {
      var57.setSystemLoginName(var20);
   }

   var57.setMobile(var12);
   var var24: Int;
   if (var17 != null) {
      var24 = var17;
   } else {
      var24 = 0;
   }

   var57.setOpenPage(var24);
   var2 = var57.getLoginInfo();
   var var50: StringBuilder = new StringBuilder();
   var50.append("英语跳语文存参结果:\n  token=");
   var50.append(var57.getToken());
   var50.append("\n  studentId = ");
   var50.append(var57.getStudentId());
   var50.append("\n  birthday=");
   var50.append(var57.getBirthday());
   var50.append("\n  studentName=");
   var50.append(var57.getStudentName());
   var50.append("\n  studentAvatar=");
   var50.append(var57.getPortraitUrl());
   var50.append("\n  IMEI=");
   var50.append(var57.getImei());
   var50.append("\n  isLauncher=");
   var50.append(var6);
   var50.append("\n  username=");
   var50.append(var57.getLoginName());
   var50.append("\n  engStudentId=");
   var50.append(var57.getEngStudentId());
   var50.append("\n  mobile=");
   var50.append(var57.getMobile());
   var50.append("\n  region=");
   var50.append(var57.getArea());
   var50.append("\n  gender=");
   var50.append(var57.getGender());
   var50.append("\n  eClassId=");
   var50.append(var57.getClassId());
   var50.append("\n  loginBean=");
   var50.append(var2);
   L.e(var50.toString());
   var var51: JSONObject = new JSONObject(var2);

   try {
      var var25: Boolean = var51.getBoolean("isInsure");
      var5 = var51.getString("releaseChannel");
      var24 = var51.getInt("primary");
      var var56: java.lang.String = var51.getString("power");
      var4 = var51.getString("schoolId");
      var57.setReleaseChannel(var5);
      var57.setIsInsure(var25);
      var57.setPrimaryApp(var24);
      Intrinsics.f(var56, "power");
      var57.setPowerApp(var56);
      var57.setSchoolId(var4);
      MdmUtils.Companion.getINSTANCE();
   } catch (Exception var27) {
   }

   var5 = var51.getString("isLogined");
   var4 = var51.getString("companyProtocol");
   if (var22 == -1) {
      if (TextUtils.isEmpty(var1) || TextUtils.isEmpty(var0)) {
         var var45: Postcard = ARouter.getInstance().build("/tplogin/main");
         if (var45 != null) {
            var45.navigation(var21, var23);
         }

         return;
      }

      if (var5.equals("0")) {
         var var39: Postcard = ARouter.getInstance().build("/tplogin/login_agreement");
         if (var39 != null) {
            var var40: Postcard = var39.addFlags(335544320);
            if (var40 != null) {
               var var41: Postcard = var40.withString("login_agreement_type_key", "no_pay_user_agreement");
               if (var41 != null) {
                  var var42: Postcard = var41.withString("CompanyProtocol", var4);
                  if (var42 != null) {
                     var var43: Postcard = var42.withString("loginBeanString", var2);
                     if (var43 != null) {
                        var var44: Postcard = var43.withBoolean("isfromJump", true);
                        if (var44 != null) {
                           var44.navigation(var21, var23);
                        }
                     }
                  }
               }
            }
         }

         return;
      }

      var2 = var51.getString("loginAnswerStatus");
      var1 = var51.getString("realGradeId");
      if (var2.equals("0")) {
         var var35: Postcard = ARouter.getInstance().build("/tplogin/login_security_set");
         if (var35 != null) {
            var var36: Postcard = var35.addFlags(335544320);
            if (var36 != null) {
               var var37: Postcard = var36.withBoolean("isfromJump", true);
               if (var37 != null) {
                  var var38: Postcard = var37.withString("realGradeId", var1);
                  if (var38 != null) {
                     var38.navigation(var21, var23);
                  }
               }
            }
         }

         return;
      }

      if (var1.equals("0")) {
         var var32: Postcard = ARouter.getInstance().build("/tplogin/login_infoset");
         if (var32 != null) {
            var var33: Postcard = var32.addFlags(335544320);
            if (var33 != null) {
               var var34: Postcard = var33.withBoolean("isfromJump", true);
               if (var34 != null) {
                  var34.navigation(var21, var23);
               }
            }
         }

         return;
      }

      if (Intrinsics.b(var0, "iChinese_Main")) {
         var var28: Postcard = ARouter.getInstance().build("/tphome/home_activity");
         if (var28 != null) {
            var var29: Postcard = var28.addFlags(335544320);
            if (var29 != null) {
               var29.navigation(var21, var23);
            }
         }
      } else {
         var var30: Postcard = ARouter.getInstance().build("/tplogin/main");
         if (var30 != null) {
            var var31: Postcard = var30.addFlags(335544320);
            if (var31 != null) {
               var31.navigation(var21, var23);
            }
         }
      }
   } else if (TextUtils.isEmpty(var1) || TextUtils.isEmpty(var0)) {
      var21.finish();
      return;
   }
}

public fun stopGuideToHome() {
   var var0: TPSKV = TPSKV.INSTANCE;
   TPSKV.INSTANCE.setStopGuide(true);
   var0.setHasHomeGuide();
   var0.setShowHomeChange(false);

   for (Activity var2 : mActivityList) {
      var var1: java.lang.String = var2.getComponentName().getClassName();
      Intrinsics.f(var1, "activity.componentName.className");
      if (!StringsKt.P(var1, "HomeActivity", false, 2, null)) {
         var2.finish();
      }
   }
}

private fun toLogin(code: Long?): Boolean {
   if (!AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", AppManagerKt.getApplication())) {
      ARouter.getInstance().build("/tplogin/main").addFlags(335544320).navigation();
      return true;
   } else {
      if (var0 != null) {
         var0;
      }

      if (var0 != null && var0 == 2010L || var0 != null && var0 == 401L) {
         var var1: Application = AppManagerKt.getApplication();
         var var4: java.lang.String;
         if (var1 != null) {
            var4 = var1.getPackageName();
         } else {
            var4 = null;
         }

         if (StringsKt.v(var4, "com.tpln.clauncher", false, 2, null)) {
            if (mActivityList.size() > 0) {
               var var5: java.lang.String = mActivityList.getLast().getComponentName().getClassName();
               Intrinsics.f(var5, "mActivityList.last.componentName.className");
               if (StringsKt.P(var5, "LoginActivity", false, 2, null)) {
                  var var7: StringBuilder = new StringBuilder();
                  var7.append("code=");
                  var7.append(var0);
                  L.d(var7.toString());
                  return true;
               }
            }

            var var6: Intent = new Intent("Broadcast_to_login");
            var6.setPackage("com.tpln.clauncher");
            var var2: Application = AppManagerKt.getApplication();
            if (var2 != null) {
               var2.sendBroadcast(var6);
            }
         } else {
            var var3: Intent = new Intent("Broadcast_to_login");
            var3.setPackage("com.tpln.clauncher");
            var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               var1.sendBroadcast(var3);
            }
         }
      }

      return true;
   }
}

@JvmOverloads
fun toOtherApp(var0: java.lang.String, var1: Context, var2: Boolean, var3: java.lang.String, var4: Boolean): Boolean {
   Intrinsics.g(var0, "path");
   Intrinsics.g(var1, "context");
   Intrinsics.g(var3, "appType");
   return toOtherApp$default(var0, var1, var2, var3, var4, 0, 32, null);
}

@JvmOverloads
public fun toOtherApp(path: String, context: Context, isLauncher: Boolean, appType: String, isJump: Boolean, openPage: Int): Boolean {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: aload 0
   // 001: ldc_w "path"
   // 004: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 007: aload 1
   // 008: ldc_w "context"
   // 00b: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 00e: aload 3
   // 00f: ldc_w "appType"
   // 012: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 015: new com/tpln/core/share/ShareBean
   // 018: dup
   // 019: lconst_0
   // 01a: aconst_null
   // 01b: aconst_null
   // 01c: aconst_null
   // 01d: aconst_null
   // 01e: aconst_null
   // 01f: aconst_null
   // 020: aconst_null
   // 021: aconst_null
   // 022: aconst_null
   // 023: sipush 1023
   // 026: aconst_null
   // 027: invokespecial com/tpln/core/share/ShareBean.<init> (JLjava/lang/String;Lcom/tpln/core/share/AppInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 02a: astore 7
   // 02c: getstatic com/tpln/core/storage/TPSKV.INSTANCE Lcom/tpln/core/storage/TPSKV;
   // 02f: astore 8
   // 031: aload 7
   // 033: aload 8
   // 035: invokevirtual com/tpln/core/storage/TPSKV.getLoginInfo ()Ljava/lang/String;
   // 038: invokevirtual com/tpln/core/share/ShareBean.setLoginInfo (Ljava/lang/String;)V
   // 03b: new com/tpln/core/share/AppInfo
   // 03e: dup
   // 03f: bipush 0
   // 040: aconst_null
   // 041: aconst_null
   // 042: aconst_null
   // 043: bipush 15
   // 045: aconst_null
   // 046: invokespecial com/tpln/core/share/AppInfo.<init> (ILjava/lang/String;Landroid/os/Bundle;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 049: astore 10
   // 04b: aload 10
   // 04d: bipush 2
   // 04e: invokevirtual com/tpln/core/share/AppInfo.setAppId (I)V
   // 051: new org/json/JSONObject
   // 054: dup
   // 055: invokespecial org/json/JSONObject.<init> ()V
   // 058: astore 9
   // 05a: aload 9
   // 05c: ldc_w "token"
   // 05f: aload 8
   // 061: invokevirtual com/tpln/core/storage/TPSKV.getToken ()Ljava/lang/String;
   // 064: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 067: pop
   // 068: aload 9
   // 06a: ldc_w "path"
   // 06d: ldc "iEnglish_Main"
   // 06f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 072: pop
   // 073: aload 9
   // 075: ldc_w "engStudentId"
   // 078: aload 8
   // 07a: invokevirtual com/tpln/core/storage/TPSKV.getEngStudentId ()Ljava/lang/String;
   // 07d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 080: pop
   // 081: aload 9
   // 083: ldc_w "chiStudentId"
   // 086: aload 8
   // 088: invokevirtual com/tpln/core/storage/TPSKV.getStudentId ()Ljava/lang/String;
   // 08b: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 08e: pop
   // 08f: aload 9
   // 091: ldc_w "openPageEng"
   // 094: iload 5
   // 096: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
   // 099: pop
   // 09a: aload 9
   // 09c: ldc_w "openPage"
   // 09f: iload 5
   // 0a1: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
   // 0a4: pop
   // 0a5: aload 9
   // 0a7: ldc_w "isChild"
   // 0aa: aload 8
   // 0ac: invokevirtual com/tpln/core/storage/TPSKV.getIsChild ()I
   // 0af: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
   // 0b2: pop
   // 0b3: aload 9
   // 0b5: ldc_w "IMEI"
   // 0b8: aload 8
   // 0ba: invokevirtual com/tpln/core/storage/TPSKV.getImei ()Ljava/lang/String;
   // 0bd: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 0c0: pop
   // 0c1: aload 9
   // 0c3: ldc_w "birthday"
   // 0c6: aload 8
   // 0c8: invokevirtual com/tpln/core/storage/TPSKV.getBirthday ()Ljava/lang/String;
   // 0cb: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 0ce: pop
   // 0cf: aload 9
   // 0d1: ldc_w "username"
   // 0d4: aload 8
   // 0d6: invokevirtual com/tpln/core/storage/TPSKV.getLoginName ()Ljava/lang/String;
   // 0d9: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 0dc: pop
   // 0dd: aload 9
   // 0df: ldc_w "loginPwd"
   // 0e2: aload 8
   // 0e4: invokevirtual com/tpln/core/storage/TPSKV.getPassword ()Ljava/lang/String;
   // 0e7: invokestatic com/tpln/core/utils/MD5Utils.MD5 (Ljava/lang/String;)Ljava/lang/String;
   // 0ea: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 0ed: pop
   // 0ee: aload 9
   // 0f0: ldc_w "tps_password"
   // 0f3: aload 8
   // 0f5: invokevirtual com/tpln/core/storage/TPSKV.getPassword ()Ljava/lang/String;
   // 0f8: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 0fb: pop
   // 0fc: aload 9
   // 0fe: ldc_w "studentName"
   // 101: aload 8
   // 103: invokevirtual com/tpln/core/storage/TPSKV.getStudentName ()Ljava/lang/String;
   // 106: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 109: pop
   // 10a: aload 9
   // 10c: ldc_w "studentAvatar"
   // 10f: aload 8
   // 111: invokevirtual com/tpln/core/storage/TPSKV.getPortraitUrl ()Ljava/lang/String;
   // 114: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 117: pop
   // 118: aload 9
   // 11a: ldc_w "mobile"
   // 11d: aload 8
   // 11f: invokevirtual com/tpln/core/storage/TPSKV.getMobile ()Ljava/lang/String;
   // 122: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 125: pop
   // 126: aload 9
   // 128: ldc_w "region"
   // 12b: aload 8
   // 12d: invokevirtual com/tpln/core/storage/TPSKV.getArea ()Ljava/lang/String;
   // 130: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 133: pop
   // 134: aload 9
   // 136: ldc_w "gender"
   // 139: aload 8
   // 13b: invokevirtual com/tpln/core/storage/TPSKV.getGender ()Ljava/lang/String;
   // 13e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 141: pop
   // 142: aload 9
   // 144: ldc_w "eClassId"
   // 147: aload 8
   // 149: invokevirtual com/tpln/core/storage/TPSKV.getClassId ()Ljava/lang/String;
   // 14c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 14f: pop
   // 150: aload 9
   // 152: ldc_w "readModelEng"
   // 155: aload 8
   // 157: invokevirtual com/tpln/core/storage/TPSKV.getReadModel ()Ljava/lang/String;
   // 15a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 15d: pop
   // 15e: aload 9
   // 160: ldc_w "systemLoginName"
   // 163: aload 8
   // 165: invokevirtual com/tpln/core/storage/TPSKV.getSystemLoginName ()Ljava/lang/String;
   // 168: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
   // 16b: pop
   // 16c: iload 2
   // 16d: ifeq 17a
   // 170: aload 9
   // 172: ldc_w "isLauncher"
   // 175: bipush 1
   // 176: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Z)Lorg/json/JSONObject;
   // 179: pop
   // 17a: aload 10
   // 17c: aload 9
   // 17e: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
   // 181: invokevirtual com/tpln/core/share/AppInfo.setExtraJson (Ljava/lang/String;)V
   // 184: aload 7
   // 186: aload 10
   // 188: invokevirtual com/tpln/core/share/ShareBean.setAppInfo (Lcom/tpln/core/share/AppInfo;)V
   // 18b: aload 7
   // 18d: aload 8
   // 18f: invokevirtual com/tpln/core/storage/TPSKV.getPassword ()Ljava/lang/String;
   // 192: invokevirtual com/tpln/core/share/ShareBean.setPwd (Ljava/lang/String;)V
   // 195: aload 7
   // 197: aload 8
   // 199: invokevirtual com/tpln/core/storage/TPSKV.getLoginName ()Ljava/lang/String;
   // 19c: invokevirtual com/tpln/core/share/ShareBean.setLoginName (Ljava/lang/String;)V
   // 19f: aload 7
   // 1a1: aload 8
   // 1a3: invokevirtual com/tpln/core/storage/TPSKV.getToken ()Ljava/lang/String;
   // 1a6: invokevirtual com/tpln/core/share/ShareBean.setToken (Ljava/lang/String;)V
   // 1a9: aload 7
   // 1ab: aload 8
   // 1ad: invokevirtual com/tpln/core/storage/TPSKV.getImei ()Ljava/lang/String;
   // 1b0: invokevirtual com/tpln/core/share/ShareBean.setImei (Ljava/lang/String;)V
   // 1b3: aload 7
   // 1b5: aload 7
   // 1b7: invokevirtual com/tpln/core/share/ShareBean.getPadType ()Ljava/lang/String;
   // 1ba: invokevirtual com/tpln/core/share/ShareBean.setPadType (Ljava/lang/String;)V
   // 1bd: ldc_w "应用跳转出参:"
   // 1c0: invokestatic com/tpln/core/utils/L.e (Ljava/lang/String;)V
   // 1c3: aload 7
   // 1c5: invokestatic com/tpln/core/utils/MyUtilsKt.printFormat (Lcom/tpln/core/share/ShareBean;)V
   // 1c8: getstatic com/tpln/core/share/TplnShareUtils.INSTANCE Lcom/tpln/core/share/TplnShareUtils;
   // 1cb: aload 7
   // 1cd: invokevirtual com/tpln/core/share/ShareBean.getLoginInfo ()Ljava/lang/String;
   // 1d0: aload 7
   // 1d2: invokevirtual com/tpln/core/share/ShareBean.getAppInfo ()Lcom/tpln/core/share/AppInfo;
   // 1d5: aconst_null
   // 1d6: aload 7
   // 1d8: invokevirtual com/tpln/core/share/ShareBean.getPwd ()Ljava/lang/String;
   // 1db: aload 7
   // 1dd: invokevirtual com/tpln/core/share/ShareBean.getLoginName ()Ljava/lang/String;
   // 1e0: aload 7
   // 1e2: invokevirtual com/tpln/core/share/ShareBean.getToken ()Ljava/lang/String;
   // 1e5: aload 7
   // 1e7: invokevirtual com/tpln/core/share/ShareBean.getImei ()Ljava/lang/String;
   // 1ea: aconst_null
   // 1eb: bipush 0
   // 1ec: sipush 388
   // 1ef: aconst_null
   // 1f0: invokestatic com/tpln/core/share/TplnShareUtils.updateData$default (Lcom/tpln/core/share/TplnShareUtils;Ljava/lang/String;Lcom/tpln/core/share/AppInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)I
   // 1f3: pop
   // 1f4: aload 3
   // 1f5: invokevirtual java/lang/String.hashCode ()I
   // 1f8: lookupswitch 52 5 -1627612729 267 -1266394726 220 3143044 149 728017632 102 1080396390 55
   // 22c: goto 332
   // 22f: aload 3
   // 230: ldc "readWin"
   // 232: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 235: ifne 23b
   // 238: goto 332
   // 23b: aload 1
   // 23c: getstatic com/tpln/core/R$string.package_name_reading_win I
   // 23f: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 242: astore 3
   // 243: aload 3
   // 244: ldc_w "context.getString(R.stri…package_name_reading_win)"
   // 247: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 24a: aload 1
   // 24b: getstatic com/tpln/core/R$string.appbridge_readwin I
   // 24e: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 251: astore 7
   // 253: aload 7
   // 255: ldc_w "context.getString(R.string.appbridge_readwin)"
   // 258: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 25b: goto 36a
   // 25e: aload 3
   // 25f: ldc "iChongci"
   // 261: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 264: ifne 26a
   // 267: goto 332
   // 26a: aload 1
   // 26b: getstatic com/tpln/core/R$string.package_name_ichongci I
   // 26e: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 271: astore 3
   // 272: aload 3
   // 273: ldc_w "context.getString(R.string.package_name_ichongci)"
   // 276: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 279: aload 1
   // 27a: getstatic com/tpln/core/R$string.appbridge_ichongci I
   // 27d: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 280: astore 7
   // 282: aload 7
   // 284: ldc_w "context.getString(R.string.appbridge_ichongci)"
   // 287: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 28a: goto 36a
   // 28d: aload 3
   // 28e: ldc "film"
   // 290: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 293: ifne 299
   // 296: goto 332
   // 299: invokestatic com/tpln/core/utils/AppManagerKt.getDebugConfig ()Z
   // 29c: ifeq 2b1
   // 29f: aload 1
   // 2a0: getstatic com/tpln/core/R$string.package_name_filmtest_client I
   // 2a3: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 2a6: astore 3
   // 2a7: aload 3
   // 2a8: ldc_w "{\n                contex…est_client)\n            }"
   // 2ab: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 2ae: goto 2c0
   // 2b1: aload 1
   // 2b2: getstatic com/tpln/core/R$string.package_name_film_client I
   // 2b5: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 2b8: astore 3
   // 2b9: aload 3
   // 2ba: ldc_w "{\n                contex…ilm_client)\n            }"
   // 2bd: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 2c0: aload 1
   // 2c1: getstatic com/tpln/core/R$string.appbridge_film I
   // 2c4: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 2c7: astore 7
   // 2c9: aload 7
   // 2cb: ldc_w "context.getString(R.string.appbridge_film)"
   // 2ce: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 2d1: goto 36a
   // 2d4: aload 3
   // 2d5: ldc "french"
   // 2d7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 2da: ifne 2e0
   // 2dd: goto 332
   // 2e0: aload 1
   // 2e1: getstatic com/tpln/core/R$string.package_name_readapp_client_french I
   // 2e4: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 2e7: astore 3
   // 2e8: aload 3
   // 2e9: ldc_w "context.getString(R.stri…me_readapp_client_french)"
   // 2ec: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 2ef: aload 1
   // 2f0: getstatic com/tpln/core/R$string.appbridge_eng I
   // 2f3: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 2f6: astore 7
   // 2f8: aload 7
   // 2fa: ldc_w "context.getString(R.string.appbridge_eng)"
   // 2fd: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 300: goto 36a
   // 303: aload 3
   // 304: ldc "iEnglish"
   // 306: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
   // 309: ifne 30f
   // 30c: goto 332
   // 30f: aload 1
   // 310: getstatic com/tpln/core/R$string.package_name_readapp_client I
   // 313: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 316: astore 3
   // 317: aload 3
   // 318: ldc_w "context.getString(R.stri…kage_name_readapp_client)"
   // 31b: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 31e: aload 1
   // 31f: getstatic com/tpln/core/R$string.appbridge_eng I
   // 322: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 325: astore 7
   // 327: aload 7
   // 329: ldc_w "context.getString(R.string.appbridge_eng)"
   // 32c: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 32f: goto 36a
   // 332: invokestatic com/tpln/core/utils/AppManagerKt.getDebugConfig ()Z
   // 335: ifeq 34a
   // 338: aload 1
   // 339: getstatic com/tpln/core/R$string.package_name_readapptest_client I
   // 33c: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 33f: astore 3
   // 340: aload 3
   // 341: ldc_w "{\n                contex…est_client)\n            }"
   // 344: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 347: goto 359
   // 34a: aload 1
   // 34b: getstatic com/tpln/core/R$string.package_name_readapp_client I
   // 34e: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 351: astore 3
   // 352: aload 3
   // 353: ldc_w "{\n                contex…app_client)\n            }"
   // 356: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 359: aload 1
   // 35a: getstatic com/tpln/core/R$string.appbridge_eng I
   // 35d: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
   // 360: astore 7
   // 362: aload 7
   // 364: ldc_w "context.getString(R.string.appbridge_eng)"
   // 367: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 36a: getstatic android/os/Build$VERSION.SDK_INT I
   // 36d: bipush 29
   // 36f: if_icmpge 6cc
   // 372: new java/lang/StringBuilder
   // 375: astore 9
   // 377: aload 9
   // 379: invokespecial java/lang/StringBuilder.<init> ()V
   // 37c: aload 9
   // 37e: ldc_w "toOtherApp thread:"
   // 381: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 384: pop
   // 385: aload 9
   // 387: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
   // 38a: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
   // 38d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 390: pop
   // 391: aload 9
   // 393: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 396: invokestatic com/tpln/core/utils/L.d (Ljava/lang/String;)V
   // 399: aload 8
   // 39b: invokevirtual com/tpln/core/storage/TPSKV.getToken ()Ljava/lang/String;
   // 39e: astore 11
   // 3a0: aload 8
   // 3a2: invokevirtual com/tpln/core/storage/TPSKV.getEngStudentId ()Ljava/lang/String;
   // 3a5: astore 10
   // 3a7: aload 8
   // 3a9: invokevirtual com/tpln/core/storage/TPSKV.getIsChild ()I
   // 3ac: istore 6
   // 3ae: aload 8
   // 3b0: invokevirtual com/tpln/core/storage/TPSKV.getStudentId ()Ljava/lang/String;
   // 3b3: astore 9
   // 3b5: aload 8
   // 3b7: invokevirtual com/tpln/core/storage/TPSKV.getPassword ()Ljava/lang/String;
   // 3ba: astore 12
   // 3bc: aload 8
   // 3be: invokevirtual com/tpln/core/storage/TPSKV.getSystemLoginName ()Ljava/lang/String;
   // 3c1: astore 13
   // 3c3: new java/lang/StringBuilder
   // 3c6: astore 14
   // 3c8: aload 14
   // 3ca: invokespecial java/lang/StringBuilder.<init> ()V
   // 3cd: aload 14
   // 3cf: invokestatic com/tpln/core/base/constants/ConstantsKt.getEnvPath ()Ljava/lang/String;
   // 3d2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 3d5: pop
   // 3d6: aload 14
   // 3d8: ldc_w "appBridge/mmkv"
   // 3db: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 3de: pop
   // 3df: aload 14
   // 3e1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 3e4: astore 14
   // 3e6: new java/io/File
   // 3e9: astore 15
   // 3eb: aload 15
   // 3ed: aload 14
   // 3ef: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 3f2: aload 15
   // 3f4: invokevirtual java/io/File.exists ()Z
   // 3f7: ifne 40c
   // 3fa: new java/io/File
   // 3fd: astore 15
   // 3ff: aload 15
   // 401: aload 14
   // 403: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 406: aload 15
   // 408: invokevirtual java/io/File.mkdirs ()Z
   // 40b: pop
   // 40c: aload 14
   // 40e: invokestatic com/tencent/mmkv/MMKV.initialize (Ljava/lang/String;)Ljava/lang/String;
   // 411: pop
   // 412: ldc_w "appBridge"
   // 415: bipush 2
   // 416: invokestatic com/tencent/mmkv/MMKV.mmkvWithID (Ljava/lang/String;I)Lcom/tencent/mmkv/MMKV;
   // 419: astore 14
   // 41b: aload 14
   // 41d: ldc_w "token"
   // 420: aload 11
   // 422: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 425: pop
   // 426: aload 14
   // 428: ldc_w "path"
   // 42b: aload 0
   // 42c: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 42f: pop
   // 430: aload 14
   // 432: ldc_w "engStudentId"
   // 435: aload 10
   // 437: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 43a: pop
   // 43b: aload 14
   // 43d: ldc_w "chiStudentId"
   // 440: aload 9
   // 442: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 445: pop
   // 446: aload 14
   // 448: ldc_w "openPageEng"
   // 44b: iload 5
   // 44d: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;I)Z
   // 450: pop
   // 451: aload 14
   // 453: ldc_w "isChild"
   // 456: iload 6
   // 458: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;I)Z
   // 45b: pop
   // 45c: aload 14
   // 45e: ldc_w "IMEI"
   // 461: aload 8
   // 463: invokevirtual com/tpln/core/storage/TPSKV.getImei ()Ljava/lang/String;
   // 466: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 469: pop
   // 46a: aload 14
   // 46c: ldc_w "birthday"
   // 46f: aload 8
   // 471: invokevirtual com/tpln/core/storage/TPSKV.getBirthday ()Ljava/lang/String;
   // 474: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 477: pop
   // 478: aload 14
   // 47a: ldc_w "username"
   // 47d: aload 8
   // 47f: invokevirtual com/tpln/core/storage/TPSKV.getLoginName ()Ljava/lang/String;
   // 482: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 485: pop
   // 486: aload 14
   // 488: ldc_w "loginPwd"
   // 48b: aload 12
   // 48d: invokestatic com/tpln/core/utils/MD5Utils.MD5 (Ljava/lang/String;)Ljava/lang/String;
   // 490: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 493: pop
   // 494: aload 14
   // 496: ldc_w "tps_password"
   // 499: aload 12
   // 49b: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 49e: pop
   // 49f: aload 14
   // 4a1: ldc_w "studentName"
   // 4a4: aload 8
   // 4a6: invokevirtual com/tpln/core/storage/TPSKV.getStudentName ()Ljava/lang/String;
   // 4a9: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 4ac: pop
   // 4ad: aload 14
   // 4af: ldc_w "studentAvatar"
   // 4b2: aload 8
   // 4b4: invokevirtual com/tpln/core/storage/TPSKV.getPortraitUrl ()Ljava/lang/String;
   // 4b7: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 4ba: pop
   // 4bb: aload 14
   // 4bd: ldc_w "mobile"
   // 4c0: aload 8
   // 4c2: invokevirtual com/tpln/core/storage/TPSKV.getMobile ()Ljava/lang/String;
   // 4c5: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 4c8: pop
   // 4c9: aload 14
   // 4cb: ldc_w "region"
   // 4ce: aload 8
   // 4d0: invokevirtual com/tpln/core/storage/TPSKV.getArea ()Ljava/lang/String;
   // 4d3: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 4d6: pop
   // 4d7: aload 14
   // 4d9: ldc_w "gender"
   // 4dc: aload 8
   // 4de: invokevirtual com/tpln/core/storage/TPSKV.getGender ()Ljava/lang/String;
   // 4e1: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 4e4: pop
   // 4e5: aload 14
   // 4e7: ldc_w "eClassId"
   // 4ea: aload 8
   // 4ec: invokevirtual com/tpln/core/storage/TPSKV.getClassId ()Ljava/lang/String;
   // 4ef: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 4f2: pop
   // 4f3: aload 14
   // 4f5: ldc_w "loginBean"
   // 4f8: aload 8
   // 4fa: invokevirtual com/tpln/core/storage/TPSKV.getLoginInfo ()Ljava/lang/String;
   // 4fd: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 500: pop
   // 501: aload 14
   // 503: ldc_w "readModelEng"
   // 506: aload 8
   // 508: invokevirtual com/tpln/core/storage/TPSKV.getReadModel ()Ljava/lang/String;
   // 50b: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 50e: pop
   // 50f: aload 14
   // 511: ldc_w "systemLoginName"
   // 514: aload 13
   // 516: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Ljava/lang/String;)Z
   // 519: pop
   // 51a: iload 2
   // 51b: ifeq 52b
   // 51e: aload 14
   // 520: ldc_w "isLauncher"
   // 523: bipush 1
   // 524: invokevirtual com/tencent/mmkv/MMKV.encode (Ljava/lang/String;Z)Z
   // 527: pop
   // 528: goto 52b
   // 52b: new java/lang/StringBuilder
   // 52e: astore 13
   // 530: aload 13
   // 532: invokespecial java/lang/StringBuilder.<init> ()V
   // 535: aload 13
   // 537: ldc_w "openPage:"
   // 53a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 53d: pop
   // 53e: aload 13
   // 540: iload 5
   // 542: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
   // 545: pop
   // 546: aload 13
   // 548: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 54b: invokestatic com/tpln/core/utils/L.e (Ljava/lang/String;)V
   // 54e: new java/lang/StringBuilder
   // 551: astore 13
   // 553: aload 13
   // 555: invokespecial java/lang/StringBuilder.<init> ()V
   // 558: aload 13
   // 55a: ldc_w "语文跳英语出参:\n  token="
   // 55d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 560: pop
   // 561: aload 13
   // 563: aload 11
   // 565: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 568: pop
   // 569: aload 13
   // 56b: ldc_w "\n  engStudentId = "
   // 56e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 571: pop
   // 572: aload 13
   // 574: aload 10
   // 576: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 579: pop
   // 57a: aload 13
   // 57c: ldc_w "\n  birthday="
   // 57f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 582: pop
   // 583: aload 13
   // 585: aload 8
   // 587: invokevirtual com/tpln/core/storage/TPSKV.getBirthday ()Ljava/lang/String;
   // 58a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 58d: pop
   // 58e: aload 13
   // 590: ldc_w "\n  IMEI="
   // 593: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 596: pop
   // 597: aload 13
   // 599: aload 8
   // 59b: invokevirtual com/tpln/core/storage/TPSKV.getImei ()Ljava/lang/String;
   // 59e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 5a1: pop
   // 5a2: aload 13
   // 5a4: ldc_w "\n  isChild="
   // 5a7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 5aa: pop
   // 5ab: aload 13
   // 5ad: iload 6
   // 5af: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
   // 5b2: pop
   // 5b3: aload 13
   // 5b5: ldc_w "\n  path="
   // 5b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 5bb: pop
   // 5bc: aload 13
   // 5be: aload 0
   // 5bf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 5c2: pop
   // 5c3: aload 13
   // 5c5: ldc_w "\n  isLauncher="
   // 5c8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 5cb: pop
   // 5cc: aload 13
   // 5ce: iload 2
   // 5cf: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
   // 5d2: pop
   // 5d3: aload 13
   // 5d5: ldc_w "\n  username="
   // 5d8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 5db: pop
   // 5dc: aload 13
   // 5de: aload 8
   // 5e0: invokevirtual com/tpln/core/storage/TPSKV.getLoginName ()Ljava/lang/String;
   // 5e3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 5e6: pop
   // 5e7: aload 13
   // 5e9: ldc_w "\n  studentName="
   // 5ec: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 5ef: pop
   // 5f0: aload 13
   // 5f2: aload 8
   // 5f4: invokevirtual com/tpln/core/storage/TPSKV.getStudentName ()Ljava/lang/String;
   // 5f7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 5fa: pop
   // 5fb: aload 13
   // 5fd: ldc_w "\n  studentAvatar="
   // 600: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 603: pop
   // 604: aload 13
   // 606: aload 8
   // 608: invokevirtual com/tpln/core/storage/TPSKV.getPortraitUrl ()Ljava/lang/String;
   // 60b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 60e: pop
   // 60f: aload 13
   // 611: ldc_w "\n  chiStudentId="
   // 614: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 617: pop
   // 618: aload 13
   // 61a: aload 9
   // 61c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 61f: pop
   // 620: aload 13
   // 622: ldc_w "\n  mobile="
   // 625: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 628: pop
   // 629: aload 13
   // 62b: aload 8
   // 62d: invokevirtual com/tpln/core/storage/TPSKV.getMobile ()Ljava/lang/String;
   // 630: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 633: pop
   // 634: aload 13
   // 636: ldc_w "\n  region="
   // 639: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 63c: pop
   // 63d: aload 13
   // 63f: aload 8
   // 641: invokevirtual com/tpln/core/storage/TPSKV.getArea ()Ljava/lang/String;
   // 644: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 647: pop
   // 648: aload 13
   // 64a: ldc_w "\n  gender="
   // 64d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 650: pop
   // 651: aload 13
   // 653: aload 8
   // 655: invokevirtual com/tpln/core/storage/TPSKV.getGender ()Ljava/lang/String;
   // 658: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 65b: pop
   // 65c: aload 13
   // 65e: ldc_w "\n  eClassId="
   // 661: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 664: pop
   // 665: aload 13
   // 667: aload 8
   // 669: invokevirtual com/tpln/core/storage/TPSKV.getClassId ()Ljava/lang/String;
   // 66c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 66f: pop
   // 670: aload 13
   // 672: ldc_w "\n  loginBean="
   // 675: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 678: pop
   // 679: aload 13
   // 67b: aload 8
   // 67d: invokevirtual com/tpln/core/storage/TPSKV.getLoginInfo ()Ljava/lang/String;
   // 680: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 683: pop
   // 684: aload 13
   // 686: ldc_w "  loginPwd="
   // 689: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 68c: pop
   // 68d: aload 13
   // 68f: aload 12
   // 691: invokestatic com/tpln/core/utils/MD5Utils.MD5 (Ljava/lang/String;)Ljava/lang/String;
   // 694: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 697: pop
   // 698: aload 13
   // 69a: ldc_w "   pwd="
   // 69d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 6a0: pop
   // 6a1: aload 13
   // 6a3: aload 12
   // 6a5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 6a8: pop
   // 6a9: aload 13
   // 6ab: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 6ae: invokestatic com/tpln/core/utils/L.e (Ljava/lang/String;)V
   // 6b1: getstatic com/tpln/core/storage/TPS.INSTANCE Lcom/tpln/core/storage/TPS;
   // 6b4: invokevirtual com/tpln/core/storage/TPS.initMMKV ()V
   // 6b7: goto 6cc
   // 6ba: astore 0
   // 6bb: getstatic com/tpln/core/storage/TPS.INSTANCE Lcom/tpln/core/storage/TPS;
   // 6be: invokevirtual com/tpln/core/storage/TPS.initMMKV ()V
   // 6c1: aload 0
   // 6c2: athrow
   // 6c3: astore 0
   // 6c4: getstatic com/tpln/core/storage/TPS.INSTANCE Lcom/tpln/core/storage/TPS;
   // 6c7: invokevirtual com/tpln/core/storage/TPS.initMMKV ()V
   // 6ca: bipush 0
   // 6cb: ireturn
   // 6cc: aload 3
   // 6cd: aload 1
   // 6ce: invokestatic com/tpln/core/utils/AppInstallUtilsKt.isInstallApkByName (Ljava/lang/String;Landroid/content/Context;)Z
   // 6d1: ifeq 709
   // 6d4: iload 4
   // 6d6: ifeq 709
   // 6d9: new android/content/Intent
   // 6dc: astore 8
   // 6de: aload 8
   // 6e0: invokespecial android/content/Intent.<init> ()V
   // 6e3: aload 8
   // 6e5: ldc_w 268435456
   // 6e8: invokevirtual android/content/Intent.setFlags (I)Landroid/content/Intent;
   // 6eb: pop
   // 6ec: new android/content/ComponentName
   // 6ef: astore 0
   // 6f0: aload 0
   // 6f1: aload 3
   // 6f2: aload 7
   // 6f4: invokespecial android/content/ComponentName.<init> (Ljava/lang/String;Ljava/lang/String;)V
   // 6f7: aload 8
   // 6f9: aload 0
   // 6fa: invokevirtual android/content/Intent.setComponent (Landroid/content/ComponentName;)Landroid/content/Intent;
   // 6fd: pop
   // 6fe: aload 1
   // 6ff: aload 8
   // 701: invokevirtual android/content/Context.startActivity (Landroid/content/Intent;)V
   // 704: bipush 1
   // 705: istore 2
   // 706: goto 70b
   // 709: bipush 0
   // 70a: istore 2
   // 70b: iload 2
   // 70c: ireturn
   // 70d: astore 0
   // 70e: bipush 0
   // 70f: ireturn
}

@JvmSynthetic
fun `toOtherApp$default`(var0: java.lang.String, var1: Context, var2: Boolean, var3: java.lang.String, var4: Boolean, var5: Int, var6: Int, var7: Any): Boolean {
   if ((var6 and 32) != 0) {
      var5 = 0;
   }

   return toOtherApp(var0, var1, var2, var3, var4, var5);
}

