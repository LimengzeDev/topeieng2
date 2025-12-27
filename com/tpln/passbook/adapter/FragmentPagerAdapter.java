package com.tpln.passbook.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentStatePagerAdapter

class FragmentPagerAdapter(fragmentManager: FragmentManager, fragmentTagList: MutableList<Int>) : FragmentStatePagerAdapter {
   private final val fragmentTagList: MutableList<Int>


   public open fun getCount(): Int {
      return 0;
   }

   public open fun getItem(position: Int): Fragment {
      return null;
   }
}
