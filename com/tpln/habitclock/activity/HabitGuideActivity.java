package com.tpln.habitclock.activity

import android.view.KeyEvent
import androidx.viewpager2.widget.ViewPager2
import com.tpln.habitclock.R.layout
import com.tpln.habitclock.adapter.GuideAdapter
import com.tpln.habitclock.databinding.ActivityHabitGuideBinding
import com.tpln.mvvm.viewmodel.BaseViewModel
import kotlin.jvm.functions.Function0

class HabitGuideActivity : HabitClockBaseActivity<ActivityHabitGuideBinding> {
   private final var mCurrentPosition: Int


   public open fun bindAction() {
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return layout.activity_habit_guide;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      var var1: ViewPager2 = (this.getBinding() as ActivityHabitGuideBinding).vp;
      var1.setUserInputEnabled(false);
      var1.setOffscreenPageLimit(2);
      var1.setAdapter(new GuideAdapter(new Function0<Unit>(this, var1) {
         final ViewPager2 $this_apply;
         final HabitGuideActivity this$0;

         public final void invoke() {
         }
      }));
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return true;
   }
}
