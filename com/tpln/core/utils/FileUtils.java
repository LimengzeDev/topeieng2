package com.tpln.core.utils

import android.content.Context
import android.content.res.AssetManager
import java.io.BufferedReader
import java.io.File
import java.io.FileInputStream
import java.io.IOException
import java.io.InputStreamReader
import kotlin.jvm.internal.Intrinsics

@Deprecated(message = "替换为FileUtil")
class FileUtils {
   @JvmStatic
   public FileUtils.Companion Companion = new FileUtils.Companion(null);


   companion object Companion private constructor() {
      public fun decryptZip(zipPath: String, password: String, unDecryptFilePath: String): String? {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 000: aload 1
         // 001: ldc "zipPath"
         // 003: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
         // 006: aload 2
         // 007: ldc "password"
         // 009: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
         // 00c: aload 3
         // 00d: ldc "unDecryptFilePath"
         // 00f: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
         // 012: aconst_null
         // 013: astore 16
         // 015: aconst_null
         // 016: astore 14
         // 018: aconst_null
         // 019: astore 15
         // 01b: new com/ccl/jnitest/JNITest
         // 01e: astore 13
         // 020: aload 13
         // 022: invokespecial com/ccl/jnitest/JNITest.<init> ()V
         // 025: aload 13
         // 027: aload 2
         // 028: aload 2
         // 029: invokevirtual java/lang/String.length ()I
         // 02c: invokevirtual com/ccl/jnitest/JNITest.decrypt (Ljava/lang/String;I)I
         // 02f: istore 7
         // 031: new java/io/File
         // 034: astore 17
         // 036: aload 17
         // 038: aload 1
         // 039: invokespecial java/io/File.<init> (Ljava/lang/String;)V
         // 03c: aload 17
         // 03e: invokevirtual java/io/File.exists ()Z
         // 041: ifne 047
         // 044: ldc ""
         // 046: areturn
         // 047: new java/lang/StringBuilder
         // 04a: astore 2
         // 04b: aload 2
         // 04c: invokespecial java/lang/StringBuilder.<init> ()V
         // 04f: aload 2
         // 050: aload 3
         // 051: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 054: pop
         // 055: aload 2
         // 056: aload 17
         // 058: invokevirtual java/io/File.getName ()Ljava/lang/String;
         // 05b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 05e: pop
         // 05f: aload 2
         // 060: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 063: astore 18
         // 065: new java/io/File
         // 068: astore 2
         // 069: aload 2
         // 06a: aload 18
         // 06c: invokespecial java/io/File.<init> (Ljava/lang/String;)V
         // 06f: aload 2
         // 070: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
         // 073: astore 3
         // 074: bipush 1
         // 075: istore 6
         // 077: aload 3
         // 078: ifnull 088
         // 07b: aload 3
         // 07c: invokevirtual java/io/File.exists ()Z
         // 07f: ifne 088
         // 082: bipush 1
         // 083: istore 5
         // 085: goto 08b
         // 088: bipush 0
         // 089: istore 5
         // 08b: iload 5
         // 08d: ifeq 09e
         // 090: aload 2
         // 091: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
         // 094: astore 2
         // 095: aload 2
         // 096: ifnull 09e
         // 099: aload 2
         // 09a: invokevirtual java/io/File.mkdirs ()Z
         // 09d: pop
         // 09e: new java/io/FileInputStream
         // 0a1: astore 2
         // 0a2: aload 2
         // 0a3: aload 1
         // 0a4: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
         // 0a7: aload 16
         // 0a9: astore 1
         // 0aa: aload 2
         // 0ab: astore 3
         // 0ac: new java/io/FileOutputStream
         // 0af: astore 13
         // 0b1: aload 16
         // 0b3: astore 1
         // 0b4: aload 2
         // 0b5: astore 3
         // 0b6: aload 13
         // 0b8: aload 18
         // 0ba: invokespecial java/io/FileOutputStream.<init> (Ljava/lang/String;)V
         // 0bd: sipush 1024
         // 0c0: newarray 8
         // 0c2: astore 1
         // 0c3: sipush 1024
         // 0c6: newarray 8
         // 0c8: astore 3
         // 0c9: aload 17
         // 0cb: invokevirtual java/io/File.length ()J
         // 0ce: iload 7
         // 0d0: i2l
         // 0d1: lsub
         // 0d2: lstore 11
         // 0d4: lload 11
         // 0d6: sipush 1024
         // 0d9: i2l
         // 0da: lrem
         // 0db: l2i
         // 0dc: istore 9
         // 0de: lload 11
         // 0e0: bipush 10
         // 0e2: lshr
         // 0e3: l2i
         // 0e4: istore 5
         // 0e6: iload 9
         // 0e8: ifne 0ee
         // 0eb: goto 0f1
         // 0ee: iinc 5 1
         // 0f1: iload 6
         // 0f3: iload 5
         // 0f5: if_icmpgt 159
         // 0f8: aload 2
         // 0f9: aload 1
         // 0fa: invokevirtual java/io/FileInputStream.read ([B)I
         // 0fd: istore 8
         // 0ff: iload 8
         // 101: ifle 159
         // 104: iload 8
         // 106: istore 7
         // 108: iload 9
         // 10a: ifeq 11c
         // 10d: iload 8
         // 10f: istore 7
         // 111: iload 6
         // 113: iload 5
         // 115: if_icmpne 11c
         // 118: iload 9
         // 11a: istore 7
         // 11c: bipush 0
         // 11d: istore 8
         // 11f: iload 8
         // 121: iload 7
         // 123: if_icmpge 14a
         // 126: aload 1
         // 127: iload 8
         // 129: baload
         // 12a: istore 10
         // 12c: iload 10
         // 12e: ifne 137
         // 131: bipush -1
         // 132: istore 4
         // 134: goto 13e
         // 137: iload 10
         // 139: bipush 1
         // 13a: isub
         // 13b: i2b
         // 13c: istore 4
         // 13e: aload 3
         // 13f: iload 8
         // 141: iload 4
         // 143: bastore
         // 144: iinc 8 1
         // 147: goto 11f
         // 14a: aload 13
         // 14c: aload 3
         // 14d: bipush 0
         // 14e: iload 7
         // 150: invokevirtual java/io/FileOutputStream.write ([BII)V
         // 153: iinc 6 1
         // 156: goto 0f1
         // 159: aload 13
         // 15b: invokevirtual java/io/OutputStream.flush ()V
         // 15e: aload 13
         // 160: invokevirtual java/io/OutputStream.close ()V
         // 163: aload 2
         // 164: invokevirtual java/io/InputStream.close ()V
         // 167: aload 18
         // 169: areturn
         // 16a: astore 3
         // 16b: aload 13
         // 16d: astore 1
         // 16e: aload 3
         // 16f: astore 13
         // 171: goto 1c1
         // 174: astore 14
         // 176: goto 194
         // 179: astore 14
         // 17b: aload 15
         // 17d: astore 13
         // 17f: goto 194
         // 182: astore 13
         // 184: aconst_null
         // 185: astore 2
         // 186: aload 14
         // 188: astore 1
         // 189: goto 1c1
         // 18c: astore 14
         // 18e: aconst_null
         // 18f: astore 2
         // 190: aload 15
         // 192: astore 13
         // 194: aload 13
         // 196: astore 1
         // 197: aload 2
         // 198: astore 3
         // 199: aload 14
         // 19b: invokevirtual java/lang/Exception.printStackTrace ()V
         // 19e: aload 13
         // 1a0: ifnull 1a8
         // 1a3: aload 13
         // 1a5: invokevirtual java/io/OutputStream.flush ()V
         // 1a8: aload 13
         // 1aa: ifnull 1b2
         // 1ad: aload 13
         // 1af: invokevirtual java/io/OutputStream.close ()V
         // 1b2: aload 2
         // 1b3: ifnull 1ba
         // 1b6: aload 2
         // 1b7: invokevirtual java/io/InputStream.close ()V
         // 1ba: ldc ""
         // 1bc: areturn
         // 1bd: astore 13
         // 1bf: aload 3
         // 1c0: astore 2
         // 1c1: aload 1
         // 1c2: ifnull 1c9
         // 1c5: aload 1
         // 1c6: invokevirtual java/io/OutputStream.flush ()V
         // 1c9: aload 1
         // 1ca: ifnull 1d1
         // 1cd: aload 1
         // 1ce: invokevirtual java/io/OutputStream.close ()V
         // 1d1: aload 2
         // 1d2: ifnull 1d9
         // 1d5: aload 2
         // 1d6: invokevirtual java/io/InputStream.close ()V
         // 1d9: aload 13
         // 1db: athrow
      }

      public fun delFile(file: File?) {
         if (var1 != null && var1.exists()) {
            if (var1.isFile()) {
               var1.delete();
            } else {
               var var5: Array<File> = var1.listFiles();
               if (var5 != null) {
                  var var6: Boolean;
                  if (var5.length == 0) {
                     var6 = true;
                  } else {
                     var6 = false;
                  }

                  if (var6 xor true) {
                     var var4: Int = var5.length;

                     for (int var7 = 0; var7 < var4; var7++) {
                        this.delFile(var5[var7]);
                     }
                  }
               }

               var1.delete();
            }
         }
      }

      public fun getAssetFileJson(context: Context, fileName: String?): String? {
         Intrinsics.g(var1, "context");
         var var3: StringBuilder = new StringBuilder();

         var var10000: IOException;
         label30: {
            try {
               var var5: AssetManager = var1.getAssets();
               Intrinsics.d(var2);
               var9 = new BufferedReader(new InputStreamReader(var5.open(var2)));
            } catch (IOException var8) {
               var10000 = var8;
               break label30;
            }

            while (true) {
               try {
                  var2 = var9.readLine();
               } catch (IOException var7) {
                  var10000 = var7;
                  break;
               }

               if (var2 == null) {
                  return var3.toString();
               }

               try {
                  var3.append(var2);
               } catch (IOException var6) {
                  var10000 = var6;
                  break;
               }
            }
         }

         var10000.printStackTrace();
         return var3.toString();
      }

      public fun getFileContent(file: File): String {
         label25: {
            Intrinsics.g(var1, "file");
            var var12: java.lang.String;
            if (var1.exists()) {
               var var10: InputStreamReader = new InputStreamReader(new FileInputStream(var1), Charsets.b);
               var var11: BufferedReader;
               if (var10 is BufferedReader) {
                  var11 = var10 as BufferedReader;
               } else {
                  var11 = new BufferedReader(var10, 8192);
               }

               var var13: java.lang.String;
               try {
                  var13 = TextStreamsKt.c(var11);
               } catch (java.lang.Throwable var5) {
                  var var2: java.lang.Throwable = var5;

                  try {
                     throw var2;
                  } catch (java.lang.Throwable var4) {
                     CloseableKt.a(var11, var5);
                  }
               }

               CloseableKt.a(var11, null);
               var12 = var13.toString();
            } else {
               var12 = "";
            }

            return var12;
         }
      }

      public fun getFileContentByPath(path: String): String {
         Intrinsics.g(var1, "path");
         return this.getFileContent(new File(var1));
      }

      public fun getFileName(pathName: String): String {
         Intrinsics.g(var1, "pathName");
         var var2: Int = StringsKt.i0(var1, "/", 0, false, 6, null);
         var var3: Int = var1.length();
         if (var2 != -1 && var3 != -1) {
            var1 = var1.substring(var2 + 1, var3);
            Intrinsics.f(var1, "this as java.lang.String…ing(startIndex, endIndex)");
         } else {
            var1 = "null";
         }

         return var1;
      }

      public fun getFilePathToJson(filePath: String?): String? {
         Intrinsics.d(var1);
         var var2: File = new File(var1);
         if (var2.exists() && var2.isFile()) {
            var var8: StringBuilder = new StringBuilder();

            var var10000: IOException;
            label34: {
               try {
                  var9 = new BufferedReader(new InputStreamReader(new FileInputStream(var2), "UTF-8"));
               } catch (IOException var7) {
                  var10000 = var7;
                  break label34;
               }

               while (true) {
                  var var11: java.lang.String;
                  try {
                     var11 = var9.readLine();
                  } catch (IOException var6) {
                     var10000 = var6;
                     break;
                  }

                  if (var11 == null) {
                     return var8.toString();
                  }

                  try {
                     var8.append(var11);
                  } catch (IOException var5) {
                     var10000 = var5;
                     break;
                  }
               }
            }

            var10000.printStackTrace();
            return var8.toString();
         } else {
            return "";
         }
      }

      public fun getRealFileName(baseDir: String, absFileName: String): File? {
         Intrinsics.g(var1, "baseDir");
         Intrinsics.g(var2, "absFileName");
         var var5: Regex = new Regex("/");
         var var3: Int = 0;
         var var10: Array<Any> = var5.split(var2, 0).toArray(new java.lang.String[0]);
         Intrinsics.e(var10, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         var var6: Array<java.lang.String> = var10 as java.lang.String[];
         var var11: java.lang.String;
         if (StringsKt.t(var1, "/", false, 2, null)) {
            var11 = var1;
         } else {
            var var12: StringBuilder = new StringBuilder();
            var12.append(var1);
            var12.append('/');
            var11 = var12.toString();
         }

         var var9: File;
         if (var6.length > 1) {
            for (int var4 = var6.length; var3 < var4 - 1; var3++) {
               var var7: StringBuilder = new StringBuilder();
               var7.append(var11);
               var7.append(var6[var3]);
               var7.append('/');
               var11 = var7.toString();
               var var8: File = new File(var11);
               if (!var8.exists()) {
                  var8.mkdirs();
               }
            }

            var9 = new File(var11, var6[var6.length - 1]);
         } else {
            var9 = new File(var1, var2);
         }

         return var9;
      }

      public fun upZipFile(zipPath: String?, folderPath: String): Int {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 000: aload 2
         // 001: ldc_w "folderPath"
         // 004: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
         // 007: new java/io/File
         // 00a: dup
         // 00b: aload 2
         // 00c: invokespecial java/io/File.<init> (Ljava/lang/String;)V
         // 00f: astore 4
         // 011: aload 4
         // 013: invokevirtual java/io/File.exists ()Z
         // 016: ifne 01f
         // 019: aload 4
         // 01b: invokevirtual java/io/File.mkdirs ()Z
         // 01e: pop
         // 01f: new java/util/zip/ZipFile
         // 022: dup
         // 023: new java/io/File
         // 026: dup
         // 027: aload 1
         // 028: invokespecial java/io/File.<init> (Ljava/lang/String;)V
         // 02b: invokespecial java/util/zip/ZipFile.<init> (Ljava/io/File;)V
         // 02e: astore 8
         // 030: aload 8
         // 032: invokevirtual java/util/zip/ZipFile.entries ()Ljava/util/Enumeration;
         // 035: astore 10
         // 037: aload 10
         // 039: ldc_w "zfile.entries()"
         // 03c: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
         // 03f: sipush 16384
         // 042: newarray 8
         // 044: astore 9
         // 046: aconst_null
         // 047: astore 1
         // 048: aconst_null
         // 049: astore 4
         // 04b: aload 1
         // 04c: astore 7
         // 04e: aload 4
         // 050: astore 5
         // 052: aload 10
         // 054: invokeinterface java/util/Enumeration.hasMoreElements ()Z 1
         // 059: ifeq 245
         // 05c: aload 1
         // 05d: astore 7
         // 05f: aload 4
         // 061: astore 5
         // 063: aload 10
         // 065: invokeinterface java/util/Enumeration.nextElement ()Ljava/lang/Object; 1
         // 06a: astore 6
         // 06c: aload 6
         // 06e: ifnull 223
         // 071: aload 1
         // 072: astore 7
         // 074: aload 4
         // 076: astore 5
         // 078: aload 6
         // 07a: checkcast java/util/zip/ZipEntry
         // 07d: astore 11
         // 07f: aload 1
         // 080: astore 7
         // 082: aload 4
         // 084: astore 5
         // 086: aload 11
         // 088: invokevirtual java/util/zip/ZipEntry.isDirectory ()Z
         // 08b: ifeq 175
         // 08e: aload 1
         // 08f: astore 7
         // 091: aload 4
         // 093: astore 5
         // 095: new java/lang/StringBuilder
         // 098: astore 6
         // 09a: aload 1
         // 09b: astore 7
         // 09d: aload 4
         // 09f: astore 5
         // 0a1: aload 6
         // 0a3: invokespecial java/lang/StringBuilder.<init> ()V
         // 0a6: aload 1
         // 0a7: astore 7
         // 0a9: aload 4
         // 0ab: astore 5
         // 0ad: aload 6
         // 0af: aload 2
         // 0b0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 0b3: pop
         // 0b4: aload 1
         // 0b5: astore 7
         // 0b7: aload 4
         // 0b9: astore 5
         // 0bb: aload 6
         // 0bd: aload 11
         // 0bf: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
         // 0c2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 0c5: pop
         // 0c6: aload 1
         // 0c7: astore 7
         // 0c9: aload 4
         // 0cb: astore 5
         // 0cd: aload 6
         // 0cf: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 0d2: astore 12
         // 0d4: aload 1
         // 0d5: astore 7
         // 0d7: aload 4
         // 0d9: astore 5
         // 0db: new java/lang/String
         // 0de: astore 6
         // 0e0: aload 1
         // 0e1: astore 7
         // 0e3: aload 4
         // 0e5: astore 5
         // 0e7: ldc_w "8859_1"
         // 0ea: invokestatic java/nio/charset/Charset.forName (Ljava/lang/String;)Ljava/nio/charset/Charset;
         // 0ed: astore 11
         // 0ef: aload 1
         // 0f0: astore 7
         // 0f2: aload 4
         // 0f4: astore 5
         // 0f6: aload 11
         // 0f8: ldc_w "forName(charsetName)"
         // 0fb: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
         // 0fe: aload 1
         // 0ff: astore 7
         // 101: aload 4
         // 103: astore 5
         // 105: aload 12
         // 107: aload 11
         // 109: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
         // 10c: astore 12
         // 10e: aload 1
         // 10f: astore 7
         // 111: aload 4
         // 113: astore 5
         // 115: aload 12
         // 117: ldc_w "this as java.lang.String).getBytes(charset)"
         // 11a: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
         // 11d: aload 1
         // 11e: astore 7
         // 120: aload 4
         // 122: astore 5
         // 124: ldc_w "GB2312"
         // 127: invokestatic java/nio/charset/Charset.forName (Ljava/lang/String;)Ljava/nio/charset/Charset;
         // 12a: astore 11
         // 12c: aload 1
         // 12d: astore 7
         // 12f: aload 4
         // 131: astore 5
         // 133: aload 11
         // 135: ldc_w "forName(charsetName)"
         // 138: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
         // 13b: aload 1
         // 13c: astore 7
         // 13e: aload 4
         // 140: astore 5
         // 142: aload 6
         // 144: aload 12
         // 146: aload 11
         // 148: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
         // 14b: aload 1
         // 14c: astore 7
         // 14e: aload 4
         // 150: astore 5
         // 152: new java/io/File
         // 155: astore 11
         // 157: aload 1
         // 158: astore 7
         // 15a: aload 4
         // 15c: astore 5
         // 15e: aload 11
         // 160: aload 6
         // 162: invokespecial java/io/File.<init> (Ljava/lang/String;)V
         // 165: aload 1
         // 166: astore 7
         // 168: aload 4
         // 16a: astore 5
         // 16c: aload 11
         // 16e: invokevirtual java/io/File.mkdirs ()Z
         // 171: pop
         // 172: goto 04b
         // 175: aload 1
         // 176: astore 7
         // 178: aload 4
         // 17a: astore 5
         // 17c: new java/io/FileOutputStream
         // 17f: astore 12
         // 181: aload 1
         // 182: astore 7
         // 184: aload 4
         // 186: astore 5
         // 188: aload 11
         // 18a: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
         // 18d: astore 6
         // 18f: aload 1
         // 190: astore 7
         // 192: aload 4
         // 194: astore 5
         // 196: aload 6
         // 198: ldc_w "ze.name"
         // 19b: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
         // 19e: aload 1
         // 19f: astore 7
         // 1a1: aload 4
         // 1a3: astore 5
         // 1a5: aload 12
         // 1a7: aload 0
         // 1a8: aload 2
         // 1a9: aload 6
         // 1ab: invokevirtual com/tpln/core/utils/FileUtils$Companion.getRealFileName (Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
         // 1ae: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
         // 1b1: aload 1
         // 1b2: astore 7
         // 1b4: aload 4
         // 1b6: astore 5
         // 1b8: new java/io/BufferedOutputStream
         // 1bb: dup
         // 1bc: aload 12
         // 1be: invokespecial java/io/BufferedOutputStream.<init> (Ljava/io/OutputStream;)V
         // 1c1: astore 6
         // 1c3: new java/io/BufferedInputStream
         // 1c6: astore 4
         // 1c8: aload 4
         // 1ca: aload 8
         // 1cc: aload 11
         // 1ce: invokevirtual java/util/zip/ZipFile.getInputStream (Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;
         // 1d1: invokespecial java/io/BufferedInputStream.<init> (Ljava/io/InputStream;)V
         // 1d4: aload 4
         // 1d6: aload 9
         // 1d8: bipush 0
         // 1d9: sipush 16384
         // 1dc: invokevirtual java/io/BufferedInputStream.read ([BII)I
         // 1df: istore 3
         // 1e0: iload 3
         // 1e1: bipush -1
         // 1e2: if_icmpeq 1f1
         // 1e5: aload 6
         // 1e7: aload 9
         // 1e9: bipush 0
         // 1ea: iload 3
         // 1eb: invokevirtual java/io/BufferedOutputStream.write ([BII)V
         // 1ee: goto 1d4
         // 1f1: aload 6
         // 1f3: invokevirtual java/io/BufferedOutputStream.flush ()V
         // 1f6: aload 12
         // 1f8: invokevirtual java/io/FileOutputStream.close ()V
         // 1fb: aload 4
         // 1fd: astore 1
         // 1fe: aload 6
         // 200: astore 4
         // 202: goto 04b
         // 205: astore 2
         // 206: aload 4
         // 208: astore 1
         // 209: goto 214
         // 20c: astore 2
         // 20d: aload 4
         // 20f: astore 1
         // 210: goto 21c
         // 213: astore 2
         // 214: aload 6
         // 216: astore 5
         // 218: goto 28a
         // 21b: astore 2
         // 21c: aload 6
         // 21e: astore 4
         // 220: goto 266
         // 223: aload 1
         // 224: astore 7
         // 226: aload 4
         // 228: astore 5
         // 22a: new java/lang/NullPointerException
         // 22d: astore 2
         // 22e: aload 1
         // 22f: astore 7
         // 231: aload 4
         // 233: astore 5
         // 235: aload 2
         // 236: ldc_w "null cannot be cast to non-null type java.util.zip.ZipEntry"
         // 239: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
         // 23c: aload 1
         // 23d: astore 7
         // 23f: aload 4
         // 241: astore 5
         // 243: aload 2
         // 244: athrow
         // 245: aload 1
         // 246: ifnull 24d
         // 249: aload 1
         // 24a: invokevirtual java/io/InputStream.close ()V
         // 24d: aload 4
         // 24f: ifnull 257
         // 252: aload 4
         // 254: invokevirtual java/io/OutputStream.close ()V
         // 257: aload 8
         // 259: invokevirtual java/util/zip/ZipFile.close ()V
         // 25c: bipush 0
         // 25d: ireturn
         // 25e: astore 2
         // 25f: aload 7
         // 261: astore 1
         // 262: goto 28a
         // 265: astore 2
         // 266: aload 1
         // 267: astore 7
         // 269: aload 4
         // 26b: astore 5
         // 26d: aload 2
         // 26e: invokevirtual java/lang/Exception.printStackTrace ()V
         // 271: aload 1
         // 272: ifnull 279
         // 275: aload 1
         // 276: invokevirtual java/io/InputStream.close ()V
         // 279: aload 4
         // 27b: ifnull 283
         // 27e: aload 4
         // 280: invokevirtual java/io/OutputStream.close ()V
         // 283: aload 8
         // 285: invokevirtual java/util/zip/ZipFile.close ()V
         // 288: bipush -1
         // 289: ireturn
         // 28a: aload 1
         // 28b: ifnull 292
         // 28e: aload 1
         // 28f: invokevirtual java/io/InputStream.close ()V
         // 292: aload 5
         // 294: ifnull 29c
         // 297: aload 5
         // 299: invokevirtual java/io/OutputStream.close ()V
         // 29c: aload 8
         // 29e: invokevirtual java/util/zip/ZipFile.close ()V
         // 2a1: aload 2
         // 2a2: athrow
      }
   }
}
