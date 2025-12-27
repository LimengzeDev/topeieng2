package com.tpln.dub.studycircle.adapter.holder

import android.view.View
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.view.PeiYinTabView
import com.tpln.dub.view.PeiYinTabView.ITabViewSelect

class WorkListSecondHolder(mCoverView: View) : BaseHolder {
   public final val height: Int
      public final get() {
         return 0;
      }

   private final val mCoverView: View
   private final var mPublishListener: ITabViewSelect?
   private final var mSortListener: ITabViewSelect?
   private final var mTabPublishView: PeiYinTabView?
   private final val mTabSortView: PeiYinTabView


   public fun setPublishListener(listener: ITabViewSelect?): WorkListSecondHolder {
      return null;
   }

   public fun setSortListener(listener: ITabViewSelect?): WorkListSecondHolder {
      return null;
   }
}
