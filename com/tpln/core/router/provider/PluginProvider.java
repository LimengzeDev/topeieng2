package com.tpln.core.router.provider

import android.os.Bundle
import com.alibaba.android.arouter.facade.template.IProvider

interface PluginProvider : IProvider {
   public abstract fun toOtherPlugin(fromPluginPkgName: String, destPluginPkgName: String, classPath: String, bundle: Bundle?) {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
