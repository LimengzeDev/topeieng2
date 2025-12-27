package com.tpln.module.home.lotterydraw

import android.app.Activity
import android.graphics.Color
import android.text.SpannableStringBuilder
import android.text.style.ForegroundColorSpan
import android.view.View
import android.view.Window
import android.widget.Button
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.exts.ViewKt
import com.tpln.core.utils.ResourceUtils
import com.tpln.refactor.R.color
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.DialogLotteryDrawBinding
import com.tpln.view.dialog.BaseDialog
import com.tpln.view.exts.DialogKt
import java.lang.ref.WeakReference
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class LotteryDrawDialog(mActivity: Activity) : BaseDialog<DialogLotteryDrawBinding> {
   private final val activity: WeakReference<Activity>

   init {
      Intrinsics.g(var1, "mActivity");
      super(var1);
      this.activity = new WeakReference<>(var1);
   }

   private fun getSpannableContent(allContent: String, vararg formatContents: String?, formatColor: String?): SpannableStringBuilder {
      var var4: Boolean;
      if (var1 != null && var1.length() != 0) {
         var4 = 0;
      } else {
         var4 = 1;
      }

      if (!var4) {
         var4 = (boolean)1;
         if (var2 != null) {
            if (var2.length == 0) {
               var4 = (boolean)1;
            } else {
               var4 = (boolean)0;
            }

            if (var4) {
               var4 = (boolean)1;
            } else {
               var4 = (boolean)0;
            }
         }

         if (!var4) {
            var var10000: Exception;
            label86: {
               var var6: Int;
               var var9: SpannableStringBuilder;
               try {
                  var9 = new SpannableStringBuilder(var1);
                  var6 = var2.length;
               } catch (Exception var15) {
                  var10000 = var15;
                  break label86;
               }

               var4 = 0;

               while (true) {
                  if (var4 >= var6) {
                     return var9;
                  }

                  var var10: java.lang.String = var2[var4];
                  var var21: java.lang.String;
                  if (var2[var4] == null) {
                     var21 = "";
                  } else {
                     var21 = var10;
                  }

                  var var7: Int;
                  try {
                     var7 = StringsKt.c0(var1, var21, 0, false, 6, null);
                  } catch (Exception var14) {
                     var10000 = var14;
                     break;
                  }

                  if (var7 >= 0) {
                     try {
                        var22 = new ForegroundColorSpan(Color.parseColor(var3));
                     } catch (Exception var13) {
                        var10000 = var13;
                        break;
                     }

                     var var20: Int;
                     if (var10 != null) {
                        try {
                           var20 = var10.length();
                        } catch (Exception var12) {
                           var10000 = var12;
                           break;
                        }
                     } else {
                        var20 = 0;
                     }

                     try {
                        var9.setSpan(var22, var7, var20 + var7, 33);
                     } catch (Exception var11) {
                        var10000 = var11;
                        break;
                     }
                  }

                  var4++;
               }
            }

            var10000.printStackTrace();
            return new SpannableStringBuilder();
         }
      }

      return new SpannableStringBuilder();
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-0`(var0: LotteryDrawDialog, var1: View) {
      Intrinsics.g(var0, "this$0");
      var0.toDismiss();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public open fun getLayoutId(): Int {
      return layout.dialog_lottery_draw;
   }

   public open fun initView(binding: DialogLotteryDrawBinding) {
      Intrinsics.g(var1, "binding");
      this.setCancelable(false);
      this.setCanceledOnTouchOutside(false);
      var1.ivClose.setOnClickListener(new a(this));
      var var2: Window = this.getWindow();
      if (var2 != null) {
         var2.setBackgroundDrawableResource(color.half_black);
      }
   }

   public open fun initWidthHeight() {
      DialogKt.setWidth(this, 1.0F);
      DialogKt.setHeight(this, 1.0F);
      var var1: Window = this.getWindow();
      if (var1 != null) {
         var1.setGravity(80);
      }
   }

   public fun showDialog(lotteryDrawInfo: LotteryDrawInfo?) {
      var var4: Activity = this.activity.get();
      if (var4 != null && !var4.isFinishing() && !var4.isDestroyed()) {
         var var10: java.lang.String;
         if (var1 != null) {
            var10 = var1.getRewardTitle();
         } else {
            var10 = null;
         }

         (this.getBinding() as DialogLotteryDrawBinding).tvDialogEnCommonTipsTitle.setText(var10);
         var var11: LotteryDrawDialogType = null;
         if (var1 != null) {
            var11 = var1.getLotteryDrawDialogType();
         }

         var var2: Int;
         if (var11 == null) {
            var2 = -1;
         } else {
            var2 = LotteryDrawDialog.WhenMappings.$EnumSwitchMapping$0[var11.ordinal()];
         }

         if (var2 != 1) {
            if (var2 == 2) {
               var var7: java.lang.String = var1.getPrizeName();
               if (var7 != null) {
                  var var3: Int = string.lottery_draw_address_content;
                  var2 = string.lottery_draw_address;
                  var var15: java.lang.String = ResourceUtils.getString(string.lottery_draw_address);
                  var var14: java.lang.String = "";
                  var var12: java.lang.String = var15;
                  if (var15 == null) {
                     var12 = "";
                  }

                  var15 = ResourceUtils.stringFormat(var3, var7, var12);
                  var var13: java.lang.String = var15;
                  if (var15 == null) {
                     var13 = "";
                  }

                  var var8: TextView = (this.getBinding() as DialogLotteryDrawBinding).tvDialogEnCommonTipsContent;
                  var15 = ResourceUtils.getString(var2);
                  if (var15 != null) {
                     var14 = var15;
                  }

                  var8.setText(this.getSpannableContent(var13, new java.lang.String[]{var7, var14}, "#FF8345"));
               }

               (this.getBinding() as DialogLotteryDrawBinding).btnDialogEnCommonTipsAccept.setText(ResourceUtils.getString(string.lottery_draw_address));
               ViewKt.clickDelay$default((this.getBinding() as DialogLotteryDrawBinding).btnDialogEnCommonTipsAccept, new Function1<Button, Unit>(var1) {
                  final LotteryDrawInfo $lotteryDrawInfo;

                  public final void invoke(@NotNull Button var1) {
                  }
               }, 0, 0, false, 14, null);
            }
         } else {
            (this.getBinding() as DialogLotteryDrawBinding).tvDialogEnCommonTipsContent.setText(ResourceUtils.getString(string.lottery_draw_go_content));
            (this.getBinding() as DialogLotteryDrawBinding).btnDialogEnCommonTipsAccept.setText(ResourceUtils.getString(string.lottery_draw_go));
            ViewKt.clickDelay$default((this.getBinding() as DialogLotteryDrawBinding).btnDialogEnCommonTipsAccept, new Function1<Button, Unit>(var1) {
               final LotteryDrawInfo $lotteryDrawInfo;

               public final void invoke(@NotNull Button var1) {
               }
            }, 0, 0, false, 14, null);
         }

         this.show();
      }
   }

   public fun toDismiss() {
      var var1: Activity = this.activity.get();
      if (var1 != null && !var1.isDestroyed() && !var1.isFinishing() && this.isShowing()) {
         this.dismiss();
      }
   }
}
