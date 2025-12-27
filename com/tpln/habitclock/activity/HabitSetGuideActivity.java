package com.tpln.habitclock.activity

import android.widget.ImageView
import android.widget.TextView
import com.alibaba.android.arouter.facade.Postcard
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.base.ui.activity.BaseActivity
import com.tpln.core.exts.ContextKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.habitclock.R.layout
import com.tpln.habitclock.databinding.ActivitySetHabitGuideBinding
import com.tpln.habitclock.util.ExtsKt
import kotlin.jvm.functions.Function1
import org.jetbrains.annotations.NotNull

@Route(name = "习惯闹钟引导", path = "/habitclock/guide")
class HabitSetGuideActivity : BaseActivity<ActivitySetHabitGuideBinding> {
   public open fun bindAction() {
   }

   public open fun getLayoutId(): Int {
      return layout.activity_set_habit_guide;
   }

   public open fun initData() {
      if (!ExtsKt.getShowSetHabitGuide(TPSKV.INSTANCE)) {
         var var1: Postcard = ContextKt.navigation(this, "/habitclock/home");
         if (var1 != null) {
            var1.navigation();
         }

         this.finish();
      }
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      var var1: ActivitySetHabitGuideBinding = this.getBinding() as ActivitySetHabitGuideBinding;
      ViewKt.clickDelay$default(var1.ivBack, new Function1<ImageView, Unit>(this) {
         final HabitSetGuideActivity this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.setting, new Function1<TextView, Unit>(this) {
         final HabitSetGuideActivity this$0;

         public final void invoke(@NotNull TextView var1) {
         }
      }, 0, 0, false, 14, null);
   }
}
