package com.tpln.module.planner.model

import java.io.Serializable

open class PlannerItemBean(title: String?, itemType: Int, itemId: String?) : Serializable {
   @JvmStatic
   public PlannerItemBean.Companion Companion = new PlannerItemBean.Companion(null);
   @JvmStatic
   public int DEEP_READ_MODE = 1;
   @JvmStatic
   public int EXTENSIVE_READ_MODE = 2;
   @JvmStatic
   public int STATUS_COMPLETED = 1;
   @JvmStatic
   public int STATUS_NOT_STARTED = 0;
   @JvmStatic
   public int STATUS_PLAYING = 2;
   @JvmStatic
   public int TYPE_CHILD_CONTENT = 3;
   @JvmStatic
   public int TYPE_CHILD_LAST_CONTENT = 4;
   @JvmStatic
   public int TYPE_CHILD_TITLE = 2;
   @JvmStatic
   public int TYPE_GROUP_TITLE = 1;
   @JvmStatic
   public int TYPE_NORMAL = 0;

   public final var childContentNumber: Int?
      internal set
   public final var description: String?
      internal set
   public final var extendedContent: String?
      internal set
   public final var isSpecifyContent: Boolean
      internal set
   public final var itemCompleteStatus: Int
      internal set
   public final var itemId: String?
      internal set
   public final var itemStatus: Int
      internal set
   public final var itemType: Int
      internal set
   public final var learningMode: Int
      internal set
   public final var passUpperNumber: Int?
      internal set
   public final var passUpperNumberUnit: String?
      internal set
   public final val timeDuring: String?
   public final var title: String?
      internal set
   public final var upperTime: String?
      internal set

   open fun PlannerItemBean() {
   }


   public fun getDescriptionInfo(): String {
      return null;
   }

   public fun getFinishedInfoStr(): String {
      return null;
   }

   public fun getUpperInfo(): String {
      return null;
   }

   companion object Companion private constructor() {
      public const val DEEP_READ_MODE: Int
      public const val EXTENSIVE_READ_MODE: Int
      public const val STATUS_COMPLETED: Int
      public const val STATUS_NOT_STARTED: Int
      public const val STATUS_PLAYING: Int
      public const val TYPE_CHILD_CONTENT: Int
      public const val TYPE_CHILD_LAST_CONTENT: Int
      public const val TYPE_CHILD_TITLE: Int
      public const val TYPE_GROUP_TITLE: Int
      public const val TYPE_NORMAL: Int

   }
}
