package com.tpln.dub.video.view

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.ScrollView

class SpokenIpeiyinScrollView : ScrollView {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var listener: com.tpln.dub.video.view.SpokenIpeiyinScrollView.OnScrollListener?




   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   protected open fun onScrollChanged(l: Int, t: Int, oldl: Int, oldt: Int) {
   }

   public fun setOnScrollListener(listener: com.tpln.dub.video.view.SpokenIpeiyinScrollView.OnScrollListener?) {
   }

   interface OnScrollListener {
      public abstract fun onScroll(scrollY: Int) {
      }
   }
}
