package com.tpln.deepread.adapter

import android.content.Context
import android.util.SparseBooleanArray
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseExpandableListAdapter
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import com.tpln.deepread.bean.MenuListData
import java.util.ArrayList

class ExPandableListViewAdapter(context: Context?, datas: ArrayList<MenuListData>, currentTime: Int, lastProgress: Int, isCanSeek: Boolean)
   : BaseExpandableListAdapter {
   private final val colorNor: Int
   private final val colorPass: Int
   private final val colorSelect: Int
   private final var currentTime: Int
   private final val isCanSeek: Boolean
   private final var lastProgress: Int
   private final var mDatas: ArrayList<MenuListData>
   private final val mInflater: LayoutInflater
   private final var sparseSelectArray: SparseBooleanArray


   public open fun getChild(arg0: Int, arg1: Int): Any {
      return null;
   }

   public open fun getChildId(arg0: Int, arg1: Int): Long {
      return (long)var2;
   }

   public open fun getChildView(arg0: Int, arg1: Int, arg2: Boolean, arg3: View?, arg4: ViewGroup): View {
      return null;
   }

   public open fun getChildrenCount(arg0: Int): Int {
      return 0;
   }

   public open fun getGroup(arg0: Int): Any {
      return null;
   }

   public open fun getGroupCount(): Int {
      return 0;
   }

   public open fun getGroupId(arg0: Int): Long {
      return (long)var1;
   }

   public open fun getGroupView(arg0: Int, arg1: Boolean, arg2: View?, arg3: ViewGroup): View {
      return null;
   }

   public open fun hasStableIds(): Boolean {
      return true;
   }

   public open fun isChildSelectable(arg0: Int, arg1: Int): Boolean {
      return true;
   }

   public fun locatingTarget(targetTime: Int, lastProgress: Int) {
   }

   private inner class HodlerViewFather {
      ExPandableListViewAdapter this$0;

      public final var groupState: ImageView?
         internal set
      public final var iconStatus: ImageView?
         internal set
      public final var relItem: RelativeLayout?
         internal set
      public final var textView: TextView?
         internal set

   }

   private inner class HolderView {
      ExPandableListViewAdapter this$0;

      public final var titleView: TextView?
         internal set

   }
}
