package com.tpln.network.entity

class UploadEntity<T> : RequestEntity<ResponseEntity<?>> {
   public final var fileName: String?
      internal set
   public final var filePath: String?
      internal set

}
