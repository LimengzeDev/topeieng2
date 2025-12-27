package com.tpln.core.utils.gson

import com.google.gson.Gson
import com.google.gson.TypeAdapter
import com.google.gson.TypeAdapterFactory
import com.google.gson.internal.LinkedTreeMap
import com.google.gson.internal.bind.ObjectTypeAdapter
import com.google.gson.reflect.TypeToken
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonToken
import com.google.gson.stream.JsonWriter
import java.util.ArrayList
import java.util.Objects
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class GsonTypeAdapter internal constructor(gson: Gson) : TypeAdapter<Object> {
   @JvmStatic
   public GsonTypeAdapter.Companion Companion = new GsonTypeAdapter.Companion(null);
   @JvmStatic
   private TypeAdapterFactory FACTORY = new TypeAdapterFactory() {
      @Nullable
      public <T> TypeAdapter<T> create(@NotNull Gson var1, @NotNull TypeToken<T> var2) {
         Intrinsics.g(var1, "gson");
         Intrinsics.g(var2, "type");
         var var3: GsonTypeAdapter;
         if (Intrinsics.b(var2.getRawType(), Object.class)) {
            var3 = new GsonTypeAdapter(var1);
         } else {
            var3 = null;
         }

         return var3;
      }
   };

   private final val gson: Gson

   init {
      Intrinsics.g(var1, "gson");
      super();
      this.gson = var1;
   }

   @Throws(java/io/IOException::class)
   public open fun read(jsonReader: JsonReader): Any? {
      Intrinsics.g(var1, "jsonReader");
      var var3: JsonToken = var1.peek();
      var var2: Int;
      if (var3 == null) {
         var2 = -1;
      } else {
         var2 = GsonTypeAdapter.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      }

      var var6: Any;
      switch (var2) {
         case 1:
            var var10: ArrayList = new ArrayList();
            var1.beginArray();

            while (var1.hasNext()) {
               var10.add(this.read(var1));
            }

            var1.endArray();
            var6 = var10;
            break;
         case 2:
            var var9: LinkedTreeMap = new LinkedTreeMap();
            var1.beginObject();

            while (var1.hasNext()) {
               var var4: java.lang.String = var1.nextName();
               Intrinsics.f(var4, "jsonReader.nextName()");
               var9.put(var4, this.read(var1));
            }

            var1.endObject();
            var6 = var9;
            break;
         case 3:
            var6 = var1.nextString();
            break;
         case 4:
            var var8: java.lang.String = var1.nextString();
            Intrinsics.f(var8, "s");
            if (StringsKt.P(var8, ".", false, 2, null)) {
               var6 = java.lang.Double.valueOf(var8);
            } else {
               try {
                  var6 = Integer.valueOf(var8);
               } catch (Exception var5) {
                  var6 = java.lang.Long.valueOf(var8);
               }
            }
            break;
         case 5:
            var6 = var1.nextBoolean();
            break;
         case 6:
            var1.nextNull();
            var6 = null;
            break;
         default:
            throw new IllegalStateException();
      }

      return var6;
   }

   @Throws(java/io/IOException::class)
   public open fun write(out: JsonWriter, value: Any?) {
      Intrinsics.g(var1, "out");
      if (var2 == null) {
         var1.nullValue();
      } else {
         var var3: TypeAdapter = this.gson.getAdapter(var2.getClass());
         Objects.requireNonNull(var3, "null cannot be cast to non-null type com.google.gson.TypeAdapter<kotlin.Any>");
         if (var3 is ObjectTypeAdapter) {
            var1.beginObject();
            var1.endObject();
         } else {
            var3.write(var1, var2);
         }
      }
   }

   companion object Companion private constructor() {
      public final val FACTORY: TypeAdapterFactory

   }
}
