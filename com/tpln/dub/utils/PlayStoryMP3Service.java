package com.tpln.dub.utils

import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.media.MediaPlayer.OnBufferingUpdateListener
import android.media.MediaPlayer.OnCompletionListener
import android.media.MediaPlayer.OnErrorListener
import android.media.MediaPlayer.OnPreparedListener
import android.os.Binder
import android.os.Handler
import android.os.IBinder
import java.util.Timer
import s.h.e.l.l.C

class PlayStoryMP3Service : Service {
   private final var mBinder: com.tpln.dub.utils.PlayStoryMP3Service.MyBinder?

   @JvmStatic
   fun {
      C.i(67108923);
   }


   public open fun onBind(intent: Intent?): IBinder? {
      return null;
   }

   public open fun onCreate() {
   }

   public open fun onDestroy() {
   }

   public open fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
      return 0;
   }

   class MyBinder : Binder, OnBufferingUpdateListener, OnPreparedListener, OnCompletionListener, OnErrorListener {
      public final var educationOpinionID: String
         internal set
      public final var handleProgress: Handler
         internal set
      public final val isPlaying: Boolean
         public final get() {
            return false;
         }

      private final var isPrepared: Boolean
      private final var listener: com.tpln.dub.utils.PlayStoryMP3Service.OnProgressListener?
      private final var mTimer: Timer?
      public final var mediaPlayer: MediaPlayer?
         internal set
      public final var mp3Title: String
         internal set
      private final var videoUrl: String?


      private fun downLoadMP3(videoUrl: String?) {
      }

      private fun isIMixexists(url: String?): Boolean {
         return false;
      }

      private fun isMP3exists(url: String?): Boolean {
         return false;
      }

      private fun startListenProgress() {
      }

      public fun cancelListener() {
      }

      public fun destroy() {
      }

      public fun init() {
      }

      public open fun onBufferingUpdate(mp: MediaPlayer, percent: Int) {
      }

      public open fun onCompletion(arg0: MediaPlayer) {
      }

      public open fun onError(mp: MediaPlayer, what: Int, extra: Int): Boolean {
         return false;
      }

      public open fun onPrepared(mp: MediaPlayer) {
      }

      public fun pause() {
      }

      public fun play() {
      }

      public fun playUrl(videoUrl: String?) {
      }

      public fun reset() {
      }

      public fun seekTo(position: Int) {
      }

      public fun seekToByMsec(msec: Int) {
      }

      public fun setOnProgressListener(listener: com.tpln.dub.utils.PlayStoryMP3Service.OnProgressListener?) {
      }

      public fun stopListenProgress() {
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
