package com.tpln.crossprocess

import android.app.Application
import android.content.res.Configuration
import com.alibaba.android.arouter.facade.template.IProvider

interface PluginProvider : IProvider {
   public abstract fun attachBaseContext(base: Application) {
   }

   public abstract fun onConfigurationChanged(newConfig: Configuration) {
   }

   public abstract fun onCreate() {
   }

   public abstract fun onLowMemory() {
   }

   public abstract fun onTrimMemory(level: Int) {
   }
}
