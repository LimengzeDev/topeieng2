package com.tpln.deepread.viewtoremote.popwindow

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.View.OnClickListener
import android.widget.PopupWindow
import android.widget.PopupWindow.OnDismissListener
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.olddialog.IInitialize
import com.tpln.deepread.olddialog.IOption

abstract class PopupWindowEx : IInitialize, IOption, OnDismissListener, OnClickListener {
   @JvmStatic
   public PopupWindowEx.Companion Companion = new PopupWindowEx.Companion(null);
   @JvmStatic
   private float KDefaultDimAmount = 0.3F;
   @JvmStatic
   public int MATCH_PARENT = -1;
   @JvmStatic
   public int WRAP_CONTENT = -2;

   private final val KMaxAlpha: Int
   protected final val TAG: String
   public open val contentHeaderViewId: Int
      public open get() {
         return 0;
      }

   public final val contentView: View
      public final get() {
         return null;
      }

   protected final val context: Context
   public final val isShowing: Boolean
      public final get() {
         return false;
      }

   protected final val layoutInflater: LayoutInflater
      protected final get() {
         return null;
      }

   private final var mContentView: View?
   private final var mDimWindow: PopupWindow?
   private final var mEnableDim: Boolean
   private final var mOnDismissListener: OnDismissListener?
   private final var mPopupWindow: PopupWindow?
   public abstract val windowHeight: Int
   public abstract val windowWidth: Int

   open fun PopupWindowEx(var1: Context) {
   }

   private fun createDimWindow() {
   }

   private fun init() {
   }

   private fun setDimAmount(amount: Float) {
   }

   public fun dismiss() {
   }

   public fun findViewById(id: Int): View {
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

   public open fun onDismiss() {
   }

   public fun setDimEnabled(enabled: Boolean) {
   }

   public fun setDimEnabled(enabled: Boolean, amount: Float) {
   }

   public fun setFocusable(focusable: Boolean) {
   }

   public fun setHeight(height: Int) {
   }

   public fun setOnDismissListener(listener: OnDismissListener?) {
   }

   public fun setOutsideTouchable(touchable: Boolean) {
   }

   public fun setTouchOutsideDismissEnabled(enabled: Boolean) {
   }

   public fun setTouchable(touchable: Boolean) {
   }

   public fun setWidth(width: Int) {
   }

   public fun showAsDropDown(anchor: View?) {
   }

   public fun showAsDropDown(anchor: View?, xoff: Int, yoff: Int) {
   }

   public fun showAtLocation(parent: View?, gravity: Int, x: Int, y: Int) {
   }

   public override fun showView(v: View?) {
   }

   public override fun startActivity(cls: Class<*>?) {
   }

   public override fun startActivityForResult(cls: Class<*>?, requestCode: Int) {
   }

   public fun update(anchor: View?, xoff: Int, yoff: Int, width: Int, height: Int) {
   }

   companion object Companion private constructor() {
      private const val KDefaultDimAmount: Float
      public const val MATCH_PARENT: Int
      public const val WRAP_CONTENT: Int

   }
}
