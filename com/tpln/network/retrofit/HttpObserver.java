package com.tpln.network.retrofit

import com.tpln.network.entity.BaseModel
import io.reactivex.observers.DisposableObserver

class HttpObserver<T> : DisposableObserver<BaseModel<T>> {
   @JvmStatic
   public HttpObserver.Companion Companion = new HttpObserver.Companion(null);
   @JvmStatic
   private int RESPONSE_LOG_OUT1;
   @JvmStatic
   private int RESPONSE_LOG_RETRY;
   @JvmStatic
   private int RESPONSE_OK;
   @JvmStatic
   private java.lang.String TAG = "HttpObserver";

   private final var listener: OnServerResponseListener<Any>?



   public open fun onComplete() {
   }

   public open fun onError(e: Throwable) {
   }

   public open fun onNext(t: BaseModel<Any>) {
   }

   protected open fun onStart() {
   }

   companion object Companion private constructor() {
      public final var RESPONSE_LOG_OUT1: Int
         internal set
      public final var RESPONSE_LOG_RETRY: Int
         internal set
      public final var RESPONSE_OK: Int
         internal set
      public final var TAG: String
         internal set

   }
}
