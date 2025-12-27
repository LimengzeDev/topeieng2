package com.tpln.dub.studycircle.adapter

import android.content.Context
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import com.tpln.dub.studycircle.model.EbookArgsBean
import java.lang.ref.WeakReference

class TabFragmentAdapter(mFragmentManager: FragmentManager, data: MutableList<EbookArgsBean>, mContainerId: Int, context: Context) {
   @JvmStatic
   public TabFragmentAdapter.Companion Companion = new TabFragmentAdapter.Companion(null);
   @JvmStatic
   private java.lang.String TAG = "TabFragmentAdapter";

   private final val list: MutableList<EbookArgsBean>
   private final val mContainerId: Int
   private final val mContext: WeakReference<Context>
   private final var mCurTransaction: FragmentTransaction?
   private final var mCurrentPosition: Int
   private final val mFragmentManager: FragmentManager


   private fun dettach(position: Int) {
   }

   private fun finishUpdate() {
   }

   private fun getItemId(position: Int): Long {
      return (long)var1;
   }

   public fun attach(position: Int) {
   }

   public fun getFragmentByPosition(position: Int): Fragment? {
      return null;
   }

   public fun getItem(position: Int): Fragment? {
      return null;
   }

   companion object Companion private constructor() {
      private const val TAG: String


      private fun makeFragmentName(viewId: Int, id: Long): String {
         return null;
      }
   }
}
