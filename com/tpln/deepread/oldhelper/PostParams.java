package com.tpln.deepread.oldhelper

import java.io.File

class PostParams : BaseParams {
   private final var formFile: FormFile
   public final var isHasFile: Boolean
      internal set
   public final var postJson: String
      internal set
   public final val string: String
      public final get() {
         return null;
      }



   public fun addFile(key: String, f: File) {
   }

   public fun addParams(key: String?, value: String?) {
   }

   public fun getFormFile(): FormFile {
      return null;
   }

   public fun setFormFile(formFile: FormFile) {
   }
}
