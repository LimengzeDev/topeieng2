package com.tpln.habitclock.activity

import android.webkit.WebView
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelLazy
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelProvider.Factory
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.habitclock.R.layout
import com.tpln.habitclock.bean.HabitRuleModel
import com.tpln.habitclock.databinding.ActivityRuleBinding
import com.tpln.habitclock.util.ExtsKt
import com.tpln.habitclock.viewmodel.HabitClockViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Success
import com.tpln.webview.TPWebView
import com.tpln.webview.builder.WebBuilder
import com.tpln.webview.builder.WebSetting
import com.tpln.webview.listener.WebViewListener
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import me.jessyan.autosize.internal.CancelAdapt
import org.jetbrains.annotations.NotNull

@Route(name = "学习习惯规则", path = "/habitclock/rule")
class RuleActivity : HabitClockBaseActivity<ActivityRuleBinding>, WebViewListener, CancelAdapt {
   @JvmStatic
   public RuleActivity.Companion Companion = new RuleActivity.Companion(null);
   @JvmStatic
   public java.lang.String HABIT_TYPE = "habitType";

   private final var habitType: Int
   private final val viewModel: HabitClockViewModel by new ViewModelLazy(Reflection.b(HabitClockViewModel.class), new Function0<ViewModelStore>(this) {
      final ComponentActivity $this_viewModels;

      @NotNull
      public final ViewModelStore invoke() {
         return null;
      }
   }, new Function0<Factory>(this) {
      final ComponentActivity $this_viewModels;

      @NotNull
      public final Factory invoke() {
         return null;
      }
   })
      private final get() {
         return this.viewModel$delegate.getValue() as HabitClockViewModel;
      }



   @JvmStatic
   fun `initObserve$lambda-5`(var0: RuleActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var4: HabitRuleModel = (var1 as Success).getData() as HabitRuleModel;
         if (var4 != null) {
            if (ExtsKt.isEnglish()) {
               if (var0.habitType == 1) {
                  var var2: TPWebView = (var0.getBinding() as ActivityRuleBinding).webview;
                  var var5: WebBuilder = new WebBuilder(var4.getStudyHabitHelpUrl());
                  var5.displayZoomControls = false;
                  var2.setWebAttribute(var0, new WebSetting(var5), var0);
               } else {
                  var var9: TPWebView = (var0.getBinding() as ActivityRuleBinding).webview;
                  var var6: WebBuilder = new WebBuilder(var4.getDailyHabitHelpUrl());
                  var6.displayZoomControls = false;
                  var9.setWebAttribute(var0, new WebSetting(var6), var0);
               }
            } else if (var0.habitType == 1) {
               var var10: TPWebView = (var0.getBinding() as ActivityRuleBinding).webview;
               var var13: WebBuilder = new WebBuilder(var4.getChineseStudyHabitHelpUrl());
               var13.displayZoomControls = false;
               var10.setWebAttribute(var0, new WebSetting(var13), var0);
            } else {
               var var11: TPWebView = (var0.getBinding() as ActivityRuleBinding).webview;
               var var8: WebBuilder = new WebBuilder(var4.getChineseDailyHabitHelpUrl());
               var8.displayZoomControls = false;
               var11.setWebAttribute(var0, new WebSetting(var8), var0);
            }
         }
      }
   }

   public open fun bindAction() {
   }

   public open fun bindVm(): BaseViewModel {
      return this.getViewModel();
   }

   public open fun callJSMethod(method: String?) {
   }

   public open fun callJSMethod(method: String?, params: String?) {
   }

   public open fun closeWin() {
      this.finish();
   }

   public open fun getLayoutId(): Int {
      return layout.activity_rule;
   }

   public open fun initData() {
      this.habitType = this.getIntent().getIntExtra("habitType", 1);
      this.getViewModel().requestRule();
   }

   public open fun initObserve() {
      this.getViewModel().getRule().observe(this, new a0(this));
   }

   public open fun initView() {
   }

   public open fun isCanClose(isCanClose: Boolean) {
   }

   public open fun onPageLoadErrorPage(url: String?) {
   }

   public open fun onPageLoadFinished(url: String?) {
   }

   public open fun onPageStarted(url: String?) {
   }

   public open fun shouldOverrideUrlLoading(webView: WebView?, url: String?): Boolean {
      return false;
   }

   companion object Companion private constructor() {
      public const val HABIT_TYPE: String

   }
}
