package com.tpln.deepread.olddialog

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.content.DialogInterface.OnCancelListener
import android.content.DialogInterface.OnDismissListener
import android.view.LayoutInflater
import android.view.View
import android.view.View.OnClickListener
import android.view.ViewGroup.LayoutParams
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

abstract class DialogEx : OnClickListener, IInitialize, IOption {
   protected final var TAG: String
      internal set
   public open val contentHeaderViewId: Int
      public open get() {
         return 0;
      }

   protected final var contentView: View?
      internal set
   protected final val context: Context
   public final val isShowing: Boolean
      public final get() {
         return false;
      }

   protected final val layoutInflater: LayoutInflater
      protected final get() {
         return null;
      }

   private final var mDialog: Dialog?
   private final var mDismissLsn: OnClickListener?
   protected open val params: LayoutParams?
      protected open get() {
         return null;
      }


   open fun DialogEx(var1: Context?) {
   }

   private fun init() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setDismissClicker$lambda-0`(var0: DialogEx, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setDismissClicker$lambda-1`(var0: DialogEx, var1: View) {
   }

   protected fun dialogDismiss() {
   }

   protected open fun dialogShow() {
   }

   public fun dismiss() {
   }

   protected fun findViewById(id: Int): View {
      return null;
   }

   public fun getmDialog(): Dialog? {
      return null;
   }

   public override fun goneView(v: View?) {
   }

   public override fun hideView(v: View?) {
   }

   public override fun initTitleBar() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   protected fun setAnimation(dialogStyleId: Int) {
   }

   public fun setCancelable(flag: Boolean) {
   }

   public fun setCanceledOnTouchOutside(cancel: Boolean) {
   }

   protected fun setDimAmount(amount: Float) {
   }

   protected fun setDismissClicker(viewId: Int) {
   }

   protected fun setDismissClicker(v: View?) {
   }

   protected fun setGravity(gravity: Int) {
   }

   public fun setOnCancelListener(listener: OnCancelListener?) {
   }

   protected fun setOnClickListener(resId: Int) {
   }

   public fun setOnDismissListener(listener: OnDismissListener?) {
   }

   public fun setType(type: Int) {
   }

   public fun show() {
   }

   protected fun showToast(strResId: Int) {
   }

   protected fun showToast(content: String?) {
   }

   public override fun showView(v: View?) {
   }

   protected fun startActivity(intent: Intent?) {
   }

   public override fun startActivity(cls: Class<*>?) {
   }

   public override fun startActivityForResult(cls: Class<*>?, requestCode: Int) {
   }
}
