package com.tpln.netty.net

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.netty.TpNettyConstants
import com.tpln.netty.util.NetUti
import java.io.IOException
import java.util.Objects
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.Request.Builder
import okhttp3.RequestBody.Companion
import org.jetbrains.annotations.NotNull
import org.json.JSONArray
import org.json.JSONObject

internal class ApiService {
   private final var mBaseUrl: String = ""
   private final val mOkHttpClient: OkHttpClient by LazyKt.b(<unrepresentable>.INSTANCE)
      private final get() {
         return this.mOkHttpClient$delegate.getValue() as OkHttpClient;
      }



   private fun saveHost(hosts: RespGetNettyHost, cluster: String) {
      var var3: JSONArray = new JSONArray();
      var var7: java.util.List = var1.getData();
      if (var7 != null) {
         for (Host var8 : var7) {
            var var5: JSONObject = new JSONObject();
            var5.put("host", var8.getIp());
            var5.put("port", var8.getPort());
            var3.put(var5);
            var var6: NetUti = NetUti.INSTANCE;
            var var13: StringBuilder = new StringBuilder();
            var13.append("host:");
            var13.append(var8.getIp());
            var13.append(" port:");
            var13.append(var8.getPort());
            var6.nettLog(var13.toString());
         }
      }

      var var9: TPS = TPS.INSTANCE;
      var var12: StringBuilder = new StringBuilder();
      var12.append("netty_host_");
      var12.append(var2);
      var2 = var12.toString();
      var var11: java.lang.String = var3.toString();
      Intrinsics.f(var11, "hostsArr.toString()");
      var9.set(var2, var11);
   }

   public fun getHost(cluster: String): Pair<String, String>? {
      Intrinsics.g(var1, "cluster");
      var var4: TPS = TPS.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append("netty_host_");
      var3.append(var1);
      var1 = var4.get(var3.toString(), "") as java.lang.String;
      var var2: Boolean;
      if (var1.length() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         return null;
      } else {
         var var6: JSONArray = new JSONArray(var1);
         if (var6.length() == 0) {
            return null;
         } else {
            var var7: Any = var6.get(0);
            Objects.requireNonNull(var7, "null cannot be cast to non-null type org.json.JSONObject");
            return new Pair((var7 as JSONObject).getString("host"), (var7 as JSONObject).getString("port"));
         }
      }
   }

   public fun requireHost(cluster: String, callBack: (Pair<String, String>?) -> Unit) {
      Intrinsics.g(var1, "cluster");
      Intrinsics.g(var2, "callBack");
      var var3: Boolean;
      if (this.mBaseUrl.length() == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         var var5: JSONObject = new JSONObject();
         var5.put("cluster", var1);
         var var4: Companion = RequestBody.Companion;
         var var9: java.lang.String = var5.toString();
         Intrinsics.f(var9, "jsonObj.toString()");
         var var7: RequestBody = var4.create(var9, MediaType.Companion.parse("application/json; charset=utf-8"));
         var var6: Builder = new Builder();
         var var10: StringBuilder = new StringBuilder();
         var10.append(this.mBaseUrl);
         var10.append("api/nameserver/client/list/v2");
         this.getMOkHttpClient()
            .newCall(var6.url(var10.toString()).addHeader("Authorization", TpNettyConstants.INSTANCE.getAuthorization()).post(var7).build())
            .enqueue(new Callback(this, var1, var2) {
               final Function1<Pair<java.lang.String, java.lang.String>, Unit> $callBack;
               final java.lang.String $cluster;
               final ApiService this$0;

               {
                  this.this$0 = var1;
                  this.$cluster = var2;
                  this.$callBack = var3;
               }

               public void onFailure(@NotNull Call var1, @NotNull IOException var2) {
                  Intrinsics.g(var1, "call");
                  Intrinsics.g(var2, "e");
                  var var3: NetUti = NetUti.INSTANCE;
                  var var4: StringBuilder = new StringBuilder();
                  var4.append("调用获取host接口失败，\t");
                  var4.append(var2.getMessage());
                  var3.nettLog(var4.toString());
                  this.this$0.requireRegistrationCode(this.$cluster, this.$callBack);
               }

               public void onResponse(@NotNull Call var1, @NotNull Response var2) {
                  Intrinsics.g(var1, "call");
                  Intrinsics.g(var2, "response");
                  NetUti.INSTANCE.nettLog("调用获取host接口成功");
                  var var5: ResponseBody = var2.body();
                  var var6: java.lang.String;
                  if (var5 != null) {
                     var6 = var5.string();
                  } else {
                     var6 = null;
                  }

                  try {
                     var var7: Any = new Gson().fromJson(var6, (new TypeToken<RespGetNettyHost>() {
                     }).getType());
                     Intrinsics.f(var7, "Gson().fromJson(resp, type)");
                     ApiService.access$saveHost(this.this$0, var7 as RespGetNettyHost, this.$cluster);
                     this.this$0.requireRegistrationCode(this.$cluster, this.$callBack);
                  } catch (Exception var4) {
                     var4.printStackTrace();
                  }
               }
            });
      } else {
         throw new Exception("请先调用TpNetty.init()设置网络环境");
      }
   }

   public fun requireRegistrationCode(cluster: String, callBack: ((Pair<String, String>?) -> Unit)?) {
      Intrinsics.g(var1, "cluster");
      var var10: Boolean;
      if (this.mBaseUrl.length() == 0) {
         var10 = true;
      } else {
         var10 = false;
      }

      if (!var10) {
         var var7: JSONObject = new JSONObject();
         var var9: TPSKV = TPSKV.INSTANCE;
         var var8: java.lang.Long = StringsKt.m(TPSKV.INSTANCE.getImei());
         var var5: Long;
         if (var8 != null) {
            var5 = var8;
         } else {
            var5 = -1L;
         }

         var7.put("deviceId", var5);
         if (var9.getStudentId().length() == 0) {
            var10 = true;
         } else {
            var10 = false;
         }

         if (var10) {
            NetUti.INSTANCE.nettLog("没有获取到学生id，中止连接");
         } else {
            var7.put("userId", var9.getStudentId());
            var var15: Companion = RequestBody.Companion;
            var var12: java.lang.String = var7.toString();
            Intrinsics.f(var12, "jsonObj.toString()");
            var var16: RequestBody = var15.create(var12, MediaType.Companion.parse("application/json; charset=utf-8"));
            var var13: Builder = new Builder();
            var var17: StringBuilder = new StringBuilder();
            var17.append(this.mBaseUrl);
            var17.append("api/nameserver/client/registration-code");
            this.getMOkHttpClient()
               .newCall(var13.url(var17.toString()).addHeader("Authorization", TpNettyConstants.INSTANCE.getAuthorization()).post(var16).build())
               .enqueue(new Callback(var2, this, var1) {
                  final Function1<Pair<java.lang.String, java.lang.String>, Unit> $callBack;
                  final java.lang.String $cluster;
                  final ApiService this$0;

                  {
                     this.$callBack = var1;
                     this.this$0 = var2;
                     this.$cluster = var3;
                  }

                  public void onFailure(@NotNull Call var1, @NotNull IOException var2) {
                     Intrinsics.g(var1, "call");
                     Intrinsics.g(var2, "e");
                     var var4: NetUti = NetUti.INSTANCE;
                     var var3: StringBuilder = new StringBuilder();
                     var3.append("调用RegistrationCode接口失败，中止连接\t");
                     var3.append(var2.getMessage());
                     var4.nettLog(var3.toString());
                  }

                  // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                  public void onResponse(@NotNull Call var1, @NotNull Response var2) {
                     Intrinsics.g(var1, "call");
                     Intrinsics.g(var2, "response");
                     var var9: ResponseBody = var2.body();
                     var var10: java.lang.String;
                     if (var9 != null) {
                        var10 = var9.string();
                     } else {
                        var10 = null;
                     }

                     var var13: NetUti = NetUti.INSTANCE;
                     var var3: StringBuilder = new StringBuilder();
                     var3.append("调用RegistrationCode接口成功 - ");
                     var3.append(var10);
                     var13.nettLog(var3.toString());
                     if (var10 != null) {
                        var var15: Function1 = this.$callBack;
                        var var5: ApiService = this.this$0;
                        var var4: java.lang.String = this.$cluster;

                        var var10000: Exception;
                        label39: {
                           try {
                              var var6: JSONObject = new JSONObject(var10);
                              if (!var6.has("data")) {
                                 return;
                              }

                              var var11: TpNettyConstants = TpNettyConstants.INSTANCE;
                              TpNettyConstants.INSTANCE.setRegistrationCode(var6.getString("data"));
                              var var17: StringBuilder = new StringBuilder();
                              var17.append("获取RegistrationCode成功 - ");
                              var17.append(var11.getRegistrationCode());
                              var13.nettLog(var17.toString());
                           } catch (Exception var8) {
                              var10000 = var8;
                              break label39;
                           }

                           if (var15 == null) {
                              return;
                           }

                           try {
                              var15.invoke(var5.getHost(var4));
                              return;
                           } catch (Exception var7) {
                              var10000 = var7;
                           }
                        }

                        var var12: NetUti = NetUti.INSTANCE;
                        var3 = new StringBuilder();
                        var3.append("解析RegistrationCode，中止连接\t");
                        var3.append(var10000.getMessage());
                        var12.nettLog(var3.toString());
                        var10000.printStackTrace();
                     }
                  }
               });
         }
      } else {
         throw new Exception("请先调用TpNetty.init()设置网络环境");
      }
   }

   public fun setNetType() {
      var var2: java.lang.String;
      label31: {
         var2 = AppManagerKt.getNetworkEnv();
         switch (var2.hashCode()) {
            case -879226030:
               if (var2.equals("tclsea")) {
                  var2 = TpNettyConstants.INSTANCE.getBaseUrlSeaOnline();
                  break label31;
               }
               break;
            case 3600:
               if (var2.equals("qa")) {
                  var2 = TpNettyConstants.INSTANCE.getBaseUrlQa();
                  break label31;
               }
               break;
            case 99349:
               if (var2.equals("dev")) {
                  var2 = TpNettyConstants.INSTANCE.getBaseUrlDev();
                  break label31;
               }
               break;
            case 1090594823:
               if (var2.equals("release")) {
                  var2 = TpNettyConstants.INSTANCE.getBaseUrlOnline();
                  break label31;
               }
               break;
            case 1172346082:
               if (var2.equals("tclseaqa")) {
                  var2 = TpNettyConstants.INSTANCE.getBaseUrlSeaQa();
                  break label31;
               }
            default:
         }

         var2 = TpNettyConstants.INSTANCE.getBaseUrlOnline();
      }

      this.mBaseUrl = var2;
   }
}
