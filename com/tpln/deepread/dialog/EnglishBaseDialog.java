package com.tpln.deepread.dialog

import android.app.Dialog
import android.content.Context
import android.text.SpannableStringBuilder
import android.view.View
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.CompoundButton.OnCheckedChangeListener
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.dialog.DialogInterface.onDialogAccpetClickListener
import com.tpln.deepread.dialog.DialogInterface.onDialogCancelClickListener

class EnglishBaseDialog : DialogInterface, OnCheckedChangeListener {
   public final var cancelButton: TextView?
      internal final set(<set-?>) {
      }

   public final val checkBoxStatus: Boolean
      public final get() {
         return false;
      }

   private final var context: Context?
   protected final var dialog: Dialog?
      internal set
   protected final var height: Int
      internal set
   protected final var isCancelable: Boolean
      internal set
   protected final var isCanceledOnTouchOutside: Boolean
      internal set
   private final var isPlayMp3: Boolean
   private final var isSetLayout: Boolean
   public final var isShow: Boolean
      private set
   public final val isShowing: Boolean
      public final get() {
         return false;
      }

   protected final var ivClose: ImageView?
      internal set
   private final var obj: Any?
   protected final var rbAccpet: CheckBox?
      internal set
   protected final var tvAccpet: TextView?
      internal set
   protected final var tvAccpetText: TextView?
      internal set
   private final var tvClose: TextView?
   protected final var tvContent: TextView?
      internal set
   protected final var tvTitle: TextView?
      internal set
   protected final var width: Int
      internal set
   private final var xmlLayout: Int



   @SensorsDataInstrumented
   @JvmStatic
   fun `setAccpet$lambda-3`(var0: DialogInterface.onDialogAccpetClickListener, var1: java.lang.String, var2: EnglishBaseDialog, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setAccpet$lambda-4`(var0: DialogInterface.onDialogAccpetClickListener, var1: java.lang.String, var2: EnglishBaseDialog, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setCancel$lambda-5`(var0: DialogInterface.onDialogCancelClickListener, var1: java.lang.String, var2: EnglishBaseDialog, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setCancel$lambda-6`(var0: DialogInterface.onDialogCancelClickListener, var1: java.lang.String, var2: EnglishBaseDialog, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setCloseShow$lambda-0`(var0: EnglishBaseDialog, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setCloseShow$lambda-1`(var0: DialogInterface.onDialogCancelClickListener, var1: java.lang.String, var2: EnglishBaseDialog, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setCloseShow$lambda-2`(var0: DialogInterface.onDialogCancelClickListener, var1: java.lang.String, var2: EnglishBaseDialog, var3: View) {
   }

   public open fun create(context: Context): EnglishBaseDialog {
      return null;
   }

   public open fun dismiss(): EnglishBaseDialog {
      return null;
   }

   public fun init() {
   }

   @SensorsDataInstrumented
   public open fun onCheckedChanged(buttonView: CompoundButton, isChecked: Boolean) {
   }

   public fun setAccpet(accpet: String?, textSize: Float, listener: onDialogAccpetClickListener<String>?): EnglishBaseDialog {
      return null;
   }

   public open fun setAccpet(accpet: String?, listener: onDialogAccpetClickListener<String>?): EnglishBaseDialog? {
      return null;
   }

   public fun setCancel(cancel: String?, textSize: Float, listener: onDialogCancelClickListener<String>?): EnglishBaseDialog {
      return null;
   }

   public open fun setCancel(cancel: String?, listener: onDialogCancelClickListener<String>?): EnglishBaseDialog {
      return null;
   }

   public fun setCloseShow(isShowClose: Boolean): EnglishBaseDialog {
      return null;
   }

   public fun setCloseShow(isShowClose: Boolean, text: String?, listener: onDialogCancelClickListener<String>?): EnglishBaseDialog {
      return null;
   }

   public fun setContent(spannable: SpannableStringBuilder?): EnglishBaseDialog {
      return null;
   }

   public open fun setContent(content: String?): EnglishBaseDialog {
      return null;
   }

   public fun setContent(content: String?, textSize: Float, gravity: Int): EnglishBaseDialog {
      return null;
   }

   public fun setHw(height: Int, width: Int): EnglishBaseDialog {
      return null;
   }

   public fun setIsCancelable(isCancelable: Boolean): EnglishBaseDialog {
      return null;
   }

   public fun setIsCanceledOnTouchOutside(isCanceledOnTouchOutside: Boolean): EnglishBaseDialog {
      return null;
   }

   public fun setLayoutXml(): Int {
      return 0;
   }

   public open fun setObj(obj: Any?): EnglishBaseDialog {
      return null;
   }

   public open fun setTitle(title: String): EnglishBaseDialog {
      return null;
   }

   public open fun show(): EnglishBaseDialog {
      return null;
   }

   public fun showTitle(isShow: Boolean): EnglishBaseDialog {
      return null;
   }
}
