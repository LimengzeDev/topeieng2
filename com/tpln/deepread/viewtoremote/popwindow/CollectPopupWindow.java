package com.tpln.deepread.viewtoremote.popwindow

import android.content.Context
import android.view.View
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class CollectPopupWindow(context: Context) : BasePopupWindow {
   public open val contentViewId: Int
      public open get() {
         return 0;
      }

   public final val isShowTranslationOrError: Unit
      public final get() {
         return null;
      }

   private final var mTvLeft: TextView?
   private final var mTvMiddle: TextView?
   private final var mtvErrorLine: TextView?
   private final var mtvKnowledge: TextView?
   private final var mtvLine: TextView?
   private final var mtvRight: TextView?
   private final var mtvTransitionLine: TextView?
   public open val windowHeight: Int
      public open get() {
         return -2;
      }

   public open val windowWidth: Int
      public open get() {
         return -2;
      }



   public override fun findViews() {
   }

   public fun hindKnowledge() {
   }

   public override fun initData() {
   }

   @SensorsDataInstrumented
   public override fun onClick(v: View) {
   }

   public fun setTitleData(title: String?) {
   }

   public override fun setViewsValue() {
   }

   public fun showKnowledge() {
   }
}
