package com.tpln.crossprocess

import androidx.appcompat.app.AppCompatActivity
import com.alibaba.android.arouter.facade.template.IProvider

interface DeskTopProvider : IProvider {
   public abstract fun doLoginInfo() {
   }

   public abstract fun getLoginBeanString(): String {
   }

   public abstract fun isInDeskTop(): Boolean {
   }

   public abstract fun setLoginBeanString(loginBeanString: String) {
   }

   public abstract fun toHomeOrOther(activity: AppCompatActivity) {
   }
}
