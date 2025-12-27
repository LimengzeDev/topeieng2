package com.tpln.network

import android.app.Application
import android.content.Context
import android.text.TextUtils
import com.alibaba.sdk.android.httpdns.HTTPDNSResult
import com.alibaba.sdk.android.httpdns.HttpDns
import com.alibaba.sdk.android.httpdns.HttpDnsService
import com.alibaba.sdk.android.httpdns.InitConfig
import com.alibaba.sdk.android.httpdns.RequestIpType
import com.alibaba.sdk.android.httpdns.InitConfig.Builder
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog
import com.tpln.core.utils.AppManagerKt
import com.tpln.network.webviewext.HelperManagerKt
import java.net.InetAddress
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import okhttp3.Dns
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class AliyunDnsResolver private constructor() : Dns {
   @JvmStatic
   public AliyunDnsResolver.Companion Companion = new AliyunDnsResolver.Companion(null);
   @JvmStatic
   private Lazy<AliyunDnsResolver> instance$delegate = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, <unrepresentable>.INSTANCE);
   @JvmStatic
   private boolean isEnable;

   private final val cacheManager: HttpDnsCacheManager = new HttpDnsCacheManager()
   private final lateinit var httpDnsService: HttpDnsService

   init {
      HttpDns.init("127873", this.buildInitConfig());
      if (AppManagerKt.getDebugConfig()) {
         HttpDnsLog.enable(true);
      }
   }

   private fun buildInitConfig(): InitConfig {
      var var1: InitConfig = new Builder()
         .setEnableHttps(true)
         .setTimeout(2000)
         .setEnableCacheIp(true)
         .setEnableExpiredIp(true)
         .configCacheTtlChanger(a.a)
         .build();
      Intrinsics.f(var1, "Builder()\n            //…nt配置\n            .build()");
      return var1;
   }

   @JvmStatic
   fun `buildInitConfig$lambda-0`(var0: java.lang.String, var1: RequestIpType, var2: Int): Int {
      if (!TextUtils.equals(var0, "gateway.tope365.com")
         && !TextUtils.equals(var0, "chin-gw.tope365.com")
         && !TextUtils.equals(var0, "game.tope365.com")
         && !TextUtils.equals(var0, "platform-gateway.tope365.com")
         && !TextUtils.equals(var0, "prod-parent-personalcover.tope365.com")
         && !TextUtils.equals(var0, "prod-new-student.tope365.com")
         && !TextUtils.equals(var0, "prod-application-market.tope365.com")) {
         Intrinsics.f(var0, "host");
         if (!StringsKt.K(var0, "qa", false, 2, null) && !StringsKt.K(var0, "dev", false, 2, null)) {
            var2 = var2 * 60 * 6;
         } else {
            var2 = var2 * 60 * 24;
         }
      } else {
         var2 = var2 * 60 * 2;
      }

      return var2;
   }

   private fun extractHost(input: String): String? {
      return HelperManagerKt.extractHostToClient(var1);
   }

   private fun getHttpDnsService(): HttpDnsService {
      if (this.httpDnsService == null) {
         var var1: Application = AppManagerKt.getApplication();
         var var2: Context;
         if (var1 != null) {
            var2 = var1.getApplicationContext();
         } else {
            var2 = null;
         }

         var var3: HttpDnsService = HttpDns.getService(var2, "127873", "a8747283c2a9116d716d3667f9a9658d");
         Intrinsics.f(var3, "getService(application?.…P_DNS_APP_ID, SECRET_KEY)");
         this.httpDnsService = var3;
      }

      if (this.httpDnsService != null) {
         return this.httpDnsService;
      } else {
         Intrinsics.x("httpDnsService");
         throw null;
      }
   }

   private suspend fun getIps(hostname: String): List<InetAddress> {
      var var4: java.util.List = this.cacheManager.getCachedIp(var1);
      var var5: java.util.List = var4;
      if (var4 == null) {
         var var6: java.util.List = Dns.SYSTEM.lookup(var1);
         var4 = var6;
         if (var6.isEmpty() xor true) {
            var var10: java.util.Iterator = var6.iterator();

            var var7: java.lang.String;
            do {
               var var3: Boolean = var10.hasNext();
               var5 = null;
               if (!var3) {
                  break;
               }

               var5 = (java.util.List)var10.next();
               var7 = (var5 as InetAddress).getHostAddress();
               Intrinsics.f(var7, "address.hostAddress");
            } while (!StringsKt.P(var7, "127.0.0.1", false, 2, null));

            var4 = var6;
            if (var5 != null) {
               var var8: Any = this.resolveWithRetry(var1, var2);
               if (var8 === IntrinsicsKt.d()) {
                  return var8;
               }

               var4 = var8 as java.util.List;
            }
         }

         var5 = var4;
         if (var4 === IntrinsicsKt.d()) {
         }
      }

      return var5;
   }

   private fun processResult(result: HTTPDNSResult?, hostname: String): List<InetAddress> {
      var var3: ArrayList = new ArrayList();
      if (var1 != null) {
         var var5: Array<java.lang.String> = var1.getIps();
         Intrinsics.f(var5, "it.ips");
         var var6: java.util.Iterator = ArraysKt.l0(var5).iterator();

         while (var6.hasNext()) {
            var var4: InetAddress = InetAddress.getByName(var6.next() as java.lang.String);
            Intrinsics.f(var4, "getByName(ip)");
            var3.add(var4);
         }

         var var7: java.lang.String = this.extractHost(var2);
         if (var7 != null) {
            this.cacheManager.updateCache(var7, var3);
         }
      }

      var var8: Any = var3;
      if (var3.isEmpty()) {
         var8 = CollectionsKt.k();
      }

      return (java.util.List<InetAddress>)var8;
   }

   private suspend fun resolveWithRetry(hostname: String): List<InetAddress> {
      return retryIO$default(
         this,
         3,
         0L,
         new Function1<Continuation<? super java.util.List<? extends InetAddress>>, Object>(this, var1, null) {
            final java.lang.String $hostname;
            int label;
            final AliyunDnsResolver this$0;

            {
               super(1, var3);
               this.this$0 = var1;
               this.$hostname = var2;
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
               return new <anonymous constructor>(this.this$0, this.$hostname, var1);
            }

            @Nullable
            public final Object invoke(@Nullable Continuation<? super java.util.List<? extends InetAddress>> var1) {
               return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               IntrinsicsKt.d();
               if (this.label == 0) {
                  ResultKt.b(var1);
                  AliyunDnsResolver.Companion.setEnable(true);
                  return AliyunDnsResolver.access$processResult(
                     this.this$0,
                     AliyunDnsResolver.access$getHttpDnsService(this.this$0).getHttpDnsResultForHostSync(this.$hostname, RequestIpType.auto),
                     this.$hostname
                  );
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         },
         var2,
         2,
         null
      );
   }

   private suspend fun <T> retryIO(times: Int, delayMillis: Long, block: (Continuation<T>) -> Any?): T {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 5
      // 002: instanceof com/tpln/network/AliyunDnsResolver$retryIO$1
      // 005: ifeq 031
      // 008: aload 5
      // 00a: checkcast com/tpln/network/AliyunDnsResolver$retryIO$1
      // 00d: astore 10
      // 00f: aload 10
      // 011: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.label I
      // 014: istore 6
      // 016: iload 6
      // 018: ldc_w -2147483648
      // 01b: iand
      // 01c: ifeq 031
      // 01f: aload 10
      // 021: iload 6
      // 023: ldc_w -2147483648
      // 026: iadd
      // 027: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.label I
      // 02a: aload 10
      // 02c: astore 5
      // 02e: goto 03d
      // 031: new com/tpln/network/AliyunDnsResolver$retryIO$1
      // 034: dup
      // 035: aload 0
      // 036: aload 5
      // 038: invokespecial com/tpln/network/AliyunDnsResolver$retryIO$1.<init> (Lcom/tpln/network/AliyunDnsResolver;Lkotlin/coroutines/Continuation;)V
      // 03b: astore 5
      // 03d: aload 5
      // 03f: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.result Ljava/lang/Object;
      // 042: astore 10
      // 044: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.d ()Ljava/lang/Object;
      // 047: astore 12
      // 049: aload 5
      // 04b: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.label I
      // 04e: istore 6
      // 050: iload 6
      // 052: ifeq 0d6
      // 055: iload 6
      // 057: bipush 1
      // 058: if_icmpeq 0a4
      // 05b: iload 6
      // 05d: bipush 2
      // 05e: if_icmpeq 07a
      // 061: iload 6
      // 063: bipush 3
      // 064: if_icmpne 06f
      // 067: aload 10
      // 069: invokestatic kotlin/ResultKt.b (Ljava/lang/Object;)V
      // 06c: goto 1a8
      // 06f: new java/lang/IllegalStateException
      // 072: dup
      // 073: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 076: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 079: athrow
      // 07a: aload 5
      // 07c: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.I$1 I
      // 07f: istore 6
      // 081: aload 5
      // 083: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.I$0 I
      // 086: istore 1
      // 087: aload 5
      // 089: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.J$0 J
      // 08c: lstore 8
      // 08e: aload 5
      // 090: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.L$0 Ljava/lang/Object;
      // 093: checkcast kotlin/jvm/functions/Function1
      // 096: astore 4
      // 098: aload 10
      // 09a: invokestatic kotlin/ResultKt.b (Ljava/lang/Object;)V
      // 09d: aload 4
      // 09f: astore 10
      // 0a1: goto 16d
      // 0a4: aload 5
      // 0a6: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.I$1 I
      // 0a9: istore 6
      // 0ab: aload 5
      // 0ad: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.I$0 I
      // 0b0: istore 1
      // 0b1: aload 5
      // 0b3: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.J$0 J
      // 0b6: lstore 2
      // 0b7: aload 5
      // 0b9: getfield com/tpln/network/AliyunDnsResolver$retryIO$1.L$0 Ljava/lang/Object;
      // 0bc: checkcast kotlin/jvm/functions/Function1
      // 0bf: astore 11
      // 0c1: aload 10
      // 0c3: invokestatic kotlin/ResultKt.b (Ljava/lang/Object;)V
      // 0c6: goto 121
      // 0c9: astore 4
      // 0cb: aload 5
      // 0cd: astore 4
      // 0cf: aload 11
      // 0d1: astore 10
      // 0d3: goto 138
      // 0d6: aload 10
      // 0d8: invokestatic kotlin/ResultKt.b (Ljava/lang/Object;)V
      // 0db: iload 1
      // 0dc: bipush 1
      // 0dd: isub
      // 0de: istore 6
      // 0e0: bipush 0
      // 0e1: istore 1
      // 0e2: iload 1
      // 0e3: iload 6
      // 0e5: if_icmpge 183
      // 0e8: aload 5
      // 0ea: aload 4
      // 0ec: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.L$0 Ljava/lang/Object;
      // 0ef: aload 5
      // 0f1: lload 2
      // 0f2: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.J$0 J
      // 0f5: aload 5
      // 0f7: iload 6
      // 0f9: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.I$0 I
      // 0fc: aload 5
      // 0fe: iload 1
      // 0ff: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.I$1 I
      // 102: aload 5
      // 104: bipush 1
      // 105: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.label I
      // 108: aload 4
      // 10a: aload 5
      // 10c: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 111: astore 11
      // 113: aload 11
      // 115: astore 10
      // 117: aload 11
      // 119: aload 12
      // 11b: if_acmpne 121
      // 11e: aload 12
      // 120: areturn
      // 121: aload 10
      // 123: areturn
      // 124: astore 10
      // 126: iload 1
      // 127: istore 7
      // 129: iload 6
      // 12b: istore 1
      // 12c: iload 7
      // 12e: istore 6
      // 130: aload 4
      // 132: astore 10
      // 134: aload 5
      // 136: astore 4
      // 138: aload 4
      // 13a: aload 10
      // 13c: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.L$0 Ljava/lang/Object;
      // 13f: aload 4
      // 141: lload 2
      // 142: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.J$0 J
      // 145: aload 4
      // 147: iload 1
      // 148: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.I$0 I
      // 14b: aload 4
      // 14d: iload 6
      // 14f: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.I$1 I
      // 152: aload 4
      // 154: bipush 2
      // 155: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.label I
      // 158: aload 4
      // 15a: astore 5
      // 15c: lload 2
      // 15d: lstore 8
      // 15f: lload 2
      // 160: aload 4
      // 162: invokestatic kotlinx/coroutines/DelayKt.a (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 165: aload 12
      // 167: if_acmpne 16d
      // 16a: aload 12
      // 16c: areturn
      // 16d: iload 6
      // 16f: bipush 1
      // 170: iadd
      // 171: istore 7
      // 173: lload 8
      // 175: lstore 2
      // 176: aload 10
      // 178: astore 4
      // 17a: iload 1
      // 17b: istore 6
      // 17d: iload 7
      // 17f: istore 1
      // 180: goto 0e2
      // 183: aload 5
      // 185: aconst_null
      // 186: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.L$0 Ljava/lang/Object;
      // 189: aload 5
      // 18b: bipush 3
      // 18c: putfield com/tpln/network/AliyunDnsResolver$retryIO$1.label I
      // 18f: aload 4
      // 191: aload 5
      // 193: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 198: astore 4
      // 19a: aload 4
      // 19c: astore 10
      // 19e: aload 4
      // 1a0: aload 12
      // 1a2: if_acmpne 1a8
      // 1a5: aload 12
      // 1a7: areturn
      // 1a8: aload 10
      // 1aa: areturn
   }

   public fun clearCache(hostname: String) {
      Intrinsics.g(var1, "hostname");
      var1 = this.extractHost(var1);
      if (var1 != null) {
         this.cacheManager.clearIp(var1);
      }
   }

   public fun hostToDns(input: String?): String? {
      var var2: Boolean;
      if (var1 != null && !StringsKt.x(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var2) {
         return null;
      } else {
         var1 = this.extractHost(var1);
         return if (var1 == null)
            null
            else
            BuildersKt.f(null, new Function2<CoroutineScope, Continuation<? super java.lang.String>, Object>(this, var1, null) {
               final java.lang.String $host;
               int label;
               final AliyunDnsResolver this$0;

               {
                  super(2, var3);
                  this.this$0 = var1;
                  this.$host = var2;
               }

               @NotNull
               public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                  return new <anonymous constructor>(this.this$0, this.$host, var2);
               }

               @Nullable
               public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super java.lang.String> var2) {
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
                     var var3: CoroutineDispatcher = Dispatchers.b();
                     var1 = new Function2<CoroutineScope, Continuation<? super java.lang.String>, Object>(this.this$0, this.$host, null) {
                        final java.lang.String $host;
                        int label;
                        final AliyunDnsResolver this$0;

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                           return null;
                        }

                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super java.lang.String> var2) {
                           return null;
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object var1) {
                           return null;
                        }
                     };
                     this.label = 1;
                     var3 = (CoroutineDispatcher)BuildersKt.g(var3, var1, this);
                     var1 = var3;
                     if (var3 === var4) {
                        return var4;
                     }
                  }

                  return var1;
               }
            }, 1, null) as java.lang.String;
      }
   }

   public open fun lookup(hostname: String): List<InetAddress> {
      Intrinsics.g(var1, "hostname");
      return BuildersKt.f(null, new Function2<CoroutineScope, Continuation<? super java.util.List<? extends InetAddress>>, Object>(this, var1, null) {
         final java.lang.String $hostname;
         int label;
         final AliyunDnsResolver this$0;

         {
            super(2, var3);
            this.this$0 = var1;
            this.$hostname = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.this$0, this.$hostname, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super java.util.List<? extends InetAddress>> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            label38: {
               var var4: Any = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     ResultKt.b(var1);
                  } catch (Exception var7) {
                     break label38;
                  }
               } else {
                  ResultKt.b(var1);

                  var var10: Any;
                  try {
                     var1 = this.this$0;
                     var10 = this.$hostname;
                     this.label = 1;
                     var10 = AliyunDnsResolver.access$getIps(var1, (java.lang.String)var10, this);
                  } catch (Exception var6) {
                     break label38;
                  }

                  var1 = (AliyunDnsResolver)var10;
                  if (var10 === var4) {
                     return var4;
                  }
               }

               try {
                  return var1 as java.util.List;
               } catch (Exception var5) {
               }
            }

            AliyunDnsResolver.access$getCacheManager$p(this.this$0).clearIp(this.$hostname);
            return Dns.SYSTEM.lookup(this.$hostname);
         }
      }, 1, null) as java.util.List<InetAddress>;
   }

   companion object Companion private constructor() {
      public final val instance: AliyunDnsResolver
         public final get() {
            return AliyunDnsResolver.access$getInstance$delegate$cp().getValue() as AliyunDnsResolver;
         }

      public final var isEnable: Boolean
         internal set

   }
}
