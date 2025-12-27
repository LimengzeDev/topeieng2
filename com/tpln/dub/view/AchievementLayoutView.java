package com.tpln.dub.view

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.LinearLayout
import com.tpln.dub.databinding.DubItemAchievementBinding
import com.tpln.dub.databinding.DubViewAchievementBinding
import com.tpln.dub.match.bean.DubAchievementIconsMode
import com.tpln.dub.match.bean.DubAchievementInfo
import com.tpln.dub.match.view.AchievementWindow
import com.tpln.view.adapter.BaseRVSimpleAdapter

class AchievementLayoutView : LinearLayout {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var achievementWindow: AchievementWindow?
   private final lateinit var binding: DubViewAchievementBinding
   private final var isOthers: Boolean?
   private final val mAdapter: BaseRVSimpleAdapter<DubAchievementIconsMode, DubItemAchievementBinding>
      private final get() {
         return null;
      }




   private fun getViewByPosition(position: Int): View? {
      return null;
   }

   private fun initView(context: Context, attributes: AttributeSet?) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   protected open fun onFinishInflate() {
   }

   public fun setData(achievementInfo: DubAchievementInfo?, attentionId: String?) {
   }
}
