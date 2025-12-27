package com.tpln.dailystory.serivce

import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.media.MediaPlayer.OnBufferingUpdateListener
import android.media.MediaPlayer.OnCompletionListener
import android.media.MediaPlayer.OnErrorListener
import android.media.MediaPlayer.OnPreparedListener
import android.net.Uri
import android.os.Binder
import android.os.Handler
import android.os.IBinder
import com.tpln.core.utils.BugReportUtilsKt
import com.tpln.core.utils.CustomBizException
import com.tpln.core.utils.L
import com.tpln.dailystory.StoryConstantKt
import com.tpln.dailystory.provider.TransferSkipProvider
import java.io.File
import java.util.Timer
import java.util.TimerTask
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import s.h.e.l.l.C

class PlayStoryMP3Service : Service {
   private final var mBinder: com.tpln.dailystory.serivce.PlayStoryMP3Service.MyBinder? = new PlayStoryMP3Service.MyBinder(this)
   private final val transferProvider: TransferSkipProvider? by LazyKt.b(<unrepresentable>.INSTANCE)
      private final get() {
         return this.transferProvider$delegate.getValue() as TransferSkipProvider;
      }


   @JvmStatic
   fun {
      C.i(67108922);
   }


   public open fun onBind(intent: Intent): IBinder? {
      Intrinsics.g(var1, "intent");
      return this.mBinder;
   }

   public open fun onCreate() {
   }

   public open fun onDestroy() {
      super.onDestroy();
      var var1: java.lang.String = PlayStoryMP3Service.class.getSimpleName();
      Intrinsics.f(var1, "this.javaClass.simpleName");
      L.il(var1, "PlayStoryMP3Service destroy");
      var var2: PlayStoryMP3Service.MyBinder = this.mBinder;
      if (this.mBinder != null) {
         this.mBinder.destroy();
         var2.cancelListener();
         var2.stopListenProgress();
      }

      if (this.mBinder != null) {
         this.mBinder.destroy();
      }

      this.mBinder = null;
   }

   public open fun onStartCommand(intent: Intent, flags: Int, startId: Int): Int {
      Intrinsics.g(var1, "intent");
      return super.onStartCommand(var1, var2, var3);
   }

   inner class MyBinder : Binder, OnBufferingUpdateListener, OnPreparedListener, OnCompletionListener, OnErrorListener {
      PlayStoryMP3Service this$0;

      public final var educationOpinionID: String
         internal set
      public final var handleProgress: Handler
         internal set
      public final val isPlaying: Boolean
         public final get() {
            var var3: Boolean;
            label37: {
               var var10000: Exception;
               label32: {
                  var var4: MediaPlayer;
                  try {
                     var4 = this.mediaPlayer;
                  } catch (Exception var7) {
                     var10000 = var7;
                     break label32;
                  }

                  if (var4 == null) {
                     return false;
                  }

                  try {
                     var3 = var4.isPlaying();
                     break label37;
                  } catch (Exception var6) {
                     var10000 = var6;
                  }
               }

               var var5: StringBuilder = new StringBuilder();
               var5.append("获取故事播放状态 error: ");
               var5.append(var10000.getMessage());
               BugReportUtilsKt.reportException$default("UNK003", var5.toString(), null, new CustomBizException(null, 1, null), 4, null);
               return false;
            }

            var var1: Boolean = false;
            if (var3) {
               var1 = true;
            }

            return var1;
         }

      private final var isPrepared: Boolean
      private final var listener: com.tpln.dailystory.serivce.PlayStoryMP3Service.OnProgressListener?
      private final var mDownLoadListener: DownLoadListener?
      private final var mTimer: Timer?
      public final var mediaPlayer: MediaPlayer?
         private set
      public final var mp3Title: String
         internal set
      private final var videoUrl: String?


      private fun downLoadMP3(videoUrl: String?) {
         if (this.mDownLoadListener != null) {
            this.mDownLoadListener.onStart();
         }

         var var3: TransferSkipProvider = PlayStoryMP3Service.access$getTransferProvider(this.this$0);
         if (var3 != null) {
            var3.downLoadMP3(var1, new Function1<java.lang.Boolean, Unit>(this) {
               final PlayStoryMP3Service.MyBinder this$0;

               public final void invoke(boolean var1) {
               }
            });
         }
      }

      private fun init() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/tpln/dailystory/serivce/PlayStoryMP3Service$MyBinder.mediaPlayer Landroid/media/MediaPlayer;
         // 04: astore 1
         // 05: aload 1
         // 06: ifnull 11
         // 09: aload 1
         // 0a: invokevirtual android/media/MediaPlayer.stop ()V
         // 0d: aload 1
         // 0e: invokevirtual android/media/MediaPlayer.release ()V
         // 11: aload 0
         // 12: bipush 0
         // 13: putfield com/tpln/dailystory/serivce/PlayStoryMP3Service$MyBinder.isPrepared Z
         // 16: new android/media/MediaPlayer
         // 19: astore 1
         // 1a: aload 1
         // 1b: invokespecial android/media/MediaPlayer.<init> ()V
         // 1e: new android/media/AudioAttributes$Builder
         // 21: astore 2
         // 22: aload 2
         // 23: invokespecial android/media/AudioAttributes$Builder.<init> ()V
         // 26: aload 1
         // 27: aload 2
         // 28: bipush 1
         // 29: invokevirtual android/media/AudioAttributes$Builder.setUsage (I)Landroid/media/AudioAttributes$Builder;
         // 2c: bipush 2
         // 2d: invokevirtual android/media/AudioAttributes$Builder.setContentType (I)Landroid/media/AudioAttributes$Builder;
         // 30: invokevirtual android/media/AudioAttributes$Builder.build ()Landroid/media/AudioAttributes;
         // 33: invokevirtual android/media/MediaPlayer.setAudioAttributes (Landroid/media/AudioAttributes;)V
         // 36: aload 1
         // 37: aload 0
         // 38: invokevirtual android/media/MediaPlayer.setOnBufferingUpdateListener (Landroid/media/MediaPlayer$OnBufferingUpdateListener;)V
         // 3b: aload 1
         // 3c: aload 0
         // 3d: invokevirtual android/media/MediaPlayer.setOnPreparedListener (Landroid/media/MediaPlayer$OnPreparedListener;)V
         // 40: aload 1
         // 41: aload 0
         // 42: invokevirtual android/media/MediaPlayer.setOnCompletionListener (Landroid/media/MediaPlayer$OnCompletionListener;)V
         // 45: aload 1
         // 46: aload 0
         // 47: invokevirtual android/media/MediaPlayer.setOnErrorListener (Landroid/media/MediaPlayer$OnErrorListener;)V
         // 4a: aload 0
         // 4b: aload 1
         // 4c: putfield com/tpln/dailystory/serivce/PlayStoryMP3Service$MyBinder.mediaPlayer Landroid/media/MediaPlayer;
         // 4f: goto 78
         // 52: astore 1
         // 53: goto 7d
         // 56: astore 2
         // 57: new java/lang/StringBuilder
         // 5a: astore 1
         // 5b: aload 1
         // 5c: invokespecial java/lang/StringBuilder.<init> ()V
         // 5f: aload 1
         // 60: ldc "error"
         // 62: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 65: pop
         // 66: aload 1
         // 67: aload 2
         // 68: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // 6b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 6e: pop
         // 6f: ldc "mediaPlayer"
         // 71: aload 1
         // 72: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 75: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
         // 78: aload 0
         // 79: invokespecial com/tpln/dailystory/serivce/PlayStoryMP3Service$MyBinder.startListenProgress ()V
         // 7c: return
         // 7d: aload 0
         // 7e: invokespecial com/tpln/dailystory/serivce/PlayStoryMP3Service$MyBinder.startListenProgress ()V
         // 81: aload 1
         // 82: athrow
      }

      private fun isIMixexists(url: String?): Boolean {
         var var2: java.lang.String = Uri.parse(var1).getLastPathSegment();
         var var3: StringBuilder = new StringBuilder();
         var3.append(StoryConstantKt.getGLocalDataMix());
         var3.append(var2);
         return new File(var3.toString()).exists();
      }

      private fun isMP3exists(url: String?): Boolean {
         var var2: java.lang.String = Uri.parse(var1).getLastPathSegment();
         var var3: StringBuilder = new StringBuilder();
         var3.append(StoryConstantKt.getGLocalReadStoryMp3DataPath());
         var3.append(var2);
         return new File(var3.toString()).exists();
      }

      private fun startListenProgress() {
         if (this.mTimer == null) {
            var var1: Timer = new Timer();
            var1.schedule(new TimerTask(this) {
               final PlayStoryMP3Service.MyBinder this$0;

               @Override
               public void run() {
               }
            }, 0L, 1000L);
            this.mTimer = var1;
         }
      }

      public fun cancelListener() {
         this.listener = null;
      }

      public fun destroy() {
         var var10000: Exception;
         label30: {
            var var1: MediaPlayer;
            try {
               var1 = this.mediaPlayer;
            } catch (Exception var5) {
               var10000 = var5;
               break label30;
            }

            if (var1 != null) {
               try {
                  var1.stop();
                  var1.release();
               } catch (Exception var4) {
                  var10000 = var4;
                  break label30;
               }
            }

            try {
               this.mediaPlayer = null;
               this.isPrepared = false;
               this.mp3Title = "";
               this.educationOpinionID = "-1";
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var var6: StringBuilder = new StringBuilder();
         var6.append("story destroy error: ");
         var6.append(var10000.getMessage());
         BugReportUtilsKt.reportException$default("UNK003", var6.toString(), null, new CustomBizException(null, 1, null), 4, null);
      }

      public open fun onBufferingUpdate(mp: MediaPlayer, percent: Int) {
         Intrinsics.g(var1, "mp");
         L.el("mediaPlayer", "onBufferingUpdate");
         if (this.listener != null && this.isPrepared && this.listener != null) {
            this.listener.onBufferingUpdate(var2, var1.getDuration());
         }
      }

      public open fun onCompletion(arg0: MediaPlayer) {
         Intrinsics.g(var1, "arg0");
         L.el("mediaPlayer", "onCompletion");
         if (this.listener != null) {
            this.listener.onCompletion();
         }
      }

      public open fun onError(mp: MediaPlayer, what: Int, extra: Int): Boolean {
         Intrinsics.g(var1, "mp");
         if (this.listener != null) {
            this.listener.onError(var1, var2, var3);
         }

         return false;
      }

      public open fun onPrepared(mp: MediaPlayer) {
         Intrinsics.g(var1, "mp");
         L.el("mediaPlayer", "onPrepared");

         var var10000: Exception;
         label28: {
            try {
               this.isPrepared = true;
               var5 = this.listener;
            } catch (Exception var4) {
               var10000 = var4;
               break label28;
            }

            if (var5 == null) {
               return;
            }

            try {
               var5.onPrepared();
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var var2: StringBuilder = new StringBuilder();
         var2.append("story onPrepared error");
         var2.append(var10000.getMessage());
         BugReportUtilsKt.reportException$default("UNK003", var2.toString(), null, new CustomBizException(null, 1, null), 4, null);
      }

      public fun pause() {
         var var10000: Exception;
         label25: {
            var var1: MediaPlayer;
            try {
               var1 = this.mediaPlayer;
            } catch (Exception var4) {
               var10000 = var4;
               break label25;
            }

            if (var1 == null) {
               return;
            }

            try {
               var1.pause();
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var var5: StringBuilder = new StringBuilder();
         var5.append("story pause error: ");
         var5.append(var10000.getMessage());
         BugReportUtilsKt.reportException$default("UNK003", var5.toString(), null, new CustomBizException(null, 1, null), 4, null);
      }

      public fun play() {
         var var10000: Exception;
         label25: {
            var var1: MediaPlayer;
            try {
               var1 = this.mediaPlayer;
            } catch (Exception var4) {
               var10000 = var4;
               break label25;
            }

            if (var1 == null) {
               return;
            }

            try {
               var1.start();
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var var2: StringBuilder = new StringBuilder();
         var2.append("story start error");
         var2.append(var10000.getMessage());
         BugReportUtilsKt.reportException$default("UNK003", var2.toString(), null, new CustomBizException(null, 1, null), 4, null);
      }

      public fun playUrl(videoUrl: String?) {
         var var10000: Exception;
         label85: {
            var var2: MediaPlayer;
            try {
               this.init();
               var2 = this.mediaPlayer;
            } catch (Exception var12) {
               var10000 = var12;
               break label85;
            }

            if (var2 == null) {
               return;
            }

            try {
               if (var2.isPlaying()) {
                  var2.stop();
               }
            } catch (Exception var11) {
               var10000 = var11;
               break label85;
            }

            label86: {
               var var3: java.lang.String;
               try {
                  var2.reset();
                  this.videoUrl = var1;
                  var3 = Uri.parse(var1).getLastPathSegment();
                  if (this.isMP3exists(var1)) {
                     var var15: StringBuilder = new StringBuilder();
                     var15.append(StoryConstantKt.getGLocalReadStoryMp3DataPath());
                     var15.append(var3);
                     var2.setDataSource(var15.toString());
                     var16 = this.listener;
                     break label86;
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  break label85;
               }

               label66: {
                  try {
                     if (this.isIMixexists(var1)) {
                        var var13: StringBuilder = new StringBuilder();
                        var13.append(StoryConstantKt.getGLocalDataMix());
                        var13.append(var3);
                        var2.setDataSource(var13.toString());
                        var14 = this.listener;
                        break label66;
                     }
                  } catch (Exception var9) {
                     var10000 = var9;
                     break label85;
                  }

                  try {
                     this.downLoadMP3(var1);
                     return;
                  } catch (Exception var8) {
                     var10000 = var8;
                     break label85;
                  }
               }

               if (var14 != null) {
                  try {
                     var14.onBufferingUpdate(100, 0);
                  } catch (Exception var7) {
                     var10000 = var7;
                     break label85;
                  }
               }

               try {
                  var2.prepareAsync();
                  return;
               } catch (Exception var6) {
                  var10000 = var6;
                  break label85;
               }
            }

            if (var16 != null) {
               try {
                  var16.onBufferingUpdate(100, 0);
               } catch (Exception var5) {
                  var10000 = var5;
                  break label85;
               }
            }

            try {
               var2.prepareAsync();
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var var17: StringBuilder = new StringBuilder();
         var17.append("story playUrl error: ");
         var17.append(var10000.getMessage());
         BugReportUtilsKt.reportException$default("UNK003", var17.toString(), null, new CustomBizException(null, 1, null), 4, null);
      }

      public fun reset() {
         var var10000: Exception;
         label25: {
            var var1: java.lang.String;
            try {
               var1 = this.videoUrl;
            } catch (Exception var4) {
               var10000 = var4;
               break label25;
            }

            if (var1 == null) {
               return;
            }

            try {
               this.playUrl(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var var2: StringBuilder = new StringBuilder();
         var2.append("story reset error: ");
         var2.append(var10000.getMessage());
         BugReportUtilsKt.reportException$default("UNK003", var2.toString(), null, new CustomBizException(null, 1, null), 4, null);
      }

      public fun seekTo(position: Int) {
         var var10000: Exception;
         label39: {
            var var2: MediaPlayer;
            try {
               var2 = this.mediaPlayer;
            } catch (Exception var6) {
               var10000 = var6;
               break label39;
            }

            if (var2 == null) {
               return;
            }

            label31: {
               try {
                  if (this.isPrepared) {
                     break label31;
                  }
               } catch (Exception var5) {
                  var10000 = var5;
                  break label39;
               }

               var2 = null;
            }

            if (var2 == null) {
               return;
            }

            try {
               var2.seekTo(var2.getDuration() * var1 / 100);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var var3: StringBuilder = new StringBuilder();
         var3.append("story seekTo error: ");
         var3.append(var10000.getMessage());
         BugReportUtilsKt.reportException$default("UNK003", var3.toString(), null, new CustomBizException(null, 1, null), 4, null);
      }

      public fun seekToByMsec(msec: Int) {
         var var10000: Exception;
         label39: {
            var var2: MediaPlayer;
            try {
               var2 = this.mediaPlayer;
            } catch (Exception var6) {
               var10000 = var6;
               break label39;
            }

            if (var2 == null) {
               return;
            }

            label31: {
               try {
                  if (this.isPrepared) {
                     break label31;
                  }
               } catch (Exception var5) {
                  var10000 = var5;
                  break label39;
               }

               var2 = null;
            }

            if (var2 == null) {
               return;
            }

            try {
               var2.seekTo(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var var3: StringBuilder = new StringBuilder();
         var3.append("story seekToByMsec error: ");
         var3.append(var10000.getMessage());
         BugReportUtilsKt.reportException$default("UNK003", var3.toString(), null, new CustomBizException(null, 1, null), 4, null);
      }

      public fun setDownloadListener(listener: DownLoadListener) {
         Intrinsics.g(var1, "listener");
         this.mDownLoadListener = var1;
      }

      public fun setOnProgressListener(listener: com.tpln.dailystory.serivce.PlayStoryMP3Service.OnProgressListener?) {
         this.listener = var1;
      }

      public fun stopListenProgress() {
         if (this.mTimer != null) {
            this.mTimer.cancel();
         }

         this.mTimer = null;
      }
   }

   interface OnProgressListener {
      public abstract fun onBufferingUpdate(percent: Int, duration: Int) {
      }

      public abstract fun onCompletion() {
      }

      public abstract fun onError(mp: MediaPlayer?, what: Int, extra: Int) {
      }

      public abstract fun onPrepared() {
      }

      public abstract fun onProgress(currentPosition: Int, duration: Int) {
      }
   }
}
