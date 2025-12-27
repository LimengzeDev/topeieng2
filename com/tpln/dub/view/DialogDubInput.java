package com.tpln.dub.view

import android.text.SpannableStringBuilder
import com.tpln.view.dialog.DialogStyles

data class DialogDubInput(type: DubDialogType, title: String?, content: String?, style: DialogStyles, sureTips: String?, cancelTips: String?) {
   public final var cancelBackground: Int
      internal set
   public final val cancelTips: String?
   public final var cancelable: Boolean
      internal set
   public final var canceledOnTouchOutside: Boolean
      internal set
   public final val content: String?
   public final var contentColor: Int?
      internal set
   public final var contentGravity: Int
      internal set
   public final var contentHtml: String?
      internal set
   public final var contentIsHtml: Boolean
      internal set
   public final var contentIsSpannableStringBuilder: Boolean
      internal set
   public final var contentSize: Int?
      internal set
   public final var contentSpan: SpannableStringBuilder?
      internal set
   public final var isCanAutoDismiss: Boolean
      internal set
   public final var isCanPlay: Boolean
      internal set
   public final var playUrl: String?
      internal set
   public final val style: DialogStyles
   public final var sureBackground: Int
      internal set
   public final val sureTips: String?
   public final val title: String?
   public final var titleColor: Int?
      internal set
   public final var titleGravity: Int
      internal set
   public final var titleSize: Int?
      internal set
   public final val type: DubDialogType

   fun DialogDubInput() {
   }


   public operator fun component1(): DubDialogType {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): String? {
      return null;
   }

   public operator fun component4(): DialogStyles {
      return null;
   }

   public operator fun component5(): String? {
      return null;
   }

   public operator fun component6(): String? {
      return null;
   }

   public fun copy(type: DubDialogType, title: String?, content: String?, style: DialogStyles, sureTips: String?, cancelTips: String?): DialogDubInput {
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
