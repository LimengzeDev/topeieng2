package com.tpln.module.planner

import android.content.Context
import android.content.DialogInterface
import android.text.Html
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.LinearLayout.LayoutParams
import androidx.appcompat.widget.AppCompatImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.exts.ContextKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.utils.CharSpanBuilder
import com.tpln.core.utils.ResourceUtils
import com.tpln.module.planner.adapter.GrayScaleTextView
import com.tpln.module.planner.model.PlannerItemBean
import com.tpln.module.planner.model.PlannerTask
import com.tpln.module.planner.model.TaskStatus
import com.tpln.refactor.R.color
import com.tpln.refactor.R.dimen
import com.tpln.refactor.R.drawable
import com.tpln.refactor.R.id
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.DialogPlannerTaskListBinding
import com.tpln.view.dialog.BaseDialog
import com.tpln.view.exts.DialogKt
import com.tpln.view.theme.ThemeExpandKt
import com.tpln.view.theme.ThemeResourceManager
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class PlannerListTaskDialog(context: Context, callback: (String) -> Unit, goRemand: (String, Int, Int) -> Unit) : BaseDialog<DialogPlannerTaskListBinding> {
   public final val callback: (String) -> Unit
   private final val context: Context
   public final val goRemand: (String, Int, Int) -> Unit
   private final var viewPagerAdapter: ViewPagerAdapter?

   init {
      Intrinsics.g(var1, "context");
      Intrinsics.g(var2, "callback");
      Intrinsics.g(var3, "goRemand");
      super(var1);
      this.context = var1;
      this.callback = var2;
      this.goRemand = var3;
   }

   private fun addTabs(tasks: List<PlannerTask>) {
      (this.getBinding() as DialogPlannerTaskListBinding).tabContainer.removeAllViews();
      if (var1.size() > 1) {
         var var4: java.util.Iterator = var1.iterator();
         var var2: Int = 0;

         while (var4.hasNext()) {
            var var3: Int = var2 + 1;
            var var6: PlannerTask = var4.next() as PlannerTask;
            var var5: View = LayoutInflater.from(this.context)
               .inflate(layout.tab_button, (this.getBinding() as DialogPlannerTaskListBinding).tabContainer, false);
            var var7: TextView = var5.findViewById(id.tv_task_name) as TextView;
            var var8: StringBuilder = new StringBuilder();
            var8.append("任务");
            var8.append(var3);
            var7.setText(var8.toString());
            var5.setOnClickListener(new d(this, var2, var1));
            var2 = PlannerListTaskDialog.WhenMappings.$EnumSwitchMapping$0[var6.getStatus().ordinal()];
            if (var2 != 1) {
               if (var2 != 2) {
                  var var11: ImageView = var5.findViewById(id.iv_red_dot) as ImageView;
                  var var15: ImageView = var5.findViewById(id.iv_state) as ImageView;
                  Intrinsics.f(var11, "ivDot");
                  ViewKt.gone(var11);
                  Intrinsics.f(var15, "ivState");
                  ViewKt.gone(var15);
               } else {
                  var var12: ImageView = var5.findViewById(id.iv_state) as ImageView;
                  var var16: ImageView = var5.findViewById(id.iv_red_dot) as ImageView;
                  Intrinsics.f(var16, "ivDot");
                  ViewKt.gone(var16);
                  Intrinsics.f(var12, "ivState");
                  ViewKt.visible(var12);
               }
            } else {
               var var17: ImageView = var5.findViewById(id.iv_red_dot) as ImageView;
               var var13: ImageView = var5.findViewById(id.iv_state) as ImageView;
               Intrinsics.f(var17, "ivDot");
               ViewKt.visible(var17);
               Intrinsics.f(var13, "ivState");
               ViewKt.gone(var13);
            }

            var var14: LayoutParams = new LayoutParams(-2, -2);
            var14.setMarginEnd(16);
            var5.setLayoutParams(var14);
            (this.getBinding() as DialogPlannerTaskListBinding).tabContainer.addView(var5);
            var2 = var3;
         }
      }
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `addTabs$lambda-14`(var0: PlannerListTaskDialog, var1: Int, var2: java.util.List, var3: View) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var2, "$tasks");
      var0.selectedTab(var1, var2);
      SensorsDataAutoTrackHelper.trackViewOnClick(var3);
   }

   private fun selectedTab(index: Int, tasks: List<PlannerTask>) {
      (this.getBinding() as DialogPlannerTaskListBinding).viewPager.setCurrentItem(var1);
      if (!(var2.get(var1) as PlannerTask).isRead()) {
         var var5: Function1 = this.callback;
         var var4: java.lang.String = (var2.get(var1) as PlannerTask).getPlanId();
         var var3: java.lang.String = var4;
         if (var4 == null) {
            var3 = "";
         }

         var5.invoke(var3);
      }

      if (var2.size() > 1) {
         this.updateTabState(var1);
      }

      (this.getBinding() as DialogPlannerTaskListBinding).tvPlannerConfirm.post(new e(this, var2, var1));
   }

   @JvmStatic
   fun `selectedTab$lambda-16`(var0: PlannerListTaskDialog, var1: java.util.List, var2: Int) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$tasks");
      var0.setTopViewContent(var1.get(var2) as PlannerTask);
   }

   @JvmStatic
   fun `setDismissClick$lambda-10$lambda-9`(var0: Function0, var1: DialogInterface) {
      Intrinsics.g(var0, "$dismissClick");
      var0.invoke();
   }

   private fun updateTabState(selectedPosition: Int) {
      var var5: Int = (this.getBinding() as DialogPlannerTaskListBinding).tabContainer.getChildCount();

      for (int var3 = 0; var3 < var5; var3++) {
         var var7: View = (this.getBinding() as DialogPlannerTaskListBinding).tabContainer.getChildAt(var3);
         var var8: TextView = var7.findViewById(id.tv_task_name) as TextView;
         var var9: ImageView = var7.findViewById(id.iv_red_dot) as ImageView;
         var var2: Float = 4.0F;
         var var4: Int = 1;
         if (var3 == var1) {
            if (var9.getVisibility() == 0) {
               Intrinsics.f(var9, "ivDot");
               ViewKt.gone(var9);
            }

            var var6: Int = drawable.shadow_task_select_radius_4;
            var7.setBackgroundResource(drawable.shadow_task_select_radius_4);
            var8.setTextColor(ContextCompat.getColor(this.context, color.color_FFFFFF));
            var var10: ThemeResourceManager = ThemeResourceManager.INSTANCE;
            var var16: Int = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_planner_color_task_selected_fill");
            var var18: Int = var10.getThemeColorResource("theme_planner_color_task_selected_border");
            if (var16 != null && var18 != null) {
               var var11: Context = this.context;
               var var12: Int = ContextKt.getDimens(this.context, dimen.dp_1);
               if (var12 != null) {
                  var4 = var12;
               } else {
                  var4 = 1;
               }

               var12 = ContextKt.getDimens(this.context, dimen.dp_6);
               if (var12 != null) {
                  var2 = (float)var12.intValue();
               }

               var7.setBackground(PlanerThemeUtilKt.modifyShapeDrawable(var11, var6, var16, var18, var4, var2));
            }

            Intrinsics.f(var8, "name");
            ThemeExpandKt.setViewThemeColor(var8, "theme_planner_color_task_selected_tv");
            var8.setTypeface(null, 1);
         } else {
            var var14: Int = drawable.shadow_task_unselect_radius_4;
            var7.setBackgroundResource(drawable.shadow_task_unselect_radius_4);
            var8.setTextColor(ContextCompat.getColor(this.context, color.color_ACB0B5));
            var var19: ThemeResourceManager = ThemeResourceManager.INSTANCE;
            var var17: Int = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_planner_color_task_unselected_fill");
            var var21: Int = var19.getThemeColorResource("theme_planner_color_task_unselected_border");
            if (var17 != null && var21 != null) {
               var var20: Context = this.context;
               var var23: Int = ContextKt.getDimens(this.context, dimen.dp_1);
               if (var23 != null) {
                  var4 = var23;
               }

               var23 = ContextKt.getDimens(this.context, dimen.dp_6);
               if (var23 != null) {
                  var2 = (float)var23.intValue();
               }

               var7.setBackground(PlanerThemeUtilKt.modifyShapeDrawable(var20, var14, var17, var21, var4, var2));
            }

            Intrinsics.f(var8, "name");
            ThemeExpandKt.setViewThemeColor(var8, "theme_planner_color_task_unselected_tv");
            var8.setTypeface(null, 0);
         }
      }

      (this.getBinding() as DialogPlannerTaskListBinding)
         .hsvViewTask
         .post(new f(this, (this.getBinding() as DialogPlannerTaskListBinding).tabContainer.getChildAt(var1)));
   }

   @JvmStatic
   fun `updateTabState$lambda-17`(var0: PlannerListTaskDialog, var1: View) {
      Intrinsics.g(var0, "this$0");
      (var0.getBinding() as DialogPlannerTaskListBinding).hsvViewTask.smoothScrollTo(var1.getLeft(), 0);
   }

   public open fun getLayoutId(): Int {
      return layout.dialog_planner_task_list;
   }

   public inline fun initData(func: (PlannerListTaskDialog) -> Unit): PlannerListTaskDialog {
      Intrinsics.g(var1, "func");
      var1.invoke(this);
      return this;
   }

   public open fun initView(binding: DialogPlannerTaskListBinding) {
      Intrinsics.g(var1, "binding");
      ViewKt.clickDelay$default(var1.ivPlannerCancel, new Function1<AppCompatImageView, Unit>(this) {
         final PlannerListTaskDialog this$0;

         public final void invoke(@NotNull AppCompatImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.ivAutonomousNextModuleCancel, new Function1<ImageView, Unit>(var1) {
         final DialogPlannerTaskListBinding $binding;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.ivSequentialNextModuleCancel, new Function1<ImageView, Unit>(var1) {
         final DialogPlannerTaskListBinding $binding;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      var var3: ConstraintLayout = var1.clAutonomousNextModule;
      if (var1.clAutonomousNextModule != null) {
         Intrinsics.f(var1.clAutonomousNextModule, "clAutonomousNextModule");
         ThemeExpandKt.setViewThemeIcon$default(var3, "theme_planner_icon_bg_autonomous_next_game", false, false, 6, null);
      }

      var3 = var1.clSequentialNextModule;
      if (var1.clSequentialNextModule != null) {
         Intrinsics.f(var1.clSequentialNextModule, "clSequentialNextModule");
         ThemeExpandKt.setViewThemeIcon$default(var3, "theme_planner_icon_bg_sequential_next_game", false, false, 6, null);
      }

      var var8: AppCompatImageView = var1.bg;
      Intrinsics.f(var1.bg, "bg");
      ThemeExpandKt.setViewThemeIcon$default(var8, "theme_planner_icon_bg_planner_dialog", false, false, 4, null);
      var var9: AppCompatImageView = var1.ivPlannerTitle;
      if (var1.ivPlannerTitle != null) {
         Intrinsics.f(var1.ivPlannerTitle, "ivPlannerTitle");
         ThemeExpandKt.setViewThemeIcon$default(var9, "theme_planner_icon_bg_planner_title", false, false, 4, null);
      }

      var var10: ImageView = var1.ivSequentialNextModuleCancel;
      if (var1.ivSequentialNextModuleCancel != null) {
         Intrinsics.f(var1.ivSequentialNextModuleCancel, "ivSequentialNextModuleCancel");
         ThemeExpandKt.setViewThemeIcon$default(var10, "theme_planner_icon_dialog_planner_next_module_cancel", false, false, 6, null);
      }

      var var11: ImageView = var1.ivAutonomousNextModuleCancel;
      if (var1.ivAutonomousNextModuleCancel != null) {
         Intrinsics.f(var1.ivAutonomousNextModuleCancel, "ivAutonomousNextModuleCancel");
         ThemeExpandKt.setViewThemeIcon$default(var11, "theme_planner_icon_dialog_planner_next_module_cancel", false, false, 6, null);
      }

      var var12: AppCompatImageView = var1.ivPlannerCancel;
      if (var1.ivPlannerCancel != null) {
         Intrinsics.f(var1.ivPlannerCancel, "ivPlannerCancel");
         ThemeExpandKt.setViewThemeIcon$default(var12, "theme_planner_icon_dialog_planner_next_module_cancel", false, false, 6, null);
      }

      var var13: AppCompatImageView = var1.ivTodayTask;
      if (var1.ivTodayTask != null) {
         Intrinsics.f(var1.ivTodayTask, "ivTodayTask");
         ThemeExpandKt.setViewThemeIcon$default(var13, "theme_planner_icon_icon_today_task", false, false, 4, null);
      }

      var var14: GrayScaleTextView = var1.tvPlannerConfirm;
      if (var1.tvPlannerConfirm != null) {
         Intrinsics.f(var1.tvPlannerConfirm, "tvPlannerConfirm");
         ThemeExpandKt.setViewThemeIcon$default(var14, "theme_planner_icon_bg_dialog_planner_start", false, false, 6, null);
      }

      var var15: TextView = var1.celebrityQuotesEn;
      if (var1.celebrityQuotesEn != null) {
         Intrinsics.f(var1.celebrityQuotesEn, "celebrityQuotesEn");
         ThemeExpandKt.setViewThemeColor(var15, "theme_planner_color_celebrity_en");
      }

      var var16: TextView = var1.tvAutonomousNextModule;
      if (var1.tvAutonomousNextModule != null) {
         Intrinsics.f(var1.tvAutonomousNextModule, "tvAutonomousNextModule");
         ThemeExpandKt.setViewThemeColor(var16, "theme_planner_color_celebrity_en");
      }

      var var17: TextView = var1.celebrityQuotesCn;
      if (var1.celebrityQuotesCn != null) {
         Intrinsics.f(var1.celebrityQuotesCn, "celebrityQuotesCn");
         ThemeExpandKt.setViewThemeColor(var17, "theme_planner_color_celebrity_cn");
      }

      var var18: TextView = var1.celebrityQuotesAuthor;
      if (var1.celebrityQuotesAuthor != null) {
         Intrinsics.f(var1.celebrityQuotesAuthor, "celebrityQuotesAuthor");
         ThemeExpandKt.setViewThemeColor(var18, "theme_planner_color_celebrity_cn");
      }

      var var4: LinearLayout = var1.llBgCelebrityQuotes;
      if (var1.llBgCelebrityQuotes != null) {
         Intrinsics.f(var1.llBgCelebrityQuotes, "llBgCelebrityQuotes");
         var var19: Int = ContextKt.getDimens(this.context, dimen.dp_1);
         var var2: Float;
         if (var19 != null) {
            var2 = (float)var19.intValue();
         } else {
            var2 = 1.0F;
         }

         ThemeExpandKt.setViewThemeDrawableColor(var4, "theme_planner_color_celebrity_solid_color", "theme_planner_color_celebrity_stroke_color", var2);
      }

      var var20: TextView = var1.tipLearningMode;
      if (var1.tipLearningMode != null) {
         Intrinsics.f(var1.tipLearningMode, "tipLearningMode");
         ThemeExpandKt.setViewThemeDrawableColor(var20, "theme_planner_color_mode_solid", "theme_planner_color_mode_stroke", 1.0F);
      }

      var var5: TextView = var1.tipLearningMode;
      var var6: java.lang.Boolean;
      if (var1.tipLearningMode != null) {
         Intrinsics.f(var1.tipLearningMode, "tipLearningMode");
         var6 = ThemeExpandKt.setViewThemeColor(var5, "theme_planner_color_mode_stroke");
      } else {
         var6 = null;
      }

      var6;
   }

   public open fun initWidthHeight() {
      DialogKt.setWidthHeight(this, 0.885F, 0.885F);
   }

   public fun setDismissClick(dismissClick: () -> Unit): PlannerListTaskDialog {
      Intrinsics.g(var1, "dismissClick");
      this.setOnDismissListener(new c(var1));
      return this;
   }

   public fun setPromptContent(needShowNextModuleInfo: Boolean, copyrightingPrompt: String?, recommendMode: OperationSource): PlannerListTaskDialog {
      Intrinsics.g(var3, "recommendMode");
      if (!TextUtils.isEmpty(var2) && var1) {
         var var4: ConstraintLayout = (this.getBinding() as DialogPlannerTaskListBinding).clSequentialNextModule;
         Intrinsics.f(var4, "binding.clSequentialNextModule");
         ViewKt.visible(var4);
         (this.getBinding() as DialogPlannerTaskListBinding).tvSequentialNextModule.setText(Html.fromHtml(var2));
      }

      return this;
   }

   public fun setTaskData(plannerData: List<PlannerTask>, itemClick: (String, Int, Int, String?) -> Unit, position: Int): PlannerListTaskDialog {
      Intrinsics.g(var1, "plannerData");
      Intrinsics.g(var2, "itemClick");
      var var4: DialogPlannerTaskListBinding = this.getBinding() as DialogPlannerTaskListBinding;
      if (this.viewPagerAdapter != null && this.viewPagerAdapter != null) {
         this.viewPagerAdapter.updateData(var1);
      }

      this.viewPagerAdapter = new ViewPagerAdapter(this.context, var1, var2);
      (this.getBinding() as DialogPlannerTaskListBinding).viewPager.setAdapter(null);
      (this.getBinding() as DialogPlannerTaskListBinding).viewPager.setAdapter(this.viewPagerAdapter);
      (this.getBinding() as DialogPlannerTaskListBinding).viewPager.setUserInputEnabled(false);
      this.addTabs(var1);
      this.selectedTab(var3, var1);
      return this;
   }

   public fun setTopViewContent(task: PlannerTask?): PlannerListTaskDialog {
      var var7: DialogPlannerTaskListBinding = this.getBinding() as DialogPlannerTaskListBinding;
      if (var1 != null) {
         var var4: java.lang.String = var1.getChineseWord();
         if (var4 != null) {
            var7.celebrityQuotesEn.setText(var4);
         }
      }

      if (var1 != null) {
         var var13: java.lang.String = var1.getEnglishWord();
         if (var13 != null) {
            var7.celebrityQuotesCn.setText(var13);
         }
      }

      if (var1 != null) {
         var var5: java.lang.String = var1.getAuthor();
         if (var5 != null) {
            var var14: TextView = var7.celebrityQuotesAuthor;
            var var6: StringBuilder = new StringBuilder();
            var6.append("------");
            var6.append(var5);
            var14.setText(var6.toString());
         }
      }

      var var16: Int;
      label80: {
         if (var1 != null) {
            var var15: java.util.List = var1.getPlanModelVoList();
            if (var15 != null) {
               var var3: Int;
               if (var15 is java.util.Collection && var15.isEmpty()) {
                  var3 = 0;
               } else {
                  var var17: java.util.Iterator = var15.iterator();
                  var var2: Int = 0;

                  while (true) {
                     var3 = var2;
                     if (!var17.hasNext()) {
                        break;
                     }

                     var var12: Boolean;
                     if ((var17.next() as PlannerItemBean).getItemStatus() == 1) {
                        var12 = true;
                     } else {
                        var12 = false;
                     }

                     if (var12) {
                        if (++var2 < 0) {
                           CollectionsKt.t();
                           throw null;
                        }
                     }
                  }
               }

               var16 = var3;
               break label80;
            }
         }

         var16 = null;
      }

      var var21: Int;
      if (var1 != null) {
         var21 = var1.getSize();
      } else {
         var21 = null;
      }

      var var8: TextView = var7.tvProgress;
      var var9: Context = this.context;
      var var10: StringBuilder = new StringBuilder();
      var10.append("完成度");
      var10.append(var16);
      var10.append('/');
      var10.append(var21);
      var var22: CharSpanBuilder = new CharSpanBuilder(var9, var10.toString());
      var22.first(java.lang.String.valueOf(var16));
      var22.textColor(color.color_FFFFC151);
      var8.setText(var22);
      var16 = null;
      if (var1 != null) {
         var16 = var1.getRecommendMode();
      }

      if (var16 != null && var16 == 1) {
         if (var1.getStatus() === TaskStatus.COMPLETED) {
            var var19: GrayScaleTextView = var7.tvPlannerConfirm;
            Intrinsics.f(var7.tvPlannerConfirm, "plannerTaskListBinding.tvPlannerConfirm");
            ViewKt.inVisible(var19);
         } else {
            var var20: GrayScaleTextView = var7.tvPlannerConfirm;
            Intrinsics.f(var7.tvPlannerConfirm, "plannerTaskListBinding.tvPlannerConfirm");
            ViewKt.visible(var20);
            ViewKt.clickDelay$default(var7.tvPlannerConfirm, new Function1<GrayScaleTextView, Unit>(this, var1) {
               final PlannerTask $task;
               final PlannerListTaskDialog $this_apply;

               public final void invoke(@NotNull GrayScaleTextView var1) {
               }
            }, 0, 0, false, 14, null);
         }

         if (var1.getStatus() === TaskStatus.EXPIRED) {
            var7.tvPlannerConfirm.setGrayScaleEnabled(true);
            var7.tvPlannerConfirm.setEnabled(false);
         } else {
            var7.tvPlannerConfirm.setGrayScaleEnabled(false);
            var7.tvPlannerConfirm.setEnabled(true);
         }

         var7.tipLearningMode.setText(ResourceUtils.getString(string.tip_sequential_learning_mode));
      } else {
         var var11: GrayScaleTextView = var7.tvPlannerConfirm;
         Intrinsics.f(var7.tvPlannerConfirm, "plannerTaskListBinding.tvPlannerConfirm");
         ViewKt.inVisible(var11);
         var7.tipLearningMode.setText(ResourceUtils.getString(string.tip_autonomous_learning_mode));
      }

      return this;
   }

   public inline fun show(func: (PlannerListTaskDialog) -> Unit): PlannerListTaskDialog {
      Intrinsics.g(var1, "func");
      var1.invoke(this);
      this.show();
      return this;
   }
}
