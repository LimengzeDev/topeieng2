package com.tpln.enbook.base.utils

import android.media.MediaPlayer
import android.text.TextUtils
import android.text.format.DateFormat
import com.ccl.jnitest.JNITest
import com.tpln.core.exts.FileExtsKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.FileUtilKt
import com.tpln.core.utils.FileUtils
import com.tpln.core.utils.L
import com.tpln.core.utils.FileUtils.Companion
import com.tpln.core.utils.download.DownLoadUtils
import com.tpln.enbook.crash.EnBookCrashUtils
import java.io.File
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Comparator
import java.util.Date
import java.util.TimeZone
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@JvmSynthetic
fun a(var0: File): Boolean {
   return getMP3FilesDuration$lambda-1(var0);
}

@JvmSynthetic
fun b(var0: File): Boolean {
   return cleanOldZipFiles$lambda-3(var0);
}

public fun calculateStrNumAndTime(str: String): Long {
   Intrinsics.g(var0, "str");
   var var11: CharArray = var0.toCharArray();
   Intrinsics.f(var11, "this as java.lang.String).toCharArray()");
   var var5: Int = var11.length;
   var var2: Int = 0;
   var var4: Int = 0;

   while (var2 < var5) {
      var var3: Int;
      label24: {
         var var1: Char = var11[var2];
         var var10: StringBuilder = new StringBuilder();
         var10.append(var1);
         var10.append("");
         if (!TextUtils.equals(var10.toString(), " ")) {
            var10 = new StringBuilder();
            var10.append(var1);
            var10.append("");
            if (!TextUtils.equals(var10.toString(), "!")) {
               var10 = new StringBuilder();
               var10.append(var1);
               var10.append("");
               if (!TextUtils.equals(var10.toString(), ".")) {
                  var10 = new StringBuilder();
                  var10.append(var1);
                  var10.append("");
                  var3 = var4;
                  if (!TextUtils.equals(var10.toString(), ",")) {
                     break label24;
                  }
               }
            }
         }

         var3 = var4 + 1;
      }

      var2++;
      var4 = var3;
   }

   var var8: Long = (long)Math.ceil((double)var4 * 0.8) * (long)1000;
   var var6: Long = var8;
   if (var8 < 8000L) {
      var6 = 8000L;
   }

   return var6;
}

private fun cleanOldZipFiles(directory: File?, maxFiles: Int) {
   if (var0 != null) {
      var var10000: Exception;
      label69: {
         try {
            if (!var0.isDirectory()) {
               return;
            }
         } catch (Exception var9) {
            var10000 = var9;
            break label69;
         }

         if (var1 <= 0) {
            return;
         }

         var var4: Array<File>;
         try {
            var4 = var0.listFiles(b.a);
         } catch (Exception var8) {
            var10000 = var8;
            break label69;
         }

         if (var4 == null) {
            return;
         }

         try {
            if (var4.length <= var1) {
               return;
            }
         } catch (Exception var7) {
            var10000 = var7;
            break label69;
         }

         var var3: Int;
         try {
            var11 = ArraysKt.d0(var4, new Comparator() {
               @Override
               public final int compare(T var1, T var2) {
                  return ComparisonsKt.a((var1 as File).lastModified(), (var2 as File).lastModified());
               }
            });
            var3 = var4.length;
         } catch (Exception var6) {
            var10000 = var6;
            break label69;
         }

         var var2: Int = 0;

         while (true) {
            if (var2 >= var3 - var1) {
               return;
            }

            try {
               var var13: File = var11.get(var2) as File;
               if (var13.isFile()) {
                  var13.delete();
               }
            } catch (Exception var5) {
               var10000 = var5;
               break;
            }

            var2++;
         }
      }

      var10000.getMessage();
   }
}

fun `cleanOldZipFiles$lambda-3`(var0: File): Boolean {
   var var3: Boolean = var0.isFile();
   var var1: Boolean = false;
   if (var3) {
      var var4: java.lang.String = var0.getName();
      Intrinsics.f(var4, "file.name");
      var1 = false;
      if (StringsKt.t(var4, ".zip", false, 2, null)) {
         var1 = true;
      }
   }

   return var1;
}

public fun createDir(path: String) {
   Intrinsics.g(var0, "path");
   var var1: File = new File(var0);
   if (!var1.exists()) {
      var1.mkdirs();
   }
}

public fun decryptZIP(keyLength: Int, bookId: String, bookVersion: String): String? {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: aload 1
   // 001: ldc "bookId"
   // 003: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 006: aload 2
   // 007: ldc "bookVersion"
   // 009: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 00c: new java/lang/StringBuilder
   // 00f: dup
   // 010: invokespecial java/lang/StringBuilder.<init> ()V
   // 013: astore 14
   // 015: aload 14
   // 017: ldc "decryptZIP - keyLength: "
   // 019: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 01c: pop
   // 01d: aload 14
   // 01f: iload 0
   // 020: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
   // 023: pop
   // 024: aload 14
   // 026: ldc ", bookId: "
   // 028: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 02b: pop
   // 02c: aload 14
   // 02e: aload 1
   // 02f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 032: pop
   // 033: aload 14
   // 035: ldc ", bookVersion: "
   // 037: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 03a: pop
   // 03b: aload 14
   // 03d: aload 2
   // 03e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 041: pop
   // 042: ldc "书籍"
   // 044: aload 14
   // 046: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 049: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 04c: new java/lang/StringBuilder
   // 04f: dup
   // 050: invokespecial java/lang/StringBuilder.<init> ()V
   // 053: astore 14
   // 055: getstatic com/tpln/enbook/base/utils/EnBookConstants.INSTANCE Lcom/tpln/enbook/base/utils/EnBookConstants;
   // 058: astore 17
   // 05a: aload 14
   // 05c: aload 17
   // 05e: invokevirtual com/tpln/enbook/base/utils/EnBookConstants.getGLocalReadDataDownLoadPath ()Ljava/lang/String;
   // 061: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 064: pop
   // 065: aload 14
   // 067: aload 1
   // 068: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 06b: pop
   // 06c: aload 14
   // 06e: bipush 45
   // 070: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
   // 073: pop
   // 074: aload 14
   // 076: aload 2
   // 077: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 07a: pop
   // 07b: aload 14
   // 07d: ldc ".zip"
   // 07f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 082: pop
   // 083: aload 14
   // 085: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 088: astore 18
   // 08a: new java/io/File
   // 08d: dup
   // 08e: aload 18
   // 090: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 093: astore 14
   // 095: aload 14
   // 097: invokevirtual java/io/File.exists ()Z
   // 09a: istore 13
   // 09c: aconst_null
   // 09d: astore 15
   // 09f: aconst_null
   // 0a0: astore 16
   // 0a2: iload 13
   // 0a4: ifne 0a9
   // 0a7: aconst_null
   // 0a8: areturn
   // 0a9: new java/lang/StringBuilder
   // 0ac: dup
   // 0ad: invokespecial java/lang/StringBuilder.<init> ()V
   // 0b0: astore 19
   // 0b2: aload 19
   // 0b4: aload 17
   // 0b6: invokevirtual com/tpln/enbook/base/utils/EnBookConstants.getGLocalReadDataPath ()Ljava/lang/String;
   // 0b9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0bc: pop
   // 0bd: aload 19
   // 0bf: aload 1
   // 0c0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0c3: pop
   // 0c4: aload 19
   // 0c6: bipush 45
   // 0c8: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
   // 0cb: pop
   // 0cc: aload 19
   // 0ce: aload 2
   // 0cf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0d2: pop
   // 0d3: aload 19
   // 0d5: ldc ".zip"
   // 0d7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0da: pop
   // 0db: aload 19
   // 0dd: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 0e0: astore 17
   // 0e2: new java/io/File
   // 0e5: dup
   // 0e6: aload 17
   // 0e8: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 0eb: astore 1
   // 0ec: aload 1
   // 0ed: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
   // 0f0: invokevirtual java/io/File.exists ()Z
   // 0f3: ifne 0fe
   // 0f6: aload 1
   // 0f7: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
   // 0fa: invokevirtual java/io/File.mkdirs ()Z
   // 0fd: pop
   // 0fe: new java/io/FileInputStream
   // 101: astore 1
   // 102: aload 1
   // 103: aload 18
   // 105: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
   // 108: new java/io/FileOutputStream
   // 10b: astore 2
   // 10c: aload 2
   // 10d: aload 17
   // 10f: invokespecial java/io/FileOutputStream.<init> (Ljava/lang/String;)V
   // 112: sipush 1024
   // 115: newarray 8
   // 117: astore 19
   // 119: sipush 1024
   // 11c: newarray 8
   // 11e: astore 18
   // 120: aload 14
   // 122: invokevirtual java/io/File.length ()J
   // 125: lstore 9
   // 127: lload 9
   // 129: iload 0
   // 12a: i2l
   // 12b: lsub
   // 12c: lstore 11
   // 12e: sipush 1024
   // 131: i2l
   // 132: lstore 9
   // 134: lload 11
   // 136: lload 9
   // 138: lrem
   // 139: l2i
   // 13a: istore 7
   // 13c: lload 11
   // 13e: bipush 10
   // 140: lshr
   // 141: l2i
   // 142: istore 0
   // 143: iload 7
   // 145: ifne 14b
   // 148: goto 14e
   // 14b: iinc 0 1
   // 14e: bipush 1
   // 14f: istore 4
   // 151: iload 4
   // 153: iload 0
   // 154: if_icmpgt 1c3
   // 157: aload 2
   // 158: astore 14
   // 15a: aload 1
   // 15b: astore 15
   // 15d: aload 1
   // 15e: aload 19
   // 160: invokevirtual java/io/FileInputStream.read ([B)I
   // 163: istore 6
   // 165: iload 6
   // 167: ifle 1c3
   // 16a: iload 6
   // 16c: istore 5
   // 16e: iload 7
   // 170: ifeq 181
   // 173: iload 6
   // 175: istore 5
   // 177: iload 4
   // 179: iload 0
   // 17a: if_icmpne 181
   // 17d: iload 7
   // 17f: istore 5
   // 181: bipush 0
   // 182: istore 6
   // 184: iload 6
   // 186: iload 5
   // 188: if_icmpge 1ae
   // 18b: aload 19
   // 18d: iload 6
   // 18f: baload
   // 190: istore 8
   // 192: iload 8
   // 194: ifne 19c
   // 197: bipush -1
   // 198: istore 3
   // 199: goto 1a2
   // 19c: iload 8
   // 19e: bipush 1
   // 19f: isub
   // 1a0: i2b
   // 1a1: istore 3
   // 1a2: aload 18
   // 1a4: iload 6
   // 1a6: iload 3
   // 1a7: bastore
   // 1a8: iinc 6 1
   // 1ab: goto 184
   // 1ae: aload 2
   // 1af: astore 14
   // 1b1: aload 1
   // 1b2: astore 15
   // 1b4: aload 2
   // 1b5: aload 18
   // 1b7: bipush 0
   // 1b8: iload 5
   // 1ba: invokevirtual java/io/FileOutputStream.write ([BII)V
   // 1bd: iinc 4 1
   // 1c0: goto 151
   // 1c3: aload 2
   // 1c4: astore 14
   // 1c6: aload 1
   // 1c7: astore 15
   // 1c9: aload 2
   // 1ca: invokevirtual java/io/FileOutputStream.flush ()V
   // 1cd: aload 2
   // 1ce: invokevirtual java/io/OutputStream.close ()V
   // 1d1: goto 1de
   // 1d4: astore 2
   // 1d5: ldc_w "download"
   // 1d8: ldc_w "IOException exception"
   // 1db: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 1de: aload 1
   // 1df: invokevirtual java/io/InputStream.close ()V
   // 1e2: goto 1ef
   // 1e5: astore 1
   // 1e6: ldc_w "download"
   // 1e9: ldc_w "IOException exception"
   // 1ec: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 1ef: bipush 1
   // 1f0: istore 0
   // 1f1: goto 2cf
   // 1f4: astore 14
   // 1f6: goto 2e7
   // 1f9: astore 14
   // 1fb: goto 231
   // 1fe: astore 14
   // 200: goto 272
   // 203: astore 14
   // 205: goto 2a2
   // 208: astore 14
   // 20a: aload 15
   // 20c: astore 2
   // 20d: goto 2e7
   // 210: astore 2
   // 211: aconst_null
   // 212: astore 2
   // 213: goto 231
   // 216: astore 2
   // 217: aconst_null
   // 218: astore 2
   // 219: goto 272
   // 21c: astore 2
   // 21d: aconst_null
   // 21e: astore 2
   // 21f: goto 2a2
   // 222: astore 14
   // 224: aconst_null
   // 225: astore 1
   // 226: aload 15
   // 228: astore 2
   // 229: goto 2e7
   // 22c: astore 1
   // 22d: aconst_null
   // 22e: astore 2
   // 22f: aconst_null
   // 230: astore 1
   // 231: aload 2
   // 232: astore 14
   // 234: aload 1
   // 235: astore 15
   // 237: ldc_w "download"
   // 23a: ldc_w "Exception exception"
   // 23d: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 240: aload 2
   // 241: ifnull 255
   // 244: aload 2
   // 245: invokevirtual java/io/OutputStream.close ()V
   // 248: goto 255
   // 24b: astore 2
   // 24c: ldc_w "download"
   // 24f: ldc_w "IOException exception"
   // 252: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 255: aload 1
   // 256: ifnull 2cd
   // 259: aload 1
   // 25a: invokevirtual java/io/InputStream.close ()V
   // 25d: goto 2cd
   // 260: astore 1
   // 261: ldc_w "download"
   // 264: ldc_w "IOException exception"
   // 267: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 26a: goto 2cd
   // 26d: astore 1
   // 26e: aconst_null
   // 26f: astore 2
   // 270: aconst_null
   // 271: astore 1
   // 272: aload 2
   // 273: astore 14
   // 275: aload 1
   // 276: astore 15
   // 278: ldc_w "download"
   // 27b: ldc_w "IOException exception"
   // 27e: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 281: aload 2
   // 282: ifnull 296
   // 285: aload 2
   // 286: invokevirtual java/io/OutputStream.close ()V
   // 289: goto 296
   // 28c: astore 2
   // 28d: ldc_w "download"
   // 290: ldc_w "IOException exception"
   // 293: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 296: aload 1
   // 297: ifnull 2cd
   // 29a: goto 259
   // 29d: astore 1
   // 29e: aconst_null
   // 29f: astore 2
   // 2a0: aconst_null
   // 2a1: astore 1
   // 2a2: aload 2
   // 2a3: astore 14
   // 2a5: aload 1
   // 2a6: astore 15
   // 2a8: ldc_w "download"
   // 2ab: ldc_w "FileNotFoundException exception: cannot find the file"
   // 2ae: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 2b1: aload 2
   // 2b2: ifnull 2c6
   // 2b5: aload 2
   // 2b6: invokevirtual java/io/OutputStream.close ()V
   // 2b9: goto 2c6
   // 2bc: astore 2
   // 2bd: ldc_w "download"
   // 2c0: ldc_w "IOException exception"
   // 2c3: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 2c6: aload 1
   // 2c7: ifnull 2cd
   // 2ca: goto 259
   // 2cd: bipush 0
   // 2ce: istore 0
   // 2cf: aload 16
   // 2d1: astore 1
   // 2d2: iload 0
   // 2d3: ifeq 2d9
   // 2d6: aload 17
   // 2d8: astore 1
   // 2d9: aload 1
   // 2da: areturn
   // 2db: astore 16
   // 2dd: aload 15
   // 2df: astore 1
   // 2e0: aload 14
   // 2e2: astore 2
   // 2e3: aload 16
   // 2e5: astore 14
   // 2e7: aload 2
   // 2e8: ifnull 2fc
   // 2eb: aload 2
   // 2ec: invokevirtual java/io/OutputStream.close ()V
   // 2ef: goto 2fc
   // 2f2: astore 2
   // 2f3: ldc_w "download"
   // 2f6: ldc_w "IOException exception"
   // 2f9: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 2fc: aload 1
   // 2fd: ifnull 311
   // 300: aload 1
   // 301: invokevirtual java/io/InputStream.close ()V
   // 304: goto 311
   // 307: astore 1
   // 308: ldc_w "download"
   // 30b: ldc_w "IOException exception"
   // 30e: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 311: aload 14
   // 313: athrow
   // 314: astore 14
   // 316: goto 205
   // 319: astore 14
   // 31b: goto 200
   // 31e: astore 14
   // 320: goto 1fb
   // 323: astore 14
   // 325: goto 2a2
   // 328: astore 14
   // 32a: goto 272
   // 32d: astore 14
   // 32f: goto 231
}

public fun delete0KBFiles(root: String?) {
   var var3: Array<File> = new File(var0).listFiles();
   if (var3 != null) {
      for (File var4 : var3) {
         if (var4.length() == 0L) {
            var4.delete();
         }
      }
   }
}

public fun deleteOldZipBookFile(maxFiles: Int) {
   cleanOldZipFiles(new File(EnBookConstants.INSTANCE.getGLocalReadDataDownLoadPath()), var0);
}

@JvmSynthetic
fun `deleteOldZipBookFile$default`(var0: Int, var1: Int, var2: Any) {
   if ((var1 and 1) != 0) {
      var0 = 5;
   }

   deleteOldZipBookFile(var0);
}

public fun downloadNextBook(downloadPath: String, bookId: String, bookVersion: String) {
   Intrinsics.g(var0, "downloadPath");
   Intrinsics.g(var1, "bookId");
   Intrinsics.g(var2, "bookVersion");
   var var3: StringBuilder = new StringBuilder();
   var3.append(EnBookConstants.INSTANCE.getGLocalReadDataDownLoadPath());
   var3.append(var1);
   var3.append('-');
   var3.append(var2);
   var3.append(".zip");
   new DownLoadUtils().downloadOnlineFile(var0, var3.toString(), new Function2<Integer, java.lang.String, Unit>(var1) {
      final java.lang.String $bookId;

      {
         super(2);
         this.$bookId = var1;
      }

      public final void invoke(int var1, @NotNull java.lang.String var2) {
         Intrinsics.g(var2, "content");
         if (var1 != 0 && var1 != 1) {
            var var4: EnBookCrashUtils = EnBookCrashUtils.INSTANCE;
            var var3: StringBuilder = new StringBuilder();
            var3.append("nextdown fail book is error ");
            var3.append(this.$bookId);
            var3.append("--");
            var3.append(var2);
            var4.reportErr(var3.toString());
         }
      }
   });
}

public fun getBookRepeatJsonData(repeatJsonUrl: String, block: () -> Unit) {
   Intrinsics.g(var0, "repeatJsonUrl");
   Intrinsics.g(var1, "block");
   new DownLoadUtils().getJsonFromService(var0, new Function1<java.lang.String, Unit>(var1) {
      final Function0<Unit> $block;

      {
         super(1);
         this.$block = var1;
      }

      public final void invoke(@Nullable java.lang.String var1) {
         if (!TextUtils.isEmpty(var1)) {
            BookReapetUtilKt.setBookRepeatData(java.lang.String.valueOf(var1));
            this.$block.invoke();
         } else {
            L.e("error: 复述模式下载失败  ");
            this.$block.invoke();
         }
      }
   });
}

public fun getFileData(filePtah: String): String {
   Intrinsics.g(var0, "filePtah");
   var var3: File = new File(var0);
   var var1: Boolean = var3.exists();
   var0 = "";
   if (var1) {
      if (var3.length() == 0L) {
         var0 = "";
      } else {
         var var5: java.lang.String = FileUtilKt.getFileContentByPath(java.lang.String.valueOf(var3));
         var0 = "";
         if (!TextUtils.isEmpty(var5)) {
            var0 = var5;
         }
      }
   }

   return var0;
}

public fun getKnowledgeData(knowledgeUrl: String, block: () -> Unit) {
   Intrinsics.g(var0, "knowledgeUrl");
   Intrinsics.g(var1, "block");
   new DownLoadUtils().getJsonFromService(var0, new Function1<java.lang.String, Unit>(var1) {
      final Function0<Unit> $block;

      {
         super(1);
         this.$block = var1;
      }

      public final void invoke(@Nullable java.lang.String var1) {
         if (!TextUtils.isEmpty(var1)) {
            KnowledgeDataUtils.setHavaKnowledge(true);
            KnowledgeDataUtils.setDataBean(var1);
            this.$block.invoke();
         } else {
            L.e("error: 知识详解下载失败  ");
            FileUtilKt.deleteFileByPath(EnBookConstants.INSTANCE.getGLocalDataDirKnowledgePath());
            this.$block.invoke();
         }
      }
   });
}

public fun getMP3FilesDuration(folderPath: String): Long {
   label38: {
      Intrinsics.g(var0, "folderPath");
      var var16: File = new File(var0);
      var var8: Boolean = var16.exists();
      var var4: Long = 0L;
      var var6: Long = 0L;
      if (var8) {
         var6 = 0L;
         if (var16.isDirectory()) {
            var var9: Array<File> = var16.listFiles(com.tpln.enbook.base.utils.a.a);
            var6 = 0L;
            if (var9 != null) {
               var var1: Int = 0;
               var var2: Int = var9.length;

               while (true) {
                  var6 = var4;
                  if (var1 >= var2) {
                     break;
                  }

                  var var10: File = var9[var1];
                  var var17: MediaPlayer = new MediaPlayer();

                  label30: {
                     try {
                        try {
                           ;
                        } catch (Exception var11) {
                           var10.printStackTrace();
                           break label30;
                        }
                     } catch (java.lang.Throwable var12) {
                        var17.release();
                     }

                     var var3: Byte;
                     var4 += (long)var3;
                  }

                  var17.release();
                  var1++;
               }
            }
         }
      }

      var var18: StringBuilder = new StringBuilder();
      var18.append("getMP3FilesDuration = ");
      var4 = var6 / (long)1000;
      var18.append(var6 / (long)1000);
      L.e(var18.toString());
      return var4;
   }
}

fun `getMP3FilesDuration$lambda-1`(var0: File): Boolean {
   if (var0.isFile()) {
      Intrinsics.f(var0, "file");
      if (StringsKt.u(FilesKt.i(var0), "mp3", true)) {
         return true;
      }
   }

   return false;
}

public fun getSystemTime(): Long {
   var var3: Date = new Date(System.currentTimeMillis());
   var var2: SimpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
   var2.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));

   var var0: Long;
   try {
      var0 = var2.parse(DateFormat.format("yyyy-MM-dd HH:mm:ss", var3).toString()).getTime();
   } catch (ParseException var4) {
      var4.printStackTrace();
      var0 = System.currentTimeMillis();
   }

   return var0;
}

public fun isBookExists(bookDownLoadPath: String, bookId: String, bookVersion: String): String? {
   Intrinsics.g(var0, "bookDownLoadPath");
   Intrinsics.g(var1, "bookId");
   Intrinsics.g(var2, "bookVersion");
   delete0KBFiles(var0);

   var var3: Int;
   for (var3 = 0; var3 < 3; var3++) {
      var var5: StringBuilder = new StringBuilder();
      var5.append(var0);
      var5.append(File.separator);
      var5.append(var1);
      var5.append('-');
      var5.append(var2);
      var5.append('-');
      var5.append(var3);
      if (new File(var5.toString()).exists()) {
         break;
      }
   }

   var var9: StringBuilder = new StringBuilder();
   var9.append(var0);
   var var7: java.lang.String = File.separator;
   var9.append(File.separator);
   var9.append(var1);
   var9.append('-');
   var9.append(var2);
   var9.append('-');
   var9.append(var3);
   var9.append(var7);
   var var8: java.lang.String = var9.toString();
   if (!new File(var8).exists()) {
      return null;
   } else {
      var9 = new StringBuilder();
      var9.append(var8);
      var9.append(var7);
      var9.append("book.txt");
      var var13: File = new File(var9.toString());
      var var11: java.lang.String = null;
      if (var13.exists()) {
         if (var13.length() == 0L) {
            var11 = null;
         } else {
            var9 = new StringBuilder();
            var9.append(var0);
            var9.append(var1);
            var9.append('-');
            var9.append(var2);
            var9.append('-');
            var9.append(var3);
            var9.append(var7);
            var11 = var9.toString();
         }
      }

      return var11;
   }
}

public fun isBookZipExists(bookDownLoadPath: String, bookId: String, bookVersion: String): String? {
   Intrinsics.g(var0, "bookDownLoadPath");
   Intrinsics.g(var1, "bookId");
   Intrinsics.g(var2, "bookVersion");
   delete0KBFiles(var0);

   for (int var3 = 0; var3 < 3; var3++) {
      var var4: StringBuilder = new StringBuilder();
      var4.append(var0);
      var4.append(var1);
      var4.append('-');
      var4.append(var2);
      var4.append(".zip");
      if (new File(var4.toString()).exists()) {
         break;
      }
   }

   var var6: StringBuilder = new StringBuilder();
   var6.append(var0);
   var6.append(var1);
   var6.append('-');
   var6.append(var2);
   var6.append(".zip");
   if (!new File(var6.toString()).exists()) {
      var0 = null;
   } else {
      var6 = new StringBuilder();
      var6.append(var0);
      var6.append(var1);
      var6.append('-');
      var6.append(var2);
      var6.append(".zip");
      var0 = var6.toString();
   }

   return var0;
}

public fun isExist(path: String): Boolean {
   Intrinsics.g(var0, "path");
   return new File(var0).exists();
}

public fun unZipBook(key: String, bookId: String, bookVersion: String): String? {
   Intrinsics.g(var0, "key");
   Intrinsics.g(var1, "bookId");
   Intrinsics.g(var2, "bookVersion");
   var var5: StringBuilder = new StringBuilder();
   var5.append("unZipBook - key: ");
   var5.append(var0);
   var5.append(", bookId: ");
   var5.append(var1);
   var5.append(", bookVersion: ");
   var5.append(var2);
   L.el("书籍", var5.toString());
   if (TextUtils.isEmpty(var0)) {
      return "";
   } else {
      var var4: Boolean = TextUtils.isEmpty(decryptZIP(new JNITest().decrypt(var0, var0.length()), var1, var2));
      var0 = null;
      if (var4) {
         return null;
      } else {
         var var3: Int;
         for (var3 = 0; var3 < 3; var3++) {
            try {
               var var15: StringBuilder = new StringBuilder();
               var15.append("upZipFile已解密 - folderPth: ");
               var var12: EnBookConstants = EnBookConstants.INSTANCE;
               var15.append(EnBookConstants.INSTANCE.getGLocalReadDataPath());
               var15.append(var1);
               var15.append('-');
               var15.append(var2);
               var15.append('-');
               var15.append(var3);
               var15.append('/');
               L.el("书籍", var15.toString());
               var var16: Companion = FileUtils.Companion;
               var var18: StringBuilder = new StringBuilder();
               var18.append(var12.getGLocalReadDataPath());
               var18.append(var1);
               var18.append('-');
               var18.append(var2);
               var18.append(".zip");
               var var19: java.lang.String = var18.toString();
               var var8: StringBuilder = new StringBuilder();
               var8.append(var12.getGLocalReadDataPath());
               var8.append(var1);
               var8.append('-');
               var8.append(var2);
               var8.append('-');
               var8.append(var3);
               var8.append('/');
               var16.upZipFile(var19, var8.toString());
               break;
            } catch (Exception var9) {
               var var6: StringBuilder = new StringBuilder();
               var6.append(EnBookConstants.INSTANCE.getGLocalReadDataPath());
               var6.append(var1);
               var6.append('-');
               var6.append(var2);
               var6.append('-');
               var6.append(var3);
               var6.append('/');
               FileExtsKt.deleteFiles(var6.toString());
               var9.printStackTrace();
               if (var3 == 2) {
                  var var14: EnBookCrashUtils = EnBookCrashUtils.INSTANCE;
                  var var7: StringBuilder = new StringBuilder();
                  var7.append("book unzip fail:");
                  var7.append(var1);
                  var7.append(", ");
                  var7.append(var9.getMessage());
                  var14.reportErr(var7.toString());
               }
            }
         }

         var var17: StringBuilder = new StringBuilder();
         var var13: EnBookConstants = EnBookConstants.INSTANCE;
         var17.append(EnBookConstants.INSTANCE.getGLocalReadDataPath());
         var17.append(var1);
         var17.append('-');
         var17.append(var2);
         var17.append(".zip");
         FileExtsKt.deleteFiles(var17.toString());
         if (var3 != 3) {
            var var11: StringBuilder = new StringBuilder();
            var11.append(var13.getGLocalReadDataPath());
            var11.append(var1);
            var11.append('-');
            var11.append(var2);
            var11.append('-');
            var11.append(var3);
            var11.append('/');
            var0 = var11.toString();
         }

         return var0;
      }
   }
}

