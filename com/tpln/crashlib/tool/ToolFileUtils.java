package com.tpln.crashlib.tool;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ToolFileUtils {
   public static boolean copyFile(File var0, File var1) {
      if (var0 != null && var1 != null) {
         if (var1.exists()) {
            var1.delete();
         }

         if (!createOrExistsDir(var1.getParentFile())) {
            return false;
         } else {
            try {
               var1.createNewFile();
            } catch (IOException var4) {
               var4.printStackTrace();
            }

            try {
               FileInputStream var2 = new FileInputStream(var0);
               var7 = var2.getChannel();
               FileOutputStream var9 = new FileOutputStream(var1);
               var8 = var9.getChannel();
               var7.transferTo(0L, var7.size(), var8);
            } catch (FileNotFoundException var5) {
               var5.printStackTrace();
               return false;
            } catch (IOException var6) {
               var6.printStackTrace();
               return false;
            }

            try {
               var7.close();
               var8.close();
            } catch (IOException var3) {
               var3.printStackTrace();
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean createOrExistsDir(File var0) {
      boolean var1;
      if (var0 == null || (var0.exists() ? !var0.isDirectory() : !var0.mkdirs())) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void deleteAllFiles(File var0) {
      File[] var6 = var0.listFiles();
      if (var6 != null) {
         for (File var3 : var6) {
            if (var3.isDirectory()) {
               deleteAllFiles(var3);

               try {
                  var3.delete();
               } catch (Exception var4) {
                  boolean var10001 = false;
               }
            } else if (var3.exists()) {
               deleteAllFiles(var3);

               try {
                  var3.delete();
               } catch (Exception var5) {
                  boolean var7 = false;
               }
            }
         }
      }
   }

   public static boolean deleteFile(File var0) {
      boolean var1;
      if (var0 == null || var0.exists() && (!var0.isFile() || !var0.delete())) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean deleteFile(String var0) {
      File var1 = new File(var0);
      return var1.exists() && var1.isFile() && var1.delete();
   }

   private static String getCachePath(Context var0) {
      String var1;
      if (!"mounted".equals(Environment.getExternalStorageState()) && Environment.isExternalStorageRemovable()) {
         var1 = var0.getCacheDir().getAbsolutePath();
      } else if (var0.getExternalCacheDir() != null) {
         var1 = var0.getExternalCacheDir().getAbsolutePath();
      } else {
         var1 = var0.getCacheDir().getAbsolutePath();
      }

      return var1;
   }

   public static List<File> getCrashFileList(Context var0) {
      File var3 = new File(getCrashLogPath(var0));
      ArrayList var5 = new ArrayList();
      File[] var6 = var3.listFiles();
      if (var6 != null && var6.length > 0) {
         for (File var4 : var6) {
            if (var4.isFile()) {
               var5.add(var4);
            }
         }
      }

      return var5;
   }

   public static String getCrashLogPath(Context var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(getCachePath(var0));
      var1.append(File.separator);
      var1.append("crashLogs");
      return var1.toString();
   }

   public static String getCrashPicPath(Context var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(getCachePath(var0));
      var1.append(File.separator);
      var1.append("crashPics");
      String var3 = var1.toString();
      File var2 = new File(var3);
      if (!var2.exists()) {
         var2.mkdirs();
      }

      return var3;
   }

   public static String getCrashSharePath() {
      StringBuilder var0 = new StringBuilder();
      var0.append(Environment.getExternalStorageDirectory());
      var0.append("");
      String var1 = var0.toString();
      File var2 = new File(var1);
      if (!var2.exists()) {
         var2.mkdirs();
      }

      return var1;
   }

   public static String readFile2String(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc ""
      // 02: astore 1
      // 03: new java/io/FileInputStream
      // 06: astore 3
      // 07: aload 3
      // 08: aload 0
      // 09: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
      // 0c: aconst_null
      // 0d: astore 0
      // 0e: new java/io/InputStreamReader
      // 11: astore 2
      // 12: aload 2
      // 13: aload 3
      // 14: ldc "utf-8"
      // 16: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;Ljava/lang/String;)V
      // 19: aload 2
      // 1a: astore 0
      // 1b: goto 23
      // 1e: astore 2
      // 1f: aload 2
      // 20: invokevirtual java/io/UnsupportedEncodingException.printStackTrace ()V
      // 23: new java/io/BufferedReader
      // 26: astore 2
      // 27: aload 2
      // 28: aload 0
      // 29: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 2c: new java/lang/StringBuilder
      // 2f: astore 0
      // 30: aload 0
      // 31: ldc ""
      // 33: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 36: aload 2
      // 37: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 3a: astore 3
      // 3b: aload 3
      // 3c: ifnull 54
      // 3f: aload 0
      // 40: aload 3
      // 41: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 44: pop
      // 45: aload 0
      // 46: ldc "\n"
      // 48: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4b: pop
      // 4c: goto 36
      // 4f: astore 2
      // 50: aload 2
      // 51: invokevirtual java/io/IOException.printStackTrace ()V
      // 54: aload 0
      // 55: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 58: astore 0
      // 59: goto 63
      // 5c: astore 0
      // 5d: aload 0
      // 5e: invokevirtual java/lang/Exception.printStackTrace ()V
      // 61: aload 1
      // 62: astore 0
      // 63: aload 0
      // 64: areturn
   }

   public static void renameFile(String var0, String var1) {
      new File(var0).renameTo(new File(var1));
   }
}
