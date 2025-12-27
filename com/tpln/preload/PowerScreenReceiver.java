package com.tpln.preload

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.text.TextUtils
import com.tpln.core.exts.FileExtsKt
import com.tpln.core.exts.UtilExtsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.FileUtilKt
import com.tpln.core.utils.L
import com.tpln.core.utils.MdmUtils
import com.tpln.core.utils.PadType
import com.tpln.core.utils.download.DownLoadUtils
import com.tpln.core.utils.download.OnDownLoadListener
import com.tpln.core.utils.net.NetworkUtilsKt
import java.io.File
import java.util.ArrayList
import java.util.Locale
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Ref.BooleanRef
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.Job.DefaultImpls
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class PowerScreenReceiver : BroadcastReceiver {
   private final var mCheckMd5AndDeleteFileJob: Job?
   private final var mCurrentScreenStates: com.tpln.preload.PowerScreenReceiver.ScreenStates
   private final var mDownloadApkNameSuffix: String
   private final val mDownloadApkQueue: MutableList<DownloadApkInfo> = new ArrayList()
   private final var mDownloadApkQueueScreenStates: com.tpln.preload.PowerScreenReceiver.ScreenStates
   private final var mDownloadApkUtils: DownLoadUtils?
   private final val mDownloadResourceQueue: MutableList<DownloadResourceInfo>
   private final var mDownloadResourceQueueScreenStates: com.tpln.preload.PowerScreenReceiver.ScreenStates
   private final var mDownloadResourceUtils: DownLoadUtils?
   private final var mScreenStatesListener: ((String) -> Unit)?
   private final var mWriteFileJob: Job?


   private fun checkMd5OrSilentInstall(md5: String?, apkFilePath: String, onlyCheckMd5: Boolean, callBack: (() -> Unit)?) {
      this.mCheckMd5AndDeleteFileJob = BuildersKt.d(
         CoroutineScopeKt.a(Dispatchers.b()), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var4, var2, var3, null) {
            final java.lang.String $apkFilePath;
            final Function0<Unit> $callBack;
            final java.lang.String $md5;
            final boolean $onlyCheckMd5;
            int label;

            {
               super(2, var5);
               this.$md5 = var1;
               this.$callBack = var2;
               this.$apkFilePath = var3;
               this.$onlyCheckMd5 = var4;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.$md5, this.$callBack, this.$apkFilePath, this.$onlyCheckMd5, var2);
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
                  if (TextUtils.isEmpty(this.$md5)) {
                     if (this.$callBack != null) {
                        this.$callBack.invoke();
                     }

                     return Unit.a;
                  } else {
                     var var5: BooleanRef = new BooleanRef();
                     var var4: ObjectRef = new ObjectRef();
                     var var9: java.lang.String = this.$md5;
                     if (this.$md5 != null) {
                        var var7: java.lang.String = this.$apkFilePath;
                        if (new File(this.$apkFilePath).exists()) {
                           var4.element = FileExtsKt.fileGetMD5(new File(var7));
                           var var6: Locale = Locale.ROOT;
                           var var8: java.lang.String = var9.toUpperCase(Locale.ROOT);
                           Intrinsics.f(var8, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                           var1 = var4.element as java.lang.String;
                           if (var4.element as java.lang.String != null) {
                              var1 = var1.toUpperCase(var6);
                              Intrinsics.f(var1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                           } else {
                              var1 = null;
                           }

                           var5.element = Intrinsics.b(var8, var1);
                           var var36: StringBuilder = new StringBuilder();
                           var36.append("downloadCompletion apkFilePath:");
                           var36.append(var7);
                           var36.append(",md5=");
                           var1 = var9.toUpperCase(var6);
                           Intrinsics.f(var1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                           var36.append(var1);
                           var36.append(", md5temp=");
                           var1 = var4.element as java.lang.String;
                           if (var4.element as java.lang.String != null) {
                              var1 = var1.toUpperCase(var6);
                              Intrinsics.f(var1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                           } else {
                              var1 = null;
                           }

                           var36.append(var1);
                           ProLoadUtilsKt.preloadLog(var36.toString());
                        }
                     }

                     var var35: StringBuilder = new StringBuilder();
                     var35.append("preload check file md5 is right:");
                     var35.append(var5.element);
                     var35.append(", apkFilePath:");
                     var35.append(this.$apkFilePath);
                     var35.append(", md5=");
                     if (this.$md5 != null) {
                        var1 = this.$md5.toUpperCase(Locale.ROOT);
                        Intrinsics.f(var1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                     } else {
                        var1 = null;
                     }

                     var35.append(var1);
                     var35.append(", md5temp=");
                     var1 = var4.element as java.lang.String;
                     if (var4.element as java.lang.String != null) {
                        var1 = var1.toUpperCase(Locale.ROOT);
                        Intrinsics.f(var1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                     } else {
                        var1 = null;
                     }

                     var35.append(var1);
                     L.d(var35.toString());
                     if (var5.element) {
                        if (this.$onlyCheckMd5) {
                           var var30: StringBuilder = new StringBuilder();
                           var30.append("preload check file md5 is right:");
                           var30.append(var5.element);
                           var30.append(", apkFilePath:");
                           var30.append(this.$apkFilePath);
                           var30.append(", md5=");
                           if (this.$md5 != null) {
                              var1 = this.$md5.toUpperCase(Locale.ROOT);
                              Intrinsics.f(var1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                           } else {
                              var1 = null;
                           }

                           var30.append(var1);
                           var30.append(", md5temp=");
                           var var33: java.lang.String = var4.element as java.lang.String;
                           var1 = null;
                           if (var33 != null) {
                              var1 = var33.toUpperCase(Locale.ROOT);
                              Intrinsics.f(var1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                           }

                           var30.append(var1);
                           ProLoadUtilsKt.preloadLog(var30.toString());
                        } else {
                           var var22: StringBuilder = new StringBuilder();
                           var22.append("开始安装 apkFilePath:");
                           var22.append(this.$apkFilePath);
                           ProLoadUtilsKt.preloadLog(var22.toString());
                           var var23: StringBuilder;
                           var var31: java.lang.String;
                           if (MdmUtils.Companion.getINSTANCE().silentInstall(this.$apkFilePath, false)) {
                              var23 = new StringBuilder();
                              var31 = "安装成功 apkFilePath:";
                           } else {
                              var23 = new StringBuilder();
                              var31 = "安装失败 apkFilePath:";
                           }

                           var23.append(var31);
                           var23.append(this.$apkFilePath);
                           ProLoadUtilsKt.preloadLog(var23.toString());
                        }

                        if (this.$callBack != null) {
                           this.$callBack.invoke();
                        }
                     } else {
                        var var32: StringBuilder = new StringBuilder();
                        var32.append("downloadCompletion apkFilePath:");
                        var32.append(this.$apkFilePath);
                        var32.append(" md5校验失败或者文件不存在 md5=");
                        if (this.$md5 != null) {
                           var1 = this.$md5.toUpperCase(Locale.ROOT);
                           Intrinsics.f(var1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                        } else {
                           var1 = null;
                        }

                        var32.append(var1);
                        var32.append(", md5temp=");
                        var var34: java.lang.String = var4.element as java.lang.String;
                        var1 = null;
                        if (var34 != null) {
                           var1 = var34.toUpperCase(Locale.ROOT);
                           Intrinsics.f(var1, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                        }

                        var32.append(var1);
                        ProLoadUtilsKt.preloadLog(var32.toString());
                        FileExtsKt.deleteFiles(this.$apkFilePath);
                        if (this.$callBack != null) {
                           this.$callBack.invoke();
                        }
                     }

                     return Unit.a;
                  }
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }, 3, null
      );
   }

   private fun downloadAndInstall(
      url: String,
      md5: String,
      savePath: String,
      packageName: String,
      path: String,
      completedCallback: ((String, String, String, String) -> Unit)?
   ) {
      UtilExtsKt.nullTo(this.mDownloadApkUtils, new Function0<Unit>(this) {
         final PowerScreenReceiver this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            var var2: StringBuilder = new StringBuilder();
            var2.append("downLoadUtils ");
            var var1: Boolean;
            if (PowerScreenReceiver.access$getMDownloadApkUtils$p(this.this$0) == null) {
               var1 = true;
            } else {
               var1 = false;
            }

            var2.append(var1);
            L.d(var2.toString());
            PowerScreenReceiver.access$setMDownloadApkUtils$p(this.this$0, new DownLoadUtils());
         }
      });
      if (this.mDownloadApkUtils != null) {
         this.mDownloadApkUtils.setOnDownLoadListener(new OnDownLoadListener(var5, var6, var1, var2, var3, var4, this) {
            final Function4<java.lang.String, java.lang.String, java.lang.String, java.lang.String, Unit> $completedCallback;
            final java.lang.String $md5;
            final java.lang.String $packageName;
            final java.lang.String $path;
            final java.lang.String $savePath;
            final java.lang.String $url;
            final PowerScreenReceiver this$0;

            {
               this.$path = var1;
               this.$completedCallback = var2;
               this.$url = var3;
               this.$md5 = var4;
               this.$savePath = var5;
               this.$packageName = var6;
               this.this$0 = var7;
            }

            public void completed() {
               var var1: StringBuilder = new StringBuilder();
               var1.append("fileName=");
               var1.append(this.$path);
               var1.append(", completed ");
               L.d(var1.toString());
               if (this.$completedCallback != null) {
                  this.$completedCallback.invoke(this.$url, this.$md5, this.$savePath, this.$packageName);
               }

               if (AppManagerKt.getDeviceType() === PadType.I4) {
                  PowerScreenReceiver.checkMd5OrSilentInstall$default(this.this$0, this.$md5, this.$path, false, null, 12, null);
               }
            }

            public void error(@Nullable java.lang.Throwable var1) {
               var var2: StringBuilder = new StringBuilder();
               var2.append("fileName=");
               var2.append(this.$path);
               var2.append(", error = ");
               var var3: java.lang.String;
               if (var1 != null) {
                  var3 = var1.getMessage();
               } else {
                  var3 = null;
               }

               var2.append(var3);
               L.d(var2.toString());
            }

            public void onPause() {
               var var1: StringBuilder = new StringBuilder();
               var1.append("fileName=");
               var1.append(this.$path);
               var1.append(", onPause ");
               L.d(var1.toString());
            }

            public void progress(int var1) {
            }
         });
      }

      var var8: DownLoadUtils = this.mDownloadApkUtils;
      if (this.mDownloadApkUtils != null) {
         var var9: StringBuilder = new StringBuilder();
         var9.append("开始下载 url=");
         var9.append(var1);
         var9.append(", path=");
         var9.append(var5);
         L.d(var9.toString());
         DownLoadUtils.downLoadFile$default(var8, var1, var5, false, 4, null);
      }
   }

   private fun downloadAndSaveResource(downloadResourceInfo: DownloadResourceInfo, completedCallback: ((DownloadResourceInfo) -> Unit)?) {
      var var3: Boolean = var1.isZipMode();
      var var4: java.lang.String = var1.getFileName();
      var var5: java.lang.String = var1.getDownloadUrl();
      var var6: ObjectRef = new ObjectRef();
      var6.element = var1.downloadPath();
      if (!new File(var6.element as java.lang.String).getParentFile().exists()) {
         new File(var6.element as java.lang.String).getParentFile().mkdirs();
      }

      UtilExtsKt.nullTo(this.mDownloadResourceUtils, new Function0<Unit>(this) {
         final PowerScreenReceiver this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            var var2: StringBuilder = new StringBuilder();
            var2.append("downLoadUtils ");
            var var1: Boolean;
            if (PowerScreenReceiver.access$getMDownloadResourceUtils$p(this.this$0) == null) {
               var1 = true;
            } else {
               var1 = false;
            }

            var2.append(var1);
            ProLoadUtilsKt.preloadLog(var2.toString());
            PowerScreenReceiver.access$setMDownloadResourceUtils$p(this.this$0, new DownLoadUtils());
         }
      });
      if (this.mDownloadResourceUtils != null) {
         this.mDownloadResourceUtils
            .setOnDownLoadListener(
               new OnDownLoadListener(var4, this, var1, var6, var3, var2) {
                  final Function1<DownloadResourceInfo, Unit> $completedCallback;
                  final ObjectRef<java.lang.String> $downloadPath;
                  final DownloadResourceInfo $downloadResourceInfo;
                  final java.lang.String $fileName;
                  final boolean $zipMode;
                  final PowerScreenReceiver this$0;

                  {
                     this.$fileName = var1;
                     this.this$0 = var2;
                     this.$downloadResourceInfo = var3;
                     this.$downloadPath = var4;
                     this.$zipMode = var5;
                     this.$completedCallback = var6;
                  }

                  public void completed() {
                     PowerScreenReceiver.access$setMWriteFileJob$p(
                        this.this$0,
                        BuildersKt.d(
                           CoroutineScopeKt.a(Dispatchers.b()),
                           null,
                           null,
                           new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
                              this.$fileName, this.$downloadResourceInfo, this.$downloadPath, this.$zipMode, this.this$0, this.$completedCallback, null
                           ) {
                              final Function1<DownloadResourceInfo, Unit> $completedCallback;
                              final ObjectRef<java.lang.String> $downloadPath;
                              final DownloadResourceInfo $downloadResourceInfo;
                              final java.lang.String $fileName;
                              final boolean $zipMode;
                              int label;
                              final PowerScreenReceiver this$0;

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
                           },
                           3,
                           null
                        )
                     );
                  }

                  public void error(@Nullable java.lang.Throwable var1) {
                     var var2: StringBuilder = new StringBuilder();
                     var2.append("download fileName=");
                     var2.append(this.$fileName);
                     var2.append(", error = ");
                     var var3: java.lang.String;
                     if (var1 != null) {
                        var3 = var1.getMessage();
                     } else {
                        var3 = null;
                     }

                     var2.append(var3);
                     var2.append(" retry download");
                     ProLoadUtilsKt.preloadLog(var2.toString());
                     FileUtilKt.deleteFileByPath(this.$downloadPath.element as java.lang.String);
                     PowerScreenReceiver.access$removeDownloadResourceTask(this.this$0, this.$downloadResourceInfo);
                     this.this$0.startDownloadResource();
                  }

                  public void onPause() {
                     var var1: StringBuilder = new StringBuilder();
                     var1.append("fileName=");
                     var1.append(this.$fileName);
                     var1.append(", onPause");
                     ProLoadUtilsKt.preloadLog(var1.toString());
                  }

                  public void progress(int var1) {
                     var var2: StringBuilder = new StringBuilder();
                     var2.append("download fileName=");
                     var2.append(this.$fileName);
                     var2.append(", progress ");
                     var2.append(var1);
                     ProLoadUtilsKt.preloadLog(var2.toString());
                  }
               }
            );
      }

      var var8: DownLoadUtils = this.mDownloadResourceUtils;
      if (this.mDownloadResourceUtils != null) {
         var var9: StringBuilder = new StringBuilder();
         var9.append("download start fileName=");
         var9.append(var4);
         var9.append(", path=");
         var9.append(var6.element as java.lang.String);
         ProLoadUtilsKt.preloadLog(var9.toString());
         DownLoadUtils.downLoadFile$default(var8, var5, var6.element as java.lang.String, false, 4, null);
      }
   }

   private fun pauseDownloadTask() {
      if (this.mDownloadApkQueueScreenStates === PowerScreenReceiver.ScreenStates.SCREEN_OFF && this.mDownloadApkUtils != null) {
         this.mDownloadApkUtils.pauseAll();
         if (!this.mDownloadApkQueue.iterator().hasNext()) {
            this.mDownloadApkUtils = null;
         }

         var var6: StringBuilder = new StringBuilder();
         var6.append("download apk mDownloadApkUtils pauseAll, have ");
         var6.append(this.mDownloadApkQueue.size());
         var6.append(" files need download");
         L.d(var6.toString());
      }

      if (this.mDownloadResourceQueueScreenStates === PowerScreenReceiver.ScreenStates.SCREEN_OFF && this.mDownloadResourceUtils != null) {
         this.mDownloadResourceUtils.pauseAll();
         if (!this.mDownloadResourceQueue.iterator().hasNext()) {
            this.mDownloadResourceUtils = null;
         }

         var var4: StringBuilder = new StringBuilder();
         var4.append("download resource mDownloadResourceUtils pauseAll, have ");
         var4.append(this.mDownloadResourceQueue.size());
         var4.append(" files need download");
         L.d(var4.toString());
      }
   }

   private fun removeDownloadApkTask(item: DownloadApkInfo) {
      this.mDownloadApkQueue.remove(var1);
   }

   private fun removeDownloadResourceTask(item: DownloadResourceInfo) {
      this.mDownloadResourceQueue.remove(var1);
   }

   private fun startDownloadTask() {
      if (!NetworkUtilsKt.isNetConnected()) {
         ProLoadUtilsKt.preloadLog("downloadResource net is not connected return");
      } else {
         if (this.mDownloadApkQueueScreenStates === this.mCurrentScreenStates) {
            this.startDownloadApk();
         }

         if (this.mDownloadResourceQueueScreenStates === this.mCurrentScreenStates) {
            this.startDownloadResource();
         }
      }
   }

   public fun addDownloadApkTask(item: DownloadApkInfo) {
      Intrinsics.g(var1, "item");
      if (!this.mDownloadApkQueue.contains(var1)) {
         this.mDownloadApkQueue.add(var1);
      }
   }

   public fun addDownloadResourceTask(item: DownloadResourceInfo) {
      Intrinsics.g(var1, "item");
      this.mDownloadResourceQueue.add(var1);
   }

   public fun addScreenStatesListener(listener: (String) -> Unit) {
      Intrinsics.g(var1, "listener");
      this.mScreenStatesListener = var1;
   }

   public open fun onReceive(context: Context, intent: Intent) {
      Intrinsics.g(var1, "context");
      Intrinsics.g(var2, "intent");
      var var3: StringBuilder = new StringBuilder();
      var3.append("PowerScreenReceiver onReceive action:");
      var3.append(var2.getAction());
      ProLoadUtilsKt.preloadLog(var3.toString());
      if (Intrinsics.b(var2.getAction(), "android.intent.action.SCREEN_OFF")) {
         var var4: PowerScreenReceiver.ScreenStates = PowerScreenReceiver.ScreenStates.SCREEN_OFF;
         this.mCurrentScreenStates = PowerScreenReceiver.ScreenStates.SCREEN_OFF;
         this.startDownloadTask();
         if (this.mScreenStatesListener != null) {
            this.mScreenStatesListener.invoke(var4.getValue());
         }
      } else if (Intrinsics.b(var2.getAction(), "android.intent.action.SCREEN_ON")) {
         this.mCurrentScreenStates = PowerScreenReceiver.ScreenStates.SCREEN_ON;
         this.startDownloadTask();
         this.pauseDownloadTask();
      }
   }

   public fun removeAllDownloadApkTaskByPackageName(packageName: String) {
      Intrinsics.g(var1, "packageName");
      var var3: java.util.List = this.mDownloadApkQueue;
      var var2: ArrayList = new ArrayList();

      for (var3 : var3) {
         if (Intrinsics.b((var3 as DownloadApkInfo).getPackageName(), var1)) {
            var2.add(var3);
         }
      }

      if (var2.isEmpty() xor true) {
         if (this.mDownloadApkUtils != null) {
            this.mDownloadApkUtils.pauseAll();
         }

         for (DownloadApkInfo var7 : var2) {
            this.removeDownloadApkTask(var7);
            var var9: StringBuilder = new StringBuilder();
            var9.append("removeDownloadApkTask ");
            var9.append(var7);
            L.d(var9.toString());
         }

         if (this.mDownloadApkQueueScreenStates === this.mCurrentScreenStates) {
            this.startDownloadApk();
         }
      }
   }

   public fun removeAllDownloadResourceTaskByDownloadLink(downloadLink: String) {
      Intrinsics.g(var1, "downloadLink");
      var var3: java.util.List = this.mDownloadResourceQueue;
      var var2: ArrayList = new ArrayList();

      for (Object var4 : var3) {
         if (Intrinsics.b(java.lang.String.valueOf((var4 as DownloadResourceInfo).getDownloadUrl()), var1)) {
            var2.add(var4);
         }
      }

      if (var2.isEmpty() xor true) {
         if (this.mDownloadResourceUtils != null) {
            this.mDownloadResourceUtils.pauseAll();
         }

         var var6: StringBuilder = new StringBuilder();
         var6.append("removeDownloadResourceTask remove ");
         var6.append(var2.size());
         var6.append(" tasks");
         L.d(var6.toString());
         var var7: java.util.Iterator = var2.iterator();

         while (var7.hasNext()) {
            this.removeDownloadResourceTask(var7.next() as DownloadResourceInfo);
         }

         var var8: StringBuilder = new StringBuilder();
         var8.append("removeDownloadResourceTask remove after have ");
         var8.append(this.mDownloadResourceQueue.size());
         var8.append(" tasks");
         L.d(var8.toString());
         if (this.mDownloadResourceQueueScreenStates === this.mCurrentScreenStates) {
            this.startDownloadResource();
         }
      }
   }

   public fun removeScreenStatesListener() {
      this.mScreenStatesListener = null;
   }

   public fun setDownloadApkTaskScreenStates(screenStates: com.tpln.preload.PowerScreenReceiver.ScreenStates) {
      Intrinsics.g(var1, "screenStates");
      this.mDownloadApkQueueScreenStates = var1;
   }

   public fun setDownloadResourceTaskScreenStates(screenStates: com.tpln.preload.PowerScreenReceiver.ScreenStates) {
      Intrinsics.g(var1, "screenStates");
      this.mDownloadResourceQueueScreenStates = var1;
   }

   public fun startDownloadApk() {
      if (this.mDownloadApkQueue.iterator().hasNext()) {
         var var4: DownloadApkInfo = this.mDownloadApkQueue.iterator().next();
         var var3: java.lang.String = var4.getUrl();
         var var2: java.lang.String = var4.getMd5();
         var var1: java.lang.String = var4.getPackageName();
         var var6: java.lang.String = var4.getSavePath();
         var var5: StringBuilder = new StringBuilder();
         var5.append(var6);
         var5.append(var1);
         var5.append(this.mDownloadApkNameSuffix);
         var var7: java.lang.String = var5.toString();
         checkMd5OrSilentInstall$default(this, var2, var7, true, null, 8, null);
         this.downloadAndInstall(
            var3,
            var2,
            var6,
            var1,
            var7,
            new Function4<java.lang.String, java.lang.String, java.lang.String, java.lang.String, Unit>(this) {
               final PowerScreenReceiver this$0;

               {
                  super(4);
                  this.this$0 = var1;
               }

               public final void invoke(
                  @NotNull java.lang.String var1, @NotNull java.lang.String var2, @NotNull java.lang.String var3, @NotNull java.lang.String var4
               ) {
                  Intrinsics.g(var1, "url");
                  Intrinsics.g(var2, "md5");
                  Intrinsics.g(var3, "savePath");
                  Intrinsics.g(var4, "packageName");
                  PowerScreenReceiver.access$removeDownloadApkTask(this.this$0, new DownloadApkInfo(var1, var2, var4, var3));
                  if (PowerScreenReceiver.access$getMDownloadApkQueue$p(this.this$0).iterator().hasNext()) {
                     var var5: StringBuilder = new StringBuilder();
                     var5.append("download resource have ");
                     var5.append(PowerScreenReceiver.access$getMDownloadApkQueue$p(this.this$0).size());
                     var5.append(" files need download");
                     L.d(var5.toString());
                     this.this$0.startDownloadApk();
                  } else {
                     var var6: DownLoadUtils = PowerScreenReceiver.access$getMDownloadApkUtils$p(this.this$0);
                     if (var6 != null) {
                        var6.pauseAll();
                     }

                     PowerScreenReceiver.access$setMDownloadApkUtils$p(this.this$0, null);
                     L.d("download apk all success");
                  }
               }
            }
         );
      }
   }

   public fun startDownloadResource() {
      if (NetworkUtilsKt.isNetConnected()) {
         if (ProLoadUtilsKt.checkDiskSpace()) {
            if (this.mDownloadResourceQueue.iterator().hasNext()) {
               var var1: Int = this.mDownloadResourceQueue.size();
               if (this.mDownloadResourceQueue.size() > 5) {
                  this.mDownloadResourceQueue.subList(0, var1 - 5).clear();
               }

               var var3: DownloadResourceInfo = this.mDownloadResourceQueue.iterator().next();
               var var2: java.lang.String = var3.getCachePath();
               var3.getSavePath();
               this.checkMd5OrSilentInstall(
                  var3.getMd5(),
                  var3.downloadPath(),
                  true,
                  new Function0<Unit>(this, var3, var2) {
                     final DownloadResourceInfo $downloadItem;
                     final java.lang.String $path;
                     final PowerScreenReceiver this$0;

                     {
                        super(0);
                        this.this$0 = var1;
                        this.$downloadItem = var2;
                        this.$path = var3;
                     }

                     public final void invoke() {
                        var var1: StringBuilder = new StringBuilder();
                        var1.append("download resource have ");
                        var1.append(PowerScreenReceiver.access$getMDownloadResourceQueue$p(this.this$0).size());
                        var1.append(" files need download");
                        ProLoadUtilsKt.preloadLog(var1.toString());
                        PowerScreenReceiver.access$downloadAndSaveResource(
                           this.this$0, this.$downloadItem, new Function1<DownloadResourceInfo, Unit>(this.this$0, this.$path) {
                              final java.lang.String $path;
                              final PowerScreenReceiver this$0;

                              public final void invoke(@NotNull DownloadResourceInfo var1) {
                              }
                           }
                        );
                     }
                  }
               );
            } else {
               if (this.mDownloadResourceUtils != null) {
                  this.mDownloadResourceUtils.pauseAll();
               }

               this.mDownloadResourceUtils = null;
               ProLoadUtilsKt.preloadLog("download resource all success");
            }
         }
      }
   }

   public fun unRegister() {
      if (this.mWriteFileJob != null) {
         DefaultImpls.b(this.mWriteFileJob, null, 1, null);
      }

      this.mWriteFileJob = null;
      if (this.mCheckMd5AndDeleteFileJob != null) {
         DefaultImpls.b(this.mCheckMd5AndDeleteFileJob, null, 1, null);
      }

      this.mCheckMd5AndDeleteFileJob = null;
      this.mScreenStatesListener = null;
   }

   public fun writeFileContent(fileName: String, downloadResourceInfo: DownloadResourceInfo?) {
      Intrinsics.g(var1, "fileName");
      this.mWriteFileJob = BuildersKt.d(
         CoroutineScopeKt.a(Dispatchers.b()),
         null,
         null,
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var2, var1, null) {
            final DownloadResourceInfo $downloadResourceInfo;
            final java.lang.String $fileName;
            int label;
            final PowerScreenReceiver this$0;

            {
               super(2, var4);
               this.this$0 = var1;
               this.$downloadResourceInfo = var2;
               this.$fileName = var3;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.this$0, this.$downloadResourceInfo, this.$fileName, var2);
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
               // 000: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.d ()Ljava/lang/Object;
               // 003: pop
               // 004: aload 0
               // 005: getfield com/tpln/preload/PowerScreenReceiver$writeFileContent$1.label I
               // 008: ifne 184
               // 00b: aload 1
               // 00c: invokestatic kotlin/ResultKt.b (Ljava/lang/Object;)V
               // 00f: aload 0
               // 010: getfield com/tpln/preload/PowerScreenReceiver$writeFileContent$1.this$0 Lcom/tpln/preload/PowerScreenReceiver;
               // 013: astore 3
               // 014: aload 0
               // 015: getfield com/tpln/preload/PowerScreenReceiver$writeFileContent$1.$downloadResourceInfo Lcom/tpln/preload/DownloadResourceInfo;
               // 018: astore 4
               // 01a: aload 0
               // 01b: getfield com/tpln/preload/PowerScreenReceiver$writeFileContent$1.$fileName Ljava/lang/String;
               // 01e: astore 5
               // 020: aload 3
               // 021: monitorenter
               // 022: aload 4
               // 024: ifnonnull 02f
               // 027: getstatic kotlin/Unit.a Lkotlin/Unit;
               // 02a: astore 1
               // 02b: aload 3
               // 02c: monitorexit
               // 02d: aload 1
               // 02e: areturn
               // 02f: new java/io/File
               // 032: astore 6
               // 034: aload 6
               // 036: aload 5
               // 038: invokespecial java/io/File.<init> (Ljava/lang/String;)V
               // 03b: aload 6
               // 03d: invokestatic com/tpln/preload/ProLoadUtilsKt.getCachedList (Ljava/io/File;)Ljava/util/List;
               // 040: astore 2
               // 041: aload 2
               // 042: astore 1
               // 043: aload 2
               // 044: ifnonnull 04f
               // 047: new java/util/ArrayList
               // 04a: astore 1
               // 04b: aload 1
               // 04c: invokespecial java/util/ArrayList.<init> ()V
               // 04f: aload 1
               // 050: aload 4
               // 052: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
               // 057: ifeq 0a1
               // 05a: new java/lang/StringBuilder
               // 05d: astore 1
               // 05e: aload 1
               // 05f: invokespecial java/lang/StringBuilder.<init> ()V
               // 062: aload 1
               // 063: ldc "fileName="
               // 065: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 068: pop
               // 069: aload 1
               // 06a: aload 5
               // 06c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 06f: pop
               // 070: aload 1
               // 071: ldc " have old "
               // 073: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 076: pop
               // 077: aload 1
               // 078: aload 4
               // 07a: invokevirtual com/tpln/preload/DownloadResourceInfo.getFileName ()Ljava/lang/String;
               // 07d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 080: pop
               // 081: aload 1
               // 082: ldc "  content  next start download"
               // 084: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 087: pop
               // 088: aload 1
               // 089: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 08c: invokestatic com/tpln/preload/ProLoadUtilsKt.preloadLog (Ljava/lang/String;)V
               // 08f: aload 3
               // 090: aload 4
               // 092: invokestatic com/tpln/preload/PowerScreenReceiver.access$removeDownloadResourceTask (Lcom/tpln/preload/PowerScreenReceiver;Lcom/tpln/preload/DownloadResourceInfo;)V
               // 095: aload 3
               // 096: invokevirtual com/tpln/preload/PowerScreenReceiver.startDownloadResource ()V
               // 099: getstatic kotlin/Unit.a Lkotlin/Unit;
               // 09c: astore 1
               // 09d: aload 3
               // 09e: monitorexit
               // 09f: aload 1
               // 0a0: areturn
               // 0a1: aload 1
               // 0a2: aload 4
               // 0a4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
               // 0a9: pop
               // 0aa: getstatic com/tpln/core/utils/gson/JsonUtil.INSTANCE Lcom/tpln/core/utils/gson/JsonUtil;
               // 0ad: aload 1
               // 0ae: invokevirtual com/tpln/core/utils/gson/JsonUtil.toJson (Ljava/lang/Object;)Ljava/lang/String;
               // 0b1: astore 1
               // 0b2: aload 6
               // 0b4: invokevirtual java/io/File.isFile ()Z
               // 0b7: ifeq 178
               // 0ba: new java/io/FileWriter
               // 0bd: astore 2
               // 0be: aload 2
               // 0bf: aload 6
               // 0c1: bipush 0
               // 0c2: invokespecial java/io/FileWriter.<init> (Ljava/io/File;Z)V
               // 0c5: aload 2
               // 0c6: aload 1
               // 0c7: invokevirtual java/io/FileWriter.write (Ljava/lang/String;)V
               // 0ca: aload 2
               // 0cb: bipush 10
               // 0cd: invokeinterface java/lang/Appendable.append (C)Ljava/lang/Appendable; 2
               // 0d2: ldc "append('\\n')"
               // 0d4: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
               // 0d7: aload 2
               // 0d8: invokevirtual java/io/FileWriter.flush ()V
               // 0db: aload 2
               // 0dc: invokevirtual java/io/FileWriter.close ()V
               // 0df: new java/lang/StringBuilder
               // 0e2: astore 1
               // 0e3: aload 1
               // 0e4: invokespecial java/lang/StringBuilder.<init> ()V
               // 0e7: aload 1
               // 0e8: ldc "fileName="
               // 0ea: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 0ed: pop
               // 0ee: aload 1
               // 0ef: aload 5
               // 0f1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 0f4: pop
               // 0f5: aload 1
               // 0f6: ldc " write new content="
               // 0f8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 0fb: pop
               // 0fc: aload 1
               // 0fd: aload 4
               // 0ff: invokevirtual com/tpln/preload/DownloadResourceInfo.getFileName ()Ljava/lang/String;
               // 102: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 105: pop
               // 106: aload 1
               // 107: ldc " success"
               // 109: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 10c: pop
               // 10d: aload 1
               // 10e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 111: invokestatic com/tpln/preload/ProLoadUtilsKt.preloadLog (Ljava/lang/String;)V
               // 114: aload 3
               // 115: aload 4
               // 117: invokestatic com/tpln/preload/PowerScreenReceiver.access$removeDownloadResourceTask (Lcom/tpln/preload/PowerScreenReceiver;Lcom/tpln/preload/DownloadResourceInfo;)V
               // 11a: aload 3
               // 11b: invokevirtual com/tpln/preload/PowerScreenReceiver.startDownloadResource ()V
               // 11e: goto 178
               // 121: astore 1
               // 122: goto 180
               // 125: astore 1
               // 126: aload 1
               // 127: invokevirtual java/lang/Exception.printStackTrace ()V
               // 12a: aload 4
               // 12c: ifnull 178
               // 12f: new java/lang/StringBuilder
               // 132: astore 2
               // 133: aload 2
               // 134: invokespecial java/lang/StringBuilder.<init> ()V
               // 137: aload 2
               // 138: ldc "fileName="
               // 13a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 13d: pop
               // 13e: aload 2
               // 13f: aload 5
               // 141: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 144: pop
               // 145: aload 2
               // 146: ldc " write content="
               // 148: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 14b: pop
               // 14c: aload 2
               // 14d: aload 4
               // 14f: invokevirtual com/tpln/preload/DownloadResourceInfo.getFileName ()Ljava/lang/String;
               // 152: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 155: pop
               // 156: aload 2
               // 157: ldc " failed error="
               // 159: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 15c: pop
               // 15d: aload 2
               // 15e: aload 1
               // 15f: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
               // 162: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 165: pop
               // 166: aload 2
               // 167: ldc " retry write file"
               // 169: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 16c: pop
               // 16d: aload 2
               // 16e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 171: invokestatic com/tpln/preload/ProLoadUtilsKt.preloadLog (Ljava/lang/String;)V
               // 174: aload 3
               // 175: invokevirtual com/tpln/preload/PowerScreenReceiver.startDownloadResource ()V
               // 178: getstatic kotlin/Unit.a Lkotlin/Unit;
               // 17b: astore 1
               // 17c: aload 3
               // 17d: monitorexit
               // 17e: aload 1
               // 17f: areturn
               // 180: aload 3
               // 181: monitorexit
               // 182: aload 1
               // 183: athrow
               // 184: new java/lang/IllegalStateException
               // 187: dup
               // 188: ldc "call to 'resume' before 'invoke' with coroutine"
               // 18a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
               // 18d: athrow
            }
         },
         3,
         null
      );
   }

   enum class ScreenStates {
      @JvmStatic
      SCREEN_OFF("0"),
      @JvmStatic
      SCREEN_ON("1"),
      @JvmStatic
      SCREEN_UNKNOWN("-1");

      @JvmStatic
      private PowerScreenReceiver.ScreenStates[] $VALUES = $values();

      public final val value: String

      init {
         this.value = var3;
      }
   }
}
