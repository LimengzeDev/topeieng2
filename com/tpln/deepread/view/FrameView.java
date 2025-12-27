package com.tpln.deepread.view

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.LinearLayout
import android.widget.RelativeLayout
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.bean.FrameData
import com.tpln.deepread.question.frameview.OnFrameViewListener
import java.util.ArrayList

class FrameView(context: Context, attrs: AttributeSet?) : RelativeLayout {
   private final var frameViewListener: OnFrameViewListener?
   private final val imageDivider: Int
   private final val imageMargin: Int
   private final val imageWH: Int
   public final var left: ArrayList<FrameData>?
      internal set
   private final val questionHeight: Int
   public final var right: ArrayList<FrameData>?
      internal set
   private final var tips: String?
   private final val tipsColor: Int
   private final val tipsSize: Float


   private fun addCenterLayout(context: Context) {
   }

   private fun addImage(context: Context, layout: LinearLayout, i: Int, datas: ArrayList<FrameData>?, type: Int, filePath: String) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `addImage$lambda-0`(var0: ArrayList, var1: Int, var2: Int, var3: FrameView, var4: View) {
   }

   private fun addImageLayout(context: Context, datas: ArrayList<FrameData>?, type: Int, filePath: String) {
   }

   private fun addLeftLayout(context: Context, filePath: String) {
   }

   private fun addRightLayout(context: Context, filePath: String) {
   }

   private fun doListener() {
   }

   public fun initViews(context: Context, datas: ArrayList<FrameData>?, filePath: String) {
   }

   public fun setOnFrameViewListener(frameViewListener: OnFrameViewListener?) {
   }

   public fun setTips(tips: String?) {
   }
}
