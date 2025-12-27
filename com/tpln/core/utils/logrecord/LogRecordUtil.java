package com.tpln.core.utils.logrecord

import com.tpln.core.base.constants.ConstantsKt
import com.tpln.core.utils.L
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.concurrent.Semaphore
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

object LogRecordUtil private constructor() {
   @JvmStatic
   public LogRecordUtil INSTANCE = new LogRecordUtil();

   private final val calendar: Calendar by LazyKt.b(<unrepresentable>.INSTANCE)
      private final get() {
         var var1: Any = calendar$delegate.getValue();
         Intrinsics.f(var1, "<get-calendar>(...)");
         return var1 as Calendar;
      }

   private final val dateFormat: SimpleDateFormat by LazyKt.b(<unrepresentable>.INSTANCE)
      private final get() {
         return dateFormat$delegate.getValue() as SimpleDateFormat;
      }

   private final val lock: Semaphore = new Semaphore(1)
   private final var logDirectory: File
   private const val logFileMaxSize: Int = 20971520
   private final val logPath: String
   private final val logScope: CoroutineScope = CoroutineScopeKt.a(Dispatchers.b())
   private const val saveDays: Int = 5
   private final val sdf: SimpleDateFormat by LazyKt.b(<unrepresentable>.INSTANCE)
      private final get() {
         return sdf$delegate.getValue() as SimpleDateFormat;
      }


   @JvmStatic
   fun {
      var var0: StringBuilder = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append("/readapp/log/");
      var var1: java.lang.String = var0.toString();
      logPath = var1;
      logDirectory = new File(var1);
   }


   private fun cleanOldLogs(logDirectory: File) {
      this.getCalendar().clear();
      this.getCalendar().setTime(new Date());
      this.getCalendar().add(5, -5);
      var var5: Array<File> = var1.listFiles();
      if (var5 != null) {
         for (File var4 : var5) {
            if (var4.lastModified() < INSTANCE.getCalendar().getTimeInMillis()) {
               var4.delete();
            }
         }
      }
   }

   private fun getCurrentTimestamp(): String {
      var var1: java.lang.String = this.getSdf().format(java.lang.Long.valueOf(System.currentTimeMillis()));
      Intrinsics.f(var1, "sdf.format(System.currentTimeMillis())");
      return var1;
   }

   private fun getLogFileName(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("log_");
      var1.append(this.getDateFormat().format(new Date()));
      var1.append(".txt");
      return var1.toString();
   }

   public fun getLogDirectory(): File {
      return logDirectory;
   }

   public fun log(msg: String) {
      Intrinsics.g(var1, "msg");
      this.log("def", var1);
   }

   public fun log(tag: String, msg: String) {
      Intrinsics.g(var1, "tag");
      Intrinsics.g(var2, "msg");
      L.el(var1, var2);
      BuildersKt.d(
         logScope,
         null,
         null,
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var2, null) {
            final java.lang.String $msg;
            final java.lang.String $tag;
            int label;

            {
               super(2, var3);
               this.$tag = var1;
               this.$msg = var2;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.$tag, this.$msg, var2);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object param1) {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: parsing failure!
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
               //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
               //
               // Bytecode:
               // 00: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.d ()Ljava/lang/Object;
               // 03: pop
               // 04: aload 0
               // 05: getfield com/tpln/core/utils/logrecord/LogRecordUtil$log$1.label I
               // 08: ifne f6
               // 0b: aload 1
               // 0c: invokestatic kotlin/ResultKt.b (Ljava/lang/Object;)V
               // 0f: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getLock$p ()Ljava/util/concurrent/Semaphore;
               // 12: invokevirtual java/util/concurrent/Semaphore.acquire ()V
               // 15: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getLogDirectory$p ()Ljava/io/File;
               // 18: invokevirtual java/io/File.exists ()Z
               // 1b: ifne 25
               // 1e: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getLogDirectory$p ()Ljava/io/File;
               // 21: invokevirtual java/io/File.mkdirs ()Z
               // 24: pop
               // 25: getstatic com/tpln/core/utils/logrecord/LogRecordUtil.INSTANCE Lcom/tpln/core/utils/logrecord/LogRecordUtil;
               // 28: astore 2
               // 29: aload 2
               // 2a: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getLogDirectory$p ()Ljava/io/File;
               // 2d: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$cleanOldLogs (Lcom/tpln/core/utils/logrecord/LogRecordUtil;Ljava/io/File;)V
               // 30: new java/io/File
               // 33: astore 4
               // 35: aload 4
               // 37: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getLogDirectory$p ()Ljava/io/File;
               // 3a: aload 2
               // 3b: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getLogFileName (Lcom/tpln/core/utils/logrecord/LogRecordUtil;)Ljava/lang/String;
               // 3e: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
               // 41: aload 4
               // 43: invokevirtual java/io/File.exists ()Z
               // 46: ifeq 61
               // 49: aload 4
               // 4b: invokevirtual java/io/File.length ()J
               // 4e: ldc2_w 20971520
               // 51: lcmp
               // 52: ifle 61
               // 55: getstatic kotlin/Unit.a Lkotlin/Unit;
               // 58: astore 1
               // 59: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getLock$p ()Ljava/util/concurrent/Semaphore;
               // 5c: invokevirtual java/util/concurrent/Semaphore.release ()V
               // 5f: aload 1
               // 60: areturn
               // 61: new java/io/BufferedWriter
               // 64: astore 1
               // 65: new java/io/FileWriter
               // 68: astore 3
               // 69: aload 3
               // 6a: aload 4
               // 6c: bipush 1
               // 6d: invokespecial java/io/FileWriter.<init> (Ljava/io/File;Z)V
               // 70: aload 1
               // 71: aload 3
               // 72: invokespecial java/io/BufferedWriter.<init> (Ljava/io/Writer;)V
               // 75: aload 0
               // 76: getfield com/tpln/core/utils/logrecord/LogRecordUtil$log$1.$tag Ljava/lang/String;
               // 79: astore 5
               // 7b: aload 0
               // 7c: getfield com/tpln/core/utils/logrecord/LogRecordUtil$log$1.$msg Ljava/lang/String;
               // 7f: astore 3
               // 80: new java/lang/StringBuilder
               // 83: astore 4
               // 85: aload 4
               // 87: invokespecial java/lang/StringBuilder.<init> ()V
               // 8a: aload 4
               // 8c: aload 2
               // 8d: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getCurrentTimestamp (Lcom/tpln/core/utils/logrecord/LogRecordUtil;)Ljava/lang/String;
               // 90: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 93: pop
               // 94: aload 4
               // 96: ldc " - \t"
               // 98: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 9b: pop
               // 9c: aload 4
               // 9e: aload 5
               // a0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // a3: pop
               // a4: aload 4
               // a6: ldc " - \t"
               // a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // ab: pop
               // ac: aload 4
               // ae: aload 3
               // af: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // b2: pop
               // b3: aload 4
               // b5: bipush 10
               // b7: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
               // ba: pop
               // bb: aload 1
               // bc: aload 4
               // be: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // c1: invokevirtual java/io/BufferedWriter.write (Ljava/lang/String;)V
               // c4: getstatic kotlin/Unit.a Lkotlin/Unit;
               // c7: astore 2
               // c8: aload 1
               // c9: aconst_null
               // ca: invokestatic kotlin/io/CloseableKt.a (Ljava/io/Closeable;Ljava/lang/Throwable;)V
               // cd: goto e4
               // d0: astore 2
               // d1: aload 2
               // d2: athrow
               // d3: astore 3
               // d4: aload 1
               // d5: aload 2
               // d6: invokestatic kotlin/io/CloseableKt.a (Ljava/io/Closeable;Ljava/lang/Throwable;)V
               // d9: aload 3
               // da: athrow
               // db: astore 1
               // dc: goto ee
               // df: astore 1
               // e0: aload 1
               // e1: invokevirtual java/lang/Exception.printStackTrace ()V
               // e4: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getLock$p ()Ljava/util/concurrent/Semaphore;
               // e7: invokevirtual java/util/concurrent/Semaphore.release ()V
               // ea: getstatic kotlin/Unit.a Lkotlin/Unit;
               // ed: areturn
               // ee: invokestatic com/tpln/core/utils/logrecord/LogRecordUtil.access$getLock$p ()Ljava/util/concurrent/Semaphore;
               // f1: invokevirtual java/util/concurrent/Semaphore.release ()V
               // f4: aload 1
               // f5: athrow
               // f6: new java/lang/IllegalStateException
               // f9: dup
               // fa: ldc "call to 'resume' before 'invoke' with coroutine"
               // fc: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
               // ff: athrow
            }
         },
         3,
         null
      );
   }
}
