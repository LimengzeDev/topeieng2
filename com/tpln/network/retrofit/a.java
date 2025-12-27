package com.tpln.network.retrofit;

import okhttp3.ResponseBody;
import retrofit2.Converter;

// $VF: synthetic class
public final class a implements Converter {
   public final Converter a;

   public final Object convert(Object var1) {
      return NullOnEmptyConverterFactory.a(this.a, (ResponseBody)var1);
   }
}
