package com.tpln.webview

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.text.TextUtils
import android.view.KeyEvent
import android.view.View
import android.view.Window
import android.webkit.WebView
import android.widget.LinearLayout.LayoutParams
import androidx.lifecycle.LifecycleOwnerKt
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.tpln.core.exts.UtilExtsKt
import com.tpln.core.exts.WindowKt
import com.tpln.core.router.provider.BookAssistProvider
import com.tpln.core.router.provider.EyeProtectionProvider
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.ThreadManager
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.core.utils.net.NetChangeConnectListener
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.crossprocess.ClockProvider
import com.tpln.mvvm.activity.StateBarLessActivity
import com.tpln.view.dialog.DialogButtonType
import com.tpln.view.dialog.DialogEnCommonInput
import com.tpln.view.dialog.DialogEnCommonType
import com.tpln.view.dialog.EnCommonTipsDialog
import com.tpln.webview.HomeKeyReceiver.HomeKeyListener
import com.tpln.webview.R.layout
import com.tpln.webview.R.string
import com.tpln.webview.VolumeChangeUtil.VolumeChangeListener
import com.tpln.webview.builder.GameStatus
import com.tpln.webview.builder.WebSetting
import com.tpln.webview.builder.WebType
import com.tpln.webview.databinding.ActivityWebviewShowBinding
import com.tpln.webview.listener.ExtraWebViewListener
import java.util.HashMap
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.Job.DefaultImpls
import me.jessyan.autosize.AutoSizeCompat
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(name = "webview主页", path = "/web/landscape")
open class WebViewLandscapeActivity : StateBarLessActivity<ActivityWebviewShowBinding>, ExtraWebViewListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var bookAssist: BookAssistProvider?
   private final var eyeProtection: EyeProtectionProvider?
   private final var isCanClose: Boolean
   private final var isClose: Boolean
   private final var isInitOk: Boolean
   private final var isShowErrorUrl: Boolean
   private final var mEbookUploadInfoJob: Job?
   private final var mGameStatus: Int
   private final var mHeaders: HashMap<String, String>
   private final var mHomeKeyReceiver: HomeKeyReceiver?
   private final val mNextPageReceiver: BroadcastReceiver
   private final val mPlannerReceiver: BroadcastReceiver
   private final var mVolumeChangeUtil: VolumeChangeUtil?
   private final var mVolumeDialog: EnCommonTipsDialog?
   private final var mWebSetting: WebSetting?
   private final var mWebType: WebType
   private final var mbackEnable: Boolean
   private final val netChangeWatcher: NetChangeWatcher
   private final val receiver: BroadcastReceiver
   private final val scope: CoroutineScope
   private final val tpWebView: TPWebView
      private final get() {
         return this.tpWebView$delegate.getValue() as TPWebView;
      }



   private fun ebookBack() {
      var var1: Boolean;
      if (this.mEbookUploadInfoJob != null && this.mEbookUploadInfoJob.isActive()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         if (this.mEbookUploadInfoJob != null) {
            DefaultImpls.b(this.mEbookUploadInfoJob, null, 1, null);
         }

         this.mEbookUploadInfoJob = null;
      }

      var1 = false;
      if (this.mWebSetting != null) {
         var1 = false;
         if (this.mWebSetting.isEnableEBookWebLeavePageUploadReadInfo()) {
            var1 = true;
         }
      }

      if (var1) {
         this.sendEbookUploadInfoBroadcast();
      }

      this.closeWin();
   }

   private fun finishSkipOrientation() {
      BuildersKt.d(this.scope, Dispatchers.c(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         int label;
         final WebViewLandscapeActivity this$0;

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return null;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return null;
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            return null;
         }
      }, 2, null);
   }

   private fun initSysHomeListener() {
      var var1: Boolean = true;
      if (this.mWebSetting == null || !this.mWebSetting.isEnableMonitorSysHome()) {
         var1 = false;
      }

      if (var1) {
         UtilExtsKt.nullTo(this.mHomeKeyReceiver, new Function0<Unit>(this) {
            final WebViewLandscapeActivity this$0;

            public final void invoke() {
            }
         });
         this.registerReceiver(this.mHomeKeyReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
         if (this.mHomeKeyReceiver != null) {
            this.mHomeKeyReceiver.setHomeKeyListener(new HomeKeyListener(this) {
               final WebViewLandscapeActivity this$0;

               public void onHomeKeyPressed() {
               }
            });
         }
      }
   }

   private fun registPlannerReceiver() {
      if (InternationalConfig.getStatus("planner")) {
         var var1: IntentFilter = new IntentFilter();
         var1.addAction("planner_action_finish_orderly_task");
         this.registerReceiver(this.mPlannerReceiver, var1);
      }
   }

   private fun registPluginLoadReceiver() {
      if (this.mWebType === WebType.AUDIOVISUAL_GAME) {
         var var1: IntentFilter = new IntentFilter();
         var1.addAction("av_action_node_resource_download_finish");
         this.registerReceiver(this.receiver, var1);
      }
   }

   private fun registerNextPageReceiver() {
      var var1: IntentFilter = new IntentFilter();
      var1.addAction("plugin_action_jump_finished");
      this.registerReceiver(this.mNextPageReceiver, var1);
   }

   private fun sendEbookUploadInfoBroadcast() {
      var var3: Intent = new Intent();
      var3.setAction("ebook.intent.action.UPLOAD_INFO");
      var var4: java.lang.String;
      if (this.mWebSetting != null) {
         var4 = this.mWebSetting.getEbookId();
      } else {
         var4 = null;
      }

      var var2: java.lang.String = var4;
      if (var4 == null) {
         var2 = "";
      }

      var3.putExtra("ebook.intent.extra.EBOOK_ID", var2);
      this.sendBroadcast(var3);
   }

   private fun showExitDialog() {
   }

   private fun showGameExitDialog() {
   }

   open fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public fun callJSMethod(gameStatus: GameStatus) {
      Intrinsics.g(var1, "gameStatus");
      this.mGameStatus = var1.getIndex();
      this.callJSMethod(var1.getAliasName(), null);
   }

   public open fun callJSMethod(method: String?) {
      this.callJSMethod(var1, null);
   }

   public open fun callJSMethod(method: String?, params: String?) {
      if (var2 == null) {
         var var5: StringBuilder = new StringBuilder();
         var5.append(var1);
         var5.append("()");
         var1 = var5.toString();
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append(var1);
         var3.append('(');
         var3.append(var2);
         var3.append(')');
         var1 = var3.toString();
      }

      this.exec(new Function0<Unit>(this, var1) {
         final java.lang.String $jsCmd;
         final WebViewLandscapeActivity this$0;

         private static final void invoke$lambda_0/* $VF was: invoke$lambda-0*/(java.lang.String var0, java.lang.String var1) {
         }

         public final void invoke() {
         }
      });
   }

   public open fun callJSMethodForValue(method: String?): String? {
      var var2: ObjectRef = new ObjectRef();
      this.exec(new Function0<Unit>(this, var1, var2) {
         final ObjectRef<java.lang.String> $backValue;
         final java.lang.String $method;
         final WebViewLandscapeActivity this$0;

         private static final void invoke$lambda_0/* $VF was: invoke$lambda-0*/(ObjectRef var0, java.lang.String var1, java.lang.String var2) {
         }

         public final void invoke() {
         }
      });
      return var2.element as java.lang.String;
   }

   @SuppressLint(["SourceLockedOrientationActivity"])
   public open fun closeWin() {
      this.isClose = true;
      this.finish();
      L.e("Webview closeWin finish 调用");
   }

   public open fun connectError() {
   }

   public open fun finish() {
      this.setRequestedOrientation(1);
      this.getTpWebView().setVisibility(4);
      super.finish();
      this.getTpWebView().reload();
      L.e("webview finish 调用");
   }

   public open fun getGameStatus(): Int {
      return this.mGameStatus;
   }

   public open fun getLayoutId(): Int {
      return layout.activity_webview_show;
   }

   public open fun getStaySeconds(): Long {
      return this.getDurationTime();
   }

   public open fun initArgus() {
      var var6: WebSetting;
      label57: {
         super.initArgus();
         var var1: Intent = this.getIntent();
         if (var1 != null) {
            var var5: Bundle = var1.getExtras();
            if (var5 != null) {
               if (TextUtils.isEmpty(var5.getString("webSettingKeyJson"))) {
                  var6 = var5.getSerializable("webSettingKey") as WebSetting;
               } else {
                  var var2: JsonUtil = JsonUtil.INSTANCE;
                  var var7: java.lang.String = java.lang.String.valueOf(var5.getString("webSettingKeyJson"));
                  var var13: Gson = var2.getMMapGson();
                  if (var13 != null) {
                     var6 = (WebSetting)var13.fromJson(var7, (new TypeToken<WebSetting>() {
                     }).getType());
                  } else {
                     var6 = null;
                  }

                  var6 = var6;
               }
               break label57;
            }
         }

         var6 = null;
      }

      this.mWebSetting = var6;
      var var9: Intent = this.getIntent();
      if (var9 != null) {
         var var10: Bundle = var9.getExtras();
         if (var10 != null) {
            var var11: Bundle = var10.getBundle("webview_settings_headers");
            if (var11 != null) {
               var var14: java.util.Set = var11.keySet();
               Intrinsics.f(var14, "keySet()");

               for (java.lang.String var15 : var14) {
                  var var4: HashMap = this.mHeaders;
                  Intrinsics.f(var15, "it");
                  var4.put(var15, java.lang.String.valueOf(var11.get(var15)));
               }
            }
         }
      }

      var6 = this.mWebSetting;
      if (this.mWebSetting != null) {
         var var16: WebType = this.mWebSetting.getWebType();
         Intrinsics.f(var16, "webType");
         this.mWebType = var16;
         if (var16 != WebType.WEB) {
            var var17: Window = this.getWindow();
            if (var17 != null) {
               Intrinsics.f(var17, "window");
               WindowKt.hideSystemUI(var17);
               WindowKt.addOnGlobalLayoutListener(var17);
            }
         }

         if (this.mWebType != WebType.ETP_WEB) {
            L.d("open etp");
         }

         if (this.mWebType === WebType.AUDIOVISUAL_GAME) {
            (ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider).showLearnClockDialog(false);
         }

         if (this.mWebType === WebType.EBOOK_WEB && var6.isEnableEBookWebUploadReadInfo()) {
            this.mEbookUploadInfoJob = BuildersKt.d(
               LifecycleOwnerKt.getLifecycleScope(this),
               Dispatchers.c(),
               null,
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var6, this, null) {
                  final WebSetting $this_run;
                  private Object L$0;
                  int label;
                  final WebViewLandscapeActivity this$0;

                  @NotNull
                  public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                     return null;
                  }

                  @Nullable
                  public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                     return null;
                  }

                  @Nullable
                  public final Object invokeSuspend(@NotNull Object var1) {
                     return null;
                  }
               },
               2,
               null
            );
         }
      }
   }

   public open fun initData() {
      this.eyeProtection = ARouter.getInstance().navigation(EyeProtectionProvider.class) as EyeProtectionProvider;
      this.bookAssist = ARouter.getInstance().navigation(BookAssistProvider.class) as BookAssistProvider;
      this.registPlannerReceiver();
      this.registerNextPageReceiver();
      this.registPluginLoadReceiver();
      this.initVolumeListener();
      this.initSysHomeListener();
   }

   public open fun initObserve() {
      var var1: LDBus = LDBus.INSTANCE;
      LDBus.INSTANCE.multiObservers(this, "plugin_action_jump_finished", new Function1<Object, Unit>(this) {
         final WebViewLandscapeActivity this$0;

         public final void invoke(@NotNull Object var1) {
         }
      });
      var1.observer("web_reload", new Function1<Object, Unit>(this) {
         final WebViewLandscapeActivity this$0;

         public final void invoke(@NotNull Object var1) {
         }
      });
      var1.multiObservers(this, "ld_bus_key_med_enter_audiovisual_game_result", new Function1<Object, Unit>(this) {
         final WebViewLandscapeActivity this$0;

         public final void invoke(@NotNull Object var1) {
         }
      });
   }

   public open fun initView() {
      ARouter.getInstance().inject(this);
      (this.getBinding() as ActivityWebviewShowBinding).rootLayout.addView(this.getTpWebView(), new LayoutParams(-1, -1));
      var var3: Boolean;
      if (this.mWebSetting != null) {
         var3 = this.mWebSetting.isTitleBar();
      } else {
         var3 = false;
      }

      this.hideHeader(var3);
      var var8: java.lang.String;
      if (this.mWebSetting != null) {
         var8 = this.mWebSetting.getTitle();
      } else {
         var8 = null;
      }

      this.updateTitleText(var8);
      this.getTpWebView().setHeaders(this.mHeaders);
      this.getTpWebView().setWebAttribute(this, this.mWebSetting, this);
      var var1: Boolean;
      if (this.mWebSetting != null && this.mWebSetting.isKeepScreenOn()) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      if (var1) {
         this.getWindow().addFlags(128);
      }

      var var10: WebSetting = this.mWebSetting;
      if (this.mWebSetting != null) {
         Intrinsics.d(this.mWebSetting);
         var1 = 0;
         if (var10.getScreenOrientation() == 0) {
            var1 = 1;
         }

         this.setRequestedOrientation(var1);
      }
   }

   public fun initVolumeListener() {
      var var3: Boolean = true;
      if (this.mWebSetting == null || !this.mWebSetting.isVolumeListener()) {
         var3 = false;
      }

      if (var3) {
         if (this.mVolumeChangeUtil == null) {
            this.mVolumeChangeUtil = new VolumeChangeUtil(this);
            if (this.mWebSetting != null) {
               var var1: Double = this.mWebSetting.getVolumeMultiple();
               if (this.mVolumeChangeUtil != null) {
                  this.mVolumeChangeUtil.setSound(var1);
               }
            }
         }

         if (this.mVolumeChangeUtil != null) {
            this.mVolumeChangeUtil.registerReceiver();
         }

         if (this.mVolumeDialog == null) {
            var var6: DialogEnCommonType;
            var var11: java.lang.String;
            label32: {
               var6 = DialogEnCommonType.LANDSCAPE_GAME_ONE;
               if (this.mWebSetting != null) {
                  var var5: java.lang.String = this.mWebSetting.getVolumeTooLowTip();
                  var11 = var5;
                  if (var5 != null) {
                     break label32;
                  }
               }

               var11 = ResourceUtils.getString(string.text_cannot_be_empty);
            }

            var var14: DialogEnCommonInput = new DialogEnCommonInput(var6, null, var11, null, ResourceUtils.getString(string.ok), null, 42, null);
            var14.setContentGravity(17);
            var14.setCanceledOnTouchOutside(false);
            var14.setCancelable(false);
            this.mVolumeDialog = new EnCommonTipsDialog(this, var14, new Function2<EnCommonTipsDialog, DialogButtonType, Unit>(this) {
               final WebViewLandscapeActivity this$0;

               public final void invoke(@NotNull EnCommonTipsDialog var1, @NotNull DialogButtonType var2) {
               }
            });
         }

         if (this.mVolumeChangeUtil != null) {
            this.mVolumeChangeUtil.setVolumeChangeListener(new VolumeChangeListener(this) {
               final WebViewLandscapeActivity this$0;

               public void onVolumeChanged(int var1) {
               }
            });
         }
      }
   }

   public open fun isCanClose(isCanClose: Boolean) {
      this.isCanClose = var1;
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
      var var4: Boolean = TPSKV.INSTANCE.getIsMedEnterAudiovisual();
      var var2: Boolean = false;
      if (var4) {
         var var7: LDBus = LDBus.INSTANCE;
         LDBus.INSTANCE.sendSpecial("home_hide_med_jump_av_game_loading", "");
         var var5: java.lang.String = this.getIntent().getStringExtra("fromPackage");
         if (var5 == null || StringsKt.x(var5)) {
            var2 = true;
         }

         if (var2) {
            L.d("通知书籍(或webview) 视听下一个环节游戏打开成功");
            var7.sendSpecial("ld_bus_key_med_enter_audiovisual_game_result", "1");
         } else {
            var var6: StringBuilder = new StringBuilder();
            var6.append("通知 ");
            var6.append(var5);
            var6.append(" 视听下一个环节游戏打开成功");
            L.d(var6.toString());
            var7.sendSpecial("ld_bus_key_med_enter_audiovisual_game_result", "1");
         }
      } else {
         var var9: java.lang.String;
         label28: {
            var9 = this.getIntent().getStringExtra("fromPackage");
            if (var9 != null) {
               var2 = false;
               if (!StringsKt.x(var9)) {
                  break label28;
               }
            }

            var2 = true;
         }

         if (var2) {
            L.d("通知宿主 下一个页面打开了，可以关闭自身了");
            LDBus.INSTANCE.sendSpecial("plugin_action_jump_finished", "");
         } else {
            var var10: StringBuilder = new StringBuilder();
            var10.append("通知 ");
            var10.append(var9);
            var10.append(" 下一个页面打开了，可以关闭自身了");
            L.d(var10.toString());
            LDBus.INSTANCE.sendSpecial("plugin_action_jump_finished", "");
         }
      }

      super.onCreate(var1);
   }

   protected open fun onDestroy() {
      var var1: Boolean;
      if (this.mWebSetting != null && this.mWebSetting.isVolumeListener()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         if (this.mVolumeDialog != null) {
            this.mVolumeDialog.dismiss();
         }

         if (this.mVolumeChangeUtil != null) {
            this.mVolumeChangeUtil.unregisterReceiver();
         }
      }

      L.e("webview onDestroy 调用 start");
      this.callJSMethod("onForceExitByNet");
      var var12: TPWebView = this.getTpWebView();
      var12.release();
      var12.stopLoading();
      var12.getSettings().setJavaScriptEnabled(false);
      var12.clearHistory();
      var12.clearView();
      var12.removeAllViews();
      var12.destroy();
      if (this.mWebType === WebType.AUDIOVISUAL_GAME) {
         (ARouter.getInstance().navigation(ClockProvider.class) as ClockProvider).showLearnClockDialog(true);

         try {
            this.unregisterReceiver(this.receiver);
         } catch (Exception var7) {
            var7.printStackTrace();
         }
      }

      if (InternationalConfig.getStatus("planner")) {
         try {
            this.unregisterReceiver(this.mPlannerReceiver);
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }

      try {
         this.unregisterReceiver(this.mNextPageReceiver);
      } catch (Exception var5) {
         var5.printStackTrace();
      }

      if (this.mWebSetting != null && this.mWebSetting.isEnableMonitorSysHome()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         try {
            this.unregisterReceiver(this.mHomeKeyReceiver);
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }

      LDBus.INSTANCE.remove("web_reload");
      var1 = false;
      if (this.mEbookUploadInfoJob != null) {
         var1 = false;
         if (this.mEbookUploadInfoJob.isActive()) {
            var1 = true;
         }
      }

      if (var1) {
         if (this.mEbookUploadInfoJob != null) {
            DefaultImpls.b(this.mEbookUploadInfoJob, null, 1, null);
         }

         this.mEbookUploadInfoJob = null;
      }

      super.onDestroy();
      CoroutineScopeKt.d(this.scope, null, 1, null);
      L.e("webview onDestroy 调用 end");
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      var var3: Boolean = true;
      if (this.isClose) {
         var var8: StringBuilder = new StringBuilder();
         var8.append("webview onKeyDown isClose=");
         var8.append(this.isClose);
         var8.append(" return ");
         L.e(var8.toString());
         return true;
      } else {
         if (var1 == 4) {
            if (!this.mbackEnable) {
               var var7: StringBuilder = new StringBuilder();
               var7.append("webview onKeyDown mbackEnable=");
               var7.append(this.mbackEnable);
               var7.append(" return");
               L.e(var7.toString());
               return true;
            }

            if ((this.getTpWebView().canGoBack() || !this.isCanClose) && !this.isShowErrorUrl) {
               var var9: StringBuilder = new StringBuilder();
               var9.append("webview onKeyDown tpWebView.canGoBack()=");
               var9.append(this.getTpWebView().canGoBack());
               var9.append(" isCanClose=");
               var9.append(this.isCanClose);
               var9.append(" isShowErrorUrl=");
               var9.append(this.isShowErrorUrl);
               L.e(var9.toString());
               if (this.mWebType === WebType.EBOOK_WEB) {
                  this.ebookBack();
                  super.onKeyDown(var1, var2);
               } else if (this.mWebType != WebType.PAYMENT_WEB && this.mWebType != WebType.WEB_OTHER) {
                  BuildersKt.b(GlobalScope.a, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
                     int label;
                     final WebViewLandscapeActivity this$0;

                     @NotNull
                     public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                        return null;
                     }

                     @Nullable
                     public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                        return null;
                     }

                     @Nullable
                     public final Object invokeSuspend(@NotNull Object var1) {
                        return null;
                     }
                  }, 3, null);
               } else {
                  this.closeWin();
               }
            } else if (this.mWebType === WebType.ETP_WEB) {
               this.showExitDialog();
            } else if (this.mWebType === WebType.GAME_WEB
               || this.mWebType === WebType.LISTEN_SPEAK_WRITE_GAME
               || this.mWebType === WebType.FLASHCARD_GAME
               || this.mWebType === WebType.AUDIOVISUAL_GAME) {
               this.callJSMethod(GameStatus.ON_PAUSE);
               var var6: DialogEnCommonInput = new DialogEnCommonInput(
                  DialogEnCommonType.LANDSCAPE_GAME_TWO,
                  ResourceUtils.getString(string.prompt),
                  ResourceUtils.getString(string.web_special_user_exit),
                  null,
                  ResourceUtils.getString(string.sure),
                  ResourceUtils.getString(string.cancel),
                  8,
                  null
               );
               var6.setContentGravity(17);
               var6.setCanceledOnTouchOutside(false);
               var6.setCancelable(false);
               new EnCommonTipsDialog(this, var6, new Function2<EnCommonTipsDialog, DialogButtonType, Unit>(this) {
                  final WebViewLandscapeActivity this$0;

                  public final void invoke(@NotNull EnCommonTipsDialog var1, @NotNull DialogButtonType var2) {
                  }
               }).show();
               TPSKV.INSTANCE.setIsDialogShowing(true);
            } else if (this.mWebType === WebType.CHINESE_GAME) {
               this.callJSMethod("onForceExitByNet");
               BuildersKt.d(
                  LifecycleOwnerKt.getLifecycleScope(this),
                  null,
                  null,
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, var2, null) {
                     final KeyEvent $event;
                     final int $keyCode;
                     int label;
                     final WebViewLandscapeActivity this$0;

                     @NotNull
                     public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                        return null;
                     }

                     @Nullable
                     public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                        return null;
                     }

                     @Nullable
                     public final Object invokeSuspend(@NotNull Object var1) {
                        return null;
                     }
                  },
                  3,
                  null
               );
            } else if (this.mWebType === WebType.EBOOK_WEB) {
               this.ebookBack();
               super.onKeyDown(var1, var2);
            } else {
               this.callJSMethod("onForceExitByNet");
               this.finish();
               super.onKeyDown(var1, var2);
               L.e("webview onKeyDown no type call onForceExitByNet");
            }
         } else {
            var3 = super.onKeyDown(var1, var2);
         }

         return var3;
      }
   }

   public open fun onOpenRace(gameUrl: String) {
      Intrinsics.g(var1, "gameUrl");
   }

   public open fun onPageLoadErrorPage(url: String?) {
   }

   public open fun onPageLoadFinished(url: String?) {
      var var2: Boolean = false;
      if (StringsKt.v(var1, "file:///android_asset/no_net_error.html", false, 2, null)
         || StringsKt.v(var1, "file:///android_asset/no_net_error_exit.html", false, 2, null)) {
         var2 = true;
      }

      this.isShowErrorUrl = var2;
   }

   public open fun onPageStarted(url: String?) {
   }

   protected open fun onPause() {
      super.onPause();
      this.callJSMethod(GameStatus.ON_PAUSE);
      this.getTpWebView().onPause();
      this.callJSMethod(GameStatus.ON_STOP_WND);
      this.netChangeWatcher.stopWatcher();
   }

   protected open fun onResume() {
      super.onResume();
      var var3: WebSetting = this.mWebSetting;
      if (this.mWebSetting != null) {
         Intrinsics.d(this.mWebSetting);
         var var2: Byte;
         if (var3.getScreenOrientation() == 0) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         this.setRequestedOrientation(var2);
         var3 = this.mWebSetting;
         Intrinsics.d(this.mWebSetting);
         var var1: Float;
         if (var3.getScreenOrientation() == 0) {
            var1 = 600.0F;
         } else {
            var1 = 885.0F;
         }

         if (this.mWebType === WebType.AUDIOVISUAL_GAME) {
            AutoSizeCompat.autoConvertDensityBaseOnWidth(this.getResources(), var1);
         }
      }

      var var4: Boolean;
      if (this.mWebSetting != null && this.mWebSetting.isVolumeListener()) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (this.mVolumeChangeUtil != null && !this.mVolumeChangeUtil.getSystemCurSound()) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4 && this.mVolumeDialog != null) {
            L.el("web-volume", "info-reflash");
            if (this.mVolumeDialog != null) {
               this.mVolumeDialog.show();
            }
         }
      }

      this.callJSMethod(GameStatus.ON_START_WND);
      this.callJSMethod(GameStatus.ON_RESUME);
      this.getTpWebView().onResume();
      this.netChangeWatcher.watcher(new NetChangeConnectListener(this) {
         final WebViewLandscapeActivity this$0;

         public void connected() {
         }

         public void disconnected() {
         }

         public void mobileToWifi() {
         }

         public void wifiToMobile() {
         }
      });
      if (this.mWebSetting != null && this.mWebSetting.isSupportEyeProtection()) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (this.eyeProtection != null) {
            this.eyeProtection.show(true, this.getClass().getSimpleName());
         }
      } else if (this.eyeProtection != null) {
         this.eyeProtection.show(false, this.getClass().getSimpleName());
      }

      this.isInitOk = true;
   }

   protected open fun onStart() {
      super.onStart();
      this.callJSMethod(GameStatus.ON_GAME_START);
   }

   protected open fun onStop() {
      super.onStop();
      this.callJSMethod(GameStatus.ON_GAME_STOP);
   }

   public open fun onWindowFocusChanged(hasFocus: Boolean) {
      super.onWindowFocusChanged(var1);
      var var2: Boolean = false;
      if (this.mWebSetting != null) {
         var2 = false;
         if (!this.mWebSetting.isWindowFocusChanged()) {
            var2 = true;
         }
      }

      if (var2 && var1) {
         var var5: Window = this.getWindow();
         if (var5 != null) {
            WindowKt.hideSystemUILater(var5);
         }
      }
   }

   public open fun returnAchievement() {
   }

   public open fun setBackEnable(enable: Boolean) {
      this.mbackEnable = var1;
   }

   public open fun shouldOverrideUrlLoading(webView: WebView?, url: String?): Boolean {
      return false;
   }

   public open fun showTranslateDialog(paramBookId: String, paramTranslateType: Int, paramContent: String) {
      Intrinsics.g(var1, "paramBookId");
      Intrinsics.g(var3, "paramContent");
      ThreadManager.Companion.getINSTANCE().mainThread(new Function0<Unit>(this, var1, var2, var3) {
         final java.lang.String $paramBookId;
         final java.lang.String $paramContent;
         final int $paramTranslateType;
         final WebViewLandscapeActivity this$0;

         public final void invoke() {
         }
      });
   }
}
