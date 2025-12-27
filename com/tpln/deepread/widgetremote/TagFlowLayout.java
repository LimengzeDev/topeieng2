package com.tpln.deepread.widgetremote

import android.content.Context
import android.os.Parcelable
import android.util.AttributeSet
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class TagFlowLayout<T> @JvmOverloads  public constructor(context: Context, attrs: AttributeSet?, defStyle: Int) : FlowLayout, TagAdapter.OnDataChangedListener {
   @JvmStatic
   public TagFlowLayout.Companion Companion = new TagFlowLayout.Companion(null);
   @JvmStatic
   private java.lang.String KEY_CHOOSE_POS = "key_choose_pos";
   @JvmStatic
   private java.lang.String KEY_DEFAULT = "key_default";
   @JvmStatic
   private java.lang.String TAG = "TagFlowLayout";

   public final var adapter: TagAdapter<Any>?
      public final get() {
         return null;
      }

      public final set(adapter) {
      }

   private final var mOnSelectListener: com.tpln.deepread.widgetremote.TagFlowLayout.OnSelectListener?
   private final var mOnTagClickListener: com.tpln.deepread.widgetremote.TagFlowLayout.OnTagClickListener?
   private final var mSelectedMax: Int
   private final val mSelectedView: MutableSet<Int>
   private final var mTagAdapter: TagAdapter<Any>?
   public final val selectedList: Set<Int>
      public final get() {
         return null;
      }


   @JvmOverloads
   fun TagFlowLayout(var1: Context) {
   }

   @JvmOverloads
   fun TagFlowLayout(var1: Context, var2: AttributeSet?) {
   }


   private fun changeAdapter() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `changeAdapter$lambda-0`(var0: TagFlowLayout, var1: TagView, var2: Int, var3: View) {
   }

   private fun doSelect(child: TagView, position: Int) {
   }

   private fun setChildChecked(position: Int, view: TagView) {
   }

   private fun setChildUnChecked(position: Int, view: TagView) {
   }

   public override fun onChanged() {
   }

   protected override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
   }

   protected open fun onRestoreInstanceState(state: Parcelable) {
   }

   protected open fun onSaveInstanceState(): Parcelable {
      return null;
   }

   public fun setMaxSelectCount(count: Int) {
   }

   public fun setOnSelectListener(onSelectListener: com.tpln.deepread.widgetremote.TagFlowLayout.OnSelectListener?) {
   }

   public fun setOnTagClickListener(onTagClickListener: com.tpln.deepread.widgetremote.TagFlowLayout.OnTagClickListener?) {
   }

   companion object Companion private constructor() {
      private const val KEY_CHOOSE_POS: String
      private const val KEY_DEFAULT: String
      private const val TAG: String


      public fun dip2px(context: Context, dpValue: Float): Int {
         return 0;
      }
   }

   interface OnSelectListener {
      public abstract fun onSelected(selectPosSet: Set<Int>?) {
      }
   }

   interface OnTagClickListener {
      public abstract fun onTagClick(view: View?, position: Int, parent: FlowLayout?): Boolean {
      }
   }
}
