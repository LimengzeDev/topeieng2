package com.tpln.deepread.widgetremote

import android.content.Context
import android.view.View
import android.widget.Checkable
import android.widget.FrameLayout

class TagView(context: Context?) : FrameLayout, Checkable {
   @JvmStatic
   private int[] CHECK_STATE = new int[]{16842912};
   @JvmStatic
   public TagView.Companion Companion = new TagView.Companion(null);

   private final var isChecked: Boolean
   public final val tagView: View
      public final get() {
         return null;
      }



   public open fun isChecked(): Boolean {
      return false;
   }

   public open fun onCreateDrawableState(extraSpace: Int): IntArray {
      return null;
   }

   public open fun setChecked(checked: Boolean) {
   }

   public open fun toggle() {
   }

   companion object Companion private constructor() {
      private final val CHECK_STATE: IntArray

   }
}
