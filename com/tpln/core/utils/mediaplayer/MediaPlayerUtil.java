package com.tpln.core.utils.mediaplayer

import android.content.res.AssetFileDescriptor
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.media.MediaPlayer.OnBufferingUpdateListener
import android.media.MediaPlayer.OnCompletionListener
import android.media.MediaPlayer.OnErrorListener
import android.media.MediaPlayer.OnPreparedListener
import android.os.Environment
import android.os.Build.VERSION
import android.text.TextUtils
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.timing.TimingObserver
import java.io.File
import java.io.FileInputStream
import java.util.UUID
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics

class MediaPlayerUtil(autoStart: Boolean,
      prepared: () -> Unit,
      progress: (Int, Int) -> Unit,
      bufferingUpdate: (Int, Int?) -> Unit,
      completion: () -> Unit,
      error: (MediaPlayer?, Int, Int) -> Unit
   ) :
   OnBufferingUpdateListener,
   OnPreparedListener,
   OnCompletionListener,
   OnErrorListener {
   private final val TIME_KEY: String
   public final val autoStart: Boolean
   public final val bufferingUpdate: (Int, Int?) -> Unit
   public final val completion: () -> Unit
   public final val error: (MediaPlayer?, Int, Int) -> Unit
   private final var isPrepared: Boolean
   private final var mPlayUrl: String?
   private final var mediaPlayer: MediaPlayer?
   public final val prepared: () -> Unit
   public final val progress: (Int, Int) -> Unit
   private final val timingObserver: TimingObserver

   fun MediaPlayerUtil() {
      this(false, null, null, null, null, null, 63, null);
   }

   init {
      Intrinsics.g(var2, "prepared");
      Intrinsics.g(var3, "progress");
      Intrinsics.g(var4, "bufferingUpdate");
      Intrinsics.g(var5, "completion");
      Intrinsics.g(var6, "error");
      super();
      this.autoStart = var1;
      this.prepared = var2;
      this.progress = var3;
      this.bufferingUpdate = var4;
      this.completion = var5;
      this.error = var6;
      var var7: java.lang.String = UUID.randomUUID().toString();
      Intrinsics.f(var7, "randomUUID().toString()");
      this.TIME_KEY = var7;
      var var8: TimingObserver = new TimingObserver();
      var8.spaceTime(500L);
      this.timingObserver = var8;
      var var9: MediaPlayer = new MediaPlayer();
      this.mediaPlayer = var9;
      if (var9 != null) {
         var9.setAudioStreamType(3);
      }

      if (this.mediaPlayer != null) {
         this.mediaPlayer.setOnBufferingUpdateListener(this);
      }

      if (this.mediaPlayer != null) {
         this.mediaPlayer.setOnPreparedListener(this);
      }

      if (this.mediaPlayer != null) {
         this.mediaPlayer.setOnCompletionListener(this);
      }

      if (this.mediaPlayer != null) {
         this.mediaPlayer.setOnErrorListener(this);
      }
   }

   public fun destroy() {
      this.timingObserver.removeObserver(this.TIME_KEY);
      if (this.isPrepared && this.mediaPlayer != null) {
         this.mediaPlayer.stop();
      }

      this.isPrepared = false;
      if (this.mediaPlayer != null) {
         this.mediaPlayer.release();
      }

      this.mediaPlayer = null;
   }

   public fun getCurrentPosition(): Int {
      var var1: Int;
      if (this.mediaPlayer != null) {
         var1 = this.mediaPlayer.getCurrentPosition();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public fun getDuration(): Int {
      var var1: Int = 0;
      if (this.isPrepared) {
         var1 = 0;
         if (this.mediaPlayer != null) {
            var1 = this.mediaPlayer.getDuration();
         }
      }

      return var1;
   }

   public fun isPlaying(): Boolean {
      var var1: Boolean = false;

      var var3: MediaPlayer;
      try {
         if (!this.isPrepared) {
            return var1;
         }

         var3 = this.mediaPlayer;
      } catch (IllegalStateException var5) {
         return false;
      }

      if (var3 == null) {
         return false;
      } else {
         try {
            return var3.isPlaying();
         } catch (IllegalStateException var4) {
            return false;
         }
      }
   }

   public open fun onBufferingUpdate(mp: MediaPlayer?, percent: Int) {
      if (this.isPrepared) {
         var var4: Int;
         if (var1 != null) {
            var4 = var1.getDuration();
         } else {
            var4 = null;
         }

         this.bufferingUpdate.invoke(var2, var4);
      }
   }

   public open fun onCompletion(mp: MediaPlayer?) {
      this.completion.invoke();
   }

   public open fun onError(mp: MediaPlayer?, what: Int, extra: Int): Boolean {
      this.error.invoke(var1, var2, var3);
      return false;
   }

   public open fun onPrepared(mp: MediaPlayer?) {
      this.isPrepared = true;
      this.prepared.invoke();
      if (this.autoStart) {
         this.playOrContinue();
      }
   }

   public fun pause() {
      var var10000: IllegalStateException;
      label47: {
         var var7: MediaPlayer;
         try {
            new TimingObserver().removeObserver(this.getClass().getSimpleName());
            var7 = this.mediaPlayer;
         } catch (IllegalStateException var6) {
            var10000 = var6;
            break label47;
         }

         var var1: Boolean;
         label40: {
            var1 = true;
            if (var7 != null) {
               try {
                  if (var7.isPlaying()) {
                     break label40;
                  }
               } catch (IllegalStateException var5) {
                  var10000 = var5;
                  break label47;
               }
            }

            var1 = false;
         }

         if (!var1) {
            return;
         }

         try {
            var7 = this.mediaPlayer;
         } catch (IllegalStateException var4) {
            var10000 = var4;
            break label47;
         }

         if (var7 == null) {
            return;
         }

         try {
            var7.pause();
            return;
         } catch (IllegalStateException var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }

   public fun playAssetFileDescriptor(assetFileDescriptor: AssetFileDescriptor?) {
      if (var1 == null) {
         var var16: java.lang.String = MediaPlayerUtil.class.getSimpleName();
         Intrinsics.f(var16, "this.javaClass.simpleName");
         L.el(var16, "播放的本地文件对象为空");
      } else {
         var var10000: Exception;
         label92: {
            var var3: MediaPlayer;
            try {
               var3 = this.mediaPlayer;
            } catch (Exception var13) {
               var10000 = var13;
               break label92;
            }

            var var2: Boolean;
            label82: {
               var2 = true;
               if (var3 != null) {
                  try {
                     if (var3.isPlaying()) {
                        break label82;
                     }
                  } catch (Exception var12) {
                     var10000 = var12;
                     break label92;
                  }
               }

               var2 = false;
            }

            if (var2) {
               try {
                  var3 = this.mediaPlayer;
               } catch (Exception var11) {
                  var10000 = var11;
                  break label92;
               }

               if (var3 != null) {
                  try {
                     var3.stop();
                  } catch (Exception var10) {
                     var10000 = var10;
                     break label92;
                  }
               }
            }

            try {
               var3 = this.mediaPlayer;
            } catch (Exception var9) {
               var10000 = var9;
               break label92;
            }

            if (var3 != null) {
               try {
                  var3.reset();
               } catch (Exception var8) {
                  var10000 = var8;
                  break label92;
               }
            }

            try {
               var3 = this.mediaPlayer;
            } catch (Exception var7) {
               var10000 = var7;
               break label92;
            }

            if (var3 != null) {
               try {
                  var3.setDataSource(var1.getFileDescriptor(), var1.getStartOffset(), var1.getLength());
               } catch (Exception var6) {
                  var10000 = var6;
                  break label92;
               }
            }

            try {
               var14 = this.mediaPlayer;
            } catch (Exception var5) {
               var10000 = var5;
               break label92;
            }

            if (var14 == null) {
               return;
            }

            try {
               var14.prepareAsync();
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
      }
   }

   public fun playOrContinue() {
      var var10000: Exception;
      label28: {
         var var6: MediaPlayer;
         try {
            if (!this.isPrepared) {
               return;
            }

            this.timingObserver.addObserver(this.TIME_KEY, new Function0<Unit>(this) {
               final MediaPlayerUtil this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final void invoke() {
                  if (this.this$0.isPlaying() && MediaPlayerUtil.access$isPrepared$p(this.this$0)) {
                     var var3: MediaPlayer = MediaPlayerUtil.access$getMediaPlayer$p(this.this$0);
                     var var2: Int = 0;
                     var var1: Int;
                     if (var3 != null) {
                        var1 = var3.getCurrentPosition();
                     } else {
                        var1 = 0;
                     }

                     var3 = MediaPlayerUtil.access$getMediaPlayer$p(this.this$0);
                     if (var3 != null) {
                        var2 = var3.getDuration();
                     }

                     if (var2 > 0) {
                        this.this$0.getProgress().invoke(var1, var2);
                     }
                  }
               }
            });
            var6 = this.mediaPlayer;
         } catch (Exception var5) {
            var10000 = var5;
            break label28;
         }

         if (var6 == null) {
            return;
         }

         try {
            var6.start();
            return;
         } catch (Exception var4) {
            var10000 = var4;
         }
      }

      var10000.printStackTrace();
   }

   public fun playOrPause() {
      if (this.isPrepared) {
         try {
            if (this.isPlaying()) {
               this.pause();
            } else {
               this.playOrContinue();
            }
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      } else {
         this.playUrl(this.mPlayUrl);
      }
   }

   public fun playUrl(url: String?) {
      if (TextUtils.isEmpty(var1)) {
         var1 = MediaPlayerUtil.class.getSimpleName();
         Intrinsics.f(var1, "this.javaClass.simpleName");
         L.el(var1, "播放的地址为空");
      } else {
         this.mPlayUrl = var1;

         var var10000: Exception;
         label271: {
            var var6: java.lang.String;
            try {
               var6 = this.mPlayUrl;
            } catch (Exception var33) {
               var10000 = var33;
               break label271;
            }

            var var2: Boolean;
            label262: {
               label261: {
                  if (var6 != null) {
                     try {
                        if (StringsKt.K(var6, "http", false, 2, null)) {
                           break label261;
                        }
                     } catch (Exception var38) {
                        var10000 = var38;
                        break label271;
                     }
                  }

                  var2 = false;
                  break label262;
               }

               var2 = true;
            }

            label254:
            if (var2) {
               try {
                  var41 = this.mediaPlayer;
               } catch (Exception var16) {
                  var10000 = var16;
                  break label254;
               }

               label170: {
                  label169: {
                     if (var41 != null) {
                        try {
                           if (var41.isPlaying()) {
                              break label169;
                           }
                        } catch (Exception var15) {
                           var10000 = var15;
                           break label254;
                        }
                     }

                     var2 = false;
                     break label170;
                  }

                  var2 = true;
               }

               if (var2) {
                  try {
                     var42 = this.mediaPlayer;
                  } catch (Exception var14) {
                     var10000 = var14;
                     break label254;
                  }

                  if (var42 != null) {
                     try {
                        var42.stop();
                     } catch (Exception var13) {
                        var10000 = var13;
                        break label254;
                     }
                  }
               }

               try {
                  var43 = this.mediaPlayer;
               } catch (Exception var12) {
                  var10000 = var12;
                  break label254;
               }

               if (var43 != null) {
                  try {
                     var43.reset();
                  } catch (Exception var11) {
                     var10000 = var11;
                     break label254;
                  }
               }

               try {
                  var44 = this.mediaPlayer;
               } catch (Exception var10) {
                  var10000 = var10;
                  break label254;
               }

               if (var44 == null) {
                  return;
               }

               try {
                  var44.setDataSource(this.mPlayUrl);
                  var44.prepareAsync();
                  return;
               } catch (Exception var9) {
                  var10000 = var9;
               }
            } else {
               label276: {
                  var var7: java.lang.String;
                  try {
                     var7 = this.mPlayUrl;
                  } catch (Exception var32) {
                     var10000 = var32;
                     break label276;
                  }

                  label251: {
                     label250: {
                        if (var7 != null) {
                           try {
                              var6 = Environment.getExternalStorageDirectory().getAbsolutePath();
                              Intrinsics.f(var6, "getExternalStorageDirectory().absolutePath");
                              if (StringsKt.P(var7, var6, false, 2, null)) {
                                 break label250;
                              }
                           } catch (Exception var37) {
                              var10000 = var37;
                              break label276;
                           }
                        }

                        var2 = false;
                        break label251;
                     }

                     var2 = true;
                  }

                  if (!var2) {
                     try {
                        var6 = this.mPlayUrl;
                     } catch (Exception var31) {
                        var10000 = var31;
                        break label276;
                     }

                     label240: {
                        label239: {
                           if (var6 != null) {
                              try {
                                 var7 = Environment.getDataDirectory().getAbsolutePath();
                                 Intrinsics.f(var7, "getDataDirectory().absolutePath");
                                 if (StringsKt.P(var6, var7, false, 2, null)) {
                                    break label239;
                                 }
                              } catch (Exception var36) {
                                 var10000 = var36;
                                 break label276;
                              }
                           }

                           var2 = false;
                           break label240;
                        }

                        var2 = true;
                     }

                     if (!var2) {
                        try {
                           var6 = this.mPlayUrl;
                        } catch (Exception var22) {
                           var10000 = var22;
                           break label276;
                        }

                        if (var6 == null) {
                           return;
                        }

                        try {
                           var63 = AppManagerKt.getApplication();
                        } catch (Exception var21) {
                           var10000 = var21;
                           break label276;
                        }

                        var var40: AssetFileDescriptor = null;
                        if (var63 != null) {
                           try {
                              var64 = var63.getResources();
                           } catch (Exception var20) {
                              var10000 = var20;
                              break label276;
                           }

                           var40 = null;
                           if (var64 != null) {
                              try {
                                 var65 = var64.getAssets();
                              } catch (Exception var19) {
                                 var10000 = var19;
                                 break label276;
                              }

                              var40 = null;
                              if (var65 != null) {
                                 try {
                                    var40 = var65.openFd(var6);
                                 } catch (Exception var18) {
                                    var10000 = var18;
                                    break label276;
                                 }
                              }
                           }
                        }

                        try {
                           this.playAssetFileDescriptor(var40);
                           return;
                        } catch (Exception var17) {
                           var10000 = var17;
                           break label276;
                        }
                     }
                  }

                  var var51: MediaPlayer;
                  try {
                     var51 = this.mediaPlayer;
                  } catch (Exception var30) {
                     var10000 = var30;
                     break label276;
                  }

                  label231: {
                     label230: {
                        if (var51 != null) {
                           try {
                              if (var51.isPlaying()) {
                                 break label230;
                              }
                           } catch (Exception var35) {
                              var10000 = var35;
                              break label276;
                           }
                        }

                        var2 = false;
                        break label231;
                     }

                     var2 = true;
                  }

                  if (var2) {
                     try {
                        var51 = this.mediaPlayer;
                     } catch (Exception var29) {
                        var10000 = var29;
                        break label276;
                     }

                     if (var51 != null) {
                        try {
                           var51.stop();
                        } catch (Exception var28) {
                           var10000 = var28;
                           break label276;
                        }
                     }
                  }

                  try {
                     var51 = this.mediaPlayer;
                  } catch (Exception var27) {
                     var10000 = var27;
                     break label276;
                  }

                  if (var51 != null) {
                     try {
                        var51.reset();
                     } catch (Exception var26) {
                        var10000 = var26;
                        break label276;
                     }
                  }

                  var var8: MediaPlayer;
                  try {
                     var8 = this.mediaPlayer;
                  } catch (Exception var25) {
                     var10000 = var25;
                     break label276;
                  }

                  if (var8 == null) {
                     return;
                  }

                  try {
                     var62 = new File;
                     var6 = this.mPlayUrl;
                  } catch (Exception var24) {
                     var10000 = var24;
                     break label276;
                  }

                  var var54: java.lang.String = var6;
                  if (var6 == null) {
                     var54 = "";
                  }

                  try {
                     var62./* $VF: Unable to resugar constructor */<init>(var54);
                     if (var62.exists()) {
                        var8.setDataSource(new FileInputStream(var62).getFD());
                        var8.prepareAsync();
                        return;
                     }
                  } catch (Exception var34) {
                     var10000 = var34;
                     break label276;
                  }

                  try {
                     var var55: java.lang.String = var8.getClass().getSimpleName();
                     Intrinsics.f(var55, "this.javaClass.simpleName");
                     var var59: StringBuilder = new StringBuilder();
                     var59.append("播放的本地文件不存在= ");
                     var59.append(var1);
                     L.el(var55, var59.toString());
                     return;
                  } catch (Exception var23) {
                     var10000 = var23;
                  }
               }
            }
         }

         var10000.printStackTrace();
      }
   }

   public fun reset(isPlay: Boolean) {
      var var10000: IllegalStateException;
      label73: {
         var var2: MediaPlayer;
         try {
            if (!this.isPrepared) {
               return;
            }

            var2 = this.mediaPlayer;
         } catch (IllegalStateException var10) {
            var10000 = var10;
            break label73;
         }

         if (var2 != null) {
            try {
               var2.pause();
            } catch (IllegalStateException var9) {
               var10000 = var9;
               break label73;
            }
         }

         try {
            var2 = this.mediaPlayer;
         } catch (IllegalStateException var8) {
            var10000 = var8;
            break label73;
         }

         if (var2 != null) {
            try {
               var2.stop();
            } catch (IllegalStateException var7) {
               var10000 = var7;
               break label73;
            }
         }

         try {
            var2 = this.mediaPlayer;
         } catch (IllegalStateException var6) {
            var10000 = var6;
            break label73;
         }

         if (var2 != null) {
            try {
               var2.reset();
            } catch (IllegalStateException var5) {
               var10000 = var5;
               break label73;
            }
         }

         if (!var1) {
            return;
         }

         try {
            var2 = this.mediaPlayer;
         } catch (IllegalStateException var4) {
            var10000 = var4;
            break label73;
         }

         if (var2 == null) {
            return;
         }

         try {
            var2.start();
            return;
         } catch (IllegalStateException var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }

   public fun setPlayUrl(url: String?) {
      this.mPlayUrl = var1;
      this.isPrepared = false;
   }

   public fun setPlaybackSpeed(speed: Float): Boolean {
      if (this.isPrepared && this.mediaPlayer != null) {
         var var10000: Exception;
         label42: {
            var var3: MediaPlayer;
            var var7: PlaybackParams;
            label36: {
               try {
                  if (VERSION.SDK_INT >= 23) {
                     var7 = new PlaybackParams();
                     var7.setSpeed(var1);
                     var3 = this.mediaPlayer;
                     break label36;
                  }
               } catch (Exception var6) {
                  var10000 = var6;
                  break label42;
               }

               try {
                  var var2: java.lang.String = this.getClass().getSimpleName();
                  Intrinsics.f(var2, "this.javaClass.simpleName");
                  L.el(var2, "该设备不支持调整播放速度");
                  return false;
               } catch (Exception var5) {
                  var10000 = var5;
                  break label42;
               }
            }

            if (var3 != null) {
               try {
                  var3.setPlaybackParams(var7);
               } catch (Exception var4) {
                  var10000 = var4;
                  break label42;
               }
            }

            return true;
         }

         var10000.printStackTrace();
      }

      return false;
   }
}
