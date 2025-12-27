package com.tpln.network.entity

open class ResponseEntity<T> {
   public final var code: Int
      internal set
   public final var data: Any?
      internal set
   public final var message: String = ""
      internal set

}
