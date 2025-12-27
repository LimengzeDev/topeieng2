package com.tpln.core.utils.download

import com.tpln.core.base.constants.ConstantsKt
import com.tpln.core.utils.FileUtilKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable

class DownloadUnZipUtil {
   @JvmStatic
   public java.lang.String CODE_DOWNLOAD_ERROR = "1002";
   @JvmStatic
   public java.lang.String CODE_DOWNLOAD_EXCEPTION = "1004";
   @JvmStatic
   public java.lang.String CODE_DOWNLOAD_PAUSE = "1005";
   @JvmStatic
   public java.lang.String CODE_DOWNLOAD_UNZIP_ERROR = "1003";
   @JvmStatic
   public java.lang.String CODE_PARSE_JSON_ERROR = "1001";
   @JvmStatic
   public DownloadUnZipUtil.Companion Companion = new DownloadUnZipUtil.Companion(null);
   @JvmStatic
   private java.lang.String DOWNLOAD_BASE_PATH;
   @JvmStatic
   public java.lang.String DOWNLOAD_JSON_NAME_DEF = "paper.json";
   @JvmStatic
   private Lazy<DownLoadUtils> downLoadUtils$delegate = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, <unrepresentable>.INSTANCE);

   public final var tryTimes: Int
      internal set

   @JvmStatic
   fun {
      var var0: StringBuilder = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append("downloadzip/");
      DOWNLOAD_BASE_PATH = var0.toString();
   }


   public fun clearDownloadCache() {
      FileUtilKt.deleteFileByPath(DOWNLOAD_BASE_PATH);
   }

   public fun downloadUnZipToString(
      zipUrl: String,
      zipPsw: String,
      unzipPath: String,
      jsonName: String,
      onProgress: (Int) -> Unit,
      success: (String) -> Unit,
      error: (String) -> Unit
   ) {
      label23: {
         synchronized (this){} // $VF: monitorenter 

         try {
            Intrinsics.g(var1, "zipUrl");
            Intrinsics.g(var2, "zipPsw");
            Intrinsics.g(var3, "unzipPath");
            Intrinsics.g(var4, "jsonName");
            Intrinsics.g(var5, "onProgress");
            Intrinsics.g(var6, "success");
            Intrinsics.g(var7, "error");

            try {
               var var8: java.lang.String = FileUtilKt.getFileName(var1);
               var var9: StringBuilder = new StringBuilder();
               var9.append(DOWNLOAD_BASE_PATH);
               var9.append(var8);
               var var17: java.lang.String = var9.toString();
               FileUtilKt.deleteFileByPath(var3);
               var var10: DownLoadUtils = Companion.getDownLoadUtils();
               var10.setOnDownLoadListener(new OnDownLoadListener(var3, var17, var2, var7, var4, var6, var5) {
                  final java.lang.String $downloadZipPath;
                  final Function1<java.lang.String, Unit> $error;
                  final java.lang.String $jsonName;
                  final Function1<Integer, Unit> $onProgress;
                  final Function1<java.lang.String, Unit> $success;
                  final java.lang.String $unzipPath;
                  final java.lang.String $zipPsw;

                  @Override
                  public void completed() {
                  }

                  @Override
                  public void error(@Nullable java.lang.Throwable var1) {
                  }

                  @Override
                  public void onPause() {
                  }

                  @Override
                  public void progress(int var1) {
                  }
               });
               DownLoadUtils.downLoadFile$default(var10, var1, var17, false, 4, null);
            } catch (Exception var11) {
               FileUtilKt.deleteFileByPath(var3);
               var var15: StringBuilder = new StringBuilder();
               var15.append("1004  ");
               var15.append((Object)var1);
               var7.invoke(var15.toString());
            }
         } catch (java.lang.Throwable var12) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun downloadUnZipToStringProgress(
      zipUrl: String?,
      zipPsw: String?,
      unzipPath: String?,
      jsonName: String,
      onProgress: (Int) -> Unit,
      success: (String) -> Unit,
      error: (String) -> Unit
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 0
      // 001: monitorenter
      // 002: aload 4
      // 004: ldc "jsonName"
      // 006: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
      // 009: aload 5
      // 00b: ldc "onProgress"
      // 00d: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
      // 010: aload 6
      // 012: ldc "success"
      // 014: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
      // 017: aload 7
      // 019: ldc "error"
      // 01b: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
      // 01e: bipush 0
      // 01f: istore 9
      // 021: aload 1
      // 022: ifnull 037
      // 025: aload 1
      // 026: invokeinterface java/lang/CharSequence.length ()I 1
      // 02b: ifne 031
      // 02e: goto 037
      // 031: bipush 0
      // 032: istore 8
      // 034: goto 03a
      // 037: bipush 1
      // 038: istore 8
      // 03a: iload 8
      // 03c: ifne 175
      // 03f: aload 2
      // 040: ifnull 055
      // 043: aload 2
      // 044: invokeinterface java/lang/CharSequence.length ()I 1
      // 049: ifne 04f
      // 04c: goto 055
      // 04f: bipush 0
      // 050: istore 8
      // 052: goto 058
      // 055: bipush 1
      // 056: istore 8
      // 058: iload 8
      // 05a: ifne 175
      // 05d: aload 3
      // 05e: ifnull 072
      // 061: aload 3
      // 062: invokeinterface java/lang/CharSequence.length ()I 1
      // 067: istore 10
      // 069: iload 9
      // 06b: istore 8
      // 06d: iload 10
      // 06f: ifne 075
      // 072: bipush 1
      // 073: istore 8
      // 075: iload 8
      // 077: ifeq 07d
      // 07a: goto 175
      // 07d: getstatic com/tpln/core/utils/logrecord/LogRecordUtil.INSTANCE Lcom/tpln/core/utils/logrecord/LogRecordUtil;
      // 080: astore 11
      // 082: new java/lang/StringBuilder
      // 085: astore 12
      // 087: aload 12
      // 089: invokespecial java/lang/StringBuilder.<init> ()V
      // 08c: aload 12
      // 08e: ldc "下载zipUrl："
      // 090: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 093: pop
      // 094: aload 12
      // 096: aload 1
      // 097: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 09a: pop
      // 09b: aload 12
      // 09d: ldc " zipPsw:"
      // 09f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a2: pop
      // 0a3: aload 12
      // 0a5: aload 2
      // 0a6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a9: pop
      // 0aa: aload 12
      // 0ac: ldc " unzipPath:"
      // 0ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b1: pop
      // 0b2: aload 12
      // 0b4: aload 3
      // 0b5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b8: pop
      // 0b9: aload 11
      // 0bb: ldc "突破"
      // 0bd: aload 12
      // 0bf: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c2: invokevirtual com/tpln/core/utils/logrecord/LogRecordUtil.log (Ljava/lang/String;Ljava/lang/String;)V
      // 0c5: aload 1
      // 0c6: invokestatic com/tpln/core/utils/FileUtilKt.getFileName (Ljava/lang/String;)Ljava/lang/String;
      // 0c9: astore 12
      // 0cb: new java/lang/StringBuilder
      // 0ce: astore 11
      // 0d0: aload 11
      // 0d2: invokespecial java/lang/StringBuilder.<init> ()V
      // 0d5: aload 11
      // 0d7: getstatic com/tpln/core/utils/download/DownloadUnZipUtil.DOWNLOAD_BASE_PATH Ljava/lang/String;
      // 0da: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0dd: pop
      // 0de: aload 11
      // 0e0: aload 12
      // 0e2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e5: pop
      // 0e6: aload 11
      // 0e8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0eb: astore 11
      // 0ed: new java/lang/StringBuilder
      // 0f0: astore 12
      // 0f2: aload 12
      // 0f4: invokespecial java/lang/StringBuilder.<init> ()V
      // 0f7: aload 12
      // 0f9: aload 3
      // 0fa: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fd: pop
      // 0fe: aload 12
      // 100: ldc "tempZip/"
      // 102: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 105: pop
      // 106: aload 12
      // 108: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 10b: astore 14
      // 10d: aload 14
      // 10f: invokestatic com/tpln/core/utils/FileUtilKt.deleteFileByPath (Ljava/lang/String;)V
      // 112: aload 3
      // 113: invokestatic com/tpln/core/utils/FileUtilKt.deleteFileByPath (Ljava/lang/String;)V
      // 116: aload 11
      // 118: invokestatic com/tpln/core/utils/FileUtilKt.deleteFileByPath (Ljava/lang/String;)V
      // 11b: new com/tpln/core/utils/download/DownLoadUtils
      // 11e: astore 12
      // 120: aload 12
      // 122: invokespecial com/tpln/core/utils/download/DownLoadUtils.<init> ()V
      // 125: new com/tpln/core/utils/download/DownloadUnZipUtil$downloadUnZipToStringProgress$2$1
      // 128: astore 13
      // 12a: aload 13
      // 12c: aload 5
      // 12e: aload 11
      // 130: aload 2
      // 131: aload 14
      // 133: aload 3
      // 134: aload 0
      // 135: aload 1
      // 136: aload 4
      // 138: aload 6
      // 13a: aload 7
      // 13c: invokespecial com/tpln/core/utils/download/DownloadUnZipUtil$downloadUnZipToStringProgress$2$1.<init> (Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tpln/core/utils/download/DownloadUnZipUtil;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
      // 13f: aload 12
      // 141: aload 1
      // 142: aload 11
      // 144: aload 13
      // 146: invokevirtual com/tpln/core/utils/download/DownLoadUtils.downloadOnlineFile (Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V
      // 149: goto 172
      // 14c: astore 1
      // 14d: aload 3
      // 14e: invokestatic com/tpln/core/utils/FileUtilKt.deleteFileByPath (Ljava/lang/String;)V
      // 151: new java/lang/StringBuilder
      // 154: astore 2
      // 155: aload 2
      // 156: invokespecial java/lang/StringBuilder.<init> ()V
      // 159: aload 2
      // 15a: ldc "1004  "
      // 15c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 15f: pop
      // 160: aload 2
      // 161: aload 1
      // 162: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 165: pop
      // 166: aload 7
      // 168: aload 2
      // 169: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 16c: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 171: pop
      // 172: aload 0
      // 173: monitorexit
      // 174: return
      // 175: aload 0
      // 176: monitorexit
      // 177: return
      // 178: astore 1
      // 179: aload 0
      // 17a: monitorexit
      // 17b: aload 1
      // 17c: athrow
   }

   public fun pauseAll() {
      Companion.getDownLoadUtils().pauseAll();
   }

   companion object Companion private constructor() {
      public const val CODE_DOWNLOAD_ERROR: String
      public const val CODE_DOWNLOAD_EXCEPTION: String
      public const val CODE_DOWNLOAD_PAUSE: String
      public const val CODE_DOWNLOAD_UNZIP_ERROR: String
      public const val CODE_PARSE_JSON_ERROR: String
      public final val DOWNLOAD_BASE_PATH: String
      public const val DOWNLOAD_JSON_NAME_DEF: String
      public final val downLoadUtils: DownLoadUtils
         public final get() {
            return null;
         }


   }
}
