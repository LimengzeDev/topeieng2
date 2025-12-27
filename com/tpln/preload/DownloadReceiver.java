package com.tpln.preload

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.text.TextUtils
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.tpln.core.base.constants.ConstantsKt
import com.tpln.core.exts.UtilExtsKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.L
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.core.utils.net.NetChangeListener
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.core.utils.net.NetworkUtilsKt
import java.io.File
import java.util.ArrayList
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.Job.DefaultImpls
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class DownloadReceiver : BroadcastReceiver {
   private final var mCacheDownInfo: CopyOnWriteArrayList<DownloadTask>?
   private final val mCacheDownloadTaskExtras: List<String>
   private final var mCheckApkUpdateJob: Job?
   private final var mDefaultCacheFileName: String = "cacheFiles.json"
   private final var mDownloadApkNameSuffix: String
   private final var mDownloadResourceJob: Job?
   private final var mNetChangeWatcher: NetChangeWatcher?
   private final var mPowerScreenReceiver: PowerScreenReceiver?
   private final var mWriteFileJob: Job?
   private final val sourceFileName: String = "source.json"


   private fun downloadNetCheck(intent: Intent): Boolean {
      if (!NetworkUtilsKt.isNetConnected()) {
         ProLoadUtilsKt.preloadLog("net is not connected return");
         return false;
      } else {
         var var3: java.lang.String = var1.getStringExtra("preload.extra.EXTRA_DOWNLOAD_NET");
         var var4: Unit;
         var var5: Boolean;
         if (var3 != null) {
            label43: {
               label42: {
                  var5 = var3.hashCode();
                  if (var5 != 49) {
                     if (var5 != 50 || !var3.equals("2")) {
                        break label42;
                     }

                     if (!NetworkUtilsKt.isWifi() && NetworkUtilsKt.isConnectedBy4G()) {
                        NetworkUtilsKt.is4GWithUs();
                     }
                  } else {
                     if (!var3.equals("1")) {
                        break label42;
                     }

                     NetworkUtilsKt.isWifi();
                  }

                  var5 = 0;
                  break label43;
               }

               var5 = 1;
            }

            var4 = Unit.a;
         } else {
            var4 = null;
            var5 = 0;
         }

         if (var4 == null) {
            var5 = 1;
         }

         if (!var5) {
            ProLoadUtilsKt.preloadLog("net is not connected return");
            return false;
         } else {
            return true;
         }
      }
   }

   private fun downloadResource(intent: Intent) {
      var var2: java.lang.String = var1.getStringExtra("preload.extra.SCREEN_STATES");
      if (var2 != null) {
         this.mDownloadResourceJob = BuildersKt.d(
            CoroutineScopeKt.a(Dispatchers.b()), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, var2, null) {
               final Intent $intent;
               final java.lang.String $screenStates;
               int label;
               final DownloadReceiver this$0;

               {
                  super(2, var4);
                  this.this$0 = var1;
                  this.$intent = var2;
                  this.$screenStates = var3;
               }

               @NotNull
               public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                  return new <anonymous constructor>(this.this$0, this.$intent, this.$screenStates, var2);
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
                     this.this$0.addDownloadTask(this.$intent);
                     if (!DownloadReceiver.access$downloadNetCheck(this.this$0, this.$intent)) {
                        return Unit.a;
                     } else if (!ProLoadUtilsKt.checkDiskSpace()) {
                        return Unit.a;
                     } else {
                        var1 = this.$intent.getStringExtra("preload.extra.ALLOW_DOWNLOAD");
                        var var2: java.lang.String = this.$intent.getStringExtra("preload.extra.DOWNLOAD_STORAGE_PATH");
                        var var4: ObjectRef = new ObjectRef();
                        var4.element = ConstantsKt.getEnvPath();
                        if (var2 != null) {
                           var4.element = var2;
                        }

                        var var9: ObjectRef = new ObjectRef();
                        var var3: StringBuilder = new StringBuilder();
                        var3.append(var4.element as java.lang.String);
                        var3.append(DownloadReceiver.access$getMDefaultCacheFileName$p(this.this$0));
                        var9.element = var3.toString();
                        var var11: ObjectRef = new ObjectRef();
                        var var5: StringBuilder = new StringBuilder();
                        var5.append(var4.element as java.lang.String);
                        var5.append(DownloadReceiver.access$getSourceFileName$p(this.this$0));
                        var11.element = var5.toString();
                        var var6: java.lang.String = this.$intent.getStringExtra("preload.extra.EXTRA_DOWNLOAD_LIST");
                        if (var6 != null) {
                           var var13: DownloadReceiver = this.this$0;
                           var var12: java.lang.String = this.$screenStates;
                           if (Intrinsics.b(var1, "0")) {
                              ProLoadUtilsKt.preloadLog("allowDownload is 0 removeDownloadTask");
                              DownloadReceiver.removeDownloadTask$default(var13, "action.BROADCAST_DOWNLOAD_APK_RESOURCE", var6, null, 4, null);
                              return Unit.a;
                           }

                           DownloadReceiver.writeSourceFileContent$default(var13, var11.element as java.lang.String, var6, null, 4, null);
                           var1 = var9.element as java.lang.String;
                           var2 = var11.element as java.lang.String;
                           Intrinsics.f(var12, "screenStates");
                           var13.addDownloadResourceTask(var1, var2, var12);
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
   }

   private fun writeSourceFileContent(fileName: String, content: String, downloadResourceInfo: DownloadResourceInfo?) {
      this.mWriteFileJob = BuildersKt.d(
         CoroutineScopeKt.a(Dispatchers.b()),
         null,
         null,
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, var2, null) {
            final java.lang.String $content;
            final java.lang.String $fileName;
            int label;
            final DownloadReceiver this$0;

            {
               super(2, var4);
               this.this$0 = var1;
               this.$fileName = var2;
               this.$content = var3;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.this$0, this.$fileName, this.$content, var2);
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
               // 05: getfield com/tpln/preload/DownloadReceiver$writeSourceFileContent$1.label I
               // 08: ifne c5
               // 0b: aload 1
               // 0c: invokestatic kotlin/ResultKt.b (Ljava/lang/Object;)V
               // 0f: aload 0
               // 10: getfield com/tpln/preload/DownloadReceiver$writeSourceFileContent$1.this$0 Lcom/tpln/preload/DownloadReceiver;
               // 13: astore 1
               // 14: aload 0
               // 15: getfield com/tpln/preload/DownloadReceiver$writeSourceFileContent$1.$fileName Ljava/lang/String;
               // 18: astore 3
               // 19: aload 0
               // 1a: getfield com/tpln/preload/DownloadReceiver$writeSourceFileContent$1.$content Ljava/lang/String;
               // 1d: astore 2
               // 1e: aload 1
               // 1f: monitorenter
               // 20: new java/io/File
               // 23: astore 5
               // 25: aload 5
               // 27: aload 3
               // 28: invokespecial java/io/File.<init> (Ljava/lang/String;)V
               // 2b: aload 5
               // 2d: invokevirtual java/io/File.exists ()Z
               // 30: ifne 42
               // 33: aload 5
               // 35: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
               // 38: invokevirtual java/io/File.mkdirs ()Z
               // 3b: pop
               // 3c: aload 5
               // 3e: invokevirtual java/io/File.createNewFile ()Z
               // 41: pop
               // 42: aload 5
               // 44: invokevirtual java/io/File.isFile ()Z
               // 47: ifeq b9
               // 4a: new java/io/FileWriter
               // 4d: astore 4
               // 4f: aload 4
               // 51: aload 5
               // 53: bipush 0
               // 54: invokespecial java/io/FileWriter.<init> (Ljava/io/File;Z)V
               // 57: aload 4
               // 59: aload 2
               // 5a: invokevirtual java/io/FileWriter.write (Ljava/lang/String;)V
               // 5d: aload 4
               // 5f: bipush 10
               // 61: invokeinterface java/lang/Appendable.append (C)Ljava/lang/Appendable; 2
               // 66: ldc "append('\\n')"
               // 68: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
               // 6b: aload 4
               // 6d: invokevirtual java/io/FileWriter.flush ()V
               // 70: aload 4
               // 72: invokevirtual java/io/FileWriter.close ()V
               // 75: new java/lang/StringBuilder
               // 78: astore 4
               // 7a: aload 4
               // 7c: invokespecial java/lang/StringBuilder.<init> ()V
               // 7f: aload 4
               // 81: ldc "fileName="
               // 83: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 86: pop
               // 87: aload 4
               // 89: aload 3
               // 8a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 8d: pop
               // 8e: aload 4
               // 90: ldc " write "
               // 92: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 95: pop
               // 96: aload 4
               // 98: aload 2
               // 99: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 9c: pop
               // 9d: aload 4
               // 9f: ldc " success"
               // a1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // a4: pop
               // a5: aload 4
               // a7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // aa: invokestatic com/tpln/preload/ProLoadUtilsKt.preloadLog (Ljava/lang/String;)V
               // ad: goto b9
               // b0: astore 2
               // b1: goto c1
               // b4: astore 2
               // b5: aload 2
               // b6: invokevirtual java/lang/Exception.printStackTrace ()V
               // b9: getstatic kotlin/Unit.a Lkotlin/Unit;
               // bc: astore 2
               // bd: aload 1
               // be: monitorexit
               // bf: aload 2
               // c0: areturn
               // c1: aload 1
               // c2: monitorexit
               // c3: aload 2
               // c4: athrow
               // c5: new java/lang/IllegalStateException
               // c8: dup
               // c9: ldc "call to 'resume' before 'invoke' with coroutine"
               // cb: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
               // ce: athrow
            }
         },
         3,
         null
      );
   }

   public fun addDownloadResourceTask(cacheFilesPath: String, sourceFileName: String, screenStates: String) {
      Intrinsics.g(var1, "cacheFilesPath");
      Intrinsics.g(var2, "sourceFileName");
      Intrinsics.g(var3, "screenStates");
      var var7: File = new File(var1);
      if (!var7.exists()) {
         try {
            if (!var7.getParentFile().exists()) {
               var7.getParentFile().mkdirs();
            }

            var7.createNewFile();
         } catch (Exception var12) {
            var12.printStackTrace();
         }
      }

      var var9: java.util.List = ProLoadUtilsKt.getCachedList(var7);
      var var8: java.util.List = ProLoadUtilsKt.getCachedList(new File(var2));
      var var6: Int = null;
      var var15: ArrayList;
      if (var8 != null) {
         var var21: ArrayList = new ArrayList();
         var var10: java.util.Iterator = var8.iterator();

         while (true) {
            var15 = var21;
            if (!var10.hasNext()) {
               break;
            }

            var var16: Any = var10.next();
            var var11: DownloadResourceInfo = var16 as DownloadResourceInfo;
            var var4: Boolean;
            if (var9 != null && var9.contains(var16 as DownloadResourceInfo)) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4 && var11.hasDownloaded()) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (!var4) {
               var21.add(var16);
            }
         }
      } else {
         var15 = null;
      }

      var var22: StringBuilder = new StringBuilder();
      var22.append("addDownloadResourceTask downloadFiles size =");
      if (var15 != null) {
         var6 = var15.size();
      }

      var22.append(var6);
      ProLoadUtilsKt.preloadLog(var22.toString());
      if (var15 != null) {
         for (DownloadResourceInfo var23 : var15) {
            var23.setCachePath(var1);
            if (this.mPowerScreenReceiver != null) {
               this.mPowerScreenReceiver.addDownloadResourceTask(var23);
            }
         }
      }

      var var19: Boolean = false;
      if (var15 != null) {
         var19 = false;
         if (var15.isEmpty() xor true) {
            var19 = true;
         }
      }

      if (var19) {
         var var13: PowerScreenReceiver.ScreenStates;
         if (Intrinsics.b(var3, "0")) {
            var13 = PowerScreenReceiver.ScreenStates.SCREEN_OFF;
         } else if (Intrinsics.b(var3, "1")) {
            var13 = PowerScreenReceiver.ScreenStates.SCREEN_ON;
         } else {
            var13 = PowerScreenReceiver.ScreenStates.SCREEN_UNKNOWN;
         }

         if (this.mPowerScreenReceiver != null) {
            this.mPowerScreenReceiver.setDownloadResourceTaskScreenStates(var13);
         }

         if (var13 === PowerScreenReceiver.ScreenStates.SCREEN_ON && this.mPowerScreenReceiver != null) {
            this.mPowerScreenReceiver.startDownloadResource();
         }
      } else {
         ProLoadUtilsKt.preloadLog("checkDiskSpace downloadFiles is empty removeDownloadTask");
         removeDownloadTask$default(this, "action.BROADCAST_DOWNLOAD_APK_RESOURCE", JsonUtil.INSTANCE.toJson(var8), null, 4, null);
      }
   }

   public fun addDownloadTask(intent: Intent) {
      Intrinsics.g(var1, "intent");

      var var10000: Exception;
      label171: {
         var var2: Boolean;
         var var5: java.lang.String;
         label165: {
            label164: {
               try {
                  var5 = TPSKVExtKt.getDownloadData(TPSKV.INSTANCE);
                  if (var5.length() > 0) {
                     break label164;
                  }
               } catch (Exception var28) {
                  var10000 = var28;
                  break label171;
               }

               var2 = false;
               break label165;
            }

            var2 = true;
         }

         var var35: CopyOnWriteArrayList;
         if (var2) {
            try {
               var3 = JsonUtil.INSTANCE.getMMapGson();
            } catch (Exception var27) {
               var10000 = var27;
               break label171;
            }

            if (var3 != null) {
               try {
                  var35 = (CopyOnWriteArrayList)var3.fromJson(var5, (new TypeToken<CopyOnWriteArrayList<DownloadTask>>() {
                  }).getType());
               } catch (Exception var26) {
                  var10000 = var26;
                  break label171;
               }
            } else {
               var35 = null;
            }

            try {
               var35 = var35;
            } catch (Exception var25) {
               var10000 = var25;
               break label171;
            }
         } else {
            try {
               var35 = new CopyOnWriteArrayList();
            } catch (Exception var24) {
               var10000 = var24;
               break label171;
            }
         }

         try {
            this.mCacheDownInfo = var35;
            var40 = new StringBuilder();
            var40.append("addDownloadTask cache size =");
            var35 = this.mCacheDownInfo;
         } catch (Exception var23) {
            var10000 = var23;
            break label171;
         }

         var var37: Int;
         if (var35 != null) {
            try {
               var37 = var35.size();
            } catch (Exception var22) {
               var10000 = var22;
               break label171;
            }
         } else {
            var37 = null;
         }

         try {
            var40.append(var37);
            ProLoadUtilsKt.preloadLog(var40.toString());
            var5 = var1.getAction();
         } catch (Exception var21) {
            var10000 = var21;
            break label171;
         }

         if (var5 == null) {
            return;
         }

         var var9: java.util.Iterator;
         try {
            var38 = new ArrayList();
            var9 = this.mCacheDownloadTaskExtras.iterator();
         } catch (Exception var18) {
            var10000 = var18;
            break label171;
         }

         while (true) {
            var var8: java.lang.String;
            var var43: java.lang.String;
            try {
               if (!var9.hasNext()) {
                  break;
               }

               var8 = var9.next() as java.lang.String;
               var43 = var1.getStringExtra(var8);
            } catch (Exception var19) {
               var10000 = var19;
               break label171;
            }

            if (var43 != null) {
               label129: {
                  label128: {
                     try {
                        Intrinsics.f(var43, "value");
                        if (var43.length() > 0) {
                           break label128;
                        }
                     } catch (Exception var20) {
                        var10000 = var20;
                        break label171;
                     }

                     var2 = false;
                     break label129;
                  }

                  var2 = true;
               }

               if (var2) {
                  try {
                     var38.add(new DownloadTaskExtraItem(var8, var43));
                  } catch (Exception var17) {
                     var10000 = var17;
                     break label171;
                  }
               }
            }
         }

         try {
            var29 = this.mCacheDownInfo;
         } catch (Exception var16) {
            var10000 = var16;
            break label171;
         }

         if (var29 != null) {
            try {
               Intrinsics.f(var5, "action");
               var29.add(new DownloadTask(var5, var38));
            } catch (Exception var15) {
               var10000 = var15;
               break label171;
            }
         }

         try {
            var30 = this.mCacheDownInfo;
         } catch (Exception var14) {
            var10000 = var14;
            break label171;
         }

         if (var30 != null) {
            try {
               if (var30.size() > 5) {
                  var30.subList(0, var30.size() - 5).clear();
               }
            } catch (Exception var13) {
               var10000 = var13;
               break label171;
            }
         }

         try {
            TPSKVExtKt.setDownloadData(TPSKV.INSTANCE, JsonUtil.INSTANCE.toJson(this.mCacheDownInfo));
            var39 = new StringBuilder();
            var39.append("addDownloadTask size =");
            var42 = this.mCacheDownInfo;
         } catch (Exception var12) {
            var10000 = var12;
            break label171;
         }

         var var31: Int = null;
         if (var42 != null) {
            try {
               var31 = var42.size();
            } catch (Exception var11) {
               var10000 = var11;
               break label171;
            }
         }

         try {
            var39.append(var31);
            ProLoadUtilsKt.preloadLog(var39.toString());
            return;
         } catch (Exception var10) {
            var10000 = var10;
         }
      }

      var10000.printStackTrace();
   }

   public open fun onReceive(context: Context, intent: Intent) {
      Intrinsics.g(var1, "context");
      Intrinsics.g(var2, "intent");
      var var3: StringBuilder = new StringBuilder();
      var3.append("DownloadReceiver onReceive action:");
      var3.append(var2.getAction());
      ProLoadUtilsKt.preloadLog(var3.toString());
      var var4: java.lang.String = var2.getAction();
      if (var4 != null && var4.hashCode() == -898569102 && var4.equals("action.BROADCAST_DOWNLOAD_APK_RESOURCE")) {
         this.downloadResource(var2);
      }
   }

   public fun registerNetReceiver(context: Context) {
      Intrinsics.g(var1, "context");
      UtilExtsKt.nullTo(this.mNetChangeWatcher, new Function0<Object>(this, var1) {
         final Context $context;
         final DownloadReceiver this$0;

         {
            super(0);
            this.this$0 = var1;
            this.$context = var2;
         }

         @Nullable
         public final Object invoke() {
            DownloadReceiver.access$setMNetChangeWatcher$p(this.this$0, new NetChangeWatcher());
            var var1: NetChangeWatcher = DownloadReceiver.access$getMNetChangeWatcher$p(this.this$0);
            var var2: Unit;
            if (var1 != null) {
               var1.watcher(new NetChangeListener(this.this$0, this.$context) {
                  final Context $context;
                  final DownloadReceiver this$0;

                  {
                     this.this$0 = var1;
                     this.$context = var2;
                  }

                  public void connected() {
                     L.e("preload  net is connected");
                     this.this$0.resetDownloadTask(this.$context);
                  }

                  public void disconnected() {
                     L.e("preload  net is disconnected");
                  }

                  public void mobileToWifi() {
                  }

                  public void wifiToMobile() {
                  }
               });
               var2 = Unit.a;
            } else {
               var2 = null;
            }

            return var2;
         }
      });
   }

   public fun registerPowerScreenReceiver(context: Context) {
      Intrinsics.g(var1, "context");
      UtilExtsKt.nullTo(this.mPowerScreenReceiver, new Function0<Object>(this, var1) {
         final Context $context;
         final DownloadReceiver this$0;

         {
            super(0);
            this.this$0 = var1;
            this.$context = var2;
         }

         @Nullable
         public final Object invoke() {
            DownloadReceiver.access$setMPowerScreenReceiver$p(this.this$0, new PowerScreenReceiver());
            var var3: Context = this.$context;
            var var2: PowerScreenReceiver = DownloadReceiver.access$getMPowerScreenReceiver$p(this.this$0);
            var var1: IntentFilter = new IntentFilter();
            var1.addAction("android.intent.action.SCREEN_OFF");
            var1.addAction("android.intent.action.SCREEN_ON");
            return var3.registerReceiver(var2, var1);
         }
      });
   }

   public fun removeDownloadTask(action: String, otherTag: String, otherTag1: String) {
      Intrinsics.g(var1, "action");
      Intrinsics.g(var2, "otherTag");
      Intrinsics.g(var3, "otherTag1");

      var var10000: Exception;
      label403: {
         var var4: Boolean;
         var var6: java.lang.String;
         label397: {
            label396: {
               try {
                  var6 = TPSKVExtKt.getDownloadData(TPSKV.INSTANCE);
                  if (var6.length() > 0) {
                     break label396;
                  }
               } catch (Exception var52) {
                  var10000 = var52;
                  break label403;
               }

               var4 = 0;
               break label397;
            }

            var4 = 1;
         }

         if (!var4) {
            return;
         }

         var var7: Gson;
         try {
            var7 = JsonUtil.INSTANCE.getMMapGson();
         } catch (Exception var51) {
            var10000 = var51;
            break label403;
         }

         var var66: Any;
         if (var7 != null) {
            try {
               var66 = (java.lang.Iterable)var7.fromJson(var6, (new TypeToken<CopyOnWriteArrayList<DownloadTask>>() {
               }).getType());
            } catch (Exception var50) {
               var10000 = var50;
               break label403;
            }
         } else {
            var66 = null;
         }

         try {
            this.mCacheDownInfo = var66 as CopyOnWriteArrayList<DownloadTask>;
            var79 = new ArrayList();
            var66 = this.mCacheDownInfo;
         } catch (Exception var49) {
            var10000 = var49;
            break label403;
         }

         if (var66 != null) {
            var var9: java.util.Iterator;
            try {
               var9 = var66.iterator();
            } catch (Exception var35) {
               var10000 = var35;
               break label403;
            }

            label375:
            while (true) {
               var var8: DownloadTask;
               while (true) {
                  try {
                     if (!var9.hasNext()) {
                        break label375;
                     }

                     var8 = var9.next() as DownloadTask;
                     var4 = var2.length();
                  } catch (Exception var36) {
                     var10000 = var36;
                     break label403;
                  }

                  var var57: Boolean;
                  if (var4 > 0) {
                     var57 = true;
                  } else {
                     var57 = false;
                  }

                  if (var57) {
                     label323: {
                        label322: {
                           try {
                              if (var3.length() > 0) {
                                 break label322;
                              }
                           } catch (Exception var44) {
                              var10000 = var44;
                              break label403;
                           }

                           var57 = false;
                           break label323;
                        }

                        var57 = true;
                     }

                     if (var57) {
                        label415: {
                           try {
                              if (!Intrinsics.b(var8.getDownloadTaskAction(), var1)) {
                                 continue;
                              }

                              var66 = var8.getDownloadTaskExtras();
                              if (var66 is java.util.Collection && var66.isEmpty()) {
                                 break label415;
                              }
                           } catch (Exception var46) {
                              var10000 = var46;
                              break label403;
                           }

                           try {
                              var74 = var66.iterator();
                           } catch (Exception var34) {
                              var10000 = var34;
                              break label403;
                           }

                           try {
                              do {
                                 if (!var74.hasNext()) {
                                    break label415;
                                 }
                              } while (!Intrinsics.b(((DownloadTaskExtraItem)var74.next()).getDownloadTaskExtraValue(), var2));
                           } catch (Exception var45) {
                              var10000 = var45;
                              break label403;
                           }

                           var4 = (boolean)1;
                           break;
                        }

                        var4 = (boolean)0;
                        break;
                     }
                  }

                  label316: {
                     label315: {
                        try {
                           if (var2.length() > 0) {
                              break label315;
                           }
                        } catch (Exception var43) {
                           var10000 = var43;
                           break label403;
                        }

                        var57 = false;
                        break label316;
                     }

                     var57 = true;
                  }

                  if (var57) {
                     label307: {
                        label407: {
                           try {
                              if (!Intrinsics.b(var8.getDownloadTaskAction(), var1)) {
                                 continue;
                              }

                              var66 = var8.getDownloadTaskExtras();
                              if (var66 is java.util.Collection && var66.isEmpty()) {
                                 break label407;
                              }
                           } catch (Exception var42) {
                              var10000 = var42;
                              break label403;
                           }

                           var var11: java.util.Iterator;
                           try {
                              var11 = var66.iterator();
                           } catch (Exception var31) {
                              var10000 = var31;
                              break label403;
                           }

                           while (true) {
                              var var10: DownloadTaskExtraItem;
                              label410: {
                                 try {
                                    if (!var11.hasNext()) {
                                       break;
                                    }

                                    var10 = var11.next() as DownloadTaskExtraItem;
                                    if (!Intrinsics.b(var10.getDownloadTaskExtraKey(), "preload.extra.EXTRA_DOWNLOAD_LIST")) {
                                       break label410;
                                    }

                                    var77 = JsonUtil.INSTANCE;
                                    var69 = JsonUtil.INSTANCE.fromJson(var2, PreLoadInfo.class) as PreLoadInfo;
                                 } catch (Exception var37) {
                                    var10000 = var37;
                                    break label403;
                                 }

                                 var var70: java.util.List;
                                 if (var69 != null) {
                                    try {
                                       var70 = var69.getDownloadList();
                                    } catch (Exception var30) {
                                       var10000 = var30;
                                       break label403;
                                    }
                                 } else {
                                    var70 = null;
                                 }

                                 var var12: PreLoadInfo;
                                 try {
                                    var12 = var77.fromJson(var10.getDownloadTaskExtraValue(), PreLoadInfo.class) as PreLoadInfo;
                                 } catch (Exception var29) {
                                    var10000 = var29;
                                    break label403;
                                 }

                                 if (var12 != null) {
                                    var var13: java.util.List;
                                    try {
                                       var13 = var12.getDownloadList();
                                    } catch (Exception var28) {
                                       var10000 = var28;
                                       break label403;
                                    }

                                    if (var13 == null) {
                                       try {
                                          var66 = CollectionsKt.k();
                                       } catch (Exception var25) {
                                          var10000 = var25;
                                          break label403;
                                       }
                                    } else {
                                       var var14: java.util.Iterator;
                                       try {
                                          var78 = new ArrayList();
                                          var14 = var13.iterator();
                                       } catch (Exception var27) {
                                          var10000 = var27;
                                          break label403;
                                       }

                                       while (true) {
                                          var var15: Any;
                                          try {
                                             if (!var14.hasNext()) {
                                                break;
                                             }

                                             var15 = var14.next();
                                             var80 = var15 as DownloadResourceInfo;
                                          } catch (Exception var39) {
                                             var10000 = var39;
                                             break label403;
                                          }

                                          label274: {
                                             label273: {
                                                if (var70 != null) {
                                                   try {
                                                      if (var70.contains(var80)) {
                                                         break label273;
                                                      }
                                                   } catch (Exception var40) {
                                                      var10000 = var40;
                                                      break label403;
                                                   }
                                                }

                                                var57 = false;
                                                break label274;
                                             }

                                             var57 = true;
                                          }

                                          if (!var57) {
                                             try {
                                                var78.add(var15);
                                             } catch (Exception var26) {
                                                var10000 = var26;
                                                break label403;
                                             }
                                          }
                                       }

                                       var66 = var78;
                                    }

                                    try {
                                       var12.setDownloadList(var66);
                                    } catch (Exception var24) {
                                       var10000 = var24;
                                       break label403;
                                    }
                                 }

                                 var var72: java.util.List;
                                 if (var12 != null) {
                                    try {
                                       var72 = var12.getDownloadList();
                                    } catch (Exception var23) {
                                       var10000 = var23;
                                       break label403;
                                    }
                                 } else {
                                    var72 = null;
                                 }

                                 label258: {
                                    label257: {
                                       if (var72 != null) {
                                          try {
                                             if (!var72.isEmpty()) {
                                                break label257;
                                             }
                                          } catch (Exception var38) {
                                             var10000 = var38;
                                             break label403;
                                          }
                                       }

                                       var57 = true;
                                       break label258;
                                    }

                                    var57 = false;
                                 }

                                 if (var57) {
                                    try {
                                       var10.setDownloadTaskExtraValue("");
                                    } catch (Exception var22) {
                                       var10000 = var22;
                                       break label403;
                                    }
                                 } else {
                                    try {
                                       var10.setDownloadTaskExtraValue(JsonUtil.INSTANCE.toJson(var12));
                                    } catch (Exception var21) {
                                       var10000 = var21;
                                       break label403;
                                    }
                                 }
                              }

                              label294: {
                                 label293: {
                                    try {
                                       if (!Intrinsics.b(var10.getDownloadTaskExtraValue(), var2) && !TextUtils.isEmpty(var10.getDownloadTaskExtraValue())) {
                                          break label293;
                                       }
                                    } catch (Exception var41) {
                                       var10000 = var41;
                                       break label403;
                                    }

                                    var57 = true;
                                    break label294;
                                 }

                                 var57 = false;
                              }

                              if (var57) {
                                 var57 = true;
                                 break label307;
                              }
                           }
                        }

                        var57 = false;
                     }

                     if (var57) {
                        try {
                           Intrinsics.f(var8, "downloadTask");
                           var79.add(var8);
                        } catch (Exception var20) {
                           var10000 = var20;
                           break label403;
                        }
                     }
                  } else {
                     try {
                        if (Intrinsics.b(var8.getDownloadTaskAction(), var1)) {
                           Intrinsics.f(var8, "downloadTask");
                           var79.add(var8);
                        }
                     } catch (Exception var19) {
                        var10000 = var19;
                        break label403;
                     }
                  }
               }

               if (var4) {
                  label372: {
                     label417: {
                        try {
                           var66 = var8.getDownloadTaskExtras();
                           if (var66 is java.util.Collection && var66.isEmpty()) {
                              break label417;
                           }
                        } catch (Exception var48) {
                           var10000 = var48;
                           break label403;
                        }

                        try {
                           var76 = var66.iterator();
                        } catch (Exception var33) {
                           var10000 = var33;
                           break label403;
                        }

                        try {
                           do {
                              if (!var76.hasNext()) {
                                 break label417;
                              }
                           } while (!Intrinsics.b(((DownloadTaskExtraItem)var76.next()).getDownloadTaskExtraValue(), var3));
                        } catch (Exception var47) {
                           var10000 = var47;
                           break label403;
                        }

                        var65 = true;
                        break label372;
                     }

                     var65 = false;
                  }

                  if (var65) {
                     try {
                        Intrinsics.f(var8, "downloadTask");
                        var79.add(var8);
                     } catch (Exception var32) {
                        var10000 = var32;
                        break label403;
                     }
                  }
               }
            }
         }

         try {
            var53 = this.mCacheDownInfo;
         } catch (Exception var18) {
            var10000 = var18;
            break label403;
         }

         if (var53 != null) {
            try {
               var53.removeAll(var79);
            } catch (Exception var17) {
               var10000 = var17;
               break label403;
            }
         }

         try {
            var var55: StringBuilder = new StringBuilder();
            var55.append("download removeDownloadTask ");
            var55.append(this.mCacheDownInfo);
            ProLoadUtilsKt.preloadLog(var55.toString());
            TPSKVExtKt.setDownloadData(TPSKV.INSTANCE, JsonUtil.INSTANCE.toJson(this.mCacheDownInfo));
            return;
         } catch (Exception var16) {
            var10000 = var16;
         }
      }

      var10000.printStackTrace();
   }

   public fun resetDownloadTask(context: Context) {
      Intrinsics.g(var1, "context");
      this.mDownloadResourceJob = BuildersKt.d(
         CoroutineScopeKt.a(Dispatchers.b()), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, null) {
            final Context $context;
            int label;
            final DownloadReceiver this$0;

            {
               super(2, var3);
               this.this$0 = var1;
               this.$context = var2;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.this$0, this.$context, var2);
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
                  var var6: TPSKV = TPSKV.INSTANCE;
                  var var8: java.lang.String = TPSKVExtKt.getDownloadData(TPSKV.INSTANCE);
                  var var7: DownloadReceiver = this.this$0;
                  var var4: Context = this.$context;
                  var var2: Boolean;
                  if (var8.length() > 0) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var2) {
                     var var5: JsonUtil = JsonUtil.INSTANCE;
                     var1 = JsonUtil.INSTANCE.getMMapGson();
                     if (var1 != null) {
                        var1 = var1.fromJson(var8, (new TypeToken<CopyOnWriteArrayList<DownloadTask>>() {
                        }).getType());
                     } else {
                        var1 = null;
                     }

                     DownloadReceiver.access$setMCacheDownInfo$p(var7, var1 as CopyOnWriteArrayList);
                     var var22: StringBuilder = new StringBuilder();
                     var22.append("resetDownloadTask cache size is ");
                     var1 = DownloadReceiver.access$getMCacheDownInfo$p(var7);
                     var var13: Int;
                     if (var1 != null) {
                        var13 = Boxing.b(var1.size());
                     } else {
                        var13 = null;
                     }

                     var22.append(var13);
                     ProLoadUtilsKt.preloadLog(var22.toString());
                     var1 = DownloadReceiver.access$getMCacheDownInfo$p(var7);
                     if (var1 != null && var1.size() > 5) {
                        var1.subList(0, var1.size() - 5).clear();
                     }

                     var var23: StringBuilder = new StringBuilder();
                     var23.append("resetDownloadTask size is ");
                     var var9: CopyOnWriteArrayList = DownloadReceiver.access$getMCacheDownInfo$p(var7);
                     var var15: Int = null;
                     if (var9 != null) {
                        var15 = Boxing.b(var9.size());
                     }

                     var23.append(var15);
                     ProLoadUtilsKt.preloadLog(var23.toString());
                     TPSKVExtKt.setDownloadData(var6, var5.toJson(DownloadReceiver.access$getMCacheDownInfo$p(var7)));
                     var1 = DownloadReceiver.access$getMCacheDownInfo$p(var7);
                     if (var1 != null) {
                        for (DownloadTask var19 : var1) {
                           var var18: Intent = new Intent(var19.getDownloadTaskAction());

                           for (DownloadTaskExtraItem var20 : var19.getDownloadTaskExtras()) {
                              var18.putExtra(var20.getDownloadTaskExtraKey(), var20.getDownloadTaskExtraValue());
                           }

                           var4.sendBroadcast(var18);
                        }
                     }
                  }

                  return Unit.a;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }, 3, null
      );
   }

   public fun unRegister(context: Context) {
      Intrinsics.g(var1, "context");
      var var2: PowerScreenReceiver = this.mPowerScreenReceiver;
      if (this.mPowerScreenReceiver != null) {
         this.mPowerScreenReceiver.unRegister();
         var1.unregisterReceiver(var2);
      }

      if (this.mCheckApkUpdateJob != null) {
         DefaultImpls.b(this.mCheckApkUpdateJob, null, 1, null);
      }

      this.mCheckApkUpdateJob = null;
      if (this.mDownloadResourceJob != null) {
         DefaultImpls.b(this.mDownloadResourceJob, null, 1, null);
      }

      this.mDownloadResourceJob = null;
      if (this.mWriteFileJob != null) {
         DefaultImpls.b(this.mWriteFileJob, null, 1, null);
      }

      this.mWriteFileJob = null;
      if (this.mNetChangeWatcher != null) {
         this.mNetChangeWatcher.stopWatcher();
      }

      this.mNetChangeWatcher = null;
   }
}
