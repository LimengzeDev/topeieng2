package com.tpln.core.exts

import java.io.File
import kotlin.jvm.internal.Intrinsics

public fun deleteFile(path: String, rootFile: File) {
   Intrinsics.g(var0, "path");
   Intrinsics.g(var1, "rootFile");
   var var2: File = new File(var0);
   var1.renameTo(var2);
   var2.delete();
}

public fun deleteFiles(root: String?) {
   if (var0 != null) {
      var var6: File = new File(var0);
      if (!var6.exists()) {
         return;
      }

      var var5: java.lang.String = var6.getParent();
      if (var5 != null) {
         Intrinsics.f(var5, "parent");
         var var4: StringBuilder = new StringBuilder();
         var4.append(var5);
         var4.append('/');
         var4.append(System.currentTimeMillis());
         var5 = var4.toString();
         if (var6.isFile()) {
            deleteFile(var5, var6);
         } else if (var6.isDirectory()) {
            var var9: Array<File> = var6.listFiles();
            if (var9 != null) {
               var var7: Boolean;
               if (var9.length == 0) {
                  var7 = true;
               } else {
                  var7 = false;
               }

               if (!var7) {
                  var var3: Int = var9.length;

                  for (int var8 = 0; var8 < var3; var8++) {
                     deleteFiles(var9[var8].getPath());
                  }

                  deleteFile(var5, var6);
                  return;
               }
            }

            deleteFile(var5, var6);
         }
      }
   }
}

public fun exChange(str: String?): String? {
   var var3: StringBuffer = new StringBuffer();
   if (var0 != null) {
      for (int var2 = 0; var2 < var0.length(); var2++) {
         var var1: Char = var0.charAt(var2);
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

public fun fileGetMD5(file: File?): String? {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 00: aconst_null
   // 01: astore 4
   // 03: aconst_null
   // 04: astore 3
   // 05: aconst_null
   // 06: astore 5
   // 08: ldc "MD5"
   // 0a: invokestatic java/security/MessageDigest.getInstance (Ljava/lang/String;)Ljava/security/MessageDigest;
   // 0d: astore 6
   // 0f: new java/io/FileInputStream
   // 12: astore 2
   // 13: aload 2
   // 14: aload 0
   // 15: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
   // 18: aload 2
   // 19: astore 0
   // 1a: sipush 2048
   // 1d: newarray 8
   // 1f: astore 3
   // 20: aload 2
   // 21: astore 0
   // 22: aload 2
   // 23: aload 3
   // 24: invokevirtual java/io/FileInputStream.read ([B)I
   // 27: istore 1
   // 28: iload 1
   // 29: bipush -1
   // 2a: if_icmpeq 3a
   // 2d: aload 2
   // 2e: astore 0
   // 2f: aload 6
   // 31: aload 3
   // 32: bipush 0
   // 33: iload 1
   // 34: invokevirtual java/security/MessageDigest.update ([BII)V
   // 37: goto 20
   // 3a: aload 2
   // 3b: astore 0
   // 3c: aload 6
   // 3e: invokevirtual java/security/MessageDigest.digest ()[B
   // 41: astore 3
   // 42: aload 2
   // 43: astore 0
   // 44: aload 3
   // 45: ldc "tmp"
   // 47: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 4a: aload 2
   // 4b: astore 0
   // 4c: aload 3
   // 4d: invokestatic com/tpln/core/exts/FileExtsKt.getHexString ([B)Ljava/lang/String;
   // 50: invokestatic com/tpln/core/exts/FileExtsKt.exChange (Ljava/lang/String;)Ljava/lang/String;
   // 53: astore 3
   // 54: aload 3
   // 55: astore 0
   // 56: aload 2
   // 57: invokevirtual java/io/FileInputStream.close ()V
   // 5a: aload 3
   // 5b: astore 0
   // 5c: goto 89
   // 5f: astore 2
   // 60: aload 2
   // 61: invokevirtual java/lang/Exception.printStackTrace ()V
   // 64: goto 89
   // 67: astore 3
   // 68: goto 72
   // 6b: astore 0
   // 6c: goto 90
   // 6f: astore 3
   // 70: aconst_null
   // 71: astore 2
   // 72: aload 2
   // 73: astore 0
   // 74: aload 3
   // 75: invokevirtual java/lang/Exception.printStackTrace ()V
   // 78: aload 4
   // 7a: astore 0
   // 7b: aload 2
   // 7c: ifnull 89
   // 7f: aload 5
   // 81: astore 0
   // 82: aload 2
   // 83: invokevirtual java/io/FileInputStream.close ()V
   // 86: aload 4
   // 88: astore 0
   // 89: aload 0
   // 8a: areturn
   // 8b: astore 2
   // 8c: aload 0
   // 8d: astore 3
   // 8e: aload 2
   // 8f: astore 0
   // 90: aload 3
   // 91: ifnull a0
   // 94: aload 3
   // 95: invokevirtual java/io/FileInputStream.close ()V
   // 98: goto a0
   // 9b: astore 2
   // 9c: aload 2
   // 9d: invokevirtual java/lang/Exception.printStackTrace ()V
   // a0: aload 0
   // a1: athrow
}

public fun getHexString(bytes: ByteArray): String? {
   Intrinsics.g(var0, "bytes");
   var var2: Int = var0.length;
   var var3: java.lang.String = "";

   for (int var1 = 0; var1 < var2; var1++) {
      var var5: StringBuilder = new StringBuilder();
      var5.append(var3);
      var var4: java.lang.String = Integer.toHexString(var0[var1] and 255);
      var3 = var4;
      if (var4.length() < 2) {
         var var7: StringBuilder = new StringBuilder();
         var7.append('0');
         var7.append(var4);
         var3 = var7.toString();
      }

      var5.append(var3);
      var3 = var5.toString();
   }

   return var3;
}

