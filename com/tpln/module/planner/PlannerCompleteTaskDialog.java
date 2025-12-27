package com.tpln.module.planner

import android.content.Context
import android.content.DialogInterface
import android.widget.TextView
import com.tpln.core.exts.ViewKt
import com.tpln.core.utils.CharSpanBuilder
import com.tpln.refactor.R.color
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.DialogPlannerFinishAllTaskBinding
import com.tpln.view.dialog.BaseDialog
import com.tpln.view.exts.DialogKt
import com.tpln.view.theme.ThemeExpandKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class PlannerCompleteTaskDialog(context: Context) : BaseDialog<DialogPlannerFinishAllTaskBinding> {
   init {
      Intrinsics.g(var1, "context");
      super(var1);
   }

   @JvmStatic
   fun `setDismissClick$lambda-8$lambda-7`(var0: Function0, var1: DialogInterface) {
      Intrinsics.g(var0, "$dismissClick");
      var0.invoke();
   }

   public open fun getLayoutId(): Int {
      return layout.dialog_planner_finish_all_task;
   }

   public inline fun initData(func: (PlannerCompleteTaskDialog) -> Unit): PlannerCompleteTaskDialog {
      Intrinsics.g(var1, "func");
      var1.invoke(this);
      return this;
   }

   public open fun initView(binding: DialogPlannerFinishAllTaskBinding) {
      Intrinsics.g(var1, "binding");
      if (var1.bg != null) {
         ThemeExpandKt.setViewThemeIcon$default(var1.bg, "theme_planner_icon_bg_planner_finish_all_dialog", false, false, 4, null);
      }

      if (var1.tvPlannerConfirm != null) {
         ThemeExpandKt.setViewThemeHitColor$default(var1.tvPlannerConfirm, "theme_planner_color_sure_bg", false, false, 4, null);
      }

      if (var1.tvPlannerConfirm != null) {
         ThemeExpandKt.setViewThemeColor(var1.tvPlannerConfirm, "theme_planner_color_sure_text");
      }
   }

   public open fun initWidthHeight() {
      DialogKt.setWidthHeight(this, 0.8333F, 0.588F);
   }

   public fun setAcceptContent(acceptClick: () -> Unit): PlannerCompleteTaskDialog {
      Intrinsics.g(var1, "acceptClick");
      ViewKt.clickDelay$default((this.getBinding() as DialogPlannerFinishAllTaskBinding).tvPlannerConfirm, new Function1<TextView, Unit>(this, var1) {
         final Function0<Unit> $acceptClick;
         final PlannerCompleteTaskDialog $this_apply;

         public final void invoke(@NotNull TextView var1) {
         }
      }, 0, 0, false, 14, null);
      return this;
   }

   public fun setDismissClick(dismissClick: () -> Unit): PlannerCompleteTaskDialog {
      Intrinsics.g(var1, "dismissClick");
      this.setOnDismissListener(new a(var1));
      return this;
   }

   public fun setTopViewContent(completed: Boolean?, current: Int): PlannerCompleteTaskDialog {
      var var4: DialogPlannerFinishAllTaskBinding = this.getBinding() as DialogPlannerFinishAllTaskBinding;
      var var3: StringBuilder = new StringBuilder();
      var3.append("任务");
      var3.append(var2 + 1);
      var var8: java.lang.String = var3.toString();
      var var9: TextView = var4.celebrityQuotesCn;
      if (!Intrinsics.b(var1, java.lang.Boolean.TRUE)) {
         var var6: Context = var9.getContext();
         Intrinsics.f(var6, "context");
         var var5: StringBuilder = new StringBuilder();
         var5.append("太棒了!\n你完成了");
         var5.append(var8);
         var5.append("的学习计划!");
         var var7: CharSpanBuilder = new CharSpanBuilder(var6, var5.toString());
         var7.first(java.lang.String.valueOf(var8));
         var7.textColor(color.color_FFFFC151);
         var9.setText(var7);
      } else {
         var9.setText(var9.getContext().getString(string.planner_finish_all_task));
      }

      return this;
   }
}
