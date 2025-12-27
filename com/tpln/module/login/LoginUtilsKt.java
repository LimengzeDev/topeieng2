package com.tpln.module.login

import android.app.Activity
import android.app.Application
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Process
import android.text.TextUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentActivity
import com.alibaba.android.arouter.launcher.ARouter
import com.readapp.basecommon.AppConstant
import com.readapp.basecommon.GlobalStaticVariables
import com.readapp.basecommon.commonutils.AppUtils
import com.readapp.basecommon.commonutils.CommonUtils
import com.readapp.basecommon.commonutils.NoFastClickUtils
import com.readapp.basecommon.commonutils.TimeUtil
import com.readapp.basecommon.commonutils.Utils
import com.readapp.basecommon.commonutils.File.BaseFileUtils
import com.readapp.basecommon.commonutils.codec.MD5Utils
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener
import com.readapp.basecommon.commonutils.image.ImageLoaderUtil
import com.readapp.basecommon.commonutils.router.ARouterUtils
import com.readapp.basecommon.database.RealmUtil
import com.readapp.basecommonnet.interfaces.OnServerResponseListener
import com.readapp.basecommonnet.retrofit.BaseModel
import com.readapp.bean.AgreementInfoList
import com.readapp.bean.LoginModel
import com.readapp.bean.LoginSeaSwitchModel
import com.readapp.bean.LoginModel.ProductPowerVOSBean
import com.tencent.bugly.crashreport.CrashReport
import com.tope365.readapp.componentservice.login.LoginService
import com.tope365.readapp.componentservice.login.bean.NoSaveUserModel.NoSaveUserModelChild
import com.tope365.readapp.componentservice.security.SecurityLoginPwdProvider
import com.tope365.readapp.logincomponent.contactUtil.ContactService
import com.tope365.readapp.logincomponent.listener.UpdateResourceZipListener
import com.tope365.readapp.logincomponent.model.bean.ResourceZipEntity
import com.tope365.readapp.logincomponent.model.bean.StuInfoUpdate
import com.tope365.readapp.logincomponent.ui.activity.SubLoginActivity
import com.tope365.readapp.logincomponent.utils.FunctionsExtKt
import com.tope365.readapp.logincomponent.utils.http.InfoSetRequest
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.router.provider.HabitClockProvider
import com.tpln.core.storage.SPType
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.FileUtilKt
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.MdmUtils
import com.tpln.core.utils.PadType
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.ThreadManager
import com.tpln.core.utils.MdmUtils.Companion
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.crossprocess.ClockProvider
import com.tpln.habitclock.util.ExtsKt
import com.tpln.module.exts.TpskvSpExtKt
import com.tpln.module.home.HomeRequestUtilsKt
import com.tpln.module.language.AppLanguageUtilsKt
import com.tpln.module.start.utils.DeskTopUtil
import com.tpln.module.start.utils.TplnShareCompatKt
import com.tpln.module.start.welcome.StartUpBaseViewModel
import com.tpln.netty.TpNetty
import com.tpln.refactor.R.anim
import com.tpln.refactor.R.string
import com.tpln.view.dialog.BaseLoadingDialog
import java.io.File
import java.util.ArrayList
import java.util.Locale
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

public final var isUpdateResource: Boolean
   internal set
private final var loadingDialog: BaseLoadingDialog?

@JvmSynthetic
fun a(var0: LoginModel) {
   setDataToTCL$lambda-20(var0);
}

@JvmSynthetic
fun `access$getLoadingDialog$p`(): BaseLoadingDialog {
   return loadingDialog;
}

@JvmSynthetic
fun `access$setLoadingDialog$p`(var0: BaseLoadingDialog) {
   loadingDialog = var0;
}

private fun actionsSign(loginBean: LoginModel?): AgreementInfoList? {
   if (var0 != null) {
      var var1: java.util.List = var0.getAgreementInfoList();
      if (var1 != null) {
         for (AgreementInfoList var3 : var1) {
            if (Intrinsics.b(var3.getTenantId(), "1")) {
               var var4: java.lang.String = java.lang.String.valueOf(var3.getProductPower());
               var var2: TPSKV = TPSKV.INSTANCE;
               if (Intrinsics.b(var4, TPSKV.INSTANCE.getProductType())) {
                  TPSKVExtKt.setUserProtocol(var2, var3.getAgreementUrl());
                  return var3;
               }
            }
         }
      }
   }

   var var5: java.lang.String;
   if (var0 != null) {
      var5 = var0.getCompanyProtocol();
   } else {
      var5 = null;
   }

   TPSKVExtKt.setUserProtocol(TPSKV.INSTANCE, var5);
   return null;
}

@JvmSynthetic
fun b(var0: Activity, var1: LoginModel) {
   skipLoginForSelf$lambda-2$lambda-1(var0, var1);
}

private fun canUseApp(): Boolean {
   var var1: TPSKV = TPSKV.INSTANCE;
   var var2: LoginModel = TPSKVExtKt.getUserInfo(TPSKV.INSTANCE);
   var var0: Boolean = true;
   if (var2 == null
      || var2.getIsPadPay() == 0
      || var2.getIsLogined() == 0
      || Intrinsics.b("0", var2.getRealGradeId())
      || TPSKVExtKt.isChinaFrow(var1) && var2.getIsChooseBasic() == 1
      || !Intrinsics.b("0", var2.getRealGradeId()) && var2.getProvinceId() == 0
      || var2.getIsChild() >= 0) {
      var0 = false;
   }

   return var0;
}

public fun checkNeedSign(sign: AgreementInfoList?, loginModel: LoginModel?): Boolean {
   var var2: Boolean;
   if (var0 != null && !var0.isSign()) {
      var2 = true;
   } else {
      var2 = false;
   }

   var var3: Boolean = true;
   if (!var2) {
      if (var1 != null && var1.getIsLogined() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var3 = true;
      } else {
         var3 = false;
      }
   }

   return var3;
}

private fun clearProductTypeInfo() {
   var var0: TPS = TPS.INSTANCE;
   TPS.INSTANCE.remove("product_type");
   var0.remove("PRODUCT_POWER_ICON");
   var0.remove("PRODUCT_POWER_NAME");
}

public fun exitApplication() {
   RealmUtil.getInstance().closeRealm();
   ImageLoaderUtil.getInstance().clearMemoryCache(AppManagerKt.getApplication());
   TPSKVExtKt.clearAllShare(TPSKV.INSTANCE);
   Utils.clearActivities(true);
   Process.killProcess(Process.myPid());
   System.exit(0);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

public fun exitWithTips(message: String?) {
   if (var0 != null) {
      UIExtsKt.globalToast$default(var0, 0, 2, null);
   }

   var var1: LoginService = ARouter.getInstance().build("/loginservice/login").navigation() as LoginService;
   if (var1 != null) {
      var1.loginOut();
   }
}

@JvmSynthetic
fun `exitWithTips$default`(var0: java.lang.String, var1: Int, var2: Any) {
   if ((var1 and 1) != 0) {
      var0 = null;
   }

   exitWithTips(var0);
}

public fun TPSKV.getUpdateStatus(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get(SPType.SP_TYPE_DEVICE, "updateStatus", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

private fun goToMainActivity(activity: Activity) {
   ARouterUtils.toActivity(var0, "/maincomponent/main");
}

public fun handleBlacklistFunction(data: List<LoginSeaSwitchModel>?) {
   InternationalConfig.removeStatus();
   updateFunctionData(var0);
}

public fun initShareAppInfo(activity: Activity) {
   Intrinsics.g(var0, "activity");
   var var2: java.lang.String = TplnShareCompatKt.getShareToken();
   var var1: Unit = null;
   if (var2 != null) {
      var var3: TPSKV = TPSKV.INSTANCE;
      TPSKV.INSTANCE.setToken(var2);
      DeskTopUtil.INSTANCE.initSelectVersionType();
      TPSKVExtKt.setIsChinafrow(var3, TplnShareCompatKt.jumpFromChinese());
      new StartUpBaseViewModel(null, 1, null).getUserInfo(TpskvSpExtKt.getSelectVersionType(var3), new Function1<LoginModel, Unit>(var0) {
         final Activity $activity;

         {
            super(1);
            this.$activity = var1;
         }

         public final void invoke(@Nullable LoginModel var1) {
            if (var1 != null) {
               var var2: Activity = this.$activity;
               var var3: TPSKV = TPSKV.INSTANCE;
               TPSKV.INSTANCE.setStudentId(var1.getStudentId());
               var3.setStudentType(java.lang.String.valueOf(var1.getStudentType()));
               LoginUtilsKt.otherUserLogin(var2, var1);
            } else {
               var var4: Activity = this.$activity;
               TPSKVExtKt.setIsChinafrow(TPSKV.INSTANCE, false);
               LoginUtilsKt.toLogin();
               var4.finish();
            }
         }
      });
      var1 = Unit.a;
   }

   if (var1 == null) {
      TPSKVExtKt.setIsChinafrow(TPSKV.INSTANCE, false);
      toLogin();
      var0.finish();
   }
}

public fun isExpiredSchoolUser(loginModel: LoginModel?): Boolean {
   var var1: Boolean = false;
   if (var0 != null) {
      if (!TextUtils.isEmpty(var0.getInvalidTime())) {
         if (var0.getIsSendPayment() != 0) {
            return false;
         }

         if (var0.getCurrentTime() <= TimeUtil.dateToStamp(var0.getInvalidTime())) {
            return false;
         }
      }

      var1 = true;
   }

   return var1;
}

public fun TPSKV.isNeedLogin(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var1: Boolean;
   if (!TextUtils.isEmpty(var0.getToken()) && getUpdateStatus(var0)) {
      var1 = false;
   } else {
      var1 = true;
   }

   return var1;
}

public fun logOut() {
   (ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider).isLogin(false);
   TpNetty.INSTANCE.logOut();
   var var1: TPSKV = TPSKV.INSTANCE;
   TPSKV.INSTANCE.setAvLowDialogStatus(0);
   var var0: StringBuilder = new StringBuilder();
   var0.append("checkOtherPlaceLogin");
   var0.append(var1.getStudentId());
   var1.setLastDayTime(var0.toString(), "");

   try {
      RealmUtil.getInstance().closeRealm();
      ImageLoaderUtil.getInstance().clearMemoryCache(AppManagerKt.getApplication());
   } catch (Exception var2) {
      L.el("logout", "logout() -> RealmUtil.getInstance().closeRealm()");
   }

   if (!AppManagerKt.isSupportDeskTop()) {
      TPSKVExtKt.clearAllShare(TPSKV.INSTANCE);
      openLoginPath$default(false, 1, null);
      Utils.clearActivities(false);
   } else {
      DeskTopUtil.INSTANCE.toLauncherOnDesktop();
      Utils.clearActivities(true);
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }
}

public fun markSigned(loginModel: LoginModel?) {
   if (var0 != null) {
      var0.setIsLogined(1);
      var var1: java.util.List = var0.getAgreementInfoList();
      if (var1 != null) {
         Intrinsics.f(var1, "list");

         for (AgreementInfoList var3 : var1) {
            if (Intrinsics.b(var3.getTenantId(), "1") && Intrinsics.b(java.lang.String.valueOf(var3.getProductPower()), TPSKV.INSTANCE.getProductType())) {
               var3.setSign(true);
            }
         }
      }

      var0.setAgreementInfoList(var1);
      DeskTopUtil.INSTANCE.updateLoginData(var0);
   }
}

public fun navigateToMainOrClockGuide(activity: Activity) {
   Intrinsics.g(var0, "activity");
   if (AppManagerKt.isInternationChannel()) {
      goToMainActivity(var0);
   } else {
      var var1: HabitClockProvider = ARouter.getInstance().navigation(HabitClockProvider.class) as HabitClockProvider;
      if (var1 == null || !var1.checkShow() || !ExtsKt.getShowHabitGuide(TPSKV.INSTANCE)) {
         goToMainActivity(var0);
      } else if (var0 is AppCompatActivity) {
         var1.showGuide(var0 as AppCompatActivity);
      } else {
         goToMainActivity(var0);
      }

      var0.finish();
   }
}

public fun openIRaise(): Boolean {
   var var0: Boolean = false;

   try {
      if (NoFastClickUtils.isFastClick()) {
         return var0;
      }
   } catch (Exception var4) {
      return false;
   }

   var0 = false;

   try {
      if (!AppInstallUtilsKt.isInstallApkByName("com.tp.scoreraising", AppManagerKt.getApplication())) {
         return var0;
      } else {
         AppUtils.openAppByPackageName("com.tp.scoreraising");
         return true;
      }
   } catch (Exception var3) {
      return false;
   }
}

public fun openLoginPath(isFromOtherApp: Boolean) {
   var var2: Application = AppManagerKt.getApplication();
   if (var2 != null) {
      var var1: Intent = new Intent(var2, SubLoginActivity::class.java);
      if (var0) {
         var1.putExtra("WelCome", "WelCome");
      }

      var1.addFlags(335544320);
      var2.startActivity(var1);
   }
}

@JvmSynthetic
fun `openLoginPath$default`(var0: Boolean, var1: Int, var2: Any) {
   if ((var1 and 1) != 0) {
      var0 = false;
   }

   openLoginPath(var0);
}

public fun otherUserLogin(activity: Activity, loginModel: LoginModel?) {
   Intrinsics.g(var0, "activity");
   if (AppManagerKt.isSupportDeskTop()) {
      var var3: Companion = MdmUtils.Companion;
      MdmUtils.Companion.getINSTANCE().setHomeEnable();
      var3.getINSTANCE().setHomeLauncher("com.tpln.clauncher", ResourceUtils.getString(string.package_name_desktop_client_path));
   }

   var var7: Unit;
   if (var1 != null) {
      var var8: HabitClockProvider = ARouter.getInstance().navigation(HabitClockProvider.class) as HabitClockProvider;
      var8.setHwChannel(CommonUtils.isHwChannel());
      var var2: Boolean;
      if (var1.getStudentType() == 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      var8.setSchool(var2);
      if (!TextUtils.isEmpty(var1.getUserChoiceLanguage())) {
         TPSKV.INSTANCE.setUserChoiceLanguage(var1.getUserChoiceLanguage());
      }

      var var6: TPSKV = TPSKV.INSTANCE;
      TPSKV.INSTANCE.setRegisterSource(var1.getRegisterSource());
      if (!TextUtils.isEmpty(var1.getCountryCode())) {
         var var9: java.lang.String = var1.getCountryCode();
         Intrinsics.f(var9, "countryCode");
         var6.setCountryCode(var9);
         AppLanguageUtilsKt.setDefaultLanguage(var1);
      }

      if (!TextUtils.isEmpty(var1.isTimeZoneId())) {
         var var10: java.lang.String = var1.isTimeZoneId();
         Intrinsics.f(var10, "isTimeZoneId");
         var6.setTimeZone(var10);
         MdmUtils.Companion.getINSTANCE().setDeviceTimezone(var1.isTimeZoneId());
      }

      CrashReport.setUserId(AppManagerKt.getApplication(), var1.getStudentId());
      handleBlacklistFunction(var1.getBlackFunctionSwitchStatus());
      var var4: java.lang.String = TplnShareCompatKt.getShareLoginName();
      var var5: java.lang.String = TplnShareCompatKt.getSharePwd();
      var var11: java.lang.String = var4;
      if (var4 == null) {
         var11 = "";
      }

      var4 = var5;
      if (var5 == null) {
         var4 = "";
      }

      saveSuccessUserInfo(var1, var11, var4);
      GlobalStaticVariables.INSTANCE.setTeachTaskId(0);
      setDataToTCL(var1);
      if (AppManagerKt.isInternationChannel()) {
         if (Intrinsics.b("tclseaqa", AppManagerKt.getMetaDataByString("DADA_ENVIRONMENT"))) {
            var6.setGateWay("qa-gateway.engkk.com");
         } else {
            var6.setGateWay("gateway.engkk.com");
         }
      }

      skipLoginForSelf(var0, var1);
      var7 = Unit.a;
   } else {
      var7 = null;
   }

   if (var7 == null) {
      logOut();
   }
}

public fun postSkipEvaluationToRegister(activity: Activity, loginModel: LoginModel, callBack: () -> Unit) {
   Intrinsics.g(var0, "activity");
   Intrinsics.g(var1, "loginModel");
   Intrinsics.g(var2, "callBack");
   var var6: InfoSetRequest = InfoSetRequest.b();
   var var4: Int = TPSKV.INSTANCE.getIsBasic();
   var var5: java.lang.String = var1.getBirthday();
   var var7: java.lang.String = var1.getGender();
   Intrinsics.f(var7, "gender");
   var var8: Int = StringsKt.k(var7);
   var var3: Int;
   if (var8 != null) {
      var3 = var8;
   } else {
      var3 = 0;
   }

   var6.f(
      var0,
      var4,
      var5,
      var3,
      var1.getRealGradeId(),
      var1.getProvinceId(),
      var1.getCityId(),
      var1.getCountyId(),
      "",
      "",
      "",
      null,
      new OnServerResponseListener<StuInfoUpdate>(var1, var2) {
         final Function0<Unit> $callBack;
         final LoginModel $loginModel;

         {
            this.$loginModel = var1;
            this.$callBack = var2;
         }

         public void error(int var1, @Nullable java.lang.Throwable var2) {
            var var3: java.lang.String = ResourceUtils.getString(string.submit_failed);
            if (var3 != null) {
               UIExtsKt.globalToast$default(var3, 0, 2, null);
            }
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, @Nullable BaseModel<StuInfoUpdate> var3) {
            var var4: StuInfoUpdate;
            if (var3 != null) {
               var4 = var3.getData() as StuInfoUpdate;
            } else {
               var4 = null;
            }

            var1 = 0;
            if (var4 != null) {
               var var6: TPSKV = TPSKV.INSTANCE;
               var var7: StuInfoUpdate = var3.getData() as StuInfoUpdate;
               var var11: Int = null;
               if (var7 != null) {
                  var11 = var7.getIsChild();
               }

               var6.setIsChild(var11);
               var var12: LoginModel = this.$loginModel;
               var var9: StuInfoUpdate = var3.getData() as StuInfoUpdate;
               if (var9 != null) {
                  var1 = var9.getIsChild();
               }

               var12.setIsChild(var1);
               this.$callBack.invoke();
            } else {
               var var10: java.lang.String = ResourceUtils.getString(string.submit_failed);
               if (var10 != null) {
                  UIExtsKt.globalToast$default(var10, 0, 2, null);
               }
            }
         }
      }
   );
}

@JvmSynthetic
fun `postSkipEvaluationToRegister$default`(var0: Activity, var1: LoginModel, var2: Function0, var3: Int, var4: Any) {
   if ((var3 and 4) != 0) {
      var2 = <unrepresentable>.INSTANCE;
   }

   postSkipEvaluationToRegister(var0, var1, (Function0<Unit>)var2);
}

public fun saveSuccessUserInfo(loginModel: LoginModel, username: String, pwd: String) {
   Intrinsics.g(var0, "loginModel");
   Intrinsics.g(var1, "username");
   Intrinsics.g(var2, "pwd");
   var var5: TPSKV = TPSKV.INSTANCE;
   var var4: java.lang.String = var0.getInvalidTime();
   var var3: java.lang.String = var4;
   if (var4 == null) {
      var3 = "";
   }

   TpskvSpExtKt.setAccountInvalidTime(var5, var3);
   if (!Intrinsics.b(TPSKVExtKt.getEnLoginName(var5), var1)) {
      TPSKVExtKt.delReadPass(var5);
      TPSKVExtKt.clearCheckWord(var5);
   }

   TPSKVExtKt.saveUserLoginCollection(var5, var0);
   var var8: Locale = Locale.getDefault();
   Intrinsics.f(var8, "getDefault()");
   var3 = var2.toLowerCase(var8);
   Intrinsics.f(var3, "this as java.lang.String).toLowerCase(locale)");
   TPSKVExtKt.saveNamePwd(var5, var1, MD5Utils.MD5(var3));
   var5.setLoginName(var1);
   var var6: Locale = Locale.getDefault();
   Intrinsics.f(var6, "getDefault()");
   var1 = var2.toLowerCase(var6);
   Intrinsics.f(var1, "this as java.lang.String).toLowerCase(locale)");
   var5.setPassword(var1);
   TPSKVExtKt.setEnStudentName(var5, var0.getStudentName());
   TPSKVExtKt.setStudentAvatar(var5, var0.getPortraitUrl());
   TPSKVExtKt.setKnowledgeReleaseChannel(var5, var0.getReleaseChannel());
   TPSKVExtKt.setQuestionId(var5, var0.getQuestionId());
   TPSKVExtKt.setEnStudentType(var5, var0.getStudentType());
   if (TextUtils.isEmpty(var0.getMobile())) {
      var5.setMobile("");
   } else {
      var5.setMobile(var0.getMobile());
   }

   TPSKVExtKt.setRegion(var5, var0.getRegion());
   if (!TextUtils.isEmpty(var0.getRegion())) {
      var5.setArea(var0.getRegion());
   }

   var5.setGender(var0.getGender());
   if (!TextUtils.isEmpty(var0.getGender())) {
      var5.setGender(var0.getGender());
   }

   if (!TextUtils.isEmpty(var0.getEclassId())) {
      var5.setClassId(var0.getEclassId());
   }

   if (!TextUtils.isEmpty(var0.getAudioVisualVersion())) {
      var5.setAudioVisualVersion(var0.getAudioVisualVersion());
   } else {
      var5.setAudioVisualVersion("");
   }

   TPSKVExtKt.setUserPower(var5, var0.getPower());
   TPSKVExtKt.setUserPrimary(var5, var0.getPrimary());
   TPSKVExtKt.setUserNewChineseStudentId(var5, var0.getNewChineseStudentId());
   saveTPSKV(var0);
   updateAdditionalInfoList(var0.getStudentInformationValidListVOList());
}

private fun saveTPSKV(loginModel: LoginModel) {
   var var2: TPSKV = TPSKV.INSTANCE;
   TPSKV.INSTANCE.setPortraitUrl(var0.getPortraitUrl());
   var2.setStudentName(var0.getStudentName());
   var var1: java.lang.String = var0.getPower();
   Intrinsics.f(var1, "loginModel.power");
   var2.setPowerApp(var1);
   var2.setIsChild(var0.getIsChild());
   var2.setStudentType(java.lang.String.valueOf(var0.getStudentType()));
   var2.setSystemLoginName(var0.getSystemLoginName().toString());
   var2.setStudySection(var0.getStudySection());
   if (var0.getIs4G() == 0) {
      var2.set4GState("0");
   } else {
      var2.set4GState("1");
   }

   clearProductTypeInfo();
   HomeRequestUtilsKt.clearSameDayRequest();
   setStudySection(var0);
   if (var0.getStudentType() == 2) {
      TPS.INSTANCE.set("englishFlashCard", 0);
   }

   if (PadType.I4 != AppManagerKt.getDeviceType()
      && AppManagerKt.getDeviceType() != PadType.I5
      && AppManagerKt.getDeviceType() != PadType.I3
      && AppManagerKt.getDeviceType() != PadType.I5KUBI
      && AppManagerKt.getDeviceType() != PadType.I5NORMAL
      && !Intrinsics.b(Build.BRAND, "HUAWEI")) {
      TPS.INSTANCE.set("iEnSprint", 0);
   }

   if (TextUtils.equals(var0.getStudentName(), "zbhh0114")) {
      TPS.INSTANCE.set("iEnSprint", 1);
   }

   TPSKVExtKt.setIsAllowSecurityQuestionLogin(var2, var0.getIsAllowSecurityQuestionLogin());
   var1 = var0.getRealGradeId();
   Intrinsics.f(var1, "loginModel.realGradeId");
   var2.setRealGradeId(var2, var1);
   TPS.INSTANCE.set("ETI", java.lang.Boolean.FALSE);
   TPSKVExtKt.setIsShowGuideItem(var2, 0);
   TPSKVExtKt.setIsShowExitGuideItem(var2, 0);
   var2.setIsMatchJumpDub(false);
   var2.setIsMatchJumpDub(false);
   var1 = var0.getUserRole();
   var var3: java.lang.String = var1;
   if (var1 == null) {
      var3 = "";
   }

   var2.setUserRole(var3);
}

public fun setDataToTCL(loginModel: LoginModel) {
   Intrinsics.g(var0, "loginModel");
   if (InternationalConfig.getStatus("call")) {
      if (!MdmUtils.Companion.isTCLOpenSilentAndPhone()) {
         L.el("setDataToTCL", "TCL数据  通话功能不可用");
      } else {
         if (ContactService.b != null) {
            ContactService.b.clear();
         }

         ThreadManager.Companion.getINSTANCE().setExecutors(new a(var0));
      }
   }
}

fun `setDataToTCL$lambda-20`(param0: LoginModel) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: aload 0
   // 001: ldc_w "$loginModel"
   // 004: invokestatic kotlin/jvm/internal/Intrinsics.g (Ljava/lang/Object;Ljava/lang/String;)V
   // 007: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
   // 00a: astore 2
   // 00b: aload 2
   // 00c: ifnull 021
   // 00f: aload 2
   // 010: new android/content/Intent
   // 013: dup
   // 014: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
   // 017: ldc_w com/tope365/readapp/logincomponent/contactUtil/ContactService
   // 01a: invokespecial android/content/Intent.<init> (Landroid/content/Context;Ljava/lang/Class;)V
   // 01d: invokevirtual android/app/Application.stopService (Landroid/content/Intent;)Z
   // 020: pop
   // 021: ldc_w "setDataToTCL"
   // 024: ldc_w "TCL数据 停止service"
   // 027: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 02a: aconst_null
   // 02b: astore 4
   // 02d: invokestatic com/tope365/readapp/logincomponent/contactUtil/PhoneHelper.j ()Lcom/tope365/readapp/logincomponent/contactUtil/PhoneHelper;
   // 030: astore 3
   // 031: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
   // 034: astore 2
   // 035: aload 2
   // 036: ifnull 041
   // 039: aload 2
   // 03a: invokevirtual android/app/Application.getApplicationContext ()Landroid/content/Context;
   // 03d: astore 2
   // 03e: goto 043
   // 041: aconst_null
   // 042: astore 2
   // 043: aload 3
   // 044: aload 2
   // 045: invokevirtual com/tope365/readapp/logincomponent/contactUtil/PhoneHelper.e (Landroid/content/Context;)V
   // 048: getstatic android/os/Build$VERSION.SDK_INT I
   // 04b: bipush 24
   // 04d: if_icmplt 06b
   // 050: invokestatic com/tope365/readapp/logincomponent/contactUtil/PhoneHelper.j ()Lcom/tope365/readapp/logincomponent/contactUtil/PhoneHelper;
   // 053: astore 3
   // 054: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
   // 057: astore 2
   // 058: aload 2
   // 059: ifnull 064
   // 05c: aload 2
   // 05d: invokevirtual android/app/Application.getApplicationContext ()Landroid/content/Context;
   // 060: astore 2
   // 061: goto 066
   // 064: aconst_null
   // 065: astore 2
   // 066: aload 3
   // 067: aload 2
   // 068: invokevirtual com/tope365/readapp/logincomponent/contactUtil/PhoneHelper.c (Landroid/content/Context;)V
   // 06b: ldc_w "setDataToTCL"
   // 06e: ldc_w "TCL数据 TCL数删除黑名单和联系人"
   // 071: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 074: goto 098
   // 077: astore 3
   // 078: new java/lang/StringBuilder
   // 07b: dup
   // 07c: invokespecial java/lang/StringBuilder.<init> ()V
   // 07f: astore 2
   // 080: aload 2
   // 081: ldc_w "TCL数据 TCL数据删除黑名单和联系人失败"
   // 084: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 087: pop
   // 088: aload 2
   // 089: aload 3
   // 08a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
   // 08d: pop
   // 08e: ldc_w "setDataToTCL"
   // 091: aload 2
   // 092: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 095: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 098: getstatic com/tpln/core/storage/TPSKV.INSTANCE Lcom/tpln/core/storage/TPSKV;
   // 09b: astore 2
   // 09c: aload 2
   // 09d: aload 0
   // 09e: invokevirtual com/readapp/bean/LoginModel.getStudentId ()Ljava/lang/String;
   // 0a1: invokestatic com/tope365/readapp/maincomponent/ext/TPSKVExtKt.setUserId (Lcom/tpln/core/storage/TPSKV;Ljava/lang/String;)V
   // 0a4: aload 2
   // 0a5: aload 0
   // 0a6: invokevirtual com/readapp/bean/LoginModel.getStudentId ()Ljava/lang/String;
   // 0a9: invokestatic com/tope365/readapp/maincomponent/ext/TPSKVExtKt.setLastUserId (Lcom/tpln/core/storage/TPSKV;Ljava/lang/String;)V
   // 0ac: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
   // 0af: astore 8
   // 0b1: aload 8
   // 0b3: ifnull 327
   // 0b6: ldc_w "content://com.android.iEnglish.provider/student"
   // 0b9: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
   // 0bc: astore 7
   // 0be: aload 8
   // 0c0: invokevirtual android/app/Application.getContentResolver ()Landroid/content/ContentResolver;
   // 0c3: astore 2
   // 0c4: ldc "1"
   // 0c6: astore 5
   // 0c8: aload 2
   // 0c9: ifnull 12f
   // 0cc: aload 2
   // 0cd: aload 7
   // 0cf: bipush 11
   // 0d1: anewarray 152
   // 0d4: dup
   // 0d5: bipush 0
   // 0d6: ldc_w "_id"
   // 0d9: aastore
   // 0da: dup
   // 0db: bipush 1
   // 0dc: ldc_w "studentName"
   // 0df: aastore
   // 0e0: dup
   // 0e1: bipush 2
   // 0e2: ldc_w "phoneNumber"
   // 0e5: aastore
   // 0e6: dup
   // 0e7: bipush 3
   // 0e8: ldc_w "headerPic"
   // 0eb: aastore
   // 0ec: dup
   // 0ed: bipush 4
   // 0ee: ldc_w "studentID"
   // 0f1: aastore
   // 0f2: dup
   // 0f3: bipush 5
   // 0f4: ldc_w "isLogined"
   // 0f7: aastore
   // 0f8: dup
   // 0f9: bipush 6
   // 0fb: ldc_w "studentNumber"
   // 0fe: aastore
   // 0ff: dup
   // 100: bipush 7
   // 102: ldc_w "birthday"
   // 105: aastore
   // 106: dup
   // 107: bipush 8
   // 109: ldc_w "isRefuseStranger"
   // 10c: aastore
   // 10d: dup
   // 10e: bipush 9
   // 110: ldc_w "token"
   // 113: aastore
   // 114: dup
   // 115: bipush 10
   // 117: ldc_w "isrelease"
   // 11a: aastore
   // 11b: ldc_w "_id=?"
   // 11e: bipush 1
   // 11f: anewarray 152
   // 122: dup
   // 123: bipush 0
   // 124: ldc "1"
   // 126: aastore
   // 127: aconst_null
   // 128: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
   // 12b: astore 3
   // 12c: goto 131
   // 12f: aconst_null
   // 130: astore 3
   // 131: new android/content/ContentValues
   // 134: dup
   // 135: invokespecial android/content/ContentValues.<init> ()V
   // 138: astore 9
   // 13a: aload 9
   // 13c: ldc_w "_id"
   // 13f: ldc "1"
   // 141: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 144: aload 9
   // 146: ldc_w "studentID"
   // 149: aload 0
   // 14a: invokevirtual com/readapp/bean/LoginModel.getStudentId ()Ljava/lang/String;
   // 14d: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 150: aload 9
   // 152: ldc_w "studentName"
   // 155: aload 0
   // 156: invokevirtual com/readapp/bean/LoginModel.getStudentName ()Ljava/lang/String;
   // 159: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 15c: aload 9
   // 15e: ldc_w "isValid"
   // 161: aload 0
   // 162: invokevirtual com/readapp/bean/LoginModel.getIsValid ()I
   // 165: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 168: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/Integer;)V
   // 16b: aload 0
   // 16c: invokevirtual com/readapp/bean/LoginModel.getPortraitUrl ()Ljava/lang/String;
   // 16f: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
   // 172: istore 1
   // 173: ldc_w ""
   // 176: astore 6
   // 178: iload 1
   // 179: ifeq 183
   // 17c: ldc_w ""
   // 17f: astore 2
   // 180: goto 188
   // 183: aload 0
   // 184: invokevirtual com/readapp/bean/LoginModel.getPortraitUrl ()Ljava/lang/String;
   // 187: astore 2
   // 188: aload 9
   // 18a: ldc_w "headerPic"
   // 18d: aload 2
   // 18e: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 191: aload 0
   // 192: invokevirtual com/readapp/bean/LoginModel.getMobile ()Ljava/lang/String;
   // 195: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
   // 198: ifeq 1a2
   // 19b: ldc_w ""
   // 19e: astore 2
   // 19f: goto 1a7
   // 1a2: aload 0
   // 1a3: invokevirtual com/readapp/bean/LoginModel.getMobile ()Ljava/lang/String;
   // 1a6: astore 2
   // 1a7: aload 9
   // 1a9: ldc_w "phoneNumber"
   // 1ac: aload 2
   // 1ad: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 1b0: aload 0
   // 1b1: invokevirtual com/readapp/bean/LoginModel.getBirthday ()Ljava/lang/String;
   // 1b4: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
   // 1b7: ifeq 1c0
   // 1ba: aload 6
   // 1bc: astore 2
   // 1bd: goto 214
   // 1c0: aload 0
   // 1c1: invokevirtual com/readapp/bean/LoginModel.getBirthday ()Ljava/lang/String;
   // 1c4: astore 2
   // 1c5: aload 2
   // 1c6: ldc_w "loginModel.birthday"
   // 1c9: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 1cc: aload 2
   // 1cd: ldc_w " "
   // 1d0: bipush 0
   // 1d1: bipush 2
   // 1d2: aconst_null
   // 1d3: invokestatic kotlin/text/StringsKt.P (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 1d6: ifeq 20f
   // 1d9: aload 0
   // 1da: invokevirtual com/readapp/bean/LoginModel.getBirthday ()Ljava/lang/String;
   // 1dd: astore 2
   // 1de: aload 2
   // 1df: ldc_w "loginModel.birthday"
   // 1e2: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
   // 1e5: new kotlin/text/Regex
   // 1e8: dup
   // 1e9: ldc_w " "
   // 1ec: invokespecial kotlin/text/Regex.<init> (Ljava/lang/String;)V
   // 1ef: aload 2
   // 1f0: bipush 0
   // 1f1: invokevirtual kotlin/text/Regex.split (Ljava/lang/CharSequence;I)Ljava/util/List;
   // 1f4: bipush 0
   // 1f5: anewarray 152
   // 1f8: invokeinterface java/util/Collection.toArray ([Ljava/lang/Object;)[Ljava/lang/Object; 2
   // 1fd: astore 2
   // 1fe: aload 2
   // 1ff: ldc_w "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
   // 202: invokestatic kotlin/jvm/internal/Intrinsics.e (Ljava/lang/Object;Ljava/lang/String;)V
   // 205: aload 2
   // 206: checkcast [Ljava/lang/String;
   // 209: bipush 0
   // 20a: aaload
   // 20b: astore 2
   // 20c: goto 214
   // 20f: aload 0
   // 210: invokevirtual com/readapp/bean/LoginModel.getBirthday ()Ljava/lang/String;
   // 213: astore 2
   // 214: aload 9
   // 216: ldc_w "birthday"
   // 219: aload 2
   // 21a: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 21d: aload 9
   // 21f: ldc_w "isRefuseStranger"
   // 222: aload 0
   // 223: invokevirtual com/readapp/bean/LoginModel.getIsRefuseStranger ()Ljava/lang/String;
   // 226: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 229: new java/lang/StringBuilder
   // 22c: dup
   // 22d: invokespecial java/lang/StringBuilder.<init> ()V
   // 230: astore 2
   // 231: aload 2
   // 232: ldc_w "Bearer "
   // 235: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 238: pop
   // 239: aload 2
   // 23a: aload 0
   // 23b: invokevirtual com/readapp/bean/LoginModel.getTokenVo ()Lcom/readapp/bean/TokenInfoBean;
   // 23e: invokevirtual com/readapp/bean/TokenInfoBean.getAccessToken ()Ljava/lang/String;
   // 241: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 244: pop
   // 245: aload 9
   // 247: ldc_w "token"
   // 24a: aload 2
   // 24b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 24e: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 251: aload 5
   // 253: astore 2
   // 254: invokestatic com/readapp/basecommon/commonutils/AppUtils.isAppDebug ()Z
   // 257: ifeq 25d
   // 25a: ldc "0"
   // 25c: astore 2
   // 25d: aload 9
   // 25f: ldc_w "isrelease"
   // 262: aload 2
   // 263: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 266: aload 9
   // 268: ldc_w "studentLoginName"
   // 26b: aload 0
   // 26c: invokevirtual com/readapp/bean/LoginModel.getStudentLoginName ()Ljava/lang/String;
   // 26f: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 272: aload 9
   // 274: ldc_w "systemLoginName"
   // 277: aload 0
   // 278: invokevirtual com/readapp/bean/LoginModel.getSystemLoginName ()Ljava/lang/String;
   // 27b: invokevirtual android/content/ContentValues.put (Ljava/lang/String;Ljava/lang/String;)V
   // 27e: aload 3
   // 27f: ifnull 320
   // 282: aload 3
   // 283: invokeinterface android/database/Cursor.getCount ()I 1
   // 288: ifle 2c0
   // 28b: aload 8
   // 28d: invokevirtual android/app/Application.getContentResolver ()Landroid/content/ContentResolver;
   // 290: aload 7
   // 292: aload 9
   // 294: ldc_w "_id=1"
   // 297: aconst_null
   // 298: invokevirtual android/content/ContentResolver.update (Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
   // 29b: pop
   // 29c: new java/lang/StringBuilder
   // 29f: astore 2
   // 2a0: aload 2
   // 2a1: invokespecial java/lang/StringBuilder.<init> ()V
   // 2a4: aload 2
   // 2a5: ldc_w "TCL数据 更新登录数据 values:"
   // 2a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 2ab: pop
   // 2ac: aload 2
   // 2ad: aload 9
   // 2af: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
   // 2b2: pop
   // 2b3: ldc_w "setDataToTCL"
   // 2b6: aload 2
   // 2b7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 2ba: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 2bd: goto 2ee
   // 2c0: aload 8
   // 2c2: invokevirtual android/app/Application.getContentResolver ()Landroid/content/ContentResolver;
   // 2c5: aload 7
   // 2c7: aload 9
   // 2c9: invokevirtual android/content/ContentResolver.insert (Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;
   // 2cc: pop
   // 2cd: new java/lang/StringBuilder
   // 2d0: astore 2
   // 2d1: aload 2
   // 2d2: invokespecial java/lang/StringBuilder.<init> ()V
   // 2d5: aload 2
   // 2d6: ldc_w "TCL数据 插入登录数据 values:"
   // 2d9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 2dc: pop
   // 2dd: aload 2
   // 2de: aload 9
   // 2e0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
   // 2e3: pop
   // 2e4: ldc_w "setDataToTCL"
   // 2e7: aload 2
   // 2e8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 2eb: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 2ee: getstatic kotlin/Unit.a Lkotlin/Unit;
   // 2f1: astore 2
   // 2f2: goto 320
   // 2f5: astore 0
   // 2f6: goto 314
   // 2f9: astore 2
   // 2fa: ldc_w "setDataToTCL"
   // 2fd: ldc_w "TCL数据 插入登录数据失败"
   // 300: invokestatic com/tpln/core/utils/L.el (Ljava/lang/String;Ljava/lang/String;)V
   // 303: getstatic kotlin/Unit.a Lkotlin/Unit;
   // 306: astore 2
   // 307: aload 3
   // 308: ifnull 327
   // 30b: aload 3
   // 30c: invokeinterface android/database/Cursor.close ()V 1
   // 311: goto 327
   // 314: aload 3
   // 315: ifnull 31e
   // 318: aload 3
   // 319: invokeinterface android/database/Cursor.close ()V 1
   // 31e: aload 0
   // 31f: athrow
   // 320: aload 3
   // 321: ifnull 327
   // 324: goto 30b
   // 327: aload 0
   // 328: invokevirtual com/readapp/bean/LoginModel.getMobile ()Ljava/lang/String;
   // 32b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
   // 32e: ifeq 332
   // 331: return
   // 332: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
   // 335: astore 2
   // 336: aload 2
   // 337: ifnull 35a
   // 33a: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
   // 33d: astore 3
   // 33e: aload 4
   // 340: astore 0
   // 341: aload 3
   // 342: ifnull 34a
   // 345: aload 3
   // 346: invokevirtual android/app/Application.getApplicationContext ()Landroid/content/Context;
   // 349: astore 0
   // 34a: aload 2
   // 34b: new android/content/Intent
   // 34e: dup
   // 34f: aload 0
   // 350: ldc_w com/tope365/readapp/logincomponent/contactUtil/ContactService
   // 353: invokespecial android/content/Intent.<init> (Landroid/content/Context;Ljava/lang/Class;)V
   // 356: invokevirtual android/app/Application.startService (Landroid/content/Intent;)Landroid/content/ComponentName;
   // 359: pop
   // 35a: return
}

public fun setStudySection(loginModel: LoginModel) {
   Intrinsics.g(var0, "loginModel");
   var var3: java.util.List = var0.getProductPowerVOS();
   if (var3 != null) {
      var var5: ArrayList = new ArrayList();

      for (var3 : var3) {
         var var2: Int = (var3 as ProductPowerVOSBean).getProductType();
         var var1: Boolean = true;
         if (var2 != 1) {
            var1 = false;
         }

         if (var1) {
            var5.add(var3);
         }
      }

      for (ProductPowerVOSBean var8 : var5) {
         var var6: TPSKV = TPSKV.INSTANCE;
         TPSKV.INSTANCE.setProductType(java.lang.String.valueOf(var8.getProductPower()));
         if (!TextUtils.isEmpty(var8.getProductPowerIcon())) {
            TPSKVExtKt.setProductPowerIcon(var6, var8.getProductPowerIcon());
         } else {
            TPSKVExtKt.setProductPowerIcon(var6, "");
         }

         if (!TextUtils.isEmpty(var8.getProductPowerName())) {
            TPSKVExtKt.setProductPowerName(var6, var8.getProductPowerName());
         } else {
            TPSKVExtKt.setProductPowerName(var6, "");
         }

         var6.setFaceStatus(var8.getFaceStatus());
      }
   }
}

public fun TPSKV.setUpdateStatus(status: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set(SPType.SP_TYPE_DEVICE, "updateStatus", var1);
}

@JvmSynthetic
fun `setUpdateStatus$default`(var0: TPSKV, var1: Boolean, var2: Int, var3: Any) {
   if ((var2 and 1) != 0) {
      var1 = false;
   }

   setUpdateStatus(var0, var1);
}

public fun skipLoginForSelf(activity: Activity, loginModel: LoginModel?) {
   Intrinsics.g(var0, "activity");
   var var4: Unit;
   if (var1 != null) {
      var var2: StringBuilder = new StringBuilder();
      var2.append(AppConstant.GlocalQIM);
      var2.append("initiationMP4.mp4");
      if (new File(var2.toString()).exists()) {
         var2 = new StringBuilder();
         var2.append(AppConstant.GlocalQIM);
         var2.append("initiationMP4.mp4");
         FileUtilKt.deleteFileByPath(var2.toString());
      }

      var2 = new StringBuilder();
      var2.append(AppConstant.GlocalQIM);
      var2.append("initiation_MP4.mp4");
      var var7: File = new File(var2.toString());
      var var3: StringBuilder = new StringBuilder();
      var3.append(AppConstant.GlocalETP);
      var3.append("etpMP4.mp4");
      if (var7.exists() && new File(var3.toString()).exists()) {
         thenLogin(var0, var1);
      } else if (!isUpdateResource) {
         isUpdateResource = true;
         updateResourceZip(new b(var0, var1));
      }

      var4 = Unit.a;
   } else {
      var4 = null;
   }

   if (var4 == null) {
      exitWithTips$default(null, 1, null);
   }
}

@JvmSynthetic
fun `skipLoginForSelf$default`(var0: Activity, var1: LoginModel, var2: Int, var3: Any) {
   if ((var2 and 2) != 0) {
      var1 = null;
   }

   skipLoginForSelf(var0, var1);
}

fun `skipLoginForSelf$lambda-2$lambda-1`(var0: Activity, var1: LoginModel) {
   Intrinsics.g(var0, "$activity");
   Intrinsics.g(var1, "$this_run");
   isUpdateResource = false;
   thenLogin(var0, var1);
}

public fun sprintClearSKVReadLog() {
   var var1: TPS = TPS.INSTANCE;
   TPS.INSTANCE.set("sprint_read_settlement_key", 2);
   var var0: Int = 0;
   var1.set("sprint_read_pass_key", var0);
   var1.set("sprint_read_time_key", 0L);
   var1.set("sprint_read_index_key", var0);
   var1.set("sprint_read_list_key", "");
   var1.set("sprint_read_word_num_key", var0);
}

private fun startActivityForResult(activity: Activity, path: String, extras: Bundle?, requestCode: Int) {
   ARouter.getInstance().build(var1).with(var2).withTransition(anim.anim_enter, anim.anim_exit).navigation(var0, var3);
}

@JvmSynthetic
fun `startActivityForResult$default`(var0: Activity, var1: java.lang.String, var2: Bundle, var3: Int, var4: Int, var5: Any) {
   if ((var4 and 4) != 0) {
      var2 = null;
   }

   if ((var4 and 8) != 0) {
      var3 = -1;
   }

   startActivityForResult(var0, var1, var2, var3);
}

public fun thenLogin(activity: Activity, loginModel: LoginModel) {
   Intrinsics.g(var0, "activity");
   Intrinsics.g(var1, "loginModel");
   var var5: TPSKV = TPSKV.INSTANCE;
   TPSKVExtKt.setUserInfo(TPSKV.INSTANCE, var1);
   var var6: AgreementInfoList = actionsSign(var1);
   var var2: Boolean = checkNeedSign(var6, var1);
   var var3: Unit = null;
   if (var2) {
      sprintClearSKVReadLog();
      var var4: Bundle = new Bundle();
      var4.putString("login_agreement_type_key", "pay_user_agreement");
      var4.putParcelable("login_model_key", var1);
      if (var6 != null) {
         var4.putString("login_mode_code", var6.getAgreementCode());
         var4.putString("login_model_url", var6.getAgreementUrl());
         var3 = Unit.a;
      }

      if (var3 == null) {
         var4.putString("login_model_url", var1.getCompanyProtocol());
         var4.putString("login_mode_code", var5.getProductType());
      }

      startActivityForResult(var0, "/logincomponent/agreementwebview", var4, 1001);
   } else if (var1.getIsAllowSecurityQuestionLogin() == 1 && var1.getLoginAnswerStatus() == 0) {
      var var12: SecurityLoginPwdProvider = ARouter.getInstance().navigation(SecurityLoginPwdProvider.class) as SecurityLoginPwdProvider;
      if (var12 != null) {
         if (TPSKVExtKt.isChinaFrow(var5)) {
            var var13: Bundle = new Bundle();
            var13.putInt("type_page", 101);
            var13.putBoolean("isFromJump", true);
            startActivityForResult(var0, "/security/pwd_set", var13, 1002);
         } else {
            var12.setSecurityQa(var0 as FragmentActivity, null);
         }
      }
   } else if (Intrinsics.b("0", var1.getRealGradeId()) || var1.getProvinceId() == 0) {
      var var17: Bundle = new Bundle();
      var17.putParcelable("login_model_key", var1);
      startActivityForResult(var0, "/logincomponent/infoset", var17, 1001);
   } else if (FunctionsExtKt.p()) {
      var var14: Bundle = new Bundle();
      var14.putParcelable("login_model_key", var1);
      startActivityForResult(var0, "/logincomponent/infoset", var14, 1001);
   } else if (var5.getFaceStatus() == -1 && !AppManagerKt.isInternationChannel()) {
      ARouterUtils.toActivity(var0, "/face/facecheck");
      var0.finish();
   } else if (var1.getIsChild() >= 0) {
      if (FunctionsExtKt.m()) {
         postSkipEvaluationToRegister(var0, var1, new Function0<Unit>(var1, var0) {
            final Activity $activity;
            final LoginModel $loginModel;

            {
               super(0);
               this.$loginModel = var1;
               this.$activity = var2;
            }

            public final void invoke() {
               TPSKVExtKt.saveUserLoginCollection(TPSKV.INSTANCE, this.$loginModel);
               LoginUtilsKt.toGuideOrMainFunction(this.$activity);
               LDBus.INSTANCE.sendSpecial("disable_login_button", "");
            }
         });
      } else if (FunctionsExtKt.o()) {
         var var15: Bundle = new Bundle();
         var15.putParcelable("login_model_key", var1);
         startActivityForResult(var0, "/logincomponent/infoset", var15, 1001);
      } else {
         var var16: Bundle = new Bundle();
         var16.putInt("evaluation_count", 0);
         startActivityForResult(var0, "/route_path_evaluation/evaluation", var16, 1001);
      }
   } else {
      TPSKVExtKt.saveUserLoginCollection(var5, var1);
      toGuideOrMainFunction(var0);
      LDBus.INSTANCE.sendSpecial("disable_login_button", "");
   }
}

public fun toGuideOrMainFunction(activity: Activity) {
   Intrinsics.g(var0, "activity");
   if (!GlobalStaticVariables.isFrench) {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (!TPSKVExtKt.getSkipGuide(TPSKV.INSTANCE)) {
         TPSKVExtKt.setSkipGuide(var1, true);
         ARouterUtils.toActivity(var0, "/logincomponent/guideview");
         var0.finish();
         return;
      }
   }

   navigateToMainOrClockGuide(var0);
}

public fun toLogin() {
   if (!AppManagerKt.isInternationChannel()) {
      var var0: TPSKV = TPSKV.INSTANCE;
      if (!isNeedLogin(TPSKV.INSTANCE) && canUseApp()) {
         setUpdateStatus(var0, false);
         var var1: FragmentActivity = Utils.getTopActivity();
         Intrinsics.f(var1, "getTopActivity()");
         toGuideOrMainFunction(var1);
         return;
      }
   }

   openLoginPath(true);
}

private fun updateAdditionalInfoList(result: List<NoSaveUserModelChild>?) {
   if (var0 != null) {
      var var1: Boolean = false;

      for (NoSaveUserModelChild var4 : var0) {
         var var5: Int = var4.getType();
         if (var5 != null && var5 == 1) {
            TPSKVExtKt.setNeedShowExamTime(TPSKV.INSTANCE, Intrinsics.b(var4.getShowType(), "1"));
            var var9: java.lang.Boolean = var4.getChoose();
            Intrinsics.f(var9, "it.choose");
            var1 = var9;
         } else if (var5 != null && var5 == 2) {
            label27: {
               var var6: java.lang.String = var4.getResult();
               Intrinsics.f(var6, "it.result");
               var var2: Int = StringsKt.k(var6);
               if (var2 != null) {
                  var7 = var2;
                  if (var2 == 0) {
                     break label27;
                  }

                  var7 = var2;
                  if (var2 == 1) {
                     break label27;
                  }
               }

               var7 = -1;
            }

            var var10: TPSKV = TPSKV.INSTANCE;
            TPSKVExtKt.setIsBasicsSet(TPSKV.INSTANCE, var7);
            var var8: java.lang.String = var4.getShowType();
            Intrinsics.f(var8, "it.showType");
            TPSKVExtKt.setBasicsShowType(var10, var8);
         }
      }

      TPSKVExtKt.setHasExamDate(TPSKV.INSTANCE, var1);
   }
}

public fun updateFunctionData(data: List<LoginSeaSwitchModel>?) {
   var var1: java.util.List = var0;
   if (var0 == null) {
      var var3: Application = AppManagerKt.getApplication();
      if (var3 != null) {
         var1 = JsonUtil.INSTANCE.fromJsonList(FileUtilKt.getAssetFileJson(var3, "switchStatus.json"), LoginSeaSwitchModel.class);
      } else {
         var1 = null;
      }
   }

   if (var1 != null) {
      for (LoginSeaSwitchModel var2 : var1) {
         var var5: java.lang.String = var2.component1();
         var var6: java.lang.String = var2.component2();
         if (!TextUtils.isEmpty(var5)) {
            TPS.INSTANCE.set(var5, TextUtils.equals(var6, "1"));
         }
      }
   }
}

private fun updateResourceZip(listener: UpdateResourceZipListener?) {
   var var1: FragmentActivity = Utils.getTopActivity();
   if (loadingDialog == null && var1 != null) {
      loadingDialog = new BaseLoadingDialog(var1);
   }

   var var3: BaseLoadingDialog = loadingDialog;
   if (loadingDialog != null) {
      var var2: java.lang.String = ResourceUtils.getString(string.download_downloading);
      var var4: java.lang.String = var2;
      if (var2 == null) {
         var4 = "";
      }

      BaseLoadingDialog.show$default(var3, var4, false, 2, null);
   }

   var var5: StringBuilder = new StringBuilder();
   var5.append(AppConstant.GLocalDataDirPath);
   var5.append("resource.zip");
   var var6: java.lang.String = var5.toString();
   var var7: StringBuilder = new StringBuilder();
   var7.append(AppConstant.GLocalDataDirPath);
   var7.append("zipresource/");
   new StartUpBaseViewModel(null, 1, null)
      .getZipUrl(
         new Function1<ResourceZipEntity, Unit>(var0, var6, var7.toString()) {
            final UpdateResourceZipListener $listener;
            final java.lang.String $zipFilePath;
            final java.lang.String $zipFilePathDir;

            {
               super(1);
               this.$listener = var1;
               this.$zipFilePath = var2;
               this.$zipFilePathDir = var3;
            }

            public final void invoke(@Nullable ResourceZipEntity var1) {
               if (var1 == null) {
                  if (this.$listener != null) {
                     this.$listener.complete();
                  }
               } else {
                  var var2: FileDownLoaderUtils = new FileDownLoaderUtils();
                  var2.downLoadFile(var1.getZipVideoUrl(), this.$zipFilePath);
                  var var3: BaseLoadingDialog = LoginUtilsKt.access$getLoadingDialog$p();
                  if (var3 != null) {
                     var var5: StringBuilder = new StringBuilder();
                     var5.append(ResourceUtils.getString(string.download_downloading));
                     var5.append("  0%");
                     var3.updateText(var5.toString());
                  }

                  var2.setOnDownLoadListener(
                     new OnDownLoadListener(this.$zipFilePath, this.$zipFilePathDir, this.$listener) {
                        final UpdateResourceZipListener $listener;
                        final java.lang.String $zipFilePath;
                        final java.lang.String $zipFilePathDir;

                        {
                           this.$zipFilePath = var1;
                           this.$zipFilePathDir = var2;
                           this.$listener = var3;
                        }

                        private static final void completed$lambda_1/* $VF was: completed$lambda-1*/(
                           java.lang.String var0, java.lang.String var1, UpdateResourceZipListener var2
                        ) {
                           Intrinsics.g(var0, "$zipFilePath");
                           Intrinsics.g(var1, "$zipFilePathDir");

                           try {
                              BaseFileUtils.upZipFile(var0, var1);
                              var var3: StringBuilder = new StringBuilder();
                              var3.append(var1);
                              var3.append("etp_introduce.mp4");
                              var var4: java.lang.String = var3.toString();
                              var3 = new StringBuilder();
                              var3.append(AppConstant.GlocalETP);
                              var3.append("etpMP4.mp4");
                              FileUtilKt.copyFile(var4, var3.toString());
                              var3 = new StringBuilder();
                              var3.append(var1);
                              var3.append("etp_pk.mp4");
                              var4 = var3.toString();
                              var3 = new StringBuilder();
                              var3.append(AppConstant.GlocalETP);
                              var3.append("etppk.mp4");
                              FileUtilKt.copyFile(var4, var3.toString());
                              var3 = new StringBuilder();
                              var3.append(var1);
                              var3.append("initiation_introduce.mp4");
                              var var11: java.lang.String = var3.toString();
                              var var14: StringBuilder = new StringBuilder();
                              var14.append(AppConstant.GlocalQIM);
                              var14.append("initiation_MP4.mp4");
                              FileUtilKt.copyFile(var11, var14.toString());
                              BaseFileUtils.deleteDir(new File(var0));
                              BaseFileUtils.deleteDir(new File(var1));
                           } catch (Exception var5) {
                              var5.printStackTrace();
                           }

                           new Handler(Looper.getMainLooper()).post(new d(var2));
                        }

                        private static final void completed$lambda_1$lambda_0/* $VF was: completed$lambda-1$lambda-0*/(UpdateResourceZipListener var0) {
                           var var1: BaseLoadingDialog = LoginUtilsKt.access$getLoadingDialog$p();
                           if (var1 != null) {
                              var1.dismiss();
                           }

                           LoginUtilsKt.access$setLoadingDialog$p(null);
                           if (var0 != null) {
                              var0.complete();
                           }
                        }

                        public void completed() {
                           ThreadManager.Companion.getINSTANCE().setExecutors(new c(this.$zipFilePath, this.$zipFilePathDir, this.$listener));
                        }

                        public void error(@NotNull java.lang.Throwable var1) {
                           Intrinsics.g(var1, "e");
                           var var2: BaseLoadingDialog = LoginUtilsKt.access$getLoadingDialog$p();
                           if (var2 != null) {
                              var2.dismiss();
                           }

                           LoginUtilsKt.access$setLoadingDialog$p(null);
                           if (this.$listener != null) {
                              this.$listener.complete();
                           }
                        }

                        public void onPause() {
                           var var1: BaseLoadingDialog = LoginUtilsKt.access$getLoadingDialog$p();
                           if (var1 != null) {
                              var1.dismiss();
                           }

                           LoginUtilsKt.access$setLoadingDialog$p(null);
                           if (this.$listener != null) {
                              this.$listener.complete();
                           }
                        }

                        public void progress(int var1) {
                           var var2: BaseLoadingDialog = LoginUtilsKt.access$getLoadingDialog$p();
                           if (var2 != null) {
                              var var3: StringBuilder = new StringBuilder();
                              var3.append(ResourceUtils.getString(string.download_downloading));
                              var3.append(' ');
                              var3.append(var1);
                              var3.append('%');
                              var2.updateText(var3.toString());
                           }
                        }
                     }
                  );
               }
            }
         }
      );
}

