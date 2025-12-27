package com.tope365.readapp.plugin.utils

import android.annotation.SuppressLint
import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.view.WindowManager.LayoutParams
import android.widget.ImageView
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.readapp.basecommon.commonutils.AppUtils
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.ResourceUtils
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.R.drawable
import com.tpln.refactor.R.id
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityPluginRestartBinding
import com.tpln.view.theme.ThemeExpandKt
import com.tpln.view.theme.ThemeResourceManager
import kotlin.jvm.internal.Intrinsics

@Route(name = "插件重启provider", path = "/maincomponent/plugin/restart")
class PluginRestartActivity : UiStateActivity<ActivityPluginRestartBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var pluginName: String?


   private fun showReStartAppDialog(paramContent: String?) {
      var var2: Dialog = new Dialog(this);
      var2.setCancelable(false);
      if (var2.getWindow() != null) {
         var var3: Window = var2.getWindow();
         Intrinsics.d(var3);
         var3.setBackgroundDrawableResource(17170445);
      }

      var var4: View = LayoutInflater.from(this).inflate(layout.dialog_initiation_notickets, null, false);
      var var6: ImageView = var4.findViewById(id.initiation_icon_rules_bg) as ImageView;
      var var5: TextView = var4.findViewById(id.initiation_rules_tv) as TextView;
      var var7: TextView = var4.findViewById(id.initiation_know_tv) as TextView;
      var var10: ImageView = var4.findViewById(id.initiation_rules_know) as ImageView;
      if (ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(this, "theme_common_icon_bg_ticket_dialog") != null) {
         var10.setImageResource(drawable.initiation_rules_know_i5);
         Intrinsics.f(var5, "rules_tv_text");
         ThemeExpandKt.setViewThemeColor(var5, "theme_common_color_plugin_dialog_tip");
         Intrinsics.f(var7, "reStart_tv_text");
         ThemeExpandKt.setViewThemeColor(var7, "theme_common_color_plugin_dialog_btn_text_color");
      }

      var6.setBackgroundResource(drawable.initiation_ticket_bg);
      var7.setText("重新启动");
      var5.setText(ResourceUtils.stringFormat(string.plugin_update_tips_common, var1));
      var var8: Window = var2.getWindow();
      Intrinsics.d(var8);
      var var11: LayoutParams = var8.getAttributes();
      var11.y = -100;
      var var9: Window = var2.getWindow();
      Intrinsics.d(var9);
      var9.setAttributes(var11);
      var2.setContentView(var4);
      var2.show();
      var10.setOnClickListener(new n(var2, this));
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `showReStartAppDialog$lambda-1`(var0: Dialog, var1: PluginRestartActivity, var2: View) {
      Intrinsics.g(var0, "$reStartAppDialog");
      Intrinsics.g(var1, "this$0");
      var0.dismiss();
      LDBus.INSTANCE.sendSpecial("HOME_CLOSE_GAME", "");
      var1.finish();
      AppUtils.relaunchApp(true);
      SensorsDataAutoTrackHelper.trackViewOnClick(var2);
   }

   fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return layout.activity_plugin_restart;
   }

   public open fun initArgus() {
      super.initArgus();
      var var1: Bundle = this.getIntent().getExtras();
      if (var1 != null) {
         this.pluginName = var1.getString("pluginName");
      }
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      this.showReStartAppDialog(this.pluginName);
   }

   @SuppressLint(["SourceLockedOrientationActivity"])
   protected open fun onStart() {
      super.onStart();
      this.setRequestedOrientation(1);
   }
}
