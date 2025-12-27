package com.tpln.core.utils

import android.annotation.SuppressLint
import android.app.Activity
import android.app.ActivityManager
import android.app.Application
import android.app.Application.ActivityLifecycleCallbacks
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.content.pm.ResolveInfo
import android.graphics.drawable.Drawable
import android.net.Uri
import android.net.wifi.WifiManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.StatFs
import android.os.Build.VERSION
import android.provider.Settings.System
import android.telephony.TelephonyManager
import android.text.TextUtils
import android.util.DisplayMetrics
import android.util.Log
import android.view.Display
import android.view.WindowManager
import android.webkit.CookieManager
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.ienglish.mdm.IMdmProxy
import com.qihoo360.replugin.RePlugin
import com.tencent.mmkv.MMKV
import com.tpln.core.R
import com.tpln.core.base.constants.ConstantsKt
import com.tpln.core.exts.FileExtsKt
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.exts.UtilExtsKt
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.storage.cache.CacheUtil
import java.io.File
import java.lang.ref.WeakReference
import java.util.Objects
import java.util.UUID
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst

public const val DESKTOP_ID: String = "desktop"
public const val DESKTP_ID: String = "desktop"
public const val IS_DEKTOP: String = "is_desktop"
public const val IS_DESKTOP: String = "is_desktop"
private final val MMKV_PATH: String
public final val appPackageName: String
public final var application: Application? = getApplicationBySelf()
   internal set
public final val channel: String
public final val channelNumber: Int
public final val customBg: String
   public final get() {
      return customBg$delegate.getValue() as java.lang.String;
   }

public final var customLoadingBackgroundDrawable: Drawable?
   internal set
public final val customLoadingHeight: Int
   public final get() {
      return (customLoadingHeight$delegate.getValue() as java.lang.Number).intValue();
   }

public final var customLoadingTextColor: Int?
   internal set
public final val customLoadingWidth: Int
   public final get() {
      return (customLoadingWidth$delegate.getValue() as java.lang.Number).intValue();
   }

public final val customTextColor: Int
   public final get() {
      return (customTextColor$delegate.getValue() as java.lang.Number).intValue();
   }

public final val debug: Boolean
   public final get() {
      var var0: Boolean = false;
      if (application != null) {
         var var3: ApplicationInfo = application.getApplicationInfo();
         var0 = false;
         if (var3 != null) {
            var0 = false;
            if ((var3.flags and 2) == 0) {
               var0 = true;
            }
         }
      }

      return var0 xor true;
   }

public final val debugConfig: Boolean = getMetaDataByBoolean("is_Debug")
public final val defaultProductPower: String
public final val deviceAllType: PadType
public final val deviceName: String
public final val deviceType: PadType
public final val getCpuId: String
public final val isFrenchChannel: Boolean
public final val isFrenchInternationChannel: Boolean
public final val isIChinese: Boolean
public final val isIEnglish: Boolean
public final val isITextWins: Boolean
public final val isInternationChannel: Boolean
public final val isJump: Int
public final val isLowVersionPAD: Boolean
public final val isPlugin: Boolean?
   public final get() {
      return isPlugin$delegate.getValue() as java.lang.Boolean;
   }

public final val isScreenPortrait: Boolean
public final val isUpdate: Int
public final val loggerEnable: Int
public final val lottieAnimation: String
   public final get() {
      return lottieAnimation$delegate.getValue() as java.lang.String;
   }

public final val lottieLoading: String
   public final get() {
      return lottieLoading$delegate.getValue() as java.lang.String;
   }

private final var mImei: String
public final val networkEnv: String
public final val simNumber: String
public final var topActivity: WeakReference<Activity>?
   internal set
public final val tpMac: String
public final val tpVersionCode: Int
public final val tpVersionName: String
private final var weakReference: WeakReference<Bundle>?
private final var weakReferencePlugin: WeakReference<Bundle>?

@JvmSynthetic
fun a(var0: Function1) {
   uninstallOtherApp$lambda-28(var0);
}

public fun checkPackageName(vararg packageNames: String): Boolean {
   Intrinsics.g(var0, "packageNames");
   var var1: Int = var0.length;
   var var4: Boolean = false;
   if (var1 == 1) {
      return TextUtils.equals(var0[0], appPackageName);
   } else {
      var var2: Int = var0.length;
      var1 = 0;

      var var3: Boolean;
      while (true) {
         var3 = var4;
         if (var1 >= var2) {
            break;
         }

         if (checkPackageName(var0[var1])) {
            var3 = true;
            break;
         }

         var1++;
      }

      return var3;
   }
}

public fun clearAllCookies() {
   var var0: CookieManager = CookieManager.getInstance();
   var0.removeSessionCookie();
   var0.removeAllCookie();
}

public fun clearSDCard() {
   BuildersKt.d(GlobalScope.a, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
      int label;

      {
         super(2, var1);
      }

      @NotNull
      public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
         return new <anonymous constructor>(var2);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
         return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
      }

      @Nullable
      public final Object invokeSuspend(@NotNull Object var1) {
         IntrinsicsKt.d();
         if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         } else {
            ResultKt.b(var1);
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/book/");
            FileUtilKt.delete0KBFiles(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/book/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/downLoadPathTrans/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/repeatJson/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/h5/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/bookzip/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/mp3/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/story_mp3/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/studymp3/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/IEng-");
            var1.append(AppManagerKt.getTPVersionCode());
            var1.append(".apk");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/download/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/goodmp3");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/spokenbookzip/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/record/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/xsResult/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/spokenpeiyin/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/dub/segzip/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/dub/seg/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/i_mix/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/its/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/its");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/record_read");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/realexam/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/tpExam/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/download/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/apk/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/otherVideos/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/QIM/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/apk/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/ensprint/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/AlivcData/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/OSSLog/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/cache/video/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/cache/video/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/deepread");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/listen/record/mp3/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/initiation/");
            var var4: File = new File(var1.toString());
            var var44: Array<File> = var4.listFiles();
            if (var4.exists() && var44 != null) {
               var var3: Int = var44.length;

               for (int var2 = 0; var2 < var3; var2++) {
                  var4 = var44[var2];
                  Intrinsics.f(var44[var2], "files");
                  if (var4.isDirectory()) {
                     var var83: java.lang.String = var4.getPath();
                     Intrinsics.f(var83, "f.path");
                     FileUtilKt.deleteFileByPath(var83);
                  }
               }
            }

            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/uskill/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/iReaderSchool/");
            FileUtilKt.deleteFileByPath(var1.toString());
            FileUtilKt.deleteFileByRegEx(ConstantsKt.getEnvPath(), false, ".apk");
            var1 = ConstantsKt.getRootPath();
            if (var1 != null) {
               FileUtilKt.deleteFileByRegEx(var1, false, ".temp");
            }

            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readapp/vprint/");
            FileUtilKt.deleteFileByPath(var1.toString());
            WebViewCacheInterceptorInst.getInstance().clearCache();
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/TextWins/picBook/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/initiation/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/textwins/cache/video/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/PictureBook/Audio/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readwin/cache/video/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readwin/article/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getRootPath());
            var1.append("/readwin/img/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/game/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readwin/game/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/textwins/game/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/french/game/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/record_read");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/i_mix/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/dub/seg/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/spokenpeiyin/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/xsResult/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/studymp3/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/etp_listen_zip");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/readapp/etp_listen");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/listen");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/words");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/downloadzip");
            FileUtilKt.deleteFileByPath(var1.toString());
            var1 = new StringBuilder();
            var1.append(ConstantsKt.getEnvPath());
            var1.append("/french/cache/video/");
            FileUtilKt.deleteFileByPath(var1.toString());
            var var72: Application = AppManagerKt.getApplication();
            if (var72 != null) {
               var var73: File = var72.getCacheDir();
               if (var73 != null) {
                  var1 = var73.getAbsolutePath();
                  if (var1 != null) {
                     FileUtilKt.deleteFileByPath(var1);
                  }
               }
            }

            var var75: Application = AppManagerKt.getApplication();
            if (var75 != null) {
               var var76: File = var75.getFilesDir();
               if (var76 != null) {
                  var1 = var76.getAbsolutePath();
                  if (var1 != null) {
                     var var84: StringBuilder = new StringBuilder();
                     var84.append(var1);
                     var84.append("/record_read/");
                     FileUtilKt.deleteFileByPath(var84.toString());
                  }
               }
            }

            label53: {
               var var78: Application = AppManagerKt.getApplication();
               if (var78 != null) {
                  var var79: File = var78.getExternalFilesDir(null);
                  if (var79 != null) {
                     var1 = var79.getAbsolutePath();
                     break label53;
                  }
               }

               var1 = null;
            }

            var var6: Application = AppManagerKt.getApplication();
            var var85: java.lang.String = null;
            if (var6 != null) {
               var var87: File = var6.getFilesDir();
               var85 = null;
               if (var87 != null) {
                  var85 = var87.getAbsolutePath();
               }
            }

            if (var1 != null) {
               var var86: StringBuilder = new StringBuilder();
               var86.append(var1);
               var86.append("/studio_local_log.txt");
               FileUtilKt.deleteFileByPath(var86.toString());
            } else if (var85 != null) {
               var var81: StringBuilder = new StringBuilder();
               var81.append(var85);
               var81.append("/studio_local_log.txt");
               FileUtilKt.deleteFileByPath(var81.toString());
            }

            AppManagerKt.clearSDCardEnvPath();
            MdmUtils.Companion.getINSTANCE().clearAppData("com.tpln.baidu.ota");
            return Unit.a;
         }
      }
   }, 2, null);
}

public fun clearSDCardEnvPath() {
   var var2: StringBuilder = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/book/");
   FileUtilKt.delete0KBFiles(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/book/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/downLoadPathTrans/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/repeatJson/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/h5/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/bookzip/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/mp3/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/story_mp3/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/studymp3/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/IEng-");
   var2.append(getTPVersionCode());
   var2.append(".apk");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/download/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/goodmp3");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/spokenbookzip/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/record/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/xsResult/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/spokenpeiyin/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/dub/segzip/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/dub/seg/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/i_mix/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/its/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/record_read");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/tpExam/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/apk/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/otherVideos/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/QIM/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/AlivcData/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/OSSLog/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/cache/video/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/initiation/");
   var var3: File = new File(var2.toString());
   var var32: Array<File> = var3.listFiles();
   if (var3.exists() && var32 != null) {
      for (File var37 : var32) {
         Intrinsics.f(var37, "files");
         if (var37.isDirectory()) {
            var var38: java.lang.String = var37.getPath();
            Intrinsics.f(var38, "f.path");
            FileUtilKt.deleteFileByPath(var38);
         }
      }
   }

   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readapp/vprint/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/iReaderSchool/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readwin/article/");
   FileUtilKt.deleteFileByPath(var2.toString());
   var2 = new StringBuilder();
   var2.append(ConstantsKt.getEnvPath());
   var2.append("/readwin/img/");
   FileUtilKt.deleteFileByPath(var2.toString());
}

public fun downloadCompletion(md5: String?, apkFilePath: String): Boolean {
   Intrinsics.g(var1, "apkFilePath");
   var var2: Boolean;
   if (var0 != null) {
      var var3: java.lang.String = FileExtsKt.fileGetMD5(new File(var1));
      L.e(var3);
      var2 = TextUtils.equals(var0, var3);
   } else {
      var2 = false;
   }

   if (var2) {
      installApk(var1);
   } else {
      BuildersKt.d(GlobalScope.a, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, null) {
         final java.lang.String $apkFilePath;
         int label;

         {
            super(2, var2);
            this.$apkFilePath = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$apkFilePath, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            IntrinsicsKt.d();
            if (this.label == 0) {
               ResultKt.b(var1);
               FileExtsKt.deleteFiles(this.$apkFilePath);
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }, 2, null);
      UIExtsKt.toast$default(application, R.string.app_install_error, 0, 2, null);
   }

   return var2;
}

private fun getAppChannel(): String {
   var var1: java.lang.String = getMetaDataByString("CHANNEL");
   var var0: java.lang.String = var1;
   if (TextUtils.isEmpty(var1)) {
      var0 = getMetaDataByString("CHANNALID");
   }

   return var0;
}

@SuppressLint(["PrivateApi", "DiscouragedPrivateApi"])
private fun getApplicationBySelf(): Application? {
   return UtilExtsKt.nullTo(application, <unrepresentable>.INSTANCE);
}

private fun getCurrentPackageName(): String {
   var var3: java.lang.String;
   label16: {
      if (application != null) {
         var var2: Context = application.getApplicationContext();
         if (var2 != null) {
            var3 = var2.getPackageName();
            break label16;
         }
      }

      var3 = null;
   }

   var var1: java.lang.String = var3;
   if (var3 == null) {
      var1 = "getAppPackageName exception";
   }

   return var1;
}

public fun getDefaultProductPowerValue(): String {
   var var0: java.lang.String = appPackageName;
   if (TextUtils.equals("com.ReadApp.client", appPackageName)) {
      var0 = "1";
   } else if (TextUtils.equals("com.tpln.ichinese", var0)) {
      var0 = "2";
   } else {
      var0 = "";
   }

   return var0;
}

@SuppressLint(["HardwareIds"])
public fun getDeviceId(): String {
   TPS.INSTANCE.initMMKV();
   var var1: java.lang.String = TPSKV.INSTANCE.getDeviceId();
   var var2: java.lang.String = var1;
   if (TextUtils.isEmpty(var1)) {
      label64: {
         if (application != null) {
            var var9: Context = application.getApplicationContext();
            if (var9 != null) {
               Intrinsics.f(var9, "applicationContext");

               label59: {
                  label69: {
                     var var0: Int;
                     try {
                        var0 = VERSION.SDK_INT;
                     } catch (Exception var6) {
                        break label69;
                     }

                     if (var0 > 28) {
                        try {
                           var1 = System.getString(var9.getContentResolver(), "android_id");
                           break label59;
                        } catch (Exception var3) {
                        }
                     } else {
                        label70: {
                           try {
                              if (ContextCompat.checkSelfPermission(var9, "android.permission.READ_PHONE_STATE") != 0) {
                                 var1 = System.getString(var9.getContentResolver(), "android_id");
                                 break label59;
                              }
                           } catch (Exception var7) {
                              break label70;
                           }

                           try {
                              var10 = var9.getSystemService("phone") as TelephonyManager;
                           } catch (Exception var5) {
                              break label70;
                           }

                           if (var10 == null) {
                              var1 = null;
                              break label59;
                           }

                           try {
                              var1 = var10.getDeviceId();
                              break label59;
                           } catch (Exception var4) {
                           }
                        }
                     }
                  }

                  var1 = "*#*";
               }

               var2 = var1;
               if (var1 != null) {
                  break label64;
               }
            }
         }

         var2 = "*#*";
      }

      TPSKV.INSTANCE.setDeviceId(var2);
   }

   return var2;
}

public fun getDnsEnabled(): Boolean {
   return TPS.INSTANCE.get("KEY_OPEN_DNS", java.lang.Boolean.FALSE);
}

@SuppressLint(["HardwareIds"])
public fun getIMEI(): String {
   if (TextUtils.isEmpty(mImei)) {
      MMKV.initialize(MMKV_PATH);
      var var1: java.lang.String = MMKV.mmkvWithID("desktop", 2).decodeString("imei", "");
      TPS.INSTANCE.initMMKV();
      Intrinsics.f(var1, "imei");
      var var0: Boolean;
      if (var1.length() > 0) {
         var0 = 1;
      } else {
         var0 = 0;
      }

      if (var0) {
         TPSKV.INSTANCE.setImei(var1);
      } else {
         var var2: java.lang.String = TPSKV.INSTANCE.getImei();
         var1 = var2;
         if (TextUtils.isEmpty(var2)) {
            label145: {
               if (application != null) {
                  var var18: Context = application.getApplicationContext();
                  if (var18 != null) {
                     Intrinsics.f(var18, "applicationContext");

                     label140: {
                        label157: {
                           try {
                              var0 = VERSION.SDK_INT;
                           } catch (Exception var14) {
                              break label157;
                           }

                           if (var0 > 28) {
                              try {
                                 var1 = System.getString(var18.getContentResolver(), "android_id");
                                 break label140;
                              } catch (Exception var11) {
                              }
                           } else {
                              label163: {
                                 try {
                                    if (ContextCompat.checkSelfPermission(var18, "android.permission.READ_PHONE_STATE") != 0) {
                                       var1 = System.getString(var18.getContentResolver(), "android_id");
                                       break label140;
                                    }
                                 } catch (Exception var15) {
                                    break label163;
                                 }

                                 try {
                                    var19 = var18.getSystemService("phone") as TelephonyManager;
                                 } catch (Exception var13) {
                                    break label163;
                                 }

                                 if (var19 == null) {
                                    var1 = null;
                                    break label140;
                                 }

                                 try {
                                    var1 = var19.getDeviceId();
                                    break label140;
                                 } catch (Exception var12) {
                                 }
                              }
                           }
                        }

                        var1 = UUID.randomUUID().toString();
                     }

                     var2 = var1;
                     if (var1 != null) {
                        break label145;
                     }
                  }
               }

               var2 = UUID.randomUUID().toString();
               Intrinsics.f(var2, "randomUUID().toString()");
            }

            TPSKV.INSTANCE.setImei(var2);
            var1 = var2;
         }
      }

      var var25: java.lang.String = var1;
      if (!StringUtilsKt.isAllNumber(var1)) {
         var25 = var1;
         if (application != null) {
            var var4: Context = application.getApplicationContext();
            var25 = var1;
            label81:
            if (var4 != null) {
               var var26: java.lang.String = var1;

               var var10000: Exception;
               label159: {
                  try {
                     var27 = var4.getSystemService("phone") as TelephonyManager;
                  } catch (Exception var10) {
                     var10000 = var10;
                     break label159;
                  }

                  var25 = var1;
                  if (var27 == null) {
                     break label81;
                  }

                  var26 = var1;

                  try {
                     var28 = var27.getDeviceId();
                  } catch (Exception var9) {
                     var10000 = var9;
                     break label159;
                  }

                  var25 = var1;
                  if (var28 == null) {
                     break label81;
                  }

                  var26 = var1;

                  try {
                     Intrinsics.f(var28, "getDeviceId()");
                  } catch (Exception var8) {
                     var10000 = var8;
                     break label159;
                  }

                  var25 = var1;
                  var26 = var1;

                  label160: {
                     try {
                        if (!StringUtilsKt.isAllNumber(var28)) {
                           break label160;
                        }
                     } catch (Exception var7) {
                        var10000 = var7;
                        break label159;
                     }

                     var26 = var1;

                     try {
                        TPSKV.INSTANCE.setImei(var28);
                     } catch (Exception var6) {
                        var10000 = var6;
                        break label159;
                     }

                     var25 = var28;
                  }

                  var26 = var25;

                  try {
                     break label81;
                  } catch (Exception var5) {
                     var10000 = var5;
                  }
               }

               var10000.printStackTrace();
               var25 = var26;
            }
         }
      }

      Intrinsics.f(var25, "deviceId");
      mImei = var25;
   }

   return mImei;
}

public fun getLocalAppVersion(packageName: String): Int {
   Intrinsics.g(var0, "packageName");

   var var3: Application;
   try {
      var3 = application;
   } catch (Exception var7) {
      return 0;
   }

   label37: {
      if (var3 != null) {
         try {
            var9 = var3.getPackageManager();
         } catch (Exception var6) {
            return 0;
         }

         if (var9 != null) {
            try {
               var8 = var9.getPackageInfo(var0, 0);
               break label37;
            } catch (Exception var5) {
               return 0;
            }
         }
      }

      var8 = null;
   }

   if (var8 == null) {
      return 0;
   } else {
      try {
         return var8.versionCode;
      } catch (Exception var4) {
         return 0;
      }
   }
}

private fun getMeta(): Bundle? {
   var var3: Bundle;
   if (weakReference != null) {
      var3 = weakReference.get();
   } else {
      var3 = null;
   }

   if (var3 == null) {
      label28: {
         var var4: Application = application;
         if (application != null) {
            var var2: PackageManager = application.getPackageManager();
            if (var2 != null) {
               var5 = var2.getApplicationInfo(var4.getPackageName(), 128);
               break label28;
            }
         }

         var5 = null;
      }

      if (var5 != null) {
         var3 = var5.metaData;
      } else {
         var3 = null;
      }

      var var8: WeakReference = new WeakReference<>(var3);
      weakReference = var8;
      var3 = null;
      if (var8 != null) {
         var3 = var8.get() as Bundle;
      }
   } else {
      var3 = null;
      if (weakReference != null) {
         var3 = weakReference.get();
      }
   }

   return var3;
}

public fun getMetaDataByBoolean(key: String): Boolean {
   Intrinsics.g(var0, "key");
   var var2: Bundle = getMeta();
   var var1: Boolean = false;
   if (var2 != null) {
      var1 = var2.getBoolean(var0, false);
   }

   return var1;
}

public fun getMetaDataByBooleanInPlugin(key: String): Boolean {
   Intrinsics.g(var0, "key");
   var var2: Bundle = getMetaInPlugin();
   var var1: Boolean = false;
   if (var2 != null) {
      var1 = var2.getBoolean(var0, false);
   }

   return var1;
}

public fun getMetaDataByInt(key: String): Int {
   Intrinsics.g(var0, "key");
   var var2: Bundle = getMeta();
   var var1: Int;
   if (var2 != null) {
      var1 = var2.getInt(var0);
   } else {
      var1 = 0;
   }

   return var1;
}

public fun getMetaDataByIntInPlugin(key: String): Int {
   Intrinsics.g(var0, "key");
   var var2: Bundle = getMetaInPlugin();
   var var1: Int;
   if (var2 != null) {
      var1 = var2.getInt(var0);
   } else {
      var1 = 0;
   }

   return var1;
}

public fun getMetaDataByString(key: String): String {
   Intrinsics.g(var0, "key");
   var var1: Bundle = getMeta();
   if (var1 != null) {
      var0 = var1.getString(var0);
   } else {
      var0 = null;
   }

   var var3: java.lang.String = var0;
   if (var0 == null) {
      var3 = "";
   }

   return var3;
}

public fun getMetaDataByStringInPlugin(key: String): String {
   Intrinsics.g(var0, "key");
   var var1: Bundle = getMetaInPlugin();
   if (var1 != null) {
      var0 = var1.getString(var0);
   } else {
      var0 = null;
   }

   var var3: java.lang.String = var0;
   if (var0 == null) {
      var3 = "";
   }

   return var3;
}

private fun getMetaInPlugin(): Bundle? {
   var var3: Bundle;
   if (weakReferencePlugin != null) {
      var3 = weakReferencePlugin.get();
   } else {
      var3 = null;
   }

   if (var3 == null) {
      label33: {
         if (application != null) {
            var var5: ClassLoader;
            if (application != null) {
               var5 = application.getClassLoader();
            } else {
               var5 = null;
            }

            var var6: PackageInfo = RePlugin.fetchPackageInfo(RePlugin.fetchPluginNameByClassLoader(var5));
            if (var6 != null) {
               var7 = var6.applicationInfo;
               break label33;
            }
         }

         var7 = null;
      }

      if (var7 != null) {
         var3 = var7.metaData;
      } else {
         var3 = null;
      }

      var var2: WeakReference = new WeakReference<>(var3);
      weakReferencePlugin = var2;
      var3 = null;
      if (var2 != null) {
         var3 = var2.get() as Bundle;
      }
   } else {
      var3 = null;
      if (weakReferencePlugin != null) {
         var3 = weakReferencePlugin.get();
      }
   }

   return var3;
}

private fun getPadType(): PadType {
   var var0: java.lang.String = VERSION.INCREMENTAL;
   Intrinsics.f(VERSION.INCREMENTAL, "it");
   var var1: PadType;
   if (StringsKt.K(var0, "FL8E", false, 2, null)
      || StringsKt.K(var0, "FN8Y", false, 2, null)
      || StringsKt.K(var0, "FL8R", false, 2, null)
      || StringsKt.K(var0, "eng", false, 2, null)
      || StringsKt.K(var0, "FN9U", false, 2, null)) {
      var1 = PadType.I5;
   } else if (StringsKt.K(var0, "vAE", false, 2, null)
      || StringsKt.K(var0, "vAN", false, 2, null)
      || StringsKt.K(var0, "vAC", false, 2, null)
      || StringsKt.K(var0, "vAO", false, 2, null)) {
      var1 = PadType.I4IEnglish;
   } else if (StringsKt.K(var0, "vC1", false, 2, null)) {
      var1 = PadType.I4IChinese;
   } else if (StringsKt.K(var0, "vC5", false, 2, null) || StringsKt.K(var0, "vAX", false, 2, null)) {
      var1 = PadType.I4International;
   } else if (StringsKt.K(var0, "v", false, 2, null)) {
      var1 = PadType.I4IEnglish;
   } else {
      var0 = Build.PRODUCT;
      Intrinsics.f(Build.PRODUCT, "name");
      if (StringsKt.K(var0, "iEnglish_5", false, 2, null) || StringsKt.K(var0, "GQ3286SH1_EEA", false, 2, null)) {
         var1 = PadType.I5NORMAL;
      } else if (StringsKt.K(var0, "9494G", false, 2, null)
         || StringsKt.K(var0, "KYD-G6", false, 2, null)
         || StringsKt.K(var0, "KYD-X2", false, 2, null)
         || StringsKt.K(var0, "KORIDY/KYD-X2", false, 2, null)) {
         var1 = PadType.I5;
      } else if (StringsKt.K(var0, "P80", false, 2, null) || StringsKt.K(var0, "P70", false, 2, null)) {
         var1 = PadType.P80;
      } else if (StringsKt.K(var0, "G7", false, 2, null)) {
         var1 = PadType.QCH;
      } else if (StringsKt.K(var0, "K8", false, 2, null)) {
         var1 = PadType.I3;
      } else {
         var1 = PadType.Other;
      }
   }

   return var1;
}

private fun getPadTypeIgnore(): PadType {
   var var0: java.lang.String = VERSION.INCREMENTAL;
   Intrinsics.f(VERSION.INCREMENTAL, "it");
   var var1: PadType;
   if (StringsKt.K(var0, "FL8E", false, 2, null)
      || StringsKt.K(var0, "FN8Y", false, 2, null)
      || StringsKt.K(var0, "FL8R", false, 2, null)
      || StringsKt.K(var0, "eng", false, 2, null)
      || StringsKt.K(var0, "FN9U", false, 2, null)) {
      var1 = PadType.I5;
   } else if (StringsKt.K(var0, "vAE", false, 2, null)
      || StringsKt.K(var0, "vAN", false, 2, null)
      || StringsKt.K(var0, "vAC", false, 2, null)
      || StringsKt.K(var0, "vC1", false, 2, null)
      || StringsKt.K(var0, "vC5", false, 2, null)
      || StringsKt.K(var0, "vAX", false, 2, null)
      || StringsKt.K(var0, "vAO", false, 2, null)) {
      var1 = PadType.I4;
   } else if (StringsKt.K(var0, "v", false, 2, null)) {
      var1 = PadType.I4;
   } else {
      var0 = Build.PRODUCT;
      Intrinsics.f(Build.PRODUCT, "name");
      if (StringsKt.K(var0, "iEnglish_5", false, 2, null) || StringsKt.K(var0, "GQ3286SH1_EEA", false, 2, null)) {
         var1 = PadType.I5NORMAL;
      } else if (StringsKt.K(var0, "9494G", false, 2, null)
         || StringsKt.K(var0, "KYD-G6", false, 2, null)
         || StringsKt.K(var0, "KYD-X2", false, 2, null)
         || StringsKt.K(var0, "KORIDY/KYD-X2", false, 2, null)) {
         var1 = PadType.I5;
      } else if (StringsKt.K(var0, "P80", false, 2, null) || StringsKt.K(var0, "P70", false, 2, null)) {
         var1 = PadType.P80;
      } else if (StringsKt.K(var0, "G7", false, 2, null)) {
         var1 = PadType.QCH;
      } else if (StringsKt.K(var0, "K8", false, 2, null)) {
         var1 = PadType.I3;
      } else {
         var1 = PadType.Other;
      }
   }

   return var1;
}

public fun getPadTypeVersionNum(): Float {
   return getPadType().getVersionNum();
}

@SuppressLint(["HardwareIds"])
public fun getSim(): String {
   var var5: java.lang.String;
   label37: {
      if (application != null) {
         var var3: Context = application.getApplicationContext();
         if (var3 != null) {
            var var2: java.lang.String = CacheUtil.Companion.getInstance().getSoft("getsim");
            var5 = var2;
            if (var2 == null) {
               if (ContextCompat.checkSelfPermission(var3, "android.permission.READ_PHONE_STATE") != 0) {
                  var5 = "";
               } else {
                  var var6: Any = var3.getSystemService("phone");
                  if (var6 is TelephonyManager) {
                     try {
                        if (VERSION.SDK_INT < 29) {
                           var5 = (var6 as TelephonyManager).getSimSerialNumber();
                        } else {
                           var5 = (var6 as TelephonyManager).getLine1Number();
                        }
                     } catch (Exception var4) {
                        var5 = "";
                     }
                  } else {
                     var5 = "";
                  }

                  CacheUtil.Companion.getInstance().setSoft("getsim", var5);
               }
            }
            break label37;
         }
      }

      var5 = null;
   }

   if (var5 == null) {
      var5 = "";
   }

   return var5;
}

@SuppressLint(["HardwareIds", "MissingPermission"])
public fun getTPMac(): String {
   var var3: Context;
   label16: {
      if (application != null) {
         var3 = application.getApplicationContext();
         if (var3 != null) {
            var3 = (Context)var3.getSystemService("wifi");
            break label16;
         }
      }

      var3 = null;
   }

   Objects.requireNonNull(var3, "null cannot be cast to non-null type android.net.wifi.WifiManager");
   var var1: java.lang.String = (var3 as WifiManager).getConnectionInfo().getMacAddress();
   var var4: java.lang.String = var1;
   if (var1 == null) {
      var4 = "";
   }

   return var4;
}

public fun getTPVersionCode(): Int {
   if (application != null) {
      var var2: Context = application.getApplicationContext();
      if (var2 != null) {
         return var2.getPackageManager().getPackageInfo(var2.getPackageName(), 0).versionCode;
      }
   }

   return -1;
}

public fun getTPVersionName(): String {
   var var3: java.lang.String;
   label16: {
      if (application != null) {
         var var2: Context = application.getApplicationContext();
         if (var2 != null) {
            var3 = var2.getPackageManager().getPackageInfo(var2.getPackageName(), 0).versionName;
            break label16;
         }
      }

      var3 = null;
   }

   var var1: java.lang.String = var3;
   if (var3 == null) {
      var1 = "-1";
   }

   return var1;
}

public fun getUninstallAppIntent(packageName: String, isNewTask: Boolean): Intent? {
   Intrinsics.g(var0, "packageName");
   var var2: Intent = new Intent("android.intent.action.DELETE");
   var var3: StringBuilder = new StringBuilder();
   var3.append("package:");
   var3.append(var0);
   var2.setData(Uri.parse(var3.toString()));
   var var4: Intent = var2;
   if (var1) {
      var4 = var2.addFlags(268435456);
   }

   return var4;
}

public fun installApk(apkFilePath: String) {
   Intrinsics.g(var0, "apkFilePath");
   var var3: File = new File(var0);
   var var2: Intent = new Intent("android.intent.action.VIEW");
   var2.setFlags(268435456);
   var var1: Application = application;
   if (application != null) {
      var var8: Uri;
      if (VERSION.SDK_INT < 24) {
         var8 = Uri.fromFile(var3);
         Intrinsics.f(var8, "fromFile(file)");
      } else {
         var var4: StringBuilder;
         label19: {
            var4 = new StringBuilder();
            if (application != null) {
               var0 = application.getPackageName();
               if (var0 != null) {
                  var0 = var0.toString();
                  break label19;
               }
            }

            var0 = null;
         }

         var4.append(var0);
         var4.append(".fileprovider");
         var8 = FileProvider.getUriForFile(var1, var4.toString(), var3);
         Intrinsics.f(var8, "getUriForFile(this, authority, file)");
         var2.addFlags(1);
      }

      var2.setDataAndType(var8, "application/vnd.android.package-archive");
      var1.startActivity(var2);
   }
}

public fun installApk(apkFilePath: String, isAutoRun: Boolean): Boolean {
   Intrinsics.g(var0, "apkFilePath");
   if (deviceType === PadType.I4) {
      if (MdmUtils.Companion.isTCLOpenSilentAndPhone()) {
         var1 = IMdmProxy.b().silentInstall(application, var0, var1);
      } else {
         var1 = true;
      }
   } else if (deviceType === PadType.I3) {
      var1 = com.i3.mdm.IMdmProxy.b().silentInstall(application, var0, var1);
   } else {
      var1 = false;
   }

   return var1;
}

@JvmSynthetic
fun `installApk$default`(var0: java.lang.String, var1: Boolean, var2: Int, var3: Any): Boolean {
   if ((var2 and 2) != 0) {
      var1 = false;
   }

   return installApk(var0, var1);
}

public fun isApkDebuggable(): Boolean {
   var var1: Boolean = false;

   var var0: Int;
   label48: {
      var var2: Application;
      try {
         var2 = application;
      } catch (Exception var5) {
         return false;
      }

      if (var2 != null) {
         try {
            var6 = var2.getApplicationInfo();
         } catch (Exception var4) {
            return false;
         }

         if (var6 != null) {
            try {
               var0 = var6.flags;
               break label48;
            } catch (Exception var3) {
               return false;
            }
         }
      }

      var0 = 0;
   }

   if ((var0 and 2) != 0) {
      var1 = true;
   }

   return var1;
}

public fun isChannel(channelType: ChannelType): Boolean {
   Intrinsics.g(var0, "channelType");
   var var1: Boolean;
   switch (AppManagerKt.WhenMappings.$EnumSwitchMapping$0[var0.ordinal()]) {
      case 1:
         var1 = isEnglish();
         break;
      case 2:
         var1 = isFrench();
         break;
      case 3:
         var1 = isInternational();
         break;
      case 4:
         var1 = isChineseAppChannel();
         break;
      case 5:
         var1 = isTextWinsAppChannel();
         break;
      case 6:
         var1 = isFrenchInternational();
         break;
      default:
         throw new NoWhenBranchMatchedException();
   }

   return var1;
}

private fun isChineseAppChannel(): Boolean {
   var var1: java.lang.String = channel;
   switch (channel.hashCode()) {
      case -1990759796:
         if (var1.equals("releaseDebug")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case -1984212090:
         if (var1.equals("tppddz000000")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case -1102547478:
         if (var1.equals("tpyc000")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case -879292107:
         if (var1.equals("tcl002")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case -838846263:
         if (var1.equals("update")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case -442809004:
         if (var1.equals("tpchex00")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case -224044460:
         if (var1.equals("localtest100")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case 39408303:
         if (var1.equals("tptcl000")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case 98596293:
         if (var1.equals("i5001")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case 1224201686:
         if (var1.equals("nonupdate")) {
            return checkPackageName("com.tpln.ichinese");
         }
         break;
      case 1714431728:
         if (var1.equals("tpschool00")) {
            return checkPackageName("com.tpln.ichinese");
         }
      default:
   }

   return false;
}

public fun isDesktopInstalled(): Boolean {
   return AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", application);
}

private fun isEnglish(): Boolean {
   var var1: java.lang.String = channel;
   switch (channel.hashCode()) {
      case -1984212090:
         if (var1.equals("tppddz000000")) {
            return checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
         }
         break;
      case -1102547478:
         if (var1.equals("tpyc000")) {
            return checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
         }
         break;
      case -879292107:
         if (var1.equals("tcl002")) {
            return checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
         }
         break;
      case -720302177:
         if (var1.equals("ceshi100")) {
            return checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
         }
         break;
      case -442809004:
         if (var1.equals("tpchex00")) {
            return checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
         }
         break;
      case -224044460:
         if (var1.equals("localtest100")) {
            return checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
         }
         break;
      case 39408303:
         if (var1.equals("tptcl000")) {
            return checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
         }
         break;
      case 98596293:
         if (var1.equals("i5001")) {
            return checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
         }
         break;
      case 1714431728:
         if (var1.equals("tpschool00")) {
            return checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
         }
      default:
   }

   return false;
}

private fun isFrench(): Boolean {
   var var1: java.lang.String = channel;
   var var0: Boolean;
   if (Intrinsics.b(channel, "tpgxgz00")) {
      var0 = true;
   } else {
      var0 = Intrinsics.b(var1, "tpgxgzhw00");
   }

   if (var0) {
      var0 = checkPackageName("com.tpln.french");
   } else {
      var0 = false;
   }

   return var0;
}

private fun isFrenchInternational(): Boolean {
   var var0: Boolean;
   if (Intrinsics.b(channel, "tpgxgzhw00")) {
      var0 = checkPackageName("com.tpln.french");
   } else {
      var0 = false;
   }

   return var0;
}

public fun isI3Pad(): Boolean {
   var var0: Float = getPadTypeVersionNum();
   var var1: Boolean = false;
   if (3.0F <= var0) {
      var1 = false;
      if (var0 <= 3.9F) {
         var1 = true;
      }
   }

   return var1;
}

public fun isI4Pad(): Boolean {
   var var0: Float = getPadTypeVersionNum();
   var var1: Boolean = false;
   if (4.0F <= var0) {
      var1 = false;
      if (var0 <= 4.9F) {
         var1 = true;
      }
   }

   return var1;
}

public fun isI5Pad(): Boolean {
   var var0: Float = getPadTypeVersionNum();
   var var1: Boolean = false;
   if (5.0F <= var0) {
      var1 = false;
      if (var0 <= 5.9F) {
         var1 = true;
      }
   }

   return var1;
}

@Deprecated(message = "为了兼容之前的方法暂时保留", replaceWith = @ReplaceWith(expression = "isSupportDeskTop()或者isDesktopInstalled()", imports = []))
public fun isInstallDeskTop(): Boolean {
   var var3: Context;
   if (application != null) {
      var3 = application.getApplicationContext();
   } else {
      var3 = null;
   }

   var var1: Boolean = AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", var3);
   var var0: Boolean = false;
   if (!var1) {
      MMKV.initialize(MMKV_PATH);
      var0 = MMKV.mmkvWithID("desktop", 2).decodeBool("is_desktop", false);
   }

   return var0;
}

private fun isInternational(): Boolean {
   var var2: java.lang.String = channel;
   var var0: Int = channel.hashCode();
   var var1: Boolean;
   if (if (var0 != -1117651515)
      (if (var0 != -839677278) var0 == 315589974 && var2.equals("i5hw001") else var2.equals("tptclsea000"))
      else
      var2.equals("tphw000")) {
      var1 = checkPackageName("com.ReadApp.client", "com.ReadAppTest.client", "com.tpln.protection", "com.tpln.clauncher");
   } else {
      var1 = false;
   }

   return var1;
}

public fun isMLXYUser(): Boolean {
   return Intrinsics.b(TPSKV.INSTANCE.getCountryCode(), "MY");
}

public fun isPad(context: Context?): Boolean {
   var var1: Boolean = false;
   if (var0 != null) {
      var1 = false;
      if ((var0.getResources().getConfiguration().screenLayout and 15) >= 3) {
         var1 = false;
         if (isSizeMoreThan6(var0)) {
            var1 = true;
         }
      }
   }

   return var1;
}

public fun isSDCardSpaceBelowThreshold(): Boolean {
   var var14: StatFs = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
   var var10: Long = var14.getBlockSizeLong();
   var var8: Long = var14.getAvailableBlocksLong();
   var var16: Long = var14.getBlockCountLong() * var10;
   var var0: Float;
   if (deviceType != PadType.P80 && deviceType != PadType.I3 && deviceType != PadType.I4) {
      var0 = (float)var16 * 0.2F;
   } else {
      var0 = 3.2212254E9F;
   }

   var var1: Float = (float)var16 / 1024.0F / 1024.0F / 1024.0F;
   var var4: Float = (float)(var8 * var10);
   var var3: Float = (float)(var8 * var10) / 1024.0F / 1024.0F / 1024.0F;
   var var2: Float = var0 / 1024.0F / 1024.0F / 1024.0F;
   var var18: StringBuilder = new StringBuilder();
   var18.append("totalSpace: ");
   var18.append(var1);
   var18.append(" GB, freeSpace: ");
   var18.append(var3);
   var18.append(" GB, threshold: ");
   var18.append(var2);
   var18.append(" GB, freeSpace < threshold=");
   var var19: Float;
   var var5: Byte = (byte)(if ((var19 = var4 - var0) == 0.0F) 0 else (if (var19 < 0.0F) -1 else 1));
   var var6: Boolean;
   if (var4 < var0) {
      var6 = true;
   } else {
      var6 = false;
   }

   var18.append(var6);
   Log.e("AppManager", var18.toString());
   if (var5 < 0) {
      var6 = true;
   } else {
      var6 = false;
   }

   return var6;
}

public fun isSchoolStudent(): Boolean {
   return TextUtils.equals(TPSKV.INSTANCE.getStudentType(), "2");
}

private fun isSizeMoreThan6(context: Context?): Boolean {
   var var4: Any;
   if (var0 != null) {
      var4 = (WindowManager)var0.getSystemService("window");
   } else {
      var4 = null;
   }

   var4 = var4;
   var var1: Boolean = false;
   if (var4 != null) {
      var var6: Display = var4.getDefaultDisplay();
      var var3: DisplayMetrics = new DisplayMetrics();
      var6.getMetrics(var3);
      var1 = false;
      if (Math.sqrt(Math.pow((double)((float)var3.widthPixels / var3.xdpi), 2.0) + Math.pow((double)((float)var3.heightPixels / var3.ydpi), 2.0)) >= 6.0) {
         var1 = true;
      }
   }

   return var1;
}

public fun isSpace(s: String?): Boolean {
   if (var0 == null) {
      return true;
   } else {
      var var2: Int = var0.length();

      for (int var1 = 0; var1 < var2; var1++) {
         if (!Character.isWhitespace(var0.charAt(var1))) {
            return false;
         }
      }

      return true;
   }
}

public fun isSupportDeskTop(): Boolean {
   var var2: Context;
   if (application != null) {
      var2 = application.getApplicationContext();
   } else {
      var2 = null;
   }

   var var0: Boolean;
   if (!AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", var2) || isInternationChannel && deviceType === PadType.I4) {
      var0 = false;
   } else {
      var0 = true;
   }

   return var0;
}

private fun isTextWinsAppChannel(): Boolean {
   var var1: java.lang.String = channel;
   switch (channel.hashCode()) {
      case -1102547478:
         if (var1.equals("tpyc000")) {
            return checkPackageName("com.tpln.textwins");
         }
         break;
      case -224044460:
         if (var1.equals("localtest100")) {
            return checkPackageName("com.tpln.textwins");
         }
         break;
      case 39408303:
         if (var1.equals("tptcl000")) {
            return checkPackageName("com.tpln.textwins");
         }
         break;
      case 1625164954:
         if (var1.equals("nonupdate000")) {
            return checkPackageName("com.tpln.textwins");
         }
      default:
   }

   return false;
}

public fun killApp(packageName: String?) {
   if (var0 != null) {
      var var10000: Exception;
      label44: {
         var var1: Application;
         try {
            var1 = application;
         } catch (Exception var5) {
            var10000 = var5;
            break label44;
         }

         var var9: Any;
         if (var1 != null) {
            try {
               var9 = (ActivityManager)var1.getSystemService("activity");
            } catch (Exception var4) {
               var10000 = var4;
               break label44;
            }
         } else {
            var9 = null;
         }

         try {
            var9 = var9;
         } catch (Exception var3) {
            var10000 = var3;
            break label44;
         }

         if (var9 == null) {
            return;
         }

         try {
            var9.killBackgroundProcesses(var0);
            return;
         } catch (Exception var2) {
            var10000 = var2;
         }
      }

      var10000.printStackTrace();
   }
}

public fun openApp(packageName: String, unInstall: () -> Unit) {
   var var2: Intent;
   label12: {
      Intrinsics.g(var0, "packageName");
      Intrinsics.g(var1, "unInstall");
      var2 = new Intent("android.intent.action.MAIN");
      var2.addCategory("android.intent.category.LAUNCHER");
      var2.setPackage(var0);
      if (application != null) {
         var var4: PackageManager = application.getPackageManager();
         if (var4 != null) {
            var5 = var4.queryIntentActivities(var2, 0);
            break label12;
         }
      }

      var5 = null;
   }

   UtilExtsKt.todo(var5, new Function0<Unit>(var1) {
      final Function0<Unit> $unInstall;

      {
         super(0);
         this.$unInstall = var1;
      }

      public final void invoke() {
         this.$unInstall.invoke();
      }
   }, new Function0<Unit>(var5, var2) {
      final java.util.List<ResolveInfo> $appList;
      final Intent $intent;

      {
         super(0);
         this.$appList = var1;
         this.$intent = var2;
      }

      @Nullable
      public final Unit invoke() {
         var var5: Unit;
         if (this.$appList != null) {
            var var1: Intent = this.$intent;

            var var2: java.util.List;
            for (ResolveInfo var4 : var2) {
               var var3: StringBuilder = new StringBuilder();
               var3.append("open app = ");
               var3.append(var4.activityInfo.packageName);
               var3.append(", ");
               var3.append(var4.activityInfo.name);
               L.e(var3.toString());
               var1.setComponent(new ComponentName(var4.activityInfo.packageName, var4.activityInfo.name));
               var var8: Application = AppManagerKt.getApplication();
               if (var8 != null) {
                  var8.startActivity(var1);
               }
            }

            var5 = Unit.a;
         } else {
            var5 = null;
         }

         return var5;
      }
   });
}

@JvmSynthetic
fun `openApp$default`(var0: java.lang.String, var1: Function0, var2: Int, var3: Any) {
   if ((var2 and 2) != 0) {
      var1 = <unrepresentable>.INSTANCE;
   }

   openApp(var0, (Function0<Unit>)var1);
}

public fun openPackageNameAPK(PackageName: String): Boolean {
   Intrinsics.g(var0, "PackageName");

   var var3: Application;
   try {
      var3 = application;
   } catch (Exception var14) {
      return false;
   }

   label83: {
      if (var3 != null) {
         try {
            var21 = var3.getPackageManager();
         } catch (Exception var13) {
            return false;
         }

         if (var21 != null) {
            try {
               var15 = var21.getPackageInfo(var0, 0);
               break label83;
            } catch (Exception var12) {
               return false;
            }
         }
      }

      var15 = null;
   }

   if (var15 == null) {
      return false;
   } else {
      try {
         var22 = new Intent("android.intent.action.MAIN", null);
         var22.addCategory("android.intent.category.LAUNCHER");
         var22.setPackage(var15.packageName);
         var16 = application;
      } catch (Exception var11) {
         return false;
      }

      label69: {
         if (var16 != null) {
            try {
               var17 = var16.getPackageManager();
            } catch (Exception var10) {
               return false;
            }

            if (var17 != null) {
               try {
                  var23 = var17.queryIntentActivities(var22, 0);
                  break label69;
               } catch (Exception var9) {
                  return false;
               }
            }
         }

         var23 = null;
      }

      var var18: ResolveInfo = null;
      if (var23 != null) {
         try {
            var24 = var23.iterator();
         } catch (Exception var8) {
            return false;
         }

         var18 = null;
         if (var24 != null) {
            try {
               var18 = var24.next() as ResolveInfo;
            } catch (Exception var7) {
               return false;
            }
         }
      }

      if (var18 == null) {
         return false;
      } else {
         try {
            var var25: java.lang.String = var18.activityInfo.packageName;
            var var27: java.lang.String = var18.activityInfo.name;
            var var20: Intent = new Intent("android.intent.action.MAIN");
            var20.addCategory("android.intent.category.LAUNCHER");
            var20.setComponent(new ComponentName(var25, var27));
            var20.addFlags(268435456);
            var3 = application;
            Intrinsics.d(application);
            var3.startActivity(var20);
         } catch (Exception var6) {
            return false;
         }

         return true;
      }
   }
}

public fun registerLifeCallBack() {
   if (application != null) {
      application.registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
         public void onActivityCreated(@NotNull Activity var1, @Nullable Bundle var2) {
            Intrinsics.g(var1, "activity");
         }

         public void onActivityDestroyed(@NotNull Activity var1) {
            Intrinsics.g(var1, "activity");
         }

         public void onActivityPaused(@NotNull Activity var1) {
            Intrinsics.g(var1, "activity");
         }

         public void onActivityResumed(@NotNull Activity var1) {
            Intrinsics.g(var1, "activity");
         }

         public void onActivitySaveInstanceState(@NotNull Activity var1, @NotNull Bundle var2) {
            Intrinsics.g(var1, "activity");
            Intrinsics.g(var2, "outState");
         }

         public void onActivityStarted(@NotNull Activity var1) {
            Intrinsics.g(var1, "activity");
            AppManagerKt.setTopActivity(new WeakReference<>(var1));
         }

         public void onActivityStopped(@NotNull Activity var1) {
            Intrinsics.g(var1, "activity");
            var var2: WeakReference = AppManagerKt.getTopActivity();
            if (var2 != null) {
               var2.clear();
            }
         }
      });
   }
}

public fun setDnsEnabled(open: Boolean) {
   TPS.INSTANCE.set("KEY_OPEN_DNS", var0);
}

@SuppressLint(["ObsoleteSdkInt"])
public fun toAppSetting(context: Context) {
   Intrinsics.g(var0, "context");
   var var2: Intent = new Intent();
   var2.addFlags(268435456);
   if (VERSION.SDK_INT >= 9) {
      var2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
      var2.setData(Uri.fromParts("package", var0.getPackageName(), null));
   } else if (VERSION.SDK_INT <= 8) {
      var2.setAction("android.intent.action.VIEW");
      var2.setClassName("com.android.settings", "com.android.settings.InstalledAppDetails");
      var2.putExtra("com.android.settings.ApplicationPkgName", var0.getPackageName());
   }

   var0.startActivity(var2);
}

public fun unInstallApp(packageName: String) {
   Intrinsics.g(var0, "packageName");
   if (!isSpace(var0)) {
      if (application != null) {
         application.startActivity(getUninstallAppIntent(var0, true));
      }
   }
}

public fun uninstallOtherApp(callback: (Boolean) -> Unit) {
   Intrinsics.g(var0, "callback");

   try {
      ThreadManager.Companion.getINSTANCE().setExecutors(new a(var0));
   } catch (Exception var3) {
      var3.printStackTrace();
      var0.invoke(java.lang.Boolean.FALSE);
   }
}

@JvmSynthetic
fun `uninstallOtherApp$default`(var0: Function1, var1: Int, var2: Any) {
   if ((var1 and 1) != 0) {
      var0 = <unrepresentable>.INSTANCE;
   }

   uninstallOtherApp((Function1<? super java.lang.Boolean, Unit>)var0);
}

fun `uninstallOtherApp$lambda-28`(var0: Function1) {
   Intrinsics.g(var0, "$callback");
   var var1: Long = 0L;
   var var3: Long = 0L;
   if (application != null) {
      var var8: PackageManager = application.getPackageManager();
      var3 = 0L;
      if (var8 != null) {
         var var9: java.util.List = var8.getInstalledPackages(0);
         var3 = 0L;
         if (var9 != null) {
            var var6: java.util.Iterator = var9.iterator();

            while (true) {
               var3 = var1;
               if (!var6.hasNext()) {
                  break;
               }

               var var10: PackageInfo = var6.next() as PackageInfo;
               var var7: java.lang.String = var10.packageName;
               Intrinsics.f(var10.packageName, "it.packageName");
               if (!StringsKt.K(var7, "com.mediatek.", false, 2, null)) {
                  var7 = var10.packageName;
                  Intrinsics.f(var10.packageName, "it.packageName");
                  if (!StringsKt.K(var7, "com.android.", false, 2, null)) {
                     var7 = var10.packageName;
                     Intrinsics.f(var10.packageName, "it.packageName");
                     if (!StringsKt.K(var7, "com.tct.", false, 2, null)) {
                        var7 = var10.packageName;
                        Intrinsics.f(var10.packageName, "it.packageName");
                        if (!StringsKt.K(var7, "com.jrdcom.", false, 2, null)) {
                           var7 = var10.packageName;
                           Intrinsics.f(var10.packageName, "it.packageName");
                           if (!StringsKt.K(var7, "android.", false, 2, null)) {
                              var7 = var10.packageName;
                              Intrinsics.f(var10.packageName, "it.packageName");
                              if (!StringsKt.K(var7, "com.synaptics.", false, 2, null)) {
                                 var7 = var10.packageName;
                                 Intrinsics.f(var10.packageName, "it.packageName");
                                 if (!StringsKt.K(var7, "com.mtk.", false, 2, null)) {
                                    var7 = var10.packageName;
                                    Intrinsics.f(var10.packageName, "it.packageName");
                                    if (!StringsKt.K(var7, "com.wapi.", false, 2, null)) {
                                       var7 = var10.packageName;
                                       Intrinsics.f(var10.packageName, "it.packageName");
                                       if (!StringsKt.K(var7, "com.tcl.", false, 2, null)) {
                                          var7 = var10.packageName;
                                          Intrinsics.f(var10.packageName, "it.packageName");
                                          if (!StringsKt.K(var7, "com.google.", false, 2, null)) {
                                             var7 = var10.packageName;
                                             Intrinsics.f(var10.packageName, "it.packageName");
                                             if (!StringsKt.K(var7, "com.baidu.map.location", false, 2, null)) {
                                                var7 = var10.packageName;
                                                Intrinsics.f(var10.packageName, "it.packageName");
                                                if (!StringsKt.K(var7, "com.alcatel.", false, 2, null)) {
                                                   var7 = var10.packageName;
                                                   Intrinsics.f(var10.packageName, "it.packageName");
                                                   if (!StringsKt.K(var7, "com.goodix.", false, 2, null)) {
                                                      var7 = var10.packageName;
                                                      Intrinsics.f(var10.packageName, "it.packageName");
                                                      if (!StringsKt.K(var7, "com.tpln.", false, 2, null)) {
                                                         var7 = var10.packageName;
                                                         Intrinsics.f(var10.packageName, "it.packageName");
                                                         if (!StringsKt.K(var7, "com.ReadApp.", false, 2, null)) {
                                                            var7 = var10.packageName;
                                                            Intrinsics.f(var10.packageName, "it.packageName");
                                                            if (!StringsKt.K(var7, "com.ReadAppTest.", false, 2, null)) {
                                                               var7 = var10.packageName;
                                                               Intrinsics.f(var10.packageName, "it.packageName");
                                                               if (!StringsKt.K(var7, "com.ienglish.", false, 2, null)) {
                                                                  var7 = var10.packageName;
                                                                  Intrinsics.f(var10.packageName, "it.packageName");
                                                                  if (!StringsKt.K(var7, "com.tp.", false, 2, null)) {
                                                                     var7 = var10.packageName;
                                                                     Intrinsics.f(var10.packageName, "it.packageName");
                                                                     if (!StringsKt.K(var7, "com.gd.", false, 2, null)) {
                                                                        var7 = var10.packageName;
                                                                        Intrinsics.f(var10.packageName, "it.packageName");
                                                                        if (!StringsKt.K(var7, "com.reading.", false, 2, null)) {
                                                                           var7 = var10.packageName;
                                                                           Intrinsics.f(var10.packageName, "it.packageName");
                                                                           if (!StringsKt.K(var7, "com.sohu.", false, 2, null)
                                                                              && !var10.packageName.equals("android")
                                                                              && !var10.packageName.equals("com.jrdcom")
                                                                              && !var10.packageName.equals("com.mediatek")
                                                                              && !var10.packageName.equals("com.example")
                                                                              && !var10.packageName.equals("io.geph.android")
                                                                              && !var10.packageName.equals("com.alibaba.android.rimet")
                                                                              && !var10.packageName.equals("com.mdiwebma.screenshot")
                                                                              && !var10.packageName.equals("in.zhaoj.shadowsocksrr")) {
                                                                              var1++;
                                                                              MdmUtils.Companion.getINSTANCE().silentUninstall(var10.packageName);
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   Thread.sleep((long)1000 * var3);
   var0.invoke(java.lang.Boolean.TRUE);
}

@JvmSynthetic
// $VF: Class flags could not be determined
internal class WhenMappings {
   @JvmStatic
   public int[] $EnumSwitchMapping$0;

   @JvmStatic
   fun {
      var var0: IntArray = new int[ChannelType.values().length];
      var0[ChannelType.IEnglish.ordinal()] = 1;
      var0[ChannelType.IFrench.ordinal()] = 2;
      var0[ChannelType.IInternational.ordinal()] = 3;
      var0[ChannelType.IChinese.ordinal()] = 4;
      var0[ChannelType.ITextWins.ordinal()] = 5;
      var0[ChannelType.IFrenchInternational.ordinal()] = 6;
      $EnumSwitchMapping$0 = var0;
   }
}
