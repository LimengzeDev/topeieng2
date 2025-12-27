package com.tpln.core.utils

import android.app.Application
import android.content.Context
import android.content.res.AssetFileDescriptor
import android.content.res.AssetManager
import android.os.Environment
import android.text.TextUtils
import com.tpln.core.utils.download.DownLoadUtils
import com.tpln.core.utils.download.OnDownLoadListener
import java.io.BufferedOutputStream
import java.io.BufferedReader
import java.io.Closeable
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStreamReader
import java.nio.channels.FileChannel
import java.util.ArrayList
import java.util.Comparator
import java.util.HashMap
import java.util.LinkedList
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable

public const val GSEP: String = "/"
public final val downloadCountCache: HashMap<String, Int> = new HashMap()

public fun cleanFolder(folderPath: String, keepCount: Int) {
   Intrinsics.g(var0, "folderPath");

   var var10000: Exception;
   label75: {
      var var3: File;
      try {
         var3 = new File(var0);
         if (!var3.isDirectory()) {
            L.d("指定的路径不是一个文件夹。");
            return;
         }
      } catch (Exception var9) {
         var10000 = var9;
         break label75;
      }

      try {
         var3 = var3.listFiles();
      } catch (Exception var8) {
         var10000 = var8;
         break label75;
      }

      if (var3 == null) {
         return;
      }

      try {
         if (var3.length <= var1) {
            return;
         }
      } catch (Exception var7) {
         var10000 = var7;
         break label75;
      }

      try {
         if (var3.length > 1) {
            ArraysKt.u(var3, new Comparator() {
               @Override
               public final int compare(T var1, T var2) {
                  return ComparisonsKt.a((var2 as File).lastModified(), (var1 as File).lastModified());
               }
            });
         }
      } catch (Exception var6) {
         var10000 = var6;
         break label75;
      }

      var var2: Int;
      try {
         var2 = var3.length - 1;
      } catch (Exception var5) {
         var10000 = var5;
         break label75;
      }

      if (var1 > var2) {
         return;
      }

      while (true) {
         try {
            var3[var2].delete();
         } catch (Exception var4) {
            var10000 = var4;
            break;
         }

         if (var2 == var1) {
            return;
         }

         var2--;
      }
   }

   var var13: StringBuilder = new StringBuilder();
   var13.append("清理文件夹时发生异常: ");
   var13.append(var10000.getMessage());
   L.d(var13.toString());
}

public fun closeInputStream(inputStream: Closeable?) {
   if (var0 != null) {
      try {
         var0.close();
      } catch (Exception var1) {
         var1.printStackTrace();
      }
   }
}

public fun compressFileToZip(filePath: String, sourceFile: File, sourceFileSuffix: String, zipSuffix: String): String {
   label95: {
      Intrinsics.g(var0, "filePath");
      Intrinsics.g(var1, "sourceFile");
      Intrinsics.g(var2, "sourceFileSuffix");
      Intrinsics.g(var3, "zipSuffix");
      var var5: StringBuilder = new StringBuilder();
      var5.append(var0);
      var5.append('/');
      var0 = var1.getName();
      Intrinsics.f(var0, "sourceFile.name");
      var5.append(StringsKt.Y0(var0, var2, null, 2, null));
      var5.append(var3);
      var var134: File = new File(var5.toString());
      var var127: File = var134.getParentFile();
      if (var127 != null) {
         var127.mkdirs();
      }

      var var10000: Exception;
      label96: {
         try {
            var128 = new ZipOutputStream(new FileOutputStream(var134));
         } catch (Exception var17) {
            var10000 = var17;
            break label96;
         }

         label97: {
            label98: {
               try {
                  var128.putNextEntry(new ZipEntry(var1.getName()));
                  var138 = new FileInputStream(var1);
               } catch (java.lang.Throwable var16) {
                  var139 = var16;
                  break label98;
               }

               label99: {
                  label81: {
                     try {
                        var131 = new byte[1024];
                     } catch (java.lang.Throwable var15) {
                        var140 = var15;
                        break label81;
                     }

                     while (true) {
                        var var4: Int;
                        try {
                           var4 = var138.read(var131);
                        } catch (java.lang.Throwable var13) {
                           var140 = var13;
                           break;
                        }

                        if (var4 == -1) {
                           try {
                              break label99;
                           } catch (java.lang.Throwable var12) {
                              var140 = var12;
                              break;
                           }
                        }

                        try {
                           var128.write(var131, 0, var4);
                        } catch (java.lang.Throwable var14) {
                           var140 = var14;
                           break;
                        }
                     }
                  }

                  var var135: java.lang.Throwable = var140;

                  try {
                     throw var135;
                  } catch (java.lang.Throwable var9) {
                     try {
                        CloseableKt.a(var138, var135);
                     } catch (java.lang.Throwable var8) {
                        var139 = var8;
                        break label98;
                     }
                  }
               }

               label67:
               try {
                  CloseableKt.a(var138, null);
                  var128.closeEntry();
                  break label97;
               } catch (java.lang.Throwable var11) {
                  var139 = var11;
                  break label67;
               }
            }

            var var133: java.lang.Throwable = var139;

            try {
               throw var133;
            } catch (java.lang.Throwable var7) {
               try {
                  CloseableKt.a(var128, var133);
               } catch (Exception var6) {
                  var10000 = var6;
                  break label96;
               }
            }
         }

         try {
            CloseableKt.a(var128, null);
            var0 = var134.getAbsolutePath();
            Intrinsics.f(var0, "zipFile.absolutePath");
            return var0;
         } catch (Exception var10) {
            var10000 = var10;
         }
      }

      var10000.printStackTrace();
      return "";
   }
}

public fun copyAssetFile(context: Context, originAssetFileName: String, destFileDirectory: String, destFileName: String): Boolean {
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
   // 008: ldc_w "originAssetFileName"
   // 00b: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 00e: aload 2
   // 00f: ldc_w "destFileDirectory"
   // 012: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 015: aload 3
   // 016: ldc_w "destFileName"
   // 019: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 01c: aconst_null
   // 01d: astore 6
   // 01f: aconst_null
   // 020: astore 5
   // 022: aload 0
   // 023: invokevirtual android/content/Context.getAssets ()Landroid/content/res/AssetManager;
   // 026: aload 1
   // 027: invokevirtual android/content/res/AssetManager.open (Ljava/lang/String;)Ljava/io/InputStream;
   // 02a: astore 0
   // 02b: new java/io/File
   // 02e: astore 1
   // 02f: aload 1
   // 030: aload 2
   // 031: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 034: aload 1
   // 035: invokevirtual java/io/File.exists ()Z
   // 038: ifne 040
   // 03b: aload 1
   // 03c: invokevirtual java/io/File.mkdirs ()Z
   // 03f: pop
   // 040: new java/io/File
   // 043: astore 1
   // 044: new java/lang/StringBuilder
   // 047: astore 5
   // 049: aload 5
   // 04b: invokespecial java/lang/StringBuilder.<init> ()V
   // 04e: aload 5
   // 050: aload 2
   // 051: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 054: pop
   // 055: aload 5
   // 057: getstatic java/io/File.separator Ljava/lang/String;
   // 05a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 05d: pop
   // 05e: aload 5
   // 060: aload 3
   // 061: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 064: pop
   // 065: aload 1
   // 066: aload 5
   // 068: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 06b: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 06e: aload 1
   // 06f: invokevirtual java/io/File.exists ()Z
   // 072: ifne 07a
   // 075: aload 1
   // 076: invokevirtual java/io/File.createNewFile ()Z
   // 079: pop
   // 07a: new java/io/FileOutputStream
   // 07d: astore 2
   // 07e: aload 2
   // 07f: aload 1
   // 080: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
   // 083: new java/io/BufferedOutputStream
   // 086: astore 1
   // 087: aload 1
   // 088: aload 2
   // 089: invokespecial java/io/BufferedOutputStream.<init> (Ljava/io/OutputStream;)V
   // 08c: sipush 256
   // 08f: newarray 8
   // 091: astore 2
   // 092: new kotlin/jvm/internal/Ref$IntRef
   // 095: astore 3
   // 096: aload 3
   // 097: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 09a: aload 0
   // 09b: aload 2
   // 09c: invokevirtual java/io/InputStream.read ([B)I
   // 09f: istore 4
   // 0a1: aload 3
   // 0a2: iload 4
   // 0a4: putfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0a7: iload 4
   // 0a9: ifle 0b7
   // 0ac: aload 1
   // 0ad: aload 2
   // 0ae: bipush 0
   // 0af: iload 4
   // 0b1: invokevirtual java/io/BufferedOutputStream.write ([BII)V
   // 0b4: goto 09a
   // 0b7: aload 1
   // 0b8: invokevirtual java/io/BufferedOutputStream.flush ()V
   // 0bb: aload 0
   // 0bc: ifnull 0cb
   // 0bf: aload 0
   // 0c0: invokevirtual java/io/InputStream.close ()V
   // 0c3: goto 0cb
   // 0c6: astore 0
   // 0c7: aload 0
   // 0c8: invokevirtual java/io/IOException.printStackTrace ()V
   // 0cb: aload 1
   // 0cc: invokevirtual java/io/BufferedOutputStream.close ()V
   // 0cf: goto 0d7
   // 0d2: astore 0
   // 0d3: aload 0
   // 0d4: invokevirtual java/io/IOException.printStackTrace ()V
   // 0d7: bipush 1
   // 0d8: ireturn
   // 0d9: astore 2
   // 0da: goto 123
   // 0dd: astore 2
   // 0de: goto 0fc
   // 0e1: astore 2
   // 0e2: aconst_null
   // 0e3: astore 1
   // 0e4: goto 123
   // 0e7: astore 2
   // 0e8: aconst_null
   // 0e9: astore 1
   // 0ea: goto 0fc
   // 0ed: astore 2
   // 0ee: aconst_null
   // 0ef: astore 1
   // 0f0: aload 6
   // 0f2: astore 0
   // 0f3: goto 123
   // 0f6: astore 2
   // 0f7: aconst_null
   // 0f8: astore 1
   // 0f9: aload 5
   // 0fb: astore 0
   // 0fc: aload 2
   // 0fd: invokevirtual java/lang/Exception.printStackTrace ()V
   // 100: aload 0
   // 101: ifnull 110
   // 104: aload 0
   // 105: invokevirtual java/io/InputStream.close ()V
   // 108: goto 110
   // 10b: astore 0
   // 10c: aload 0
   // 10d: invokevirtual java/io/IOException.printStackTrace ()V
   // 110: aload 1
   // 111: ifnull 120
   // 114: aload 1
   // 115: invokevirtual java/io/BufferedOutputStream.close ()V
   // 118: goto 120
   // 11b: astore 0
   // 11c: aload 0
   // 11d: invokevirtual java/io/IOException.printStackTrace ()V
   // 120: bipush 0
   // 121: ireturn
   // 122: astore 2
   // 123: aload 0
   // 124: ifnull 133
   // 127: aload 0
   // 128: invokevirtual java/io/InputStream.close ()V
   // 12b: goto 133
   // 12e: astore 0
   // 12f: aload 0
   // 130: invokevirtual java/io/IOException.printStackTrace ()V
   // 133: aload 1
   // 134: ifnull 143
   // 137: aload 1
   // 138: invokevirtual java/io/BufferedOutputStream.close ()V
   // 13b: goto 143
   // 13e: astore 0
   // 13f: aload 0
   // 140: invokevirtual java/io/IOException.printStackTrace ()V
   // 143: aload 2
   // 144: athrow
}

public fun copyFile(fromFile: File?, toPath: String?) {
   if (var0 != null && var1 != null) {
      var var2: File = new File(var1);
      if (!var2.exists()) {
         var var3: File = var2.getParentFile();
         if (var3 != null) {
            var3.mkdirs();
         }

         var2.createNewFile();
      }

      copyFileUsingFileStreams(var0, var2);
   }
}

public fun copyFile(fromFile: String?, toPath: String?) {
   if (var0 != null && var1 != null) {
      copyFile(new File(var0), var1);
   }
}

@Throws(java/io/IOException::class)
public fun copyFileUsingFileStreams(source: File, dest: File) {
   Intrinsics.g(var0, "source");
   Intrinsics.g(var1, "dest");

   var var3: Any;
   label59: {
      try {
         ;
      } catch (java.lang.Throwable var9) {
         var1 = null;
         var3 = null;
         break label59;
      }

      var var37: FileOutputStream;
      try {
         var37 = new FileOutputStream((File)var1);
      } catch (java.lang.Throwable var8) {
         break label59;
      }

      var var10000: java.lang.Throwable;
      label46: {
         try {
            var36 = new byte[2048];
         } catch (java.lang.Throwable var7) {
            var10000 = var7;
            break label46;
         }

         while (true) {
            var var2: Int;
            try {
               var2 = var3.read(var36);
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break;
            }

            if (var2 <= 0) {
               var3.close();
               var37.close();
               return;
            }

            try {
               var37.write(var36, 0, var2);
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break;
            }
         }
      }

      var0 = var10000;
      var1 = var37;
   }

   if (var3 != null) {
      var3.close();
   }

   if (var1 != null) {
      var1.close();
   }

   throw var0;
}

public fun createDir(path: String?): Boolean {
   var var1: Boolean = false;
   if (var0 == null) {
      return false;
   } else {
      var var2: File = new File(var0);
      if (!var2.exists()) {
         var1 = var2.mkdirs();
      }

      return var1;
   }
}

public fun decryptZip(zipPath: String, password: String, unDecryptFilePath: String): String {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: aload 0
   // 001: ldc_w "zipPath"
   // 004: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 007: aload 1
   // 008: ldc_w "password"
   // 00b: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 00e: aload 2
   // 00f: ldc_w "unDecryptFilePath"
   // 012: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 015: aconst_null
   // 016: astore 15
   // 018: aconst_null
   // 019: astore 13
   // 01b: aconst_null
   // 01c: astore 14
   // 01e: getstatic com/tpln/core/utils/logrecord/LogRecordUtil.INSTANCE Lcom/tpln/core/utils/logrecord/LogRecordUtil;
   // 021: astore 12
   // 023: new java/lang/StringBuilder
   // 026: astore 16
   // 028: aload 16
   // 02a: invokespecial java/lang/StringBuilder.<init> ()V
   // 02d: aload 16
   // 02f: ldc_w "解密：password:"
   // 032: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 035: pop
   // 036: aload 16
   // 038: aload 1
   // 039: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 03c: pop
   // 03d: aload 12
   // 03f: ldc_w "okd"
   // 042: aload 16
   // 044: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 047: invokevirtual com/tpln/core/utils/logrecord/LogRecordUtil.log (Ljava/lang/String;Ljava/lang/String;)V
   // 04a: new com/ccl/jnitest/JNITest
   // 04d: astore 16
   // 04f: aload 16
   // 051: invokespecial com/ccl/jnitest/JNITest.<init> ()V
   // 054: aload 16
   // 056: aload 1
   // 057: aload 1
   // 058: invokevirtual java/lang/String.length ()I
   // 05b: invokevirtual com/ccl/jnitest/JNITest.decrypt (Ljava/lang/String;I)I
   // 05e: istore 6
   // 060: new java/io/File
   // 063: astore 16
   // 065: aload 16
   // 067: aload 0
   // 068: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 06b: new java/lang/StringBuilder
   // 06e: astore 1
   // 06f: aload 1
   // 070: invokespecial java/lang/StringBuilder.<init> ()V
   // 073: aload 1
   // 074: ldc_w "解密：zipPath:"
   // 077: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 07a: pop
   // 07b: aload 1
   // 07c: aload 0
   // 07d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 080: pop
   // 081: aload 1
   // 082: ldc_w ", unDecryptFilePath:"
   // 085: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 088: pop
   // 089: aload 1
   // 08a: aload 2
   // 08b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 08e: pop
   // 08f: aload 12
   // 091: ldc_w "okd"
   // 094: aload 1
   // 095: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 098: invokevirtual com/tpln/core/utils/logrecord/LogRecordUtil.log (Ljava/lang/String;Ljava/lang/String;)V
   // 09b: aload 16
   // 09d: invokevirtual java/io/File.exists ()Z
   // 0a0: ifne 0d1
   // 0a3: new java/lang/StringBuilder
   // 0a6: astore 1
   // 0a7: aload 1
   // 0a8: invokespecial java/lang/StringBuilder.<init> ()V
   // 0ab: aload 1
   // 0ac: ldc_w "解密：zipPath:"
   // 0af: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0b2: pop
   // 0b3: aload 1
   // 0b4: aload 0
   // 0b5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0b8: pop
   // 0b9: aload 1
   // 0ba: ldc_w ", 不存在"
   // 0bd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0c0: pop
   // 0c1: aload 12
   // 0c3: ldc_w "okd"
   // 0c6: aload 1
   // 0c7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 0ca: invokevirtual com/tpln/core/utils/logrecord/LogRecordUtil.log (Ljava/lang/String;Ljava/lang/String;)V
   // 0cd: ldc_w ""
   // 0d0: areturn
   // 0d1: new java/lang/StringBuilder
   // 0d4: astore 1
   // 0d5: aload 1
   // 0d6: invokespecial java/lang/StringBuilder.<init> ()V
   // 0d9: aload 1
   // 0da: aload 2
   // 0db: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0de: pop
   // 0df: aload 1
   // 0e0: aload 16
   // 0e2: invokevirtual java/io/File.getName ()Ljava/lang/String;
   // 0e5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0e8: pop
   // 0e9: aload 1
   // 0ea: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 0ed: astore 17
   // 0ef: new java/io/File
   // 0f2: astore 1
   // 0f3: aload 1
   // 0f4: aload 17
   // 0f6: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 0f9: aload 1
   // 0fa: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
   // 0fd: astore 2
   // 0fe: bipush 1
   // 0ff: istore 5
   // 101: aload 2
   // 102: ifnull 112
   // 105: aload 2
   // 106: invokevirtual java/io/File.exists ()Z
   // 109: ifne 112
   // 10c: bipush 1
   // 10d: istore 4
   // 10f: goto 115
   // 112: bipush 0
   // 113: istore 4
   // 115: iload 4
   // 117: ifeq 128
   // 11a: aload 1
   // 11b: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
   // 11e: astore 1
   // 11f: aload 1
   // 120: ifnull 128
   // 123: aload 1
   // 124: invokevirtual java/io/File.mkdirs ()Z
   // 127: pop
   // 128: new java/io/FileInputStream
   // 12b: dup
   // 12c: aload 0
   // 12d: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
   // 130: astore 0
   // 131: aload 0
   // 132: astore 1
   // 133: aload 15
   // 135: astore 2
   // 136: new java/io/FileOutputStream
   // 139: astore 12
   // 13b: aload 0
   // 13c: astore 1
   // 13d: aload 15
   // 13f: astore 2
   // 140: aload 12
   // 142: aload 17
   // 144: invokespecial java/io/FileOutputStream.<init> (Ljava/lang/String;)V
   // 147: sipush 1024
   // 14a: newarray 8
   // 14c: astore 1
   // 14d: sipush 1024
   // 150: newarray 8
   // 152: astore 2
   // 153: aload 16
   // 155: invokevirtual java/io/File.length ()J
   // 158: iload 6
   // 15a: i2l
   // 15b: lsub
   // 15c: lstore 10
   // 15e: lload 10
   // 160: sipush 1024
   // 163: i2l
   // 164: lrem
   // 165: l2i
   // 166: istore 8
   // 168: lload 10
   // 16a: bipush 10
   // 16c: lshr
   // 16d: l2i
   // 16e: istore 4
   // 170: iload 8
   // 172: ifne 178
   // 175: goto 17b
   // 178: iinc 4 1
   // 17b: iload 5
   // 17d: iload 4
   // 17f: if_icmpgt 1e0
   // 182: aload 0
   // 183: aload 1
   // 184: invokevirtual java/io/FileInputStream.read ([B)I
   // 187: istore 7
   // 189: iload 7
   // 18b: ifle 1e0
   // 18e: iload 7
   // 190: istore 6
   // 192: iload 8
   // 194: ifeq 1a6
   // 197: iload 7
   // 199: istore 6
   // 19b: iload 5
   // 19d: iload 4
   // 19f: if_icmpne 1a6
   // 1a2: iload 8
   // 1a4: istore 6
   // 1a6: bipush 0
   // 1a7: istore 7
   // 1a9: iload 7
   // 1ab: iload 6
   // 1ad: if_icmpge 1d1
   // 1b0: aload 1
   // 1b1: iload 7
   // 1b3: baload
   // 1b4: istore 9
   // 1b6: iload 9
   // 1b8: ifne 1c0
   // 1bb: bipush -1
   // 1bc: istore 3
   // 1bd: goto 1c6
   // 1c0: iload 9
   // 1c2: bipush 1
   // 1c3: isub
   // 1c4: i2b
   // 1c5: istore 3
   // 1c6: aload 2
   // 1c7: iload 7
   // 1c9: iload 3
   // 1ca: bastore
   // 1cb: iinc 7 1
   // 1ce: goto 1a9
   // 1d1: aload 12
   // 1d3: aload 2
   // 1d4: bipush 0
   // 1d5: iload 6
   // 1d7: invokevirtual java/io/FileOutputStream.write ([BII)V
   // 1da: iinc 5 1
   // 1dd: goto 17b
   // 1e0: aload 12
   // 1e2: invokevirtual java/io/OutputStream.flush ()V
   // 1e5: aload 12
   // 1e7: invokevirtual java/io/OutputStream.close ()V
   // 1ea: aload 0
   // 1eb: invokevirtual java/io/InputStream.close ()V
   // 1ee: aload 17
   // 1f0: areturn
   // 1f1: astore 1
   // 1f2: aload 12
   // 1f4: astore 2
   // 1f5: aload 1
   // 1f6: astore 12
   // 1f8: goto 297
   // 1fb: astore 13
   // 1fd: goto 21b
   // 200: astore 13
   // 202: aload 14
   // 204: astore 12
   // 206: goto 21b
   // 209: astore 12
   // 20b: aconst_null
   // 20c: astore 0
   // 20d: aload 13
   // 20f: astore 2
   // 210: goto 297
   // 213: astore 13
   // 215: aconst_null
   // 216: astore 0
   // 217: aload 14
   // 219: astore 12
   // 21b: aload 0
   // 21c: astore 1
   // 21d: aload 12
   // 21f: astore 2
   // 220: getstatic com/tpln/core/utils/logrecord/LogRecordUtil.INSTANCE Lcom/tpln/core/utils/logrecord/LogRecordUtil;
   // 223: astore 14
   // 225: aload 0
   // 226: astore 1
   // 227: aload 12
   // 229: astore 2
   // 22a: new java/lang/StringBuilder
   // 22d: astore 15
   // 22f: aload 0
   // 230: astore 1
   // 231: aload 12
   // 233: astore 2
   // 234: aload 15
   // 236: invokespecial java/lang/StringBuilder.<init> ()V
   // 239: aload 0
   // 23a: astore 1
   // 23b: aload 12
   // 23d: astore 2
   // 23e: aload 15
   // 240: ldc_w "解密失败："
   // 243: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 246: pop
   // 247: aload 0
   // 248: astore 1
   // 249: aload 12
   // 24b: astore 2
   // 24c: aload 15
   // 24e: aload 13
   // 250: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
   // 253: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 256: pop
   // 257: aload 0
   // 258: astore 1
   // 259: aload 12
   // 25b: astore 2
   // 25c: aload 14
   // 25e: ldc_w "okd"
   // 261: aload 15
   // 263: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 266: invokevirtual com/tpln/core/utils/logrecord/LogRecordUtil.log (Ljava/lang/String;Ljava/lang/String;)V
   // 269: aload 0
   // 26a: astore 1
   // 26b: aload 12
   // 26d: astore 2
   // 26e: aload 13
   // 270: invokevirtual java/lang/Exception.printStackTrace ()V
   // 273: aload 12
   // 275: ifnull 27d
   // 278: aload 12
   // 27a: invokevirtual java/io/OutputStream.flush ()V
   // 27d: aload 12
   // 27f: ifnull 287
   // 282: aload 12
   // 284: invokevirtual java/io/OutputStream.close ()V
   // 287: aload 0
   // 288: ifnull 28f
   // 28b: aload 0
   // 28c: invokevirtual java/io/InputStream.close ()V
   // 28f: ldc_w ""
   // 292: areturn
   // 293: astore 12
   // 295: aload 1
   // 296: astore 0
   // 297: aload 2
   // 298: ifnull 29f
   // 29b: aload 2
   // 29c: invokevirtual java/io/OutputStream.flush ()V
   // 29f: aload 2
   // 2a0: ifnull 2a7
   // 2a3: aload 2
   // 2a4: invokevirtual java/io/OutputStream.close ()V
   // 2a7: aload 0
   // 2a8: ifnull 2af
   // 2ab: aload 0
   // 2ac: invokevirtual java/io/InputStream.close ()V
   // 2af: aload 12
   // 2b1: athrow
}

public fun decryptZipStream(inputByteArray: ByteArray, password: String): ByteArray {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: aload 0
   // 001: ldc_w "inputByteArray"
   // 004: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 007: aload 1
   // 008: ldc_w "password"
   // 00b: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 00e: new java/io/ByteArrayOutputStream
   // 011: dup
   // 012: invokespecial java/io/ByteArrayOutputStream.<init> ()V
   // 015: astore 12
   // 017: aconst_null
   // 018: astore 10
   // 01a: aconst_null
   // 01b: astore 11
   // 01d: aload 11
   // 01f: astore 9
   // 021: new com/ccl/jnitest/JNITest
   // 024: astore 13
   // 026: aload 11
   // 028: astore 9
   // 02a: aload 13
   // 02c: invokespecial com/ccl/jnitest/JNITest.<init> ()V
   // 02f: aload 11
   // 031: astore 9
   // 033: aload 13
   // 035: aload 1
   // 036: aload 1
   // 037: invokevirtual java/lang/String.length ()I
   // 03a: invokevirtual com/ccl/jnitest/JNITest.decrypt (Ljava/lang/String;I)I
   // 03d: istore 3
   // 03e: aload 11
   // 040: astore 9
   // 042: new java/io/ByteArrayInputStream
   // 045: astore 1
   // 046: aload 11
   // 048: astore 9
   // 04a: aload 1
   // 04b: aload 0
   // 04c: invokespecial java/io/ByteArrayInputStream.<init> ([B)V
   // 04f: sipush 1024
   // 052: newarray 8
   // 054: astore 10
   // 056: sipush 1024
   // 059: newarray 8
   // 05b: astore 9
   // 05d: aload 0
   // 05e: arraylength
   // 05f: iload 3
   // 060: isub
   // 061: istore 3
   // 062: iload 3
   // 063: sipush 1024
   // 066: irem
   // 067: istore 7
   // 069: iload 3
   // 06a: bipush 10
   // 06c: ishr
   // 06d: istore 3
   // 06e: iload 7
   // 070: ifne 076
   // 073: goto 079
   // 076: iinc 3 1
   // 079: bipush 1
   // 07a: istore 4
   // 07c: iload 4
   // 07e: iload 3
   // 07f: if_icmpgt 0e3
   // 082: aload 1
   // 083: aload 10
   // 085: invokevirtual java/io/ByteArrayInputStream.read ([B)I
   // 088: istore 6
   // 08a: iload 6
   // 08c: ifle 0e3
   // 08f: iload 6
   // 091: istore 5
   // 093: iload 7
   // 095: ifeq 0a6
   // 098: iload 6
   // 09a: istore 5
   // 09c: iload 4
   // 09e: iload 3
   // 09f: if_icmpne 0a6
   // 0a2: iload 7
   // 0a4: istore 5
   // 0a6: bipush 0
   // 0a7: istore 6
   // 0a9: iload 6
   // 0ab: iload 5
   // 0ad: if_icmpge 0d3
   // 0b0: aload 10
   // 0b2: iload 6
   // 0b4: baload
   // 0b5: istore 8
   // 0b7: iload 8
   // 0b9: ifne 0c1
   // 0bc: bipush -1
   // 0bd: istore 2
   // 0be: goto 0c7
   // 0c1: iload 8
   // 0c3: bipush 1
   // 0c4: isub
   // 0c5: i2b
   // 0c6: istore 2
   // 0c7: aload 9
   // 0c9: iload 6
   // 0cb: iload 2
   // 0cc: bastore
   // 0cd: iinc 6 1
   // 0d0: goto 0a9
   // 0d3: aload 12
   // 0d5: aload 9
   // 0d7: bipush 0
   // 0d8: iload 5
   // 0da: invokevirtual java/io/ByteArrayOutputStream.write ([BII)V
   // 0dd: iinc 4 1
   // 0e0: goto 07c
   // 0e3: aload 1
   // 0e4: invokevirtual java/io/InputStream.close ()V
   // 0e7: goto 112
   // 0ea: astore 0
   // 0eb: aload 1
   // 0ec: astore 9
   // 0ee: goto 121
   // 0f1: astore 9
   // 0f3: aload 1
   // 0f4: astore 0
   // 0f5: aload 9
   // 0f7: astore 1
   // 0f8: goto 103
   // 0fb: astore 0
   // 0fc: goto 121
   // 0ff: astore 1
   // 100: aload 10
   // 102: astore 0
   // 103: aload 0
   // 104: astore 9
   // 106: aload 1
   // 107: invokevirtual java/lang/Exception.printStackTrace ()V
   // 10a: aload 0
   // 10b: ifnull 112
   // 10e: aload 0
   // 10f: invokevirtual java/io/InputStream.close ()V
   // 112: aload 12
   // 114: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
   // 117: astore 0
   // 118: aload 0
   // 119: ldc_w "outStream.toByteArray()"
   // 11c: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 11f: aload 0
   // 120: areturn
   // 121: aload 9
   // 123: ifnull 12b
   // 126: aload 9
   // 128: invokevirtual java/io/InputStream.close ()V
   // 12b: aload 0
   // 12c: athrow
}

@Deprecated(message = "为了兼容之前的方法暂时保留", replaceWith = @ReplaceWith(expression = "deleteFileByFile(file)", imports = []))
public fun delFile(file: File?) {
   deleteFileByFile(var0);
}

public fun delete0KBFiles(root: String?) {
   if (var0 != null) {
      var var3: Array<File> = new File(var0).listFiles();
      if (var3 != null) {
         for (File var4 : var3) {
            if (var4.length() == 0L) {
               var4.delete();
            }
         }
      }
   }
}

public fun deleteFileByFile(file: File?) {
   if (var0 != null && var0.exists()) {
      if (var0.isFile()) {
         readDelete(var0);
      } else {
         var var4: Array<File> = var0.listFiles();
         if (var4 != null) {
            var var5: Boolean;
            if (var4.length == 0) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var5 xor true) {
               var var3: Int = var4.length;

               for (int var6 = 0; var6 < var3; var6++) {
                  deleteFileByFile(var4[var6]);
               }
            }
         }

         readDelete(var0);
      }
   }
}

public fun deleteFileByPath(path: String) {
   Intrinsics.g(var0, "path");
   deleteFileByFile(new File(var0));
}

public fun deleteFileByRegEx(dirPath: String, isPrefix: Boolean, mRegEx: String) {
   Intrinsics.g(var0, "dirPath");
   Intrinsics.g(var2, "mRegEx");

   var var10000: Exception;
   label86: {
      try {
         if (TextUtils.isEmpty(var0)) {
            return;
         }

         var var6: File = new File(var0);
         if (!var6.exists() || !var6.isDirectory() || TextUtils.isEmpty(var2)) {
            return;
         }

         var17 = var6.listFiles(new DeleteFileFilter(var1, var2));
      } catch (Exception var11) {
         var10000 = var11;
         break label86;
      }

      if (var17 == null) {
         return;
      }

      var var3: Int;
      try {
         var3 = var17.length;
      } catch (Exception var10) {
         var10000 = var10;
         break label86;
      }

      var var18: Boolean;
      if (var3 == 0) {
         var18 = 1;
      } else {
         var18 = 0;
      }

      if (!(var18 xor true)) {
         return;
      }

      var var5: Int;
      try {
         var5 = var17.length;
      } catch (Exception var9) {
         var10000 = var9;
         break label86;
      }

      var18 = 0;

      while (true) {
         if (var18 >= var5) {
            return;
         }

         var var13: File = var17[var18];

         label89: {
            var var20: StringBuilder;
            try {
               if (!var13.isFile() || !var13.exists()) {
                  break label89;
               }

               var1 = var13.delete();
               var20 = new StringBuilder();
               var20.append("删除符合条件的文件");
            } catch (Exception var8) {
               var10000 = var8;
               break;
            }

            if (var1) {
               var0 = "成功~";
            } else {
               var0 = "失败！";
            }

            try {
               var20.append(var0);
               L.e(var20.toString());
            } catch (Exception var7) {
               var10000 = var7;
               break;
            }
         }

         var18++;
      }
   }

   var10000.printStackTrace();
}

public fun deleteFilesByName(root: String?, fileNames: ArrayList<String?>) {
   Intrinsics.g(var1, "fileNames");
   if (var0 != null) {
      var var5: File = new File(var0);
      var var9: Array<File> = var5.listFiles();
      if (var9 != null) {
         var var4: Int = var9.length;

         for (int var2 = 0; var2 < var4; var2++) {
            var var6: File = var9[var2];
            if (var1.contains(var9[var2].getName())) {
               var6.delete();
            }
         }

         var var11: Boolean = false;

         var var10000: Exception;
         label54: {
            label41: {
               try {
                  if (var9.length != 0) {
                     break label41;
                  }
               } catch (Exception var8) {
                  var10000 = var8;
                  break label54;
               }

               var11 = true;
            }

            if (!var11) {
               return;
            }

            try {
               var5.delete();
               return;
            } catch (Exception var7) {
               var10000 = var7;
            }
         }

         var10000.printStackTrace();
      }
   }
}

public fun downloadToUnZip(
   downloadUrl: String?,
   savePath: String?,
   isShowDownLoadTips: Boolean,
   unZipPath: String?,
   decryptKey: String?,
   downloading: ((Int, String, Throwable?) -> Unit)?,
   unZip: ((String?, Boolean, String) -> Unit)?
) {
   var var7: java.lang.Boolean = java.lang.Boolean.FALSE;
   if (TextUtils.isEmpty(var0)) {
      L.dl("okd", "下载地址为空直接结束 并返回操作失败");
      if (var6 != null) {
         var6.invoke(var3, var7, "downloadUrl");
      }
   } else if (TextUtils.isEmpty(var1)) {
      L.dl("okd", "savePath为空直接结束 并返回操作失败");
      if (var6 != null) {
         var6.invoke(var3, var7, "savePath");
      }
   } else {
      var var9: DownLoadUtils = new DownLoadUtils();
      var var12: StringBuilder = new StringBuilder();
      var12.append(var0);
      var12.append(var1);
      var var11: java.lang.String = var12.toString();
      var var10: HashMap = downloadCountCache;
      var var8: Int = downloadCountCache.get(var11);
      var var13: Int = var8;
      if (var8 == null) {
         var13 = 0;
      }

      var10.put(var11, var13 + 1);
      var var14: StringBuilder = new StringBuilder();
      var14.append("开始第");
      var14.append(var10.get(var11));
      var14.append("次下载：");
      var14.append(var0);
      L.dl("okd", var14.toString());
      var9.downLoadFile(var0, var1, var2);
      var9.setOnDownLoadListener(
         new OnDownLoadListener(var5, var1, var11, var6, var3, var0, var2, var4) {
            final java.lang.String $decryptKey;
            final java.lang.String $downloadUrl;
            final Function3<Integer, java.lang.String, java.lang.Throwable, Unit> $downloading;
            final boolean $isShowDownLoadTips;
            final java.lang.String $key;
            final java.lang.String $savePath;
            final Function3<java.lang.String, java.lang.Boolean, java.lang.String, Unit> $unZip;
            final java.lang.String $unZipPath;

            {
               this.$downloading = var1;
               this.$savePath = var2;
               this.$key = var3;
               this.$unZip = var4;
               this.$unZipPath = var5;
               this.$downloadUrl = var6;
               this.$isShowDownLoadTips = var7;
               this.$decryptKey = var8;
            }

            @Override
            public void completed() {
               var var10: java.lang.Boolean = java.lang.Boolean.TRUE;
               var var9: java.lang.Boolean = java.lang.Boolean.FALSE;
               var var5: java.lang.String = this.$savePath;
               if (this.$savePath == null) {
                  var5 = "";
               }

               var var4: Boolean = new File(var5).exists();
               var var1: Int = 0;
               var var2: Int = 0;
               if (!var4) {
                  var var22: Int = FileUtilKt.getDownloadCountCache().get(this.$key);
                  var var12: Int = var22;
                  if (var22 == null) {
                     var12 = 0;
                  }

                  if (var12.intValue() > 3) {
                     L.dl("okd", "最终还是下载失败");
                     if (this.$unZip != null) {
                        this.$unZip.invoke(this.$unZipPath, var9, "unZipPath");
                     }

                     FileUtilKt.getDownloadCountCache().remove(this.$key);
                  } else {
                     FileUtilKt.downloadToUnZip(
                        this.$downloadUrl, this.$savePath, this.$isShowDownLoadTips, this.$unZipPath, this.$decryptKey, this.$downloading, this.$unZip
                     );
                  }
               } else {
                  FileUtilKt.getDownloadCountCache().remove(this.$key);
                  if (this.$downloading != null) {
                     this.$downloading.invoke(100, "completed", null);
                  }

                  if (TextUtils.isEmpty(this.$unZipPath)) {
                     L.dl("okd", "无须解压");
                     if (this.$unZip != null) {
                        this.$unZip.invoke(this.$unZipPath, var9, "unZipPath");
                     }
                  } else if (TextUtils.isEmpty(this.$decryptKey)) {
                     L.dl("okd", "无密码 直接解压");
                     var1 = -1;

                     while (var2 < 5) {
                        var var16: StringBuilder = new StringBuilder();
                        var16.append("无密码 第");
                        var16.append(++var2);
                        var16.append("次解压");
                        L.dl("okd", var16.toString());
                        var5 = this.$unZipPath;
                        if (this.$unZipPath == null) {
                           var5 = "";
                        }

                        var var3: Int = FileUtilKt.upZipFile(this.$savePath, var5);
                        var1 = var3;
                        if (var3 == 0) {
                           var1 = var3;
                           break;
                        }
                     }

                     if (var1 == 0) {
                        L.dl("okd", "无密码 解压成功");
                        if (this.$unZip != null) {
                           this.$unZip.invoke(this.$unZipPath, var10, "upZipFile");
                        }
                     } else {
                        L.dl("okd", "无密码 解压失败");
                        if (this.$unZip != null) {
                           this.$unZip.invoke(this.$unZipPath, var9, "upZipFile");
                        }
                     }
                  } else {
                     L.dl("okd", "有密码需要解密");
                     var5 = "";

                     while (var1 < 5) {
                        var5 = this.$savePath;
                        if (this.$savePath == null) {
                           var5 = "";
                        }

                        var var25: java.lang.String = this.$decryptKey;
                        if (this.$decryptKey == null) {
                           var25 = "";
                        }

                        var var30: java.lang.String = this.$unZipPath;
                        if (this.$unZipPath == null) {
                           var30 = "";
                        }

                        var25 = FileUtilKt.decryptZip(var5, var25, var30);
                        var1++;
                        var5 = var25;
                        if (!TextUtils.isEmpty(var25)) {
                           var5 = var25;
                           break;
                        }
                     }

                     if (TextUtils.isEmpty(var5)) {
                        if (this.$unZip != null) {
                           this.$unZip.invoke(var5, var9, "decryptZip");
                        }
                     } else if (this.$unZip != null) {
                        this.$unZip.invoke(var5, var10, "decryptZip");
                     }
                  }
               }
            }

            @Override
            public void error(@Nullable java.lang.Throwable var1) {
               var var3: Int = FileUtilKt.getDownloadCountCache().get(this.$key);
               var var2: Int = var3;
               if (var3 == null) {
                  var2 = 0;
               }

               if (var2.intValue() > 3) {
                  L.dl("okd", "最终还是下载失败");
                  if (this.$downloading != null) {
                     this.$downloading.invoke(-1, "error", var1);
                  }

                  if (this.$unZip != null) {
                     this.$unZip.invoke(this.$unZipPath, java.lang.Boolean.FALSE, "error");
                  }

                  FileUtilKt.getDownloadCountCache().remove(this.$key);
               } else {
                  FileUtilKt.downloadToUnZip(
                     this.$downloadUrl, this.$savePath, this.$isShowDownLoadTips, this.$unZipPath, this.$decryptKey, this.$downloading, this.$unZip
                  );
               }
            }

            @Override
            public void onPause() {
               FileUtilKt.getDownloadCountCache().remove(this.$key);
               if (this.$downloading != null) {
                  this.$downloading.invoke(-2, "onPause", null);
               }

               if (this.$unZip != null) {
                  this.$unZip.invoke(this.$unZipPath, java.lang.Boolean.FALSE, "onPause");
               }
            }

            @Override
            public void progress(int var1) {
               if (this.$downloading != null) {
                  this.$downloading.invoke(var1, "progress", null);
               }
            }
         }
      );
   }
}

@JvmSynthetic
fun `downloadToUnZip$default`(
   var0: java.lang.String,
   var1: java.lang.String,
   var2: Boolean,
   var3: java.lang.String,
   var4: java.lang.String,
   var5: Function3,
   var6: Function3,
   var7: Int,
   var8: Any
) {
   if ((var7 and 4) != 0) {
      var2 = false;
   }

   if ((var7 and 16) != 0) {
      var4 = null;
   }

   if ((var7 and 32) != 0) {
      var5 = null;
   }

   if ((var7 and 64) != 0) {
      var6 = null;
   }

   downloadToUnZip(var0, var1, var2, var3, var4, var5, var6);
}

public fun fileCopy(s: File?, t: File?) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: aload 0
   // 001: ifnull 125
   // 004: aload 1
   // 005: ifnonnull 00b
   // 008: goto 125
   // 00b: aconst_null
   // 00c: astore 5
   // 00e: aconst_null
   // 00f: astore 4
   // 011: aconst_null
   // 012: astore 3
   // 013: aconst_null
   // 014: astore 6
   // 016: new java/io/FileInputStream
   // 019: astore 2
   // 01a: aload 2
   // 01b: aload 0
   // 01c: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
   // 01f: new java/io/FileOutputStream
   // 022: astore 0
   // 023: aload 0
   // 024: aload 1
   // 025: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
   // 028: aload 2
   // 029: invokevirtual java/io/FileInputStream.getChannel ()Ljava/nio/channels/FileChannel;
   // 02c: astore 4
   // 02e: aload 6
   // 030: astore 1
   // 031: aload 5
   // 033: astore 3
   // 034: aload 0
   // 035: invokevirtual java/io/FileOutputStream.getChannel ()Ljava/nio/channels/FileChannel;
   // 038: astore 5
   // 03a: aload 5
   // 03c: astore 1
   // 03d: aload 5
   // 03f: astore 3
   // 040: aload 4
   // 042: lconst_0
   // 043: aload 4
   // 045: invokevirtual java/nio/channels/FileChannel.size ()J
   // 048: aload 5
   // 04a: invokevirtual java/nio/channels/FileChannel.transferTo (JJLjava/nio/channels/WritableByteChannel;)J
   // 04d: pop2
   // 04e: aload 2
   // 04f: invokevirtual java/io/FileInputStream.close ()V
   // 052: aload 4
   // 054: ifnull 05c
   // 057: aload 4
   // 059: invokevirtual java/nio/channels/FileChannel.close ()V
   // 05c: aload 0
   // 05d: invokevirtual java/io/FileOutputStream.close ()V
   // 060: aload 5
   // 062: ifnull 0ea
   // 065: aload 5
   // 067: invokevirtual java/nio/channels/FileChannel.close ()V
   // 06a: goto 0ea
   // 06d: astore 0
   // 06e: aload 0
   // 06f: invokevirtual java/lang/Exception.printStackTrace ()V
   // 072: goto 0ea
   // 075: astore 3
   // 076: aload 1
   // 077: astore 5
   // 079: aload 2
   // 07a: astore 1
   // 07b: aload 5
   // 07d: astore 2
   // 07e: goto 0f3
   // 081: astore 5
   // 083: aload 2
   // 084: astore 1
   // 085: aload 3
   // 086: astore 2
   // 087: aload 4
   // 089: astore 3
   // 08a: goto 0c5
   // 08d: astore 3
   // 08e: goto 098
   // 091: astore 3
   // 092: goto 0a0
   // 095: astore 3
   // 096: aconst_null
   // 097: astore 0
   // 098: aload 2
   // 099: astore 1
   // 09a: goto 0ad
   // 09d: astore 3
   // 09e: aconst_null
   // 09f: astore 0
   // 0a0: aload 2
   // 0a1: astore 1
   // 0a2: aload 3
   // 0a3: astore 2
   // 0a4: goto 0ba
   // 0a7: astore 3
   // 0a8: aconst_null
   // 0a9: astore 0
   // 0aa: aload 4
   // 0ac: astore 1
   // 0ad: aconst_null
   // 0ae: astore 4
   // 0b0: aconst_null
   // 0b1: astore 2
   // 0b2: goto 0f3
   // 0b5: astore 2
   // 0b6: aconst_null
   // 0b7: astore 0
   // 0b8: aload 3
   // 0b9: astore 1
   // 0ba: aconst_null
   // 0bb: astore 3
   // 0bc: aconst_null
   // 0bd: astore 4
   // 0bf: aload 2
   // 0c0: astore 5
   // 0c2: aload 4
   // 0c4: astore 2
   // 0c5: aload 5
   // 0c7: invokevirtual java/lang/Exception.printStackTrace ()V
   // 0ca: aload 1
   // 0cb: ifnull 0d2
   // 0ce: aload 1
   // 0cf: invokevirtual java/io/FileInputStream.close ()V
   // 0d2: aload 3
   // 0d3: ifnull 0da
   // 0d6: aload 3
   // 0d7: invokevirtual java/nio/channels/FileChannel.close ()V
   // 0da: aload 0
   // 0db: ifnull 0e2
   // 0de: aload 0
   // 0df: invokevirtual java/io/FileOutputStream.close ()V
   // 0e2: aload 2
   // 0e3: ifnull 0ea
   // 0e6: aload 2
   // 0e7: invokevirtual java/nio/channels/FileChannel.close ()V
   // 0ea: return
   // 0eb: astore 5
   // 0ed: aload 3
   // 0ee: astore 4
   // 0f0: aload 5
   // 0f2: astore 3
   // 0f3: aload 1
   // 0f4: ifnull 102
   // 0f7: aload 1
   // 0f8: invokevirtual java/io/FileInputStream.close ()V
   // 0fb: goto 102
   // 0fe: astore 0
   // 0ff: goto 11f
   // 102: aload 4
   // 104: ifnull 10c
   // 107: aload 4
   // 109: invokevirtual java/nio/channels/FileChannel.close ()V
   // 10c: aload 0
   // 10d: ifnull 114
   // 110: aload 0
   // 111: invokevirtual java/io/FileOutputStream.close ()V
   // 114: aload 2
   // 115: ifnull 123
   // 118: aload 2
   // 119: invokevirtual java/nio/channels/FileChannel.close ()V
   // 11c: goto 123
   // 11f: aload 0
   // 120: invokevirtual java/lang/Exception.printStackTrace ()V
   // 123: aload 3
   // 124: athrow
   // 125: return
}

public fun getAssetFileDescriptor(fileName: String): AssetFileDescriptor? {
   Intrinsics.g(var0, "fileName");

   var var10000: IOException;
   label36: {
      var var3: Application;
      try {
         var3 = AppManagerKt.getApplication();
      } catch (IOException var6) {
         var10000 = var6;
         break label36;
      }

      if (var3 == null) {
         return null;
      }

      try {
         var8 = var3.getAssets();
      } catch (IOException var5) {
         var10000 = var5;
         break label36;
      }

      if (var8 == null) {
         return null;
      }

      try {
         return var8.openFd(var0);
      } catch (IOException var4) {
         var10000 = var4;
      }
   }

   var10000.printStackTrace();
   return null;
}

public fun getAssetFileJson(context: Context, fileName: String?): String {
   Intrinsics.g(var0, "context");
   var var2: StringBuilder = new StringBuilder();

   label31: {
      var var10000: IOException;
      label30: {
         try {
            var var3: AssetManager = var0.getAssets();
            Intrinsics.d(var1);
            var8 = new BufferedReader(new InputStreamReader(var3.open(var1)));
         } catch (IOException var7) {
            var10000 = var7;
            break label30;
         }

         while (true) {
            try {
               var1 = var8.readLine();
            } catch (IOException var6) {
               var10000 = var6;
               break;
            }

            if (var1 == null) {
               break label31;
            }

            try {
               var2.append(var1);
            } catch (IOException var5) {
               var10000 = var5;
               break;
            }
         }
      }

      var10000.printStackTrace();
   }

   var var10: java.lang.String = var2.toString();
   Intrinsics.f(var10, "stringBuilder.toString()");
   return var10;
}

public fun getFileContent(file: File): String {
   label25: {
      Intrinsics.g(var0, "file");
      var var11: java.lang.String;
      if (var0.exists()) {
         var var9: InputStreamReader = new InputStreamReader(new FileInputStream(var0), Charsets.b);
         var var10: BufferedReader;
         if (var9 is BufferedReader) {
            var10 = var9 as BufferedReader;
         } else {
            var10 = new BufferedReader(var9, 8192);
         }

         var var1: java.lang.String;
         try {
            var1 = TextStreamsKt.c(var10);
         } catch (java.lang.Throwable var4) {
            var var2: java.lang.Throwable = var4;

            try {
               throw var2;
            } catch (java.lang.Throwable var3) {
               CloseableKt.a(var10, var4);
            }
         }

         CloseableKt.a(var10, null);
         var11 = var1.toString();
      } else {
         var11 = "";
      }

      return var11;
   }
}

public fun getFileContentByPath(path: String): String {
   Intrinsics.g(var0, "path");
   return getFileContent(new File(var0));
}

@JvmSynthetic
fun `getFileContentByPath$default`(var0: java.lang.String, var1: Int, var2: Any): java.lang.String {
   if ((var1 and 1) != 0) {
      var0 = "";
   }

   return getFileContentByPath(var0);
}

public fun getFileName(pathName: String): String {
   Intrinsics.g(var0, "pathName");
   var var1: Int = StringsKt.i0(var0, "/", 0, false, 6, null);
   var var2: Int = var0.length();
   if (var1 != -1 && var2 != -1) {
      var0 = var0.substring(var1 + 1, var2);
      Intrinsics.f(var0, "this as java.lang.String…ing(startIndex, endIndex)");
   } else {
      var0 = "null";
   }

   return var0;
}

public fun getFilePathToJson(filePath: String?): String {
   Intrinsics.d(var0);
   var var2: File = new File(var0);
   if (var2.exists() && var2.isFile()) {
      var var7: StringBuilder = new StringBuilder();

      label35: {
         var var10000: IOException;
         label34: {
            try {
               var11 = new BufferedReader(new InputStreamReader(new FileInputStream(var2), "UTF-8"));
            } catch (IOException var6) {
               var10000 = var6;
               break label34;
            }

            while (true) {
               var var9: java.lang.String;
               try {
                  var9 = var11.readLine();
               } catch (IOException var5) {
                  var10000 = var5;
                  break;
               }

               if (var9 == null) {
                  break label35;
               }

               try {
                  var7.append(var9);
               } catch (IOException var4) {
                  var10000 = var4;
                  break;
               }
            }
         }

         var10000.printStackTrace();
      }

      var0 = var7.toString();
      Intrinsics.f(var0, "stringBuilder.toString()");
      return var0;
   } else {
      return "";
   }
}

public fun getFileSize(path: String?): Long {
   var var1: Long = 0L;
   if (var0 != null) {
      var var5: File = new File(var0);
      var1 = 0L;
      if (var5.exists()) {
         var1 = 0L;
         if (var5.length() != 0L) {
            var1 = 0L;
            if (var5.listFiles() != null) {
               var1 = var5.length();
            }
         }
      }
   }

   return var1;
}

public fun getGalleryPath(): String {
   var var0: StringBuilder = new StringBuilder();
   var0.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
   var0.append("/Camera");
   return var0.toString();
}

public fun getLastPathSegmentByDot(path: String?): String {
   if (var0 != null) {
      var var1: Boolean;
      if (var0.length() > 0) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      if (var1) {
         var1 = StringsKt.h0(var0, '.', 0, false, 6, null);
         if (var1 > -1 && var1 < var0.length() - 1) {
            var0 = var0.substring(var1 + 1);
            Intrinsics.f(var0, "this as java.lang.String).substring(startIndex)");
            return var0;
         }
      }
   }

   var var2: java.lang.String = var0;
   if (var0 == null) {
      var2 = "";
   }

   return var2;
}

public fun getRealFileName(baseDir: String, absFileName: String): File {
   Intrinsics.g(var0, "baseDir");
   Intrinsics.g(var1, "absFileName");
   var var4: Regex = new Regex("/");
   var var2: Int = 0;
   var var9: Array<Any> = var4.split(var1, 0).toArray(new java.lang.String[0]);
   Intrinsics.e(var9, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
   var var5: Array<java.lang.String> = var9 as java.lang.String[];
   var var10: java.lang.String;
   if (StringsKt.t(var0, "/", false, 2, null)) {
      var10 = var0;
   } else {
      var var11: StringBuilder = new StringBuilder();
      var11.append(var0);
      var11.append('/');
      var10 = var11.toString();
   }

   var var8: File;
   if (var5.length > 1) {
      for (int var3 = var5.length; var2 < var3 - 1; var2++) {
         var var6: StringBuilder = new StringBuilder();
         var6.append(var10);
         var6.append(var5[var2]);
         var6.append('/');
         var10 = var6.toString();
         var var7: File = new File(var10);
         if (!var7.exists()) {
            var7.mkdirs();
         }
      }

      var8 = new File(var10, var5[var5.length - 1]);
   } else {
      var8 = new File(var0, var1);
   }

   return var8;
}

public fun isDirNameCommon(file: File): Boolean {
   Intrinsics.g(var0, "file");
   var var1: Boolean;
   if (var0.isDirectory() && TextUtils.equals(var0.getName(), "common")) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public fun isDirNameWithCommon(file: File): Boolean {
   Intrinsics.g(var0, "file");
   var var3: Boolean = var0.isDirectory();
   var var1: Boolean = false;
   if (var3) {
      var var4: java.lang.String = var0.getName();
      Intrinsics.f(var4, "file.name");
      var1 = false;
      if (StringsKt.P(var4, "common", false, 2, null)) {
         var1 = true;
      }
   }

   return var1;
}

public fun isFileExists(strFile: String?): Boolean {
   var var1: Boolean = false;
   if (var0 != null) {
      var var3: File = new File(var0);
      var1 = false;
      if (var3.exists()) {
         var1 = false;
         if (var3.length() != 0L) {
            var1 = true;
         }
      }
   }

   return var1;
}

public fun isFileNameWithCommon(file: File): Boolean {
   Intrinsics.g(var0, "file");
   var var3: Boolean = var0.isFile();
   var var1: Boolean = false;
   if (var3) {
      var var4: java.lang.String = var0.getName();
      Intrinsics.f(var4, "file.name");
      var1 = false;
      if (StringsKt.P(var4, "common", false, 2, null)) {
         var1 = true;
      }
   }

   return var1;
}

@JvmOverloads
fun listFileSortByModifyTime(var0: MutableList<File>?): MutableList<File>? {
   return listFileSortByModifyTime$default(var0, false, 2, null);
}

@JvmOverloads
public fun listFileSortByModifyTime(list: List<File>?, isDesc: Boolean): List<File>? {
   if (var1) {
      if (var0 != null) {
         CollectionsKt.J0(var0, new Comparator() {
            @Override
            public final int compare(T var1, T var2) {
               return ComparisonsKt.a((var2 as File).lastModified(), (var1 as File).lastModified());
            }
         });
      }
   } else if (var0 != null) {
      CollectionsKt.J0(var0, new Comparator() {
         @Override
         public final int compare(T var1, T var2) {
            return ComparisonsKt.a((var1 as File).lastModified(), (var2 as File).lastModified());
         }
      });
   }

   return var0;
}

@JvmSynthetic
fun `listFileSortByModifyTime$default`(var0: java.util.List, var1: Boolean, var2: Int, var3: Any): java.util.List {
   if ((var2 and 2) != 0) {
      var1 = false;
   }

   return listFileSortByModifyTime(var0, var1);
}

public fun mergeFiles(fPaths: Array<String?>?, resultPath: String?): Boolean {
   if (var0 != null) {
      var var2: Boolean;
      if (var0.length == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2 && !TextUtils.isEmpty(var1)) {
         var var10000: Exception;
         label130: {
            try {
               Intrinsics.d(var1);
               if (new File(var1).exists()) {
                  deleteFileByPath(var1);
               }
            } catch (Exception var13) {
               var10000 = var13;
               break label130;
            }

            var var29: File;
            label133: {
               try {
                  if (var0.length == 1) {
                     var29 = new File;
                     break label133;
                  }
               } catch (Exception var15) {
                  var10000 = var15;
                  break label130;
               }

               var var3: Int;
               var var26: Array<File>;
               try {
                  var26 = new File[var0.length];
                  var3 = var0.length;
               } catch (Exception var12) {
                  var10000 = var12;
                  break label130;
               }

               for (int var23 = 0; var23 < var3; var23++) {
                  try {
                     if (TextUtils.isEmpty(var0[var23])) {
                        return false;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     break label130;
                  }

                  var var6: java.lang.String = var0[var23];
                  if (var0[var23] != null) {
                     try {
                        var29 = new File(var6);
                        if (!var29.exists() || !var29.isFile()) {
                           return false;
                        }
                     } catch (Exception var14) {
                        var10000 = var14;
                        break label130;
                     }
                  }
               }

               try {
                  var22 = new FileOutputStream(new File(var1), true).getChannel();
                  var3 = var0.length;
               } catch (Exception var10) {
                  var10000 = var10;
                  break label130;
               }

               for (int var24 = 0; var24 < var3; var24++) {
                  try {
                     var var17: FileChannel = new FileInputStream(var26[var24]).getChannel();
                     var22.transferFrom(var17, var22.size(), var17.size());
                     var17.close();
                  } catch (Exception var9) {
                     var10000 = var9;
                     break label130;
                  }
               }

               try {
                  var22.close();
                  return true;
               } catch (Exception var7) {
                  var10000 = var7;
                  break label130;
               }
            }

            var var27: java.lang.String = var0[0];
            var var18: java.lang.String = var0[0];
            if (var27 == null) {
               var18 = "";
            }

            try {
               var29./* $VF: Unable to resugar constructor */<init>(var18);
               return var29.renameTo(new File(var1));
            } catch (Exception var8) {
               var10000 = var8;
            }
         }

         var10000.printStackTrace();
      }
   }

   return false;
}

private fun readDelete(file: File): Boolean {
   var var3: java.lang.String = var0.getParent();
   var var2: java.lang.String = var3;
   if (var3 == null) {
      var2 = "";
   }

   var var1: Boolean;
   if (!TextUtils.isEmpty(var2)) {
      var var5: StringBuilder = new StringBuilder();
      var5.append(var2);
      var5.append('/');
      var5.append(DateUtil.INSTANCE.systemCurrentTime());
      var var4: File = new File(var5.toString());
      var0.renameTo(var4);
      var1 = var4.delete();
   } else {
      var1 = true;
   }

   return var1;
}

public fun rename(path: String?, newFileName: String?): File? {
   if (var0 == null) {
      return null;
   } else if (TextUtils.isEmpty(var1)) {
      return new File(var0);
   } else {
      var var3: File = new File(var0);
      var var4: File = var3.getParentFile();
      var0 = null;
      if (var4 != null) {
         var0 = var4.getPath();
      }

      Intrinsics.d(var1);
      var var6: File = new File(var0, var1);
      var3.renameTo(var6);
      return var6;
   }
}

public fun saveStringToFile(content: String, filePath: String, fileName: String, fileSuffix: String): File? {
   label42: {
      Intrinsics.g(var0, "content");
      Intrinsics.g(var1, "filePath");
      Intrinsics.g(var2, "fileName");
      Intrinsics.g(var3, "fileSuffix");
      var var4: StringBuilder = new StringBuilder();
      var4.append(var1);
      var4.append('/');
      var4.append(var2);
      var4.append(var3);
      var var26: File = new File(var4.toString());
      var var24: File = var26.getParentFile();
      if (var24 != null) {
         var24.mkdirs();
      }

      var var10000: IOException;
      label43: {
         try {
            var25 = new FileOutputStream(var26);
         } catch (IOException var9) {
            var10000 = var9;
            break label43;
         }

         try {
            var var21: ByteArray = var0.getBytes(Charsets.b);
            Intrinsics.f(var21, "this as java.lang.String).getBytes(charset)");
            var25.write(var21);
         } catch (java.lang.Throwable var8) {
            var var20: java.lang.Throwable = var8;

            try {
               throw var20;
            } catch (java.lang.Throwable var6) {
               try {
                  CloseableKt.a(var25, var20);
               } catch (IOException var5) {
                  var10000 = var5;
                  break label43;
               }
            }
         }

         try {
            CloseableKt.a(var25, null);
            return var26;
         } catch (IOException var7) {
            var10000 = var7;
         }
      }

      var10000.printStackTrace();
      return null;
   }
}

public fun traverseFolder(path: String?): Int {
   var var1: Int = 0;
   if (var0 != null) {
      var var5: File = new File(var0);
      var1 = 0;
      if (var5.exists()) {
         var var7: LinkedList = new LinkedList();
         var var6: Array<File> = var5.listFiles();
         if (var6 != null) {
            Intrinsics.f(var6, "listFiles()");
            var var4: Int = var6.length;
            var var3: Int = 0;
            var var8: Int = 0;

            while (true) {
               var1 = var8;
               if (var3 >= var4) {
                  break;
               }

               var5 = var6[var3];
               if (var6[var3].isDirectory()) {
                  var7.add(var5);
               } else {
                  var8++;
               }

               var3++;
            }
         } else {
            var1 = 0;
         }

         while (!var7.isEmpty()) {
            var var13: Any = var7.removeFirst();
            Intrinsics.f(var13, "list.removeFirst()");
            var13 = (var13 as File).listFiles();
            if (var13 != null) {
               Intrinsics.f(var13, "listFiles()");
               var var11: Int = ((Object[])var13).length;
               var var9: Int = 0;
               var var10: Int = var1;

               while (true) {
                  var1 = var10;
                  if (var9 >= var11) {
                     break;
                  }

                  var var15: File = (File)((Object[])var13)[var9];
                  if (((Object[])var13)[var9].isDirectory()) {
                     var7.add(var15);
                  } else {
                     var10++;
                  }

                  var9++;
               }
            }
         }
      }
   }

   return var1;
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
   // 000: aload 1
   // 001: ldc "folderPath"
   // 003: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 006: getstatic com/tpln/core/utils/logrecord/LogRecordUtil.INSTANCE Lcom/tpln/core/utils/logrecord/LogRecordUtil;
   // 009: astore 3
   // 00a: new java/lang/StringBuilder
   // 00d: dup
   // 00e: invokespecial java/lang/StringBuilder.<init> ()V
   // 011: astore 4
   // 013: aload 4
   // 015: ldc_w "解压-文件地址"
   // 018: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 01b: pop
   // 01c: aload 4
   // 01e: aload 0
   // 01f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 022: pop
   // 023: aload 4
   // 025: ldc_w ", 解压地址："
   // 028: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 02b: pop
   // 02c: aload 4
   // 02e: aload 1
   // 02f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 032: pop
   // 033: aload 3
   // 034: ldc_w "okd"
   // 037: aload 4
   // 039: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 03c: invokevirtual com/tpln/core/utils/logrecord/LogRecordUtil.log (Ljava/lang/String;Ljava/lang/String;)V
   // 03f: new java/io/File
   // 042: dup
   // 043: aload 1
   // 044: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 047: astore 4
   // 049: aload 4
   // 04b: invokevirtual java/io/File.exists ()Z
   // 04e: ifne 057
   // 051: aload 4
   // 053: invokevirtual java/io/File.mkdirs ()Z
   // 056: pop
   // 057: aload 0
   // 058: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
   // 05b: ifeq 06a
   // 05e: aload 3
   // 05f: ldc_w "okd"
   // 062: ldc_w "解压-文件路径错误 返回失败"
   // 065: invokevirtual com/tpln/core/utils/logrecord/LogRecordUtil.log (Ljava/lang/String;Ljava/lang/String;)V
   // 068: bipush -1
   // 069: ireturn
   // 06a: aconst_null
   // 06b: astore 5
   // 06d: aconst_null
   // 06e: astore 3
   // 06f: aconst_null
   // 070: astore 6
   // 072: new java/io/File
   // 075: astore 7
   // 077: aload 0
   // 078: invokestatic kotlin/jvm/internal/Intrinsics.d (Ljava/lang/Object;)V
   // 07b: aload 7
   // 07d: aload 0
   // 07e: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 081: new java/util/zip/ZipFile
   // 084: astore 4
   // 086: aload 4
   // 088: aload 7
   // 08a: invokespecial java/util/zip/ZipFile.<init> (Ljava/io/File;)V
   // 08d: aload 4
   // 08f: invokevirtual java/util/zip/ZipFile.entries ()Ljava/util/Enumeration;
   // 092: astore 9
   // 094: aload 9
   // 096: ldc_w "zfile.entries()"
   // 099: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 09c: sipush 16384
   // 09f: newarray 8
   // 0a1: astore 10
   // 0a3: aconst_null
   // 0a4: astore 3
   // 0a5: aload 6
   // 0a7: astore 0
   // 0a8: aload 0
   // 0a9: astore 5
   // 0ab: aload 3
   // 0ac: astore 6
   // 0ae: aload 4
   // 0b0: astore 7
   // 0b2: aload 9
   // 0b4: invokeinterface java/util/Enumeration.hasMoreElements ()Z 1
   // 0b9: ifeq 2f3
   // 0bc: aload 0
   // 0bd: astore 5
   // 0bf: aload 3
   // 0c0: astore 6
   // 0c2: aload 4
   // 0c4: astore 7
   // 0c6: aload 9
   // 0c8: invokeinterface java/util/Enumeration.nextElement ()Ljava/lang/Object; 1
   // 0cd: astore 8
   // 0cf: aload 8
   // 0d1: ifnull 2c8
   // 0d4: aload 0
   // 0d5: astore 5
   // 0d7: aload 3
   // 0d8: astore 6
   // 0da: aload 4
   // 0dc: astore 7
   // 0de: aload 8
   // 0e0: checkcast java/util/zip/ZipEntry
   // 0e3: astore 11
   // 0e5: aload 0
   // 0e6: astore 5
   // 0e8: aload 3
   // 0e9: astore 6
   // 0eb: aload 4
   // 0ed: astore 7
   // 0ef: aload 11
   // 0f1: invokevirtual java/util/zip/ZipEntry.isDirectory ()Z
   // 0f4: ifeq 20e
   // 0f7: aload 0
   // 0f8: astore 5
   // 0fa: aload 3
   // 0fb: astore 6
   // 0fd: aload 4
   // 0ff: astore 7
   // 101: new java/lang/StringBuilder
   // 104: astore 8
   // 106: aload 0
   // 107: astore 5
   // 109: aload 3
   // 10a: astore 6
   // 10c: aload 4
   // 10e: astore 7
   // 110: aload 8
   // 112: invokespecial java/lang/StringBuilder.<init> ()V
   // 115: aload 0
   // 116: astore 5
   // 118: aload 3
   // 119: astore 6
   // 11b: aload 4
   // 11d: astore 7
   // 11f: aload 8
   // 121: aload 1
   // 122: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 125: pop
   // 126: aload 0
   // 127: astore 5
   // 129: aload 3
   // 12a: astore 6
   // 12c: aload 4
   // 12e: astore 7
   // 130: aload 8
   // 132: aload 11
   // 134: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
   // 137: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 13a: pop
   // 13b: aload 0
   // 13c: astore 5
   // 13e: aload 3
   // 13f: astore 6
   // 141: aload 4
   // 143: astore 7
   // 145: aload 8
   // 147: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 14a: astore 11
   // 14c: aload 0
   // 14d: astore 5
   // 14f: aload 3
   // 150: astore 6
   // 152: aload 4
   // 154: astore 7
   // 156: new java/lang/String
   // 159: astore 8
   // 15b: aload 0
   // 15c: astore 5
   // 15e: aload 3
   // 15f: astore 6
   // 161: aload 4
   // 163: astore 7
   // 165: ldc_w "8859_1"
   // 168: invokestatic java/nio/charset/Charset.forName (Ljava/lang/String;)Ljava/nio/charset/Charset;
   // 16b: astore 12
   // 16d: aload 0
   // 16e: astore 5
   // 170: aload 3
   // 171: astore 6
   // 173: aload 4
   // 175: astore 7
   // 177: aload 12
   // 179: ldc_w "forName(charsetName)"
   // 17c: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 17f: aload 0
   // 180: astore 5
   // 182: aload 3
   // 183: astore 6
   // 185: aload 4
   // 187: astore 7
   // 189: aload 11
   // 18b: aload 12
   // 18d: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
   // 190: astore 12
   // 192: aload 0
   // 193: astore 5
   // 195: aload 3
   // 196: astore 6
   // 198: aload 4
   // 19a: astore 7
   // 19c: aload 12
   // 19e: ldc_w "this as java.lang.String).getBytes(charset)"
   // 1a1: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 1a4: aload 0
   // 1a5: astore 5
   // 1a7: aload 3
   // 1a8: astore 6
   // 1aa: aload 4
   // 1ac: astore 7
   // 1ae: ldc_w "GB2312"
   // 1b1: invokestatic java/nio/charset/Charset.forName (Ljava/lang/String;)Ljava/nio/charset/Charset;
   // 1b4: astore 11
   // 1b6: aload 0
   // 1b7: astore 5
   // 1b9: aload 3
   // 1ba: astore 6
   // 1bc: aload 4
   // 1be: astore 7
   // 1c0: aload 11
   // 1c2: ldc_w "forName(charsetName)"
   // 1c5: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 1c8: aload 0
   // 1c9: astore 5
   // 1cb: aload 3
   // 1cc: astore 6
   // 1ce: aload 4
   // 1d0: astore 7
   // 1d2: aload 8
   // 1d4: aload 12
   // 1d6: aload 11
   // 1d8: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
   // 1db: aload 0
   // 1dc: astore 5
   // 1de: aload 3
   // 1df: astore 6
   // 1e1: aload 4
   // 1e3: astore 7
   // 1e5: new java/io/File
   // 1e8: astore 11
   // 1ea: aload 0
   // 1eb: astore 5
   // 1ed: aload 3
   // 1ee: astore 6
   // 1f0: aload 4
   // 1f2: astore 7
   // 1f4: aload 11
   // 1f6: aload 8
   // 1f8: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 1fb: aload 0
   // 1fc: astore 5
   // 1fe: aload 3
   // 1ff: astore 6
   // 201: aload 4
   // 203: astore 7
   // 205: aload 11
   // 207: invokevirtual java/io/File.mkdirs ()Z
   // 20a: pop
   // 20b: goto 0a8
   // 20e: aload 0
   // 20f: astore 5
   // 211: aload 3
   // 212: astore 6
   // 214: aload 4
   // 216: astore 7
   // 218: new java/io/FileOutputStream
   // 21b: astore 12
   // 21d: aload 0
   // 21e: astore 5
   // 220: aload 3
   // 221: astore 6
   // 223: aload 4
   // 225: astore 7
   // 227: aload 11
   // 229: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
   // 22c: astore 8
   // 22e: aload 0
   // 22f: astore 5
   // 231: aload 3
   // 232: astore 6
   // 234: aload 4
   // 236: astore 7
   // 238: aload 8
   // 23a: ldc_w "ze.name"
   // 23d: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 240: aload 0
   // 241: astore 5
   // 243: aload 3
   // 244: astore 6
   // 246: aload 4
   // 248: astore 7
   // 24a: aload 12
   // 24c: aload 1
   // 24d: aload 8
   // 24f: invokestatic com/tpln/core/utils/FileUtilKt.getRealFileName (Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
   // 252: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
   // 255: aload 0
   // 256: astore 5
   // 258: aload 3
   // 259: astore 6
   // 25b: aload 4
   // 25d: astore 7
   // 25f: new java/io/BufferedOutputStream
   // 262: dup
   // 263: aload 12
   // 265: invokespecial java/io/BufferedOutputStream.<init> (Ljava/io/OutputStream;)V
   // 268: astore 8
   // 26a: new java/io/BufferedInputStream
   // 26d: astore 3
   // 26e: aload 3
   // 26f: aload 4
   // 271: aload 11
   // 273: invokevirtual java/util/zip/ZipFile.getInputStream (Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;
   // 276: invokespecial java/io/BufferedInputStream.<init> (Ljava/io/InputStream;)V
   // 279: aload 3
   // 27a: aload 10
   // 27c: bipush 0
   // 27d: sipush 16384
   // 280: invokevirtual java/io/BufferedInputStream.read ([BII)I
   // 283: istore 2
   // 284: iload 2
   // 285: bipush -1
   // 286: if_icmpeq 295
   // 289: aload 8
   // 28b: aload 10
   // 28d: bipush 0
   // 28e: iload 2
   // 28f: invokevirtual java/io/BufferedOutputStream.write ([BII)V
   // 292: goto 279
   // 295: aload 8
   // 297: invokevirtual java/io/BufferedOutputStream.flush ()V
   // 29a: aload 12
   // 29c: invokevirtual java/io/FileOutputStream.close ()V
   // 29f: aload 3
   // 2a0: astore 0
   // 2a1: aload 8
   // 2a3: astore 3
   // 2a4: goto 0a8
   // 2a7: astore 1
   // 2a8: aload 3
   // 2a9: astore 0
   // 2aa: goto 2b6
   // 2ad: astore 1
   // 2ae: aload 3
   // 2af: astore 0
   // 2b0: aload 1
   // 2b1: astore 3
   // 2b2: goto 2c0
   // 2b5: astore 1
   // 2b6: aload 0
   // 2b7: astore 5
   // 2b9: aload 8
   // 2bb: astore 0
   // 2bc: goto 3da
   // 2bf: astore 3
   // 2c0: aload 0
   // 2c1: astore 1
   // 2c2: aload 8
   // 2c4: astore 0
   // 2c5: goto 33d
   // 2c8: aload 0
   // 2c9: astore 5
   // 2cb: aload 3
   // 2cc: astore 6
   // 2ce: aload 4
   // 2d0: astore 7
   // 2d2: new java/lang/NullPointerException
   // 2d5: astore 1
   // 2d6: aload 0
   // 2d7: astore 5
   // 2d9: aload 3
   // 2da: astore 6
   // 2dc: aload 4
   // 2de: astore 7
   // 2e0: aload 1
   // 2e1: ldc_w "null cannot be cast to non-null type java.util.zip.ZipEntry"
   // 2e4: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
   // 2e7: aload 0
   // 2e8: astore 5
   // 2ea: aload 3
   // 2eb: astore 6
   // 2ed: aload 4
   // 2ef: astore 7
   // 2f1: aload 1
   // 2f2: athrow
   // 2f3: aload 0
   // 2f4: ifnull 2fb
   // 2f7: aload 0
   // 2f8: invokevirtual java/io/InputStream.close ()V
   // 2fb: aload 3
   // 2fc: ifnull 303
   // 2ff: aload 3
   // 300: invokevirtual java/io/OutputStream.close ()V
   // 303: aload 4
   // 305: invokevirtual java/util/zip/ZipFile.close ()V
   // 308: bipush 0
   // 309: ireturn
   // 30a: astore 5
   // 30c: aload 0
   // 30d: astore 1
   // 30e: aload 3
   // 30f: astore 0
   // 310: aload 5
   // 312: astore 3
   // 313: goto 33d
   // 316: astore 1
   // 317: aconst_null
   // 318: astore 0
   // 319: aload 3
   // 31a: astore 5
   // 31c: goto 3da
   // 31f: astore 3
   // 320: aconst_null
   // 321: astore 0
   // 322: aload 5
   // 324: astore 1
   // 325: goto 33d
   // 328: astore 1
   // 329: aconst_null
   // 32a: astore 4
   // 32c: aconst_null
   // 32d: astore 0
   // 32e: aload 3
   // 32f: astore 5
   // 331: goto 3da
   // 334: astore 3
   // 335: aconst_null
   // 336: astore 4
   // 338: aconst_null
   // 339: astore 0
   // 33a: aload 5
   // 33c: astore 1
   // 33d: aload 1
   // 33e: astore 5
   // 340: aload 0
   // 341: astore 6
   // 343: aload 4
   // 345: astore 7
   // 347: getstatic com/tpln/core/utils/logrecord/LogRecordUtil.INSTANCE Lcom/tpln/core/utils/logrecord/LogRecordUtil;
   // 34a: astore 9
   // 34c: aload 1
   // 34d: astore 5
   // 34f: aload 0
   // 350: astore 6
   // 352: aload 4
   // 354: astore 7
   // 356: new java/lang/StringBuilder
   // 359: astore 8
   // 35b: aload 1
   // 35c: astore 5
   // 35e: aload 0
   // 35f: astore 6
   // 361: aload 4
   // 363: astore 7
   // 365: aload 8
   // 367: invokespecial java/lang/StringBuilder.<init> ()V
   // 36a: aload 1
   // 36b: astore 5
   // 36d: aload 0
   // 36e: astore 6
   // 370: aload 4
   // 372: astore 7
   // 374: aload 8
   // 376: ldc_w "解压-解压失败："
   // 379: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 37c: pop
   // 37d: aload 1
   // 37e: astore 5
   // 380: aload 0
   // 381: astore 6
   // 383: aload 4
   // 385: astore 7
   // 387: aload 8
   // 389: aload 3
   // 38a: invokevirtual java/lang/Exception.getStackTrace ()[Ljava/lang/StackTraceElement;
   // 38d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
   // 390: pop
   // 391: aload 1
   // 392: astore 5
   // 394: aload 0
   // 395: astore 6
   // 397: aload 4
   // 399: astore 7
   // 39b: aload 9
   // 39d: ldc_w "okd"
   // 3a0: aload 8
   // 3a2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 3a5: invokevirtual com/tpln/core/utils/logrecord/LogRecordUtil.log (Ljava/lang/String;Ljava/lang/String;)V
   // 3a8: aload 1
   // 3a9: astore 5
   // 3ab: aload 0
   // 3ac: astore 6
   // 3ae: aload 4
   // 3b0: astore 7
   // 3b2: aload 3
   // 3b3: invokevirtual java/lang/Exception.printStackTrace ()V
   // 3b6: aload 1
   // 3b7: ifnull 3be
   // 3ba: aload 1
   // 3bb: invokevirtual java/io/InputStream.close ()V
   // 3be: aload 0
   // 3bf: ifnull 3c6
   // 3c2: aload 0
   // 3c3: invokevirtual java/io/OutputStream.close ()V
   // 3c6: aload 4
   // 3c8: ifnull 3d0
   // 3cb: aload 4
   // 3cd: invokevirtual java/util/zip/ZipFile.close ()V
   // 3d0: bipush -1
   // 3d1: ireturn
   // 3d2: astore 1
   // 3d3: aload 7
   // 3d5: astore 4
   // 3d7: aload 6
   // 3d9: astore 0
   // 3da: aload 5
   // 3dc: ifnull 3e4
   // 3df: aload 5
   // 3e1: invokevirtual java/io/InputStream.close ()V
   // 3e4: aload 0
   // 3e5: ifnull 3ec
   // 3e8: aload 0
   // 3e9: invokevirtual java/io/OutputStream.close ()V
   // 3ec: aload 4
   // 3ee: ifnull 3f6
   // 3f1: aload 4
   // 3f3: invokevirtual java/util/zip/ZipFile.close ()V
   // 3f6: aload 1
   // 3f7: athrow
}

public fun zipAssetsFolder(context: Context, folderName: String, zipFilePath: String, rootFolderName: String?) {
   label15: {
      Intrinsics.g(var0, "context");
      Intrinsics.g(var1, "folderName");
      Intrinsics.g(var2, "zipFilePath");
      var var4: AssetManager = var0.getAssets();
      var var9: ZipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(var2)));
      var var8: java.lang.String = var3;
      if (var3 == null) {
         var8 = var1;
      }

      try {
         var var10: StringBuilder = new StringBuilder();
         var10.append(var8);
         var10.append('/');
         var9.putNextEntry(new ZipEntry(var10.toString()));
         var9.closeEntry();
         Intrinsics.f(var4, "assetManager");
         zipFiles(var4, var1, var1, var9);
      } catch (java.lang.Throwable var6) {
         var9.close();
      }

      var9.close();
   }
}

@JvmSynthetic
fun `zipAssetsFolder$default`(var0: Context, var1: java.lang.String, var2: java.lang.String, var3: java.lang.String, var4: Int, var5: Any) {
   if ((var4 and 8) != 0) {
      var3 = null;
   }

   zipAssetsFolder(var0, var1, var2, var3);
}

@Throws(java/io/IOException::class)
private fun zipFiles(assetManager: AssetManager, folderName: String, parentFolder: String, zipOutputStream: ZipOutputStream) {
   var var8: Array<java.lang.String> = var0.list(var1);
   if (var8 != null) {
      var var7: ByteArray = new byte[1024];
      var var5: Int = var8.length;

      label49:
      for (int var4 = 0; var4 < var5; var4++) {
         var var10: java.lang.String = var8[var4];
         var var9: StringBuilder = new StringBuilder();
         var9.append(var2);
         var9.append('/');
         var9.append(var10);
         var var17: java.lang.String = var9.toString();
         var var11: StringBuilder = new StringBuilder();
         var11.append(var1);
         var11.append('/');
         var11.append(var10);
         var10 = var11.toString();

         label45: {
            try {
               var19 = var0.open(var10);
               Intrinsics.f(var19, "assetManager.open(fullPath)");
               var3.putNextEntry(new ZipEntry(var17));
            } catch (IOException var16) {
               break label45;
            }

            while (true) {
               var var6: Int;
               try {
                  var6 = var19.read(var7);
               } catch (IOException var14) {
                  break;
               }

               if (var6 <= 0) {
                  try {
                     var3.closeEntry();
                     var19.close();
                     continue label49;
                  } catch (IOException var13) {
                     break;
                  }
               }

               try {
                  var3.write(var7, 0, var6);
               } catch (IOException var15) {
                  break;
               }
            }
         }

         zipFiles(var0, var10, var17, var3);
      }
   }
}

public fun zipFolder(folderPath: String, zipFilePath: String) {
   Intrinsics.g(var0, "folderPath");
   Intrinsics.g(var1, "zipFilePath");
   var var21: File = new File(var0);
   if (var21.exists() && var21.isDirectory()) {
      var var2: File = new File(var1).getParentFile();
      if (var2 == null || var2.exists() || var2.mkdirs()) {
         var var25: ZipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(var1)));

         var var26: IOException;
         label58: {
            label68: {
               label69: {
                  try {
                     try {
                        zipFolderContents(var21, "", var25);
                        break label68;
                     } catch (IOException var7) {
                        var22 = var7;
                     }
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label69;
                  }

                  try {
                     var22.printStackTrace();
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break label69;
                  }

                  try {
                     var25.close();
                     return;
                  } catch (IOException var4) {
                     var26 = var4;
                     break label58;
                  }
               }

               try {
                  var25.close();
               } catch (IOException var3) {
                  var3.printStackTrace();
               }

               throw var10000;
            }

            try {
               var25.close();
               return;
            } catch (IOException var5) {
               var26 = var5;
            }
         }

         var26.printStackTrace();
      }
   }
}

private fun zipFolderContents(folder: File, relativePath: String, zipOutputStream: ZipOutputStream) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 00: aload 0
   // 01: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
   // 04: astore 6
   // 06: aload 6
   // 08: ifnull d4
   // 0b: aload 6
   // 0d: arraylength
   // 0e: istore 4
   // 10: bipush 0
   // 11: istore 3
   // 12: iload 3
   // 13: iload 4
   // 15: if_icmpge d4
   // 18: aload 6
   // 1a: iload 3
   // 1b: aaload
   // 1c: astore 7
   // 1e: aload 1
   // 1f: invokestatic kotlin/text/StringsKt.x (Ljava/lang/CharSequence;)Z
   // 22: ifeq 2e
   // 25: aload 7
   // 27: invokevirtual java/io/File.getName ()Ljava/lang/String;
   // 2a: astore 0
   // 2b: goto 52
   // 2e: new java/lang/StringBuilder
   // 31: dup
   // 32: invokespecial java/lang/StringBuilder.<init> ()V
   // 35: astore 0
   // 36: aload 0
   // 37: aload 1
   // 38: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 3b: pop
   // 3c: aload 0
   // 3d: bipush 47
   // 3f: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
   // 42: pop
   // 43: aload 0
   // 44: aload 7
   // 46: invokevirtual java/io/File.getName ()Ljava/lang/String;
   // 49: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 4c: pop
   // 4d: aload 0
   // 4e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 51: astore 0
   // 52: aload 7
   // 54: invokevirtual java/io/File.isDirectory ()Z
   // 57: ifeq 73
   // 5a: aload 7
   // 5c: ldc_w "file"
   // 5f: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 62: aload 0
   // 63: ldc_w "entryName"
   // 66: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 69: aload 7
   // 6b: aload 0
   // 6c: aload 2
   // 6d: invokestatic com/tpln/core/utils/FileUtilKt.zipFolderContents (Ljava/io/File;Ljava/lang/String;Ljava/util/zip/ZipOutputStream;)V
   // 70: goto c3
   // 73: new java/io/BufferedInputStream
   // 76: dup
   // 77: new java/io/FileInputStream
   // 7a: dup
   // 7b: aload 7
   // 7d: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
   // 80: invokespecial java/io/BufferedInputStream.<init> (Ljava/io/InputStream;)V
   // 83: astore 7
   // 85: new java/util/zip/ZipEntry
   // 88: dup
   // 89: aload 0
   // 8a: invokespecial java/util/zip/ZipEntry.<init> (Ljava/lang/String;)V
   // 8d: astore 0
   // 8e: aload 2
   // 8f: aload 0
   // 90: invokevirtual java/util/zip/ZipOutputStream.putNextEntry (Ljava/util/zip/ZipEntry;)V
   // 93: sipush 1024
   // 96: newarray 8
   // 98: astore 0
   // 99: aload 7
   // 9b: aload 0
   // 9c: invokevirtual java/io/BufferedInputStream.read ([B)I
   // 9f: istore 5
   // a1: iload 5
   // a3: ifle ba
   // a6: aload 2
   // a7: aload 0
   // a8: bipush 0
   // a9: iload 5
   // ab: invokevirtual java/util/zip/ZipOutputStream.write ([BII)V
   // ae: goto 99
   // b1: astore 0
   // b2: goto c9
   // b5: astore 0
   // b6: aload 0
   // b7: invokevirtual java/io/IOException.printStackTrace ()V
   // ba: aload 7
   // bc: invokevirtual java/io/BufferedInputStream.close ()V
   // bf: aload 2
   // c0: invokevirtual java/util/zip/ZipOutputStream.closeEntry ()V
   // c3: iinc 3 1
   // c6: goto 12
   // c9: aload 7
   // cb: invokevirtual java/io/BufferedInputStream.close ()V
   // ce: aload 2
   // cf: invokevirtual java/util/zip/ZipOutputStream.closeEntry ()V
   // d2: aload 0
   // d3: athrow
   // d4: return
}

