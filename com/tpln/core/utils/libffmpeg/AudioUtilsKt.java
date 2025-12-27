package com.tpln.core.utils.libffmpeg

import android.annotation.SuppressLint
import android.annotation.TargetApi
import android.media.AudioRecord
import android.media.MediaExtractor
import android.media.MediaFormat
import android.media.MediaMuxer
import android.media.MediaCodec.BufferInfo
import android.os.Process
import android.os.Build.VERSION
import android.text.TextUtils
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import com.ccl.ffmpeg.FFmpegCmd
import com.ccl.ffmpeg.FFmpegCmd.Companion
import com.coremedia.iso.boxes.Container
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.googlecode.mp4parser.FileDataSourceImpl
import com.googlecode.mp4parser.authoring.Movie
import com.googlecode.mp4parser.authoring.Track
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder
import com.googlecode.mp4parser.authoring.container.mp4.MovieCreator
import com.googlecode.mp4parser.authoring.tracks.AACTrackImpl
import com.tpln.core.R
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.utils.FileUtilKt
import com.tpln.core.utils.L
import com.tpln.core.utils.gson.JsonUtil
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.nio.ByteBuffer
import java.nio.channels.FileChannel
import java.util.ArrayList
import java.util.HashSet
import java.util.LinkedHashMap
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

private final var pcmFinishStatuses: MutableMap<String, PCMFinishStatus> = new LinkedHashMap()
private final val srtData: MutableList<String> = new ArrayList()

private fun aR2To1(basePath: String, outPcmPath: String): String? {
   if (!FileUtilKt.isFileExists(var0)) {
      return null;
   } else {
      var var2: Companion = FFmpegCmd.Companion;
      FFmpegCmd.Companion.getInstance().execute(var2.AR2To1(var0, var1));
      return var1;
   }
}

@JvmSynthetic
fun `access$getPcmFinishStatuses$p`(): java.util.Map {
   return pcmFinishStatuses;
}

@JvmSynthetic
fun `access$getSrtData$p`(): java.util.List {
   return srtData;
}

@JvmSynthetic
fun `access$getSrtList`(var0: java.lang.String): ArrayList {
   return getSrtList(var0);
}

@JvmSynthetic
fun `access$mixCompletion`(var0: java.lang.String) {
   mixCompletion(var0);
}

@JvmSynthetic
fun `access$mixComplex`(var0: Int, var1: java.lang.String) {
   mixComplex(var0, var1);
}

@JvmSynthetic
fun `access$mixSegCompletion`(var0: java.lang.String) {
   mixSegCompletion(var0);
}

@JvmSynthetic
fun `access$mixSegComplex`(var0: Int, var1: java.lang.String) {
   mixSegComplex(var0, var1);
}

@JvmSynthetic
fun `access$mixSimple`(var0: Int, var1: java.lang.String) {
   mixSimple(var0, var1);
}

@JvmSynthetic
fun `access$muxAacMp4`(var0: java.lang.String, var1: java.lang.String, var2: java.lang.String): Boolean {
   return muxAacMp4(var0, var1, var2);
}

@JvmSynthetic
fun `access$preparePcmFiles`(var0: java.lang.String, var1: OnTaskStatusListener, var2: Continuation): Any {
   return preparePcmFiles(var0, var1, var2);
}

@JvmSynthetic
fun `access$saveMixFailIndex`(var0: Int, var1: java.lang.String, var2: java.lang.Boolean) {
   saveMixFailIndex(var0, var1, var2);
}

public fun audioFormatFix(audioFormat: MediaFormat): MediaFormat {
   Intrinsics.g(var0, "audioFormat");
   var var1: MediaFormat = new MediaFormat();
   if (!var0.containsKey("track-id")) {
      var1.setInteger("track-id", 1);
   }

   if (!var0.containsKey("profile")) {
      var1.setInteger("profile", 1);
   }

   var1.setInteger("channel-count", var0.getInteger("channel-count"));
   var1.setByteBuffer("csd-0", var0.getByteBuffer("csd-0"));
   var1.setLong("durationUs", var0.getLong("durationUs"));
   var1.setInteger("sample-rate", var0.getInteger("sample-rate"));
   var1.setString("mime", var0.getString("mime"));
   return var1;
}

public fun audioMP32PCM(mp3Path: String, pcmPath: String) {
   Intrinsics.g(var0, "mp3Path");
   Intrinsics.g(var1, "pcmPath");
   if (FileUtilKt.isFileExists(var0)) {
      var var10000: UnsatisfiedLinkError;
      label33: {
         var var2: Companion;
         try {
            var2 = FFmpegCmd.Companion;
            var0 = FFmpegCmd.Companion.audioMP32PCM(var0, var1);
         } catch (UnsatisfiedLinkError var4) {
            var10000 = var4;
            break label33;
         }

         if (var0 == null) {
            return;
         }

         try {
            var2.getInstance().execute(var0);
            return;
         } catch (UnsatisfiedLinkError var3) {
            var10000 = var3;
         }
      }

      L.el("AudioMP32PCM", var10000.getMessage());
   }
}

@RequiresPermission("android.permission.RECORD_AUDIO")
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

private fun concatPCM(startPCM: String, mixPCM: String, endPCM: String, outPutPCM: String) {
   if (FileUtilKt.isFileExists(var0)) {
      if (FileUtilKt.isFileExists(var1)) {
         var var4: Array<java.lang.String>;
         if (!FileUtilKt.isFileExists(var2)) {
            var4 = new java.lang.String[]{var0, var1};
         } else {
            var4 = new java.lang.String[]{var0, var1, var2};
         }

         mergeFiles(var4, var3);
      }
   }
}

private fun cutPCM(basePath: String, cutInfo: String, outPath: String) {
   if (FileUtilKt.isFileExists(var0)) {
      var var3: Array<Any> = StringsKt.D0(var1, new java.lang.String[]{"-"}, false, 0, 6, null).toArray(new java.lang.String[0]);
      Intrinsics.e(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      var var8: java.lang.String = (var3 as java.lang.String[])[0];
      var var6: Array<Any> = StringsKt.D0(var1, new java.lang.String[]{"-"}, false, 0, 6, null).toArray(new java.lang.String[0]);
      Intrinsics.e(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      var var4: java.lang.String = (var6 as java.lang.String[])[1];
      var var7: Companion = FFmpegCmd.Companion;
      var var5: Array<java.lang.String> = FFmpegCmd.Companion.cutPCM(var0, var2, java.lang.Float.parseFloat(var8), java.lang.Float.parseFloat(var4));
      if (var5 == null) {
         return;
      }

      var7.getInstance().execute(var5);
   } else {
      L.dl("cutPCM", "basePath 地址错误");
   }
}

private fun cutPCMBG(basePath: String, cutInfo: String, outPath1: String, outpath2: String) {
   if (FileUtilKt.isFileExists(var0)) {
      var var4: Array<Any> = StringsKt.D0(var1, new java.lang.String[]{"-"}, false, 0, 6, null).toArray(new java.lang.String[0]);
      Intrinsics.e(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      var var10: java.lang.String = (var4 as java.lang.String[])[0];
      var var7: Array<Any> = StringsKt.D0(var1, new java.lang.String[]{"-"}, false, 0, 6, null).toArray(new java.lang.String[0]);
      Intrinsics.e(var7, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      var var5: java.lang.String = (var7 as java.lang.String[])[1];
      var var8: Companion = FFmpegCmd.Companion;
      FFmpegCmd.Companion.getInstance().execute(FFmpegCmd.Companion.cutPCM(var0, var2, 0.0F, java.lang.Float.parseFloat(var10)));
      var8.getInstance().execute(var8.cutPCM1(var0, var3, java.lang.Float.parseFloat(var5)));
   }
}

private fun extractVideo(basePath: String, outVideoPath: String) {
   if (FileUtilKt.isFileExists(var0)) {
      FFmpegCmd.Companion.getInstance().execute(FFmpegCmd.Companion.extractVideo(var0, var1));
   } else {
      L.dl("extractVideo", "basePath 地址错误");
   }
}

private fun getClosetSyncSample(track: Track, timeInSeconds: Double): Long {
   var var15: LongArray = var0.getSyncSamples();
   var var16: LongArray = var0.getSampleDurations();
   var var11: Long = (long)(var1 * (double)var0.getTrackMetaData().getTimescale());
   var var4: Int = var16.length;
   var var7: Long = 0L;
   var var5: Long = 0L;
   var var3: Int = 0;

   while (var3 < var4) {
      var var13: Long = var16[var3];
      Intrinsics.f(var15, "times");
      var var9: Long = 1L + var7;
      if (ArraysKt.A(var15, 1L + var7) && var5 > var11) {
         return var7;
      }

      var5 += var13;
      var3++;
      var7 = var9;
   }

   return var7;
}

private fun getMixFailIndex(path: String): HashSet<Int> {
   var var1: StringBuilder = new StringBuilder();
   var1.append(var0);
   var1.append("mix_fail.json");
   var var5: File = new File(var1.toString());
   var var4: HashSet;
   if (var5.exists()) {
      var var3: Any = null;
      var var6: java.lang.String = FilesKt.b(var5, null, 1, null);
      var var2: Gson = JsonUtil.INSTANCE.getMMapGson();
      if (var2 != null) {
         var3 = var2.fromJson(var6, (new TypeToken<HashSet<Integer>>() {
         }).getType());
      }

      var4 = var3 as HashSet;
   } else {
      var4 = new HashSet();
   }

   var var7: HashSet = var4;
   if (var4 == null) {
      var7 = new HashSet();
   }

   return var7;
}

private fun getSampleTime(mediaExtractor: MediaExtractor, buffer: ByteBuffer): Long {
   var0.readSampleData(var1, 0);
   if (var0.getSampleFlags() == 1) {
      var0.advance();
   }

   var0.readSampleData(var1, 0);
   var var2: Long = var0.getSampleTime();
   var0.advance();
   var0.readSampleData(var1, 0);
   return Math.abs(var0.getSampleTime() - var2);
}

private fun getSrtList(path: String): ArrayList<String>? {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: new java/lang/StringBuilder
   // 003: dup
   // 004: invokespecial java/lang/StringBuilder.<init> ()V
   // 007: astore 6
   // 009: aload 6
   // 00b: aload 0
   // 00c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 00f: pop
   // 010: aload 6
   // 012: ldc_w "video.json"
   // 015: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 018: pop
   // 019: aload 6
   // 01b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 01e: invokestatic com/tpln/core/utils/FileUtilKt.isFileExists (Ljava/lang/String;)Z
   // 021: istore 5
   // 023: aconst_null
   // 024: astore 8
   // 026: aconst_null
   // 027: astore 6
   // 029: iload 5
   // 02b: ifne 030
   // 02e: aconst_null
   // 02f: areturn
   // 030: new java/util/ArrayList
   // 033: dup
   // 034: invokespecial java/util/ArrayList.<init> ()V
   // 037: astore 9
   // 039: new java/io/FileInputStream
   // 03c: astore 7
   // 03e: new java/lang/StringBuilder
   // 041: astore 10
   // 043: aload 10
   // 045: invokespecial java/lang/StringBuilder.<init> ()V
   // 048: aload 10
   // 04a: aload 0
   // 04b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 04e: pop
   // 04f: aload 10
   // 051: ldc_w "video.json"
   // 054: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 057: pop
   // 058: aload 7
   // 05a: aload 10
   // 05c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 05f: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
   // 062: new java/io/ByteArrayOutputStream
   // 065: astore 0
   // 066: aload 0
   // 067: invokespecial java/io/ByteArrayOutputStream.<init> ()V
   // 06a: sipush 4096
   // 06d: newarray 8
   // 06f: astore 6
   // 071: aload 7
   // 073: aload 6
   // 075: invokevirtual java/io/FileInputStream.read ([B)I
   // 078: istore 4
   // 07a: bipush 0
   // 07b: istore 3
   // 07c: iload 4
   // 07e: bipush -1
   // 07f: if_icmpeq 08e
   // 082: aload 0
   // 083: aload 6
   // 085: bipush 0
   // 086: iload 4
   // 088: invokevirtual java/io/ByteArrayOutputStream.write ([BII)V
   // 08b: goto 071
   // 08e: aload 0
   // 08f: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
   // 092: astore 8
   // 094: aload 8
   // 096: ldc_w "bos.toByteArray()"
   // 099: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 09c: new java/lang/String
   // 09f: astore 6
   // 0a1: aload 6
   // 0a3: aload 8
   // 0a5: getstatic kotlin/text/Charsets.b Ljava/nio/charset/Charset;
   // 0a8: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
   // 0ab: new com/google/gson/Gson
   // 0ae: astore 8
   // 0b0: aload 8
   // 0b2: invokespecial com/google/gson/Gson.<init> ()V
   // 0b5: aload 8
   // 0b7: aload 6
   // 0b9: ldc_w com/tpln/core/utils/libffmpeg/ZipMode
   // 0bc: invokevirtual com/google/gson/Gson.fromJson (Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
   // 0bf: astore 6
   // 0c1: aload 6
   // 0c3: ldc_w "gson.fromJson(json, ZipMode::class.java)"
   // 0c6: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 0c9: aload 6
   // 0cb: checkcast com/tpln/core/utils/libffmpeg/ZipMode
   // 0ce: astore 6
   // 0d0: aload 6
   // 0d2: invokevirtual com/tpln/core/utils/libffmpeg/ZipMode.getSentenceList ()Ljava/util/List;
   // 0d5: astore 8
   // 0d7: aload 8
   // 0d9: ifnull 0e6
   // 0dc: aload 8
   // 0de: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0e3: ifeq 0e8
   // 0e6: bipush 1
   // 0e7: istore 3
   // 0e8: iload 3
   // 0e9: ifne 16f
   // 0ec: aload 6
   // 0ee: invokevirtual com/tpln/core/utils/libffmpeg/ZipMode.getSentenceList ()Ljava/util/List;
   // 0f1: astore 6
   // 0f3: aload 6
   // 0f5: ldc_w "zipMode.sentenceList"
   // 0f8: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 0fb: aload 6
   // 0fd: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 102: astore 6
   // 104: aload 6
   // 106: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 10b: ifeq 16f
   // 10e: aload 6
   // 110: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 115: checkcast com/tpln/core/utils/libffmpeg/ZipMode$DialogListBean
   // 118: astore 8
   // 11a: aload 8
   // 11c: invokevirtual com/tpln/core/utils/libffmpeg/ZipMode$DialogListBean.getPlay_begin ()I
   // 11f: bipush 50
   // 121: if_icmpge 12b
   // 124: aload 8
   // 126: bipush 50
   // 128: invokevirtual com/tpln/core/utils/libffmpeg/ZipMode$DialogListBean.setPlay_begin (I)V
   // 12b: aload 8
   // 12d: invokevirtual com/tpln/core/utils/libffmpeg/ZipMode$DialogListBean.getPlay_begin ()I
   // 130: i2f
   // 131: ldc_w 1000.0
   // 134: fdiv
   // 135: fstore 2
   // 136: aload 8
   // 138: invokevirtual com/tpln/core/utils/libffmpeg/ZipMode$DialogListBean.getPlay_end ()I
   // 13b: i2f
   // 13c: ldc_w 1000.0
   // 13f: fdiv
   // 140: fstore 1
   // 141: new java/lang/StringBuilder
   // 144: astore 8
   // 146: aload 8
   // 148: invokespecial java/lang/StringBuilder.<init> ()V
   // 14b: aload 8
   // 14d: fload 2
   // 14e: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
   // 151: pop
   // 152: aload 8
   // 154: bipush 45
   // 156: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
   // 159: pop
   // 15a: aload 8
   // 15c: fload 1
   // 15d: invokevirtual java/lang/StringBuilder.append (F)Ljava/lang/StringBuilder;
   // 160: pop
   // 161: aload 9
   // 163: aload 8
   // 165: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 168: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 16b: pop
   // 16c: goto 104
   // 16f: aload 7
   // 171: invokevirtual java/io/InputStream.close ()V
   // 174: aload 0
   // 175: invokevirtual java/io/ByteArrayOutputStream.close ()V
   // 178: goto 180
   // 17b: astore 0
   // 17c: aload 0
   // 17d: invokevirtual java/lang/Exception.printStackTrace ()V
   // 180: aload 9
   // 182: areturn
   // 183: astore 6
   // 185: goto 196
   // 188: astore 0
   // 189: aconst_null
   // 18a: astore 0
   // 18b: aload 7
   // 18d: astore 6
   // 18f: goto 1db
   // 192: astore 6
   // 194: aconst_null
   // 195: astore 0
   // 196: aload 7
   // 198: astore 8
   // 19a: aload 6
   // 19c: astore 7
   // 19e: aload 8
   // 1a0: astore 6
   // 1a2: goto 1b3
   // 1a5: astore 0
   // 1a6: aconst_null
   // 1a7: astore 0
   // 1a8: aload 8
   // 1aa: astore 6
   // 1ac: goto 1db
   // 1af: astore 7
   // 1b1: aconst_null
   // 1b2: astore 0
   // 1b3: aload 7
   // 1b5: invokevirtual java/lang/Exception.printStackTrace ()V
   // 1b8: aload 6
   // 1ba: ifnull 1c9
   // 1bd: aload 6
   // 1bf: invokevirtual java/io/InputStream.close ()V
   // 1c2: goto 1c9
   // 1c5: astore 0
   // 1c6: goto 1d4
   // 1c9: aload 0
   // 1ca: ifnull 1d8
   // 1cd: aload 0
   // 1ce: invokevirtual java/io/ByteArrayOutputStream.close ()V
   // 1d1: goto 1d8
   // 1d4: aload 0
   // 1d5: invokevirtual java/lang/Exception.printStackTrace ()V
   // 1d8: aload 9
   // 1da: areturn
   // 1db: aload 6
   // 1dd: ifnull 1ec
   // 1e0: aload 6
   // 1e2: invokevirtual java/io/InputStream.close ()V
   // 1e5: goto 1ec
   // 1e8: astore 0
   // 1e9: goto 1f7
   // 1ec: aload 0
   // 1ed: ifnull 1fb
   // 1f0: aload 0
   // 1f1: invokevirtual java/io/ByteArrayOutputStream.close ()V
   // 1f4: goto 1fb
   // 1f7: aload 0
   // 1f8: invokevirtual java/lang/Exception.printStackTrace ()V
   // 1fb: aload 9
   // 1fd: areturn
   // 1fe: astore 6
   // 200: goto 18b
   // 203: astore 7
   // 205: goto 1db
}

private fun getVideoSampleTime(videoFormat: MediaFormat): Long {
   var var1: Int;
   try {
      var1 = 1000000 / var0.getInteger("frame-rate");
   } catch (Exception var4) {
      return 40000L;
   }

   return (long)var1;
}

public fun mergeFiles(fpaths: Array<String>?, resultPath: String?): Boolean {
   if (var0 != null) {
      var var2: Boolean;
      if (var0.length == 0) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      if (!var2 && !TextUtils.isEmpty(var1)) {
         var var4: File = new File(var1);
         if (var4.exists()) {
            FileUtilKt.deleteFileByFile(var4);
         }

         if (var0.length == 1) {
            return new File(var0[0]).renameTo(new File(var1));
         }

         var var17: Array<File> = new File[var0.length];
         var var3: Int = var0.length;
         var2 = 0;

         while (var2 < var3) {
            var17[var2] = new File(var0[var2]);
            if (!TextUtils.isEmpty(var0[var2])) {
               var var5: File = var17[var2];
               Intrinsics.d(var17[var2]);
               if (var5.exists()) {
                  var5 = var17[var2];
                  Intrinsics.d(var17[var2]);
                  if (var5.isFile()) {
                     var2++;
                     continue;
                  }
               }
            }

            return false;
         }

         var var12: File = new File(var1);

         var var10000: Exception;
         label81: {
            try {
               var13 = new FileOutputStream(var12, true).getChannel();
               var3 = var0.length;
            } catch (Exception var8) {
               var10000 = var8;
               break label81;
            }

            for (int var15 = 0; var15 < var3; var15++) {
               try {
                  var var10: FileChannel = new FileInputStream(var17[var15]).getChannel();
                  var13.transferFrom(var10, var13.size(), var10.size());
                  var10.close();
               } catch (Exception var7) {
                  var10000 = var7;
                  break label81;
               }
            }

            try {
               var13.close();
               return true;
            } catch (Exception var6) {
               var10000 = var6;
            }
         }

         var10000.printStackTrace();
      }
   }

   return false;
}

public fun mergeMP3ByGroup(mp3ListFile: String, resultFile: String, count: Int) {
   Intrinsics.g(var0, "mp3ListFile");
   Intrinsics.g(var1, "resultFile");
   var var12: Array<Any> = StringsKt.D0(var0, new java.lang.String[]{"\\|"}, false, 0, 6, null).toArray(new java.lang.String[0]);
   Intrinsics.e(var12, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
   var var10: Array<java.lang.String> = var12 as java.lang.String[];
   var var7: Int = (var12 as java.lang.String[]).length % var2;
   var var5: Int = (var12 as java.lang.String[]).length;
   var var11: StringBuilder = new StringBuilder();
   var var6: Int = var10.length;
   var var8: java.lang.String = "";
   var var3: Int = 0;
   var var4: Int = 0;

   while (var4 < var6) {
      label55: {
         label54: {
            if (var4 < var5 - var7) {
               if (var3 == 0) {
                  var11.append(var10[var4]);
               } else {
                  var11.append("|");
                  var11.append(var10[var4]);
               }

               if (var3 < var2 - 1) {
                  break label54;
               }

               var0 = var11.toString();
               Intrinsics.f(var0, "mp3FileStringBuilder.toString()");
               var var9: java.lang.String = var0;
               if (!TextUtils.isEmpty(var8)) {
                  var var23: StringBuilder = new StringBuilder();
                  var23.append(var8);
                  var23.append('|');
                  var23.append(var0);
                  var9 = var23.toString();
               }

               if (var4 == var10.length - 1) {
                  var0 = var1;
               } else {
                  var var15: Array<Any> = StringsKt.D0(var1, new java.lang.String[]{"\\."}, false, 0, 6, null).toArray(new java.lang.String[0]);
                  Intrinsics.e(var15, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                  var var22: Array<java.lang.String> = var15 as java.lang.String[];
                  var var16: StringBuilder = new StringBuilder();
                  var16.append(var22[0]);
                  var16.append(var4);
                  var16.append(".mp3");
                  var0 = var16.toString();
               }

               mergeVideoMethod(var9, var0);
               var11.setLength(0);
            } else {
               if (var3 < var7 - 1) {
                  if (var3 == 0) {
                     var11.append(var10[var4]);
                  } else {
                     var11.append("|");
                     var11.append(var10[var4]);
                  }
                  break label54;
               }

               if (TextUtils.isEmpty(var11.toString())) {
                  if (var10.length > 3) {
                     var var17: StringBuilder = new StringBuilder();
                     var17.append(var8);
                     var17.append('|');
                     var17.append(var10[var4]);
                     var0 = var17.toString();
                  } else {
                     var var19: StringBuilder = new StringBuilder();
                     var19.append(var8);
                     var19.append(var10[var4]);
                     var0 = var19.toString();
                  }
               } else {
                  var11.append("|");
                  var11.append(var10[var4]);
                  if (var10.length > 3) {
                     var var20: StringBuilder = new StringBuilder();
                     var20.append(var8);
                     var20.append('|');
                     var20.append((Object)var11);
                     var0 = var20.toString();
                  } else {
                     var var21: StringBuilder = new StringBuilder();
                     var21.append(var8);
                     var21.append((Object)var11);
                     var0 = var21.toString();
                  }
               }

               mergeVideoMethod(var0, var1);
               var11.setLength(0);
               var0 = var8;
            }

            var3 = 0;
            break label55;
         }

         var3++;
         var0 = var8;
      }

      var4++;
      var8 = var0;
   }
}

private fun mergeVideoMethod(mp3ListFile: String, resultFile: String) {
   if (!TextUtils.isEmpty(var0) && !TextUtils.isEmpty(var1)) {
      FFmpegCmd.Companion.getInstance().execute(FFmpegCmd.Companion.mergeMp3Cmd(var0, var1));
   } else {
      UIExtsKt.globalToast$default(R.string.spoken_merge_error, 0, 2, null);
   }
}

private fun mixAudio(basePath: String, pcmPath: String, outPcmPath: String): String? {
   if (FileUtilKt.isFileExists(var0) && FileUtilKt.isFileExists(var1)) {
      var var3: Companion = FFmpegCmd.Companion;
      FFmpegCmd.Companion.getInstance().execute(var3.mixAudio1(var0, var1, var2));
      return var2;
   } else {
      return null;
   }
}

private fun mixCompletion(path: String) {
   var var1: HashSet = getMixFailIndex(var0);
   if (var1.isEmpty() xor true) {
      for (Integer var2 : var1) {
         Intrinsics.f(var2, "index");
         if (var2 <= srtData.size()) {
            mixComplex(var2, var0);
         }
      }
   }
}

private fun mixComplex(index: Int, path: String) {
   var var2: StringBuilder = new StringBuilder();
   var2.append("AudioUtils mixComplex start index=");
   var2.append(var0);
   L.e(var2.toString());
   var var7: java.lang.String = srtData.get(var0 - 1);
   var var3: StringBuilder = new StringBuilder();
   var3.append(var1);
   var3.append("video_bg_base.pcm");
   var var15: java.lang.String = var3.toString();
   var var4: StringBuilder = new StringBuilder();
   var4.append(var1);
   var4.append(var0);
   var4.append("_mix.pcm");
   cutPCM(var15, var7, var4.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_mix.pcm");
   var var17: java.lang.String = var3.toString();
   var4 = new StringBuilder();
   var4.append(var1);
   var4.append(var0);
   var4.append(".pcm");
   var var5: java.lang.String = var4.toString();
   var4 = new StringBuilder();
   var4.append(var1);
   var4.append(var0);
   var4.append("_final1.pcm");
   mixAudio(var17, var5, var4.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final1.pcm");
   var var31: java.lang.String = var3.toString();
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final.pcm");
   volumeUp(var31, var3.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final.pcm");
   var var21: java.lang.String = var3.toString();
   var4 = new StringBuilder();
   var4.append(var1);
   var4.append(var0);
   var4.append("_final_play.pcm");
   aR2To1(var21, var4.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_mix.pcm");
   FileUtilKt.deleteFileByPath(var3.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final1.pcm");
   FileUtilKt.deleteFileByPath(var3.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append("video_bg_mix.pcm");
   var var25: java.lang.String = var3.toString();
   var4 = new StringBuilder();
   var4.append(var1);
   var4.append(var0);
   var4.append("_mix_start.pcm");
   var5 = var4.toString();
   var4 = new StringBuilder();
   var4.append(var1);
   var4.append(var0);
   var4.append("_mix_end.pcm");
   cutPCMBG(var25, var7, var5, var4.toString());
   var2 = new StringBuilder();
   var2.append(var1);
   var2.append(var0);
   var2.append("_mix_start.pcm");
   var var9: java.lang.String = var2.toString();
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final.pcm");
   var var27: java.lang.String = var3.toString();
   var4 = new StringBuilder();
   var4.append(var1);
   var4.append(var0);
   var4.append("_mix_end.pcm");
   var var36: java.lang.String = var4.toString();
   var var38: StringBuilder = new StringBuilder();
   var38.append(var1);
   var38.append("video_bg_mix.pcm");
   concatPCM(var9, var27, var36, var38.toString());
   var2 = new StringBuilder();
   var2.append(var1);
   var2.append(var0);
   var2.append("_mix_start.pcm");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(var1);
   var2.append(var0);
   var2.append("_mix_end.pcm");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(var1);
   var2.append("video_bg_mix.pcm");
   if (!FileUtilKt.isFileExists(var2.toString())) {
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("video_bg_base.pcm");
      var var14: File = new File(var2.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append("video_bg_mix.pcm");
      FileUtilKt.fileCopy(var14, new File(var3.toString()));
   }

   saveMixFailIndex(var0, var1, java.lang.Boolean.TRUE);
   var var6: StringBuilder = new StringBuilder();
   var6.append("AudioUtils mixComplex end index=");
   var6.append(var0);
   L.e(var6.toString());
}

public fun mixData(path: String, index: Int, listener: OnTaskStatusListener?) {
   Intrinsics.g(var0, "path");
   var var3: java.util.List = srtData;
   if (!srtData.isEmpty() && var3.size() >= var1) {
      var0 = StringsKt.E(var0, "//", "/", false, 4, null);
      var var5: StringBuilder = new StringBuilder();
      var5.append("AudioUtils preparePcmFiles pcmFinishStatus path=");
      var5.append(var0);
      var5.append(",index=");
      var5.append(var1);
      var5.append(",pcmFinishStatuses=");
      var5.append(pcmFinishStatuses.get(var0));
      L.e(var5.toString());
      BuildersKt.d(GlobalScope.a, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var1, var2, null) {
         final int $index;
         final OnTaskStatusListener $listener;
         final java.lang.String $path;
         int label;

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return null;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return null;
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            return null;
         }
      }, 2, null);
   } else {
      if (var2 != null) {
         var2.fail("srtData.isEmpty() or srtData.size < index");
      }
   }
}

private fun mixSegCompletion(path: String) {
   var var1: HashSet = getMixFailIndex(var0);
   if (var1.isEmpty() xor true) {
      for (Integer var3 : var1) {
         Intrinsics.f(var3, "index");
         if (var3 <= srtData.size()) {
            mixSegComplex(var3, var0);
         }
      }
   }
}

private fun mixSegComplex(index: Int, path: String) {
   var var2: StringBuilder = new StringBuilder();
   var2.append("AudioUtils mixSegComplex start index=");
   var2.append(var0);
   L.e(var2.toString());
   var var7: java.lang.String = srtData.get(var0 - 1);
   var var3: StringBuilder = new StringBuilder();
   var3.append(var1);
   var3.append("video_bg_base.pcm");
   var var4: java.lang.String = var3.toString();
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_mix.pcm");
   cutPCM(var4, var7, var3.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_mix.pcm");
   var var20: java.lang.String = var3.toString();
   var var33: StringBuilder = new StringBuilder();
   var33.append(var1);
   var33.append(var0);
   var33.append(".pcm");
   var var5: java.lang.String = var33.toString();
   var var34: StringBuilder = new StringBuilder();
   var34.append(var1);
   var34.append(var0);
   var34.append("_final1.pcm");
   mixAudio(var20, var5, var34.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final1.pcm");
   var var22: java.lang.String = var3.toString();
   var var35: StringBuilder = new StringBuilder();
   var35.append(var1);
   var35.append(var0);
   var35.append("_final.pcm");
   volumeUp(var22, var35.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final.pcm");
   var4 = var3.toString();
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final_play.pcm");
   aR2To1(var4, var3.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_mix.pcm");
   FileUtilKt.deleteFileByPath(var3.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final1.pcm");
   FileUtilKt.deleteFileByPath(var3.toString());
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append("video_mix.pcm");
   var var28: java.lang.String = var3.toString();
   var var37: StringBuilder = new StringBuilder();
   var37.append(var1);
   var37.append(var0);
   var37.append("_mix_start.pcm");
   var5 = var37.toString();
   var var38: StringBuilder = new StringBuilder();
   var38.append(var1);
   var38.append(var0);
   var38.append("_mix_end.pcm");
   cutPCMBG(var28, var7, var5, var38.toString());
   var2 = new StringBuilder();
   var2.append(var1);
   var2.append(var0);
   var2.append("_mix_start.pcm");
   var var9: java.lang.String = var2.toString();
   var3 = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final.pcm");
   var var30: java.lang.String = var3.toString();
   var var39: StringBuilder = new StringBuilder();
   var39.append(var1);
   var39.append(var0);
   var39.append("_mix_end.pcm");
   var4 = var39.toString();
   var var42: StringBuilder = new StringBuilder();
   var42.append(var1);
   var42.append("video_mix.pcm");
   concatPCM(var9, var30, var4, var42.toString());
   var2 = new StringBuilder();
   var2.append(var1);
   var2.append(var0);
   var2.append("_mix_start.pcm");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(var1);
   var2.append(var0);
   var2.append("_mix_end.pcm");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(var1);
   var2.append("video_bg_mix.pcm");
   if (!FileUtilKt.isFileExists(var2.toString())) {
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("video_bg_base.pcm");
      var var31: File = new File(var2.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("video_bg_mix.pcm");
      FileUtilKt.fileCopy(var31, new File(var2.toString()));
   }

   var2 = new StringBuilder();
   var2.append(var1);
   var2.append("video_mix.pcm");
   if (!FileUtilKt.isFileExists(var2.toString())) {
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("video_base.pcm");
      var var32: File = new File(var2.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("video_mix.pcm");
      FileUtilKt.fileCopy(var32, new File(var2.toString()));
   }

   saveMixFailIndex(var0, var1, java.lang.Boolean.TRUE);
   var var6: StringBuilder = new StringBuilder();
   var6.append("AudioUtils mixSegComplex end index=");
   var6.append(var0);
   L.e(var6.toString());
}

public fun mixSegData(path: String, index: Int, listener: OnTaskStatusListener?) {
   Intrinsics.g(var0, "path");
   var var3: java.util.List = srtData;
   if (!srtData.isEmpty() && var3.size() >= var1) {
      var0 = StringsKt.E(var0, "//", "/", false, 4, null);
      var var5: StringBuilder = new StringBuilder();
      var5.append("AudioUtils preparePcmFiles pcmFinishStatus path=");
      var5.append(var0);
      var5.append(",index=");
      var5.append(var1);
      var5.append(",pcmFinishStatuses=");
      var5.append(pcmFinishStatuses.get(var0));
      L.e(var5.toString());
      BuildersKt.d(GlobalScope.a, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var1, var2, null) {
         final int $index;
         final OnTaskStatusListener $listener;
         final java.lang.String $path;
         int label;

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return null;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return null;
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            return null;
         }
      }, 2, null);
   } else {
      if (var2 != null) {
         var2.fail("srtData.isEmpty() or srtData.size < index");
      }
   }
}

private fun mixSimple(index: Int, path: String) {
   var var2: StringBuilder = new StringBuilder();
   var2.append("mixSimple start index=");
   var2.append(var0);
   L.e(var2.toString());
   var2 = new StringBuilder();
   var2.append(var1);
   var2.append(var0);
   var2.append(".pcm");
   var var6: File = new File(var2.toString());
   var var3: StringBuilder = new StringBuilder();
   var3.append(var1);
   var3.append(var0);
   var3.append("_final_play.pcm");
   FileUtilKt.fileCopy(var6, new File(var3.toString()));
   saveMixFailIndex(var0, var1, java.lang.Boolean.FALSE);
   var var4: StringBuilder = new StringBuilder();
   var4.append("mixSimple start end=");
   var4.append(var0);
   L.e(var4.toString());
}

@RequiresApi(21)
@JvmOverloads
fun muxAVData(var0: java.lang.String, var1: OnTaskStatusListener) {
   Intrinsics.g(var0, "path");
   Intrinsics.g(var1, "listener");
   muxAVData$default(var0, var1, null, 4, null);
}

@RequiresApi(21)
@JvmOverloads
public fun muxAVData(path: String, listener: OnTaskStatusListener, finalPcmName: String) {
   Intrinsics.g(var0, "path");
   Intrinsics.g(var1, "listener");
   Intrinsics.g(var2, "finalPcmName");
   BuildersKt.d(GlobalScope.a, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var2, var1, null) {
      final java.lang.String $finalPcmName;
      final OnTaskStatusListener $listener;
      final java.lang.String $path;
      int label;

      @NotNull
      public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
         return null;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
         return null;
      }

      @Nullable
      public final Object invokeSuspend(@NotNull Object var1) {
         return null;
      }
   }, 2, null);
}

@JvmSynthetic
fun `muxAVData$default`(var0: java.lang.String, var1: OnTaskStatusListener, var2: java.lang.String, var3: Int, var4: Any) {
   if ((var3 and 4) != 0) {
      var2 = "video_bg_mix.pcm";
   }

   muxAVData(var0, var1, var2);
}

private fun muxAacMp4(aacPath: String, mp4Path: String, outPath: String): Boolean {
   if (!FileUtilKt.isFileExists(var0)) {
      return false;
   } else if (!FileUtilKt.isFileExists(var1)) {
      return false;
   } else if (VERSION.SDK_INT <= 19) {
      return false;
   } else {
      var var10000: Exception;
      label60: {
         var var5: AACTrackImpl;
         try {
            var5 = new AACTrackImpl(new FileDataSourceImpl(var0));
            var15 = MovieCreator.build(var1);
            Intrinsics.f(var15, "build(mp4Path)");
         } catch (Exception var10) {
            var10000 = var10;
            break label60;
         }

         var var11: Track = null;

         var var20: java.util.Iterator;
         try {
            var20 = var15.getTracks().iterator();
         } catch (Exception var8) {
            var10000 = var8;
            break label60;
         }

         label44:
         while (true) {
            try {
               do {
                  if (!var20.hasNext()) {
                     break label44;
                  }

                  var16 = var20.next() as Track;
               } while (!Intrinsics.b("vide", var16.getHandler()));
            } catch (Exception var9) {
               var10000 = var9;
               break label60;
            }

            var11 = var16;
         }

         try {
            var var17: Movie = new Movie();
            var17.addTrack(var11);
            var17.addTrack(var5);
            var var14: Container = new DefaultMp4Builder().build(var17);
            Intrinsics.f(var14, "DefaultMp4Builder().build(resultMovie)");
            var var18: FileOutputStream = new FileOutputStream(new File(var2));
            var14.writeContainer(var18.getChannel());
            var18.close();
            return true;
         } catch (Exception var7) {
            var10000 = var7;
         }
      }

      var10000.printStackTrace();
      return false;
   }
}

public fun muxAacMp4WithSpecificDuration(aacPath: String, mp4Path: String, outPath: String, start: String, end: String): Boolean {
   Intrinsics.g(var0, "aacPath");
   Intrinsics.g(var1, "mp4Path");
   Intrinsics.g(var2, "outPath");
   Intrinsics.g(var3, "start");
   Intrinsics.g(var4, "end");
   if (!FileUtilKt.isFileExists(var0)) {
      return false;
   } else if (!FileUtilKt.isFileExists(var1)) {
      return false;
   } else {
      var var10000: Exception;
      label35: {
         var var16: java.lang.String;
         try {
            var var7: StringBuilder = new StringBuilder();
            var7.append("muxAacMp4WithSpecificDuration start:");
            var7.append(var3);
            var7.append(" end:");
            var7.append(var4);
            L.e(var7.toString());
            var var8: StringBuilder = new StringBuilder();
            var8.append(new File(var2).getParentFile().getAbsolutePath());
            var8.append("/temp.mp4");
            var16 = var8.toString();
            FFmpegCmd.Companion.getInstance().execute(FFmpegCmd.Companion.clipVideoCmd(var1, var3, var4, var16));
            L.e("muxAacMp4WithSpecificDuration clipVideoCmd execute end");
         } catch (Exception var10) {
            var10000 = var10;
            break label35;
         }

         var var13: Boolean = false;

         try {
            if (FileUtilKt.isFileExists(var16)) {
               var13 = muxAacMp4(var0, var16, var2);
               L.e("muxAacMp4WithSpecificDuration muxAacMp4 execute end");
            }

            return var13;
         } catch (Exception var9) {
            var10000 = var9;
         }
      }

      var10000.printStackTrace();
      return false;
   }
}

@SuppressLint(["WrongConstant"])
@TargetApi(18)
private fun muxVideoAndAudio(videoPath: String, audioPath: String, muxPath: String) {
   if (FileUtilKt.isFileExists(var0) && FileUtilKt.isFileExists(var1)) {
      var var10000: IOException;
      label160: {
         var var5: Int;
         var var13: MediaExtractor;
         try {
            var13 = new MediaExtractor();
            var13.setDataSource(var0);
            var5 = var13.getTrackCount();
         } catch (IOException var31) {
            var10000 = var31;
            break label160;
         }

         var var32: MediaFormat = null;
         var var3: Int = 0;

         var var6: Byte;
         var var41: Int;
         var var47: MediaFormat;
         while (true) {
            var6 = -1;
            if (var3 >= var5) {
               var41 = -1;
               var47 = var32;
               break;
            }

            try {
               var32 = var13.getTrackFormat(var3);
               var12 = var32.getString("mime");
            } catch (IOException var29) {
               var10000 = var29;
               break label160;
            }

            label143: {
               label142: {
                  if (var12 != null) {
                     try {
                        if (StringsKt.K(var12, "video/", false, 2, null)) {
                           break label142;
                        }
                     } catch (IOException var30) {
                        var10000 = var30;
                        break label160;
                     }
                  }

                  var4 = false;
                  break label143;
               }

               var4 = true;
            }

            if (var4) {
               var41 = var3;
               var47 = var32;
               break;
            }

            var3++;
         }

         var var7: Int;
         var var14: MediaExtractor;
         try {
            var14 = new MediaExtractor();
            var14.setDataSource(var1);
            var7 = var14.getTrackCount();
         } catch (IOException var28) {
            var10000 = var28;
            break label160;
         }

         var var33: MediaFormat = null;
         var3 = 0;

         while (true) {
            var5 = var6;
            if (var3 >= var7) {
               break;
            }

            try {
               var33 = var14.getTrackFormat(var3);
               var1 = var33.getString("mime");
            } catch (IOException var26) {
               var10000 = var26;
               break label160;
            }

            label123: {
               label122: {
                  if (var1 != null) {
                     try {
                        if (StringsKt.K(var1, "audio/", false, 2, null)) {
                           break label122;
                        }
                     } catch (IOException var27) {
                        var10000 = var27;
                        break label160;
                     }
                  }

                  var45 = false;
                  break label123;
               }

               var45 = true;
            }

            if (var45) {
               var5 = var3;
               break;
            }

            var3++;
         }

         var var15: BufferInfo;
         var var16: MediaMuxer;
         try {
            var13.selectTrack(var41);
            var14.selectTrack(var5);
            var15 = new BufferInfo();
            var37 = new BufferInfo();
            var16 = new MediaMuxer(var2, 0);
            Intrinsics.d(var47);
            var6 = var16.addTrack(var47);
            Intrinsics.d(var33);
            var3 = var16.addTrack(var33);
            var16.start();
            var34 = ByteBuffer.allocate(512000);
            var13.unselectTrack(var41);
            var13.selectTrack(var41);
         } catch (IOException var25) {
            var10000 = var25;
            break label160;
         }

         var var8: Long = 0L;

         label105:
         while (true) {
            try {
               var41 = var13.readSampleData(var34, 0);
            } catch (IOException var21) {
               var10000 = var21;
               break;
            }

            if (var41 < 0) {
               try {
                  var14.unselectTrack(var5);
                  var14.selectTrack(var5);
               } catch (IOException var20) {
                  var10000 = var20;
                  break;
               }

               while (true) {
                  try {
                     var41 = var14.readSampleData(var34, 0);
                  } catch (IOException var18) {
                     var10000 = var18;
                     break label105;
                  }

                  if (var41 < 0) {
                     try {
                        var16.stop();
                        var16.release();
                        var13.release();
                        var14.release();
                        return;
                     } catch (IOException var17) {
                        var10000 = var17;
                        break label105;
                     }
                  }

                  try {
                     var37.size = var41;
                     var37.presentationTimeUs = var14.getSampleTime();
                     var37.offset = 0;
                     var37.flags = var14.getSampleFlags();
                     var16.writeSampleData(var3, var34, var37);
                     var14.advance();
                  } catch (IOException var19) {
                     var10000 = var19;
                     break label105;
                  }
               }
            }

            var var10: Long;
            try {
               var10 = var13.getSampleTime();
            } catch (IOException var24) {
               var10000 = var24;
               break;
            }

            if (var10 >= var8) {
               try {
                  var15.size = var41;
                  var15.presentationTimeUs = var10;
                  var15.offset = 0;
                  var15.flags = var13.getSampleFlags();
                  var16.writeSampleData(var6, var34, var15);
                  var13.advance();
               } catch (IOException var23) {
                  var10000 = var23;
                  break;
               }

               var8 = var10;
            } else {
               try {
                  var13.advance();
               } catch (IOException var22) {
                  var10000 = var22;
                  break;
               }
            }
         }
      }

      var10000.printStackTrace();
   } else {
      var var38: StringBuilder = new StringBuilder();
      var38.append("文件参数错误  ");
      var38.append(var0);
      var38.append("   ");
      var38.append(var1);
      L.e(var38.toString());
   }
}

@RequiresApi(21)
public fun pcmToAcc(inputPath: String, outputPath: String) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 00: aload 0
   // 01: ldc_w "inputPath"
   // 04: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 07: aload 1
   // 08: ldc_w "outputPath"
   // 0b: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 0e: aload 0
   // 0f: invokestatic com/tpln/core/utils/FileUtilKt.isFileExists (Ljava/lang/String;)Z
   // 12: ifeq b9
   // 15: aconst_null
   // 16: astore 2
   // 17: aconst_null
   // 18: astore 4
   // 1a: new com/tpln/core/utils/libffmpeg/AacEncode
   // 1d: astore 5
   // 1f: aload 5
   // 21: invokespecial com/tpln/core/utils/libffmpeg/AacEncode.<init> ()V
   // 24: new java/io/FileInputStream
   // 27: astore 3
   // 28: aload 3
   // 29: aload 0
   // 2a: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
   // 2d: new java/io/FileOutputStream
   // 30: astore 0
   // 31: aload 0
   // 32: aload 1
   // 33: invokespecial java/io/FileOutputStream.<init> (Ljava/lang/String;)V
   // 36: sipush 8192
   // 39: newarray 8
   // 3b: astore 1
   // 3c: aload 3
   // 3d: aload 1
   // 3e: invokevirtual java/io/FileInputStream.read ([B)I
   // 41: bipush -1
   // 42: if_icmpeq 57
   // 45: aload 5
   // 47: aload 1
   // 48: invokevirtual com/tpln/core/utils/libffmpeg/AacEncode.offerEncoder ([B)[B
   // 4b: astore 2
   // 4c: aload 0
   // 4d: aload 2
   // 4e: bipush 0
   // 4f: aload 2
   // 50: arraylength
   // 51: invokevirtual java/io/FileOutputStream.write ([BII)V
   // 54: goto 3c
   // 57: aload 5
   // 59: invokevirtual com/tpln/core/utils/libffmpeg/AacEncode.close ()V
   // 5c: aload 3
   // 5d: invokevirtual java/io/FileInputStream.close ()V
   // 60: aload 0
   // 61: invokevirtual java/io/FileOutputStream.flush ()V
   // 64: aload 0
   // 65: invokevirtual java/io/FileOutputStream.close ()V
   // 68: aload 3
   // 69: invokestatic com/tpln/core/utils/FileUtilKt.closeInputStream (Ljava/io/Closeable;)V
   // 6c: goto a5
   // 6f: astore 1
   // 70: aload 0
   // 71: astore 2
   // 72: aload 1
   // 73: astore 0
   // 74: goto 7e
   // 77: astore 2
   // 78: goto 88
   // 7b: astore 0
   // 7c: aconst_null
   // 7d: astore 2
   // 7e: aload 3
   // 7f: astore 1
   // 80: aload 0
   // 81: astore 3
   // 82: goto af
   // 85: astore 2
   // 86: aconst_null
   // 87: astore 0
   // 88: aload 3
   // 89: astore 1
   // 8a: goto 9d
   // 8d: astore 3
   // 8e: aconst_null
   // 8f: astore 0
   // 90: aload 2
   // 91: astore 1
   // 92: aload 0
   // 93: astore 2
   // 94: goto af
   // 97: astore 2
   // 98: aconst_null
   // 99: astore 0
   // 9a: aload 4
   // 9c: astore 1
   // 9d: aload 2
   // 9e: invokevirtual java/lang/Exception.printStackTrace ()V
   // a1: aload 1
   // a2: invokestatic com/tpln/core/utils/FileUtilKt.closeInputStream (Ljava/io/Closeable;)V
   // a5: aload 0
   // a6: invokestatic com/tpln/core/utils/FileUtilKt.closeInputStream (Ljava/io/Closeable;)V
   // a9: goto b9
   // ac: astore 3
   // ad: aload 0
   // ae: astore 2
   // af: aload 1
   // b0: invokestatic com/tpln/core/utils/FileUtilKt.closeInputStream (Ljava/io/Closeable;)V
   // b3: aload 2
   // b4: invokestatic com/tpln/core/utils/FileUtilKt.closeInputStream (Ljava/io/Closeable;)V
   // b7: aload 3
   // b8: athrow
   // b9: return
}

@JvmOverloads
fun prepareData(var0: java.lang.String, var1: OnTaskStatusListener?) {
   Intrinsics.g(var0, "path");
   prepareData$default(var0, var1, null, 4, null);
}

@JvmOverloads
public fun prepareData(path: String, listener: OnTaskStatusListener?, targetSentenceList: MutableList<String>?) {
   Intrinsics.g(var0, "path");
   BuildersKt.d(GlobalScope.a, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var2, var1, null) {
      final OnTaskStatusListener $listener;
      final java.lang.String $path;
      final java.util.List<java.lang.String> $targetSentenceList;
      Object L$0;
      int label;

      @NotNull
      public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
         return null;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
         return null;
      }

      @Nullable
      public final Object invokeSuspend(@NotNull Object var1) {
         return null;
      }
   }, 2, null);
}

@JvmSynthetic
fun `prepareData$default`(var0: java.lang.String, var1: OnTaskStatusListener, var2: java.util.List, var3: Int, var4: Any) {
   if ((var3 and 4) != 0) {
      var2 = null;
   }

   prepareData(var0, var1, var2);
}

private suspend fun preparePcmFiles(path: String, listener: OnTaskStatusListener?) {
   var var5: Any;
   label774: {
      if (var2 is <unrepresentable>) {
         var5 = var2 as <unrepresentable>;
         if (((var2 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            ((<unrepresentable>)var5).label = (var2 as <unrepresentable>).label + Integer.MIN_VALUE;
            break label774;
         }
      }

      var5 = new ContinuationImpl(var2) {
         Object L$0;
         Object L$1;
         int label;
         Object result;

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            return null;
         }
      };
   }

   label768: {
      var var7: StringBuilder = (StringBuilder)((<unrepresentable>)var5).result;
      var var6: StringBuilder = (StringBuilder)IntrinsicsKt.d();
      var var4: OnTaskStatusListener;
      var var109: java.lang.String;
      var var10000: Exception;
      if (((<unrepresentable>)var5).label != 0) {
         if (((<unrepresentable>)var5).label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var4 = ((<unrepresentable>)var5).L$1 as OnTaskStatusListener;
         var0 = ((<unrepresentable>)var5).L$0 as java.lang.String;
         var109 = ((<unrepresentable>)var5).L$0 as java.lang.String;

         try {
            ResultKt.b(var7);
            break label768;
         } catch (Exception var50) {
            var10000 = var50;
         }
      } else {
         label778: {
            ResultKt.b(var7);
            var109 = var0;
            var4 = var1;

            try {
               var7 = pcmFinishStatuses.get(var0);
            } catch (Exception var106) {
               var10000 = var106;
               break label778;
            }

            var109 = var0;
            var4 = var1;

            var var8: PCMFinishStatus;
            try {
               var8 = PCMFinishStatus.PROCESSING;
            } catch (Exception var105) {
               var10000 = var105;
               break label778;
            }

            label758:
            if (var7 === var8) {
               var109 = var0;
               var4 = var1;

               try {
                  L.e("AudioUtils preparePcmFiles PROCESSING return");
               } catch (Exception var12) {
                  var10000 = var12;
                  break label758;
               }

               var109 = var0;
               var4 = var1;

               try {
                  return Unit.a;
               } catch (Exception var10) {
                  var10000 = var10;
               }
            } else {
               label780: {
                  var109 = var0;
                  var4 = var1;

                  try {
                     pcmFinishStatuses.put(var0, var8);
                  } catch (Exception var104) {
                     var10000 = var104;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     L.e("AudioUtils preparePcmFiles set PROCESSING");
                  } catch (Exception var103) {
                     var10000 = var103;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7 = new StringBuilder;
                  } catch (Exception var102) {
                     var10000 = var102;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7./* $VF: Unable to resugar constructor */<init>();
                  } catch (Exception var101) {
                     var10000 = var101;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7.append(var0);
                  } catch (Exception var100) {
                     var10000 = var100;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7.append("video_bg_base.pcm");
                  } catch (Exception var99) {
                     var10000 = var99;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  label781: {
                     try {
                        if (FileUtilKt.isFileExists(var7.toString())) {
                           break label781;
                        }
                     } catch (Exception var98) {
                        var10000 = var98;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7 = new StringBuilder;
                     } catch (Exception var96) {
                        var10000 = var96;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var95) {
                        var10000 = var95;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append(var0);
                     } catch (Exception var94) {
                        var10000 = var94;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append("video_bg.mp3");
                     } catch (Exception var93) {
                        var10000 = var93;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        if (!FileUtilKt.isFileExists(var7.toString())) {
                           break label781;
                        }
                     } catch (Exception var97) {
                        var10000 = var97;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7 = new StringBuilder;
                     } catch (Exception var92) {
                        var10000 = var92;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var91) {
                        var10000 = var91;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append(var0);
                     } catch (Exception var90) {
                        var10000 = var90;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append("video_bg.mp3");
                     } catch (Exception var89) {
                        var10000 = var89;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var132 = var7.toString();
                     } catch (Exception var88) {
                        var10000 = var88;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7 = new StringBuilder;
                     } catch (Exception var87) {
                        var10000 = var87;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var86) {
                        var10000 = var86;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append(var0);
                     } catch (Exception var85) {
                        var10000 = var85;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append("video_bg_base.pcm");
                     } catch (Exception var84) {
                        var10000 = var84;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        audioMP32PCM(var132, var7.toString());
                     } catch (Exception var83) {
                        var10000 = var83;
                        break label780;
                     }
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7 = new StringBuilder;
                  } catch (Exception var82) {
                     var10000 = var82;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7./* $VF: Unable to resugar constructor */<init>();
                  } catch (Exception var81) {
                     var10000 = var81;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7.append(var0);
                  } catch (Exception var80) {
                     var10000 = var80;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7.append("video_base.pcm");
                  } catch (Exception var79) {
                     var10000 = var79;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  label782: {
                     try {
                        if (FileUtilKt.isFileExists(var7.toString())) {
                           break label782;
                        }
                     } catch (Exception var78) {
                        var10000 = var78;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7 = new StringBuilder;
                     } catch (Exception var76) {
                        var10000 = var76;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var75) {
                        var10000 = var75;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append(var0);
                     } catch (Exception var74) {
                        var10000 = var74;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append("video.mp3");
                     } catch (Exception var73) {
                        var10000 = var73;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        if (!FileUtilKt.isFileExists(var7.toString())) {
                           break label782;
                        }
                     } catch (Exception var77) {
                        var10000 = var77;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7 = new StringBuilder;
                     } catch (Exception var72) {
                        var10000 = var72;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var71) {
                        var10000 = var71;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append(var0);
                     } catch (Exception var70) {
                        var10000 = var70;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append("video.mp3");
                     } catch (Exception var69) {
                        var10000 = var69;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var133 = var7.toString();
                     } catch (Exception var68) {
                        var10000 = var68;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7 = new StringBuilder;
                     } catch (Exception var67) {
                        var10000 = var67;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var66) {
                        var10000 = var66;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append(var0);
                     } catch (Exception var65) {
                        var10000 = var65;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append("video_base.pcm");
                     } catch (Exception var64) {
                        var10000 = var64;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        audioMP32PCM(var133, var7.toString());
                     } catch (Exception var63) {
                        var10000 = var63;
                        break label780;
                     }
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7 = new StringBuilder;
                  } catch (Exception var62) {
                     var10000 = var62;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7./* $VF: Unable to resugar constructor */<init>();
                  } catch (Exception var61) {
                     var10000 = var61;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7.append(var0);
                  } catch (Exception var60) {
                     var10000 = var60;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var7.append("video_bg_base.pcm");
                  } catch (Exception var59) {
                     var10000 = var59;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  label783: {
                     try {
                        if (FileUtilKt.isFileExists(var7.toString())) {
                           break label783;
                        }
                     } catch (Exception var58) {
                        var10000 = var58;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var134 = Dispatchers.c();
                     } catch (Exception var57) {
                        var10000 = var57;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var129 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>() {
                           final OnTaskStatusListener $listener;
                           int label;

                           @NotNull
                           public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                              return null;
                           }

                           @Nullable
                           public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                              return null;
                           }

                           @Nullable
                           public final Object invokeSuspend(@NotNull Object var1) {
                              return null;
                           }
                        };
                     } catch (Exception var56) {
                        var10000 = var56;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var129./* $VF: Unable to resugar constructor */<init>(var1, null);
                     } catch (Exception var55) {
                        var10000 = var55;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        ((<unrepresentable>)var5).L$0 = var0;
                     } catch (Exception var54) {
                        var10000 = var54;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        ((<unrepresentable>)var5).L$1 = var1;
                     } catch (Exception var53) {
                        var10000 = var53;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        ((<unrepresentable>)var5).label = 1;
                     } catch (Exception var52) {
                        var10000 = var52;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var107 = BuildersKt.g(var134, var129, (Continuation)var5);
                     } catch (Exception var51) {
                        var10000 = var51;
                        break label780;
                     }

                     if (var107 === var6) {
                        return var6;
                     }
                     break label768;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var111 = new StringBuilder;
                  } catch (Exception var49) {
                     var10000 = var49;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var111./* $VF: Unable to resugar constructor */<init>();
                  } catch (Exception var48) {
                     var10000 = var48;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var111.append(var0);
                  } catch (Exception var47) {
                     var10000 = var47;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var111.append("video_bg_mix.pcm");
                  } catch (Exception var46) {
                     var10000 = var46;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  label784: {
                     try {
                        if (FileUtilKt.isFileExists(var111.toString())) {
                           break label784;
                        }
                     } catch (Exception var45) {
                        var10000 = var45;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112 = new File;
                     } catch (Exception var44) {
                        var10000 = var44;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6 = new StringBuilder;
                     } catch (Exception var43) {
                        var10000 = var43;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var42) {
                        var10000 = var42;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6.append(var0);
                     } catch (Exception var41) {
                        var10000 = var41;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6.append("video_bg_base.pcm");
                     } catch (Exception var40) {
                        var10000 = var40;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112./* $VF: Unable to resugar constructor */<init>(var6.toString());
                     } catch (Exception var39) {
                        var10000 = var39;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var116 = new File;
                     } catch (Exception var38) {
                        var10000 = var38;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7 = new StringBuilder;
                     } catch (Exception var37) {
                        var10000 = var37;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var36) {
                        var10000 = var36;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append(var0);
                     } catch (Exception var35) {
                        var10000 = var35;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var7.append("video_bg_mix.pcm");
                     } catch (Exception var34) {
                        var10000 = var34;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var116./* $VF: Unable to resugar constructor */<init>(var7.toString());
                     } catch (Exception var33) {
                        var10000 = var33;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        FileUtilKt.fileCopy(var112, var116);
                     } catch (Exception var32) {
                        var10000 = var32;
                        break label780;
                     }
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113 = new StringBuilder;
                  } catch (Exception var31) {
                     var10000 = var31;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113./* $VF: Unable to resugar constructor */<init>();
                  } catch (Exception var30) {
                     var10000 = var30;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.append(var0);
                  } catch (Exception var29) {
                     var10000 = var29;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.append("video_mix.pcm");
                  } catch (Exception var28) {
                     var10000 = var28;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  label785: {
                     try {
                        if (FileUtilKt.isFileExists(var113.toString())) {
                           break label785;
                        }
                     } catch (Exception var27) {
                        var10000 = var27;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var114 = new File;
                     } catch (Exception var26) {
                        var10000 = var26;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6 = new StringBuilder;
                     } catch (Exception var25) {
                        var10000 = var25;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var24) {
                        var10000 = var24;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6.append(var0);
                     } catch (Exception var23) {
                        var10000 = var23;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6.append("video_base.pcm");
                     } catch (Exception var22) {
                        var10000 = var22;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var114./* $VF: Unable to resugar constructor */<init>(var6.toString());
                     } catch (Exception var21) {
                        var10000 = var21;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var131 = new File;
                     } catch (Exception var20) {
                        var10000 = var20;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6 = new StringBuilder;
                     } catch (Exception var19) {
                        var10000 = var19;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6./* $VF: Unable to resugar constructor */<init>();
                     } catch (Exception var18) {
                        var10000 = var18;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6.append(var0);
                     } catch (Exception var17) {
                        var10000 = var17;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var6.append("video_mix.pcm");
                     } catch (Exception var16) {
                        var10000 = var16;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var131./* $VF: Unable to resugar constructor */<init>(var6.toString());
                     } catch (Exception var15) {
                        var10000 = var15;
                        break label780;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        FileUtilKt.fileCopy(var114, var131);
                     } catch (Exception var14) {
                        var10000 = var14;
                        break label780;
                     }
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     pcmFinishStatuses.put(var0, PCMFinishStatus.SUCCESS);
                  } catch (Exception var13) {
                     var10000 = var13;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     L.e("AudioUtils preparePcmFiles set SUCCESS");
                  } catch (Exception var11) {
                     var10000 = var11;
                     break label780;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     return Unit.a;
                  } catch (Exception var9) {
                     var10000 = var9;
                  }
               }
            }
         }
      }

      var10000.printStackTrace();
      var0 = var109;
      if (var4 != null) {
         var4.fail(var10000.getMessage());
         var0 = var109;
      }
   }

   UIExtsKt.globalToast$default("pcm file error,please check", 0, 2, null);
   pcmFinishStatuses.put(var0, PCMFinishStatus.DEFAULT);
   L.e("AudioUtils preparePcmFiles set FAIL");
   return Unit.a;
}

private fun saveMixFailIndex(index: Int, path: String, isRemove: Boolean?) {
   var var10000: Exception;
   label78: {
      var var3: JsonUtil;
      var var5: File;
      var var21: java.lang.String;
      var var22: java.lang.String;
      label74: {
         try {
            var var4: HashSet = SetsKt.f(new Integer[]{var0});
            var3 = JsonUtil.INSTANCE;
            var21 = JsonUtil.INSTANCE.toJson(var4);
            var var6: StringBuilder = new StringBuilder();
            var6.append(var1);
            var6.append("mix_fail.json");
            var5 = new File(var6.toString());
            if (var5.exists()) {
               var22 = FilesKt.b(var5, null, 1, null);
               var16 = var3.getMMapGson();
               break label74;
            }
         } catch (Exception var15) {
            var10000 = var15;
            break label78;
         }

         try {
            FilesKt.e(var5, var21, null, 2, null);
            return;
         } catch (Exception var14) {
            var10000 = var14;
            break label78;
         }
      }

      var var17: Any;
      if (var16 != null) {
         try {
            var17 = (HashSet)var16.fromJson(var22, (new TypeToken<HashSet<Integer>>() {
            }).getType());
         } catch (Exception var13) {
            var10000 = var13;
            break label78;
         }
      } else {
         var17 = null;
      }

      try {
         var17 = var17;
      } catch (Exception var12) {
         var10000 = var12;
         break label78;
      }

      label57:
      if (var17 != null) {
         label52: {
            try {
               if (Intrinsics.b(var2, java.lang.Boolean.TRUE)) {
                  var17.remove(var0);
                  break label52;
               }
            } catch (Exception var10) {
               var10000 = var10;
               break label57;
            }

            try {
               var17.add(var0);
            } catch (Exception var9) {
               var10000 = var9;
               break label57;
            }
         }

         try {
            FilesKt.e(var5, var3.toJson(var17), null, 2, null);
            return;
         } catch (Exception var8) {
            var10000 = var8;
         }
      } else {
         try {
            FilesKt.e(var5, var21, null, 2, null);
            return;
         } catch (Exception var11) {
            var10000 = var11;
         }
      }
   }

   var var19: StringBuilder = new StringBuilder();
   var19.append("Error handling file operations: ");
   var19.append(var10000.getMessage());
   L.e(var19.toString());
}

@JvmSynthetic
fun `saveMixFailIndex$default`(var0: Int, var1: java.lang.String, var2: java.lang.Boolean, var3: Int, var4: Any) {
   if ((var3 and 4) != 0) {
      var2 = java.lang.Boolean.FALSE;
   }

   saveMixFailIndex(var0, var1, var2);
}

private fun volumeUp(basePath: String, outPcmPath: String): String? {
   if (!FileUtilKt.isFileExists(var0)) {
      return null;
   } else {
      var var2: Companion = FFmpegCmd.Companion;
      FFmpegCmd.Companion.getInstance().execute(var2.volumeUp(var0, "5", var1));
      return var1;
   }
}

