package com.tpln.core.utils.gson

import android.os.Build.VERSION
import android.text.TextUtils
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonElement
import com.google.gson.JsonParser
import com.google.gson.JsonSyntaxException
import com.google.gson.internal.bind.ObjectTypeAdapter
import com.tpln.core.exts.UtilExtsKt
import java.lang.reflect.Field
import java.lang.reflect.Type
import java.util.ArrayList
import java.util.Collections
import java.util.HashMap
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.TypeIntrinsics
import org.json.JSONObject

object JsonUtil private constructor() {
   @JvmStatic
   public JsonUtil INSTANCE;

   private final var mDisableHtmlGson: Gson? = new GsonBuilder().disableHtmlEscaping().create()
   private final var mGson: Gson? = new Gson()
   public final var mMapGson: Gson?
      internal set

   @JvmStatic
   fun {
      var var0: JsonUtil = new JsonUtil();
      INSTANCE = var0;
      mMapGson = var0.getMapGson();
   }


   private fun addIndentBlank(sb: StringBuilder, indent: Int) {
      for (int var3 = 0; var3 < var2; var3++) {
         var1.append('\t');
      }
   }

   private fun getDisableHtmlGson(): Gson? {
      if (mDisableHtmlGson == null) {
         mDisableHtmlGson = new GsonBuilder().disableHtmlEscaping().create();
      }

      return mDisableHtmlGson;
   }

   private fun getMapGson(): Gson? {
      var var3: Gson = new GsonBuilder().create();
      if (VERSION.SDK_INT < 31) {
         var var10000: Exception;
         label58: {
            var var6: Array<Class>;
            var var12: Field;
            try {
               var12 = Gson.class.getDeclaredField("factories");
               var12.setAccessible(true);
               var12 = (Field)var12.get(var3);
               var6 = Collections.class.getDeclaredClasses();
               Intrinsics.f(var6, "declaredClasses");
            } catch (Exception var11) {
               var10000 = var11;
               break label58;
            }

            var var1: Int = 0;

            var var2: Int;
            try {
               var2 = var6.length;
            } catch (Exception var9) {
               var10000 = var9;
               break label58;
            }

            while (true) {
               if (var1 >= var2) {
                  return var3;
               }

               var var5: Class = var6[var1];

               try {
                  if (Intrinsics.b("java.util.Collections$UnmodifiableList", var5.getName())) {
                     var var17: Field = var5.getDeclaredField("list");
                     var17.setAccessible(true);
                     var12 = (Field)var17.get(var12);
                     break;
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  break label58;
               }

               var1++;
            }

            if (var12 != null) {
               try {
                  var var14: java.util.List = TypeIntrinsics.c(var12);
                  var14.set(var14.indexOf(ObjectTypeAdapter.FACTORY), GsonTypeAdapter.Companion.getFACTORY());
                  return var3;
               } catch (Exception var8) {
                  var10000 = var8;
               }
            } else {
               try {
                  throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.google.gson.TypeAdapterFactory>");
               } catch (Exception var7) {
                  var10000 = var7;
               }
            }
         }

         var10000.printStackTrace();
      }

      return var3;
   }

   public fun formatJson(jsonStr: String?): String {
      var var2: StringBuilder = new StringBuilder();
      if (var1 != null) {
         var var3: Unit = UtilExtsKt.notnullTo(var1, new Function0<Unit>(var1, var2) {
            final java.lang.String $jsonStr;
            final StringBuilder $sb;

            {
               super(0);
               this.$jsonStr = var1;
               this.$sb = var2;
            }

            public final void invoke() {
               var var8: java.lang.String = this.$jsonStr;
               var var5: Int = 0;
               var var6: Char = 0;
               var var2: Boolean = false;
               var var3: Int = 0;

               while (var5 < var8.length()) {
                  var var1: Char = var8.charAt(var5);
                  var var7: Boolean;
                  var var9: Int;
                  if (var1 == '"') {
                     var var4: Boolean = var2;
                     if (var6 != '\\') {
                        var4 = var2 xor true;
                     }

                     this.$sb.append(var1);
                     var7 = var4;
                     var9 = var3;
                  } else {
                     var var10: Boolean;
                     if (var1 != '{' && var1 != '[') {
                        var10 = false;
                     } else {
                        var10 = true;
                     }

                     if (var10) {
                        this.$sb.append(var1);
                        var7 = var2;
                        var9 = var3;
                        if (!var2) {
                           this.$sb.append('\n');
                           var9 = var3 + 1;
                           JsonUtil.access$addIndentBlank(JsonUtil.INSTANCE, this.$sb, var3 + 1);
                           var7 = var2;
                        }
                     } else {
                        if (var1 == '}') {
                           var10 = true;
                        } else if (var1 == ']') {
                           var10 = true;
                        } else {
                           var10 = false;
                        }

                        if (var10) {
                           var9 = var3;
                           if (!var2) {
                              this.$sb.append('\n');
                              var9 = var3 - 1;
                              JsonUtil.access$addIndentBlank(JsonUtil.INSTANCE, this.$sb, var3 - 1);
                           }

                           this.$sb.append(var1);
                           var7 = var2;
                        } else if (var1 == ',') {
                           this.$sb.append(var1);
                           var7 = var2;
                           var9 = var3;
                           if (var6 != '\\') {
                              var7 = var2;
                              var9 = var3;
                              if (!var2) {
                                 this.$sb.append('\n');
                                 JsonUtil.access$addIndentBlank(JsonUtil.INSTANCE, this.$sb, var3);
                                 var7 = var2;
                                 var9 = var3;
                              }
                           }
                        } else {
                           this.$sb.append(var1);
                           var9 = var3;
                           var7 = var2;
                        }
                     }
                  }

                  var5++;
                  var6 = var1;
                  var2 = var7;
                  var3 = var9;
               }
            }
         });
      }

      var1 = var2.toString();
      Intrinsics.f(var1, "sb.toString()");
      return var1;
   }

   public fun <T> fromJson(json: String, cls: Class<T>): T? {
      Intrinsics.g(var1, "json");
      Intrinsics.g(var2, "cls");
      var var4: Any = null;

      var var10000: JsonSyntaxException;
      label38: {
         try {
            if (TextUtils.isEmpty(var1)) {
               return (T)var4;
            }
         } catch (JsonSyntaxException var8) {
            var10000 = var8;
            break label38;
         }

         var var5: Gson;
         try {
            var5 = this.getGson();
         } catch (JsonSyntaxException var7) {
            var10000 = var7;
            break label38;
         }

         if (var5 == null) {
            return null;
         }

         try {
            return (T)var5.fromJson(var1, var2);
         } catch (JsonSyntaxException var6) {
            var10000 = var6;
         }
      }

      var10000.getStackTrace();
      return null;
   }

   public fun <T> fromJsonList(json: String, cls: Class<T>): MutableList<T>? {
      Intrinsics.g(var1, "json");
      Intrinsics.g(var2, "cls");
      var var3: Any = null;

      try {
         if (TextUtils.isEmpty(var1)) {
            return (java.util.List<T>)var3;
         }
      } catch (JsonSyntaxException var12) {
         return null;
      }

      var var4: ArrayList;
      try {
         var4 = new ArrayList();
         var13 = new JsonParser().parse(var1).getAsJsonArray();
      } catch (JsonSyntaxException var11) {
         return null;
      }

      if (var13 == null) {
         return var4;
      } else {
         try {
            if (var13.size() <= 0) {
               return var4;
            }

            var14 = var13.iterator();
            Intrinsics.f(var14, "array.iterator()");
         } catch (JsonSyntaxException var9) {
            return null;
         }

         while (true) {
            var var17: Any;
            try {
               if (!var14.hasNext()) {
                  return var4;
               }

               var17 = (Gson)var14.next();
            } catch (JsonSyntaxException var8) {
               break;
            }

            if (var17 == null) {
               try {
                  throw new NullPointerException("null cannot be cast to non-null type com.google.gson.JsonElement");
               } catch (JsonSyntaxException var7) {
                  break;
               }
            }

            try {
               var var6: JsonElement = var17 as JsonElement;
               var17 = this.getGson();
               Intrinsics.d(var17);
               var17 = (Gson)var17.fromJson(var6, var2);
               Intrinsics.d(var17);
               var4.add(var17);
            } catch (JsonSyntaxException var10) {
               break;
            }
         }

         return null;
      }
   }

   public fun <T> fromJsonMap(json: String, typeOfT: Type): T? {
      Intrinsics.g(var1, "json");
      Intrinsics.g(var2, "typeOfT");
      var var4: Any;
      if (mMapGson != null) {
         var4 = mMapGson.fromJson(var1, var2);
      } else {
         var4 = null;
      }

      return (T)var4;
   }

   public fun <T> fromJsonT(json: String, typeOfT: Type, t: T): T? {
      Intrinsics.g(var1, "json");
      Intrinsics.g(var2, "typeOfT");
      var var4: Any = null;

      try {
         if (TextUtils.isEmpty(var1)) {
            return (T)var4;
         }
      } catch (JsonSyntaxException var8) {
         return null;
      }

      var var5: Gson;
      try {
         var5 = this.getGson();
      } catch (JsonSyntaxException var7) {
         return null;
      }

      if (var5 == null) {
         return null;
      } else {
         try {
            return (T)var5.fromJson(var1, var2);
         } catch (JsonSyntaxException var6) {
            return null;
         }
      }
   }

   public fun getGson(): Gson? {
      if (mGson == null) {
         mGson = new Gson();
      }

      return mGson;
   }

   public fun isJson(str: String): Boolean {
      Intrinsics.g(var1, "str");
      var var4: Boolean = TextUtils.isEmpty(var1);
      var var2: Boolean = false;
      if (!var4) {
         if (!StringsKt.K(var1, "{", false, 2, null) || !StringsKt.t(var1, "}", false, 2, null)) {
            if (!StringsKt.K(var1, "[", false, 2, null)) {
               return false;
            }

            if (!StringsKt.t(var1, "]", false, 2, null)) {
               return false;
            }
         }

         var2 = true;
      }

      return var2;
   }

   @JvmOverloads
   fun toHashMap(var1: Any?): HashMap<java.lang.String, java.lang.String> {
      return toHashMap$default(this, var1, false, 2, null);
   }

   @JvmOverloads
   public fun toHashMap(data: Any?, isCleanNull: Boolean): HashMap<String, String> {
      if (var1 == null) {
         return new HashMap<>();
      } else {
         var var10000: Exception;
         label53: {
            var var4: HashMap;
            var var5: JSONObject;
            var var6: java.util.Iterator;
            try {
               var5 = new JSONObject(this.toJson(var1));
               var6 = var5.keys();
               var4 = new HashMap();
               Intrinsics.f(var6, "keys");
            } catch (Exception var11) {
               var10000 = var11;
               break label53;
            }

            while (true) {
               var1 = var4;

               var var3: Boolean;
               try {
                  if (!var6.hasNext()) {
                     return var1;
                  }

                  var1 = var6.next() as java.lang.String;
                  var3 = TextUtils.isEmpty(var1);
               } catch (Exception var9) {
                  var10000 = var9;
                  break;
               }

               label60: {
                  if (!var3) {
                     try {
                        if (!Intrinsics.b(var1, "null")) {
                           break label60;
                        }
                     } catch (Exception var10) {
                        var10000 = var10;
                        break;
                     }
                  }

                  if (var2) {
                     continue;
                  }

                  try {
                     Intrinsics.f(var1, "key");
                     var4.put(var1, "");
                     continue;
                  } catch (Exception var8) {
                     var10000 = var8;
                     break;
                  }
               }

               try {
                  Intrinsics.f(var1, "key");
                  var4.put(var1, var5.get(var1).toString());
               } catch (Exception var7) {
                  var10000 = var7;
                  break;
               }
            }
         }

         var10000.printStackTrace();
         return new HashMap<>();
      }
   }

   public fun toJson(src: Any?): String {
      if (var1 == null) {
         var1 = "";
      } else {
         var var2: Gson = this.getGson();
         Intrinsics.d(var2);
         var1 = var2.toJson(var1);
         Intrinsics.f(var1, "getGson()!!.toJson(src)");
      }

      return var1;
   }

   public fun toJsonDisableHtml(src: Any?): String {
      if (var1 == null) {
         var1 = "";
      } else {
         var var2: Gson = this.getDisableHtmlGson();
         Intrinsics.d(var2);
         var1 = var2.toJson(var1);
         Intrinsics.f(var1, "getDisableHtmlGson()!!.toJson(src)");
      }

      return var1;
   }
}
