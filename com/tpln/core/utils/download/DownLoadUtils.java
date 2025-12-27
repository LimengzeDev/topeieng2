package com.tpln.core.utils.download

import android.app.Application
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.text.TextUtils
import com.liulishuo.okdownload.DownloadTask
import com.liulishuo.okdownload.SpeedCalculator
import com.liulishuo.okdownload.StatusUtil
import com.liulishuo.okdownload.DownloadTask.Builder
import com.liulishuo.okdownload.StatusUtil.Status
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo
import com.liulishuo.okdownload.core.cause.EndCause
import com.liulishuo.okdownload.core.listener.assist.Listener4SpeedAssistExtend.Listener4SpeedModel
import com.liulishuo.okdownload.kotlin.DownloadTaskExtensionKt
import com.tpln.core.R
import com.tpln.core.exts.CollectionExtsKt
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.ResourceUtils
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.io.UnsupportedEncodingException
import java.net.HttpURLConnection
import java.net.URL
import java.nio.charset.Charset
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.util.ArrayList
import java.util.Objects
import java.util.concurrent.ConcurrentHashMap
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Ref.LongRef
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.MainCoroutineDispatcher
import kotlinx.coroutines.sync.Mutex
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class DownLoadUtils {
   private final val connectionCount: Int
   private final val mCountDown: ConcurrentHashMap<String, DownloadCountDownEntity> = new ConcurrentHashMap()
   private final val mDownloadTasks: MutableList<DownloadEntity>
   private final val mScope: CoroutineScope
   private final val mutex: Mutex
   private final var onDownLoadListener: OnDownLoadListener?
   private final val tag: String = "DownLoadUtils_TAG"
   private final var tryCount: Int


   private fun cancelTime(md5: String) {
      var var2: DownloadCountDownEntity = this.mCountDown.get(var1);
      if (var2 != null) {
         var var3: CountDownTimer = var2.getCountDownTimer();
         if (var3 != null) {
            var3.cancel();
         }

         var2.setCountDownTimer(null);
      }

      this.mCountDown.remove(var1);
   }

   private fun checkDownloadCompletedAndCallback(downloadEntity: DownloadEntity) {
      synchronized (this){} // $VF: monitorenter 

      label61: {
         var var10000: java.lang.Throwable;
         label65: {
            var var2: Boolean;
            try {
               var2 = var1.isHasBeenCallback();
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label65;
            }

            if (var2) {
               // $VF: monitorexit
               return;
            }

            label66: {
               label67: {
                  var var4: OnDownLoadV0Listener;
                  try {
                     var1.setCurrentState(DownloadState.DONE);
                     if (var1.getDownLoadListener() !is OnDownLoadV0Listener) {
                        break label67;
                     }

                     var4 = var1.getDownLoadListener() as OnDownLoadV0Listener;
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break label65;
                  }

                  if (var4 != null) {
                     try {
                        var4.completed(new DownloadInfo(var1.getMd5(), var1.getDirPath().getAbsolutePath(), var1.getUrl(), var1.getTask().y()));
                     } catch (java.lang.Throwable var9) {
                        var10000 = var9;
                        break label65;
                     }
                  }

                  try {
                     var var63: StringBuilder = new StringBuilder();
                     var63.append("okd 下载完成，触发 completed 回调 absolutePath:");
                     var63.append(var1.getDirPath().getAbsolutePath());
                     var63.append("; url:");
                     var63.append(var1.getUrl());
                     this.le(var63.toString());
                     break label66;
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label65;
                  }
               }

               var var64: OnDownLoadListener;
               try {
                  this.le("okd 下载完成，触发 completed 回调");
                  var64 = var1.getDownLoadListener();
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label65;
               }

               if (var64 != null) {
                  try {
                     var64.completed();
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break label65;
                  }
               }
            }

            label38:
            try {
               var1.setHasBeenCallback(true);
               CollectionExtsKt.removeWith(this.mDownloadTasks, new Function1<DownloadEntity, java.lang.Boolean>(var1) {
                  final DownloadEntity $downloadEntity;

                  {
                     super(1);
                     this.$downloadEntity = var1;
                  }

                  @NotNull
                  public final java.lang.Boolean invoke(@NotNull DownloadEntity var1) {
                     Intrinsics.g(var1, "entity");
                     if (Intrinsics.b(var1.getMd5(), this.$downloadEntity.getMd5()) || var1.getCurrentState() === DownloadState.DONE) {
                        var1.getTask().h();
                     }

                     var var2: Boolean;
                     if (!Intrinsics.b(var1.getMd5(), this.$downloadEntity.getMd5()) && var1.getCurrentState() != DownloadState.DONE) {
                        var2 = false;
                     } else {
                        var2 = true;
                     }

                     return var2;
                  }
               });
               break label61;
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label38;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }

   private suspend fun download(downloadBuilder: DownloadBuilder) {
      label1111: {
         if (var2 is <unrepresentable>) {
            var var5: <unrepresentable> = var2 as <unrepresentable>;
            if (((var2 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               var5.label = (var2 as <unrepresentable>).label + Integer.MIN_VALUE;
               var16888 = var5;
               break label1111;
            }
         }

         var16888 = new ContinuationImpl(this, var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            int label;
            Object result;
            final DownLoadUtils this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return DownLoadUtils.access$download(this.this$0, null, this);
            }
         };
      }

      label1105: {
         var var10000: java.lang.Throwable;
         var var16905: Any;
         label1104: {
            label1103: {
               label1114: {
                  var var6: DownloadBuilder;
                  label1115: {
                     var var7: DownLoadUtils;
                     var var12: DownloadEntity;
                     label1100: {
                        var var8: DownLoadUtils;
                        var var9: DownloadBuilder;
                        var var10: java.util.Iterator;
                        var var11: DownloadEntity;
                        var var13: Int;
                        var var15: Any;
                        var var16934: Any;
                        label73344: {
                           var16934 = ((<unrepresentable>)var16888).result;
                           var15 = IntrinsicsKt.d();
                           if (((<unrepresentable>)var16888).label != 0) {
                              if (((<unrepresentable>)var16888).label != 1) {
                                 if (((<unrepresentable>)var16888).label != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 var var16912: DownloadEntity = ((<unrepresentable>)var16888).L$7 as DownloadEntity;
                                 var10 = ((<unrepresentable>)var16888).L$6 as java.util.Iterator;
                                 var11 = ((<unrepresentable>)var16888).L$5 as DownloadEntity;
                                 var12 = ((<unrepresentable>)var16888).L$4 as DownloadEntity;
                                 var13 = ((<unrepresentable>)var16888).L$3 as Integer;
                                 var var16882: Mutex = ((<unrepresentable>)var16888).L$2 as Mutex;
                                 var9 = ((<unrepresentable>)var16888).L$1 as DownloadBuilder;
                                 var8 = ((<unrepresentable>)var16888).L$0 as DownLoadUtils;
                                 var16905 = var16882;

                                 try {
                                    ResultKt.b(var16934);
                                 } catch (java.lang.Throwable var45) {
                                    var10000 = var45;
                                    break label1104;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16912.setCurrentState(DownloadState.PAUSE);
                                 } catch (java.lang.Throwable var140) {
                                    var10000 = var140;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16883 = new Builder;
                                 } catch (java.lang.Throwable var141) {
                                    var10000 = var141;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16883./* $VF: Unable to resugar constructor */<init>(var16912.getUrl(), var16912.getDirPath());
                                 } catch (java.lang.Throwable var142) {
                                    var10000 = var142;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16883.d(var16912.getFilename());
                                 } catch (java.lang.Throwable var143) {
                                    var10000 = var143;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16883.e(500);
                                 } catch (java.lang.Throwable var144) {
                                    var10000 = var144;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16883.f(false);
                                 } catch (java.lang.Throwable var145) {
                                    var10000 = var145;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16883.c(var8.connectionCount);
                                 } catch (java.lang.Throwable var146) {
                                    var10000 = var146;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16883.b(true);
                                 } catch (java.lang.Throwable var147) {
                                    var10000 = var147;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16884 = var16883.a();
                                 } catch (java.lang.Throwable var148) {
                                    var10000 = var148;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16884.I(var9.getTag());
                                 } catch (java.lang.Throwable var149) {
                                    var10000 = var149;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    ;
                                 } catch (java.lang.Throwable var150) {
                                    var10000 = var150;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    Intrinsics.f(var16884, "Builder(it.url, it.dirPa…                        }");
                                 } catch (java.lang.Throwable var151) {
                                    var10000 = var151;
                                    break label1103;
                                 }

                                 var16905 = var16888;

                                 try {
                                    var16912.setTask(var16884);
                                 } catch (java.lang.Throwable var152) {
                                    var10000 = var152;
                                    break label1103;
                                 }

                                 var var16909: Any;
                                 var16934 = var16909;
                                 var16881 = var16888;
                                 break label73344;
                              }

                              var16881 = ((<unrepresentable>)var16888).L$2 as Mutex;
                              var6 = ((<unrepresentable>)var16888).L$1 as DownloadBuilder;
                              var7 = ((<unrepresentable>)var16888).L$0 as DownLoadUtils;
                              ResultKt.b(var16934);
                           } else {
                              ResultKt.b(var16934);
                              var16905 = this.mutex;
                              ((<unrepresentable>)var16888).L$0 = this;
                              var6 = var1;
                              ((<unrepresentable>)var16888).L$1 = var1;
                              ((<unrepresentable>)var16888).L$2 = var16905;
                              ((<unrepresentable>)var16888).label = 1;
                              if (var16905.lock(null, (Continuation)var16888) === var15) {
                                 return var15;
                              }

                              var16881 = var16905;
                              var7 = this;
                           }

                           var16905 = var16881;

                           try {
                              if (TextUtils.isEmpty(var6.getUrl())) {
                                 break label1115;
                              }
                           } catch (java.lang.Throwable var136) {
                              var10000 = var136;
                              break label1104;
                           }

                           var16905 = var16881;

                           label1118: {
                              try {
                                 if (StringsKt.K(var6.getUrl(), "http://", false, 2, null)) {
                                    break label1118;
                                 }
                              } catch (java.lang.Throwable var139) {
                                 var10000 = var139;
                                 break label1104;
                              }

                              var16905 = var16881;

                              try {
                                 if (StringsKt.K(var6.getUrl(), "https://", false, 2, null)) {
                                    break label1118;
                                 }
                              } catch (java.lang.Throwable var138) {
                                 var10000 = var138;
                                 break label1104;
                              }

                              var16905 = var16881;

                              try {
                                 var16889 = var6.getDownLoadListener();
                              } catch (java.lang.Throwable var43) {
                                 var10000 = var43;
                                 break label1104;
                              }

                              if (var16889 != null) {
                                 var16905 = var16881;

                                 try {
                                    var16913 = new Exception;
                                 } catch (java.lang.Throwable var42) {
                                    var10000 = var42;
                                    break label1104;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16915 = new StringBuilder;
                                 } catch (java.lang.Throwable var41) {
                                    var10000 = var41;
                                    break label1104;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16915./* $VF: Unable to resugar constructor */<init>();
                                 } catch (java.lang.Throwable var40) {
                                    var10000 = var40;
                                    break label1104;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16915.append("download url is not http or https \nURL = ");
                                 } catch (java.lang.Throwable var39) {
                                    var10000 = var39;
                                    break label1104;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16915.append(var6.getUrl());
                                 } catch (java.lang.Throwable var38) {
                                    var10000 = var38;
                                    break label1104;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16913./* $VF: Unable to resugar constructor */<init>(var16915.toString());
                                 } catch (java.lang.Throwable var37) {
                                    var10000 = var37;
                                    break label1104;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16889.error(var16913);
                                 } catch (java.lang.Throwable var36) {
                                    var10000 = var36;
                                    break label1104;
                                 }

                                 var16905 = var16881;

                                 try {
                                    ;
                                 } catch (java.lang.Throwable var35) {
                                    var10000 = var35;
                                    break label1104;
                                 }
                              }

                              var16905 = var16881;

                              try {
                                 var16891 = Unit.a;
                              } catch (java.lang.Throwable var18) {
                                 var10000 = var18;
                                 break label1104;
                              }

                              var16881.unlock(null);
                              return var16891;
                           }

                           var16905 = var16881;

                           try {
                              var16924 = var7.md5Url(var6.getUrl());
                           } catch (java.lang.Throwable var76) {
                              var10000 = var76;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16925 = var7.mDownloadTasks;
                           } catch (java.lang.Throwable var75) {
                              var10000 = var75;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16916 = new Function1<DownloadEntity, java.lang.Boolean>() {
                                 final java.lang.String $md5;

                                 {
                                    super(1);
                                    this.$md5 = var1;
                                 }

                                 @NotNull
                                 public final java.lang.Boolean invoke(@NotNull DownloadEntity var1) {
                                    Intrinsics.g(var1, "entity");
                                    return Intrinsics.b(var1.getMd5(), this.$md5);
                                 }
                              };
                           } catch (java.lang.Throwable var74) {
                              var10000 = var74;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16916./* $VF: Unable to resugar constructor */<init>(var16924);
                           } catch (java.lang.Throwable var73) {
                              var10000 = var73;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16917 = CollectionExtsKt.findItem(var16925, var16916);
                           } catch (java.lang.Throwable var72) {
                              var10000 = var72;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var13 = var16917.component1() as Integer;
                           } catch (java.lang.Throwable var71) {
                              var10000 = var71;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var12 = var16917.component2() as DownloadEntity;
                           } catch (java.lang.Throwable var70) {
                              var10000 = var70;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16926 = new StringBuilder;
                           } catch (java.lang.Throwable var69) {
                              var10000 = var69;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16926./* $VF: Unable to resugar constructor */<init>();
                           } catch (java.lang.Throwable var68) {
                              var10000 = var68;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16926.append("下载地址 == ");
                           } catch (java.lang.Throwable var67) {
                              var10000 = var67;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16926.append(var6.getUrl());
                           } catch (java.lang.Throwable var66) {
                              var10000 = var66;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16926.append(" \n下载状态：");
                           } catch (java.lang.Throwable var65) {
                              var10000 = var65;
                              break label1104;
                           }

                           var var16918: DownloadState;
                           if (var12 != null) {
                              var16905 = var16881;

                              try {
                                 var16918 = var12.getCurrentState();
                              } catch (java.lang.Throwable var64) {
                                 var10000 = var64;
                                 break label1104;
                              }
                           } else {
                              var16918 = null;
                           }

                           var16905 = var16881;

                           try {
                              var16926.append(var16918);
                           } catch (java.lang.Throwable var63) {
                              var10000 = var63;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16926.append(" \ntask：");
                           } catch (java.lang.Throwable var62) {
                              var10000 = var62;
                              break label1104;
                           }

                           var var16919: DownloadTask;
                           if (var12 != null) {
                              var16905 = var16881;

                              try {
                                 var16919 = var12.getTask();
                              } catch (java.lang.Throwable var61) {
                                 var10000 = var61;
                                 break label1104;
                              }
                           } else {
                              var16919 = null;
                           }

                           var16905 = var16881;

                           try {
                              var16926.append(var16919);
                           } catch (java.lang.Throwable var60) {
                              var10000 = var60;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var7.ld(var16926.toString());
                           } catch (java.lang.Throwable var59) {
                              var10000 = var59;
                              break label1104;
                           }

                           var var16920: DownloadState;
                           if (var12 != null) {
                              var16905 = var16881;

                              try {
                                 var16920 = var12.getCurrentState();
                              } catch (java.lang.Throwable var58) {
                                 var10000 = var58;
                                 break label1104;
                              }
                           } else {
                              var16920 = null;
                           }

                           var16905 = var16881;

                           try {
                              if (var16920 === DownloadState.DONE) {
                                 break label1100;
                              }
                           } catch (java.lang.Throwable var137) {
                              var10000 = var137;
                              break label1104;
                           }

                           var var16921: DownloadState;
                           if (var12 != null) {
                              var16905 = var16881;

                              try {
                                 var16921 = var12.getCurrentState();
                              } catch (java.lang.Throwable var57) {
                                 var10000 = var57;
                                 break label1104;
                              }
                           } else {
                              var16921 = null;
                           }

                           var16905 = var16881;

                           label1121: {
                              try {
                                 if (var16921 === DownloadState.DOING) {
                                    break label1121;
                                 }
                              } catch (java.lang.Throwable var78) {
                                 var10000 = var78;
                                 break label1104;
                              }

                              var16905 = var16881;

                              label1122: {
                                 label1123: {
                                    try {
                                       if (TextUtils.isEmpty(var6.getDirPath())) {
                                          break label1123;
                                       }
                                    } catch (java.lang.Throwable var77) {
                                       var10000 = var77;
                                       break label1104;
                                    }

                                    var16905 = var16881;

                                    try {
                                       var16922 = new File;
                                    } catch (java.lang.Throwable var56) {
                                       var10000 = var56;
                                       break label1104;
                                    }

                                    var16905 = var16881;

                                    try {
                                       var16927 = var6.getDirPath();
                                    } catch (java.lang.Throwable var55) {
                                       var10000 = var55;
                                       break label1104;
                                    }

                                    var16905 = var16881;

                                    try {
                                       Intrinsics.d(var16927);
                                    } catch (java.lang.Throwable var54) {
                                       var10000 = var54;
                                       break label1104;
                                    }

                                    var16905 = var16881;

                                    try {
                                       var16922./* $VF: Unable to resugar constructor */<init>(var16927);
                                       break label1122;
                                    } catch (java.lang.Throwable var53) {
                                       var10000 = var53;
                                       break label1104;
                                    }
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16923 = AppManagerKt.getApplication();
                                 } catch (java.lang.Throwable var52) {
                                    var10000 = var52;
                                    break label1104;
                                 }

                                 if (var16923 != null) {
                                    var16905 = var16881;

                                    try {
                                       var16922 = var16923.getExternalFilesDir("download");
                                    } catch (java.lang.Throwable var51) {
                                       var10000 = var51;
                                       break label1104;
                                    }
                                 } else {
                                    var16922 = null;
                                 }
                              }

                              if (var16922 != null) {
                                 var16905 = var16881;

                                 var var4: Boolean;
                                 label988: {
                                    label1125: {
                                       try {
                                          if (!(var7.mDownloadTasks.isEmpty() xor true)) {
                                             break label1125;
                                          }
                                       } catch (java.lang.Throwable var135) {
                                          var10000 = var135;
                                          break label1104;
                                       }

                                       var16905 = var16881;

                                       try {
                                          var16930 = var7.mDownloadTasks;
                                       } catch (java.lang.Throwable var50) {
                                          var10000 = var50;
                                          break label1104;
                                       }

                                       var16905 = var16881;

                                       try {
                                          var16928 = new ArrayList;
                                       } catch (java.lang.Throwable var49) {
                                          var10000 = var49;
                                          break label1104;
                                       }

                                       var16905 = var16881;

                                       try {
                                          var16928./* $VF: Unable to resugar constructor */<init>(CollectionsKt.v(var16930, 10));
                                       } catch (java.lang.Throwable var48) {
                                          var10000 = var48;
                                          break label1104;
                                       }

                                       var16905 = var16881;

                                       try {
                                          var16931 = var16930.iterator();
                                       } catch (java.lang.Throwable var47) {
                                          var10000 = var47;
                                          break label1104;
                                       }

                                       var var16903: Boolean = false;

                                       while (true) {
                                          var16905 = var16881;
                                          var4 = var16903;

                                          try {
                                             if (!var16931.hasNext()) {
                                                break label988;
                                             }
                                          } catch (java.lang.Throwable var134) {
                                             var10000 = var134;
                                             break label1104;
                                          }

                                          var16905 = var16881;

                                          try {
                                             var16935 = (var16931.next() as DownloadEntity).getUrl();
                                          } catch (java.lang.Throwable var46) {
                                             var10000 = var46;
                                             break label1104;
                                          }

                                          var16905 = var16881;

                                          label927: {
                                             try {
                                                if (!Intrinsics.b(var16935, var6.getUrl())) {
                                                   break label927;
                                                }
                                             } catch (java.lang.Throwable var127) {
                                                var10000 = var127;
                                                break label1103;
                                             }

                                             var16903 = true;
                                          }

                                          var16905 = var16881;

                                          try {
                                             var16928.add(Unit.a);
                                          } catch (java.lang.Throwable var126) {
                                             var10000 = var126;
                                             break label1103;
                                          }
                                       }
                                    }

                                    var4 = false;
                                 }

                                 if (var4) {
                                    var16905 = var16881;

                                    try {
                                       var7.ld("下载拦截--4--下载队列中已存在该任务重新启动");
                                    } catch (java.lang.Throwable var125) {
                                       var10000 = var125;
                                       break label1103;
                                    }

                                    if (var13 != null) {
                                       var16905 = var16881;

                                       var var16904: Int;
                                       try {
                                          var16904 = var13.intValue();
                                       } catch (java.lang.Throwable var124) {
                                          var10000 = var124;
                                          break label1103;
                                       }

                                       if (var12 != null) {
                                          var16905 = var16881;

                                          label1130: {
                                             try {
                                                if (var12.getCurrentState() === DownloadState.DOING) {
                                                   break label1130;
                                                }
                                             } catch (java.lang.Throwable var130) {
                                                var10000 = var130;
                                                break label1103;
                                             }

                                             var16905 = var16881;

                                             try {
                                                var7.mDownloadTasks.remove(var16904);
                                             } catch (java.lang.Throwable var123) {
                                                var10000 = var123;
                                                break label1103;
                                             }

                                             var16905 = var16881;

                                             try {
                                                var7.mDownloadTasks.add(0, var12);
                                             } catch (java.lang.Throwable var122) {
                                                var10000 = var122;
                                                break label1103;
                                             }
                                          }

                                          var16893 = var16881;

                                          try {
                                             execute$default(var7, var12, false, 2, null);
                                          } catch (java.lang.Throwable var129) {
                                             var10000 = var129;
                                             break label1114;
                                          }

                                          var16905 = var16881;

                                          try {
                                             ;
                                          } catch (java.lang.Throwable var79) {
                                             var10000 = var79;
                                             break label1103;
                                          }
                                       }
                                    }

                                    var16905 = var16881;

                                    try {
                                       var16896 = Unit.a;
                                    } catch (java.lang.Throwable var22) {
                                       var10000 = var22;
                                       break label1103;
                                    }

                                    var16881.unlock(null);
                                    return var16896;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16929 = var6.getUrl();
                                 } catch (java.lang.Throwable var121) {
                                    var10000 = var121;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16936 = var6.getDownLoadListener();
                                 } catch (java.lang.Throwable var120) {
                                    var10000 = var120;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16932 = new Builder;
                                 } catch (java.lang.Throwable var119) {
                                    var10000 = var119;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16932./* $VF: Unable to resugar constructor */<init>(var6.getUrl(), var16922);
                                 } catch (java.lang.Throwable var118) {
                                    var10000 = var118;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16932.e(500);
                                 } catch (java.lang.Throwable var117) {
                                    var10000 = var117;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16932.c(var7.connectionCount);
                                 } catch (java.lang.Throwable var116) {
                                    var10000 = var116;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16932.f(false);
                                 } catch (java.lang.Throwable var115) {
                                    var10000 = var115;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 var var16: DownloadTask;
                                 try {
                                    var16 = var16932.a();
                                 } catch (java.lang.Throwable var114) {
                                    var10000 = var114;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16.I(var6.getTag());
                                 } catch (java.lang.Throwable var113) {
                                    var10000 = var113;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var11 = new DownloadEntity;
                                 } catch (java.lang.Throwable var112) {
                                    var10000 = var112;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    Intrinsics.f(var16, "apply {\n                …tag\n                    }");
                                 } catch (java.lang.Throwable var111) {
                                    var10000 = var111;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var11./* $VF: Unable to resugar constructor */<init>(
                                       var16929, var16922, null, 0, var16924, var16, null, false, false, var16936, 0L, 0, 0L, 0L, 0, 32204, null
                                    );
                                 } catch (java.lang.Throwable var110) {
                                    var10000 = var110;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var10 = var7.mDownloadTasks.iterator();
                                 } catch (java.lang.Throwable var109) {
                                    var10000 = var109;
                                    break label1103;
                                 }

                                 var9 = var6;
                                 var8 = var7;
                                 var16934 = var16888;
                                 break label73344;
                              }

                              var16905 = var16881;

                              label1124: {
                                 try {
                                    if (!var6.isShowTips()) {
                                       break label1124;
                                    }
                                 } catch (java.lang.Throwable var26) {
                                    var10000 = var26;
                                    break label1104;
                                 }

                                 var16905 = var16881;

                                 try {
                                    UIExtsKt.globalToast$default(R.string.download_check_path_error, 0, 2, null);
                                 } catch (java.lang.Throwable var25) {
                                    var10000 = var25;
                                    break label1104;
                                 }
                              }

                              var16905 = var16881;

                              try {
                                 var7.ld("下载拦截--3--下载过程中文件存储路径异常");
                              } catch (java.lang.Throwable var24) {
                                 var10000 = var24;
                                 break label1104;
                              }

                              var16905 = var16881;

                              try {
                                 var16892 = Unit.a;
                              } catch (java.lang.Throwable var21) {
                                 var10000 = var21;
                                 break label1104;
                              }

                              var16881.unlock(null);
                              return var16892;
                           }

                           var16905 = var16881;

                           try {
                              var7.ld("下载拦截--2--正在下载中");
                           } catch (java.lang.Throwable var27) {
                              var10000 = var27;
                              break label1104;
                           }

                           var16905 = var16881;

                           try {
                              var16897 = Unit.a;
                           } catch (java.lang.Throwable var20) {
                              var10000 = var20;
                              break label1104;
                           }

                           var16881.unlock(null);
                           return var16897;
                        }

                        while (true) {
                           while (true) {
                              while (true) {
                                 var16905 = var16881;

                                 label73340: {
                                    try {
                                       if (var10.hasNext()) {
                                          break label73340;
                                       }
                                    } catch (java.lang.Throwable var131) {
                                       var10000 = var131;
                                       break label1103;
                                    }

                                    label936:
                                    if (var13 != null && var12 != null) {
                                       var16905 = var16881;

                                       try {
                                          if (var12.getCurrentState() === DownloadState.DOING) {
                                             break label936;
                                          }
                                       } catch (java.lang.Throwable var128) {
                                          var10000 = var128;
                                          break label1103;
                                       }

                                       var16905 = var16881;

                                       try {
                                          var8.mDownloadTasks.remove(var13.intValue());
                                       } catch (java.lang.Throwable var82) {
                                          var10000 = var82;
                                          break label1103;
                                       }

                                       var16905 = var16881;

                                       try {
                                          var8.mDownloadTasks.add(0, var11);
                                       } catch (java.lang.Throwable var81) {
                                          var10000 = var81;
                                          break label1103;
                                       }
                                    } else {
                                       var16905 = var16881;

                                       try {
                                          var8.mDownloadTasks.add(0, var11);
                                       } catch (java.lang.Throwable var80) {
                                          var10000 = var80;
                                          break label1103;
                                       }
                                    }

                                    var16893 = var16881;

                                    try {
                                       execute$default(var8, var11, false, 2, null);
                                    } catch (java.lang.Throwable var44) {
                                       var10000 = var44;
                                       break label1114;
                                    }

                                    var16893 = var16881;

                                    try {
                                       var16905 = Unit.a;
                                    } catch (java.lang.Throwable var23) {
                                       var10000 = var23;
                                       break label1114;
                                    }

                                    var16881.unlock(null);
                                    return var16905;
                                 }

                                 var16905 = var16881;

                                 try {
                                    var16914 = var10.next() as DownloadEntity;
                                 } catch (java.lang.Throwable var108) {
                                    var10000 = var108;
                                    break label1103;
                                 }

                                 var16905 = var16881;

                                 try {
                                    if (var16914.getCurrentState() === DownloadState.DOING) {
                                       break;
                                    }
                                 } catch (java.lang.Throwable var132) {
                                    var10000 = var132;
                                    break label1103;
                                 }
                              }

                              var16905 = var16881;

                              try {
                                 if (var16914.getLevel() <= 2) {
                                    continue;
                                 }
                              } catch (java.lang.Throwable var133) {
                                 var10000 = var133;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 var8.le("暂停优先级低的并重置状态");
                              } catch (java.lang.Throwable var107) {
                                 var10000 = var107;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 var16914.getTask().h();
                              } catch (java.lang.Throwable var106) {
                                 var10000 = var106;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 ((<unrepresentable>)var16934).L$0 = var8;
                              } catch (java.lang.Throwable var105) {
                                 var10000 = var105;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 ((<unrepresentable>)var16934).L$1 = var9;
                              } catch (java.lang.Throwable var104) {
                                 var10000 = var104;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 ((<unrepresentable>)var16934).L$2 = var16881;
                              } catch (java.lang.Throwable var103) {
                                 var10000 = var103;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 ((<unrepresentable>)var16934).L$3 = var13;
                              } catch (java.lang.Throwable var102) {
                                 var10000 = var102;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 ((<unrepresentable>)var16934).L$4 = var12;
                              } catch (java.lang.Throwable var101) {
                                 var10000 = var101;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 ((<unrepresentable>)var16934).L$5 = var11;
                              } catch (java.lang.Throwable var100) {
                                 var10000 = var100;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 ((<unrepresentable>)var16934).L$6 = var10;
                              } catch (java.lang.Throwable var99) {
                                 var10000 = var99;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 ((<unrepresentable>)var16934).L$7 = var16914;
                              } catch (java.lang.Throwable var98) {
                                 var10000 = var98;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 ((<unrepresentable>)var16934).label = 2;
                              } catch (java.lang.Throwable var97) {
                                 var10000 = var97;
                                 break label1103;
                              }

                              var16905 = var16881;

                              try {
                                 if (DelayKt.a(30L, (Continuation)var16934) === var15) {
                                    return var15;
                                 }
                                 break;
                              } catch (java.lang.Throwable var96) {
                                 var10000 = var96;
                                 break label1103;
                              }
                           }

                           var16905 = var16881;

                           try {
                              var16914.setCurrentState(DownloadState.PAUSE);
                           } catch (java.lang.Throwable var95) {
                              var10000 = var95;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16885 = new Builder;
                           } catch (java.lang.Throwable var94) {
                              var10000 = var94;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16885./* $VF: Unable to resugar constructor */<init>(var16914.getUrl(), var16914.getDirPath());
                           } catch (java.lang.Throwable var93) {
                              var10000 = var93;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16885.d(var16914.getFilename());
                           } catch (java.lang.Throwable var92) {
                              var10000 = var92;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16885.e(500);
                           } catch (java.lang.Throwable var91) {
                              var10000 = var91;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16885.f(false);
                           } catch (java.lang.Throwable var90) {
                              var10000 = var90;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16885.c(var8.connectionCount);
                           } catch (java.lang.Throwable var89) {
                              var10000 = var89;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16885.b(true);
                           } catch (java.lang.Throwable var88) {
                              var10000 = var88;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16886 = var16885.a();
                           } catch (java.lang.Throwable var87) {
                              var10000 = var87;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16886.I(var9.getTag());
                           } catch (java.lang.Throwable var86) {
                              var10000 = var86;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              ;
                           } catch (java.lang.Throwable var85) {
                              var10000 = var85;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              Intrinsics.f(var16886, "Builder(it.url, it.dirPa…                        }");
                           } catch (java.lang.Throwable var84) {
                              var10000 = var84;
                              break label1103;
                           }

                           var16905 = var16881;

                           try {
                              var16914.setTask(var16886);
                           } catch (java.lang.Throwable var83) {
                              var10000 = var83;
                              break label1103;
                           }

                           var16934 = var16934;
                           var16881 = var16881;
                        }
                     }

                     var16905 = var16881;

                     try {
                        var7.ld("下载拦截--1--已完成");
                     } catch (java.lang.Throwable var34) {
                        var10000 = var34;
                        break label1104;
                     }

                     var16905 = var16881;

                     try {
                        var7.checkDownloadCompletedAndCallback(var12);
                     } catch (java.lang.Throwable var33) {
                        var10000 = var33;
                        break label1104;
                     }

                     var16905 = var16881;

                     try {
                        var16898 = Unit.a;
                     } catch (java.lang.Throwable var19) {
                        var10000 = var19;
                        break label1104;
                     }

                     var16881.unlock(null);
                     return var16898;
                  }

                  var16905 = var16881;

                  try {
                     var16899 = var6.getDownLoadListener();
                  } catch (java.lang.Throwable var32) {
                     var10000 = var32;
                     break label1104;
                  }

                  if (var16899 != null) {
                     var16905 = var16881;

                     try {
                        var16911 = new Exception;
                     } catch (java.lang.Throwable var31) {
                        var10000 = var31;
                        break label1104;
                     }

                     var16905 = var16881;

                     try {
                        var16911./* $VF: Unable to resugar constructor */<init>("download url is null");
                     } catch (java.lang.Throwable var30) {
                        var10000 = var30;
                        break label1104;
                     }

                     var16905 = var16881;

                     try {
                        var16899.error(var16911);
                     } catch (java.lang.Throwable var29) {
                        var10000 = var29;
                        break label1104;
                     }

                     var16905 = var16881;

                     try {
                        ;
                     } catch (java.lang.Throwable var28) {
                        var10000 = var28;
                        break label1104;
                     }
                  }

                  var16905 = var16881;

                  try {
                     var16901 = Unit.a;
                  } catch (java.lang.Throwable var17) {
                     var10000 = var17;
                     break label1104;
                  }

                  var16881.unlock(null);
                  return var16901;
               }

               var16887 = var10000;
               break label1105;
            }

            var16887 = var10000;
            var16893 = var16905;
            break label1105;
         }

         var16887 = var10000;
         var16893 = var16905;
      }

      var16893.unlock(null);
      throw var16887;
   }

   private fun execute(downloadEntity: DownloadEntity, isCountDown: Boolean) {
      synchronized (this){} // $VF: monitorenter 

      label66: {
         var var10000: java.lang.Throwable;
         label70: {
            var var4: Boolean;
            var var8: LongRef;
            var var9: LongRef;
            var var11: DownloadInfo;
            var var59: ObjectRef;
            try {
               var var7: StringBuilder = new StringBuilder();
               var7.append("okd 开始执行下载 ");
               var7.append(var1.getUrl());
               var7.append(" ---execute");
               this.le(var7.toString());
               var8 = new LongRef();
               var9 = new LongRef();
               var59 = new ObjectRef();
               var11 = new DownloadInfo(var1.getMd5(), var1.getDirPath().getAbsolutePath(), var1.getUrl(), var1.getTask().y());
               var4 = this.mDownloadTasks.isEmpty();
            } catch (java.lang.Throwable var20) {
               var10000 = var20;
               break label70;
            }

            var var3: Boolean = true;
            if (!(var4 xor true)) {
               break label66;
            }

            label71: {
               var var5: Long;
               try {
                  if (StatusUtil.a(var1.getTask()) === Status.COMPLETED) {
                     break label71;
                  }

                  var5 = var8.element;
               } catch (java.lang.Throwable var19) {
                  var10000 = var19;
                  break label70;
               }

               label54: {
                  if (1L <= var5) {
                     try {
                        if (var5 <= var9.element) {
                           break label54;
                        }
                     } catch (java.lang.Throwable var18) {
                        var10000 = var18;
                        break label70;
                     }
                  }

                  var3 = false;
               }

               if (!var3) {
                  try {
                     var var10: StringBuilder = new StringBuilder();
                     var10.append("okd 开始下载---- ");
                     var10.append(var1.getUrl());
                     this.ld(var10.toString());
                     DownloadTaskExtensionKt.b(
                        var1.getTask(),
                        new Function1<DownloadTask, Unit>(this, var1, var2, var59, var9) {
                           final DownloadEntity $downloadEntity;
                           final boolean $isCountDown;
                           final ObjectRef<CountDownTimer> $progressMonitor;
                           final LongRef $readableOffset;
                           final DownLoadUtils this$0;

                           {
                              super(1);
                              this.this$0 = var1;
                              this.$downloadEntity = var2;
                              this.$isCountDown = var3;
                              this.$progressMonitor = var4;
                              this.$readableOffset = var5;
                           }

                           private static final void invoke$lambda_0/* $VF was: invoke$lambda-0*/(
                              ObjectRef var0, DownloadEntity var1, LongRef var2, DownLoadUtils var3, boolean var4
                           ) {
                              Intrinsics.g(var0, "$progressMonitor");
                              Intrinsics.g(var1, "$downloadEntity");
                              Intrinsics.g(var2, "$readableOffset");
                              Intrinsics.g(var3, "this$0");
                              var var6: CountDownTimer = new CountDownTimer(var1, var2, var3, var4) {
                                 final DownloadEntity $downloadEntity;
                                 final boolean $isCountDown;
                                 final LongRef $readableOffset;
                                 final DownLoadUtils this$0;

                                 {
                                    super(java.lang.Long.MAX_VALUE, 2000L);
                                    this.$downloadEntity = var1;
                                    this.$readableOffset = var2;
                                    this.this$0 = var3;
                                    this.$isCountDown = var4;
                                 }

                                 public void onFinish() {
                                 }

                                 public void onTick(long var1) {
                                    if (this.$downloadEntity.getCurrentState() != DownloadState.DOING) {
                                       this.cancel();
                                    } else if (this.$downloadEntity.getLastProgress() == this.$readableOffset.element) {
                                       DownLoadUtils.access$le(this.this$0, "okd 下载进度2秒内无变化，触发重试逻辑");
                                       if (this.$downloadEntity.getNoProgressRetryCount() < 3) {
                                          this.$downloadEntity.setNoProgressRetryCount(this.$downloadEntity.getNoProgressRetryCount() + 1);
                                          var var8: DownLoadUtils = this.this$0;
                                          var var6: StringBuilder = new StringBuilder();
                                          var6.append("okd 无进度变化，重试次数: ");
                                          var6.append(this.$downloadEntity.getNoProgressRetryCount());
                                          DownLoadUtils.access$le(var8, var6.toString());
                                          this.$downloadEntity.getTask().h();
                                          this.$downloadEntity.setCurrentState(DownloadState.RETRY);
                                          DownLoadUtils.access$execute(this.this$0, this.$downloadEntity, this.$isCountDown);
                                          this.cancel();
                                       } else {
                                          DownLoadUtils.access$le(this.this$0, "okd 无进度变化，重试次数已达上限，停止重试");
                                          var var9: OnDownLoadListener = this.$downloadEntity.getDownLoadListener();
                                          if (var9 != null) {
                                             var9.error(new Exception("下载进度长时间无变化，请检查网络"));
                                          }

                                          this.cancel();
                                       }
                                    } else {
                                       this.$downloadEntity.setLastProgress(this.$readableOffset.element);
                                       this.$downloadEntity.setNoProgressRetryCount(0);
                                    }
                                 }
                              };
                              var0.element = var6;
                              var var5: CountDownTimer = var6;
                              if (var6 != null) {
                                 var5.start();
                              }
                           }

                           public final void invoke(@NotNull DownloadTask var1) {
                              Intrinsics.g(var1, "it");
                              var var2: DownLoadUtils = this.this$0;
                              var var3: StringBuilder = new StringBuilder();
                              var3.append("okd 开始回调-启动handler判断进度有无变化--- ");
                              var3.append(this.$downloadEntity.getUrl());
                              DownLoadUtils.access$ld(var2, var3.toString());
                              new Handler(Looper.getMainLooper())
                                 .postDelayed(new a(this.$progressMonitor, this.$downloadEntity, this.$readableOffset, this.this$0, this.$isCountDown), 2000L);
                              var var4: DownloadEntity = this.$downloadEntity;
                              this.$downloadEntity.setCurrentState(DownloadState.DOING);
                              if (var4.getDownLoadListener() is OnDownLoadV0Listener) {
                                 var var5: OnDownLoadV0Listener = var4.getDownLoadListener() as OnDownLoadV0Listener;
                                 if (var5 != null) {
                                    var5.start(new DownloadInfo(var4.getMd5(), null, var4.getUrl(), var4.getTask().y(), 2, null));
                                 }
                              }

                              if (this.$isCountDown) {
                                 DownLoadUtils.access$startTimer(this.this$0, this.$downloadEntity.getMd5(), this.$downloadEntity.getTimeoutMillis());
                              }
                           }
                        },
                        null,
                        null,
                        new Function4<DownloadTask, BreakpointInfo, java.lang.Boolean, Listener4SpeedModel, Unit>(var8) {
                           final LongRef $totalLength;

                           {
                              super(4);
                              this.$totalLength = var1;
                           }

                           public final void invoke(@NotNull DownloadTask var1, @NotNull BreakpointInfo var2, boolean var3, @NotNull Listener4SpeedModel var4) {
                              Intrinsics.g(var1, "<anonymous parameter 0>");
                              Intrinsics.g(var2, "info");
                              Intrinsics.g(var4, "<anonymous parameter 3>");
                              this.$totalLength.element = var2.j();
                           }
                        },
                        null,
                        new Function3<DownloadTask, java.lang.Long, SpeedCalculator, Unit>(var9, var8, this, var1, var59, var11) {
                           final DownloadEntity $downloadEntity;
                           final DownloadInfo $downloadInfo;
                           final ObjectRef<CountDownTimer> $progressMonitor;
                           final LongRef $readableOffset;
                           final LongRef $totalLength;
                           final DownLoadUtils this$0;

                           {
                              super(3);
                              this.$readableOffset = var1;
                              this.$totalLength = var2;
                              this.this$0 = var3;
                              this.$downloadEntity = var4;
                              this.$progressMonitor = var5;
                              this.$downloadInfo = var6;
                           }

                           public final void invoke(@NotNull DownloadTask var1, long var2, @NotNull SpeedCalculator var4) {
                              Intrinsics.g(var1, "<anonymous parameter 0>");
                              Intrinsics.g(var4, "<anonymous parameter 2>");
                              this.$readableOffset.element = var2;
                              var var6: Int = RangesKt.d((int)((float)var2 * (float)100 / (float)this.$totalLength.element), 100);
                              var var17: DownLoadUtils = this.this$0;
                              var var11: StringBuilder = new StringBuilder();
                              var11.append("okd 下载地址==");
                              var11.append(this.$downloadEntity.getUrl());
                              var11.append(" 当前长度：");
                              var11.append(this.$readableOffset.element);
                              var11.append("  总长度：");
                              var11.append(this.$totalLength.element);
                              var11.append("  进度值：");
                              var11.append(var6);
                              DownLoadUtils.access$le(var17, var11.toString());
                              if (this.$readableOffset.element == this.$totalLength.element && var6 != 100) {
                                 var6 = 100;
                              }

                              var var18: DownloadEntity = this.$downloadEntity;
                              var var12: DownloadInfo = this.$downloadInfo;
                              var var10: OnDownLoadListener = this.$downloadEntity.getDownLoadListener();
                              if (var10 is OnDownLoadV0ListenerImpl) {
                                 var var19: OnDownLoadListener = var18.getDownLoadListener();
                                 Objects.requireNonNull(var19, "null cannot be cast to non-null type com.tpln.core.utils.download.OnDownLoadV0ListenerImpl");
                                 (var19 as OnDownLoadV0ListenerImpl).progress(var6, var12);
                              } else if (var10 is OnDownLoadV0Listener) {
                                 var var13: OnDownLoadListener = var18.getDownLoadListener();
                                 if (var13 != null) {
                                    var13.progress(var6);
                                 }
                              } else if (var10 != null) {
                                 var var14: OnDownLoadListener = var18.getDownLoadListener();
                                 if (var14 != null) {
                                    var14.progress(var6);
                                 }
                              } else {
                                 var var15: OnDownLoadListener = var18.getDownLoadListener();
                                 if (var15 != null) {
                                    var15.progress(var6);
                                 }
                              }

                              var var20: Boolean = false;
                              if (1L <= this.$totalLength.element) {
                                 var20 = false;
                                 if (this.$totalLength.element <= var2) {
                                    var20 = true;
                                 }
                              }

                              if (var20) {
                                 DownLoadUtils.access$le(this.this$0, "okd 检查下载是否完成,下载完成回调");
                                 DownLoadUtils.access$checkDownloadCompletedAndCallback(this.this$0, this.$downloadEntity);
                                 var var16: CountDownTimer = this.$progressMonitor.element as CountDownTimer;
                                 if (this.$progressMonitor.element as CountDownTimer != null) {
                                    var16.cancel();
                                 }
                              }
                           }
                        },
                        null,
                        new Function4<DownloadTask, EndCause, Exception, SpeedCalculator, Unit>(this, var1, var59, var8, var9, var2) {
                           final DownloadEntity $downloadEntity;
                           final boolean $isCountDown;
                           final ObjectRef<CountDownTimer> $progressMonitor;
                           final LongRef $readableOffset;
                           final LongRef $totalLength;
                           final DownLoadUtils this$0;

                           {
                              super(4);
                              this.this$0 = var1;
                              this.$downloadEntity = var2;
                              this.$progressMonitor = var3;
                              this.$totalLength = var4;
                              this.$readableOffset = var5;
                              this.$isCountDown = var6;
                           }

                           public final void invoke(@NotNull DownloadTask var1, @NotNull EndCause var2, @Nullable Exception var3, @NotNull SpeedCalculator var4) {
                              Intrinsics.g(var1, "<anonymous parameter 0>");
                              Intrinsics.g(var2, "cause");
                              Intrinsics.g(var4, "<anonymous parameter 3>");
                              var var18: DownLoadUtils = this.this$0;
                              var var9: StringBuilder = new StringBuilder();
                              var9.append("okd ");
                              var9.append(this.$downloadEntity.getUrl());
                              var9.append("  下载结束----");
                              var9.append(var2);
                              var9.append(' ');
                              var9.append(var3);
                              var9.append(" \t文件状态：");
                              var9.append(this.$downloadEntity.getCurrentState());
                              DownLoadUtils.access$le(var18, var9.toString());
                              var var7: DownloadEntity = this.$downloadEntity;
                              var var6: Boolean = this.$isCountDown;
                              var var19: DownLoadUtils = this.this$0;
                              var var11: DownloadState;
                              if (this.$totalLength.element == this.$readableOffset.element) {
                                 var11 = DownloadState.DONE;
                              } else {
                                 var11 = DownloadState.RETRY;
                              }

                              this.$downloadEntity.setCurrentState(var11);
                              if (var6) {
                                 DownLoadUtils.pauseTask$default(var19, var7.getMd5(), null, 2, null);
                              }

                              var var5: Int = WhenMappings.$EnumSwitchMapping$1[var2.ordinal()];
                              if (var5 != 1) {
                                 if (var5 != 2) {
                                    L.e("okd else ->");
                                    if (WhenMappings.$EnumSwitchMapping$0[var7.getCurrentState().ordinal()] == 1) {
                                       DownLoadUtils.access$checkDownloadCompletedAndCallback(var19, var7);
                                    } else if (!var7.isFromPauseAll()) {
                                       L.e("okd downLoadListener?.onPause()");
                                       var var13: OnDownLoadListener = var7.getDownLoadListener();
                                       if (var13 != null) {
                                          var13.onPause();
                                       }
                                    } else {
                                       if (var7.getCanDownloadCount() == 1) {
                                          var7.setCurrentState(DownloadState.PAUSE);
                                          var var20: OnDownLoadListener = var7.getDownLoadListener();
                                          if (var20 != null) {
                                             var var14: Any = var3;
                                             if (var3 == null) {
                                                var14 = new DownloadException("This is an instantiated exception because realCause was null");
                                             }

                                             var20.error((java.lang.Throwable)var14);
                                          }
                                       }

                                       DownLoadUtils.access$updateReduceTasks(var19, var7.getMd5());
                                    }
                                 } else {
                                    L.e("okd EndCause.CANCELED -> 取消");
                                    if (WhenMappings.$EnumSwitchMapping$0[var7.getCurrentState().ordinal()] == 1) {
                                       DownLoadUtils.access$checkDownloadCompletedAndCallback(var19, var7);
                                    } else if (!var7.isFromPauseAll()) {
                                       var var16: OnDownLoadListener = var7.getDownLoadListener();
                                       if (var16 != null) {
                                          var16.onPause();
                                       }
                                    }
                                 }
                              } else {
                                 CollectionExtsKt.removeWith(
                                    DownLoadUtils.access$getMDownloadTasks$p(var19), new Function1<DownloadEntity, java.lang.Boolean>(var7) {
                                       final DownloadEntity $downloadEntity;

                                       {
                                          super(1);
                                          this.$downloadEntity = var1;
                                       }

                                       @NotNull
                                       public final java.lang.Boolean invoke(@NotNull DownloadEntity var1) {
                                          Intrinsics.g(var1, "entity");
                                          var var2: StringBuilder = new StringBuilder();
                                          var2.append("okd  完成 entity.md5:");
                                          var2.append(var1.getMd5());
                                          var2.append("; downloadEntity.md5:");
                                          var2.append(this.$downloadEntity.getMd5());
                                          L.e(var2.toString());
                                          return Intrinsics.b(var1.getMd5(), this.$downloadEntity.getMd5());
                                       }
                                    }
                                 );
                                 DownLoadUtils.access$checkDownloadCompletedAndCallback(var19, var7);
                              }

                              if (var2 != EndCause.CANCELED && DownLoadUtils.access$getMDownloadTasks$p(var19).isEmpty() xor true) {
                                 DownLoadUtils.access$next(var19);
                              }

                              var var17: CountDownTimer = this.$progressMonitor.element as CountDownTimer;
                              if (this.$progressMonitor.element as CountDownTimer != null) {
                                 var17.cancel();
                              }
                           }
                        },
                        86,
                        null
                     );
                     var1.getTask().I(var1.getMd5());
                     break label66;
                  } catch (java.lang.Throwable var17) {
                     var10000 = var17;
                     break label70;
                  }
               }
            }

            try {
               var var60: StringBuilder = new StringBuilder();
               var60.append("okd ");
               var60.append(var1.getUrl());
               var60.append("  下载任务已经完成不在重复下载，直接回调completed");
               this.le(var60.toString());
               this.checkDownloadCompletedAndCallback(var1);
               var57 = var59.element as CountDownTimer;
            } catch (java.lang.Throwable var16) {
               var10000 = var16;
               break label70;
            }

            if (var57 != null) {
               try {
                  var57.cancel();
               } catch (java.lang.Throwable var15) {
                  var10000 = var15;
                  break label70;
               }
            }

            // $VF: monitorexit
            return;
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }

   private fun ld(message: String) {
      if (AppManagerKt.getDebugConfig()) {
         L.dl(this.tag, var1);
      }
   }

   private fun le(message: String) {
      L.el(this.tag, var1);
   }

   private fun md5Url(string: String): String {
      var var12: ByteArray;
      try {
         var var5: MessageDigest = MessageDigest.getInstance("MD5");
         var var6: Charset = Charset.forName("UTF-8");
         Intrinsics.f(var6, "forName(charsetName)");
         var var9: ByteArray = var1.getBytes(var6);
         Intrinsics.f(var9, "this as java.lang.String).getBytes(charset)");
         var12 = var5.digest(var9);
         Intrinsics.f(var12, "getInstance(\"MD5\").diges…eArray(charset(\"UTF-8\")))");
      } catch (NoSuchAlgorithmException var7) {
         throw new RuntimeException("Huh, MD5 should be supported?", var7);
      } catch (UnsupportedEncodingException var8) {
         throw new RuntimeException("Huh, UTF-8 should be supported?", var8);
      }

      var var10: StringBuilder = new StringBuilder(var12.length * 2);
      var var3: Int = var12.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var var4: Int = var12[var2] and 255;
         if ((var12[var2] and 255) < 16) {
            var10.append(0);
         }

         var10.append(Integer.toHexString(var4));
      }

      var1 = var10.toString();
      Intrinsics.f(var1, "hex.toString()");
      return var1;
   }

   private fun next() {
      this.le("okd 开始执行下一个任务");
      var var3: java.util.Iterator = this.mDownloadTasks.iterator();

      var var1: Boolean;
      var var2: Any;
      do {
         if (!var3.hasNext()) {
            var2 = null;
            break;
         }

         var2 = var3.next();
         if ((var2 as DownloadEntity).getCurrentState() === DownloadState.DOING) {
            var1 = true;
         } else {
            var1 = false;
         }
      } while (!var1);

      if (var2 == null) {
         var3 = this.mDownloadTasks.iterator();

         do {
            if (!var3.hasNext()) {
               var2 = null;
               break;
            }

            var2 = var3.next();
            if ((var2 as DownloadEntity).getCurrentState() != DownloadState.DOING && (var2 as DownloadEntity).getCurrentState() != DownloadState.PAUSE) {
               var1 = true;
            } else {
               var1 = false;
            }
         } while (!var1);

         var2 = var2 as DownloadEntity;
         if (var2 as DownloadEntity != null) {
            execute$default(this, (DownloadEntity)var2, false, 2, null);
         }
      }
   }

   private fun pauseTask(md5: String, state: DownloadState) {
      var var3: StringBuilder = new StringBuilder();
      var3.append("暂停 ");
      var3.append(var1);
      var3.append(" 的下载任务");
      this.ld(var3.toString());
      this.cancelTime(var1);
      var var4: java.util.Iterator = this.mDownloadTasks.iterator();

      while (true) {
         if (var4.hasNext()) {
            var var7: Any = var4.next();
            if (!Intrinsics.b((var7 as DownloadEntity).getMd5(), var1)) {
               continue;
            }

            var5 = var7;
            break;
         }

         var5 = null;
         break;
      }

      var var6: DownloadEntity = var5 as DownloadEntity;
      if (var5 as DownloadEntity != null) {
         var6.getTask().h();
         var6.setCurrentState(var2);
         var6.setNoProgressRetryCount(0);
      }
   }

   private fun startTimer(md5: String, millisInFuture: Long) {
      if (!this.mCountDown.containsKey(var1)) {
         var var4: CountDownTimer = new CountDownTimer(var2, this, var1) {
            final java.lang.String $md5;
            final DownLoadUtils this$0;

            {
               super(var1, 1000L);
               this.this$0 = var3;
               this.$md5 = var4;
            }

            public void onFinish() {
               this.start();
            }

            public void onTick(long var1) {
               if (var1 <= 1000L && DownLoadUtils.access$getMCountDown$p(this.this$0).containsKey(this.$md5)) {
                  var var5: DownloadCountDownEntity = DownLoadUtils.access$getMCountDown$p(this.this$0).get(this.$md5) as DownloadCountDownEntity;
                  if (var5 != null) {
                     var var4: DownLoadUtils = this.this$0;
                     var var3: java.lang.String = this.$md5;
                     if (var5.getCurrent() == var5.getLast()) {
                        var var6: OnDownLoadListener = DownLoadUtils.access$getOnDownLoadListener$p(var4);
                        if (var6 != null) {
                           var6.error(new Exception(ResourceUtils.getString(R.string.download_timeout)));
                        }

                        DownLoadUtils.pauseTask$default(var4, var3, null, 2, null);
                     } else {
                        var5.setLast(var5.getCurrent());
                     }
                  }
               }
            }
         };
         this.mCountDown.put(var1, new DownloadCountDownEntity(0L, 0L, 0L, var4));
         var4.start();
      }
   }

   private fun updateReduceTasks(md5: String) {
      var var6: java.util.Iterator = this.mDownloadTasks.iterator();

      var var4: Any;
      do {
         if (!var6.hasNext()) {
            var4 = null;
            break;
         }

         var4 = (DownloadEntity)var6.next();
      } while (!Intrinsics.b(var4.getMd5(), var1));

      var var8: DownloadEntity = var4;
      var4 = null;
      if (var8 != null) {
         var8.setCanDownloadCount(var8.getCanDownloadCount() - 1);
         var4 = var8;
      }

      var var2: Int;
      if (var4 != null) {
         var2 = var4.getCanDownloadCount();
      } else {
         var2 = 0;
      }

      if (var2 <= 0) {
         CollectionExtsKt.removeWith(this.mDownloadTasks, new Function1<DownloadEntity, java.lang.Boolean>(var1) {
            final java.lang.String $md5;

            {
               super(1);
               this.$md5 = var1;
            }

            @NotNull
            public final java.lang.Boolean invoke(@NotNull DownloadEntity var1) {
               Intrinsics.g(var1, "entity");
               return Intrinsics.b(var1.getMd5(), this.$md5);
            }
         });
      }
   }

   public fun downLoadFile(url: String?, path: String?, isShowTips: Boolean) {
      BuildersKt.d(
         this.mScope,
         null,
         null,
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, var2, var3, null) {
            final boolean $isShowTips;
            final java.lang.String $path;
            final java.lang.String $url;
            int label;
            final DownLoadUtils this$0;

            {
               super(2, var5);
               this.this$0 = var1;
               this.$url = var2;
               this.$path = var3;
               this.$isShowTips = var4;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.this$0, this.$url, this.$path, this.$isShowTips, var2);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var4: Any = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var var5: DownLoadUtils = this.this$0;
                  var1 = this.$url;
                  if (this.$url == null) {
                     var1 = "";
                  }

                  var var3: java.lang.String = this.$path;
                  if (this.$path == null) {
                     var3 = "";
                  }

                  var var7: DownloadBuilder = new DownloadBuilder(
                     var1, var3, null, DownLoadUtils.access$getOnDownLoadListener$p(this.this$0), 0, 0, 0, this.$isShowTips, null, 372, null
                  );
                  this.label = 1;
                  if (DownLoadUtils.access$download(var5, var7, this) === var4) {
                     return var4;
                  }
               }

               return Unit.a;
            }
         },
         3,
         null
      );
   }

   public suspend fun downLoadFileSpeedObserve(url: String?, path: String?, isShowTips: Boolean, timeoutMillis: Long) {
      label73: {
         if (var6 is <unrepresentable>) {
            var var8: <unrepresentable> = var6 as <unrepresentable>;
            if (((var6 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               var8.label = (var6 as <unrepresentable>).label + Integer.MIN_VALUE;
               var20 = var8;
               break label73;
            }
         }

         var20 = new ContinuationImpl(this, var6) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            Object result;
            final DownLoadUtils this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.downLoadFileSpeedObserve(null, null, false, 0L, this);
            }
         };
      }

      var var12: Builder = (Builder)((<unrepresentable>)var20).result;
      var var13: Any = IntrinsicsKt.d();
      var var9: Int;
      var var10: DownloadEntity;
      var var11: DownloadEntity;
      var var17: java.util.Iterator;
      var var23: DownLoadUtils;
      if (((<unrepresentable>)var20).label != 0) {
         if (((<unrepresentable>)var20).label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var var14: DownloadEntity = ((<unrepresentable>)var20).L$5 as DownloadEntity;
         var17 = ((<unrepresentable>)var20).L$4 as java.util.Iterator;
         var10 = ((<unrepresentable>)var20).L$3 as DownloadEntity;
         var11 = ((<unrepresentable>)var20).L$2 as DownloadEntity;
         var9 = ((<unrepresentable>)var20).L$1 as Integer;
         var23 = ((<unrepresentable>)var20).L$0 as DownLoadUtils;
         ResultKt.b(var12);
         var14.setCurrentState(DownloadState.PAUSE);
         var12 = new Builder(var14.getUrl(), var14.getDirPath());
         var12.d(var14.getFilename());
         var12.e(500);
         var12.f(false);
         var12.c(var23.connectionCount);
         var12.b(true);
         var var29: DownloadTask = var12.a();
         Intrinsics.f(var29, "Builder(it.url, it.dirPa…                 .build()");
         var14.setTask(var29);
         var12 = var20;
      } else {
         ResultKt.b(var12);
         if (TextUtils.isEmpty(var1)) {
            if (this.onDownLoadListener != null) {
               this.onDownLoadListener.error(new Exception("download url is null"));
            }

            return Unit.a;
         }

         Intrinsics.d(var1);
         var var24: java.lang.String = this.md5Url(var1);
         var var25: Pair = CollectionExtsKt.findItem(this.mDownloadTasks, new Function1<DownloadEntity, java.lang.Boolean>(var24) {
            final java.lang.String $md5;

            {
               super(1);
               this.$md5 = var1;
            }

            @NotNull
            public final java.lang.Boolean invoke(@NotNull DownloadEntity var1) {
               Intrinsics.g(var1, "entity");
               return Intrinsics.b(var1.getMd5(), this.$md5);
            }
         });
         var9 = var25.component1() as Integer;
         var11 = var25.component2() as DownloadEntity;
         var var18: File;
         if (!TextUtils.isEmpty(var2)) {
            Intrinsics.d(var2);
            var18 = new File(var2);
         } else {
            var var19: Application = AppManagerKt.getApplication();
            if (var19 != null) {
               var18 = var19.getExternalFilesDir("download");
            } else {
               var18 = null;
            }
         }

         if (var18 == null) {
            if (var3) {
               UIExtsKt.globalToast$default(R.string.download_check_path_error, 0, 2, null);
            }

            return Unit.a;
         }

         var var26: Builder = new Builder(var1, var18);
         var26.e(500);
         var26.c(this.connectionCount);
         var26.f(false);
         var var27: DownloadTask = var26.a();
         Intrinsics.f(var27, "Builder(url, dirFile)\n  …\n                .build()");
         var10 = new DownloadEntity(var1, var18, null, 0, var24, var27, null, false, false, this.onDownLoadListener, var4, 0, 0L, 0L, 0, 31180, null);
         var17 = this.mDownloadTasks.iterator();
         var23 = this;
         var12 = var20;
      }

      while (var17.hasNext()) {
         var var15: DownloadEntity = var17.next() as DownloadEntity;
         if (var15.getCurrentState() === DownloadState.DOING && var15.getLevel() >= 2) {
            var15.getTask().h();
            ((<unrepresentable>)var12).L$0 = var23;
            ((<unrepresentable>)var12).L$1 = var9;
            ((<unrepresentable>)var12).L$2 = var11;
            ((<unrepresentable>)var12).L$3 = var10;
            ((<unrepresentable>)var12).L$4 = var17;
            ((<unrepresentable>)var12).L$5 = var15;
            ((<unrepresentable>)var12).label = 1;
            if (DelayKt.a(30L, (Continuation)var12) === var13) {
               return var13;
            }

            var15.setCurrentState(DownloadState.PAUSE);
            var var31: Builder = new Builder(var15.getUrl(), var15.getDirPath());
            var31.d(var15.getFilename());
            var31.e(500);
            var31.f(false);
            var31.c(var23.connectionCount);
            var31.b(true);
            var var32: DownloadTask = var31.a();
            Intrinsics.f(var32, "Builder(it.url, it.dirPa…                 .build()");
            var15.setTask(var32);
            var12 = var12;
         }
      }

      if (var9 != null && var11 != null) {
         if (var11.getCurrentState() != DownloadState.DOING) {
            var23.mDownloadTasks.remove(var9.intValue());
            var23.mDownloadTasks.add(0, var10);
         }
      } else {
         var23.mDownloadTasks.add(0, var10);
      }

      var23.execute(var10, true);
      return Unit.a;
   }

   public fun downloadFiles(downloadBuilder: DownloadBuilder) {
      Intrinsics.g(var1, "downloadBuilder");
      BuildersKt.d(this.mScope, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, null) {
         final DownloadBuilder $downloadBuilder;
         int label;
         final DownLoadUtils this$0;

         {
            super(2, var3);
            this.this$0 = var1;
            this.$downloadBuilder = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.this$0, this.$downloadBuilder, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            var var3: Any = IntrinsicsKt.d();
            if (this.label != 0) {
               if (this.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.b(var1);
            } else {
               ResultKt.b(var1);
               var var4: DownLoadUtils = this.this$0;
               var1 = this.$downloadBuilder;
               this.label = 1;
               if (DownLoadUtils.access$download(var4, var1, this) === var3) {
                  return var3;
               }
            }

            return Unit.a;
         }
      }, 3, null);
   }

   public fun downloadFiles(downloadBuilders: List<DownloadBuilder>) {
      Intrinsics.g(var1, "downloadBuilders");
      BuildersKt.d(this.mScope, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this, null) {
         final java.util.List<DownloadBuilder> $downloadBuilders;
         int label;
         final DownLoadUtils this$0;

         {
            super(2, var3);
            this.$downloadBuilders = var1;
            this.this$0 = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$downloadBuilders, this.this$0, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            IntrinsicsKt.d();
            if (this.label == 0) {
               ResultKt.b(var1);
               var var2: DownLoadUtils = this.this$0;

               for (DownloadBuilder var4 : var1) {
                  var var12: File;
                  if (!TextUtils.isEmpty(var4.getDirPath())) {
                     var var11: java.lang.String = var4.getDirPath();
                     Intrinsics.d(var11);
                     var12 = new File(var11);
                  } else {
                     var var13: Application = AppManagerKt.getApplication();
                     if (var13 != null) {
                        var12 = var13.getExternalFilesDir("download");
                     } else {
                        var12 = null;
                     }
                  }

                  if (var12 == null) {
                     if (var4.isShowTips()) {
                        UIExtsKt.globalToast$default(R.string.download_check_path_error, 0, 2, null);
                     }
                  } else {
                     var var7: java.util.List = DownLoadUtils.access$getMDownloadTasks$p(var2);
                     var var8: java.lang.String = var4.getUrl();
                     var var6: java.lang.String = DownLoadUtils.access$md5Url(var2, var4.getUrl());
                     var var5: OnDownLoadListener = var4.getDownLoadListener();
                     var var9: Builder = new Builder(var4.getUrl(), var12);
                     var9.e(500);
                     var9.c(DownLoadUtils.access$getConnectionCount$p(var2));
                     var9.f(false);
                     var var14: DownloadTask = var9.a();
                     var14.I(var4.getTag());
                     Intrinsics.f(var14, "apply {\n                …                        }");
                     var7.add(new DownloadEntity(var8, var12, null, 0, var6, var14, null, false, false, var5, 0L, 0, 0L, 0L, 0, 32204, null));
                  }
               }

               DownLoadUtils.access$next(this.this$0);
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }, 3, null);
   }

   public fun downloadOnlineFile(url: String, localPath: String, downBack: (Int, String) -> Unit) {
      Intrinsics.g(var1, "url");
      Intrinsics.g(var2, "localPath");
      Intrinsics.g(var3, "downBack");
      this.downloadFiles(new DownloadBuilder(var1, var2, null, new OnDownLoadListener(var3, var2) {
         final Function2<Integer, java.lang.String, Unit> $downBack;
         final java.lang.String $localPath;

         {
            this.$downBack = var1;
            this.$localPath = var2;
         }

         @Override
         public void completed() {
            this.$downBack.invoke(1, this.$localPath);
         }

         @Override
         public void error(@Nullable java.lang.Throwable var1) {
            var var3: java.lang.String;
            if (var1 != null) {
               var3 = var1.getMessage();
            } else {
               var3 = null;
            }

            this.$downBack.invoke(-1, java.lang.String.valueOf(var3));
         }

         @Override
         public void onPause() {
            this.$downBack.invoke(-1, "下载失败-onPause");
         }

         @Override
         public void progress(int var1) {
            this.$downBack.invoke(0, java.lang.String.valueOf(var1));
         }
      }, 0, 0, 0, false, null, 372, null));
   }

   public fun getJsonFromService(jsonUrl: String?, jsonBack: (String?) -> Unit) {
      Intrinsics.g(var2, "jsonBack");
      if (var1 == null
         || BuildersKt.d(GlobalScope.a, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this, var2, null) {
            final Function1<java.lang.String, Unit> $jsonBack;
            final java.lang.String $jsonUrl;
            int label;
            final DownLoadUtils this$0;

            {
               super(2, var4);
               this.$jsonUrl = var1;
               this.this$0 = var2;
               this.$jsonBack = var3;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.$jsonUrl, this.this$0, this.$jsonBack, var2);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var3: Any;
               label80: {
                  var3 = IntrinsicsKt.d();
                  if (this.label != 0) {
                     if (this.label != 1) {
                        if (this.label != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.b(var1);
                        return Unit.a;
                     }

                     try {
                        ResultKt.b(var1);
                     } catch (Exception var14) {
                        break label80;
                     }
                  } else {
                     ResultKt.b(var1);

                     try {
                        var1 = new URL(this.$jsonUrl).openConnection();
                     } catch (Exception var15) {
                        break label80;
                     }

                     if (var1 == null) {
                        try {
                           throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                        } catch (Exception var8) {
                           break label80;
                        }
                     }

                     var var4: BufferedReader;
                     var var5: HttpURLConnection;
                     var var7: ObjectRef;
                     try {
                        var5 = var1 as HttpURLConnection;
                        (var1 as HttpURLConnection).setRequestMethod("GET");
                        var4 = new BufferedReader(new InputStreamReader(var5.getInputStream()));
                        var7 = new ObjectRef();
                        var1 = new StringBuilder();
                     } catch (Exception var13) {
                        break label80;
                     }

                     while (true) {
                        var var6: java.lang.String;
                        try {
                           var6 = var4.readLine();
                           var7.element = var6;
                        } catch (Exception var11) {
                           break label80;
                        }

                        if (var6 == null) {
                           try {
                              var4.close();
                              var5.disconnect();
                              var var23: MainCoroutineDispatcher = Dispatchers.c();
                              var var25: Function2 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$jsonBack, var1, null) {
                                 final StringBuilder $content;
                                 final Function1<java.lang.String, Unit> $jsonBack;
                                 int label;

                                 {
                                    super(2, var3);
                                    this.$jsonBack = var1;
                                    this.$content = var2;
                                 }

                                 @NotNull
                                 public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                                    return new <anonymous constructor>(this.$jsonBack, this.$content, var2);
                                 }

                                 @Nullable
                                 public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                                    return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                                 }

                                 @Nullable
                                 public final Object invokeSuspend(@NotNull Object var1) {
                                    IntrinsicsKt.d();
                                    if (this.label == 0) {
                                       ResultKt.b(var1);
                                       this.$jsonBack.invoke(this.$content.toString());
                                       return Unit.a;
                                    } else {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                 }
                              };
                              this.label = 1;
                              if (BuildersKt.g(var23, var25, this) === var3) {
                                 return var3;
                              }
                              break;
                           } catch (Exception var10) {
                              break label80;
                           }
                        }

                        try {
                           var1.append(var6);
                        } catch (Exception var12) {
                           break label80;
                        }
                     }
                  }

                  try {
                     DownLoadUtils.access$setTryCount$p(this.this$0, 0);
                     return Unit.a;
                  } catch (Exception var9) {
                  }
               }

               if (DownLoadUtils.access$getTryCount$p(this.this$0) > 2) {
                  DownLoadUtils.access$setTryCount$p(this.this$0, 0);
                  var var24: MainCoroutineDispatcher = Dispatchers.c();
                  var var20: Function2 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$jsonBack, null) {
                     final Function1<java.lang.String, Unit> $jsonBack;
                     int label;

                     {
                        super(2, var2);
                        this.$jsonBack = var1;
                     }

                     @NotNull
                     public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                        return new <anonymous constructor>(this.$jsonBack, var2);
                     }

                     @Nullable
                     public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                        return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                     }

                     @Nullable
                     public final Object invokeSuspend(@NotNull Object var1) {
                        IntrinsicsKt.d();
                        if (this.label == 0) {
                           ResultKt.b(var1);
                           this.$jsonBack.invoke(null);
                           return Unit.a;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  };
                  this.label = 2;
                  if (BuildersKt.g(var24, var20, this) === var3) {
                     return var3;
                  }
               } else {
                  DownLoadUtils.access$setTryCount$p(this.this$0, DownLoadUtils.access$getTryCount$p(this.this$0) + 1);
                  this.this$0.getJsonFromService(this.$jsonUrl, this.$jsonBack);
               }

               return Unit.a;
            }
         }, 2, null) == null) {
         var2.invoke(null);
      }
   }

   public fun pause() {
      this.ld("暂停下载中的下载任务");
      var var3: java.util.Iterator = this.mDownloadTasks.iterator();

      var var1: Boolean;
      var var2: Any;
      do {
         if (!var3.hasNext()) {
            var2 = null;
            break;
         }

         var2 = var3.next();
         if ((var2 as DownloadEntity).getCurrentState() === DownloadState.DOING) {
            var1 = true;
         } else {
            var1 = false;
         }
      } while (!var1);

      var2 = var2 as DownloadEntity;
      if (var2 as DownloadEntity != null) {
         pauseTask$default(this, ((DownloadEntity)var2).getMd5(), null, 2, null);
      }
   }

   public fun pause(taskId: String) {
      Intrinsics.g(var1, "taskId");
      pauseTask$default(this, var1, null, 2, null);
   }

   public fun pause(tasksIds: List<String>) {
      Intrinsics.g(var1, "tasksIds");
      var var3: java.util.List = this.mDownloadTasks;
      var var2: ArrayList = new ArrayList();

      for (Object var4 : var3) {
         if (var1.contains((var4 as DownloadEntity).getMd5())) {
            var2.add(var4);
         }
      }

      var var5: java.util.Iterator = var2.iterator();

      while (var5.hasNext()) {
         pauseTask$default(this, (var5.next() as DownloadEntity).getMd5(), null, 2, null);
      }
   }

   public fun pauseAll() {
      this.ld("暂停所有下载任务");

      for (DownloadEntity var2 : this.mDownloadTasks) {
         if (var2.getCurrentState() === DownloadState.DOING) {
            var2.getTask().h();
            var2.setFromPauseAll(true);
            var2.setCurrentState(DownloadState.PAUSE);
            var2.setNoProgressRetryCount(0);
            this.cancelTime(var2.getMd5());
         } else {
            var2.setCurrentState(DownloadState.PAUSE);
         }
      }
   }

   public fun recoverAllTasks() {
      for (DownloadEntity var2 : this.mDownloadTasks) {
         if (var2.getCurrentState() === DownloadState.PAUSE) {
            var2.setCurrentState(DownloadState.RETRY);
            var2.setNoProgressRetryCount(0);
         }
      }

      this.next();
   }

   public fun recoverTask(taskId: String): Boolean {
      Intrinsics.g(var1, "taskId");
      var var5: java.util.Iterator = this.mDownloadTasks.iterator();

      while (true) {
         if (!var5.hasNext()) {
            var var18: java.util.List = this.mDownloadTasks;
            var var15: ArrayList = new ArrayList();
            var var19: java.util.Iterator = var18.iterator();

            while (true) {
               var var13: Boolean = var19.hasNext();
               var var2: Boolean = true;
               if (!var13) {
                  var13 = false;
                  if (var15.isEmpty()) {
                     var var20: java.util.Iterator = this.mDownloadTasks.iterator();

                     while (true) {
                        if (!var20.hasNext()) {
                           var8 = null;
                           break;
                        }

                        var var16: Any = var20.next();
                        if (Intrinsics.b((var16 as DownloadEntity).getMd5(), var1)) {
                           var8 = var16;
                           break;
                        }
                     }

                     var var9: DownloadEntity = var8 as DownloadEntity;
                     if (var8 as DownloadEntity != null) {
                        execute$default(this, var9, false, 2, null);
                     } else {
                        var5 = this.mDownloadTasks.iterator();

                        do {
                           if (!var5.hasNext()) {
                              var10 = null;
                              break;
                           }

                           var10 = var5.next();
                           if ((var10 as DownloadEntity).getCurrentState() != DownloadState.DOING
                              && (var10 as DownloadEntity).getCurrentState() != DownloadState.PAUSE) {
                              var2 = true;
                           } else {
                              var2 = false;
                           }
                        } while (!var2);

                        var var11: DownloadEntity = var10 as DownloadEntity;
                        if (var10 as DownloadEntity == null) {
                           return false;
                        }

                        execute$default(this, var11, false, 2, null);
                     }

                     var13 = true;
                  }

                  return var13;
               }

               var var7: Any = var19.next();
               if ((var7 as DownloadEntity).getCurrentState() != DownloadState.DOING) {
                  var2 = false;
               }

               if (var2) {
                  var15.add(var7);
               }
            }
         }

         var var6: DownloadEntity = var5.next() as DownloadEntity;
         if (Intrinsics.b(var6.getMd5(), var1)) {
            var6.setCurrentState(DownloadState.RETRY);
            var6.setNoProgressRetryCount(0);
         }
      }
   }

   public fun recoverTasks(taskIds: List<String>, isPriorityDownload: Boolean) {
      Intrinsics.g(var1, "taskIds");
      var var5: ArrayList = new ArrayList();

      for (DownloadEntity var3 : this.mDownloadTasks) {
         if (var1.contains(var3.getMd5())) {
            var3.setNoProgressRetryCount(0);
            var5.add(var3);
            this.mDownloadTasks.remove(var3);
         }
      }

      if (var2) {
         this.mDownloadTasks.addAll(0, var5);
      } else {
         this.mDownloadTasks.addAll(var5);
      }

      this.next();
   }

   public fun removeAll() {
      for (DownloadEntity var1 : this.mDownloadTasks) {
         if (var1.getCurrentState() === DownloadState.DOING) {
            var1.getTask().h();
         }

         var1.setNoProgressRetryCount(0);
      }

      this.mDownloadTasks.clear();
   }

   public fun removeTask(tasksIds: List<String>) {
      Intrinsics.g(var1, "tasksIds");
      var var3: java.util.List = this.mDownloadTasks;
      var var2: ArrayList = new ArrayList();

      for (var3 : var3) {
         if (var1.contains((var3 as DownloadEntity).getMd5())) {
            var2.add(var3);
         }
      }

      if (var2.isEmpty() xor true) {
         for (DownloadEntity var7 : var2) {
            var7.getTask().h();
            var7.setNoProgressRetryCount(0);
         }

         this.mDownloadTasks.removeAll(var2);
      }
   }

   public fun setOnDownLoadListener(onDownLoadListener: OnDownLoadListener?) {
      this.onDownLoadListener = var1;
   }
}
