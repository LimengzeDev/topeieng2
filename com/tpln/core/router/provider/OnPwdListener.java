package com.tpln.core.router.provider

import androidx.fragment.app.FragmentActivity

interface OnPwdListener {
   public abstract fun onPwdCheckSuccess(activity: FragmentActivity?, forwordTo: Int) {
   }
}
