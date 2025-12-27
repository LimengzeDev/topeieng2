package com.tpln.deepread.common.adapter

import android.content.Context
import android.graphics.Typeface
import android.text.SpannableStringBuilder
import android.view.View
import android.widget.ListView
import android.widget.TextView
import com.tpln.deepread.common.adapter.holder.BaseHolder
import com.tpln.deepread.common.adapter.holder.StudyCenterListViewHolder

class StudyCenterListViewNewAdapter(context: Context,
      list: List<Map<String, Any?>>?,
      imageType: String?,
      listener: com.tpln.deepread.common.adapter.StudyCenterListViewNewAdapter.getLongClickListener
   )
   : BasicListAdapter<java.util.Map<java.lang.String, ? extends Object>> {
   private final var KEight: Int
   private final val KOneString: String
   private final var currentColor: Int
   private final var currentEnd: Int
   private final var currentPosition: Int
   private final var currentReadTv: TextView?
   private final var currentReadTvHeight: Int
   private final var currentStart: Int
   private final var imageH: String
   private final var imageW: String
   private final var isMiddleShow: Boolean
   public final var isShowPic: Boolean
      internal set
   public final var listener: com.tpln.deepread.common.adapter.StudyCenterListViewNewAdapter.getLongClickListener
      internal set
   private final var mIsAllTextShow: Boolean
   private final var mIsNewBg: Boolean
   private final var mIsPause: Boolean
   private final var mIsShowText: Boolean
   public final var picPosition: Int
      internal set
   private final val typeface: Typeface


   @JvmStatic
   fun `fillData$lambda-0`(
      var0: StudyCenterListViewNewAdapter,
      var1: Int,
      var2: SpannableStringBuilder,
      var3: StudyCenterListViewHolder,
      var4: java.lang.String,
      var5: SpannableStringBuilder,
      var6: SpannableStringBuilder,
      var7: View
   ): Boolean {
      return false;
   }

   protected open fun fillData(baseHolder: BaseHolder?, item: Map<String, Any?>, position: Int) {
   }

   public fun getCurrentReadTv(): TextView? {
      return null;
   }

   public fun getCurrentReadTvHeight(): Int {
      return 0;
   }

   protected override fun getHolder(convertView: View?): BaseHolder {
      return null;
   }

   public fun notifyAllTextShow(isShowText: Boolean) {
   }

   public fun notifyChange(isShowText: Boolean, start1: Int, end1: Int, position: Int, color: Int, lv: ListView?) {
   }

   public fun notifyImageChange(isShowPic: Boolean, position: Int, lv: ListView?) {
   }

   public fun notifyPause(isPause: Boolean) {
   }

   public fun setBackgroundLikeWhite(isNewBg: Boolean) {
   }

   protected override fun setItemXML(): Int {
      return 0;
   }

   public fun setMiddleShow(isMiddleShow: Boolean) {
   }

   public fun updateSingleRow(listView: ListView?, id: Int) {
   }

   interface getLongClickListener {
      public abstract fun allSentence(allstr: String?, view: TextView?, itemContent: String?, builder: SpannableStringBuilder?) {
      }
   }
}
