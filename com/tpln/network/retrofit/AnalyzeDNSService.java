package com.tpln.network.retrofit

import retrofit2.http.GET
import retrofit2.http.Headers

interface AnalyzeDNSService {
   @GET
   @Headers(["Content-Type:application/json; charset=utf-8"])
   public abstract suspend fun getDNS(url: String): NetworkDNSModel {
   }
}
