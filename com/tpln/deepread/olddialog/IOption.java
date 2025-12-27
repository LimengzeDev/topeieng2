package com.tpln.deepread.olddialog

import android.view.View

interface IOption {
   public abstract fun goneView(v: View?) {
   }

   public abstract fun hideView(v: View?) {
   }

   public abstract fun showView(v: View?) {
   }

   public abstract fun startActivity(cls: Class<*>?) {
   }

   public abstract fun startActivityForResult(cls: Class<*>?, requestCode: Int) {
   }
}
