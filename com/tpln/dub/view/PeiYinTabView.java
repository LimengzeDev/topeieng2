package com.tpln.dub.view

import android.annotation.SuppressLint
import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.view.View.OnClickListener
import android.widget.FrameLayout
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class PeiYinTabView @JvmOverloads  public constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : FrameLayout, OnClickListener {
   @JvmStatic
   public PeiYinTabView.Companion Companion = new PeiYinTabView.Companion(null);
   @JvmStatic
   private int SPACE = 2;
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var listener: com.tpln.dub.view.PeiYinTabView.ITabViewSelect?
   private final var mCommonBgDrawable: Int
   private final var mHasSpace: Boolean
   private final var mSelectTextColor: Int
   private final var mSelectedBgDrawable: Int
   private final var mTabWidth: Int
   private final var mTextSize: Int
   private final var mUnSelectedTextColor: Int
   private final var tabHEIGHT: Int
   private final var tabList: MutableList<TextView>
   private final var tabWIDTH: Int

   @JvmOverloads
   fun PeiYinTabView(var1: Context) {
   }

   @JvmOverloads
   fun PeiYinTabView(var1: Context, var2: AttributeSet?) {
   }


   @SuppressLint(["UseCompatLoadingForDrawables"])
   private fun generateNewTab(position: Int, title: String): TextView {
      return null;
   }

   @SuppressLint(["ResourceType"])
   private fun getAttrs(attrs: AttributeSet?, defStyleAttr: Int) {
   }

   private fun newTab(position: Int, title: String) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public fun addTabs(titles: Array<String>) {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public fun setSelectedItem(position: Int) {
   }

   public fun setTabViewSelectListener(listener: com.tpln.dub.view.PeiYinTabView.ITabViewSelect?) {
   }

   companion object Companion private constructor() {
      private const val SPACE: Int

   }

   interface ITabViewSelect {
      public abstract fun onSelectItem(position: Int) {
      }
   }
}
