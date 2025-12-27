package com.tpln.deepread.view

import android.app.Activity
import android.content.Context
import android.view.View
import android.widget.ExpandableListView
import android.widget.PopupWindow
import android.widget.ExpandableListView.OnChildClickListener
import android.widget.ExpandableListView.OnGroupClickListener
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.ExPandableListViewAdapter
import com.tpln.deepread.bean.MenuListData
import java.util.ArrayList

class MenuPopupWindow(context: Activity,
      datas: ArrayList<MenuListData>,
      currentTime: Int,
      lastProgress: Int,
      isCanSeek: Boolean,
      mOnMenuSelectListener: com.tpln.deepread.view.MenuPopupWindow.OnMenuSelectListener?
   )
   : PopupWindow {
   private final val TAG: String
   private final val adapter: ExPandableListViewAdapter?
   private final val context: Context
   private final var currentTime: Int
   private final val isCanSeek: Boolean
   private final var lastProgress: Int
   private final val list: ExpandableListView
   private final var mDatas: ArrayList<MenuListData>
   private final val mOnChildClickListener: OnChildClickListener
   private final val mOnGroupClickListener: OnGroupClickListener
   private final val mOnMenuSelectListener: com.tpln.deepread.view.MenuPopupWindow.OnMenuSelectListener?


   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnChildClickListener$lambda-1`(
      var0: MenuPopupWindow.OnMenuSelectListener,
      var1: MenuPopupWindow,
      var2: Boolean,
      var3: Int,
      var4: ExpandableListView,
      var5: View,
      var6: Int,
      var7: Int,
      var8: Long
   ): Boolean {
      return false;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnGroupClickListener$lambda-0`(
      var0: Boolean, var1: Int, var2: MenuPopupWindow, var3: MenuPopupWindow.OnMenuSelectListener, var4: ExpandableListView, var5: View, var6: Int, var7: Long
   ): Boolean {
      return false;
   }

   public fun locatingTarget(targetTime: Int, lastProgress: Int) {
   }

   interface OnMenuSelectListener {
      public abstract fun onMunuSelect(time: Int) {
      }
   }
}
