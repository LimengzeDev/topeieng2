package com.tpln.core.base.widget.bottom

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.view.View.OnClickListener
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class BottomView(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : LinearLayout {
   private final var defaultResId: Int
   private final var defaultTextColorResId: Int
   private final var imageView: ImageView?
   private final var isPress: Boolean
   private final var llParent: LinearLayout?
   private final var pressResId: Int
   private final var pressTextColorResId: Int
   private final var textView: TextView?
   public final var uniquely: Int?
      internal set


   private fun changeStatus() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setItemClickListener$lambda-1`(var0: BottomView, var1: OnClickListener, var2: View) {
   }

   private fun showFooterImage() {
   }

   public fun recoverStatus() {
   }

   public fun setContent(bottomViewBuilder: BottomViewBuilder) {
   }

   public fun setItemClickListener(listener: OnClickListener?) {
   }
}
