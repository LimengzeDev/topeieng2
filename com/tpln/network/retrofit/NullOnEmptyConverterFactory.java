package com.tpln.network.retrofit

import com.tpln.network.entity.BaseModel
import java.lang.reflect.Type
import kotlin.jvm.internal.Intrinsics
import okhttp3.ResponseBody
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.Converter.Factory

class NullOnEmptyConverterFactory : Factory {
   @JvmStatic
   fun `responseBodyConverter$lambda-0`(var0: Converter, var1: ResponseBody): Any {
      Intrinsics.g(var0, "$delegate");
      var var2: Any;
      if (var1.contentLength() == 0L) {
         var2 = new BaseModel(0L, null, 0L, null, null, null, null, null, null, false, 0, 0, 4095, null);
      } else {
         var2 = var0.convert(var1);
      }

      return var2;
   }

   public open fun responseBodyConverter(type: Type, annotations: Array<Annotation>, retrofit: Retrofit): Converter<ResponseBody, *> {
      Intrinsics.g(var1, "type");
      Intrinsics.g(var2, "annotations");
      Intrinsics.g(var3, "retrofit");
      var var4: Converter = var3.g(this, var1, var2);
      Intrinsics.f(var4, "retrofit.nextResponseBod…(this, type, annotations)");
      return new a(var4);
   }
}
