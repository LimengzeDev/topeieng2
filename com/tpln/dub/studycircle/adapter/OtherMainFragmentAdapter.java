package com.tpln.dub.studycircle.adapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import com.tpln.dub.widget.PagerSlidingTabStrip
import java.util.ArrayList

class OtherMainFragmentAdapter(mContext: Context, fm: FragmentManager, fragments: ArrayList<Fragment>?)
   : FragmentPagerAdapter,
   PagerSlidingTabStrip.CustomerProvider {
   private java.lang.String[] titles;

   private final var currentFragment: Fragment?
   public final var fragments: ArrayList<Fragment>
      internal set
   private final val mContext: Context
   private final var titles: Array<String>


   public open fun getCount(): Int {
      return 0;
   }

   public open fun getItem(position: Int): Fragment {
      return null;
   }

   public open fun getPageTitle(position: Int): CharSequence {
      return null;
   }

   public override fun getView(position: Int): View {
      return null;
   }

   public open fun setPrimaryItem(container: ViewGroup, position: Int, `object`: Any) {
   }

   public fun setTitles(strings: Array<String>) {
   }
}
