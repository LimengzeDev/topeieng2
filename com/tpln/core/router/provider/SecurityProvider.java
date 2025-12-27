package com.tpln.core.router.provider

import androidx.fragment.app.FragmentActivity
import com.alibaba.android.arouter.facade.template.IProvider

interface SecurityProvider : IProvider {
   public abstract fun openThePasswordBox(fragmentActivity: FragmentActivity?, openFrom: Int, forwardTo: Int, listener: OnPwdListener?) {
   }
}
