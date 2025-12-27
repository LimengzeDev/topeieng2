package com.tpln.network.retrofit

import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.network.entity.ErrorEntity
import com.tpln.network.error.ErrorCodeImpl
import com.tpln.network.interfaces.IErrorCode
import kotlin.jvm.internal.Intrinsics
import okhttp3.Interceptor
import okhttp3.MediaType
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.Interceptor.Chain
import org.json.JSONObject

class ErrorInterceptor : Interceptor {
   private final lateinit var errorCode: List<String>
   public final var iErrorCode: IErrorCode? = ErrorCodeImpl.INSTANCE
      internal set
   private final lateinit var loginOutCode: List<String>
   private final lateinit var otherErrorCode: List<String>


   private fun handleCode(code: Int, message: String, url: String) {
      var var5: java.util.List = StringsKt.D0(AppManagerKt.getMetaDataByString("ERROR_CODE"), new java.lang.String[]{","}, false, 0, 6, null);
      this.errorCode = var5;
      if (var5 != null) {
         var var4: Int = var5.size();
         if (var4 != 0) {
            if (var4 != 1) {
               if (var4 == 2) {
                  if (this.errorCode == null) {
                     Intrinsics.x("errorCode");
                     throw null;
                  }

                  this.loginOutCode = StringsKt.D0(this.errorCode.get(0), new java.lang.String[]{"|"}, false, 0, 6, null);
                  if (this.errorCode == null) {
                     Intrinsics.x("errorCode");
                     throw null;
                  }

                  this.otherErrorCode = StringsKt.D0(this.errorCode.get(1), new java.lang.String[]{"|"}, false, 0, 6, null);
               }
            } else {
               if (this.errorCode == null) {
                  Intrinsics.x("errorCode");
                  throw null;
               }

               this.loginOutCode = StringsKt.D0(this.errorCode.get(0), new java.lang.String[]{"|"}, false, 0, 6, null);
               this.otherErrorCode = CollectionsKt.k();
            }
         } else {
            this.loginOutCode = CollectionsKt.k();
            this.otherErrorCode = CollectionsKt.k();
         }

         this.loginOut(var1, var2);
         this.handleError(var1, var2);
      } else {
         Intrinsics.x("errorCode");
         throw null;
      }
   }

   private fun handleError(response: Response): Response {
      var var10000: Exception;
      label140: {
         var var7: ResponseBody;
         try {
            var7 = var1.newBuilder().build().body();
         } catch (Exception var20) {
            var10000 = var20;
            break label140;
         }

         if (var7 == null) {
            return var1;
         }

         var var9: MediaType;
         try {
            var9 = var7.contentType();
         } catch (Exception var19) {
            var10000 = var19;
            break label140;
         }

         if (var9 == null) {
            return var1;
         }

         var var8: java.lang.String;
         try {
            var8 = var7.string();
         } catch (Exception var18) {
            var10000 = var18;
            break label140;
         }

         var var2: Int = 0;
         var var27: java.lang.String = var8;

         label146: {
            var var4: Int;
            try {
               if (!StringsKt.K(var8, "jQuery", false, 2, null)) {
                  break label146;
               }

               var4 = var8.length();
            } catch (Exception var17) {
               var10000 = var17;
               break label140;
            }

            var2 = 0;

            var var24: Int;
            while (true) {
               if (var2 >= var4) {
                  var24 = -1;
                  break;
               }

               label114: {
                  label113: {
                     try {
                        if (var8.charAt(var2) == '(') {
                           break label113;
                        }
                     } catch (Exception var16) {
                        var10000 = var16;
                        break label140;
                     }

                     var3 = false;
                     break label114;
                  }

                  var3 = true;
               }

               if (var3) {
                  var24 = var2;
                  break;
               }

               var2++;
            }

            try {
               var4 = var8.length() - 1;
            } catch (Exception var14) {
               var10000 = var14;
               break label140;
            }

            var2 = -1;
            if (var4 >= 0) {
               var2 = var4;

               while (true) {
                  label97: {
                     label96: {
                        try {
                           if (var8.charAt(var2) == ')') {
                              break label96;
                           }
                        } catch (Exception var15) {
                           var10000 = var15;
                           break label140;
                        }

                        var26 = false;
                        break label97;
                     }

                     var26 = true;
                  }

                  if (var26) {
                     break;
                  }

                  if (var2 - 1 < 0) {
                     var2 = -1;
                     break;
                  }

                  var2 -= 1;
               }
            }

            try {
               var27 = var8.substring(var24 + 1, var2);
               Intrinsics.f(var27, "this as java.lang.String…ing(startIndex, endIndex)");
            } catch (Exception var13) {
               var10000 = var13;
               break label140;
            }

            var2 = 1;
         }

         if (!var2) {
            try {
               var var30: JSONObject = new JSONObject(var27);
               var2 = var30.getInt("code");
               var8 = var30.getString("message");
            } catch (Exception var12) {
               var10000 = var12;
               break label140;
            }

            if (var2 != 200 && var2 != 0) {
               try {
                  Intrinsics.f(var8, "message");
                  this.handleCode(var2, var8, var1.request().url().toString());
                  var var32: StringBuilder = new StringBuilder();
                  var32.append("报错接口===");
                  var32.append(var1.request().url());
                  L.e(var32.toString());
               } catch (Exception var11) {
                  var10000 = var11;
                  break label140;
               }
            }
         }

         try {
            return var1.newBuilder().body(ResponseBody.Companion.create(var27, var9)).build();
         } catch (Exception var10) {
            var10000 = var10;
         }
      }

      var10000.printStackTrace();
      return var1;
   }

   private fun handleError(code: Int, message: String) {
      if (this.otherErrorCode != null) {
         var var4: java.util.List;
         for (java.lang.String var5 : var4) {
            var var3: Boolean;
            if (var5.length() > 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3 && Integer.parseInt(var5) == var1) {
               if (this.iErrorCode != null) {
                  this.iErrorCode.handleError(var1, var2);
               }

               var var8: ErrorEntity = new ErrorEntity();
               var8.setCode(var1);
               var8.setMessage(var2);
               LDBus.INSTANCE.sendSpecial("ld_bus_handle_error", var8);
            }
         }
      } else {
         Intrinsics.x("otherErrorCode");
         throw null;
      }
   }

   private fun loginOut(code: Int, message: String) {
      if (this.loginOutCode != null) {
         var var4: java.util.List;
         for (java.lang.String var5 : var4) {
            var var3: Boolean;
            if (var5.length() > 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3 && Integer.parseInt(var5) == var1) {
               if (this.iErrorCode != null) {
                  this.iErrorCode.loginOut();
               }

               var var8: ErrorEntity = new ErrorEntity();
               var8.setCode(var1);
               var8.setMessage(var2);
               LDBus.INSTANCE.sendSpecial("ld_bus_login_out", var8);
            }
         }
      } else {
         Intrinsics.x("loginOutCode");
         throw null;
      }
   }

   @Throws(java/io/IOException::class)
   public open fun intercept(chain: Chain): Response {
      Intrinsics.g(var1, "chain");
      return this.handleError(var1.proceed(var1.request()));
   }
}
