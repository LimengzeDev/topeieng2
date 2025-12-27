package com.tpln.core.utils

import com.alibaba.fastjson.JSON
import com.alibaba.fastjson.TypeReference
import com.alibaba.fastjson.parser.Feature
import java.util.HashMap
import kotlin.jvm.internal.Intrinsics

object FastJsonUtil private constructor() {
   @JvmStatic
   public FastJsonUtil INSTANCE = new FastJsonUtil();


   public fun <T> fromJson(json: String, clazz: Class<T>): T? {
      Intrinsics.g(var1, "json");
      Intrinsics.g(var2, "clazz");
      return (T)JSON.parseObject(var1, var2);
   }

   public fun <T> fromJsonArray(json: String, clazz: Class<T>): List<T>? {
      Intrinsics.g(var1, "json");
      Intrinsics.g(var2, "clazz");
      return JSON.parseArray(var1, var2);
   }

   public fun fromJsonToMap(json: String): HashMap<String, Any>? {
      Intrinsics.g(var1, "json");
      return JSON.parseObject(var1, new TypeReference<HashMap<java.lang.String, Object>>() {
      }, new Feature[0]) as HashMap<java.lang.String, Object>;
   }

   public fun toJson(obj: Any): String {
      Intrinsics.g(var1, "obj");
      var1 = JSON.toJSONString(var1);
      Intrinsics.f(var1, "toJSONString(obj)");
      return var1;
   }

   public fun toJsonArray(list: List<Any>): String {
      Intrinsics.g(var1, "list");
      var var2: java.lang.String = JSON.toJSONString(var1);
      Intrinsics.f(var2, "toJSONString(list)");
      return var2;
   }

   public fun toJsonObjectMap(map: HashMap<Any, Any>): String {
      Intrinsics.g(var1, "map");
      var var2: java.lang.String = JSON.toJSONString(var1);
      Intrinsics.f(var2, "toJSONString(map)");
      return var2;
   }
}
