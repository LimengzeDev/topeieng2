package com.tpln.network.entity

import android.os.Build
import android.os.Build.VERSION
import android.text.TextUtils
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.MdmUtils
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.network.interfaces.RequestCallBack
import java.io.Serializable
import java.util.HashMap
import java.util.UUID
import java.util.Map.Entry
import kotlin.jvm.internal.Intrinsics

open class RequestEntity<T extends ResponseEntity<?>> : Serializable {
   public final val appId: Int
   public final var content: String?
      internal set
   private final val grayVersion: String
   private final var headers: HashMap<String, String>
   public open var hostType: HostType = HostType.BASE
      internal final set
   private final var httpCallBack: RequestCallBack<Any>?
   public final var isSuffix: Boolean = true
      internal set
   private final val padType: String
   public final var params: HashMap<String, Any>
      internal set
   public final var path: String?
      internal set


   private fun getSuffix(cl: Int): String {
      if (this.isSuffix) {
         var var2: Int = RequestEntity.WhenMappings.$EnumSwitchMapping$0[this.getHostType().ordinal()];
         if (var2 != 1) {
            if (var2 != 2 && var2 != 3 && var2 != 4) {
               throw new NoWhenBranchMatchedException();
            }
         } else {
            switch (var1) {
               case -1:
                  return TPSKV.INSTANCE.getBaseUrlExtra();
               case 0:
               case 1:
               case 2:
               case 4:
               case 5:
               case 6:
               case 12:
               case 16:
               case 17:
               case 19:
               case 20:
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               default:
                  break;
               case 3:
                  return "/english-student-web";
               case 7:
               case 8:
               case 15:
                  return "/common-interface";
               case 9:
               case 11:
               case 14:
               case 18:
                  return "/engApi";
               case 10:
                  return "/app";
               case 13:
                  return "/frenchApi";
            }
         }
      }

      return "";
   }

   public fun addCallBack(callBack: RequestCallBack<Any>?) {
      this.httpCallBack = var1;
   }

   public fun getCallBack(): RequestCallBack<Any>? {
      return this.httpCallBack;
   }

   public fun getChannel(): Int {
      return AppManagerKt.getChannelNumber();
   }

   public fun getHeader(other: HashMap<String, String>?): HashMap<String, String> {
      var var5: HashMap = this.headers;
      this.headers.put("HttpType", this.getHttpType());
      var5.put("deviceName", Build.FINGERPRINT);
      var5.put("versionCode", java.lang.String.valueOf(AppManagerKt.getTpVersionCode()));
      var5.put("appVersion", AppManagerKt.getTpVersionName());
      var5.put("imei", AppManagerKt.getIMEI());
      var5.put("deviceId", AppManagerKt.getDeviceId());
      var5.put("traceID", UUID.randomUUID().toString());
      var var6: TPSKV = TPSKV.INSTANCE;
      var var4: java.lang.String = TPSKV.INSTANCE.getToken();
      var var3: java.lang.String = var4;
      if (TextUtils.equals(var4, "-1")) {
         var3 = "";
      }

      var5.put("authorization", var3);
      var4 = MdmUtils.Companion.getINSTANCE().getMACaddress();
      var3 = var4;
      if (var4 == null) {
         var3 = AppManagerKt.getTpMac();
      }

      var5.put("mac", var3);
      var5.put("Connection", "close");
      var5.put("osVersion", java.lang.String.valueOf(VERSION.SDK_INT));
      if (NetworkUtilsKt.isConnectedBy4G()) {
         if (NetworkUtilsKt.is4GWithUs()) {
            var3 = "2";
         } else {
            var3 = "0";
         }

         var5.put("isWifi", var3);
      } else {
         var5.put("isWifi", "1");
      }

      var5.put("lang", var6.getLanguage());
      if (!TextUtils.isEmpty(var6.getTimeZone())) {
         var5.put("timeZoneId", var6.getTimeZone());
      }

      if (!TextUtils.isEmpty(var6.getCountryCode())) {
         var5.put("countryCode", var6.getCountryCode());
      }

      var5.put("iccid", AppManagerKt.getSim());
      var5.put("channel", AppManagerKt.getChannel());
      var5.put("from", "from");
      if (this.appId == 0) {
         var5.put("appId", "2");
      } else {
         var5.put("appId", java.lang.String.valueOf(this.appId));
      }

      var5.put("padType", this.padType);
      if (!TextUtils.isEmpty(this.grayVersion)) {
         var5.put("gray_version", this.grayVersion);
      }

      if (!TextUtils.isEmpty(var6.getProductType())) {
         var5.put("productPower", var6.getProductType());
      }

      if (AppManagerKt.isInternationChannel()) {
         var5.put("userChoiceLanguage", var6.getUserChoiceLanguage());
         var5.put("registerSource", java.lang.String.valueOf(var6.getRegisterSource()));
      }

      if (var1 != null) {
         for (Entry var10 : var1.entrySet()) {
            var5.put(var10.getKey(), var10.getValue());
         }
      }

      return var5;
   }

   public open fun getHost(): String {
      var var3: java.lang.String = TPSKV.INSTANCE.getBaseUrl();
      var var1: Int = AppManagerKt.getChannelNumber();
      if (!TextUtils.isEmpty(var3)) {
         var1 = -1;
      }

      var var4: StringBuilder = new StringBuilder();
      var var2: Int = RequestEntity.WhenMappings.$EnumSwitchMapping$0[this.getHostType().ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  throw new NoWhenBranchMatchedException();
               }

               if (var1 != 1) {
                  if (var1 != 3) {
                     if (var1 != 5) {
                        var3 = "";
                     } else {
                        var3 = "10.10.0.161:8086/photoApi/";
                     }
                  } else {
                     var3 = "k8s-test-photoapi.tope365.com/photoApi/";
                  }
               } else {
                  var3 = "photoapi.tope365.com/photoApi/";
               }
            } else {
               label80: {
                  if (var1 != 1) {
                     if (var1 == 3) {
                        var3 = "qa-gateway.tope365.com/english-etp-web";
                        break label80;
                     }

                     if (var1 == 5) {
                        var3 = "10.0.3.16:8085";
                        break label80;
                     }
                  }

                  var3 = "gateway.tope365.com/english-etp-web";
               }
            }
         } else {
            label74: {
               if (var1 != 1) {
                  if (var1 == 3) {
                     var3 = "qa-gateway.tope365.com/english-ee-server";
                     break label74;
                  }

                  if (var1 == 5) {
                     var3 = "http://10.0.3.203:8085";
                     break label74;
                  }
               }

               var3 = "gateway.tope365.com/english-ee-server";
            }
         }
      } else {
         switch (var1) {
            case -1:
               break;
            case 0:
               var3 = "qa-ireading-gw.tope365.com";
               break;
            case 1:
            default:
               var3 = "gateway.tope365.com";
               break;
            case 2:
               var3 = "10.0.3.2:8939";
               break;
            case 3:
               var3 = "qa-gateway.tope365.com";
               break;
            case 4:
               var3 = "10.10.0.92:8383";
               break;
            case 5:
               var3 = "10.0.3.59:8939";
               break;
            case 6:
               var3 = "10.0.3.46:8939";
               break;
            case 7:
               var3 = "10.10.0.44:8082";
               break;
            case 8:
               var3 = "10.10.0.155:8080";
               break;
            case 9:
               var3 = "mtreadapp.tope365.com";
               break;
            case 10:
               var3 = "10.10.0.92:8080";
               break;
            case 11:
               var3 = "10.10.0.248:8080";
               break;
            case 12:
               var3 = "10.0.3.7:8080";
               break;
            case 13:
               var3 = "frenchreadapp.tope365.com";
               break;
            case 14:
               var3 = "10.0.3.59:8080";
               break;
            case 15:
               var3 = "10.0.3.38:8081";
               break;
            case 16:
               var3 = "10.0.3.44:8939";
               break;
            case 17:
               var3 = "10.0.3.119:8939";
               break;
            case 18:
               var3 = "10.0.3.203:8089";
               break;
            case 19:
               var3 = "10.0.3.89:8988";
               break;
            case 20:
               var3 = "10.0.3.70:8939";
               break;
            case 21:
               var3 = "10.0.1.81:9999";
               break;
            case 22:
               var3 = "10.0.3.77:8939";
               break;
            case 23:
               var3 = "10.0.3.56:8939";
               break;
            case 24:
               var3 = "10.0.3.116:8939";
               break;
            case 25:
               var3 = "10.0.3.118:8939";
         }
      }

      var4.append(var3);
      var4.append(this.getSuffix(var1));
      return var4.toString();
   }

   public fun getHttpType(): String {
      var var1: Int = AppManagerKt.getChannelNumber();
      var var2: java.lang.String = "http://";
      if (var1 == 1) {
         var2 = "https://";
      }

      return var2;
   }

   public fun getUrl(): String {
      var var3: StringBuilder = new StringBuilder();
      var3.append(this.getHttpType());
      var3.append(this.getHost());
      var var2: java.lang.String = this.path;
      var var1: java.lang.String = null;
      if (this.path != null) {
         if (StringsKt.K(this.path, "/", false, 2, null)) {
            var1 = var2;
         } else {
            var var4: StringBuilder = new StringBuilder();
            var4.append('/');
            var4.append(var2);
            var1 = var4.toString();
         }
      }

      var3.append(var1);
      return var3.toString();
   }

   public fun isSuccess(code: Int): Boolean {
      var var2: Int = RequestEntity.WhenMappings.$EnumSwitchMapping$0[this.getHostType().ordinal()];
      var var3: Boolean = true;
      if (var2 != 1 && var2 != 2 && var2 != 3 && var2 != 4) {
         throw new NoWhenBranchMatchedException();
      } else {
         if (var1 != 0) {
            var3 = false;
         }

         return var3;
      }
   }

   public fun putParams(key: String, value: Any): HashMap<String, Any> {
      Intrinsics.g(var1, "key");
      Intrinsics.g(var2, "value");
      var var3: HashMap = this.params;
      this.params.put(var1, var2);
      return var3;
   }
}
