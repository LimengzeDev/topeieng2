package com.tpln.verification.network

import com.tpln.verification.model.CaptchaCheckIt
import com.tpln.verification.model.CaptchaCheckOt
import com.tpln.verification.model.CaptchaGetIt
import com.tpln.verification.model.CaptchaGetOt
import com.tpln.verification.model.Input
import com.tpln.verification.model.WordCaptchaGetIt
import kotlinx.coroutines.Deferred
import retrofit2.Response
import retrofit2.http.POST

interface ServerApi {
   @POST("verification/check")
   public abstract fun checkAsync(body: CaptchaCheckOt): Deferred<Response<Input<CaptchaCheckIt>>> {
   }

   @POST("verification/get")
   public abstract fun getAsync(body: CaptchaGetOt): Deferred<Response<Input<CaptchaGetIt>>> {
   }

   @POST("verification/get")
   public abstract fun getWordCaptchaAsync(body: CaptchaGetOt): Deferred<Response<Input<WordCaptchaGetIt>>> {
   }
}
