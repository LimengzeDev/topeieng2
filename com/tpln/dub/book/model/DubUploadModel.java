package com.tpln.dub.book.model

import java.io.Serializable

data class DubUploadModel(studentEbookId: String, htmlUrl: String, studentName: String) : Serializable {
   public final var htmlUrl: String
      internal set
   public final var studentEbookId: String
      internal set
   public final var studentName: String
      internal set


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): String {
      return null;
   }

   public fun copy(studentEbookId: String, htmlUrl: String, studentName: String): DubUploadModel {
      return null;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public override fun toString(): String {
      return null;
   }
}
