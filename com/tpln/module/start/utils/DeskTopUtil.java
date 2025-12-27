package com.tpln.module.start.utils

import android.app.Activity
import android.app.Application
import android.content.Intent
import android.content.pm.PackageManager
import android.text.TextUtils
import com.alibaba.android.arouter.launcher.ARouter
import com.readapp.bean.LoginModel
import com.readapp.bean.VersionUpdateEntity
import com.tope365.readapp.logincomponent.contactUtil.DeskTopInstallListener
import com.tope365.readapp.logincomponent.contactUtil.DeskTopUpdateProvider
import com.tope365.readapp.logincomponent.contactUtil.DeskTopUpdateProviderImpl
import com.tope365.readapp.logincomponent.model.bean.DesktopAppItem
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.PadType
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.module.exts.TpskvSpExtKt
import com.tpln.module.start.welcome.StartUpBaseViewModel
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable
import timber.log.Timber

object DeskTopUtil private constructor() {
   @JvmStatic
   public DeskTopUtil INSTANCE = new DeskTopUtil();


   public fun checkVersion(activity: Activity, doing: () -> Unit, finish: () -> Unit) {
      Intrinsics.g(var1, "activity");
      Intrinsics.g(var2, "doing");
      Intrinsics.g(var3, "finish");
      if (!AppManagerKt.isDesktopInstalled()) {
         new StartUpBaseViewModel(null, 1, null).getDeskVersionAppVersion(new Function1<VersionUpdateEntity, Unit>(var2, var3, var1) {
            final Activity $activity;
            final Function0<Unit> $doing;
            final Function0<Unit> $finish;

            {
               super(1);
               this.$doing = var1;
               this.$finish = var2;
               this.$activity = var3;
            }

            public final void invoke(@Nullable VersionUpdateEntity var1) {
               if (var1 != null) {
                  this.$doing.invoke();
                  var var4: Activity = this.$activity;
                  var var2: Function0 = this.$finish;
                  if (var1.getHasVersion()) {
                     var var3: DeskTopUpdateProvider = ARouter.getInstance().navigation(DeskTopUpdateProvider.class) as DeskTopUpdateProvider;
                     if (var3 is DeskTopUpdateProviderImpl) {
                        (var3 as DeskTopUpdateProviderImpl).a = new DeskTopInstallListener(var2) {
                           final Function0<Unit> $finish;

                           public void fail() {
                           }
                        };
                     }

                     if (var3 != null) {
                        var3.clearDialog();
                     }

                     if (var3 != null) {
                        var3.showUpdateDialog(var4, var1, true);
                     }
                  } else {
                     var2.invoke();
                  }
               } else {
                  this.$finish.invoke();
               }
            }
         });
      } else {
         var3.invoke();
      }
   }

   public fun getEngineStatus() {
      new StartUpBaseViewModel(null, 1, null).getEngineStatus(<unrepresentable>.INSTANCE);
   }

   public fun initSelectVersionType() {
      var var1: java.lang.String = "";

      var var10000: Exception;
      label51: {
         var var2: java.lang.String;
         var var3: TPSKV;
         try {
            var3 = TPSKV.INSTANCE;
            TpskvSpExtKt.setSelectVersionType(TPSKV.INSTANCE, "");
            var2 = TplnShareCompatKt.getShareSelectAppInfo();
         } catch (Exception var7) {
            var10000 = var7;
            break label51;
         }

         if (var2 != null) {
            var1 = var2;
         }

         try {
            var var11: StringBuilder = new StringBuilder();
            var11.append("=======desktoputils selectApp info= ");
            var11.append(var1);
            Timber.a(var11.toString(), new Object[0]);
            if (TextUtils.isEmpty(var1)) {
               return;
            }

            var8 = JsonUtil.INSTANCE.fromJson(var1, DesktopAppItem.class) as DesktopAppItem;
         } catch (Exception var6) {
            var10000 = var6;
            break label51;
         }

         if (var8 == null) {
            return;
         }

         try {
            var9 = var8.getVersionType();
         } catch (Exception var5) {
            var10000 = var5;
            break label51;
         }

         if (var9 == null) {
            return;
         }

         try {
            TpskvSpExtKt.setSelectVersionType(var3, java.lang.String.valueOf(var9.intValue()));
            return;
         } catch (Exception var4) {
            var10000 = var4;
         }
      }

      var10000.printStackTrace();
   }

   public fun isNeedInstallDeskTop(): Boolean {
      var var1: Boolean;
      if (!TPSKVExtKt.getEnginee(TPSKV.INSTANCE)
         || AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", AppManagerKt.getApplication())
         || AppManagerKt.getDeviceType() != PadType.I4 && AppManagerKt.getDeviceType() != PadType.I5 && AppManagerKt.getDeviceType() != PadType.I5NORMAL) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public fun isUninstallDesktopUser(): Boolean {
      return TPSKVExtKt.getEngineeToUnInstall(TPSKV.INSTANCE);
   }

   public fun openDeskTopApp(packageName: String) {
      Intrinsics.g(var1, "packageName");
      var var2: Application = AppManagerKt.getApplication();
      if (var2 != null) {
         var var3: PackageManager = var2.getPackageManager();
         if (var3 != null) {
            var var4: Intent = var3.getLaunchIntentForPackage(var1);
            if (var4 != null) {
               var4.putExtra("desktop_send", true);
               var2.startActivity(var4);
            }
         }
      }
   }

   public fun toLauncherOnDesktop() {
      var var10000: Exception;
      label42: {
         var var2: Application;
         try {
            var2 = AppManagerKt.getApplication();
         } catch (Exception var6) {
            var10000 = var6;
            break label42;
         }

         if (var2 == null) {
            return;
         }

         var var1: Intent;
         try {
            var1 = var2.getPackageManager().getLaunchIntentForPackage("com.tpln.clauncher");
         } catch (Exception var5) {
            var10000 = var5;
            break label42;
         }

         if (var1 != null) {
            try {
               var1.addFlags(268435456);
            } catch (Exception var4) {
               var10000 = var4;
               break label42;
            }
         }

         if (var1 == null) {
            return;
         }

         try {
            var2.startActivity(var1);
            return;
         } catch (Exception var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }

   public fun toLoginDesktop() {
      var var1: Application = AppManagerKt.getApplication();
      if (var1 != null) {
         var var2: Intent = new Intent("Broadcast_to_login");
         var2.setPackage("com.tpln.clauncher");
         var1.sendBroadcast(var2);
      }
   }

   public fun updateLoginData(loginModel: LoginModel?) {
      var var3: Unit;
      if (var1 != null) {
         var var2: StringBuilder = new StringBuilder();
         var2.append("updateLoginData loginModel= ");
         var2.append(JsonUtil.INSTANCE.toJson(var1));
         Timber.a(var2.toString(), new Object[0]);
         if (!TextUtils.equals(var1.toString(), "null")) {
            TplnShareCompatKt.updateShareLoginData(var1);
         }

         var3 = Unit.a;
      } else {
         var3 = null;
      }

      if (var3 == null) {
         L.dl("=======updateLoginData", "updateLoginData loginModel= null");
      }
   }
}
