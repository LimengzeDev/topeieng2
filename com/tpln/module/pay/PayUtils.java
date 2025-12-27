package com.tpln.module.pay

import android.app.Activity
import android.text.TextUtils
import com.alibaba.android.arouter.launcher.ARouter
import com.readapp.basecommon.utils.MyUtils
import com.readapp.basecommonnet.common_response.LoginResponse
import com.readapp.bean.LoginModel
import com.readapp.bean.LoginModel.AccountDeadLine
import com.tope365.readapp.logincomponent.ui.view.PaymentOpenChineseDialog
import com.tope365.readapp.logincomponent.ui.view.PaymentV2Dialog
import com.tope365.readapp.logincomponent.ui.view.PrimarySchoolUpDialog
import com.tope365.readapp.logincomponent.ui.view.PaymentV2Dialog.onClickListener
import com.tope365.readapp.logincomponent.utils.UserUtil
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil.WebUrlEntity
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil.WebUrlEntity.WebUrlBean
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.ToastUtils
import com.tpln.module.login.LoginUtilsKt
import com.tpln.refactor.R.string
import com.tpln.view.widget.okgo.GsonUtil
import com.tpln.webview.builder.WebBuilder
import com.tpln.webview.builder.WebType
import java.util.HashMap
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics

class PayUtils {
   @JvmStatic
   public PayUtils.Companion Companion = new PayUtils.Companion(null);
   @JvmStatic
   public java.lang.String PRODUCT_CN = "read";
   @JvmStatic
   public java.lang.String PRODUCT_EN = "iEnglish";
   @JvmStatic
   private Lazy<PayUtils> instance$delegate = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, <unrepresentable>.INSTANCE);


   private fun checkNeedPay(loginModel: LoginModel): Boolean {
      var var4: Boolean = new UserUtil().f(var1);
      var var3: Boolean = false;
      var var2: Boolean = false;
      if (var4) {
         var2 = false;
         if (var1.getAccountDeadLines() != null) {
            if (var1.getAccountDeadLines().isEmpty()) {
               var2 = false;
            } else {
               var var5: java.util.Iterator = var1.getAccountDeadLines().iterator();

               while (true) {
                  var2 = var3;
                  if (!var5.hasNext()) {
                     break;
                  }

                  if ((var5.next() as AccountDeadLine).remainingDays != null) {
                     var2 = true;
                     break;
                  }
               }
            }
         }
      }

      return var2;
   }

   @JvmStatic
   fun `checkPayHistoryUrl$lambda-1`(var0: PayUtils, var1: java.lang.String, var2: WebUrlEntity) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var2, "da");
      if (var2.data != null && var2.data.renewRecordH5Url != null && !TextUtils.isEmpty(var2.data.renewRecordH5Url.url)) {
         var var6: java.lang.String = var2.data.renewRecordH5Url.url;
         Intrinsics.f(var2.data.renewRecordH5Url.url, "da.data.renewRecordH5Url.url");
         var0.gotoOpenPayH5(var6, var1);
         return;
      } else {
         var1 = ResourceUtils.getString(string.data_error_call_customer_service);
         var var4: java.lang.String = var1;
         if (var1 == null) {
            var4 = "";
         }

         UIExtsKt.globalToast$default(var4, 0, 2, null);
      }
   }

   @JvmStatic
   fun `checkPayUrl$lambda-0`(var0: PayUtils, var1: java.lang.String, var2: WebUrlEntity) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$defProduct");
      Intrinsics.g(var2, "da");
      if (var2.data != null && var2.data.renewFormH5Url != null && !TextUtils.isEmpty(var2.data.renewFormH5Url.url)) {
         var var6: java.lang.String = var2.data.renewFormH5Url.url;
         Intrinsics.f(var2.data.renewFormH5Url.url, "da.data.renewFormH5Url.url");
         var0.gotoOpenPayH5(var6, var1);
         return;
      } else {
         var1 = ResourceUtils.getString(string.data_error_call_customer_service);
         var var4: java.lang.String = var1;
         if (var1 == null) {
            var4 = "";
         }

         UIExtsKt.globalToast$default(var4, 0, 2, null);
      }
   }

   private fun gotoOpenPayH5(payUrl: String, defProduct: String?) {
      var var3: java.lang.String = var2;
      if (var2 == null) {
         var3 = "iEnglish";
      }

      var var5: HashMap = new HashMap();
      var5.put("businessType", "pad");
      var5.put("product", var3);
      var3 = MyUtils.getPadTypeForH5();
      Intrinsics.f(var3, "getPadTypeForH5()");
      var5.put("deviceType", var3);
      var5.put("token", TPSKV.INSTANCE.getToken());
      var var4: WebBuilder = new WebBuilder(var1);
      var4.gson = GsonUtil.GsonString(var5);
      var4.hideSystemUI = false;
      var4.cache = false;
      var4.fileCache = false;
      var4.webNetCache = false;
      var4.webType = WebType.PAYMENT_WEB;
      var4.titleBar = true;
      var4.screenOrientation = 0;
      var4.keepScreenOn = true;
      var4.mediaPlaybackRequiresUserGesture = false;
      ARouter.getInstance().build("/web/portrait").withSerializable("webSettingKey", var4.build()).navigation();
   }

   @JvmStatic
   fun `jumpToPayPage$lambda-2`(var0: Function1, var1: WebUrlEntity) {
      Intrinsics.g(var0, "$jump");
      var var2: WebUrlBean;
      if (var1 != null) {
         var2 = var1.data;
      } else {
         var2 = null;
      }

      if (var2 != null && var1.data.rechargeFormH5Url != null && !TextUtils.isEmpty(var1.data.rechargeFormH5Url.url)) {
         var var7: HashMap = new HashMap();
         var7.put("businessType", "pad");
         var7.put("token", TPSKV.INSTANCE.getToken());
         var var3: java.lang.String = MyUtils.getPadTypeForH5();
         Intrinsics.f(var3, "getPadTypeForH5()");
         var7.put("deviceType", var3);
         var var5: WebBuilder = new WebBuilder(var1.data.rechargeFormH5Url.url);
         var5.gson = GsonUtil.GsonString(var7);
         var5.hideSystemUI = false;
         var5.cache = false;
         var5.fileCache = false;
         var5.webNetCache = false;
         var5.webType = WebType.PAYMENT_WEB;
         var5.titleBar = true;
         var5.screenOrientation = 0;
         var5.keepScreenOn = true;
         var5.mediaPlaybackRequiresUserGesture = false;
         ARouter.getInstance().build("/web/portrait").withSerializable("webSettingKey", var5.build()).navigation();
         var0.invoke(1);
         return;
      } else {
         var0.invoke(-1);
         var var4: java.lang.String = ResourceUtils.getString(string.data_error_call_customer_service);
         Intrinsics.d(var4);
         UIExtsKt.globalToast$default(var4, 0, 2, null);
      }
   }

   private fun showRenewDialog(activity: Activity, loginModel: LoginModel?, next: com.tpln.module.pay.PayUtils.NeedNext?, isLogin: Boolean?) {
      if (var2 != null && this.checkNeedPay(var2)) {
         var var5: PaymentV2Dialog = new PaymentV2Dialog();
         LoginUtilsKt.setStudySection(var2);
         var5.b(var1, var2.getAccountDeadLines(), var4);
         var5.j(new onClickListener(var2, var3, var1) {
            final Activity $activity;
            final LoginModel $loginModel;
            final PayUtils.NeedNext $next;

            public void onNoSign() {
            }

            public void pass() {
            }

            public void pay() {
            }
         });
         var5.k();
      } else {
         if (var3 != null) {
            var3.pass();
         }
      }
   }

   public fun checkPayHistoryUrl(activity: Activity, defProduct: String?) {
      Intrinsics.g(var1, "activity");
      WebUrlConfigUtil.b(var1.getApplication(), new a(this, var2));
   }

   public fun checkPayInfo(activity: Activity, loginResponse: LoginResponse?, isLogin: Boolean, next: com.tpln.module.pay.PayUtils.NeedNext?) {
      Intrinsics.g(var1, "activity");
      var var6: LoginModel;
      if (var2 != null) {
         var6 = var2.getData();
      } else {
         var6 = null;
      }

      var var5: Boolean;
      if (var2 != null && var2.code == 2027) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         new PrimarySchoolUpDialog(var1, java.lang.Boolean.FALSE, new Function0<Unit>(var4) {
            final PayUtils.NeedNext $next;

            public final void invoke() {
            }
         }).show();
      } else if (var6 != null && this.checkNeedPay(var6)) {
         if (var6.getIsPadPay() != 0 || var6.getSendPaymentId() == null) {
            this.showPayDialog(var1, var6, var4, var3);
         } else if (TPSKVExtKt.isChinaFrow(TPSKV.INSTANCE)) {
            LoginUtilsKt.openLoginPath(false);
         } else {
            this.showRenewDialog(var1, var6, var4, var3);
         }
      } else {
         if (var4 != null) {
            var4.pass();
         }
      }
   }

   public fun checkPayUrl(activity: Activity, defProduct: String) {
      Intrinsics.g(var1, "activity");
      Intrinsics.g(var2, "defProduct");
      var var3: LoginModel = UserUtil.a.a();
      if (var3 != null && !TextUtils.isEmpty(var3.getRenewFormH5Url())) {
         var var4: java.lang.String = var3.getRenewFormH5Url();
         Intrinsics.f(var4, "user.renewFormH5Url");
         this.gotoOpenPayH5(var4, var2);
      } else {
         WebUrlConfigUtil.b(var1.getApplication(), new b(this, var2));
      }
   }

   public fun expansionChinese(activity: Activity, loginModel: LoginModel?) {
      Intrinsics.g(var1, "activity");
      if (!new UserUtil().f(var2)) {
         ToastUtils.show(var1, ResourceUtils.getString(string.Login_chinese_expired));
      } else {
         var var3: PaymentOpenChineseDialog = new PaymentOpenChineseDialog();
         var3.b(var1);
         var3.f(new com.tope365.readapp.logincomponent.ui.view.PaymentOpenChineseDialog.onClickListener(this, var1) {
            final Activity $activity;
            final PayUtils this$0;

            public void pass() {
            }

            public void pay() {
            }
         });
         var3.g();
      }
   }

   public fun jumpToPayPage(jump: (Int) -> Unit) {
      Intrinsics.g(var1, "jump");
      WebUrlConfigUtil.b(AppManagerKt.getApplication(), new c(var1));
   }

   public fun showPayDialog(activity: Activity, loginModel: LoginModel?, next: com.tpln.module.pay.PayUtils.NeedNext?, isLogin: Boolean?) {
      Intrinsics.g(var1, "activity");
      if (var2 != null && this.checkNeedPay(var2)) {
         var var5: Int = var2.getAccountDeadLines().size();
         var var6: java.lang.String = "iEnglish";
         if (var5 <= 1 && (var2.getAccountDeadLines().isEmpty() || Intrinsics.b((var2.getAccountDeadLines().get(0) as AccountDeadLine).power, "2"))) {
            var6 = "read";
         }

         var var7: PaymentV2Dialog = new PaymentV2Dialog();
         LoginUtilsKt.setStudySection(var2);
         var7.b(var1, var2.getAccountDeadLines(), var4);
         var7.j(new onClickListener(var2, var3, this, var1, var6) {
            final Activity $activity;
            final java.lang.String $derProduct;
            final LoginModel $loginModel;
            final PayUtils.NeedNext $next;
            final PayUtils this$0;

            public void onNoSign() {
            }

            public void pass() {
            }

            public void pay() {
            }
         });
         var7.k();
      } else {
         if (var3 != null) {
            var3.pass();
         }
      }
   }

   companion object Companion private constructor() {
      public const val PRODUCT_CN: String
      public const val PRODUCT_EN: String
      public final val instance: PayUtils
         public final get() {
            return PayUtils.access$getInstance$delegate$cp().getValue() as PayUtils;
         }


   }

   interface NeedNext {
      public abstract fun pass() {
      }
   }
}
