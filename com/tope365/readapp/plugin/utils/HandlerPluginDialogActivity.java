package com.tope365.readapp.plugin.utils

import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.tope365.readapp.maincomponent.model.bean.JumpBookModel
import com.tope365.readapp.maincomponent.ui.view.olddialog.JumpBookDialog
import com.tpln.core.router.provider.SecurityProvider

class HandlerPluginDialogActivity : AppCompatActivity {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var isInitOk: Boolean
   private final val jumpBookDialog: JumpBookDialog
   private final val securityProvider: SecurityProvider


   private fun showSkipBookDialog(it: JumpBookModel?) {
   }

   private fun updateLanguage() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onResume() {
   }
}
