package com.tope365.readapp.plugin.utils

import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.refactor.R.drawable
import com.tpln.refactor.databinding.ActivityPluginLoadBinding

@Route(name = "插件跳转横屏activity", path = "/maincomponent/plugin/jumpLoadLandScape")
class PluginLoadLandScapeActivity : PluginLoadActivity {
   open public java.util.Map<Integer, View> _$_findViewCache;


   override fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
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

   public override fun initView() {
      (this.getBinding() as ActivityPluginLoadBinding).rlParent.setBackgroundResource(drawable.bg_plugin_load_page_landscape);
   }
}
