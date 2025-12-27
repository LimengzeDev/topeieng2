package com.tpln.crashlib.crash;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.Build.VERSION;
import com.tpln.core.utils.L;
import com.tpln.crashlib.R;
import com.tpln.crashlib.tool.NetDeviceUtils;
import com.tpln.crashlib.tool.ToolAppManager;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class CrashFileUtils {
   private static final String CRASH_REPORTER_EXTENSION = ".txt";
   private static String crashHead;
   private static String crashMem;
   private static String crashThread;
   private static String crashTime;
   private static final SimpleDateFormat dataFormat = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss", Locale.CHINA);
   private static String headContent;
   private static String versionCode;
   private static String versionName;

   private static String dumpExceptionToFile(Context param0, Throwable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 3
      // 002: aconst_null
      // 003: astore 4
      // 005: aload 4
      // 007: astore 2
      // 008: new java/io/File
      // 00b: astore 5
      // 00d: aload 4
      // 00f: astore 2
      // 010: aload 5
      // 012: aload 0
      // 013: invokestatic com/tpln/crashlib/tool/ToolFileUtils.getCrashLogPath (Landroid/content/Context;)Ljava/lang/String;
      // 016: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 019: aload 4
      // 01b: astore 2
      // 01c: aload 5
      // 01e: invokevirtual java/io/File.exists ()Z
      // 021: ifne 032
      // 024: aload 4
      // 026: astore 2
      // 027: aload 5
      // 029: invokevirtual java/io/File.mkdirs ()Z
      // 02c: ifne 032
      // 02f: ldc ""
      // 031: areturn
      // 032: aload 4
      // 034: astore 2
      // 035: new java/lang/StringBuilder
      // 038: astore 0
      // 039: aload 4
      // 03b: astore 2
      // 03c: aload 0
      // 03d: invokespecial java/lang/StringBuilder.<init> ()V
      // 040: aload 4
      // 042: astore 2
      // 043: aload 0
      // 044: getstatic com/tpln/crashlib/crash/CrashFileUtils.crashTime Ljava/lang/String;
      // 047: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04a: pop
      // 04b: aload 4
      // 04d: astore 2
      // 04e: aload 0
      // 04f: ldc ".txt"
      // 051: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 054: pop
      // 055: aload 4
      // 057: astore 2
      // 058: aload 0
      // 059: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 05c: astore 7
      // 05e: aload 4
      // 060: astore 2
      // 061: new java/io/File
      // 064: astore 6
      // 066: aload 4
      // 068: astore 2
      // 069: aload 6
      // 06b: aload 5
      // 06d: aload 7
      // 06f: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 072: aload 4
      // 074: astore 2
      // 075: aload 6
      // 077: invokevirtual java/io/File.exists ()Z
      // 07a: ifne 08b
      // 07d: aload 4
      // 07f: astore 2
      // 080: aload 6
      // 082: invokevirtual java/io/File.createNewFile ()Z
      // 085: ifne 08b
      // 088: ldc ""
      // 08a: areturn
      // 08b: aload 4
      // 08d: astore 2
      // 08e: new java/lang/StringBuilder
      // 091: astore 0
      // 092: aload 4
      // 094: astore 2
      // 095: aload 0
      // 096: invokespecial java/lang/StringBuilder.<init> ()V
      // 099: aload 4
      // 09b: astore 2
      // 09c: aload 0
      // 09d: ldc "保存异常的log文件名称："
      // 09f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a2: pop
      // 0a3: aload 4
      // 0a5: astore 2
      // 0a6: aload 0
      // 0a7: aload 7
      // 0a9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ac: pop
      // 0ad: aload 4
      // 0af: astore 2
      // 0b0: ldc "CrashHandler"
      // 0b2: aload 0
      // 0b3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0b6: invokestatic com/tpln/core/utils/L.il (Ljava/lang/String;Ljava/lang/String;)V
      // 0b9: aload 4
      // 0bb: astore 2
      // 0bc: new java/lang/StringBuilder
      // 0bf: astore 0
      // 0c0: aload 4
      // 0c2: astore 2
      // 0c3: aload 0
      // 0c4: invokespecial java/lang/StringBuilder.<init> ()V
      // 0c7: aload 4
      // 0c9: astore 2
      // 0ca: aload 0
      // 0cb: ldc "保存异常的log文件file："
      // 0cd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d0: pop
      // 0d1: aload 4
      // 0d3: astore 2
      // 0d4: aload 0
      // 0d5: aload 6
      // 0d7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0da: pop
      // 0db: aload 4
      // 0dd: astore 2
      // 0de: ldc "CrashHandler"
      // 0e0: aload 0
      // 0e1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0e4: invokestatic com/tpln/core/utils/L.il (Ljava/lang/String;Ljava/lang/String;)V
      // 0e7: aload 4
      // 0e9: astore 2
      // 0ea: new java/io/PrintWriter
      // 0ed: astore 0
      // 0ee: aload 4
      // 0f0: astore 2
      // 0f1: new java/io/BufferedWriter
      // 0f4: astore 7
      // 0f6: aload 4
      // 0f8: astore 2
      // 0f9: new java/io/FileWriter
      // 0fc: astore 8
      // 0fe: aload 4
      // 100: astore 2
      // 101: aload 8
      // 103: aload 6
      // 105: invokespecial java/io/FileWriter.<init> (Ljava/io/File;)V
      // 108: aload 4
      // 10a: astore 2
      // 10b: aload 7
      // 10d: aload 8
      // 10f: invokespecial java/io/BufferedWriter.<init> (Ljava/io/Writer;)V
      // 112: aload 4
      // 114: astore 2
      // 115: aload 0
      // 116: aload 7
      // 118: invokespecial java/io/PrintWriter.<init> (Ljava/io/Writer;)V
      // 11b: getstatic com/tpln/crashlib/crash/CrashFileUtils.headContent Ljava/lang/String;
      // 11e: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 121: ifne 12b
      // 124: aload 0
      // 125: getstatic com/tpln/crashlib/crash/CrashFileUtils.headContent Ljava/lang/String;
      // 128: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
      // 12b: aload 0
      // 12c: getstatic com/tpln/crashlib/crash/CrashFileUtils.crashHead Ljava/lang/String;
      // 12f: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
      // 132: aload 0
      // 133: getstatic com/tpln/crashlib/crash/CrashFileUtils.crashThread Ljava/lang/String;
      // 136: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
      // 139: aload 1
      // 13a: aload 0
      // 13b: invokevirtual java/lang/Throwable.printStackTrace (Ljava/io/PrintWriter;)V
      // 13e: aload 1
      // 13f: invokevirtual java/lang/Throwable.getCause ()Ljava/lang/Throwable;
      // 142: astore 2
      // 143: aload 2
      // 144: ifnull 154
      // 147: aload 2
      // 148: aload 0
      // 149: invokevirtual java/lang/Throwable.printStackTrace (Ljava/io/PrintWriter;)V
      // 14c: aload 2
      // 14d: invokevirtual java/lang/Throwable.getCause ()Ljava/lang/Throwable;
      // 150: astore 2
      // 151: goto 143
      // 154: aload 1
      // 155: invokevirtual java/lang/Throwable.toString ()Ljava/lang/String;
      // 158: ldc ":"
      // 15a: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 15d: ifeq 16f
      // 160: aload 1
      // 161: invokevirtual java/lang/Throwable.toString ()Ljava/lang/String;
      // 164: ldc ":"
      // 166: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 169: bipush 0
      // 16a: aaload
      // 16b: astore 1
      // 16c: goto 172
      // 16f: ldc "java.lang.Exception"
      // 171: astore 1
      // 172: new java/lang/StringBuilder
      // 175: astore 2
      // 176: aload 2
      // 177: invokespecial java/lang/StringBuilder.<init> ()V
      // 17a: aload 2
      // 17b: getstatic com/tpln/crashlib/crash/CrashFileUtils.crashTime Ljava/lang/String;
      // 17e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 181: pop
      // 182: aload 2
      // 183: ldc "_"
      // 185: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 188: pop
      // 189: aload 2
      // 18a: aload 1
      // 18b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 18e: pop
      // 18f: aload 2
      // 190: ldc ".txt"
      // 192: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 195: pop
      // 196: aload 2
      // 197: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 19a: astore 2
      // 19b: new java/io/File
      // 19e: astore 1
      // 19f: aload 1
      // 1a0: aload 5
      // 1a2: aload 2
      // 1a3: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 1a6: aload 6
      // 1a8: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1ab: aload 1
      // 1ac: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1af: invokestatic com/tpln/crashlib/tool/ToolFileUtils.renameFile (Ljava/lang/String;Ljava/lang/String;)V
      // 1b2: new java/lang/StringBuilder
      // 1b5: astore 2
      // 1b6: aload 2
      // 1b7: invokespecial java/lang/StringBuilder.<init> ()V
      // 1ba: aload 2
      // 1bb: ldc "保存异常的log文件路径："
      // 1bd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1c0: pop
      // 1c1: aload 2
      // 1c2: aload 6
      // 1c4: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1c7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1ca: pop
      // 1cb: aload 2
      // 1cc: ldc "----新路径---"
      // 1ce: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1d1: pop
      // 1d2: aload 2
      // 1d3: aload 1
      // 1d4: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1d7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1da: pop
      // 1db: ldc "CrashHandler"
      // 1dd: aload 2
      // 1de: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1e1: invokestatic com/tpln/core/utils/L.il (Ljava/lang/String;Ljava/lang/String;)V
      // 1e4: aload 1
      // 1e5: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 1e8: astore 1
      // 1e9: aload 0
      // 1ea: invokevirtual java/io/PrintWriter.close ()V
      // 1ed: aload 1
      // 1ee: areturn
      // 1ef: astore 1
      // 1f0: aload 0
      // 1f1: astore 2
      // 1f2: aload 1
      // 1f3: astore 0
      // 1f4: goto 238
      // 1f7: astore 1
      // 1f8: goto 202
      // 1fb: astore 0
      // 1fc: goto 238
      // 1ff: astore 1
      // 200: aload 3
      // 201: astore 0
      // 202: aload 0
      // 203: astore 2
      // 204: new java/lang/StringBuilder
      // 207: astore 3
      // 208: aload 0
      // 209: astore 2
      // 20a: aload 3
      // 20b: invokespecial java/lang/StringBuilder.<init> ()V
      // 20e: aload 0
      // 20f: astore 2
      // 210: aload 3
      // 211: ldc "保存日志失败："
      // 213: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 216: pop
      // 217: aload 0
      // 218: astore 2
      // 219: aload 3
      // 21a: aload 1
      // 21b: invokevirtual java/lang/Exception.toString ()Ljava/lang/String;
      // 21e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 221: pop
      // 222: aload 0
      // 223: astore 2
      // 224: ldc "CrashHandler"
      // 226: aload 3
      // 227: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 22a: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
      // 22d: aload 0
      // 22e: ifnull 235
      // 231: aload 0
      // 232: invokevirtual java/io/PrintWriter.close ()V
      // 235: ldc ""
      // 237: areturn
      // 238: aload 2
      // 239: ifnull 240
      // 23c: aload 2
      // 23d: invokevirtual java/io/PrintWriter.close ()V
      // 240: aload 0
      // 241: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Deprecated
   private static String getCrashFilePath(Context var0) {
      String var2 = null;
      String var1 = var2;

      IOException var10000;
      label102: {
         StringBuilder var3;
         try {
            var3 = new StringBuilder;
         } catch (IOException var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label102;
         }

         var1 = var2;

         try {
            var3./* $VF: Unable to resugar constructor */<init>();
         } catch (IOException var13) {
            var10000 = var13;
            boolean var19 = false;
            break label102;
         }

         var1 = var2;

         try {
            var3.append(Environment.getExternalStorageDirectory().getCanonicalPath());
         } catch (IOException var12) {
            var10000 = var12;
            boolean var20 = false;
            break label102;
         }

         var1 = var2;

         try {
            var3.append("/");
         } catch (IOException var11) {
            var10000 = var11;
            boolean var21 = false;
            break label102;
         }

         var1 = var2;

         try {
            var3.append(var0.getResources().getString(R.string.app_name));
         } catch (IOException var10) {
            var10000 = var10;
            boolean var22 = false;
            break label102;
         }

         var1 = var2;

         try {
            var3.append("/Crash/");
         } catch (IOException var9) {
            var10000 = var9;
            boolean var23 = false;
            break label102;
         }

         var1 = var2;

         try {
            var15 = var3.toString();
         } catch (IOException var8) {
            var10000 = var8;
            boolean var24 = false;
            break label102;
         }

         var1 = var15;

         try {
            var18 = new File;
         } catch (IOException var7) {
            var10000 = var7;
            boolean var25 = false;
            break label102;
         }

         var1 = var15;

         try {
            var18./* $VF: Unable to resugar constructor */<init>(var15);
         } catch (IOException var6) {
            var10000 = var6;
            boolean var26 = false;
            break label102;
         }

         var1 = var15;
         var2 = var15;

         try {
            if (var18.exists()) {
               return var2;
            }
         } catch (IOException var5) {
            var10000 = var5;
            boolean var27 = false;
            break label102;
         }

         var1 = var15;

         try {
            var18.mkdirs();
            return var15;
         } catch (IOException var4) {
            var10000 = var4;
            boolean var28 = false;
         }
      }

      IOException var16 = var10000;
      var16.printStackTrace();
      return var1;
   }

   @Deprecated
   public static String[] getCrashReportFiles(Context var0) {
      String[] var5 = new File(getCrashFilePath(var0)).list();
      int var2 = var5.length;
      String[] var4 = new String[var2];

      for (int var1 = 0; var1 < var2; var1++) {
         StringBuilder var3 = new StringBuilder();
         var3.append(getCrashFilePath(var0));
         var3.append(var5[var1]);
         var4[var1] = var3.toString();
      }

      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void initCrashHead(Context var0) {
      crashTime = dataFormat.format(new Date(System.currentTimeMillis()));

      label24: {
         NameNotFoundException var10000;
         label28: {
            try {
               var3 = var0.getPackageManager().getPackageInfo(var0.getPackageName(), 16384);
            } catch (NameNotFoundException var2) {
               var10000 = var2;
               boolean var10001 = false;
               break label28;
            }

            if (var3 == null) {
               break label24;
            }

            try {
               versionName = var3.versionName;
               versionCode = String.valueOf(var3.versionCode);
               break label24;
            } catch (NameNotFoundException var1) {
               var10000 = var1;
               boolean var6 = false;
            }
         }

         NameNotFoundException var4 = var10000;
         var4.printStackTrace();
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("\n崩溃的时间:");
      var5.append(crashTime);
      var5.append("\n是否root:");
      var5.append(NetDeviceUtils.isDeviceRooted());
      var5.append("\n系统硬件商:");
      var5.append(NetDeviceUtils.getManufacturer());
      var5.append("\n设备的品牌:");
      var5.append(NetDeviceUtils.getBrand());
      var5.append("\n手机的型号:");
      var5.append(NetDeviceUtils.getModel());
      var5.append("\n设备版本号:");
      var5.append(NetDeviceUtils.getId());
      var5.append("\nCPU的类型:");
      var5.append(NetDeviceUtils.getCpuType());
      var5.append("\n系统的版本:");
      var5.append(NetDeviceUtils.getSDKVersionName());
      var5.append("\n系统版本值:");
      var5.append(NetDeviceUtils.getSDKVersionCode());
      var5.append("\n当前的版本:");
      var5.append(versionName);
      var5.append("—");
      var5.append(versionCode);
      var5.append("\n\n");
      crashHead = var5.toString();
   }

   private static void initPhoneHead(Context var0) {
      StringBuilder var3 = new StringBuilder();
      var3.append("手机内存分析:");
      MemoryUtils.PssInfo var4 = MemoryUtils.getAppPssInfo(var0, MemoryUtils.getCurrentPid());
      var3.append("\ndalvik堆大小:");
      var3.append(MemoryUtils.getFormatSize((double)var4.dalvikPss));
      var3.append("\n手机堆大小:");
      var3.append(MemoryUtils.getFormatSize((double)var4.nativePss));
      var3.append("\nPSS内存使用量:");
      var3.append(MemoryUtils.getFormatSize((double)var4.totalPss));
      var3.append("\n其他比例大小:");
      var3.append(MemoryUtils.getFormatSize((double)var4.otherPss));
      MemoryUtils.DalvikHeapMem var5 = MemoryUtils.getAppDalvikHeapMem();
      var3.append("\n已用内存:");
      var3.append(MemoryUtils.getFormatSize((double)var5.allocated));
      var3.append("\n最大内存:");
      var3.append(MemoryUtils.getFormatSize((double)var5.maxMem));
      var3.append("\n空闲内存:");
      var3.append(MemoryUtils.getFormatSize((double)var5.freeMem));
      long var1 = MemoryUtils.getAppTotalDalvikHeapSize(var0);
      var3.append("\n应用占用内存:");
      var3.append(MemoryUtils.getFormatSize((double)var1));
      var3.append("\n\n");
      crashMem = var3.toString();
   }

   private static void initThreadHead(Context var0, Throwable var1) {
      StringBuilder var4 = new StringBuilder();
      var4.append("该App信息:");
      String var2 = ProcessUtils.getCurrentProcessName(var0);
      if (var2 != null) {
         var4.append("\nApp进程名称:");
         var4.append(var2);
      }

      var4.append("\n进程号:");
      var4.append(Process.myPid());
      var4.append("\n当前线程号:");
      var4.append(Process.myTid());
      var4.append("\n当前调用该进程的用户号:");
      var4.append(Process.myUid());
      var4.append("\n当前线程ID:");
      var4.append(Thread.currentThread().getId());
      var4.append("\n当前线程名称:");
      var4.append(Thread.currentThread().getName());
      var4.append("\n主线程ID:");
      var4.append(var0.getMainLooper().getThread().getId());
      var4.append("\n主线程名称:");
      var4.append(var0.getMainLooper().getThread().getName());
      var4.append("\n主线程优先级:");
      var4.append(var0.getMainLooper().getThread().getPriority());
      Activity var3 = ToolAppManager.getAppManager().currentActivity();
      if (var3 != null) {
         var4.append("\n当前Activity名称:");
         var4.append(var3.getComponentName().getClassName());
         var4.append("\n当前Activity所在栈的ID:");
         var4.append(var3.getTaskId());
      }

      var4.append("\n\n");
      crashThread = var4.toString();
   }

   private static StackTraceElement parseThrowable(Throwable var0, Context var1) {
      if (var0 != null && var0.getStackTrace() != null && var0.getStackTrace().length != 0) {
         if (var1 == null) {
            return null;
         } else {
            StackTraceElement[] var4 = var0.getStackTrace();
            String var9 = var1.getPackageName();

            for (StackTraceElement var7 : var4) {
               if (var7.getClassName().contains(var9)) {
                  String var10 = var7.getClassName();
                  String var6 = var7.getFileName();
                  int var12 = var7.getLineNumber();
                  String var14 = var7.getMethodName();
                  StringBuilder var5 = new StringBuilder();
                  var5.append("printThrowable----1--");
                  var5.append(var10);
                  var5.append("----");
                  var5.append(var6);
                  var5.append("------");
                  var5.append(var12);
                  var5.append("----");
                  var5.append(var14);
                  L.i(var5.toString());
                  return var7;
               }
            }

            StackTraceElement var16 = var4[0];
            String var15 = var16.getClassName();
            String var11 = var16.getFileName();
            int var13 = var16.getLineNumber();
            String var8 = var16.getMethodName();
            StringBuilder var17 = new StringBuilder();
            var17.append("printThrowable----2--");
            var17.append(var15);
            var17.append("----");
            var17.append(var11);
            var17.append("------");
            var17.append(var13);
            var17.append("----");
            var17.append(var8);
            L.i(var17.toString());
            return var16;
         }
      } else {
         return null;
      }
   }

   public static void print(Throwable var0) {
      for (StackTraceElement var6 : var0.getStackTrace()) {
         String var4 = var6.getClassName();
         String var5 = var6.getFileName();
         int var3 = var6.getLineNumber();
         String var9 = var6.getMethodName();
         StringBuilder var7 = new StringBuilder();
         var7.append("printThrowable------");
         var7.append(var4);
         var7.append("----");
         var7.append(var5);
         var7.append("------");
         var7.append(var3);
         var7.append("----");
         var7.append(var9);
         L.i(var7.toString());
      }
   }

   public static String saveCrashInfoInFile(Context var0, Throwable var1) {
      initCrashHead(var0);
      initThreadHead(var0, var1);
      return dumpExceptionToFile(var0, var1);
   }

   @Deprecated
   public static void saveCrashInfoToFile(Context var0, Throwable var1) {
      StringWriter var4 = new StringWriter();
      PrintWriter var3 = new PrintWriter(var4);
      var1.printStackTrace(var3);

      for (Throwable var2 = var1.getCause(); var2 != null; var2 = var2.getCause()) {
         var2.printStackTrace(var3);
      }

      String var11 = var4.toString();
      var3.close();
      StringBuilder var9 = new StringBuilder();
      String var10 = dataFormat.format(new Date());
      var9.append("TIME:");
      var9.append(var10);
      var9.append("\nAPPLICATION_ID:");
      var9.append("me.weishu.freereflection");
      var9.append("\nVERSION_CODE:");
      var9.append(1);
      var9.append("\nVERSION_NAME:");
      var9.append("1.0");
      var9.append("\nBUILD_TYPE:");
      var9.append("release");
      var9.append("\nMODEL:");
      var9.append(Build.MODEL);
      var9.append("\nRELEASE:");
      var9.append(VERSION.RELEASE);
      var9.append("\nSDK:");
      var9.append(VERSION.SDK_INT);
      var9.append("\nEXCEPTION:");
      var9.append(var1.getLocalizedMessage());
      var9.append("\nSTACK_TRACE:");
      var9.append(var11);
      String var6 = getCrashFilePath(var0);
      if (var6 != null && var6.length() > 0) {
         try {
            StringBuilder var7 = new StringBuilder();
            var7.append("handleException---输出路径-----");
            var7.append(var6);
            L.wl("CrashHandler", var7.toString());
            StringBuilder var8 = new StringBuilder();
            var8.append(var6);
            var8.append(var10);
            var8.append(".txt");
            FileWriter var12 = new FileWriter(var8.toString());
            var12.write(var9.toString());
            var12.flush();
            var12.close();
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }
   }

   public static void setHeadContent(String var0) {
      headContent = var0;
   }
}
