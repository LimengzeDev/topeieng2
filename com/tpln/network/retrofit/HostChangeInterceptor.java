package com.tpln.network.retrofit

import android.app.Application
import android.content.Context
import android.content.res.AssetManager
import android.os.Build.VERSION
import android.text.TextUtils
import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.network.constants.ConsRequestKt
import com.tpln.network.entity.HostEntity
import com.tpln.network.entity.RequestEntity
import com.tpln.network.webviewext.HelperManagerKt
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStream
import java.io.InputStreamReader
import java.lang.annotation.Annotation
import java.lang.reflect.Method
import java.nio.charset.Charset
import java.nio.charset.StandardCharsets
import java.util.Arrays
import java.util.HashMap
import java.util.Map.Entry
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.StringCompanionObject
import okhttp3.HttpUrl
import okhttp3.Interceptor
import okhttp3.MediaType
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.Interceptor.Chain
import okhttp3.Response.Builder
import okio.Buffer
import retrofit2.Invocation

class HostChangeInterceptor(headers: HashMap<String, String>?) : Interceptor {
   @JvmStatic
   public HostChangeInterceptor.Companion Companion = new HostChangeInterceptor.Companion(null);
   @JvmStatic
   private Lazy<java.lang.String> DEFAULT_HOST$delegate = LazyKt.b(<unrepresentable>.INSTANCE);
   @JvmStatic
   private Lazy<HashMap<java.lang.String, HostEntity>> hostMap$delegate = LazyKt.b(<unrepresentable>.INSTANCE);
   @JvmStatic
   public java.lang.String httpStr = "http://";
   @JvmStatic
   public java.lang.String httpsStr = "https://";

   private final val headers: HashMap<String, String>?

   fun HostChangeInterceptor() {
      this(null, 1, null);
   }

   init {
      this.headers = var1;
   }

   private fun getDefaultResponse(chain: Chain, request: Request, message: String?): Response {
      var var4: Builder = new Builder().code(404);
      var var5: StringCompanionObject = StringCompanionObject.a;
      var var6: java.lang.String = java.lang.String.format("%s==>Exception:%s", Arrays.copyOf(new Object[]{var1.request().url().host(), var3}, 2));
      Intrinsics.f(var6, "format(format, *args)");
      var var7: Builder = var4.message(var6).request(var2);
      var var9: okhttp3.ResponseBody.Companion = ResponseBody.Companion;
      var var8: StringBuilder = new StringBuilder();
      var8.append("");
      var8.append(var3);
      return var7.body(var9.create(var8.toString(), MediaType.Companion.parse("application/json;charset=utf-8"))).protocol(Protocol.HTTP_1_1).build();
   }

   private fun getParams(body: RequestBody?): String {
      if (var1 != null) {
         var var10000: IOException;
         label38: {
            var var2: Charset;
            var var3: Buffer;
            var var4: MediaType;
            try {
               var3 = new Buffer();
               var1.writeTo(var3);
               var2 = StandardCharsets.UTF_8;
               var4 = var1.contentType();
            } catch (IOException var7) {
               var10000 = var7;
               break label38;
            }

            var var8: Charset = var2;
            if (var4 != null) {
               try {
                  var8 = var4.charset(StandardCharsets.UTF_8);
               } catch (IOException var6) {
                  var10000 = var6;
                  break label38;
               }
            }

            if (var8 == null) {
               return "{}";
            }

            try {
               return var3.readString(var8);
            } catch (IOException var5) {
               var10000 = var5;
            }
         }

         var10000.printStackTrace();
      }

      return "{}";
   }

   private fun processChain(chain: Chain, request: Request, url: String): Response {
      var var10000: Exception;
      label67: {
         var var5: HttpUrl;
         try {
            var5 = HttpUrl.Companion.parse(var3);
         } catch (Exception var11) {
            var10000 = var11;
            break label67;
         }

         label60:
         if (var5 == null) {
            try {
               var17 = this.getDefaultResponse(var1, var2, "request httpUrl is null");
            } catch (Exception var9) {
               var10000 = var9;
               break label60;
            }

            return var17;
         } else {
            label68: {
               var var18: Response;
               try {
                  var3 = HelperManagerKt.extractHostToClient(var5.toString());
                  var var4: okhttp3.Request.Builder = var2.newBuilder();
                  Intrinsics.d(var3);
                  var18 = var1.proceed(var4.header("Host", var3).header("X-Online-Host", var3).url(var5).build());
                  if (AppManagerKt.getLoggerEnable() != 1) {
                     return var18;
                  }

                  var14 = var18.body();
               } catch (Exception var10) {
                  var10000 = var10;
                  break label68;
               }

               label49: {
                  if (var14 != null) {
                     try {
                        var19 = var14.string();
                     } catch (Exception var8) {
                        var10000 = var8;
                        break label68;
                     }

                     var3 = var19;
                     if (var19 != null) {
                        break label49;
                     }
                  }

                  var3 = "";
               }

               try {
                  var var20: StringBuilder = new StringBuilder();
                  var20.append(" 网络请求     \n");
                  var20.append(var18.request().method());
                  var20.append(" # ");
                  var20.append(var18.request().url());
                  var20.append("  \n请求参数 : \n ");
                  var20.append(this.getParams(var2.body()));
                  L.il("tp-network", var20.toString());
                  var var21: StringBuilder = new StringBuilder();
                  var21.append(" 网络返回  \n ");
                  var21.append(var3);
                  L.il("tp-network", var21.toString());
                  if (ConsRequestKt.isRequestPrintHeader()) {
                     var var22: StringBuilder = new StringBuilder();
                     var22.append("header:");
                     var22.append(var2.headers());
                     L.il("tp-network", var22.toString());
                  }
               } catch (Exception var7) {
                  var10000 = var7;
                  break label68;
               }

               try {
                  return var18.newBuilder().body(ResponseBody.Companion.create(var3, MediaType.Companion.get("text/plain"))).build();
               } catch (Exception var6) {
                  var10000 = var6;
               }
            }
         }
      }

      return this.getDefaultResponse(var1, var2, var10000.getMessage());
   }

   @Throws(java/io/IOException::class)
   public open fun intercept(chain: Chain): Response {
      Intrinsics.g(var1, "chain");

      var var5: java.lang.String;
      var var6: java.lang.String;
      var var7: Request;
      var var8: java.lang.String;
      try {
         var7 = var1.request();
         var5 = var7.header("apiServiceBusName");
         var8 = Companion.getDEFAULT_HOST();
         var6 = var7.url().toString();
      } catch (HostChangeInterceptor.BaseUrlException var54) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      var var4: java.lang.String = var5;

      label434: {
         try {
            if (!TextUtils.isEmpty(var5)) {
               break label434;
            }

            var57 = var7.tag(Invocation.class) as Invocation;
         } catch (HostChangeInterceptor.BaseUrlException var53) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         var var58: Method;
         if (var57 != null) {
            try {
               var58 = var57.a();
            } catch (HostChangeInterceptor.BaseUrlException var49) {
               throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }
         } else {
            var58 = null;
         }

         if (var58 != null) {
            var var9: Array<Annotation>;
            try {
               var9 = var58.getAnnotations();
            } catch (HostChangeInterceptor.BaseUrlException var48) {
               throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }

            if (var9 != null) {
               var var3: Int;
               try {
                  var3 = var9.length;
               } catch (HostChangeInterceptor.BaseUrlException var47) {
                  throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }

               label411: {
                  for (int var2 = 0; var2 < var3; var2++) {
                     var69 = var9[var2];

                     try {
                        if (var69 is HostMethod) {
                           break label411;
                        }
                     } catch (HostChangeInterceptor.BaseUrlException var52) {
                        throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                     }
                  }

                  var69 = null;
               }

               if (var69 != null) {
                  try {
                     var5 = (var69 as HostMethod).apiServiceBusNameKey();
                  } catch (HostChangeInterceptor.BaseUrlException var46) {
                     throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                  }

                  if (var5 != null) {
                     var4 = var5;
                     break label434;
                  }
               }
            }
         }

         label396:
         if (var58 != null) {
            label394: {
               try {
                  var59 = var58.getDeclaringClass();
                  if (VERSION.SDK_INT >= 24) {
                     break label394;
                  }
               } catch (HostChangeInterceptor.BaseUrlException var51) {
                  throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }

               if (var59 != null) {
                  try {
                     var71 = var59.getAnnotations();
                  } catch (HostChangeInterceptor.BaseUrlException var43) {
                     throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                  }

                  if (var71 != null) {
                     var var56: Int;
                     try {
                        Intrinsics.f(var71, "annotations");
                        var56 = var71.length;
                     } catch (HostChangeInterceptor.BaseUrlException var42) {
                        throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                     }

                     label384: {
                        for (int var55 = 0; var55 < var56; var55++) {
                           var60 = var71[var55];

                           try {
                              if (var60 is HostDomain) {
                                 break label384;
                              }
                           } catch (HostChangeInterceptor.BaseUrlException var50) {
                              throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                           }
                        }

                        var60 = null;
                     }

                     if (var60 != null) {
                        try {
                           var4 = (var60 as HostDomain).apiServiceBusNameKey();
                           break label434;
                        } catch (HostChangeInterceptor.BaseUrlException var41) {
                           throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                        }
                     }
                  }
               }
               break label396;
            }

            if (var59 != null) {
               try {
                  var61 = var59.getDeclaredAnnotation(HostDomain.class);
               } catch (HostChangeInterceptor.BaseUrlException var45) {
                  throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }

               if (var61 != null) {
                  try {
                     var4 = var61.apiServiceBusNameKey();
                     break label434;
                  } catch (HostChangeInterceptor.BaseUrlException var44) {
                     throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                  }
               }
            }
         }

         var4 = null;
      }

      var var10: HashMap;
      var var89: HostChangeInterceptor.Companion;
      try {
         var89 = Companion;
         var10 = HostChangeInterceptor.Companion.access$getHostMap(Companion);
         var72 = this.headers;
      } catch (HostChangeInterceptor.BaseUrlException var40) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      if (var72 != null) {
         try {
            var5 = var72.get("Network_Replace_Key") as java.lang.String;
         } catch (HostChangeInterceptor.BaseUrlException var39) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }
      } else {
         var5 = null;
      }

      try {
         var74 = var10.get(var5) as HostEntity;
      } catch (HostChangeInterceptor.BaseUrlException var38) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      label342: {
         if (var74 != null) {
            try {
               var5 = var74.getHost();
            } catch (HostChangeInterceptor.BaseUrlException var37) {
               throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }

            if (var5 != null) {
               break label342;
            }
         }

         var5 = "";
      }

      try {
         if (!TextUtils.isEmpty(var5)) {
            var6 = StringsKt.E(var6, var8, var5, false, 4, null);
         }
      } catch (HostChangeInterceptor.BaseUrlException var36) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      label327: {
         label439: {
            label440: {
               try {
                  if (!TextUtils.isEmpty(var4)) {
                     break label440;
                  }

                  var90 = HostChangeInterceptor.Companion.access$getHostMap(var89).get("base") as HostEntity;
               } catch (HostChangeInterceptor.BaseUrlException var35) {
                  throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }

               var5 = var6;
               if (var90 == null) {
                  break label327;
               }

               if (var6 != null) {
                  try {
                     var5 = StringsKt.E(var6, var8, var90.getHost(), false, 4, null);
                     break label327;
                  } catch (HostChangeInterceptor.BaseUrlException var34) {
                     throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                  }
               }
               break label439;
            }

            var5 = var6;
            if (var4 == null) {
               break label327;
            }

            try {
               var91 = HostChangeInterceptor.Companion.access$getHostMap(var89).get(var4) as HostEntity;
            } catch (HostChangeInterceptor.BaseUrlException var33) {
               throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }

            var5 = var6;
            if (var91 == null) {
               break label327;
            }

            if (var6 != null) {
               try {
                  var5 = StringsKt.E(var6, var8, var91.getHost(), false, 4, null);
                  break label327;
               } catch (HostChangeInterceptor.BaseUrlException var32) {
                  throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }
            }
         }

         var5 = null;
      }

      label304:
      if (var5 != null) {
         try {
            if (StringsKt.K(var5, "http://", false, 2, null) || StringsKt.K(var5, "https://", false, 2, null)) {
               break label304;
            }
         } catch (HostChangeInterceptor.BaseUrlException var31) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         try {
            if (AppManagerKt.getDebugConfig()) {
               var var78: StringBuilder = new StringBuilder();
               var78.append("http://");
               var78.append(var5);
               var5 = var78.toString();
               break label304;
            }
         } catch (HostChangeInterceptor.BaseUrlException var30) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         try {
            var var77: StringBuilder = new StringBuilder();
            var77.append("https://");
            var77.append(var5);
            var5 = var77.toString();
         } catch (HostChangeInterceptor.BaseUrlException var29) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }
      } else {
         var5 = null;
      }

      try {
         var93 = var7.headers();
         var88 = var7.newBuilder();
      } catch (HostChangeInterceptor.BaseUrlException var28) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      if (var4 != null) {
         try {
            var88.removeHeader("apiServiceBusName:");
         } catch (HostChangeInterceptor.BaseUrlException var27) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }
      }

      try {
         var92 = new HashMap();
         var79 = new RequestEntity().getHeader(this.headers);
         if (ConsRequestKt.isRequestPrintHeader()) {
            var var63: StringBuilder = new StringBuilder();
            var63.append("循环添加header前信息 -> ");
            var63.append(var79);
            Log.e("tp-network", var63.toString());
         }
      } catch (HostChangeInterceptor.BaseUrlException var26) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      var var11: java.util.Iterator;
      try {
         var11 = var79.entrySet().iterator();
      } catch (HostChangeInterceptor.BaseUrlException var23) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      while (true) {
         var var12: Entry;
         try {
            if (!var11.hasNext()) {
               break;
            }

            var12 = var11.next() as Entry;
         } catch (HostChangeInterceptor.BaseUrlException var24) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         label270: {
            if (var12 != null) {
               try {
                  if (var12.getKey() != null && var12.getValue() != null) {
                     break label270;
                  }
               } catch (HostChangeInterceptor.BaseUrlException var25) {
                  throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }
            }

            try {
               var var64: StringBuilder = new StringBuilder();
               var64.append("请求头数据错误：地址为:");
               var64.append(var5);
               var64.append(" ===headers为:");
               var64.append(new RequestEntity().getHeader(this.headers));
               Log.e("HostChangeInterceptor", var64.toString());
            } catch (HostChangeInterceptor.BaseUrlException var22) {
               throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }
         }

         try {
            var6 = var12.getKey() as java.lang.String;
         } catch (HostChangeInterceptor.BaseUrlException var21) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         var4 = var6;
         if (var6 == null) {
            var4 = "";
         }

         try {
            var86 = var12.getValue() as java.lang.String;
         } catch (HostChangeInterceptor.BaseUrlException var20) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         var6 = var86;
         if (var86 == null) {
            var6 = "";
         }

         try {
            var88.addHeader(var4, var6);
            var92.put(var12.getKey(), var12.getValue());
         } catch (HostChangeInterceptor.BaseUrlException var19) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }
      }

      try {
         var87 = var93.iterator();
      } catch (HostChangeInterceptor.BaseUrlException var17) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      label245:
      while (true) {
         try {
            while (true) {
               if (!var87.hasNext()) {
                  break label245;
               }

               var83 = var87.next() as Pair;
               var4 = var83.getFirst() as java.lang.String;
               if (!TextUtils.equals("apiServiceBusName", var4)) {
                  if (var92.containsKey(var4)) {
                     var88.removeHeader(var4);
                  }
                  break;
               }
            }
         } catch (HostChangeInterceptor.BaseUrlException var18) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         try {
            var88.header(var4, var83.getSecond() as java.lang.String);
         } catch (HostChangeInterceptor.BaseUrlException var16) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }
      }

      try {
         var88.removeHeader("authorization");
         var6 = TPSKV.INSTANCE.getToken();
      } catch (HostChangeInterceptor.BaseUrlException var15) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      var4 = var6;

      label224: {
         try {
            if (!TextUtils.equals(var6, "-1")) {
               break label224;
            }
         } catch (HostChangeInterceptor.BaseUrlException var14) {
            throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         var4 = "";
      }

      try {
         var88.addHeader("authorization", var4);
         var85 = var88.build();
      } catch (HostChangeInterceptor.BaseUrlException var13) {
         throw new HostChangeInterceptor.BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      var4 = var5;
      if (var5 == null) {
         var4 = "";
      }

      return this.processChain(var1, var85, var4);
   }

   private class BaseUrlException(mes: String?) : RuntimeException(var1) {
   }

   companion object Companion private constructor() {
      public final val DEFAULT_HOST: String
         public final get() {
            return HostChangeInterceptor.access$getDEFAULT_HOST$delegate$cp().getValue() as java.lang.String;
         }

      private final val hostMap: HashMap<String, HostEntity>
         private final get() {
            return HostChangeInterceptor.access$getHostMap$delegate$cp().getValue() as HashMap<java.lang.String, HostEntity>;
         }

      public const val httpStr: String
      public const val httpsStr: String


      private fun getHost(): HashMap<String, HostEntity> {
         label46: {
            var var2: Any;
            var var14: java.lang.String;
            label44: {
               var var1: Application = AppManagerKt.getApplication();
               var2 = null;
               if (var1 != null) {
                  var var11: Context = var1.getApplicationContext();
                  if (var11 != null) {
                     var var12: AssetManager = var11.getAssets();
                     if (var12 != null) {
                        var var13: InputStream = var12.open("host.json");
                        if (var13 != null) {
                           var var15: InputStreamReader = new InputStreamReader(var13, Charsets.b);
                           var var16: BufferedReader;
                           if (var15 is BufferedReader) {
                              var16 = var15 as BufferedReader;
                           } else {
                              var16 = new BufferedReader(var15, 8192);
                           }

                           var var19: java.lang.String;
                           try {
                              var19 = TextStreamsKt.c(var16);
                           } catch (java.lang.Throwable var6) {
                              var var3: java.lang.Throwable = var6;

                              try {
                                 throw var3;
                              } catch (java.lang.Throwable var5) {
                                 CloseableKt.a(var16, var6);
                              }
                           }

                           CloseableKt.a(var16, null);
                           var14 = var19;
                           break label44;
                        }
                     }
                  }
               }

               var14 = null;
            }

            var var20: HashMap = new HashMap();
            if (var14 != null) {
               var var4: Gson = JsonUtil.INSTANCE.getMMapGson();
               if (var4 != null) {
                  var2 = var4.fromJson(var14, (new TypeToken<HashMap<java.lang.String, HashMap<java.lang.String, HostEntity>>>() {
                  }).getType());
               }

               var var17: HashMap = var2 as HashMap;
               if (var2 as HashMap != null) {
                  var var18: HashMap = var17.get(AppManagerKt.getNetworkEnv()) as HashMap;
                  if (var18 != null) {
                     var20.putAll(var18);
                  }
               }
            }

            return var20;
         }
      }

      internal fun getDomainMap(): HashMap<String, HostEntity> {
         return this.getHostMap();
      }

      public fun putUrls(map: HashMap<String, HostEntity>) {
         Intrinsics.g(var1, "map");

         for (Entry var2 : var1.entrySet()) {
            HostChangeInterceptor.Companion
               .getHostMap()
               .put((java.lang.String)var2.getKey(), new HostEntity((var2.getValue() as HostEntity).getHost(), (var2.getValue() as HostEntity).getSuffix()));
         }
      }
   }
}
