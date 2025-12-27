package com.tpln.deepread.viewtoremote

import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.view.View
import android.view.View.OnClickListener
import android.widget.ImageView
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class SentenceHintDialog : OnClickListener {
   private final val KOne: Int
   private final val KThree: Int
   private final val KTwo: Int
   private final val TAG: String
   private final var exitDialog: Dialog?
   private final var mImageId: Int
   private final var mIndex: Int
   private final var mIsDismissDialog: Boolean
   protected final var mOnDialogClickListener: com.tpln.deepread.viewtoremote.SentenceHintDialog.OnDialogClickListener?
      internal set
   private final var mTypeName: String?
   public final var mcontext: Context?
      internal set
   public final var sentence_hint_dialog: ImageView?
      internal set
   private final var sentence_hint_dialog_selectNo: TextView?
   private final var sentence_hint_dialog_selectYes: TextView?


   @JvmStatic
   fun `createExit$lambda-0`(var0: SentenceHintDialog, var1: DialogInterface) {
   }

   @JvmStatic
   fun `createExit$lambda-1`(var0: DialogInterface) {
   }

   public fun createExit(context: Context?): Dialog {
      return null;
   }

   public fun dismiss() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public fun setCancelable(isCancel: Boolean) {
   }

   public fun setCanceledOnTouchOutside(isCancel: Boolean) {
   }

   public fun setImage(imageId: Int, isDismissDialog: Boolean, index: Int, typeName: String?) {
   }

   public fun setImageId(imageId: Int, isDismissDialog: Boolean, index: Int, typeName: String?) {
   }

   public fun setImageReview(path: String?) {
   }

   public fun setOnDialogClickListener(listener: com.tpln.deepread.viewtoremote.SentenceHintDialog.OnDialogClickListener?) {
   }

   public fun show() {
   }

   interface OnDialogClickListener {
      public abstract fun onDialogClick(event: com.tpln.deepread.viewtoremote.SentenceHintDialog.TDialogClickEvent?) {
      }
   }

   enum class TDialogClickEvent {
      @JvmStatic
      btnone,
      @JvmStatic
      btnthree,
      @JvmStatic
      btntwo;
      @JvmStatic
      private SentenceHintDialog.TDialogClickEvent[] $VALUES = $values();

   }
}
