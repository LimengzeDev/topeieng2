package com.tpln.module.pay

import android.app.Activity
import androidx.fragment.app.FragmentActivity
import com.readapp.basecommon.commonutils.Utils
import com.readapp.bean.LoginModel
import com.readapp.bean.LoginModel.AccountDeadLine
import com.tope365.readapp.logincomponent.model.bean.PowerEntity
import com.tope365.readapp.logincomponent.utils.UserUtil
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.ToastUtils
import com.tpln.module.pay.PayUtils.NeedNext
import com.tpln.refactor.R.string
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Ref.BooleanRef

class ProductPowerCheck {
   @JvmStatic
   public ProductPowerCheck.Companion Companion = new ProductPowerCheck.Companion(null);
   @JvmStatic
   private java.lang.String mKeyPayNotify = "HabitClockPayInfoNeedNotify";
   @JvmStatic
   private java.lang.String mKeySendPayNotify = "SendHabitClockPayInfoNeedNotify";


   public fun checkIChinesePermission(activity: Activity, powerEntity: PowerEntity?, next: NeedNext?) {
      Intrinsics.g(var1, "activity");
      var var9: LoginModel = UserUtil.a.a();
      if (var9 != null) {
         var var10: ArrayList = new ArrayList();
         if (var2 == null) {
            if (var9.getAccountDeadLines() != null) {
               var var11: java.util.List = var9.getAccountDeadLines();
               Intrinsics.f(var11, "loginModel.accountDeadLines");
               var10.addAll(var11);
            }
         } else if (var2.getAccountDeadLines() != null) {
            var var14: java.util.List = var2.getAccountDeadLines();
            Intrinsics.f(var14, "powerEntity.accountDeadLines");
            var10.addAll(var14);
         }

         var var4: Boolean;
         var var5: Boolean;
         var var7: Boolean;
         label52: {
            label51: {
               var var8: Boolean = var10.isEmpty();
               var4 = true;
               var5 = false;
               var7 = false;
               if (var8 xor true) {
                  for (AccountDeadLine var15 : var10) {
                     if (Intrinsics.b("2", var15.power)) {
                        var var13: Int = var15.remainingDays;
                        if (var15.remainingDays == null) {
                           var7 = false;
                           break label52;
                        }

                        Intrinsics.f(var15.remainingDays, "accountDeadLine.remainingDays");
                        if (var13.intValue() < 0) {
                           var7 = true;
                        }

                        var4 = true;
                        break label51;
                     }
                  }
               }

               var7 = false;
               var4 = false;
            }

            var5 = true;
         }

         if (var2 != null) {
            var9.setAccountDeadLines(var2.getAccountDeadLines());
         }

         if (var4) {
            if (!var5) {
               PayUtils.Companion.getInstance().expansionChinese(var1, var9);
            } else {
               PayUtils.Companion.getInstance().showPayDialog(var1, var9, new PayUtils.NeedNext(var7, var1, var3) {
                  final Activity $activity;
                  final boolean $finalCnHasExpire1;
                  final PayUtils.NeedNext $next;

                  {
                     this.$finalCnHasExpire1 = var1;
                     this.$activity = var2;
                     this.$next = var3;
                  }

                  @Override
                  public void pass() {
                     if (this.$finalCnHasExpire1) {
                        var var1: StringBuilder = new StringBuilder();
                        var1.append(ResourceUtils.getString(string.dialog_expiration_your));
                        var1.append(ResourceUtils.getString(string.maincomponent_help_read));
                        var1.append(ResourceUtils.getString(string.dialog_expiration_acc_2));
                        ToastUtils.show(this.$activity, var1.toString());
                     } else if (this.$next != null) {
                        this.$next.pass();
                     }
                  }
               }, java.lang.Boolean.FALSE);
            }
         } else if (var3 != null) {
            var3.pass();
         }
      }
   }

   public fun clickClockChinese(user: LoginModel?) {
      if (var1 != null) {
         var var8: FragmentActivity = Utils.getTopActivity();
         var var9: BooleanRef = new BooleanRef();
         var var10: java.util.List = var1.getAccountDeadLines();
         var var4: Boolean = false;
         var var7: Boolean = false;
         var var5: Boolean = true;
         var var3: Boolean = false;
         var var2: Boolean = true;
         if (var10 != null) {
            var10 = var1.getAccountDeadLines();
            Intrinsics.f(var10, "user.accountDeadLines");
            var3 = false;
            var2 = true;
            if (var10.isEmpty() xor true) {
               var var11: java.util.Iterator = var1.getAccountDeadLines().iterator();

               while (true) {
                  var3 = var4;
                  var2 = var5;
                  if (!var11.hasNext()) {
                     break;
                  }

                  var var14: AccountDeadLine = var11.next() as AccountDeadLine;
                  if (Intrinsics.b("2", var14.power)) {
                     var var15: Int = var14.remainingDays;
                     if (var14.remainingDays == null) {
                        var2 = false;
                     } else {
                        Intrinsics.f(var14.remainingDays, "accountDeadLine.remainingDays");
                        if (var15.intValue() < 0) {
                           var7 = true;
                        }

                        var9.element = var7;
                        var2 = true;
                     }

                     var3 = true;
                     break;
                  }
               }
            }
         }

         if (var3) {
            if (!var2) {
               var var12: PayUtils = PayUtils.Companion.getInstance();
               Intrinsics.f(var8, "activity");
               var12.expansionChinese(var8, var1);
            } else {
               var var16: PayUtils = PayUtils.Companion.getInstance();
               Intrinsics.f(var8, "activity");
               var16.showPayDialog(var8, var1, new PayUtils.NeedNext(var9, var8) {
                  final FragmentActivity $activity;
                  final BooleanRef $cnHasExpire;

                  {
                     this.$cnHasExpire = var1;
                     this.$activity = var2;
                  }

                  @Override
                  public void pass() {
                     if (this.$cnHasExpire.element) {
                        var var1: StringBuilder = new StringBuilder();
                        var1.append(ResourceUtils.getString(string.dialog_expiration_your));
                        var1.append(ResourceUtils.getString(string.maincomponent_help_read));
                        var1.append(ResourceUtils.getString(string.dialog_expiration_acc_2));
                        ToastUtils.show(this.$activity, var1.toString());
                     } else {
                        LDBus.INSTANCE.sendSpecial(ProductPowerCheck.Companion.getMKeyPayNotify(), "");
                     }
                  }
               }, java.lang.Boolean.FALSE);
            }
         } else {
            LDBus.INSTANCE.sendSpecial(mKeyPayNotify, "");
         }
      }
   }

   companion object Companion private constructor() {
      public final val mKeyPayNotify: String
      public final val mKeySendPayNotify: String

   }
}
