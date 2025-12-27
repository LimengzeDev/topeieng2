package com.tpln.module.quickest.dialog

import android.annotation.SuppressLint
import android.content.Context
import android.text.Html
import android.text.TextUtils
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.tpln.core.exts.ViewKt
import com.tpln.core.utils.ResourceUtils
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.DialogQuickestSynchronousBinding
import com.tpln.view.dialog.BaseDialog
import com.tpln.view.exts.DialogKt
import com.tpln.view.theme.ThemeExpandKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class QuickestSynchronousDialog(context: Context, content: String, isShowTwoBtn: Boolean, back: (Int) -> Unit) : BaseDialog<DialogQuickestSynchronousBinding> {
   private final val back: (Int) -> Unit
   private final var content: String
   private final val isShowTwoBtn: Boolean

   init {
      Intrinsics.g(var1, "context");
      Intrinsics.g(var2, "content");
      Intrinsics.g(var4, "back");
      super(var1);
      this.content = var2;
      this.isShowTwoBtn = var3;
      this.back = var4;
   }

   public open fun getLayoutId(): Int {
      return layout.dialog_quickest_synchronous;
   }

   @SuppressLint(["SetTextI18n"])
   public open fun initView(binding: DialogQuickestSynchronousBinding) {
      Intrinsics.g(var1, "binding");
      this.setCanceledOnTouchOutside(false);
      this.setCancelable(false);
      var var2: ImageView = var1.dialogQuickestSynchronousIvHead;
      Intrinsics.f(var1.dialogQuickestSynchronousIvHead, "dialogQuickestSynchronousIvHead");
      ThemeExpandKt.setViewThemeIcon$default(var2, "theme_etplisten_icon_dialog_head", false, false, 4, null);
      var var3: LinearLayout = var1.dialogQuickestSynchronousLlBody;
      Intrinsics.f(var1.dialogQuickestSynchronousLlBody, "dialogQuickestSynchronousLlBody");
      ThemeExpandKt.setViewThemeDrawableColor$default(var3, "theme_etplisten_color_f8f2e6", null, 0.0F, 4, null);
      var var4: TextView = var1.dialogQuickestSynchronousTvReTry;
      Intrinsics.f(var1.dialogQuickestSynchronousTvReTry, "dialogQuickestSynchronousTvReTry");
      ThemeExpandKt.setViewThemeDrawableColor$default(var4, null, "theme_etplisten_color_b87031", 0.0F, 4, null);
      var var5: TextView = var1.dialogQuickestSynchronousTvReTry;
      Intrinsics.f(var1.dialogQuickestSynchronousTvReTry, "dialogQuickestSynchronousTvReTry");
      ThemeExpandKt.setViewThemeColor(var5, "theme_etplisten_color_b87031");
      var var6: TextView = var1.dialogQuickestSynchronousTvIKnow;
      Intrinsics.f(var1.dialogQuickestSynchronousTvIKnow, "dialogQuickestSynchronousTvIKnow");
      ThemeExpandKt.setViewThemeDrawableColor$default(var6, "theme_etplisten_color_e9cdb2", null, 0.0F, 4, null);
      var var7: TextView = var1.dialogQuickestSynchronousTvIKnow;
      Intrinsics.f(var1.dialogQuickestSynchronousTvIKnow, "dialogQuickestSynchronousTvIKnow");
      ThemeExpandKt.setViewThemeColor(var7, "theme_etplisten_color_b87031");
      if (this.isShowTwoBtn) {
         var var8: TextView = var1.dialogQuickestSynchronousTvReTry;
         Intrinsics.f(var1.dialogQuickestSynchronousTvReTry, "dialogQuickestSynchronousTvReTry");
         ViewKt.visible(var8);
         var1.dialogQuickestSynchronousTvIKnow.setText(ResourceUtils.getString(string.check_continue_study));
      }

      if (Intrinsics.b(java.lang.String.valueOf(ResourceUtils.getString(string.person_info_delete_quickest_hint)), this.content)) {
         var1.dialogQuickestSynchronousTvIKnow.setText(ResourceUtils.getString(string.no));
         var1.dialogQuickestSynchronousTvReTry.setText(ResourceUtils.getString(string.yes));
      }

      if (TextUtils.isEmpty(this.content)) {
         this.content = java.lang.String.valueOf(ResourceUtils.getString(string.listen_crash_course_progress_syncing_hint));
      }

      var1.dialogQuickestSynchronousTvContent.setText(Html.fromHtml(this.content));
      ViewKt.clickDelay$default(var1.dialogQuickestSynchronousTvIKnow, new Function1<TextView, Unit>(this) {
         final QuickestSynchronousDialog this$0;

         public final void invoke(@NotNull TextView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1.dialogQuickestSynchronousTvReTry, new Function1<TextView, Unit>(this) {
         final QuickestSynchronousDialog this$0;

         public final void invoke(@NotNull TextView var1) {
         }
      }, 0, 0, false, 14, null);
   }

   public open fun initWidthHeight() {
      DialogKt.setWidthHeight(this, 1.0F, 1.0F);
   }
}
