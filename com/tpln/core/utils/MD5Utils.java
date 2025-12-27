package com.tpln.core.utils;

import java.io.File;
import java.security.MessageDigest;

public class MD5Utils {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String MD5(String var0) {
      char[] var6 = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

      Exception var10000;
      label32: {
         int var3;
         char[] var13;
         try {
            byte[] var7 = var0.getBytes();
            MessageDigest var10 = MessageDigest.getInstance("MD5");
            var10.update(var7);
            var11 = var10.digest();
            var3 = var11.length;
            var13 = new char[var3 * 2];
         } catch (Exception var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label32;
         }

         int var1 = 0;

         for (int var2 = 0; var1 < var3; var1++) {
            byte var5 = var11[var1];
            int var4 = var2 + 1;
            var13[var2] = var6[var5 >>> 4 & 15];
            var2 = var4 + 1;
            var13[var4] = var6[var5 & 15];
         }

         try {
            return new String(var13);
         } catch (Exception var8) {
            var10000 = var8;
            boolean var14 = false;
         }
      }

      Exception var12 = var10000;
      var12.printStackTrace();
      return null;
   }

   public static String exChange(String var0) {
      StringBuilder var3 = new StringBuilder();
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length(); var2++) {
            char var1 = var0.charAt(var2);
            if (Character.isUpperCase(var1)) {
               var3.append(Character.toLowerCase(var1));
            } else if (Character.isLowerCase(var1)) {
               var3.append(Character.toUpperCase(var1));
            } else {
               var3.append(var1);
            }
         }
      }

      return var3.toString();
   }

   public static String fileGetMD5(File param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 3
      // 02: ldc "MD5"
      // 04: invokestatic java/security/MessageDigest.getInstance (Ljava/lang/String;)Ljava/security/MessageDigest;
      // 07: astore 4
      // 09: new java/io/FileInputStream
      // 0c: astore 2
      // 0d: aload 2
      // 0e: aload 0
      // 0f: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 12: aload 2
      // 13: astore 0
      // 14: sipush 2048
      // 17: newarray 8
      // 19: astore 3
      // 1a: aload 2
      // 1b: astore 0
      // 1c: aload 2
      // 1d: aload 3
      // 1e: invokevirtual java/io/FileInputStream.read ([B)I
      // 21: istore 1
      // 22: iload 1
      // 23: bipush -1
      // 24: if_icmpeq 34
      // 27: aload 2
      // 28: astore 0
      // 29: aload 4
      // 2b: aload 3
      // 2c: bipush 0
      // 2d: iload 1
      // 2e: invokevirtual java/security/MessageDigest.update ([BII)V
      // 31: goto 1a
      // 34: aload 2
      // 35: astore 0
      // 36: aload 4
      // 38: invokevirtual java/security/MessageDigest.digest ()[B
      // 3b: invokestatic com/tpln/core/utils/MD5Utils.getHexString ([B)Ljava/lang/String;
      // 3e: invokestatic com/tpln/core/utils/MD5Utils.exChange (Ljava/lang/String;)Ljava/lang/String;
      // 41: astore 3
      // 42: aload 2
      // 43: invokevirtual java/io/FileInputStream.close ()V
      // 46: goto 4e
      // 49: astore 0
      // 4a: aload 0
      // 4b: invokevirtual java/lang/Exception.printStackTrace ()V
      // 4e: aload 3
      // 4f: areturn
      // 50: astore 3
      // 51: goto 5d
      // 54: astore 0
      // 55: aload 3
      // 56: astore 2
      // 57: goto 76
      // 5a: astore 3
      // 5b: aconst_null
      // 5c: astore 2
      // 5d: aload 2
      // 5e: astore 0
      // 5f: aload 3
      // 60: invokevirtual java/lang/Exception.printStackTrace ()V
      // 63: aload 2
      // 64: invokevirtual java/io/FileInputStream.close ()V
      // 67: goto 6f
      // 6a: astore 0
      // 6b: aload 0
      // 6c: invokevirtual java/lang/Exception.printStackTrace ()V
      // 6f: aconst_null
      // 70: areturn
      // 71: astore 3
      // 72: aload 0
      // 73: astore 2
      // 74: aload 3
      // 75: astore 0
      // 76: aload 2
      // 77: invokevirtual java/io/FileInputStream.close ()V
      // 7a: goto 82
      // 7d: astore 2
      // 7e: aload 2
      // 7f: invokevirtual java/lang/Exception.printStackTrace ()V
      // 82: aload 0
      // 83: athrow
   }

   public static String getHexString(byte[] var0) {
      String var2 = "";

      for (int var1 = 0; var1 < var0.length; var1++) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append(Integer.toString((var0[var1] & 255) + 256, 16).substring(1));
         var2 = var3.toString();
      }

      return var2;
   }
}
