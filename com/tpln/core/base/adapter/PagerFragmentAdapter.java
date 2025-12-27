package com.tpln.core.base.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentStatePagerAdapter

class PagerFragmentAdapter(fm: FragmentManager, list: MutableList<Fragment>?) : FragmentStatePagerAdapter {
   private final val fm: FragmentManager
   private final val list: MutableList<Fragment>?


   public open fun getCount(): Int {
      return 0;
   }

   public open fun getItem(position: Int): Fragment {
      return null;
   }
}
