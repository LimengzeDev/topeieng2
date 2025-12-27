package com.tpln.deepread.viewtoremote

import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.graphics.drawable.AnimationDrawable
import android.text.SpannableString
import android.view.View
import android.view.View.OnClickListener
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class DictContentDialog : OnClickListener {
   @JvmStatic
   public DictContentDialog.Companion Companion = new DictContentDialog.Companion(null);
   @JvmStatic
   public int TYPE_BAIDU = 2;
   @JvmStatic
   public int TYPE_QQ = 3;
   @JvmStatic
   public int TYPE_SOGOU = 1;

   private final var animationDrawable: AnimationDrawable?
   private final var dictDialog: Dialog?
   private final var img: ImageView?
   public final val isShowing: Boolean
      public final get() {
         return false;
      }

   private final var ivReport: ImageView?
   private final var listener: com.tpln.deepread.viewtoremote.DictContentDialog.onStatusChangeListener?
   private final var llLoading: LinearLayout?
   private final var tipTextView: TextView?
   private final var tvBaidu: TextView?
   private final var tvContent: TextView?
   private final var tvQQ: TextView?
   private final var tvSogou: TextView?


   @SensorsDataInstrumented
   @JvmStatic
   fun `createDict$lambda-0`(var0: DictContentDialog, var1: View) {
   }

   @JvmStatic
   fun `createDict$lambda-1`(var0: DictContentDialog, var1: DialogInterface) {
   }

   @JvmStatic
   fun `createDict$lambda-2`(var0: DictContentDialog, var1: DialogInterface) {
   }

   @JvmStatic
   fun `show$lambda-4`(var0: DictContentDialog) {
   }

   public fun createDict(context: Context): Dialog {
      return null;
   }

   public fun dismiss() {
   }

   public fun hideTab() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public fun setContent(content: SpannableString) {
   }

   public fun setOnStatusChangeListener(listener: com.tpln.deepread.viewtoremote.DictContentDialog.onStatusChangeListener?) {
   }

   public fun show() {
   }

   companion object Companion private constructor() {
      public const val TYPE_BAIDU: Int
      public const val TYPE_QQ: Int
      public const val TYPE_SOGOU: Int

   }

   interface onStatusChangeListener {
      public abstract fun cancel() {
      }

      public abstract fun report() {
      }

      public abstract fun server(id: Int) {
      }
   }
}
